package com.bytedance.framwork.core.b;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.b.f.e;
import com.bytedance.framwork.core.b.f.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LogReportManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.bytedance.framwork.core.b.e.b {
    private long a;
    private int b;
    private int c;
    private c d;
    private String e;
    private Context f;
    private JSONObject g;
    private volatile boolean h;
    private volatile boolean i;
    private long j;
    private long k;

    @Override // com.bytedance.framwork.core.b.e.b
    public void onTimeEvent(long j) {
        long j2 = this.k;
        if (j2 > 0 && j - this.j > j2) {
            e();
        }
        a(false);
    }

    public b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = 0L;
        this.b = 120;
        this.c = 100;
        this.h = true;
        this.i = false;
        this.f = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = c.a(context2);
        this.e = str;
    }

    public void a() {
        com.bytedance.framwork.core.b.e.c.a().a(this);
        String str = this.e;
        com.bytedance.framwork.core.b.d.d.a(str, new com.bytedance.framwork.core.b.d.a(this.f, str));
    }

    private List<com.bytedance.framwork.core.b.c.a> a(int i) {
        return this.d.a(Integer.parseInt(this.e), i);
    }

    private long g() {
        return this.d.a(this.e);
    }

    public boolean a(boolean z) {
        if (!this.h || this.i) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long g = g();
        if (g <= 0) {
            return true;
        }
        if (!z && g <= this.c && (currentTimeMillis - this.a) / 1000 <= this.b) {
            return false;
        }
        this.a = currentTimeMillis;
        return c();
    }

    private int b(long j) {
        return this.d.a(this.e, j);
    }

    public int b() {
        return b(2147483647L);
    }

    public boolean c() {
        List<com.bytedance.framwork.core.b.c.a> a = a(this.c);
        if (f.a(a)) {
            return true;
        }
        long j = -1;
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONArray();
            LinkedList linkedList = new LinkedList();
            Iterator<com.bytedance.framwork.core.b.c.a> it = a.iterator();
            while (it.hasNext()) {
                com.bytedance.framwork.core.b.c.a aVar = (com.bytedance.framwork.core.b.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.framwork.core.b.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                long j2 = aVar.a;
                if (j2 > j) {
                    j = j2;
                }
                String str = aVar.e;
                linkedList.add(aVar);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("log_id", j2);
                    jSONObject.put("d_s_t", System.currentTimeMillis());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("payload", jSONObject);
                    jSONObject2.put("log_type", jSONObject.opt("log_type"));
                    jSONArray.put(jSONObject2);
                } catch (Throwable unused) {
                }
            }
            z = a(jSONArray, false);
            if (z) {
                b(j);
            }
        } catch (Throwable unused2) {
        }
        return z;
    }

    private boolean a(JSONArray jSONArray, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (e.a(jSONArray)) {
                return false;
            }
            jSONObject.put("data", jSONArray);
            JSONObject jSONObject2 = this.g;
            if (jSONObject2 == null) {
                return true;
            }
            jSONObject.put(Api.KEY_HEADER, jSONObject2);
            return com.bytedance.framwork.core.b.d.d.a(this.e, jSONObject.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public void d() {
        b(com.bytedance.framwork.core.b.b.c.a(this.e));
        c(com.bytedance.framwork.core.b.b.c.b(this.e));
        a(com.bytedance.framwork.core.b.b.c.c(this.e));
        com.bytedance.framwork.core.b.d.b b = com.bytedance.framwork.core.b.d.d.b(this.e);
        if (ZeusTransformUtils.instanceOf(b, com.bytedance.framwork.core.b.d.a.class)) {
            ((com.bytedance.framwork.core.b.d.a) ZeusTransformUtils.preCheckCast(b, com.bytedance.framwork.core.b.d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((String) null);
        }
    }

    private void b(int i) {
        if (i <= 0) {
            return;
        }
        this.b = i;
    }

    private void c(int i) {
        if (i <= 0) {
            return;
        }
        this.c = i;
    }

    private void a(JSONObject jSONObject) {
        this.g = jSONObject;
    }

    public void a(long j) {
        this.h = false;
        this.j = System.currentTimeMillis();
        this.k = j;
    }

    public void e() {
        this.h = true;
        this.k = 0L;
    }

    public void f() {
        this.i = true;
    }
}
