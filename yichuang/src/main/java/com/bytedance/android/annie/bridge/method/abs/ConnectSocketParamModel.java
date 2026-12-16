package com.bytedance.android.annie.bridge.method.abs;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AbsConnectSocketMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/ConnectSocketParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IParamModel;", "()V", "header", "Lcom/google/gson/JsonObject;", "getHeader", "()Lcom/google/gson/JsonObject;", "setHeader", "(Lcom/google/gson/JsonObject;)V", "protocols", "", "", "getProtocols", "()Ljava/util/List;", "setProtocols", "(Ljava/util/List;)V", "url", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.abs.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ConnectSocketParamModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("url")
    private String f1071a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("header")
    private JsonObject f1072b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("protocols")
    private List<String> f1073c;

    /* renamed from: a, reason: from getter */
    public final String getF1071a() {
        return this.f1071a;
    }

    /* renamed from: b, reason: from getter */
    public final JsonObject getF1072b() {
        return this.f1072b;
    }

    public final List<String> c() {
        return this.f1073c;
    }
}
