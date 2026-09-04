package org.example.pageobjects.pages;

import org.example.elements.Input;
import org.example.elements.IntSlider;
import org.example.forms.BaseForm;

public class SliderPage extends BaseForm {
    private static final String sliderLocator = "//input[contains(@class, 'range-slider')]";
    private final IntSlider slider = new IntSlider(sliderLocator, "Slider");
    private final Input sliderValueLabel = new Input("//input[@id='sliderValue']", "Slider value label");

    public SliderPage() {
        super(sliderLocator, "Slider Page");
    }

    public int getSliderValue() {
        return Integer.parseInt(sliderValueLabel.getValue());
    }

    public void setSliderValue(int targetValue) {
        slider.setValue(targetValue);
    }
}
