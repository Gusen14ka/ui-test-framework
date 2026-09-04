package org.example.data;

import lombok.AccessLevel;
import lombok.Getter;
import org.example.data.schemas.AlertsTestSchema;
import org.example.data.schemas.IframeTestSchema;
import org.example.data.schemas.SliderProgressBarTestSchema;
import org.example.data.schemas.TablesTestSchema;
import org.example.utils.JsonUtility;

@Getter
public class TestData {
    @Getter(AccessLevel.NONE)
    private static final String DATA_FILE_PATH = "testData.json";

    @Getter(AccessLevel.NONE)
    private static TestData testData;

    private AlertsTestSchema alertsTestSchema;
    private IframeTestSchema iframeTestSchema;
    private TablesTestSchema tablesTestSchemas;
    private SliderProgressBarTestSchema sliderProgressBarTestSchema;

    private TestData() {
        JsonUtility.readTo(this, DATA_FILE_PATH);
    }

    public static TestData getInstance() {
        if (testData == null) {
            testData = new TestData();
        }
        return testData;
    }
}
