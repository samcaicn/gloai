package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextPieceGift {

    @SerializedName(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID)
    long giftId;

    @SerializedName("name_ref")
    PatternRef nameRef;

    public long getGiftId() {
        return this.giftId;
    }

    public void setGiftId(long j) {
        this.giftId = j;
    }

    public PatternRef getNameRef() {
        return this.nameRef;
    }

    public void setNameRef(PatternRef patternRef) {
        this.nameRef = patternRef;
    }
}
