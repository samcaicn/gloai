package com.bytedance.android.live.browser.jsbridge;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.ILifecycleProvider;
import com.bytedance.android.live.browser.JsBridgeUtils;
import com.bytedance.android.live.browser.jsbridge.xbridge.ReadableMapImpl;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.xbridge.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.o;
import org.json.JSONObject;

/* compiled from: XbridgeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/XbridgeManager;", "", "()V", "TAG", "", "adaptXBridgeCode", "Lorg/json/JSONObject;", "data", "code", "initXBridgeList", "", "registerXBridgeForAnnie", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "registerXbridge", "activity", "Landroid/app/Activity;", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "hybridType", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XbridgeManager {

    /* renamed from: a, reason: collision with root package name */
    public static final XbridgeManager f3086a = new XbridgeManager();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"<anonymous>", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$2$1$1$1", "provideMethod", "()Lcom/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$2$1$1$1;", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$2$1$1", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$$special$$inlined$forEach$lambda$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3097a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map.Entry f3098b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IJsBridgeManager f3099c;
        final /* synthetic */ int d;

        f(String str, Map.Entry entry, IJsBridgeManager iJsBridgeManager, int i) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
            IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
            this.f3097a = str;
            this.f3098b = entry2;
            this.f3099c = iJsBridgeManager2;
            this.d = i;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.browser.jsbridge.x$f$1] */
        public final AnonymousClass1 a() {
            return new com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject>() { // from class: com.bytedance.android.live.browser.jsbridge.x.f.1
                public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
                    a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
                }

                public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
                    kotlin.jvm.internal.l.d(jSONObject, "params");
                    kotlin.jvm.internal.l.d(gVar, "context");
                    Logger.d("XbridgeManager", "xbridge start,fun name:" + f.this.f3097a);
                    jSONObject.put("func", f.this.f3097a);
                    ((com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(f.this.f3098b.getValue(), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite")).a().handle((com.bytedance.ies.xbridge.n) ZeusTransformUtils.preCheckCast(new ReadableMapImpl(jSONObject), com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite"), (c.b) ZeusTransformUtils.preCheckCast(new c.b() { // from class: com.bytedance.android.live.browser.jsbridge.x.f.1.1
                        public void a(Map<String, Object> map) {
                            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                            kotlin.jvm.internal.l.d(map2, "data");
                            Object obj = map2.get("data");
                            if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                                finishWithResult(new JSONObject((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")));
                                Logger.d("XbridgeManager", "xbridge end,fun name:" + f.this.f3097a);
                                return;
                            }
                            finishWithResult(new JSONObject(map2));
                            Logger.d("XbridgeManager", "xbridge data is error,fun name:" + f.this.f3097a);
                        }
                    }, c.b.class, "com.byted.broadcast.lite"), f.this.d == 2 ? com.bytedance.ies.xbridge.e.c : com.bytedance.ies.xbridge.e.b);
                }

                public void onTerminate() {
                    ((com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(f.this.f3098b.getValue(), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite")).a().release();
                }
            };
        }
    }

    private XbridgeManager() {
    }

    public final void a(Activity activity, IJsBridgeManager iJsBridgeManager, int i2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(iJsBridgeManager2, "jsBridgeManager");
        com.bytedance.ies.xbridge.model.b.c cVar = new com.bytedance.ies.xbridge.model.b.c();
        cVar.a(Context.class, activity2);
        cVar.b(com.bytedance.ies.xbridge.a.b.class, new j());
        cVar.b(c.e.class, new g(activity2, iJsBridgeManager2));
        cVar.b(com.bytedance.ies.xbridge.a.a.class, new h(activity2, iJsBridgeManager2));
        a();
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.d.class);
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.h.class);
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.l.class);
        com.bytedance.ies.xbridge.f fVar = new com.bytedance.ies.xbridge.f();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JsBridgeUtils.f3143a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Class cls = (Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite");
            if (cls != null) {
                com.bytedance.ies.xbridge.c cVar2 = (com.bytedance.ies.xbridge.c) ZeusTransformUtils.preCheckCast(cls.newInstance(), com.bytedance.ies.xbridge.c.class, "com.byted.broadcast.lite");
                fVar.a(cVar2.getName(), (com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(new i(cVar2, fVar, cVar), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite"));
            } else {
                throw new kotlin.u("null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.XBridgeMethod>");
            }
        }
        Iterator it2 = fVar.a().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            iJsBridgeManager2.a(str, (e.b) ZeusTransformUtils.preCheckCast(new f(str, entry, iJsBridgeManager2, i2), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$contextProviderFactory$1$1", "Lcom/bytedance/ies/xbridge/api/INameSpaceProvider;", "getNameSpace", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements com.bytedance.ies.xbridge.a.b {
        j() {
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$contextProviderFactory$1$2", "Lcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;", "sendJsEvent", "", "eventName", "", "params", "Lcom/bytedance/ies/xbridge/XReadableMap;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements c.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3102a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IJsBridgeManager f3103b;

        g(Activity activity, IJsBridgeManager iJsBridgeManager) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
            this.f3102a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.f3103b = iJsBridgeManager2;
        }

        public void a(String str, com.bytedance.ies.xbridge.n nVar) {
            JSONObject jSONObject;
            com.bytedance.ies.xbridge.n nVar2 = (com.bytedance.ies.xbridge.n) ZeusTransformUtils.wrapperContextForParams(nVar, com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "eventName");
            if (nVar2 == null || (jSONObject = com.bytedance.ies.xbridge.f.b.a.a(nVar2)) == null) {
                jSONObject = new JSONObject();
            }
            this.f3103b.a().a(str, jSONObject);
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$contextProviderFactory$1$3", "Lcom/bytedance/ies/xbridge/api/IContainerIDProvider;", "provideContainerID", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements com.bytedance.ies.xbridge.a.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3104a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IJsBridgeManager f3105b;

        h(Activity activity, IJsBridgeManager iJsBridgeManager) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
            this.f3104a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.f3105b = iJsBridgeManager2;
        }

        public String a() {
            String i;
            ILiveHybridContainer f = this.f3105b.f();
            return (f == null || (i = f.i()) == null) ? this.f3105b.a().toString() : i;
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0005"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXbridge$1$1$1", "Lcom/bytedance/ies/xbridge/XBridgeMethodProvider;", "provideMethod", "Lcom/bytedance/ies/xbridge/XBridgeMethod;", "livehybrid-impl_release", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$$special$$inlined$forEach$lambda$1"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements com.bytedance.ies.xbridge.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.c f3106a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.f f3107b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.model.b.c f3108c;

        i(com.bytedance.ies.xbridge.c cVar, com.bytedance.ies.xbridge.f fVar, com.bytedance.ies.xbridge.model.b.c cVar2) {
            this.f3106a = (com.bytedance.ies.xbridge.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.ies.xbridge.c.class, "com.byted.broadcast.lite");
            this.f3107b = fVar;
            this.f3108c = cVar2;
        }

        public com.bytedance.ies.xbridge.c a() {
            this.f3106a.setProviderFactory(this.f3108c);
            com.bytedance.ies.xbridge.c cVar = this.f3106a;
            kotlin.jvm.internal.l.b(cVar, "bridgeMethod");
            return cVar;
        }
    }

    private final void a() {
        Map a2 = com.bytedance.ies.xbridge.b.a.a(com.bytedance.ies.xbridge.e.c, "DEFAULT");
        if (a2 != null) {
            Iterator it = a2.entrySet().iterator();
            while (it.hasNext()) {
                JsBridgeUtils.f3143a.a((Class<? extends Object>) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), Class.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void a(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJSBridgeManager2, "jsBridgeManager");
        com.bytedance.ies.xbridge.model.b.c cVar = new com.bytedance.ies.xbridge.model.b.c();
        cVar.a(Context.class, (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iJSBridgeManager2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        cVar.b(com.bytedance.ies.xbridge.a.b.class, new e());
        cVar.b(c.e.class, new b(iJSBridgeManager2));
        cVar.b(com.bytedance.ies.xbridge.a.a.class, new c(iJSBridgeManager2));
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.d.class);
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.h.class);
        JsBridgeUtils.f3143a.a(com.bytedance.ies.xbridge.c.a.l.class);
        com.bytedance.ies.xbridge.e.a.a.b.a();
        a();
        com.bytedance.ies.xbridge.f fVar = new com.bytedance.ies.xbridge.f();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JsBridgeUtils.f3143a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Class cls = (Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite");
            if (cls != null) {
                com.bytedance.ies.xbridge.c cVar2 = (com.bytedance.ies.xbridge.c) ZeusTransformUtils.preCheckCast(cls.newInstance(), com.bytedance.ies.xbridge.c.class, "com.byted.broadcast.lite");
                fVar.a(cVar2.getName(), (com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(new d(cVar2, fVar, cVar), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite"));
            } else {
                throw new kotlin.u("null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.XBridgeMethod>");
            }
        }
        Iterator it2 = fVar.a().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            iJSBridgeManager2.a(str, (e.b) ZeusTransformUtils.preCheckCast(new a(str, entry, iJSBridgeManager2), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$contextProviderFactory$1$1", "Lcom/bytedance/ies/xbridge/api/INameSpaceProvider;", "getNameSpace", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements com.bytedance.ies.xbridge.a.b {
        e() {
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$contextProviderFactory$1$2", "Lcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;", "sendJsEvent", "", "eventName", "", "params", "Lcom/bytedance/ies/xbridge/XReadableMap;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements c.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IJSBridgeManager f3092a;

        b(IJSBridgeManager iJSBridgeManager) {
            this.f3092a = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        }

        public void a(String str, com.bytedance.ies.xbridge.n nVar) {
            JSONObject jSONObject;
            com.bytedance.ies.xbridge.n nVar2 = (com.bytedance.ies.xbridge.n) ZeusTransformUtils.wrapperContextForParams(nVar, com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "eventName");
            if (nVar2 == null || (jSONObject = com.bytedance.ies.xbridge.f.b.a.a(nVar2)) == null) {
                jSONObject = new JSONObject();
            }
            this.f3092a.a(str, (String) jSONObject);
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$contextProviderFactory$1$3", "Lcom/bytedance/ies/xbridge/api/IContainerIDProvider;", "provideContainerID", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements com.bytedance.ies.xbridge.a.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IJSBridgeManager f3093a;

        c(IJSBridgeManager iJSBridgeManager) {
            this.f3093a = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        }

        public String a() {
            return this.f3093a.d().c();
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0005"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$1$1$1", "Lcom/bytedance/ies/xbridge/XBridgeMethodProvider;", "provideMethod", "Lcom/bytedance/ies/xbridge/XBridgeMethod;", "livehybrid-impl_release", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$$special$$inlined$forEach$lambda$3"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements com.bytedance.ies.xbridge.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.c f3094a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.f f3095b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.xbridge.model.b.c f3096c;

        d(com.bytedance.ies.xbridge.c cVar, com.bytedance.ies.xbridge.f fVar, com.bytedance.ies.xbridge.model.b.c cVar2) {
            this.f3094a = (com.bytedance.ies.xbridge.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.ies.xbridge.c.class, "com.byted.broadcast.lite");
            this.f3095b = fVar;
            this.f3096c = cVar2;
        }

        public com.bytedance.ies.xbridge.c a() {
            this.f3094a.setProviderFactory(this.f3096c);
            com.bytedance.ies.xbridge.c cVar = this.f3094a;
            kotlin.jvm.internal.l.b(cVar, "bridgeMethod");
            return cVar;
        }
    }

    /* compiled from: XbridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0002\u0000\u0003\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0002\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007¸\u0006\b"}, d2 = {"com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$2$1$1", "Lcom/bytedance/android/annie/bridge/ILifecycleProvider;", "provideMethod", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$2$1$1$provideMethod$1", "()Lcom/bytedance/android/live/browser/jsbridge/XbridgeManager$registerXBridgeForAnnie$2$1$1$provideMethod$1;", "release", "", "livehybrid-impl_release", "com/bytedance/android/live/browser/jsbridge/XbridgeManager$$special$$inlined$forEach$lambda$4"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.x$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements ILifecycleProvider {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3087a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map.Entry f3088b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IJSBridgeManager f3089c;

        a(String str, Map.Entry entry, IJSBridgeManager iJSBridgeManager) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            this.f3087a = str;
            this.f3088b = entry2;
            this.f3089c = iJSBridgeManager2;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(b(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.browser.jsbridge.x$a$1] */
        public AnonymousClass1 b() {
            return new com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject>() { // from class: com.bytedance.android.live.browser.jsbridge.x.a.1
                public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
                    a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
                }

                public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
                    kotlin.jvm.internal.l.d(jSONObject, "params");
                    kotlin.jvm.internal.l.d(gVar, "context");
                    Logger.d("XbridgeManager", "xbridge start,fun name:" + a.this.f3087a);
                    jSONObject.put("func", a.this.f3087a);
                    ((com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(a.this.f3088b.getValue(), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite")).a().handle((com.bytedance.ies.xbridge.n) ZeusTransformUtils.preCheckCast(new ReadableMapImpl(jSONObject), com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite"), (c.b) ZeusTransformUtils.preCheckCast(new c.b() { // from class: com.bytedance.android.live.browser.jsbridge.x.a.1.1
                        public void a(Map<String, Object> map) {
                            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                            kotlin.jvm.internal.l.d(map2, "data");
                            Object obj = map2.get("data");
                            if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                                finishWithResult(XbridgeManager.f3086a.a(new JSONObject((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")), map2.get("code")));
                                Logger.d("XbridgeManager", "xbridge end,fun name:" + a.this.f3087a);
                                return;
                            }
                            finishWithResult(XbridgeManager.a(XbridgeManager.f3086a, new JSONObject(map2), null, 2, null));
                            Logger.d("XbridgeManager", "xbridge data is error,fun name:" + a.this.f3087a);
                        }
                    }, c.b.class, "com.byted.broadcast.lite"), a.this.f3089c.d().b() == IHybridComponent.b.LYNX ? com.bytedance.ies.xbridge.e.c : com.bytedance.ies.xbridge.e.b);
                }

                public void onTerminate() {
                    ((com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(a.this.f3088b.getValue(), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite")).a().release();
                }
            };
        }

        @Override // com.bytedance.android.annie.bridge.ILifecycleProvider
        public void a() {
            ((com.bytedance.ies.xbridge.d) ZeusTransformUtils.preCheckCast(this.f3088b.getValue(), com.bytedance.ies.xbridge.d.class, "com.byted.broadcast.lite")).a().release();
        }
    }

    static /* synthetic */ JSONObject a(XbridgeManager xbridgeManager, JSONObject jSONObject, Object obj, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        return xbridgeManager.a(jSONObject, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject a(JSONObject jSONObject, Object obj) {
        try {
            o.a aVar = kotlin.o.a;
            if (jSONObject.opt("__code") == null) {
                Object opt = jSONObject.opt("code");
                if (opt != null) {
                    obj = opt;
                }
                if (obj != null) {
                    jSONObject.put("__code", obj);
                }
            }
            kotlin.o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            kotlin.o.f(kotlin.p.a(th));
        }
        return jSONObject;
    }
}
