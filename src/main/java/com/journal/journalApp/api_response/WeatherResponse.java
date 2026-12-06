//package com.journal.journalApp.api_response;
//
//
//import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.util.List;
//
//// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
//// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
///* ObjectMapper om = new ObjectMapper();
//Root root = om.readValue(myJsonString, Root.class); */
//@Getter
//@Setter
//public class WeatherResponse{
//    private Request request;
//    private Location location;
//    private Current current;
//
//    @Getter
//    @Setter
//    public class AirQuality{
//        private String co;
//        private String no2;
//        private String o3;
//        private String so2;
//        private String pm2_5;
//        private String pm10;
//        @JsonProperty("us-epa-index")
//        private String usEpaIndex;
//        @JsonProperty("gb-defra-index")
//        private String gbDefraIndex;
//    }
//
//    @Getter
//    @Setter
//    public class Current{
//        private String observation_time;
//        private int temperature;
//        private int weather_code;
//        private List<String> weather_icons;
//        private List<String> weather_descriptions;
//        private AirQuality air_quality;
//        private int wind_speed;
//        private int wind_degree;
//        private String wind_dir;
//        private int pressure;
//        private int precip;
//        private int humidity;
//        private int cloudcover;
//        private int feelslike;
//        private int uv_index;
//        private int visibility;
//        private String is_day;
//    }
//    @Getter
//    @Setter
//    public class Location{
//        private String name;
//        private String country;
//        private String region;
//        private String lat;
//        private String lon;
//        private String timezone_id;
//        private String localtime;
//        private int localtime_epoch;
//        private String utc_offset;
//    }
//    @Getter
//    @Setter
//    public class Request{
//        private String type;
//        private String query;
//        private String language;
//        private String unit;
//    }
//}
//
//


package com.journal.journalApp.api_response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WeatherResponse {

    private Request request;
    private Location location;
    private Current current;

    @Getter
    @Setter
    public static class AirQuality {
        private String co;
        private String no2;
        private String o3;
        private String so2;
        private String pm2_5;
        private String pm10;

        @JsonProperty("us-epa-index")
        private String usEpaIndex;

        @JsonProperty("gb-defra-index")
        private String gbDefraIndex;
    }

    @Getter
    @Setter
    public static class Current {
        private String observation_time;
        private int temperature;
        private int weather_code;
        private List<String> weather_icons;
        private List<String> weather_descriptions;
        private AirQuality air_quality;
        private int wind_speed;
        private int wind_degree;
        private String wind_dir;
        private int pressure;
        private int precip;
        private int humidity;
        private int cloudcover;
        private int feelslike;
        private int uv_index;
        private int visibility;
        private String is_day;
    }

    @Getter
    @Setter
    public static class Location {
        private String name;
        private String country;
        private String region;
        private String lat;
        private String lon;
        private String timezone_id;
        private String localtime;
        private int localtime_epoch;
        private String utc_offset;
    }

    @Getter
    @Setter
    public static class Request {
        private String type;
        private String query;
        private String language;
        private String unit;
    }
}

//
//
//
