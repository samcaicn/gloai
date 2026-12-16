package com.bytedance.android.annie.config;

import android.app.Application;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommonConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010.\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001a\u00100\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001a\u00103\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\f\"\u0004\b5\u0010\u000eR\u001a\u00106\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010\u000eR\u001a\u00109\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR\u001a\u0010<\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000e¨\u0006?"}, d2 = {"Lcom/bytedance/android/annie/config/CommonConfig;", "", "()V", CJOuterPayManager.KEY_APP_ID, "", "getAppId", "()I", "setAppId", "(I)V", CJOuterPayManager.KEY_APP_NAME, "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "channel", "getChannel", "setChannel", "commonParamsProvider", "Lcom/bytedance/android/annie/config/CommonParamsProvider;", "getCommonParamsProvider", "()Lcom/bytedance/android/annie/config/CommonParamsProvider;", "setCommonParamsProvider", "(Lcom/bytedance/android/annie/config/CommonParamsProvider;)V", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "setContext", "(Landroid/app/Application;)V", "deviceId", "getDeviceId", "setDeviceId", "dynamicConfigProvider", "Lcom/bytedance/android/annie/config/DynamicConfigProvider;", "getDynamicConfigProvider", "()Lcom/bytedance/android/annie/config/DynamicConfigProvider;", "setDynamicConfigProvider", "(Lcom/bytedance/android/annie/config/DynamicConfigProvider;)V", "isBoe", "", "()Z", "setBoe", "(Z)V", "isDebug", "setDebug", "isShouldFlattenData", "setShouldFlattenData", "jsObjectName", "getJsObjectName", "setJsObjectName", "nameSpace", "getNameSpace", "setNameSpace", "versionCode", "getVersionCode", "setVersionCode", "versionName", "getVersionName", "setVersionName", "virtualAid", "getVirtualAid", "setVirtualAid", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonConfig {

    /* renamed from: a, reason: collision with root package name */
    private Application f976a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f978c;
    private int e;
    private CommonParamsProvider m;
    private DynamicConfigProvider n;

    /* renamed from: b, reason: collision with root package name */
    private boolean f977b = true;
    private String d = "";
    private String f = "";
    private String g = "";
    private String h = "";
    private String i = "";
    private String j = "webcast";
    private String k = "ToutiaoJSBridge";
    private boolean l = true;
    private String o = "88888";

    public final void a(Application application) {
        this.f976a = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getContext, reason: from getter */
    public final Application getF976a() {
        return this.f976a;
    }

    public final void a(boolean z) {
        this.f977b = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF977b() {
        return this.f977b;
    }

    public final void b(boolean z) {
        this.f978c = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF978c() {
        return this.f978c;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.d = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public final void a(int i) {
        this.e = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getE() {
        return this.e;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.f = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.g = str;
    }

    /* renamed from: f, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void d(String str) {
        l.d(str, "<set-?>");
        this.h = str;
    }

    /* renamed from: g, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public final void e(String str) {
        l.d(str, "<set-?>");
        this.i = str;
    }

    /* renamed from: h, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* renamed from: i, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* renamed from: j, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    public final void a(CommonParamsProvider commonParamsProvider) {
        this.m = (CommonParamsProvider) ZeusTransformUtils.wrapperContextForParams(commonParamsProvider, CommonParamsProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: l, reason: from getter */
    public final CommonParamsProvider getM() {
        return this.m;
    }

    public final void a(DynamicConfigProvider dynamicConfigProvider) {
        this.n = (DynamicConfigProvider) ZeusTransformUtils.wrapperContextForParams(dynamicConfigProvider, DynamicConfigProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: m, reason: from getter */
    public final DynamicConfigProvider getN() {
        return this.n;
    }
}
