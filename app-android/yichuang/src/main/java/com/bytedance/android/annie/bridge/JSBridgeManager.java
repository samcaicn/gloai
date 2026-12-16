package com.bytedance.android.annie.bridge;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.InnerMethodCollection;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.bridge.method.abs.ResultCodeEnumSerializer;
import com.bytedance.android.annie.card.base.HybridDomainUtils;
import com.bytedance.android.annie.card.web.base.PermissionUtil;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.ability.AbilityService;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.external.AnnieExternalService;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.bytedance.android.annie.service.xbridge.XBridgeService;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.o;
import com.bytedance.ies.web.jsbridge2.s;
import com.bytedance.ies.web.jsbridge2.v;
import com.bytedance.ies.web.jsbridge2.y;
import com.bytedance.ies.web.jsbridge2.z;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.FutureTask;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: JSBridgeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001cJ<\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020-2\b\u0010$\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001cH\u0002JR\u0010.\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010/\u001a\u0002002\u0006\u0010#\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\b\b\u0002\u00105\u001a\u00020\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001cJ\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020\u0015H\u0016J\b\u00109\u001a\u00020\u0017H\u0016J\b\u0010:\u001a\u00020\u001eH\u0016J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001c0<J\b\u0010=\u001a\u00020\u000bH\u0002J\b\u0010>\u001a\u00020\u000bH\u0002J\u0018\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020AH\u0016J\u0018\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020BH\u0016J0\u0010>\u001a\u00020\u000b\"\u0004\b\u0000\u0010C\"\u0004\b\u0001\u0010D2\u0006\u0010?\u001a\u00020\u001c2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u0002HC\u0012\u0004\u0012\u0002HD0EH\u0016J\u0010\u0010F\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020\u000bH\u0016J\u001c\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001cH\u0002J#\u0010L\u001a\u00020\u000b\"\u0004\b\u0000\u0010M2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010N\u001a\u0002HMH\u0016¢\u0006\u0002\u0010OJ\b\u0010P\u001a\u00020\u000bH\u0002J\b\u0010Q\u001a\u00020\u000bH\u0002J\u0010\u0010R\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020HH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "()V", "asyncJsbMethodAB", "", "getAsyncJsbMethodAB", "()Z", "asyncJsbMethodAB$delegate", "Lkotlin/Lazy;", "futureTask", "Ljava/util/concurrent/FutureTask;", "", "kotlin.jvm.PlatformType", "hasFinishedAsyncRegister", "jsbMethodCallbackAB", "getJsbMethodCallbackAB", "jsbMethodCallbackAB$delegate", "mContext", "Landroid/content/Context;", "mDisableHostJsbMethod", "mHybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "mJSBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "mLifecycleProviders", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/bytedance/android/annie/bridge/ILifecycleProvider;", "mMethodNameList", "", "mSupportJSBridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "createLynxJSBridge", "hybridComponent", "context", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "jsbListeners", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "url", "createRealJSBridge", "cxt", "environment", "Lcom/bytedance/ies/web/jsbridge2/Environment;", "createWebJSBridge", "webView", "Landroid/webkit/WebView;", "webViewClient", "Landroid/webkit/WebViewClient;", "webChromeClient", "Landroid/webkit/WebChromeClient;", "disableHostJsbMethod", "getActivity", "Landroid/app/Activity;", "getHybridComponent", "getJSBridge2", "getJSBridge2IESSupport", "getMethodNameList", "", "registerInternalMethods", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "registerMethodFromFactory", "factory", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "release", "reportAsyncRegister", "failed", "sendJSEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "tryRegisterCachedMethods", "tryRegisterMethods", "unregisterFromFactory", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JSBridgeManager implements IJSBridgeManager {

    /* renamed from: a, reason: collision with root package name */
    private y f996a;

    /* renamed from: b, reason: collision with root package name */
    private z f997b;
    private IHybridComponent d;
    private Context e;
    private boolean h;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentLinkedQueue<String> f998c = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<ILifecycleProvider> f = new ConcurrentLinkedQueue<>();
    private RegisterPolicy g = RegisterPolicy.DEFAULT;
    private final kotlin.g i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f999a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(g.f1008a, Function0.class, "com.byted.broadcast.lite"));
    private volatile boolean k = true;
    private final FutureTask<ab> l = new FutureTask<>((Callable) ZeusTransformUtils.preCheckCast(new f(), Callable.class, "com.byted.broadcast.lite"));

    private final boolean f() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.i.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private final boolean g() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.j.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "namespace", "", "methodName", "invoke", "com/bytedance/android/annie/bridge/JSBridgeManager$createRealJSBridge$3$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function2<String, String, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1002b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(2);
            this.f1002b = str;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str, String str2) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            ICustomMonitor c2 = ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
            String str3 = this.f1002b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", this.f1002b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("method", str2);
            jSONObject2.put("namespace", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
            c2.a(null, "host_method_call", str3, jSONObject, null, jSONObject2, jSONObject3, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function0<ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1004b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f1004b = str;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            if (!JSBridgeManager.this.k) {
                JSBridgeManager.this.k();
            }
            JSBridgeManager.this.a(!r0.k, this.f1004b);
        }
    }

    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<V> implements Callable<V> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            call();
            return ab.a;
        }

        @Override // java.util.concurrent.Callable
        public final void call() {
            JSBridgeManager.this.k();
            JSBridgeManager.this.k = true;
        }
    }

    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f999a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.aa;
            kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.ENABLE_ASYNC_JSB_REGISTER");
            return (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f1008a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.ab;
            kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.ENABLE_JSB_METHOD_CALLBACK");
            return (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(IHybridComponent iHybridComponent, WebView webView, Context context, WebViewClient webViewClient, WebChromeClient webChromeClient, List<? extends s> list, boolean z, String str) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<? extends s> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHybridComponent2, "hybridComponent");
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(webViewClient, "webViewClient");
        kotlin.jvm.internal.l.d(webChromeClient, "webChromeClient");
        kotlin.jvm.internal.l.d(list2, "jsbListeners");
        this.h = z;
        this.d = iHybridComponent2;
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        com.bytedance.ies.web.jsbridge2.l a2 = y.a(webView);
        kotlin.jvm.internal.l.b(a2, "JsBridge2.createWith(webView)");
        y a3 = a(context2, a2, (com.bytedance.ies.web.jsbridge2.b) null, list2, str);
        this.f996a = a3;
        if (a3 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        z a4 = z.a(webView, a3).c("bytedance").a(webViewClient).a(webChromeClient);
        kotlin.jvm.internal.l.b(a4, "JsBridge2IESSupport.from…meClient(webChromeClient)");
        this.f997b = a4;
        h();
        j();
        JSBridgeService.f1694a.a(this);
    }

    public static /* synthetic */ void a(JSBridgeManager jSBridgeManager, IHybridComponent iHybridComponent, Context context, com.bytedance.ies.web.jsbridge2.b bVar, List list, String str, int i, Object obj) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<? extends s> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 16) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        jSBridgeManager.a(iHybridComponent2, context2, bVar, list2, str);
    }

    public final void a(IHybridComponent iHybridComponent, Context context, com.bytedance.ies.web.jsbridge2.b bVar, List<? extends s> list, String str) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<? extends s> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHybridComponent2, "hybridComponent");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(list2, "jsbListeners");
        this.d = iHybridComponent2;
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        com.bytedance.ies.web.jsbridge2.l a2 = y.a((com.bytedance.ies.web.jsbridge2.a) ZeusTransformUtils.preCheckCast(new b(bVar), com.bytedance.ies.web.jsbridge2.a.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(a2, "JsBridge2.create(object …\n            }\n        })");
        y a3 = a(context2, a2, bVar, list2, str);
        this.f996a = a3;
        if (a3 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        z a4 = z.a((WebView) null, a3);
        kotlin.jvm.internal.l.b(a4, "JsBridge2IESSupport.from(null, mJSBridge2)");
        this.f997b = a4;
        h();
        j();
        JSBridgeService.f1694a.a(this);
    }

    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/annie/bridge/JSBridgeManager$createLynxJSBridge$1", "Lcom/bytedance/ies/web/jsbridge2/AbsHybridViewLazy;", "getViewOnce", "Landroid/view/View;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends com.bytedance.ies.web.jsbridge2.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.b f1000a;

        b(com.bytedance.ies.web.jsbridge2.b bVar) {
            this.f1000a = bVar;
        }

        public View a() {
            com.bytedance.ies.web.jsbridge2.b bVar = this.f1000a;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }
    }

    private final y a(Context context, com.bytedance.ies.web.jsbridge2.l lVar, com.bytedance.ies.web.jsbridge2.b bVar, List<? extends s> list, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        AnnieExternalService.f1722a.c();
        if (f()) {
            AsyncRegisterMethodService.f989a.a(lVar, (Function0) ZeusTransformUtils.preCheckCast(new d(str), Function0.class, "com.byted.broadcast.lite"));
        }
        lVar.b(AnnieEnv.f1249c.a().getF977b());
        lVar.a(context2);
        lVar.a(bVar);
        lVar.b(AnnieEnv.f1249c.a().getJ());
        lVar.a(AnnieEnv.f1249c.a().getK());
        lVar.c(AnnieEnv.f1249c.a().getL());
        if (PermissionUtil.f1373a.a()) {
            lVar.a();
        }
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.x;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.J…ORRECT_PERMISSION_SETTING");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.J…_PERMISSION_SETTING.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.annie.service.setting.d<Boolean> dVar2 = com.bytedance.android.annie.service.setting.a.m;
            kotlin.jvm.internal.l.b(dVar2, "AnnieConfigSettingKeys.JSB_ENABLE_PERMISSION_CHECK");
            Boolean a3 = dVar2.a();
            kotlin.jvm.internal.l.b(a3, "AnnieConfigSettingKeys.J…LE_PERMISSION_CHECK.value");
            lVar.a(((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        lVar.a((Collection) ZeusTransformUtils.preCheckCast(HybridDomainUtils.f1354a.a(), Collection.class, "com.byted.broadcast.lite"));
        lVar.a((o) ZeusTransformUtils.preCheckCast(new e(), o.class, "com.byted.broadcast.lite"));
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            lVar.b((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, "com.byted.broadcast.lite"));
        }
        y b2 = lVar.b();
        if (g()) {
            MethodInvokeCallbackService methodInvokeCallbackService = MethodInvokeCallbackService.f1009a;
            kotlin.jvm.internal.l.b(b2, "this");
            methodInvokeCallbackService.a(b2, (Function2) ZeusTransformUtils.preCheckCast(new c(str), Function2.class, "com.byted.broadcast.lite"));
        }
        kotlin.jvm.internal.l.b(b2, "environment.apply {\n    …}\n            }\n        }");
        return b2;
    }

    /* compiled from: JSBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\r\"\b\b\u0000\u0010\u000b*\u00020\u00122\u0006\u0010\u0013\u001a\u0002H\u000bH\u0016¢\u0006\u0002\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"com/bytedance/android/annie/bridge/JSBridgeManager$createRealJSBridge$2$1", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "dataConverter", "getDataConverter", "()Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements o {

        /* renamed from: a, reason: collision with root package name */
        private final o f1005a = AbilityService.f1692a.a();

        /* renamed from: b, reason: collision with root package name */
        private final Gson f1006b = new Gson().newBuilder().registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer()).create();

        e() {
        }

        public <T> T a(String str, Type type) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "data");
            kotlin.jvm.internal.l.d(type2, "type");
            return (T) this.f1006b.fromJson(str, type2);
        }

        public <T> String a(T t) {
            String a2;
            kotlin.jvm.internal.l.d(t, "value");
            Class<?> cls = t.getClass();
            if (kotlin.jvm.internal.l.a(cls, JsonObject.class) || kotlin.jvm.internal.l.a(cls, JsonArray.class)) {
                return t.toString();
            }
            if (kotlin.jvm.internal.l.a(cls, String.class)) {
                return t.toString();
            }
            if (ZeusTransformUtils.instanceOf(t, IResultModel.class)) {
                a2 = this.f1006b.toJson(t);
            } else {
                a2 = this.f1005a.a(t);
            }
            kotlin.jvm.internal.l.b(a2, "if (value is IResultMode…                        }");
            return a2;
        }
    }

    private final void h() {
        CachedMethodsManager cachedMethodsManager = CachedMethodsManager.f992a;
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        Methods b2 = cachedMethodsManager.b(yVar);
        if (b2 != null) {
            this.g = RegisterPolicy.SPECIFIED;
            Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it = b2.a().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
            }
            Iterator<Map.Entry<String, e.b>> it2 = b2.b().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
            }
            Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it3 = b2.c().entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void i() {
        IHybridComponent iHybridComponent = this.d;
        if (iHybridComponent == null) {
            kotlin.jvm.internal.l.c("mHybridComponent");
        }
        Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it = InnerMethodCollection.a(this, iHybridComponent).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
        IHybridComponent iHybridComponent2 = this.d;
        if (iHybridComponent2 == null) {
            kotlin.jvm.internal.l.c("mHybridComponent");
        }
        Iterator<Map.Entry<String, e.b>> it2 = InnerMethodCollection.b(this, iHybridComponent2).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        IHybridComponent iHybridComponent3 = this.d;
        if (iHybridComponent3 == null) {
            kotlin.jvm.internal.l.c("mHybridComponent");
        }
        Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it3 = InnerMethodCollection.c(this, iHybridComponent3).entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, String str) {
        ICustomMonitor c2 = ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("total", z);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
        c2.a(null, "async_register_jsb_method", str, jSONObject, null, null, jSONObject2, 0);
    }

    private final void j() {
        if (f()) {
            this.k = false;
            AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(this.l, Runnable.class, "com.byted.broadcast.lite"));
        } else {
            k();
        }
        XBridgeService.f1899a.a(this);
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.L;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.ENABLE_OPT_JSB_REGISTER");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.E…LE_OPT_JSB_REGISTER.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (this.h) {
                return;
            }
            AbilityService abilityService = AbilityService.f1692a;
            y yVar = this.f996a;
            if (yVar == null) {
                kotlin.jvm.internal.l.c("mJSBridge2");
            }
            abilityService.a(yVar);
            return;
        }
        AbilityService abilityService2 = AbilityService.f1692a;
        y yVar2 = this.f996a;
        if (yVar2 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        abilityService2.a(yVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        z zVar = this.f997b;
        if (zVar == null) {
            kotlin.jvm.internal.l.c("mSupportJSBridge");
        }
        yVar.a((v) ZeusTransformUtils.preCheckCast(zVar, v.class, "com.byted.broadcast.lite"));
        i();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JSBridgeService.f1694a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) ZeusTransformUtils.preCheckCast(it.next(), BaseJSBridgeMethodFactory.class, "com.byted.broadcast.lite");
            if (this.g == RegisterPolicy.SPECIFIED) {
                Map<String, com.bytedance.ies.web.a.d> d2 = baseJSBridgeMethodFactory.d((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite"));
                if (d2.isEmpty()) {
                    Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it2 = baseJSBridgeMethodFactory.c((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it3 = d2.entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry2.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
                    }
                }
                Map<String, e.b> f2 = baseJSBridgeMethodFactory.f((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite"));
                if (f2.isEmpty()) {
                    Iterator<Map.Entry<String, e.b>> it4 = baseJSBridgeMethodFactory.b((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry3.getValue(), e.b.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    Iterator<Map.Entry<String, e.b>> it5 = f2.entrySet().iterator();
                    while (it5.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) ZeusTransformUtils.preCheckCast(it5.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry4.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry4.getValue(), e.b.class, "com.byted.broadcast.lite"));
                    }
                }
                Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> e2 = baseJSBridgeMethodFactory.e((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite"));
                if (e2.isEmpty()) {
                    Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it6 = baseJSBridgeMethodFactory.a((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                    while (it6.hasNext()) {
                        Map.Entry entry5 = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry5.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry5.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it7 = e2.entrySet().iterator();
                    while (it7.hasNext()) {
                        Map.Entry entry6 = (Map.Entry) ZeusTransformUtils.preCheckCast(it7.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        a((String) ZeusTransformUtils.preCheckCast(entry6.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry6.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
                    }
                }
            } else {
                Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it8 = baseJSBridgeMethodFactory.c((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it8.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) ZeusTransformUtils.preCheckCast(it8.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    a((String) ZeusTransformUtils.preCheckCast(entry7.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry7.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
                }
                Iterator<Map.Entry<String, e.b>> it9 = baseJSBridgeMethodFactory.b((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it9.hasNext()) {
                    Map.Entry entry8 = (Map.Entry) ZeusTransformUtils.preCheckCast(it9.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    a((String) ZeusTransformUtils.preCheckCast(entry8.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry8.getValue(), e.b.class, "com.byted.broadcast.lite"));
                }
                Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it10 = baseJSBridgeMethodFactory.a((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it10.hasNext()) {
                    Map.Entry entry9 = (Map.Entry) ZeusTransformUtils.preCheckCast(it10.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    a((String) ZeusTransformUtils.preCheckCast(entry9.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry9.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
                }
            }
        }
        AbilityService abilityService = AbilityService.f1692a;
        y yVar2 = this.f996a;
        if (yVar2 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it11 = abilityService.b(yVar2, this.g).entrySet().iterator();
        while (it11.hasNext()) {
            Map.Entry entry10 = (Map.Entry) ZeusTransformUtils.preCheckCast(it11.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry10.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry10.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
        AbilityService abilityService2 = AbilityService.f1692a;
        y yVar3 = this.f996a;
        if (yVar3 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        Iterator<Map.Entry<String, e.b>> it12 = abilityService2.a(yVar3, this.g).entrySet().iterator();
        while (it12.hasNext()) {
            Map.Entry entry11 = (Map.Entry) ZeusTransformUtils.preCheckCast(it12.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry11.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry11.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        AbilityService abilityService3 = AbilityService.f1692a;
        y yVar4 = this.f996a;
        if (yVar4 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        Iterator<Map.Entry<String, com.bytedance.ies.web.a.d>> it13 = abilityService3.c(yVar4, this.g).entrySet().iterator();
        while (it13.hasNext()) {
            Map.Entry entry12 = (Map.Entry) ZeusTransformUtils.preCheckCast(it13.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry12.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry12.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJSBridgeMethodFactory, "factory");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.c((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry2.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.b((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry3.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    public void b(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJSBridgeMethodFactory, "factory");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(SetsKt.plus(SetsKt.plus(baseJSBridgeMethodFactory.b((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).keySet(), (Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).keySet(), Iterable.class, "com.byted.broadcast.lite")), (Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.c((IJSBridgeManager) ZeusTransformUtils.preCheckCast(this, IJSBridgeManager.class, "com.byted.broadcast.lite")).keySet(), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            y yVar = this.f996a;
            if (yVar == null) {
                kotlin.jvm.internal.l.c("mJSBridge2");
            }
            yVar.a(str);
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public <T> void a(String str, T t) {
        kotlin.jvm.internal.l.d(str, "name");
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        if (yVar.c()) {
            return;
        }
        y yVar2 = this.f996a;
        if (yVar2 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        yVar2.a(str, t);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(fVar, "method");
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        yVar.a(str, fVar);
        this.f998c.add(str);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(bVar2, "method");
        ILifecycleProvider iLifecycleProvider = (ILifecycleProvider) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(bVar2, ILifecycleProvider.class) ? null : bVar2, ILifecycleProvider.class, "com.byted.broadcast.lite");
        if (iLifecycleProvider != null) {
            this.f.add(iLifecycleProvider);
        }
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        yVar.a(str, bVar2);
        this.f998c.add(str);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public void a(String str, com.bytedance.ies.web.a.d dVar) {
        com.bytedance.ies.web.a.d dVar2 = (com.bytedance.ies.web.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(dVar2, "method");
        z zVar = this.f997b;
        if (zVar == null) {
            kotlin.jvm.internal.l.c("mSupportJSBridge");
        }
        zVar.a(str, dVar2);
        this.f998c.add(str);
    }

    public final List<String> e() {
        return kotlin.collections.s.d((Collection) ZeusTransformUtils.preCheckCast(this.f998c, Collection.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public void a() {
        this.l.cancel(true);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILifecycleProvider) ZeusTransformUtils.preCheckCast(it.next(), ILifecycleProvider.class, "com.byted.broadcast.lite")).a();
        }
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        yVar.b();
        z zVar = this.f997b;
        if (zVar == null) {
            kotlin.jvm.internal.l.c("mSupportJSBridge");
        }
        zVar.b();
        JSBridgeService.f1694a.b(this);
        CachedMethodsManager cachedMethodsManager = CachedMethodsManager.f992a;
        y yVar2 = this.f996a;
        if (yVar2 == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        cachedMethodsManager.a(yVar2);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public Activity getActivity() {
        Context context = this.e;
        if (context == null) {
            kotlin.jvm.internal.l.c("mContext");
        }
        if (context != null) {
            return (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type android.app.Activity");
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public y b() {
        y yVar = this.f996a;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("mJSBridge2");
        }
        return yVar;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public z c() {
        z zVar = this.f997b;
        if (zVar == null) {
            kotlin.jvm.internal.l.c("mSupportJSBridge");
        }
        return zVar;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public IHybridComponent d() {
        IHybridComponent iHybridComponent = this.d;
        if (iHybridComponent == null) {
            kotlin.jvm.internal.l.c("mHybridComponent");
        }
        return iHybridComponent;
    }
}
