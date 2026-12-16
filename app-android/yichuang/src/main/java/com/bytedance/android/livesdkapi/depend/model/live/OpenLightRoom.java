package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenLightRoom {

    @SerializedName("open_room_id")
    public String open_room_id;

    @SerializedName(IPerformanceManager.Params.room_id)
    public long room_id;

    @SerializedName("rtmp_pull_url")
    public String rtmp_pull_url;

    @SerializedName("rtmp_push_url")
    public String rtmp_push_url;
}
