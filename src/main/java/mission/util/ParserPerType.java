package mission.util;

import java.util.function.Function;
import mission.domain.Time;

public enum ParserPerType {
    STRING(String::toString),
    INT(Integer::parseInt),
    DOUBLE(Double::parseDouble),
    TIME(Time::parseFromString);

    Function<String, ?> parser;

    ParserPerType(Function<String, ?> parser){
        this.parser = parser;
    }

    public Function<String, ?> get(){
        return parser;
    }

}
