package com.bytedance.android.annie.bridge.method.abs;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AbsAppInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0004\n\u0002\b\u001e\u0018\u00002\u00020\u0001:\u0001EB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR \u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR \u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR \u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR \u0010'\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R \u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR \u00103\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R \u00106\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR \u00109\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\bR \u0010<\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0006\"\u0004\b>\u0010\bR \u0010?\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\bR \u0010B\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\b¨\u0006F"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/AppInfoResultModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "ac", "", "getAc", "()Ljava/lang/String;", "setAc", "(Ljava/lang/String;)V", "aid", "getAid", "setAid", CJOuterPayManager.KEY_APP_NAME, "getAppName", "setAppName", "appVersion", "getAppVersion", "setAppVersion", "code", "Lcom/bytedance/android/annie/bridge/method/abs/AppInfoResultModel$Code;", "getCode", "()Lcom/bytedance/android/annie/bridge/method/abs/AppInfoResultModel$Code;", "setCode", "(Lcom/bytedance/android/annie/bridge/method/abs/AppInfoResultModel$Code;)V", "containerVersion", "getContainerVersion", "setContainerVersion", "device_id", "getDevice_id", "setDevice_id", "idfa", "getIdfa", "setIdfa", "netType", "getNetType", "setNetType", "orientation", "getOrientation", "setOrientation", "screenHeight", "", "getScreenHeight", "()Ljava/lang/Number;", "setScreenHeight", "(Ljava/lang/Number;)V", "screenWidth", "getScreenWidth", "setScreenWidth", "sec_user_id", "getSec_user_id", "setSec_user_id", "start_time", "getStart_time", "setStart_time", "updateVersionCode", "getUpdateVersionCode", "setUpdateVersionCode", "user_id", "getUser_id", "setUser_id", "versionCode", "getVersionCode", "setVersionCode", "version_code", "getVersion_code", "setVersion_code", "webcast_sdk_version", "getWebcast_sdk_version", "setWebcast_sdk_version", "Code", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.abs.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AppInfoResultModel implements IResultModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("container_version")
    private String f1058a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("code")
    private a f1059b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("aid")
    private String f1060c;

    @SerializedName(CJOuterPayManager.KEY_APP_NAME)
    private String d;

    @SerializedName("appVersion")
    private String e;

    @SerializedName("device_id")
    private String f;

    @SerializedName("netType")
    private String g;

    @SerializedName("user_id")
    private String h;

    @SerializedName("sec_user_id")
    private String i;

    @SerializedName("orientation")
    private String j;

    @SerializedName("screenHeight")
    private Number k;

    @SerializedName("screenWidth")
    private Number l;

    @SerializedName("ac")
    private String m;

    @SerializedName("version_code")
    private String n;

    @SerializedName("versionCode")
    private String o;

    @SerializedName("idfa")
    private String p;

    @SerializedName("updateVersionCode")
    private String q;

    @SerializedName("webcast_sdk_version")
    private String r;

    @SerializedName("start_time")
    private Number s;

    public final void a(String str) {
        this.f1058a = str;
    }

    public final void a(a aVar) {
        this.f1059b = aVar;
    }

    public final void b(String str) {
        this.f1060c = str;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.g = str;
    }

    public final void e(String str) {
        this.n = str;
    }

    public final void f(String str) {
        this.o = str;
    }

    public final void g(String str) {
        this.r = str;
    }

    /* compiled from: AbsAppInfoMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/AppInfoResultModel$Code;", "", "Lcom/bytedance/android/annie/bridge/method/abs/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.abs.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a implements IResultCode {
        Success(1),
        Failed(0);

        private final int d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.d = i;
        }

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        /* renamed from: a, reason: from getter */
        public int getD() {
            return this.d;
        }
    }
}
