package utilities;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.opencsv.CSVReader;

public class TestData {
    public static List<String[]> readCsv(String filename){
        try {
            InputStream inputStream=TestData.class.getClassLoader().getResourceAsStream(filename);
            if(inputStream==null){
                throw new RuntimeException("csv file not found: "+filename);
            }
            try(CSVReader reader=new CSVReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))){
                return reader.readAll();
            }
        }
        catch (Exception e){
            throw new RuntimeException("unable to read csv file",e);
        }
    }
}
