package com.bytedance.android.live.browser;

import android.util.Log;
import android.view.View;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.monitor.LiveHybridMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.livesdkapi.jsb.IExternalAnnieLifecycle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: AnnieLifecycleProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\"\u0010\u0017\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\u001e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0018\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\bH\u0016J&\u0010%\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010(\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010)\u001a\u00020\u0015H\u0016J\u0012\u0010*\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\b\u0010.\u001a\u00020\bH\u0016J \u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0015H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0015H\u0016J\b\u00104\u001a\u00020\bH\u0016J\b\u00105\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/live/browser/AnnieLifecycleProxy;", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "lifecycle", "Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;", "(Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;)V", "TAG", "", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "pageType", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onContainerError", "errorCode", "", "errorMessage", "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onFallback", "onGlobalPropsInitialized", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "url", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "onPrepareTemplateStart", "onRelease", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieLifecycleProxy extends CommonLifecycle {

    /* renamed from: a, reason: collision with root package name */
    private final String f2432a;

    /* renamed from: b, reason: collision with root package name */
    private final IExternalAnnieLifecycle f2433b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnnieLifecycleProxy() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.AnnieLifecycleProxy.<init>():void");
    }

    public AnnieLifecycleProxy(IExternalAnnieLifecycle iExternalAnnieLifecycle) {
        this.f2433b = (IExternalAnnieLifecycle) ZeusTransformUtils.wrapperContextForParams(iExternalAnnieLifecycle, IExternalAnnieLifecycle.class, "com.byted.broadcast.lite");
        this.f2432a = "shopping-debug-AnnieLifecycleProxy";
    }

    public /* synthetic */ AnnieLifecycleProxy(IExternalAnnieLifecycle iExternalAnnieLifecycle, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (IExternalAnnieLifecycle) ZeusTransformUtils.preCheckCast((Object) null, IExternalAnnieLifecycle.class, "com.byted.broadcast.lite") : (IExternalAnnieLifecycle) ZeusTransformUtils.wrapperContextForParams(iExternalAnnieLifecycle, IExternalAnnieLifecycle.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a() {
        Log.d(this.f2432a, "onBeforeOpenContainer");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeOpenContainer();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b() {
        Log.d(this.f2432a, "onContainerInitStart");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onContainerInitStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void c() {
        Log.d(this.f2432a, "onContainerInitEnd");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onContainerInitEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(String str, String str2, boolean z) {
        kotlin.jvm.internal.l.d(str, "scheme");
        kotlin.jvm.internal.l.d(str2, "fallbackUrl");
        Log.d(this.f2432a, "onPrepareInitDataStart");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareInitDataStart(str, str2, z);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fallbackUrl", str2);
        jSONObject.put("isFallback", z);
        LiveHybridMonitor.a("annie", str, null, "AnnieLifecycleProxy.onPrepareInitDataStart()", z ? 1 : 0, null, jSONObject, 36, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void d() {
        Log.d(this.f2432a, "onPrepareInitDataEnd");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareInitDataEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view) {
        kotlin.jvm.internal.l.d(view, "hybridView");
        Log.d(this.f2432a, "onBeforeCreateRenderData");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeCreateRenderData(view);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(view, "hybridView");
        kotlin.jvm.internal.l.d(set2, "stateKeys");
        Log.d(this.f2432a, "onCreateRenderData");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onCreateRenderData(view, set2);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void e() {
        Log.d(this.f2432a, "onPrepareComponentStart");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareComponentStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void f() {
        Log.d(this.f2432a, "onPrepareComponentEnd");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareComponentEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(boolean z) {
        Log.d(this.f2432a, "onBeforeLynxEnvInitialize");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeLynxEnvInitialize(z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void g() {
        Log.d(this.f2432a, "onLynxEnvInitialized");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onLynxEnvInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void h() {
        Log.d(this.f2432a, "onBeforeJsbRegister");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeJsbRegister();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void i() {
        Log.d(this.f2432a, "onJsbRegistered");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onJsbRegistered();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void j() {
        Log.d(this.f2432a, "onBeforeGlobalPropsInitialize");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeGlobalPropsInitialize();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void k() {
        Log.d(this.f2432a, "onGlobalPropsInitialized");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onGlobalPropsInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void l() {
        Log.d(this.f2432a, "onBeforeInitialPropsInitialize");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onBeforeInitialPropsInitialize();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void m() {
        Log.d(this.f2432a, "onInitialPropsInitialized");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onInitialPropsInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, IHybridComponent.b bVar, String str) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(bVar, "hybridType");
        Log.d(this.f2432a, "onAttachView");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onAttachView(view, bVar.getD());
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void q() {
        Log.d(this.f2432a, "onPrepareTemplateStart");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareTemplateStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(boolean z) {
        Log.d(this.f2432a, "onPrepareTemplateEnd");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onPrepareTemplateEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, int i, String str) {
        kotlin.jvm.internal.l.d(str, "errorMessage");
        Log.d(this.f2432a, "onContainerError");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onContainerError(view, i, str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", i);
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onFallback()", 1, str, jSONObject, 6, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, boolean z) {
        Log.d(this.f2432a, "onLoadStart");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onLoadStart(view, z);
        }
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onLoadStart()", 0, null, null, TTCJPayResult.TT_CJ_PAY_RESULT_FAILED, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(int i, String str) {
        kotlin.jvm.internal.l.d(str, "errorMessage");
        Log.d(this.f2432a, "onInnerFallback");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onInnerFallback(i, str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", i);
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy#onInnerFallback()", 1, str, jSONObject, 6, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(View view) {
        Log.d(this.f2432a, "onLoadSuccess");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onLoadSuccess(view);
        }
        a.EnumC0099a enumC0099a = a.EnumC0099a.HYBRID;
        LiveTraceSchemaMonitor.b bVar = LiveTraceSchemaMonitor.b.SUCCESS;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("hybrid_type", LiveTraceSchemaMonitor.a.ANNIE);
        LiveTraceSchemaMonitor.a(enumC0099a, bVar, "Annie页面加载成功", "", "AnnieLifecycleProxy", jSONObject);
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onLoadSuccess()", 0, null, null, TTCJPayResult.TT_CJ_PAY_RESULT_FAILED, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public boolean b(int i, String str) {
        kotlin.jvm.internal.l.d(str, "errorMessage");
        Log.d(this.f2432a, "onFallback");
        a.EnumC0099a enumC0099a = a.EnumC0099a.HYBRID;
        LiveTraceSchemaMonitor.b bVar = LiveTraceSchemaMonitor.b.HYBRID_ANNIE_LOAD_FAIL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("hybrid_type", LiveTraceSchemaMonitor.a.ANNIE);
        LiveTraceSchemaMonitor.a(enumC0099a, bVar, "Annie页面加载失败：onFallback", "", "AnnieLifecycleProxy", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorCode", i);
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onFallback()", 1, str, jSONObject2, 6, null);
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            return iExternalAnnieLifecycle.onFallback(i, str);
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void r() {
        Log.d(this.f2432a, "onRelease");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onRelease();
        }
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onRelease()", 0, null, null, TTCJPayResult.TT_CJ_PAY_RESULT_FAILED, null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, String str, String str2) {
        Log.d(this.f2432a, "onLoadFail");
        String str3 = str2 != null ? str2 : "";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", str != null ? str : "");
        LiveHybridMonitor.a("annie", null, null, "AnnieLifecycleProxy.onLoadFail()", 1, str3, jSONObject, 6, null);
        IExternalAnnieLifecycle iExternalAnnieLifecycle = this.f2433b;
        if (iExternalAnnieLifecycle != null) {
            iExternalAnnieLifecycle.onLoadFail(view, str, str2);
        }
    }
}
