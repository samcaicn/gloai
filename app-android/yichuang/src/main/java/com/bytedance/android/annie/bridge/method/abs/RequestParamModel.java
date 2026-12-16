package com.bytedance.android.annie.bridge.method.abs;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AbsRequestMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000eR \u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R \u0010\"\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\"\u0010%\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001a¨\u0006("}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IParamModel;", "()V", "body", "Lcom/google/gson/JsonElement;", "getBody", "()Lcom/google/gson/JsonElement;", "setBody", "(Lcom/google/gson/JsonElement;)V", "header", "Lcom/google/gson/JsonObject;", "getHeader", "()Lcom/google/gson/JsonObject;", "setHeader", "(Lcom/google/gson/JsonObject;)V", "method", "", "getMethod", "()Ljava/lang/String;", "setMethod", "(Ljava/lang/String;)V", "needCommonParams", "", "getNeedCommonParams", "()Ljava/lang/Boolean;", "setNeedCommonParams", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "params", "getParams", "setParams", "responseType", "getResponseType", "setResponseType", "url", "getUrl", "setUrl", "usePrefetch", "getUsePrefetch", "setUsePrefetch", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.abs.y, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RequestParamModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("url")
    private String f1103a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("method")
    private String f1104b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("header")
    private JsonObject f1105c;

    @SerializedName("body")
    private JsonElement d;

    @SerializedName("responseType")
    private String e;

    @SerializedName("params")
    private JsonObject f;

    @SerializedName("usePrefetch")
    private Boolean g;

    @SerializedName("needCommonParams")
    private Boolean h;

    /* renamed from: a, reason: from getter */
    public final String getF1103a() {
        return this.f1103a;
    }

    public final void a(String str) {
        this.f1103a = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getF1104b() {
        return this.f1104b;
    }

    public final void b(String str) {
        this.f1104b = str;
    }

    /* renamed from: c, reason: from getter */
    public final JsonObject getF1105c() {
        return this.f1105c;
    }

    /* renamed from: d, reason: from getter */
    public final JsonElement getD() {
        return this.d;
    }

    public final void c(String str) {
        this.e = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final JsonObject getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getG() {
        return this.g;
    }

    public final void a(Boolean bool) {
        this.h = bool;
    }

    /* renamed from: h, reason: from getter */
    public final Boolean getH() {
        return this.h;
    }
}
