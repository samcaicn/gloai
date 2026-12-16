package com.bytedance.android.livesdk.chatroom.model.interact;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UpdateLinkTypeResponse {

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    public boolean isValid() {
        return (TextUtils.isEmpty(this.rtcExtInfo) || TextUtils.isEmpty(this.liveCoreExtInfo)) ? false : true;
    }
}
