package com.bytedance.bdinstall.f;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DRCommonHeader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    protected final Context a;
    protected final ai b;
    private final Map<Class<?>, d> c;
    private boolean d;
    private JSONObject e;
    private boolean f;
    private com.bytedance.bdinstall.r g;
    private int h;

    public i(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new LinkedHashMap(32);
        this.d = false;
        this.h = 0;
        this.e = new JSONObject();
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = rVar;
        this.b = aiVar;
    }

    public synchronized boolean a() {
        boolean z;
        if (c()) {
            Log.d("DRCommonHeader", "load: mAllReady is true  header : " + b().toString());
            return true;
        }
        if (!this.d) {
            this.d = true;
            this.c.put(e.class, new e(this.a));
            this.c.put(o.class, new o(this.a));
            this.c.put(u.class, new u(this.a));
            this.c.put(x.class, new x());
            this.c.put(s.class, new s(this.a, this.b));
            this.c.put(aa.class, new aa(this.a, this.b));
            this.c.put(n.class, new n(this.a, this.b, this.g));
            this.c.put(p.class, new p(this.a, this.b));
        }
        JSONObject b = b();
        JSONObject jSONObject = new JSONObject();
        au.a(jSONObject, b);
        Iterator<d> it = this.c.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!dVar.a || dVar.c || a(dVar)) {
                try {
                    dVar.b(jSONObject);
                    dVar.a = dVar.a(jSONObject);
                } catch (SecurityException unused) {
                } catch (JSONException e) {
                    com.bytedance.bdinstall.q.a(e);
                }
            }
            if (!dVar.a && !dVar.b) {
                z = false;
                z2 &= z;
                this.e = jSONObject;
                Log.d("DRCommonHeader", "load: allReady : " + z2 + " mHeader : " + this.e.toString());
                this.f = z2;
            }
            z = true;
            z2 &= z;
            this.e = jSONObject;
            Log.d("DRCommonHeader", "load: allReady : " + z2 + " mHeader : " + this.e.toString());
            this.f = z2;
        }
        return this.f;
    }

    public JSONObject b() {
        return this.e;
    }

    public boolean c() {
        return this.f;
    }

    private boolean a(d dVar) {
        boolean z = !au.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && dVar.d;
        if (com.bytedance.bdinstall.q.a()) {
            com.bytedance.bdinstall.q.a("needSyncFromSub " + dVar + " " + z);
        }
        return z;
    }
}
