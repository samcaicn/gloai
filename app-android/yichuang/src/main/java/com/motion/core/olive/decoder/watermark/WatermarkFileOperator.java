package com.motion.core.olive.decoder.watermark;

import android.graphics.RectF;
import android.util.Log;
import android.util.Size;
import com.motion.core.olive.decoder.fileextender.FileExtender;
import com.motion.core.olive.decoder.watermark.masterextend.AiWatermarkFileExtendInfo;
import com.motion.core.utils.ByteOrderedDataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WatermarkFileOperator {
    private static final int DISPLAY_RECT_SIZE = 4;
    private static final int POSITION_HEIGHT = 3;
    private static final int POSITION_WIDTH = 2;
    private static final int POSITION_X = 0;
    private static final int POSITION_Y = 1;
    private static final String TAG = "WatermarkFileOperator";
    private static final float WATERMARK_PARAMS_VERSION_1_1 = 1.1f;
    private static final float WATERMARK_PARAMS_VERSION_1_2 = 1.2f;
    private static final int WATERMARK_PATTERN_COLOR = 8;
    private static final int WATERMARK_PATTERN_FRAME = 1;
    private static final int WATERMARK_PATTERN_LONELY_PLANET = 3;
    private static final int WATERMARK_PATTERN_NORMAL = 0;
    private static final int WATERMARK_PATTERN_PRIVACY = 101;
    private static final int WATERMARK_PATTERN_SPRING_FESTIVAL = 102;
    private static final int WATERMARK_PATTERN_STREET = 2;
    private static final int WATERMARK_POSITION_BOTTOM = 3;
    private static final int WATERMARK_POSITION_CENTER = 2;
    private static final int WATERMARK_POSITION_LEFT_BOTTOM = 1;
    private static final int WATERMARK_POSITION_LEFT_TOP = 0;
    private static final int WATERMARK_POSITION_RIGHT_BOTTOM = 5;
    private static final int WATERMARK_POSITION_RIGHT_TOP = 4;
    private static final int WATERMARK_TEXT_SIZE_LARGE = 2;
    private static final int WATERMARK_TEXT_SIZE_MEDIUM = 1;
    private static final int WATERMARK_TEXT_SIZE_SMALL = 0;
    private static final float ZERO = 0.0f;

    public static WatermarkParams getWatermarkParams(String path) {
        FileExtender fileExtender = new FileExtender();
        if (fileExtender.setDataSource(path)) {
            byte[] watermarkData = fileExtender.getWatermarkData();
            return getWatermarkParams(watermarkData);
        }
        return null;
    }

    public static WatermarkParams getWatermarkParams(byte[] watermarkData) {
        int degree;
        double lat;
        double lng;
        if (watermarkData != null) {
            try {
                ByteOrderedDataInputStream stream = new ByteOrderedDataInputStream(new ByteArrayInputStream(watermarkData), ByteOrder.LITTLE_ENDIAN);
                try {
                    float versionValue = stream.readFloat();
                    int patternValue = stream.readInt();
                    boolean showDeviceValue = stream.readBoolean();
                    boolean showLocationValue = stream.readBoolean();
                    boolean showTimeValue = stream.readBoolean();
                    stream.skipBytes(1);
                    int textSizeValue = stream.readInt();
                    int positionValue = stream.readInt();
                    float[] displayRectValue = {stream.readFloat(), stream.readFloat(), stream.readFloat(), stream.readFloat()};
                    int rotationValue = stream.readInt();
                    double latitudeValue = stream.readDouble();
                    double longitudeValue = stream.readDouble();
                    if (versionValue < 1.1f) {
                        degree = 0;
                    } else {
                        degree = rotationValue;
                    }
                    if (versionValue < WATERMARK_PARAMS_VERSION_1_2) {
                        lat = 0.0d;
                        lng = 0.0d;
                    } else {
                        lat = latitudeValue;
                        lng = longitudeValue;
                    }
                    WatermarkPattern pattern = getWatermarkPattern(patternValue);
                    WatermarkTextSize textSize = getWatermarkTextSize(textSizeValue);
                    WatermarkPosition position = getWatermarkPosition(positionValue);
                    WatermarkParams watermarkParams = new WatermarkParams();
                    watermarkParams.setPattern(pattern);
                    watermarkParams.setShowDevice(Boolean.valueOf(showDeviceValue));
                    watermarkParams.setShowLocation(showLocationValue);
                    watermarkParams.setShowTime(showTimeValue);
                    watermarkParams.setTextSize(textSize);
                    watermarkParams.setPosition(position);
                    watermarkParams.setDisplayRect(displayRectValue);
                    watermarkParams.setRotation(degree);
                    watermarkParams.setLatitude(lat);
                    watermarkParams.setLongitude(lng);
                    stream.close();
                    return watermarkParams;
                } finally {
                }
            } catch (IOException e) {
                Log.e(TAG, "getWatermarkParams: error " + e.getMessage());
                return null;
            }
        } else {
            return null;
        }
    }

    private static WatermarkPattern getWatermarkPattern(int pattenValue) {
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        switch (pattenValue) {
            case 0:
                WatermarkPattern pattern = WatermarkPattern.PATTERN_NORMAL;
                return pattern;
            case 1:
                WatermarkPattern pattern2 = WatermarkPattern.PATTERN_FRAME;
                return pattern2;
            case 2:
                WatermarkPattern pattern3 = WatermarkPattern.PATTERN_STREET;
                return pattern3;
            case 3:
                WatermarkPattern pattern4 = WatermarkPattern.PATTERN_LONELY_PLANET;
                return pattern4;
            case 8:
                WatermarkPattern pattern5 = WatermarkPattern.PATTERN_COLOR;
                return pattern5;
            case 101:
                WatermarkPattern pattern6 = WatermarkPattern.PATTERN_PRIVACY;
                return pattern6;
            case 102:
                WatermarkPattern pattern7 = WatermarkPattern.PATTERN_SPRING_FESTIVAL;
                return pattern7;
            default:
                WatermarkPattern pattern8 = WatermarkPattern.PATTERN_NORMAL;
                return pattern8;
        }
    }

    private static WatermarkTextSize getWatermarkTextSize(int textSizeValue) {
        WatermarkTextSize watermarkTextSize = WatermarkTextSize.MEDIUM;
        switch (textSizeValue) {
            case 0:
                WatermarkTextSize textSize = WatermarkTextSize.SMALL;
                return textSize;
            case 1:
                WatermarkTextSize textSize2 = WatermarkTextSize.MEDIUM;
                return textSize2;
            case 2:
                WatermarkTextSize textSize3 = WatermarkTextSize.LARGE;
                return textSize3;
            default:
                WatermarkTextSize textSize4 = WatermarkTextSize.MEDIUM;
                return textSize4;
        }
    }

    private static WatermarkPosition getWatermarkPosition(int positionValue) {
        WatermarkPosition watermarkPosition = WatermarkPosition.LEFT_BOTTOM;
        switch (positionValue) {
            case 0:
                WatermarkPosition position = WatermarkPosition.LEFT_TOP;
                return position;
            case 1:
                WatermarkPosition position2 = WatermarkPosition.LEFT_BOTTOM;
                return position2;
            case 2:
                WatermarkPosition position3 = WatermarkPosition.CENTER;
                return position3;
            case 3:
                WatermarkPosition position4 = WatermarkPosition.BOTTOM;
                return position4;
            case 4:
                WatermarkPosition position5 = WatermarkPosition.RIGHT_TOP;
                return position5;
            case 5:
                WatermarkPosition position6 = WatermarkPosition.RIGHT_BOTTOM;
                return position6;
            default:
                WatermarkPosition position7 = WatermarkPosition.LEFT_BOTTOM;
                return position7;
        }
    }

    public static RectF packDisplayRect(float[] array, Size photoSize) {
        if (array.length >= 4) {
            float x = array[0];
            float y = array[1];
            float watermarkWidth = array[2];
            float watermarkHeight = array[3];
            float height = photoSize != null ? photoSize.getHeight() : y + watermarkHeight;
            return new RectF(x, (height - y) - watermarkHeight, x + watermarkWidth, height - y);
        }
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static AiWatermarkFileExtendInfo getAiMasterWatermarkExtInfo(byte[] masterWatermarkData) {
        if (masterWatermarkData != null) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(masterWatermarkData).order(ByteOrder.LITTLE_ENDIAN);
            return AiWatermarkFileExtendInfo.buildFromByteBuffer(byteBuffer);
        }
        return null;
    }
}
