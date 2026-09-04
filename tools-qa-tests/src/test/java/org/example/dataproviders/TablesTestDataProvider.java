package org.example.dataproviders;

import org.example.data.TestData;
import org.example.data.schemas.RowTableTestSchema;
import org.testng.annotations.DataProvider;

import java.util.List;

public class TablesTestDataProvider {

    @DataProvider(name = "tablesTestData")
    public static Object[][] getTablesTestData() {
        List<RowTableTestSchema> tablesTestSchemas = TestData.getInstance().getTablesTestSchemas().rows();

        return tablesTestSchemas.stream()
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }
}
