package com.paras.journalApp.api.response;

//private class WeatherResponse {
//}

// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class WeatherResponse{
    private Current current;


    @Getter
    @Setter
    public class Current{
        private int temperature;
        private List<String> weather_descriptions;
        private int feelslike;
    }

}

