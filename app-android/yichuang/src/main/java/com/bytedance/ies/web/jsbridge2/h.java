package com.bytedance.ies.web.jsbridge2;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.ad;
import com.bytedance.ies.web.jsbridge2.af;
import com.bytedance.ies.web.jsbridge2.ag;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CallHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class h implements ag.a {
    private final i a;
    private final ae b;
    private final Map<String, c> c = new ConcurrentHashMap();
    private final Map<String, e.b> d = new ConcurrentHashMap();
    private final List<x> e = new ArrayList();
    private final Set<e> f = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<s> g;
    private final boolean h;
    private final boolean i;
    private final b j;
    private m k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(l lVar, b bVar, af afVar) {
        this.j = bVar;
        this.a = lVar.e;
        ae aeVar = new ae(afVar, lVar.m, lVar.n);
        this.b = aeVar;
        aeVar.a(this);
        aeVar.a(lVar.q);
        aeVar.a(lVar.r);
        this.g = lVar.j;
        this.h = lVar.i;
        this.i = lVar.p;
        this.k = lVar.v;
        TimeLineEvent.a.a().a(TimeLineEvent.b.k, Boolean.valueOf(afVar != null)).a(TimeLineEvent.b.ap, lVar.s);
    }

    private void c() {
        m mVar = this.k;
        if (mVar != null) {
            mVar.a();
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(x xVar, g gVar) throws Exception {
        c();
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.c.get(xVar.d), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            String str = gVar.b;
            if (TextUtils.isEmpty(str) || TimeLineEvent.b.X.equals(str)) {
                String b = this.j.b();
                if (!TextUtils.isEmpty(b)) {
                    gVar.b = b;
                    TimeLineEvent.a.a().a(TimeLineEvent.b.a, b).a(TimeLineEvent.b.aK, xVar.j);
                }
            }
            if (cVar != null) {
                ah a2 = a(gVar, cVar, xVar.j);
                gVar.f = a2;
                if (a2 == null) {
                    String str2 = TimeLineEvent.b.V;
                    if (TextUtils.isEmpty(gVar.b) || TimeLineEvent.b.X.equals(gVar.b)) {
                        str2 = TimeLineEvent.b.Y;
                    }
                    TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.V).a(TimeLineEvent.b.av, xVar.j);
                    a(gVar.b, xVar.d, 1, str2, xVar.j);
                    a(xVar, 1);
                    j.a("Permission denied, call: " + xVar);
                    throw new aa(-1, "Permission denied");
                }
                TimeLineEvent.a.a().a(TimeLineEvent.b.aO, xVar.j);
                if (ZeusTransformUtils.instanceOf(cVar, glide.class)) {
                    j.a("Processing stateless call: " + xVar);
                    if (y.a.c() != null) {
                        ((r) ZeusTransformUtils.preCheckCast(y.a.c(), r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(xVar, (f) ZeusTransformUtils.preCheckCast(cVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), gVar);
                    }
                    return a(xVar, (f) ZeusTransformUtils.preCheckCast(cVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), gVar);
                }
                if (ZeusTransformUtils.instanceOf(cVar, d.class)) {
                    j.a("Processing raw call: " + xVar);
                    if (y.a.c() != null) {
                        ((r) ZeusTransformUtils.preCheckCast(y.a.c(), r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(xVar, (d) ZeusTransformUtils.preCheckCast(cVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), gVar);
                    }
                    return a(xVar, (d) ZeusTransformUtils.preCheckCast(cVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2);
                }
            }
            e.b bVar = (e.b) ZeusTransformUtils.preCheckCast(this.d.get(xVar.d), e.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar != null) {
                e provideMethod = bVar.provideMethod();
                provideMethod.setName(xVar.d);
                ah a3 = a(gVar, provideMethod, xVar.j);
                gVar.f = a3;
                if (a3 == null) {
                    String str3 = TimeLineEvent.b.W;
                    if (TextUtils.isEmpty(gVar.b) || TimeLineEvent.b.X.equals(gVar.b)) {
                        str3 = TimeLineEvent.b.Z;
                    }
                    TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.W).a(TimeLineEvent.b.av, xVar.j);
                    a(gVar.b, xVar.d, 1, str3, xVar.j);
                    a(xVar, 1);
                    j.a("Permission denied, call: " + xVar);
                    provideMethod.onDestroy();
                    throw new aa(-1, "Permission denied");
                }
                j.a("Processing stateful call: " + xVar);
                TimeLineEvent.a.a().a(TimeLineEvent.b.aO, xVar.j);
                if (y.a.c() != null) {
                    ((r) ZeusTransformUtils.preCheckCast(y.a.c(), r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(xVar, provideMethod, gVar);
                }
                return a(xVar, provideMethod, gVar);
            }
            TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.Q).a(TimeLineEvent.b.av, xVar.j);
            a(gVar.b, xVar.d, 2, TimeLineEvent.b.Q, xVar.j);
            j.b("Received call: " + xVar + ", but not registered.");
            return null;
        } catch (af.a e) {
            j.a("No remote permission config fetched, call pending: " + xVar, e);
            TimeLineEvent.a.a().a(TimeLineEvent.b.G, e.getClass().getSimpleName()).a(TimeLineEvent.b.H, e.getMessage()).a(TimeLineEvent.b.aw, xVar.j);
            this.e.add(xVar);
            return new a(false, ai.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void a(String str, T t) {
        this.j.a(str, (String) t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, f<?, ?> fVar) {
        fVar.setName(str);
        this.c.put(str, fVar);
        j.a("JsBridge stateless method registered: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, e.b bVar) {
        this.d.put(str, (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        j.a("JsBridge stateful method registered: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, d dVar) {
        dVar.setName(str);
        this.c.put(str, dVar);
        j.a("JsBridge raw method registered: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.c.remove(str);
        this.d.remove(str);
        j.a("JsBridge method unregistered: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ae a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Iterator<e> it = this.f.iterator();
        while (it.hasNext()) {
            ((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).terminateActual();
        }
        this.f.clear();
        this.c.clear();
        this.d.clear();
        this.b.b(this);
    }

    private void a(String str, String str2, int i, String str3, List<TimeLineEvent> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<s> it = this.g.iterator();
        while (it.hasNext()) {
            ((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, str2, i, str3, new ak(y.d, this.j.l, list2));
        }
    }

    private void a(x xVar, int i) {
        Iterator<s> it = this.g.iterator();
        while (it.hasNext()) {
            ((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(xVar, i, (Object) null);
        }
    }

    private a a(x xVar, f fVar, g gVar) throws Exception {
        Object invoke = fVar.invoke(a(xVar.e, (c) fVar), gVar);
        JSONObject a2 = ai.a(invoke);
        boolean z = true;
        if (a2 != null) {
            return new a(z, a2);
        }
        return new a(z, ai.a(this.a, invoke));
    }

    private a a(final x xVar, final e eVar, g gVar) throws Exception {
        this.f.add(eVar);
        eVar.invokeActual(a(xVar.e, (c) eVar), gVar, new e.a() { // from class: com.bytedance.ies.web.jsbridge2.h.1
            @Override // com.bytedance.ies.web.jsbridge2.e.a
            public void a(Object obj) {
                if (h.this.j == null) {
                    return;
                }
                JSONObject a2 = ai.a(obj);
                if (a2 != null) {
                    h.this.j.b(a2, xVar);
                } else {
                    h.this.j.b(ai.a(h.this.a, obj), xVar);
                }
                h.this.f.remove(eVar);
            }

            @Override // com.bytedance.ies.web.jsbridge2.e.a
            public void a(Throwable th) {
                if (h.this.j == null) {
                    return;
                }
                h.this.j.b(ai.a(th), xVar);
                h.this.f.remove(eVar);
            }

            @Override // com.bytedance.ies.web.jsbridge2.e.a
            public void a(JSONObject jSONObject) {
                if (h.this.j == null) {
                    return;
                }
                h.this.j.b(jSONObject, xVar);
                h.this.f.remove(eVar);
            }
        });
        return new a(false, ai.a());
    }

    private a a(final x xVar, d dVar, ah ahVar) throws Exception {
        dVar.a(xVar, new ad(xVar.d, ahVar, new ad.a() { // from class: com.bytedance.ies.web.jsbridge2.h.2
            @Override // com.bytedance.ies.web.jsbridge2.ad.a
            public void a(String str) {
                if (str == null || h.this.j == null) {
                    return;
                }
                h.this.j.b(str, xVar);
            }
        }));
        return new a(false, ai.a());
    }

    private Object a(String str, c cVar) throws JSONException {
        return this.a.a(str, a(cVar)[0]);
    }

    private ah a(g gVar, c cVar, List<TimeLineEvent> list) {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.i || !gVar.e) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.a, gVar.b).a(TimeLineEvent.b.w, cVar.getName()).a(TimeLineEvent.b.x, cVar.getClass().getSimpleName()).a(TimeLineEvent.b.y, cVar.getPermissionGroup()).a(TimeLineEvent.b.v, (Object) true).a(TimeLineEvent.b.z, ah.PRIVATE.toString()).a(TimeLineEvent.b.ax, list2);
            return ah.PRIVATE;
        }
        return this.b.a(this.h, gVar.b, cVar, list2);
    }

    private static Type[] a(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass == null) {
            throw new IllegalStateException("Method is not parameterized?!");
        }
        return ((ParameterizedType) ZeusTransformUtils.preCheckCast(genericSuperclass, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActualTypeArguments();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CallHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        boolean a;
        String b;
        JSONObject c;

        private a(boolean z, String str) {
            this.a = z;
            this.b = str;
        }

        private a(boolean z, JSONObject jSONObject) {
            this.a = z;
            this.c = jSONObject;
        }
    }
}
