package com.bytedance.android.live.base.model.follow;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ScheduledLiveItem {

    @SerializedName(CJOuterPayManager.KEY_AVATAR)
    public ImageModel avatar;

    @SerializedName("open_id")
    public String userId = "";

    @SerializedName("union_id")
    public String unionId = "";

    @SerializedName("scheduled_text")
    public String scheduledText = "";

    @SerializedName("nickname")
    public String nickName = "";
}
