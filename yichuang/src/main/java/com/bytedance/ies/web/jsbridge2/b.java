package com.bytedance.ies.web.jsbridge2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.a;
import com.bytedance.ies.web.jsbridge2.h;
import com.bytedance.ies.web.jsbridge2.q;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbstractBridge.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b {
    private static final Pattern a = Pattern.compile("^[0-9a-zA-Z.]+$");
    protected Context d;
    protected Set<s> e;
    protected i f;
    protected String h;
    protected a j;
    h k;
    protected List<TimeLineEvent> l;
    protected Handler g = new Handler(Looper.getMainLooper());
    protected volatile boolean i = false;
    private final Map<String, h> b = new HashMap();
    private final q.a c = new q.a() { // from class: com.bytedance.ies.web.jsbridge2.b.1
    };

    public abstract void a(l lVar);

    public abstract void a(String str);

    public abstract String b();

    public abstract Context getContext(l lVar);

    static /* synthetic */ void a(b bVar, String str, String str2, int i, String str3, List list) {
        bVar.a(str, str2, i, str3, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(JSONObject jSONObject) {
        a(jSONObject.toString());
    }

    public View a() {
        return this.j.b();
    }

    public void invokeMethod(final String str) {
        if (this.i) {
            return;
        }
        final TimeLineEvent c = TimeLineEvent.a.a().b().a(TimeLineEvent.b.aL).c();
        j.a("Received call: " + str);
        this.g.post(new Runnable() { // from class: com.bytedance.ies.web.jsbridge2.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.i) {
                    return;
                }
                x xVar = null;
                try {
                    xVar = b.this.b(new JSONObject(str));
                } catch (JSONException e) {
                    j.b("Exception thrown while parsing function.", e);
                }
                if (xVar != null) {
                    xVar.j.add(c);
                }
                if (!x.a(xVar)) {
                    b.this.c(xVar);
                    return;
                }
                j.a("By pass invalid call: " + xVar);
                if (xVar != null) {
                    TimeLineEvent.a.a().a(TimeLineEvent.b.e, str).a(TimeLineEvent.b.d, TimeLineEvent.b.T).a(TimeLineEvent.b.as, xVar.j);
                    b bVar = b.this;
                    b.a(bVar, bVar.b(), xVar.d, 3, TimeLineEvent.b.T, xVar.j);
                    b.this.b(ai.a((Throwable) new aa(xVar.a, "Failed to parse invocation.")), xVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(x xVar) {
        q qVar = (q) ZeusTransformUtils.preCheckCast(y.c.c(), q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (qVar != null && qVar.a(this.j.b(), b(), xVar)) {
            qVar.a(this.j.b(), b(), xVar, this.c);
        } else {
            b(xVar);
        }
    }

    public void a(final x xVar) {
        if (this.i) {
            return;
        }
        final TimeLineEvent c = TimeLineEvent.a.a().b().a(TimeLineEvent.b.aL).c();
        this.g.post(new Runnable() { // from class: com.bytedance.ies.web.jsbridge2.b.3
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.i) {
                    return;
                }
                x xVar2 = xVar;
                if (xVar2 != null) {
                    xVar2.j.add(c);
                }
                if (!x.a(xVar)) {
                    b.this.c(xVar);
                    return;
                }
                j.a("By pass invalid call: " + xVar);
                if (xVar != null) {
                    TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.U).a(TimeLineEvent.b.as, xVar.j);
                    b bVar = b.this;
                    b.a(bVar, bVar.b(), xVar.d, 3, TimeLineEvent.b.U, xVar.j);
                    b.this.b(ai.a((Throwable) new aa(xVar.a, "Failed to parse invocation.")), xVar);
                }
            }
        });
    }

    public void a(String str, x xVar) {
        a(str);
    }

    public void a(JSONObject jSONObject, x xVar) {
        a(jSONObject.toString(), xVar);
    }

    public void c() {
        this.k.b();
        Iterator<h> it = this.b.values().iterator();
        while (it.hasNext()) {
            ((h) ZeusTransformUtils.preCheckCast(it.next(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        this.g.removeCallbacksAndMessages(null);
        this.i = true;
    }

    public final void b(x xVar) {
        a(xVar, true);
    }

    public final void a(x xVar, boolean z) {
        if (this.i) {
            return;
        }
        String b = b();
        TimeLineEvent.a.a().a(TimeLineEvent.b.a, b == null ? TimeLineEvent.b.h : b).a(TimeLineEvent.b.aJ, xVar.j);
        if (b == null) {
            return;
        }
        h b2 = b(xVar.g);
        if (b2 == null) {
            j.b("Received call with unknown namespace, " + xVar);
            TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.O).a(TimeLineEvent.b.as, xVar.j);
            a(b(), xVar.d, 2, TimeLineEvent.b.O, xVar.j);
            a(xVar, 2);
            b(ai.a((Throwable) new aa(-4, "Namespace " + xVar.g + " unknown.")), xVar);
            return;
        }
        g gVar = new g();
        gVar.b = b;
        gVar.a = ZeusTransformUtils.wrapperContext(this.d, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        gVar.c = b2;
        gVar.d = this.j.b();
        gVar.e = z;
        try {
            h.a a2 = b2.a(xVar, gVar);
            if (a2 == null) {
                j.b("Received call but not registered, " + xVar);
                TimeLineEvent.a.a().a(TimeLineEvent.b.d, TimeLineEvent.b.P).a(TimeLineEvent.b.as, xVar.j);
                a(b(), xVar.d, 2, TimeLineEvent.b.P, xVar.j);
                a(xVar, 2);
                b(ai.a((Throwable) new aa(-2, "Function " + xVar.d + " is not registered.")), xVar);
                return;
            }
            if (a2.a) {
                if (a2.c != null) {
                    b(a2.c, xVar);
                } else {
                    b(a2.b, xVar);
                }
            }
            a(b(), xVar.d, xVar.j);
        } catch (Exception e) {
            j.a("call finished with error, " + xVar, e);
            b(ai.a((Throwable) e), xVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(l lVar, af afVar) {
        this.d = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(lVar), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = lVar.e;
        this.e = lVar.j;
        this.k = new h(lVar, this, afVar);
        this.h = lVar.l;
        this.l = lVar.s;
        this.j = lVar.a != null ? new a.C0069a(lVar.a) : lVar.b;
        a(lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <T> void a(String str, T t) {
        String str2;
        JSONObject jSONObject;
        if (this.i) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(t, JSONObject.class) || ZeusTransformUtils.instanceOf(t, JSONArray.class)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("__msg_type", Api.KEY_V1);
                jSONObject2.put("__event_id", str);
                jSONObject2.put("__params", t);
                a(jSONObject2);
                return;
            } catch (JSONException unused) {
            }
        }
        String a2 = this.f.a((i) t);
        j.a("Sending js event: " + str);
        if (y.e.c() != null && ((y.a) ZeusTransformUtils.preCheckCast(y.e.c(), y.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aj.XSS_CALLBACK_ID_SWITCH)) {
            try {
                jSONObject = new JSONObject(a2);
            } catch (Exception unused2) {
                jSONObject = new JSONObject();
            }
            str2 = w.a().a("__msg_type", Api.KEY_V1).a("__event_id", str).a("__params", jSONObject).b();
        } else {
            str2 = "{\"__msg_type\":\"event\",\"__event_id\":\"" + str + "\",\"__params\":" + a2 + "}";
        }
        a(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, h hVar) {
        this.b.put(str, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(JSONObject jSONObject, x xVar) {
        if (this.i) {
            return;
        }
        if (TextUtils.isEmpty(xVar.f)) {
            j.a("By passing js callback due to empty callback: " + jSONObject);
            return;
        }
        if (xVar.i != null && xVar.i.booleanValue()) {
            j.a("hook by BDXBridge: " + xVar.toString());
            return;
        }
        TimeLineEvent.a.a().a(TimeLineEvent.b.aM, xVar.j);
        j.a("Invoking js callback: " + xVar.f);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", xVar.f);
            jSONObject2.put("__params", jSONObject);
            a(jSONObject2, xVar);
            TimeLineEvent.a.a().a(TimeLineEvent.b.aN, xVar.j);
        } catch (JSONException unused) {
            b(jSONObject.toString(), xVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(String str, x xVar) {
        JSONObject jSONObject;
        String b;
        if (this.i) {
            return;
        }
        if (TextUtils.isEmpty(xVar.f)) {
            j.a("By passing js callback due to empty callback: " + str);
            return;
        }
        if (xVar.i != null && xVar.i.booleanValue()) {
            j.a("hook by BDXBridge: " + xVar.toString());
            return;
        }
        TimeLineEvent.a.a().a(TimeLineEvent.b.aM, xVar.j);
        if (!str.startsWith("{") || !str.endsWith("}")) {
            j.a(new IllegalArgumentException("Illegal callback data: " + str));
        }
        j.a("Invoking js callback: " + xVar.f);
        if (!a.matcher(xVar.f).matches() || (y.e.c() != null && ((y.a) ZeusTransformUtils.preCheckCast(y.e.c(), y.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aj.XSS_CALLBACK_ID_SWITCH))) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            b = w.a().a("__msg_type", "callback").a("__callback_id", xVar.f).a("__params", jSONObject).b();
        } else {
            b = "{\"__msg_type\":\"callback\",\"__callback_id\":\"" + xVar.f + "\",\"__params\":" + str + "}";
        }
        a(b, xVar);
        TimeLineEvent.a.a().a(TimeLineEvent.b.aN, xVar.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public x b(JSONObject jSONObject) {
        if (this.i) {
            return null;
        }
        String optString = jSONObject.optString("__callback_id");
        String optString2 = jSONObject.optString("func");
        String b = b();
        if (b == null) {
            a(null, null, 3, TimeLineEvent.b.R, null);
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String string2 = jSONObject.getString(Api.COL_PARAM);
            String string3 = jSONObject.getString("JSSDK");
            String optString3 = jSONObject.optString("namespace");
            String optString4 = jSONObject.optString("__iframe_url");
            return x.a().a(string3).b(string).c(optString2).d(string2).e(optString).f(optString3).g(optString4).a(Boolean.valueOf(jSONObject.optBoolean("shouldHook", false))).a();
        } catch (JSONException e) {
            j.b("Failed to create call.", e);
            a(b, optString2, 3, TimeLineEvent.b.S, null);
            return x.a(optString, -5);
        }
    }

    private h b(String str) {
        if (TextUtils.equals(str, this.h) || TextUtils.isEmpty(str)) {
            return this.k;
        }
        return (h) ZeusTransformUtils.preCheckCast(this.b.get(str), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private void a(String str, String str2, int i, String str3, List<TimeLineEvent> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<s> it = this.e.iterator();
        while (it.hasNext()) {
            ((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, str2, i, str3, new ak(y.d, this.l, list2));
        }
    }

    private void a(x xVar, int i) {
        Iterator<s> it = this.e.iterator();
        while (it.hasNext()) {
            ((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(xVar, i, (Object) null);
        }
    }

    private void a(String str, String str2, List<TimeLineEvent> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<s> it = this.e.iterator();
        while (it.hasNext()) {
            ((s) ZeusTransformUtils.preCheckCast(it.next(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, str2, new ak(y.d, this.l, list2));
        }
    }
}
