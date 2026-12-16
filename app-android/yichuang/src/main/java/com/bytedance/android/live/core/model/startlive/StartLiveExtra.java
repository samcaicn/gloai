package com.bytedance.android.live.core.model.startlive;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: StartLiveExtra.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\n\u0010\u0005R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/core/model/startlive/StartLiveExtra;", "Lcom/bytedance/android/live/base/model/Extra;", "()V", "isPhoneBinded", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "liveAgreement", "getLiveAgreement", "liveAnswer", "getLiveAnswer", "realnameVerify", "", "getRealnameVerify", "()I", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StartLiveExtra extends Extra {

    @SerializedName("is_phone_binded")
    private final Boolean isPhoneBinded;

    @SerializedName("live_agreement")
    private final Boolean liveAgreement;

    @SerializedName("live_answer")
    private final Boolean liveAnswer;

    @SerializedName("realname_verify")
    private final int realnameVerify;

    /* renamed from: isPhoneBinded, reason: from getter */
    public final Boolean getIsPhoneBinded() {
        return this.isPhoneBinded;
    }

    public final Boolean getLiveAgreement() {
        return this.liveAgreement;
    }

    public final Boolean getLiveAnswer() {
        return this.liveAnswer;
    }

    public final int getRealnameVerify() {
        return this.realnameVerify;
    }
}
