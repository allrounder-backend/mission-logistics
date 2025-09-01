package mission.controller;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mission.database.LogDatabase;
import mission.exception.PlaceNotFoundException;
import mission.model.DeliveryTimeCache;
import mission.model.Place;
import mission.model.PlaceRepo;
import mission.model.PlacesLoader;
import mission.model.Time;
import mission.service.FindResultStatus;
import mission.service.PlaceFindResult;
import mission.service.PlaceFindService;
import mission.service.ShippingThread;
import mission.service.TransportService;
import mission.util.DeliveryRequestDto;
import mission.util.TransportParser;
import mission.view.InputView;
import mission.view.OutputView;

public class DBController {
    private PlaceFindService placeFindService;
    private TransportService transportService;
    private PlaceRepo placeRepo;
    private TransportParser transportParser;
    private DeliveryTimeCache cache;

    public DBController() {
    }

    public void run(){
        LogDatabase logDatabase = new LogDatabase("src/main/resources/log.csv");
        ExecutorService executor = Executors.newFixedThreadPool(5);
        setField();
        PlaceFindResult result;
        Place startPlace;
        Place endPlace;
        Time travelTime;
        int id;
        id = Integer.parseInt(logDatabase.getLastRow()[0]) + 1;

        while(true){
            try {
                OutputView.requestShippingInformation();

                String shippingInfoStr = InputView.inputShippingInformation();
                DeliveryRequestDto shippingInfo = transportParser.parse(shippingInfoStr);

                result = placeFindService.findPlaceOrSuggest(shippingInfo.startPlaceStr());
                startPlace = checkPlaceFindResult(result);
                result = placeFindService.findPlaceOrSuggest(shippingInfo.endPlaceStr());
                endPlace = checkPlaceFindResult(result);

                Integer cached = cache.getCachedTime(startPlace.getName(), endPlace.getName());
                if(cached != null) {
                    System.out.println("캐시 사용");
                    travelTime = new Time(cached);
                } else {
                    travelTime = transportService.predictTravelTime(startPlace, endPlace);
                    cache.putCachedTime(startPlace.getName(), endPlace.getName(), travelTime.getTotalMinutes());
                }

                Thread t = new Thread(new ShippingThread(id, travelTime));
                executor.submit(t);

                logDatabase.insert(Integer.toString(id), shippingInfo.nameStr(), startPlace.getName(),
                        endPlace.getName(), travelTime.getHour()+"시간 "+travelTime.getMinute()+"분");

                id++;
            } catch (Exception e) {
                System.out.println("예외 발생: " + e.getMessage());
                break;
            }
        }

        executor.shutdown();
    }

    private void setField(){
        transportService = new TransportService();
        placeRepo = new PlaceRepo(PlacesLoader.loadFromCsv(
                "src/main/resources/place.csv",
                "src/main/resources/position.csv"));
        transportParser = new TransportParser(placeRepo);
        placeFindService = new PlaceFindService(placeRepo);
        cache = new DeliveryTimeCache();
    }

    private Place checkPlaceFindResult(PlaceFindResult result){
        Place place = result.place();
        String inputName = result.inputName();
        if(result.status() == FindResultStatus.SUGGESTED){
            System.out.printf("%s을(를) 이름으로 갖는 장소를 찾을 수 없습니다.%n%s으로 수정하시겠습니까? (y/n)%n", inputName, place.getName());
            String yesOrNo;
            while(true){
                yesOrNo = InputView.inputYesOrNo();
                if(yesOrNo.equals("n") || yesOrNo.equals("N")){
                    throw new PlaceNotFoundException(inputName);
                } else if(yesOrNo.equals("y") || yesOrNo.equals("Y")){
                    return place;
                }
            }
        } else if(result.status() == FindResultStatus.NOT_FOUND){
            System.out.printf("%s을(를) 이름으로 갖는 장소를 찾을 수 없습니다.%n", inputName);
        }
        return place;
    }
}
