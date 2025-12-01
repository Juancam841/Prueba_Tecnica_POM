package models;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShopData {

    private String name;
    private String lastname;
    private String zip;

    public static List<ShopData> setData(DataTable table) {
        List<ShopData> data = new ArrayList<>();
        List<Map<String, String>> info = table.asMaps();
        for (Map<String, String> pointer : info) {
            data.add(new ObjectMapper().convertValue(pointer, ShopData.class));
        }
        return data;
    }

    public String getName() {
        return name;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("lastname")
    public String getLastname() {
        return lastname;
    }

    public String getZip() {
        return zip;
    }
}
