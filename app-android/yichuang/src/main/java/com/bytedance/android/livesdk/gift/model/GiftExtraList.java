package com.bytedance.android.livesdk.gift.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftExtraList {

    @SerializedName("gift_extra")
    List<GiftExtraInfo> giftExtras = new ArrayList();

    public List<GiftExtraInfo> getGiftExtras() {
        return this.giftExtras;
    }
}
