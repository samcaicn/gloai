package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StreamUrlExtra implements Serializable {
    private static final int DEFAULT_DEFAULT_BITRATE = 500;
    private static final int DEFAULT_FPS = 15;
    private static final int DEFAULT_HEIGHT = 640;
    private static final int DEFAULT_MAX_BITRATE = 800;
    private static final int DEFAULT_MIN_BITRATE = 200;
    private static final int DEFAULT_PREVIEW_HEIGHT = 1280;
    private static final int DEFAULT_PREVIEW_WIDTH = 720;
    private static final int DEFAULT_PROFILE = 1;
    private static final int DEFAULT_WIDTH = 360;

    @SerializedName("bitrate_adapt_strategy")
    int bitrateAdaptStrategy;

    @SerializedName("roi")
    boolean isRoi;

    @SerializedName("sw_roi")
    boolean isSwRoi;
    private int previewHeight;
    private int previewWidth;

    @SerializedName("super_resolution")
    SrConfig srConfig;

    @SerializedName("height")
    int height = DEFAULT_HEIGHT;

    @SerializedName("width")
    int width = DEFAULT_WIDTH;

    @SerializedName(IPerformanceManager.Stall.fps)
    int fps = 15;

    @SerializedName("max_bitrate")
    int maxBitrate = 800;

    @SerializedName("min_bitrate")
    int minBitrate = 200;

    @SerializedName("default_bitrate")
    int defaultBitrate = 500;

    @SerializedName("anchor_interact_profile")
    int anchorInteractProfile = 0;

    @SerializedName("audience_interact_profile")
    int audienceInteractProfile = 0;

    @SerializedName("hardware_encode")
    boolean hardwareEncode = false;

    @SerializedName("video_profile")
    int profile = 1;

    @SerializedName("h265_enable")
    boolean enableH265 = false;

    @SerializedName("gop_sec")
    float gopSec = 2.0f;

    @SerializedName("bframe_enable")
    boolean enableBFrame = true;

    public int getHeight() {
        if (this.height == 0) {
            this.height = DEFAULT_HEIGHT;
        }
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        if (this.width == 0) {
            this.width = DEFAULT_WIDTH;
        }
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getMinBitrate() {
        if (this.minBitrate == 0) {
            this.minBitrate = 200;
        }
        return this.minBitrate;
    }

    public void setMinBitrate(int i) {
        this.minBitrate = i;
    }

    public int getDefaultBitrate() {
        if (this.defaultBitrate == 0) {
            this.defaultBitrate = 500;
        }
        return this.defaultBitrate;
    }

    public void setDefaultBitrate(int i) {
        this.defaultBitrate = i;
    }

    public int getMaxBitrate() {
        if (this.maxBitrate == 0) {
            this.maxBitrate = (getDefaultBitrate() * 2) - getMinBitrate();
        }
        return this.maxBitrate;
    }

    public void setMaxBitrate(int i) {
        this.maxBitrate = i;
    }

    public int getFPS() {
        if (this.fps == 0) {
            this.fps = 15;
        }
        return this.fps;
    }

    public void setFPS(int i) {
        this.fps = i;
    }

    public void setAnchorInteractProfile(int i) {
        this.anchorInteractProfile = i;
    }

    public int getAnchorInteractProfile() {
        return this.anchorInteractProfile;
    }

    public int getAudienceInteractProfile() {
        return this.audienceInteractProfile;
    }

    public void setAudienceInteractProfile(int i) {
        this.audienceInteractProfile = i;
    }

    public int getPreviewWidth() {
        int i = this.previewWidth;
        return i == 0 ? DEFAULT_PREVIEW_WIDTH : i;
    }

    public int getPreviewHeight() {
        int i = this.previewHeight;
        return i == 0 ? DEFAULT_PREVIEW_HEIGHT : i;
    }

    public int getProfile() {
        return this.profile;
    }

    public void setProfile(int i) {
        this.profile = i;
    }

    public boolean isHardwareEncode() {
        return this.hardwareEncode;
    }

    public void setHardwareEncode(boolean z) {
        this.hardwareEncode = z;
    }

    public int getBitrateAdaptStrategy() {
        return this.bitrateAdaptStrategy;
    }

    @SerializedName("bitrate_adapt_strategy")
    public void setBitrateAdaptStrategy(int i) {
        this.bitrateAdaptStrategy = i;
    }

    public boolean isRoi() {
        return this.isRoi;
    }

    @SerializedName("roi")
    public void setRoi(boolean z) {
        this.isRoi = z;
    }

    public boolean isSwRoi() {
        return this.isSwRoi;
    }

    @SerializedName("sw_roi")
    public void setSwRoi(boolean z) {
        this.isSwRoi = z;
    }

    public void setSrConfig(SrConfig srConfig) {
        this.srConfig = srConfig;
    }

    public SrConfig getSrConfig() {
        return this.srConfig;
    }

    public boolean isEnableH265() {
        return this.enableH265;
    }

    @SerializedName("h265_enable")
    public void setEnableH265(boolean z) {
        this.enableH265 = z;
    }

    public float getGopSec() {
        return this.gopSec;
    }

    @SerializedName("gop_sec")
    public void setGopSec(float f) {
        this.gopSec = f;
    }

    public boolean isEnableBFrame() {
        return this.enableBFrame;
    }

    @SerializedName("bframe_enable")
    public void setEnableBFrame(boolean z) {
        this.enableBFrame = z;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SrConfig {

        @SerializedName("antialiasing")
        public boolean antiAlias;

        @SerializedName("enable")
        public boolean enabled;

        @SerializedName("strength")
        public int strength;

        public SrConfig() {
            this(false, false, 0);
        }

        public SrConfig(boolean z, boolean z2, int i) {
            this.enabled = z;
            this.antiAlias = z2;
            this.strength = i;
        }
    }
}
