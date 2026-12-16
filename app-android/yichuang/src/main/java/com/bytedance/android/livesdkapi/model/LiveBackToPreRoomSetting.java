package com.bytedance.android.livesdkapi.model;

import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveBackToPreRoomSetting {

    @SerializedName("enable_type")
    public int enableType;

    @SerializedName(ICronetClient.KEY_TOTAL_TIME)
    public int totalTime = 60;

    @SerializedName("delay_time")
    public int delayTime = 3;

    public boolean enableHourRank() {
        int i = this.enableType;
        return i == 1 || i == 3;
    }

    public boolean enableRoomNotify() {
        int i = this.enableType;
        return i == 2 || i == 3;
    }

    public boolean enable() {
        return enableRoomNotify() || enableHourRank();
    }
}
