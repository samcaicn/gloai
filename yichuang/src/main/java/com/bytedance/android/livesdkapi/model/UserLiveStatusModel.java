package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UserLiveStatusModel {

    @SerializedName("live_status")
    public int liveStatus;

    @SerializedName("open_user_id")
    public String openUserId;

    @SerializedName(IPerformanceManager.Params.room_id)
    public long roomId;

    @SerializedName("room_id_str")
    public String room_id_str;

    public String toString() {
        return "UserLiveStatusModel{openUserId='" + this.openUserId + "', roomId=" + this.roomId + ", liveStatus=" + this.liveStatus + ", room_id_str='" + this.room_id_str + '\'';
    }
}
