package mission;

import mission.domain.persistence.table.MapTable;
import mission.presentation.controller.LogisticsController;
import mission.service.MapInitializeService;
import mission.service.MoveCalculateService;
import mission.view.InputView;
import mission.view.OutputView;

public class Config {
    public enum csvDirectory{
        PLACE("place.csv"),
        POSITION("position.csv"),
        ROUTE("route.csv");

        String dir;

        csvDirectory(String dir){
            this.dir = dir;
        }

        public String get(){return dir;}
    }

    public LogisticsController LogisticsController(){
        return new LogisticsController(InputView(), OutputView(), MapInitializeService(), MoveCalculateService());
    }

    public InputView InputView(){
        return new InputView();
    }

    public OutputView OutputView(){
        return new OutputView();
    }

    public MapTable MapTable(){
        return MapTable.getInstance();
    }

    public MapInitializeService MapInitializeService(){
        return new MapInitializeService(MapTable());
    }

    public MoveCalculateService MoveCalculateService(){
        return new MoveCalculateService(MapTable());
    }
}
