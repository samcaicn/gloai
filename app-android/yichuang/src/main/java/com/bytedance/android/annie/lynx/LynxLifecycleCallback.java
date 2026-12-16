package com.bytedance.android.annie.lynx;

import android.graphics.Bitmap;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.log.AnnieLog;
import com.bytedance.android.annie.log.BaseLogModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.ies.web.jsbridge2.x;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.j;
import com.lynx.tasm.m;
import com.lynx.tasm.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxLifecycleCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 T2\u00020\u0001:\u0001TB\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J6\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J&\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010&\u001a\u00020\u0005H\u0016J\u001e\u0010'\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070)H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016J\u001a\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u00101\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nH\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u0005H\u0016J&\u00105\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u00106\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00107\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0016J\b\u00108\u001a\u00020\u0005H\u0016J\u0010\u00109\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0016J\u001c\u0010:\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J.\u0010;\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020\u0019H\u0016J\u0010\u0010?\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0016J\u001a\u0010@\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u001a\u0010@\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010C\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010D\u001a\u00020\u0005H\u0016J4\u0010E\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020H0GH\u0016J\u001a\u0010I\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010C\u001a\u0004\u0018\u00010JH\u0016J\u001a\u0010K\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010C\u001a\u0004\u0018\u00010JH\u0016J\u001a\u0010L\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010>\u001a\u00020\u0019H\u0016J\"\u0010L\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0007H\u0016J*\u0010N\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020PH\u0016J\u0010\u0010R\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\nH\u0016J\u001a\u0010S\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxLifecycleCallback;", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "mBaseLifecycle", "(Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;)V", "logLynxLifecycle", "", "period", "", "onBeforeCreateRenderData", "hybridView", "Landroid/view/View;", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeLynxInstanceCreated", "builder", "Lcom/lynx/tasm/LynxViewBuilder;", "onBeforeTemplateLoad", "view", "path", "onBridgeCallback", "data", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", "onCardLoadStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFirstLoadPerfReady", "lynxView", "Lcom/lynx/tasm/LynxView;", "metric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onGlobalPropsInitialized", "onInitialPropsInitialized", "onJsbRegistered", "onLoadFailed", "reason", "onLoadSuccess", "onLynxEnvInitialized", "onLynxInstanceCreated", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "onPageUpdate", "onReceivedError", "error", "Lcom/lynx/tasm/LynxError;", "info", "onRelease", "onRequestFinish", "performInfo", "", "", "onScrollStart", "Lcom/lynx/tasm/LynxViewClient$ScrollInfo;", "onScrollStop", "onTemplateLoaded", "resFrom", "onTemplateVerifyFail", "headerValue", "", "templateSize", "onUpdateDataWithoutChange", "onUpdatePerfReady", "Companion", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LynxLifecycleCallback implements IBaseLifecycleCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1686a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final IBaseLifecycleCallback f1687b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxLifecycleCallback() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.LynxLifecycleCallback.<init>():void");
    }

    public void a(String str, String str2, int i, int i2) {
        l.d(str, "type");
        l.d(str2, "path");
    }

    public LynxLifecycleCallback(IBaseLifecycleCallback iBaseLifecycleCallback) {
        this.f1687b = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ LynxLifecycleCallback(IBaseLifecycleCallback iBaseLifecycleCallback, int i, g gVar) {
        this((i & 1) != 0 ? (IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast((Object) null, IBaseLifecycleCallback.class, "com.byted.broadcast.lite") : (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
    }

    public void a(m mVar) {
        l.d(mVar, "builder");
        if (this.f1687b != null) {
            return;
        }
        a("on before lynx instance created");
        ab abVar = ab.a;
    }

    public void a(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on lynx instance created");
        ab abVar = ab.a;
    }

    public void b(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on load success");
        ab abVar = ab.a;
    }

    public void a(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on first load perf ready");
        ab abVar = ab.a;
    }

    public void c(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on page update");
        ab abVar = ab.a;
    }

    public void a(LynxView lynxView, j jVar) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on received error");
        ab abVar = ab.a;
    }

    public void b(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on update perf ready");
        ab abVar = ab.a;
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void k() {
        if (this.f1687b == null) {
            a("on release");
            ab abVar = ab.a;
        }
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.k();
        }
    }

    public void a(LynxView lynxView, n.b bVar) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on scroll start, info " + bVar);
        ab abVar = ab.a;
    }

    public void c(View view) {
        l.d(view, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on update data without change");
        ab abVar = ab.a;
    }

    public void b(LynxView lynxView, n.b bVar) {
        l.d(lynxView, "lynxView");
        if (this.f1687b != null) {
            return;
        }
        a("on scroll stop, info " + bVar);
        ab abVar = ab.a;
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(x xVar) {
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(xVar);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(JSONObject jSONObject, x xVar) {
        l.d(jSONObject, "data");
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(jSONObject, xVar);
        }
    }

    private final void a(String str) {
        AnnieLog.f1429a.b(new BaseLogModel("Annie_Lynx-Lifecycle", LogLevel.INFO, null, str, 4, null));
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(boolean z) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(z);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void d() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.d();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void e() {
        IBaseLifecycleCallback.a.b(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.e();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void f() {
        IBaseLifecycleCallback.a.c(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.f();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void g() {
        IBaseLifecycleCallback.a.d(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.g();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void h() {
        IBaseLifecycleCallback.a.e(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.h();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void i() {
        IBaseLifecycleCallback.a.f(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.i();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void j() {
        IBaseLifecycleCallback.a.g(this);
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.j();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str, String str2) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str, str2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, boolean z) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, z);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, boolean z, String str) {
        l.d(str, "resFrom");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, z, str);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str, Bitmap bitmap, boolean z) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str, bitmap, z);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(View view, String str, String str2) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b(view, str, str2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(str, annieResType, bVar, map2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
        Map<String, Long> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        l.d(map2, "performInfo");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b(str, annieResType, bVar, map2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(View view) {
        l.d(view, "view");
        a("on first screen");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b(view);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view) {
        l.d(view, "hybridView");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, Set<String> set) {
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(view, "hybridView");
        l.d(set2, "stateKeys");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, set2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void c() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1687b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.c();
        }
    }

    /* compiled from: LynxLifecycleCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxLifecycleCallback$Companion;", "", "()V", "TAG", "", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
