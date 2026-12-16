package com.bytedance.android.livesdk.live.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class Camera2AB {

    @SerializedName("camera_hw_level")
    private int cameraHWLevel;

    @SerializedName("camera_type")
    private int cameraType;

    public Camera2AB() {
        this.cameraType = 1;
        this.cameraHWLevel = 0;
    }

    public Camera2AB(int i, int i2) {
        this.cameraType = 1;
        this.cameraHWLevel = 0;
        this.cameraType = i;
        this.cameraHWLevel = i2;
    }

    public int getCameraType() {
        return this.cameraType;
    }

    public void setCameraType(int i) {
        this.cameraType = i;
    }

    public int getCameraHWLevel() {
        return this.cameraHWLevel;
    }

    public void setCameraHWLevel(int i) {
        this.cameraHWLevel = i;
    }
}
