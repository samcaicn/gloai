package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: OneKeyAuthDialogTitleConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/config/OneKeyAuthDialogTitleConfig;", "", "agreement", "Lcom/bytedance/android/livesdk/config/Agreement;", "oneKeyAuth", "Lcom/bytedance/android/livesdk/config/OneKeyAuth;", "passive", "Lcom/bytedance/android/livesdk/config/Passive;", "(Lcom/bytedance/android/livesdk/config/Agreement;Lcom/bytedance/android/livesdk/config/OneKeyAuth;Lcom/bytedance/android/livesdk/config/Passive;)V", "getAgreement", "()Lcom/bytedance/android/livesdk/config/Agreement;", "getOneKeyAuth", "()Lcom/bytedance/android/livesdk/config/OneKeyAuth;", "getPassive", "()Lcom/bytedance/android/livesdk/config/Passive;", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.az, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OneKeyAuthDialogTitleConfig {

    @SerializedName("agreement")
    private final Agreement a;

    @SerializedName("oneKeyAuth")
    private final OneKeyAuth b;

    @SerializedName("passive")
    private final Passive c;

    public OneKeyAuthDialogTitleConfig() {
        this(null, null, null, 7, null);
    }

    public OneKeyAuthDialogTitleConfig(Agreement agreement, OneKeyAuth oneKeyAuth, Passive passive) {
        kotlin.jvm.internal.l.d(agreement, "agreement");
        kotlin.jvm.internal.l.d(oneKeyAuth, "oneKeyAuth");
        kotlin.jvm.internal.l.d(passive, "passive");
        this.a = agreement;
        this.b = oneKeyAuth;
        this.c = passive;
    }

    public /* synthetic */ OneKeyAuthDialogTitleConfig(Agreement agreement, OneKeyAuth oneKeyAuth, Passive passive, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new Agreement(null, null, 3, null) : agreement, (i & 2) != 0 ? new OneKeyAuth(null, null, null, 7, null) : oneKeyAuth, (i & 4) != 0 ? new Passive(null, null, 3, null) : passive);
    }

    /* renamed from: a, reason: from getter */
    public final Agreement getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final OneKeyAuth getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final Passive getC() {
        return this.c;
    }
}
