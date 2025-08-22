package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.RegisterData;
import org.testng.annotations.DataProvider;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonUtils {

    @DataProvider(name = "RegistrationDataFromJson")
    public Object[][] getRegistrationDataFromJson() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("src/test/resources/RegisterUser.json");
        List<RegisterData> dataList = mapper.readValue(file, new TypeReference<List<RegisterData>>() {});
        Object[][] data = new Object[dataList.size()][1];

        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i);
        }

        return data;
    }
}
