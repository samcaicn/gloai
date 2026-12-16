package com.bytedance.sdk.bridge.js;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.bridge.AbsBridgeLifeCycleModule;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeRegistry;
import com.bytedance.sdk.bridge.BridgeSDKInitHelper;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.bytedance.sdk.bridge.annotation.BridgeSyncType;
import com.bytedance.sdk.bridge.f;
import com.bytedance.sdk.bridge.g;
import com.bytedance.sdk.bridge.js.delegate.JsBridgeDelegate;
import com.bytedance.sdk.bridge.js.spec.IFlutterInterceptorListener;
import com.bytedance.sdk.bridge.js.spec.IJsBridgeMessageHandler;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.k;
import com.bytedance.sdk.bridge.m;
import com.bytedance.sdk.bridge.model.BridgeInfo;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.BridgeTmpInfo;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: JsBridgeRegistry.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J'\u0010\u0018\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0001H\u0000¢\u0006\u0002\b J*\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010(J*\u0010)\u001a\u00020*2\u0006\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010(J\u0018\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\b\u0010'\u001a\u0004\u0018\u00010(J\u0018\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\b\u0010'\u001a\u0004\u0018\u00010(J&\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u0019H\u0002J(\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u00020\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(J6\u00102\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\u00042\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001f\u001a\u00020\u00012\b\u00104\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020\u0019H\u0002J\u0012\u00105\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J0\u00106\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\fH\u0002J\b\u00107\u001a\u00020\"H\u0002J\u0018\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\u00042\b\b\u0001\u0010:\u001a\u00020\u0004J\u001a\u0010;\u001a\u00020\"2\u0006\u00104\u001a\u00020\u00012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(J&\u0010<\u001a\u00020\"2\u0006\u00104\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011J\u0016\u0010>\u001a\u00020\"2\u0006\u00104\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001J\u0018\u0010?\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001H\u0002J\u0010\u0010@\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0001H\u0002J\u000e\u0010A\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0001J\u0016\u0010A\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(J\u0016\u0010A\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001J\u0016\u0010B\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0013\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006C"}, d2 = {"Lcom/bytedance/sdk/bridge/js/JsBridgeRegistry;", "", "()V", "TAG", "", "commonJsBridgeModuleContainer", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/sdk/bridge/model/BridgeTmpInfo;", "getCommonJsBridgeModuleContainer$js_bridge_release", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "conflictBridgeNames", "jsBridgeModuleInfoWebViewContainer", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/ref/WeakReference;", "jsEventInfoContainer", "Lcom/bytedance/sdk/bridge/BridgeMethodInfo;", "jsMethodInfoContainer", "", "Lcom/bytedance/sdk/bridge/model/BridgeInfo;", "jsMethodInfoWebViewContainer", "mainHander", "Landroid/os/Handler;", "getMainHander", "()Landroid/os/Handler;", "auth", "", "jsBridgeContext", "Lcom/bytedance/sdk/bridge/js/spec/JsBridgeContext;", "methodInfo", "url", "eventNameWithNameSpace", "webView", "auth$js_bridge_release", "call", "", "bridgeName", Api.COL_PARAM, "Lorg/json/JSONObject;", "bridgeContext", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "callSync", "Lcom/bytedance/sdk/bridge/model/BridgeResult;", "disableBridgeMethods", "module", "enableBridgeMethods", "getBridgeInfosOrAddByWebView", "add", "getBridgeMethodInfo", "bridgeNameWithNameSpace", "getBridgeMethodInfoByName", "getBridgeModuleInfosOrAddByWebView", "bridgeModule", "getEventMethodInfo", "getWebViewBridgeMethodInfoByName", "printCurrentMethod", "registerEvent", Api.KEY_V1, "privilege", "registerJsBridge", "registerJsBridgeWithLifeCycle", "conflictBridgeNameList", "registerJsBridgeWithWebView", "removeBridgeModuleByWebView", "removeBridgeModuleInfosByWebView", "unregister", "unregisterBridgeModule", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsBridgeRegistry {
    public static final JsBridgeRegistry a = new JsBridgeRegistry();
    private static final String b = b;
    private static final String b = b;
    private static final ConcurrentHashMap<String, List<BridgeInfo>> c = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<WeakReference<Object>, ConcurrentHashMap<String, BridgeInfo>> d = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, f> e = new ConcurrentHashMap<>();
    private static final CopyOnWriteArrayList<BridgeTmpInfo> f = new CopyOnWriteArrayList<>();
    private static final ConcurrentHashMap<WeakReference<Object>, CopyOnWriteArrayList<BridgeTmpInfo>> g = new ConcurrentHashMap<>();
    private static final CopyOnWriteArrayList<String> h = new CopyOnWriteArrayList<>();
    private static final Handler i = new Handler(Looper.getMainLooper());

    private JsBridgeRegistry() {
    }

    public static final /* synthetic */ String a(JsBridgeRegistry jsBridgeRegistry) {
        return b;
    }

    public final Handler a() {
        return i;
    }

    public final void a(Object obj, Object obj2) {
        l.d(obj, "bridgeModule");
        l.d(obj2, "webView");
        a(obj2, true);
        a(obj2, obj, true);
        JsBridgeDelegate.a.a().size();
    }

    public final void a(Object obj, Lifecycle lifecycle) {
        l.d(obj, "module");
        l.d(lifecycle, "lifecycle");
        Logger.a.a(b, " unregister " + obj.getClass().getSimpleName());
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            l.b(a2, "it");
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                List<BridgeInfo> list = (List) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list != null) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = h;
                    if (copyOnWriteArrayList.contains(b2)) {
                        copyOnWriteArrayList.remove(b2);
                    }
                }
                BridgeInfo a3 = BridgeRegistry.a.a(list, lifecycle);
                if (list != null && a3 != null) {
                    list.remove(a3);
                    Logger.a.a(b, "unregister  " + lifecycle + " -- " + b2);
                }
            }
        }
        Iterator<BridgeTmpInfo> it2 = f.iterator();
        while (it2.hasNext()) {
            BridgeTmpInfo bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast(it2.next(), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (l.a(obj, bridgeTmpInfo.getA())) {
                f.remove(bridgeTmpInfo);
            }
        }
        b();
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i();
        }
    }

    public final void b(Object obj, Object obj2) {
        l.d(obj, "module");
        l.d(obj2, "webView");
        Logger.a.a(b, " unregister " + obj.getClass().getSimpleName());
        ConcurrentHashMap<String, BridgeInfo> a2 = a(obj2, false);
        if (a2 != null) {
            m a3 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
            if (a3 != null) {
                l.b(a3, "it");
                Iterator<f> it = a3.a().iterator();
                while (it.hasNext()) {
                    f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(fVar, "methodInfo");
                    String b2 = fVar.b();
                    a2.remove(b2);
                    Logger.a.a(b, "unregister  " + obj2 + " -- " + b2);
                }
            }
            a(obj2);
            b();
        }
    }

    public final void b(Object obj, Lifecycle lifecycle) {
        l.d(obj, "module");
        Logger.a.a(b, " disableJsBridgeMethods " + obj.getClass().getSimpleName());
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            l.b(a2, "it");
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                BridgeInfo a3 = BridgeRegistry.a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
                if (a3 != null) {
                    a3.a(false);
                }
                Logger.a.a(b, " disable  " + b2 + '\n');
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
        }
    }

    public final void c(Object obj, Lifecycle lifecycle) {
        l.d(obj, "module");
        Logger.a.a(b, " enableJsBridgeMethods " + obj.getClass().getSimpleName());
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            l.b(a2, "it");
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                BridgeInfo a3 = BridgeRegistry.a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
                if (a3 != null) {
                    a3.a(true);
                }
                Logger.a.a(b, " enable  " + b2 + '\n');
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
        }
        JsBridgeDelegate.a.a().size();
    }

    public final void call(String str, JSONObject jSONObject, JsBridgeContext jsBridgeContext, Lifecycle lifecycle) {
        l.d(str, "bridgeName");
        l.d(jsBridgeContext, "bridgeContext");
        i.post((Runnable) ZeusTransformUtils.preCheckCast(new a(str, jsBridgeContext, lifecycle, jSONObject, System.currentTimeMillis()), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: JsBridgeRegistry.kt */
    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 10})
    /* renamed from: com.bytedance.sdk.bridge.js.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ JsBridgeContext b;
        final /* synthetic */ Lifecycle c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ long e;

        a(String str, JsBridgeContext jsBridgeContext, Lifecycle lifecycle, JSONObject jSONObject, long j) {
            this.a = str;
            this.b = jsBridgeContext;
            this.c = lifecycle;
            this.d = jSONObject;
            this.e = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a5, code lost:
        
            if (r1 != null) goto L34;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 748
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.bridge.js.JsBridgeRegistry.a.run():void");
        }
    }

    public final BridgeResult a(String str, JSONObject jSONObject, JsBridgeContext jsBridgeContext, Lifecycle lifecycle) {
        String c2;
        l.d(str, "bridgeName");
        l.d(jsBridgeContext, "bridgeContext");
        long currentTimeMillis = System.currentTimeMillis();
        Object a2 = jsBridgeContext.a();
        if (a2 == null) {
            a2 = jsBridgeContext.b();
        }
        BridgeInfo a3 = a(str, a2, lifecycle);
        WebView a4 = jsBridgeContext.a();
        if (a4 == null || (c2 = a4.getUrl()) == null) {
            c2 = jsBridgeContext.c();
        }
        Activity activity = ZeusTransformUtils.getActivity(jsBridgeContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a3 == null) {
            IJsBridgeMessageHandler b2 = JsBridgeManager.a.b();
            if (b2 != null) {
                b2.a(str, jSONObject, jsBridgeContext.getB());
            }
            JSONObject jSONObject2 = new JSONObject();
            if (c2 != null) {
                jSONObject2.put("error_url", "webPageUrl =  " + c2);
            }
            jSONObject2.put("error_msg", "js call error with method not found, bridgeName =  " + str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("js_callSync_not_found_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.a(5, "jsCallSync", jSONObject3, jSONObject2);
            IFlutterInterceptorListener c3 = JsBridgeManager.a.c();
            if (c3 != null) {
                WebView a5 = jsBridgeContext.a();
                if (a5 != null) {
                    if (c3.a() && c3.a(a5)) {
                        return c3.a(str, jSONObject, jsBridgeContext);
                    }
                    return BridgeResult.b.b(BridgeResult.a, null, null, 3, null);
                }
                return BridgeResult.b.b(BridgeResult.a, null, null, 3, null);
            }
            return BridgeResult.b.b(BridgeResult.a, null, null, 3, null);
        }
        BridgeRegistry bridgeRegistry = BridgeRegistry.a;
        g[] d2 = a3.getB().d();
        l.b(d2, "bridgeInfo.birdgeMethodinfo.paramInfos");
        BridgeResult b3 = bridgeRegistry.b(jSONObject, d2);
        if (b3 != null) {
            JSONObject jSONObject4 = new JSONObject();
            if (c2 != null) {
                jSONObject4.put("error_url", "webPageUrl =  " + c2);
            }
            if (activity != null) {
                jSONObject4.put("error_activity", "activity = " + activity.getPackageName());
            }
            jSONObject4.put("error_msg", "js call error with no params, bridgeName =  " + str);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("js_callSync_no_params_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.a(6, "jsCallSync", jSONObject5, jSONObject4);
            return b3;
        }
        if (!BridgeSyncType.SYNC.equals(a3.getB().c())) {
            JSONObject jSONObject6 = new JSONObject();
            if (c2 != null) {
                jSONObject6.put("error_url", "webPageUrl =  " + c2);
            }
            if (activity != null) {
                jSONObject6.put("error_activity", "activity = " + activity.getPackageName());
            }
            jSONObject6.put("error_msg", "js callSync the method does not support synchronous calls, bridgeName =  " + str);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("js_callSync_not_support_sync_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.a(2, "jsCallSync", jSONObject7, jSONObject6);
            return BridgeResult.b.b(BridgeResult.a, "The method does not support synchronous calls", null, 2, null);
        }
        if (!a(jsBridgeContext, a3.getB())) {
            JSONObject jSONObject8 = new JSONObject();
            if (c2 != null) {
                jSONObject8.put("error_url", "webPageUrl =  " + c2);
            }
            if (activity != null) {
                jSONObject8.put("error_activity", "activity = " + activity.getPackageName());
            }
            jSONObject8.put("error_msg", "js callSync error with no privilege, bridgeName =  " + str);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("js_callSync_no_privilege_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.a(3, "jsCallSync", jSONObject9, jSONObject8);
            return BridgeResult.b.c(BridgeResult.a, null, null, 3, null);
        }
        BridgeResult a6 = BridgeRegistry.a.a(a3, jSONObject, (IBridgeContext) ZeusTransformUtils.preCheckCast(jsBridgeContext, IBridgeContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (a6 == null) {
            JSONObject jSONObject10 = new JSONObject();
            if (c2 != null) {
                jSONObject10.put("error_url", "webPageUrl =  " + c2);
            }
            if (activity != null) {
                jSONObject10.put("error_activity", "activity = " + activity.getPackageName());
            }
            jSONObject10.put("error_msg", "js callSync error with null, bridgeName =  " + str);
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("js_callSync_null_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.a(4, "jsCallSync", jSONObject11, jSONObject10);
            return BridgeResult.b.a(BridgeResult.a, "js callSync error with result null", (JSONObject) null, 2, (Object) null);
        }
        Boolean d3 = BridgeManager.a.a().d();
        l.b(d3, "BridgeManager.bridgeConf…jsCallSuccessCostEnable()");
        if (d3.booleanValue()) {
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put(str + "_js_callSync_success_time_cost", System.currentTimeMillis() - currentTimeMillis);
            BridgeMonitor.a.b(0, "jsCallSync", jSONObject12, new JSONObject());
        }
        return a6;
    }

    public final void a(String str, @BridgePrivilege String str2) {
        l.d(str, Api.KEY_V1);
        l.d(str2, "privilege");
        ((Map) ZeusTransformUtils.preCheckCast(e, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, new f(null, str, str2, BridgeSyncType.ASYNC, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(JsBridgeContext jsBridgeContext, f fVar) {
        if (JsBridgeManager.a.a() == null || jsBridgeContext.c() == null) {
            return true;
        }
        IBridgeAuthenticator<String> a2 = JsBridgeManager.a.a();
        if (a2 == null) {
            l.a();
        }
        String c2 = jsBridgeContext.c();
        if (c2 == null) {
            l.a();
        }
        return a2.auth(c2, fVar);
    }

    public final boolean a(String str, String str2, Object obj) {
        l.d(str2, "eventNameWithNameSpace");
        l.d(obj, "webView");
        if (JsBridgeManager.a.a() == null || str == null) {
            return true;
        }
        f a2 = a(str2);
        if (a2 == null) {
            BridgeInfo a3 = a(this, str2, obj, null, 4, null);
            a2 = a3 != null ? a3.getB() : null;
        }
        if (a2 == null) {
            return false;
        }
        IBridgeAuthenticator<String> a4 = JsBridgeManager.a.a();
        if (a4 == null) {
            l.a();
        }
        return a4.auth(str, a2);
    }

    public static /* synthetic */ BridgeInfo a(JsBridgeRegistry jsBridgeRegistry, String str, Object obj, Lifecycle lifecycle, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        if ((i2 & 4) != 0) {
            lifecycle = (Lifecycle) ZeusTransformUtils.preCheckCast((Object) null, Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return jsBridgeRegistry.a(str, obj, lifecycle);
    }

    public final BridgeInfo a(String str, Object obj, Lifecycle lifecycle) {
        List b2;
        l.d(str, "bridgeNameWithNameSpace");
        ConcurrentHashMap<String, BridgeInfo> concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast((Object) null, ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj != null) {
            concurrentHashMap = a.a(obj, false);
        }
        if (concurrentHashMap != null) {
            BridgeInfo a2 = a.a(obj, str, concurrentHashMap);
            if (a2 != null) {
                return a2;
            }
        }
        ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap2 = c;
        BridgeInfo a3 = a(str, concurrentHashMap2, lifecycle);
        if (a3 == null) {
            a3 = BridgeRegistry.a.a(str, lifecycle);
        }
        if (a3 != null) {
            return a3;
        }
        if (!(!l.a(BridgeManager.a.a() != null ? r5.c() : null, false)) || (b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"."}, false, 0, 6, (Object) null)) == null || b2.size() <= 1) {
            return null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(b2.get(s.a(b2)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap != null) {
            BridgeInfo a4 = a.a(obj, str2, concurrentHashMap);
            if (a4 != null) {
                return a4;
            }
        }
        BridgeInfo a5 = a(str2, concurrentHashMap2, lifecycle);
        return a5 != null ? a5 : BridgeRegistry.a.a(str2, lifecycle);
    }

    private final f a(String str) {
        List b2;
        ConcurrentHashMap<String, f> concurrentHashMap = e;
        f fVar = (f) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar == null) {
            fVar = BridgeRegistry.a.a(str);
        }
        if (fVar != null) {
            return fVar;
        }
        if (!(!l.a(BridgeManager.a.a() != null ? r1.c() : null, false)) || (b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"."}, false, 0, 6, (Object) null)) == null || b2.size() <= 1) {
            return null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(b2.get(s.a(b2)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar2 = (f) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str2), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return fVar2 != null ? fVar2 : BridgeRegistry.a.a(str2);
    }

    private final BridgeInfo a(Object obj, String str, ConcurrentHashMap<String, BridgeInfo> concurrentHashMap) {
        m a2;
        Class cls;
        if (obj == null) {
            return null;
        }
        if (concurrentHashMap.containsKey(str)) {
            BridgeInfo bridgeInfo = (BridgeInfo) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            f b2 = bridgeInfo != null ? bridgeInfo.getB() : null;
            if (bridgeInfo != null && b2 != null && bridgeInfo.getC()) {
                return bridgeInfo;
            }
        }
        CopyOnWriteArrayList<BridgeTmpInfo> a3 = a(obj, (Object) null, false);
        if (a3.isEmpty()) {
            return null;
        }
        BridgeSDKInitHelper.a.a(str);
        if (BridgeRegistry.a.a().isEmpty()) {
            Iterator<k> it = BridgeSDKInitHelper.a.a().iterator();
            while (it.hasNext()) {
                k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (kVar != null) {
                    kVar.getSubscriberClassMap((Map) ZeusTransformUtils.preCheckCast(BridgeRegistry.a.a(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        Class cls2 = (Class) ZeusTransformUtils.preCheckCast(BridgeRegistry.a.a().get(str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BridgeTmpInfo bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast((Object) null, BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls2 != null) {
            int size = a3.size() - 1;
            while (size >= 0) {
                if (cls2.isAssignableFrom(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(a3.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass()) && (bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast(a3.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (a2 = com.bytedance.sdk.bridge.annotation.a.a((Class<?>) cls2)) != null) {
                    Iterator<f> it2 = a2.a().iterator();
                    while (it2.hasNext()) {
                        f fVar = (f) ZeusTransformUtils.preCheckCast(it2.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(fVar, "methodInfo");
                        String b3 = fVar.b();
                        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(b3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Bridge method name cannot be empty！"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        if (concurrentHashMap.containsKey(b3)) {
                            Logger logger = Logger.a;
                            String str2 = b;
                            StringBuilder sb = new StringBuilder();
                            cls = cls2;
                            sb.append("NOTE！NOTE！NOTE！ There is already a bridge method named [");
                            sb.append(b3);
                            sb.append("], and the old one will be overwritten.");
                            logger.b(str2, sb.toString());
                        } else {
                            cls = cls2;
                        }
                        BridgeInfo bridgeInfo2 = new BridgeInfo(bridgeTmpInfo.getA(), fVar, false, bridgeTmpInfo.getC(), 4, null);
                        Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(b3, "bridgeMethodName");
                        map.put(b3, bridgeInfo2);
                        cls2 = cls;
                    }
                }
                size--;
                cls2 = cls2;
            }
        }
        if (bridgeTmpInfo == null) {
            for (int size2 = a3.size() - 1; size2 >= 0; size2--) {
                m a4 = com.bytedance.sdk.bridge.annotation.a.a(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(a3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass());
                if (a4 != null) {
                    l.b(a4, "it");
                    Iterator<f> it3 = a4.a().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        f fVar2 = (f) ZeusTransformUtils.preCheckCast(it3.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(fVar2, "methodInfo");
                        String b4 = fVar2.b();
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(b4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            BridgeInfo bridgeInfo3 = new BridgeInfo(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(a3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), fVar2, false, ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(a3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC(), 4, null);
                            Map map2 = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            l.b(b4, "bridgeMethodName");
                            map2.put(b4, bridgeInfo3);
                            break;
                        }
                    }
                }
                if (concurrentHashMap.containsKey(str)) {
                    break;
                }
            }
        }
        if (concurrentHashMap.containsKey(str)) {
            BridgeInfo bridgeInfo4 = (BridgeInfo) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            f b5 = bridgeInfo4 != null ? bridgeInfo4.getB() : null;
            if (bridgeInfo4 != null && b5 != null && bridgeInfo4.getC()) {
                return bridgeInfo4;
            }
        }
        b();
        return null;
    }

    private final BridgeInfo a(String str, ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap, Lifecycle lifecycle) {
        Class cls;
        m a2;
        if (concurrentHashMap.containsKey(str)) {
            BridgeInfo a3 = BridgeRegistry.a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
            if (a3 != null) {
                if (a3.getD() == null && lifecycle != null && h.contains(str)) {
                    concurrentHashMap.remove(str);
                    Logger.a.b(b, "global is replace page");
                } else if (a3.getC()) {
                    return a3;
                }
            }
        }
        BridgeSDKInitHelper.a.a(str);
        if (BridgeRegistry.a.a().isEmpty()) {
            Iterator<k> it = BridgeSDKInitHelper.a.a().iterator();
            while (it.hasNext()) {
                k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (kVar != null) {
                    kVar.getSubscriberClassMap((Map) ZeusTransformUtils.preCheckCast(BridgeRegistry.a.a(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        Class cls2 = (Class) ZeusTransformUtils.preCheckCast(BridgeRegistry.a.a().get(str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BridgeTmpInfo bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast((Object) null, BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls2 != null) {
            int size = f.size() - 1;
            while (size >= 0) {
                CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList = f;
                if (!cls2.isAssignableFrom(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass()) || (bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (a2 = com.bytedance.sdk.bridge.annotation.a.a((Class<?>) cls2)) == null) {
                    cls = cls2;
                } else {
                    Iterator<f> it2 = a2.a().iterator();
                    BridgeTmpInfo bridgeTmpInfo2 = bridgeTmpInfo;
                    while (it2.hasNext()) {
                        f fVar = (f) ZeusTransformUtils.preCheckCast(it2.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(fVar, "methodInfo");
                        String b2 = fVar.b();
                        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Bridge method name cannot be empty！"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap2 = c;
                        Class cls3 = cls2;
                        List<BridgeInfo> list = (List) ZeusTransformUtils.preCheckCast(concurrentHashMap2.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (list == null) {
                            list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            l.b(b2, "bridgeMethodName");
                            map.put(b2, list);
                        }
                        BridgeInfo a4 = BridgeRegistry.a.a(list, lifecycle);
                        if (a4 == null) {
                            if (h.contains(b2) && bridgeTmpInfo.getC() == null) {
                                bridgeTmpInfo2 = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast((Object) null, BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                concurrentHashMap2.remove(b2);
                            } else {
                                list.add(new BridgeInfo(bridgeTmpInfo.getA(), fVar, false, bridgeTmpInfo.getC(), 4, null));
                            }
                        } else {
                            Boolean e2 = BridgeManager.a.a().e();
                            l.b(e2, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
                            if (e2.booleanValue() && !a4.getC()) {
                                list.add(new BridgeInfo(bridgeTmpInfo.getA(), fVar, false, bridgeTmpInfo.getC(), 4, null));
                            }
                        }
                        cls2 = cls3;
                    }
                    cls = cls2;
                    bridgeTmpInfo = bridgeTmpInfo2;
                }
                size--;
                cls2 = cls;
            }
        }
        if (bridgeTmpInfo == null) {
            for (int size2 = f.size() - 1; size2 >= 0; size2--) {
                m a5 = com.bytedance.sdk.bridge.annotation.a.a(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(f.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass());
                if (a5 != null) {
                    l.b(a5, "it");
                    Iterator<f> it3 = a5.a().iterator();
                    while (it3.hasNext()) {
                        f fVar2 = (f) ZeusTransformUtils.preCheckCast(it3.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(fVar2, "methodInfo");
                        String b3 = fVar2.b();
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(b3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap3 = c;
                            List<BridgeInfo> list2 = (List) ZeusTransformUtils.preCheckCast(concurrentHashMap3.get(b3), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (list2 == null) {
                                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                Map map2 = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                l.b(b3, "bridgeMethodName");
                                map2.put(b3, list2);
                            }
                            List<BridgeInfo> list3 = list2;
                            BridgeInfo a6 = BridgeRegistry.a.a(list3, lifecycle);
                            if (a6 == null) {
                                if (h.contains(b3) && ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(f.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC() == null) {
                                    concurrentHashMap3.remove(b3);
                                } else {
                                    CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList2 = f;
                                    list3.add(new BridgeInfo(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList2.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), fVar2, false, ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList2.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC(), 4, null));
                                }
                            } else {
                                Boolean e3 = BridgeManager.a.a().e();
                                l.b(e3, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
                                if (e3.booleanValue() && !a6.getC()) {
                                    CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList3 = f;
                                    list3.add(new BridgeInfo(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), fVar2, false, ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC(), 4, null));
                                }
                            }
                        }
                    }
                }
                if (concurrentHashMap.containsKey(str)) {
                    if (BridgeRegistry.a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle) != null) {
                        break;
                    }
                }
            }
        }
        if (concurrentHashMap.containsKey(str)) {
            BridgeInfo a7 = BridgeRegistry.a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
            f b4 = a7 != null ? a7.getB() : null;
            if (a7 != null && b4 != null && a7.getC()) {
                return a7;
            }
        }
        b();
        return null;
    }

    private final void b() {
        if (!l.a(BridgeManager.a.a() != null ? r0.a() : null, true)) {
            return;
        }
        StringBuilder sb = new StringBuilder("--------- Current JsBridgeMethod --------\n");
        Iterator<List<BridgeInfo>> it = c.values().iterator();
        while (it.hasNext()) {
            List list = (List) ZeusTransformUtils.preCheckCast(it.next(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(list, "infos");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                BridgeInfo bridgeInfo = (BridgeInfo) ZeusTransformUtils.preCheckCast(it2.next(), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                sb.append(bridgeInfo.getA());
                sb.append(":");
                sb.append(bridgeInfo.getB().b());
                sb.append("\n");
            }
        }
        Logger logger = Logger.a;
        String str = b;
        String sb2 = sb.toString();
        l.b(sb2, "sb.toString()");
        logger.a(str, sb2);
    }

    private final ConcurrentHashMap<String, BridgeInfo> a(Object obj, boolean z) {
        ConcurrentHashMap<String, BridgeInfo> concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast((Object) null, ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(d, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj2 = ((WeakReference) ZeusTransformUtils.preCheckCast(entry.getKey(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get();
            if (obj2 == null) {
                it.remove();
            } else if (l.a(obj2, obj)) {
                concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(entry.getValue(), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        if (!z || concurrentHashMap != null) {
            return concurrentHashMap;
        }
        ConcurrentHashMap<String, BridgeInfo> concurrentHashMap2 = new ConcurrentHashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(d, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(new WeakReference(obj), concurrentHashMap2);
        return concurrentHashMap2;
    }

    private final CopyOnWriteArrayList<BridgeTmpInfo> a(Object obj, Object obj2, boolean z) {
        CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(g, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj3 = ((WeakReference) ZeusTransformUtils.preCheckCast(entry.getKey(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get();
            if (obj3 == null) {
                it.remove();
            } else if (l.a(obj3, obj)) {
                copyOnWriteArrayList = (CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(entry.getValue(), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        if (z && obj2 != null) {
            copyOnWriteArrayList.add(new BridgeTmpInfo(obj2, false, null, 6, null));
            ((Map) ZeusTransformUtils.preCheckCast(g, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(new WeakReference(obj), copyOnWriteArrayList);
        }
        return copyOnWriteArrayList;
    }

    private final void a(Object obj) {
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(g, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj2 = ((WeakReference) ZeusTransformUtils.preCheckCast(entry.getKey(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get();
            if (obj2 == null || l.a(obj2, obj)) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(entry.getValue(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it2.hasNext()) {
                    Object a2 = ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(it2.next(), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
                    if (!ZeusTransformUtils.instanceOf(a2, AbsBridgeLifeCycleModule.class)) {
                        a2 = null;
                    }
                    AbsBridgeLifeCycleModule absBridgeLifeCycleModule = (AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(a2, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (absBridgeLifeCycleModule != null) {
                        absBridgeLifeCycleModule.i();
                    }
                }
                it.remove();
            }
        }
    }
}
