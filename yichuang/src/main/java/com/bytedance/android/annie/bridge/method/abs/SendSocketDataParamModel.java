package com.bytedance.android.annie.bridge.method.abs;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AbsSendSocketDataMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/SendSocketDataParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IParamModel;", "()V", "data", "", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "dataType", "getDataType", "setDataType", "socketTaskID", "getSocketTaskID", "setSocketTaskID", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.abs.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SendSocketDataParamModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("socketTaskID")
    private String f1022a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("data")
    private String f1023b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("dataType")
    private String f1024c;

    /* renamed from: a, reason: from getter */
    public final String getF1022a() {
        return this.f1022a;
    }

    /* renamed from: b, reason: from getter */
    public final String getF1023b() {
        return this.f1023b;
    }

    /* renamed from: c, reason: from getter */
    public final String getF1024c() {
        return this.f1024c;
    }
}
