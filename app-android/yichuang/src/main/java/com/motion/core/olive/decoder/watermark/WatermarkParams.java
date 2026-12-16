package com.motion.core.olive.decoder.watermark;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WatermarkParams {
    private WatermarkPattern mPattern = WatermarkPattern.PATTERN_NORMAL;
    private boolean mShowDevice = false;
    private boolean mShowLocation = false;
    private boolean mShowTime = false;
    private boolean mIsGrayImage = false;
    private WatermarkTextSize mTextSize = WatermarkTextSize.SMALL;
    private WatermarkPosition mPosition = WatermarkPosition.BOTTOM;
    private float[] mDisplayRect = new float[4];
    private int mRotation = 0;
    private double mLatitude = 0.0d;
    private double mLongitude = 0.0d;

    public WatermarkPattern getPattern() {
        return this.mPattern;
    }

    public void setPattern(WatermarkPattern pattern) {
        this.mPattern = pattern;
    }

    public boolean getShowDevice() {
        return this.mShowDevice;
    }

    public void setShowDevice(Boolean showDevice) {
        this.mShowDevice = showDevice.booleanValue();
    }

    public boolean getShowLocation() {
        return this.mShowLocation;
    }

    public void setShowLocation(boolean showLocation) {
        this.mShowLocation = showLocation;
    }

    public boolean getShowTime() {
        return this.mShowTime;
    }

    public void setShowTime(boolean showTime) {
        this.mShowTime = showTime;
    }

    public boolean isGrayImage() {
        return this.mIsGrayImage;
    }

    public void setIsGrayImage(boolean grayImage) {
        this.mIsGrayImage = grayImage;
    }

    public WatermarkTextSize getTextSize() {
        return this.mTextSize;
    }

    public void setTextSize(WatermarkTextSize textSize) {
        this.mTextSize = textSize;
    }

    public WatermarkPosition getPosition() {
        return this.mPosition;
    }

    public void setPosition(WatermarkPosition position) {
        this.mPosition = position;
    }

    public float[] getDisplayRect() {
        return this.mDisplayRect;
    }

    public void setDisplayRect(float[] displayRect) {
        this.mDisplayRect = displayRect;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public void setRotation(int rotation) {
        this.mRotation = rotation;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public void setLatitude(double latitude) {
        this.mLatitude = latitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public void setLongitude(double longitude) {
        this.mLongitude = longitude;
    }

    public boolean isFrameTypeWatermark() {
        switch (this.mPattern) {
            case PATTERN_FRAME:
            case PATTERN_LONELY_PLANET:
            case PATTERN_STREET:
            case PATTERN_COLOR:
            case PATTERN_SPRING_FESTIVAL:
                return true;
            default:
                return false;
        }
    }

    public boolean isFloatWatermark() {
        switch (this.mPattern) {
            case PATTERN_NORMAL:
            case PATTERN_PRIVACY:
                return true;
            default:
                return false;
        }
    }

    public String toString() {
        return "WatermarkParams(pattern=" + this.mPattern + ", showDevice=" + this.mShowDevice + ", showLocation=" + this.mShowLocation + ", showTime=" + this.mShowTime + ", isGrayImage=" + this.mIsGrayImage + ", textSize=" + this.mTextSize + ", position=" + this.mPosition + ", displayRect=" + this.mDisplayRect + ", rotation=" + this.mRotation + ", latitude=" + this.mLatitude + ", longitude=" + this.mLongitude + ")";
    }
}
