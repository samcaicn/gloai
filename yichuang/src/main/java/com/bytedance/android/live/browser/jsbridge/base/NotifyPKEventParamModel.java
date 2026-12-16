package com.bytedance.android.live.browser.jsbridge.base;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AbsNotifyPKEventMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/NotifyPKEventParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/IParamModel;", "()V", "eventName", "", "getEventName", "()Ljava/lang/Integer;", "setEventName", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "extra", "Lcom/google/gson/JsonObject;", "getExtra", "()Lcom/google/gson/JsonObject;", "setExtra", "(Lcom/google/gson/JsonObject;)V", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.b.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NotifyPKEventParamModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("eventName")
    private Integer f2545a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("extra")
    private JsonObject f2546b;

    /* renamed from: a, reason: from getter */
    public final Integer getF2545a() {
        return this.f2545a;
    }

    /* renamed from: b, reason: from getter */
    public final JsonObject getF2546b() {
        return this.f2546b;
    }
}
