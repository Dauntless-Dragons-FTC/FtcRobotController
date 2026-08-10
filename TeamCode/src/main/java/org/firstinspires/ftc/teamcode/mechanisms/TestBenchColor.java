package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class TestBenchColor {

    NormalizedColorSensor colorSensor;
    public enum DetectedColor {
        RED,
        BLUE,
        YELLOW,
        UNKNOWN
    }

    public void init (HardwareMap haMap) {
        colorSensor = haMap.get(NormalizedColorSensor.class, "sensor_color_distance");
        colorSensor.setGain(8);
    }

    public DetectedColor getDetectedColor(Telemetry telemetry) {
        NormalizedRGBA colors = colorSensor.getNormalizedColors();

        float normRed, normGreen, normBlue;
        normRed = colors.red / colors.alpha;
        normGreen = colors.green / colors.alpha;
        normBlue = colors.blue / colors.alpha;

        telemetry.addData("Red", normRed);
        telemetry.addData("Green", normGreen);
        telemetry.addData("Blue", normBlue);

        /*
        Red = <0.7, >.3, >.3
        Blue = <0.8, >.5, >.5
        Yellow = <1, <1, >.5
         */

        if(normRed > 0.7 && normGreen < 0.5 && normBlue < 0.5){
            return DetectedColor.RED;
        } else if (normBlue > 0.8 && normGreen < 0.5 && normRed < 0.5) {
            return DetectedColor.BLUE;
        } else if (normGreen > 1 && normRed > 1 && normBlue < 0.6) {
            return DetectedColor.YELLOW;
        }else{
            return DetectedColor.UNKNOWN;
        }
    }
}
