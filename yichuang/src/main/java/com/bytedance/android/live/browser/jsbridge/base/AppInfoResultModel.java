package com.bytedance.android.live.browser.jsbridge.base;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsAppInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0004\n\u0002\b!\u0018\u00002\u00020\u0001:\u0001TB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR \u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR \u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR \u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001e\u00100\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR \u00103\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R \u00109\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00106\"\u0004\b;\u00108R\u001e\u0010<\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0006\"\u0004\b>\u0010\bR \u0010?\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\bR \u0010B\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00106\"\u0004\bD\u00108R \u0010E\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\bR \u0010H\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0006\"\u0004\bJ\u0010\bR \u0010K\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0006\"\u0004\bM\u0010\bR \u0010N\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\bR \u0010Q\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0006\"\u0004\bS\u0010\b¨\u0006U"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/AppInfoResultModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultModel;", "()V", "ac", "", "getAc", "()Ljava/lang/String;", "setAc", "(Ljava/lang/String;)V", "aid", "getAid", "setAid", CJOuterPayManager.KEY_APP_NAME, "getAppName", "setAppName", "appVersion", "getAppVersion", "setAppVersion", "code", "Lcom/bytedance/android/live/browser/jsbridge/base/AppInfoResultModel$Code;", "getCode", "()Lcom/bytedance/android/live/browser/jsbridge/base/AppInfoResultModel$Code;", "setCode", "(Lcom/bytedance/android/live/browser/jsbridge/base/AppInfoResultModel$Code;)V", "deviceBrand", "getDeviceBrand", "setDeviceBrand", "devicePlatform", "getDevicePlatform", "setDevicePlatform", "deviceType", "getDeviceType", "setDeviceType", "device_id", "getDevice_id", "setDevice_id", "idfa", "getIdfa", "setIdfa", "netType", "getNetType", "setNetType", "openId", "getOpenId", "setOpenId", "orientation", "getOrientation", "setOrientation", "osVersion", "getOsVersion", "setOsVersion", "screenHeight", "", "getScreenHeight", "()Ljava/lang/Number;", "setScreenHeight", "(Ljava/lang/Number;)V", "screenWidth", "getScreenWidth", "setScreenWidth", "sdkVersion", "getSdkVersion", "setSdkVersion", "sec_user_id", "getSec_user_id", "setSec_user_id", "start_time", "getStart_time", "setStart_time", "updateVersionCode", "getUpdateVersionCode", "setUpdateVersionCode", "user_id", "getUser_id", "setUser_id", "versionCode", "getVersionCode", "setVersionCode", "version_code", "getVersion_code", "setVersion_code", "webcast_sdk_version", "getWebcast_sdk_version", "setWebcast_sdk_version", "Code", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AppInfoResultModel implements IResultModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("code")
    private a f2525a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("aid")
    private String f2526b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName(CJOuterPayManager.KEY_APP_NAME)
    private String f2527c;

    @SerializedName("appVersion")
    private String d;

    @SerializedName("device_id")
    private String e;

    @SerializedName("netType")
    private String f;

    @SerializedName("user_id")
    private String g;

    @SerializedName("sec_user_id")
    private String h;

    @SerializedName("orientation")
    private String i;

    @SerializedName("screenHeight")
    private Number j;

    @SerializedName("screenWidth")
    private Number k;

    @SerializedName("ac")
    private String l;

    @SerializedName("version_code")
    private String m;

    @SerializedName("versionCode")
    private String n;

    @SerializedName("idfa")
    private String o;

    @SerializedName("updateVersionCode")
    private String p;

    @SerializedName("webcast_sdk_version")
    private String q;

    @SerializedName("start_time")
    private Number r;

    @SerializedName("open_id")
    private String s = "";

    @SerializedName("device_platform")
    private String t = "";

    @SerializedName("os_version")
    private String u = "";

    @SerializedName("device_type")
    private String v = "";

    @SerializedName("device_brand")
    private String w = "";

    @SerializedName("SDKVersion")
    private String x = "";

    public final void a(a aVar) {
        this.f2525a = aVar;
    }

    public final void a(String str) {
        this.f2526b = str;
    }

    public final void b(String str) {
        this.f2527c = str;
    }

    public final void c(String str) {
        this.d = str;
    }

    public final void d(String str) {
        this.e = str;
    }

    public final void e(String str) {
        this.f = str;
    }

    public final void f(String str) {
        this.g = str;
    }

    public final void g(String str) {
        this.h = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getI() {
        return this.i;
    }

    public final void h(String str) {
        this.i = str;
    }

    public final void a(Number number) {
        this.j = number;
    }

    public final void b(Number number) {
        this.k = number;
    }

    public final void i(String str) {
        this.m = str;
    }

    public final void j(String str) {
        this.n = str;
    }

    public final void k(String str) {
        this.p = str;
    }

    public final void l(String str) {
        this.q = str;
    }

    public final void c(Number number) {
        this.r = number;
    }

    public final void m(String str) {
        l.d(str, "<set-?>");
        this.s = str;
    }

    public final void n(String str) {
        l.d(str, "<set-?>");
        this.t = str;
    }

    public final void o(String str) {
        l.d(str, "<set-?>");
        this.u = str;
    }

    public final void p(String str) {
        l.d(str, "<set-?>");
        this.v = str;
    }

    public final void q(String str) {
        l.d(str, "<set-?>");
        this.w = str;
    }

    public final void r(String str) {
        l.d(str, "<set-?>");
        this.x = str;
    }

    /* compiled from: AbsAppInfoMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/AppInfoResultModel$Code;", "", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.b.h$a */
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

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
        /* renamed from: a, reason: from getter */
        public int getD() {
            return this.d;
        }
    }
}
