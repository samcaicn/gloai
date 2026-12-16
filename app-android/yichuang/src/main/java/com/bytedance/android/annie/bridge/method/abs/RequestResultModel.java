package com.bytedance.android.annie.bridge.method.abs;

import androidx.core.app.NotificationCompat;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AbsRequestMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010'\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 ¨\u0006+"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "cacheCode", "", "getCacheCode", "()Ljava/lang/Number;", "setCacheCode", "(Ljava/lang/Number;)V", "clientCode", "getClientCode", "setClientCode", "code", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel$Code;", "getCode", "()Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel$Code;", "setCode", "(Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel$Code;)V", "header", "Lcom/google/gson/JsonObject;", "getHeader", "()Lcom/google/gson/JsonObject;", "setHeader", "(Lcom/google/gson/JsonObject;)V", "httpCode", "getHttpCode", "setHttpCode", NotificationCompat.CATEGORY_MESSAGE, "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "response", "", "getResponse", "()Ljava/lang/Object;", "setResponse", "(Ljava/lang/Object;)V", "responseType", "getResponseType", "setResponseType", "Code", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.abs.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RequestResultModel implements IResultModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("code")
    private a f1106a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
    private String f1107b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("clientCode")
    private Number f1108c;

    @SerializedName("httpCode")
    private Number d;

    @SerializedName("header")
    private JsonObject e;

    @SerializedName("response")
    private Object f;

    @SerializedName("responseType")
    private String g;

    @SerializedName("cacheCode")
    private Number h;

    public final void a(a aVar) {
        this.f1106a = aVar;
    }

    public final void a(String str) {
        this.f1107b = str;
    }

    public final void a(Number number) {
        this.f1108c = number;
    }

    public final void b(Number number) {
        this.d = number;
    }

    public final void a(JsonObject jsonObject) {
        this.e = jsonObject;
    }

    public final void a(Object obj) {
        this.f = obj;
    }

    public final void b(String str) {
        this.g = str;
    }

    /* compiled from: AbsRequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel$Code;", "", "Lcom/bytedance/android/annie/bridge/method/abs/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "InvalidParam", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.abs.z$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a implements IResultCode {
        Success(1),
        Failed(0),
        InvalidParam(-3);

        private final int e;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.e = i;
        }

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        /* renamed from: a, reason: from getter */
        public int getD() {
            return this.e;
        }
    }
}
