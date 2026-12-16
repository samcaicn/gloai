package com.bytedance.android.livesdk.config;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: OneKeyAuthDialogTitleConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/config/Agreement;", "", "button", "", IHostAction.BUNDLE_TITLE, "(Ljava/lang/String;Ljava/lang/String;)V", "getButton", "()Ljava/lang/String;", "getTitle", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class Agreement {

    @SerializedName("button")
    private final String a;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private final String b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Agreement() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.config.Agreement.<init>():void");
    }

    public Agreement(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "button");
        kotlin.jvm.internal.l.d(str2, IHostAction.BUNDLE_TITLE);
        this.a = str;
        this.b = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public /* synthetic */ Agreement(String str, String str2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "同意并继续" : str, (i & 2) != 0 ? "授权协议" : str2);
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }
}
