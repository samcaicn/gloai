package com.bytedance.bdinstall;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Register.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ar extends i {
    static final long[] d = {10000, 30000, 60000, AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS, AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS, AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS, 180000, 180000};
    private static final long[] e = {180000, 360000, 540000, 540000, 900000, 1800000};
    private static final long[] f = {100, 15000, 20000, 20000, 60000, 60000, 180000, 180000, 540000, 540000};
    private final com.bytedance.bdinstall.a.b g;
    private final r h;
    private final com.bytedance.bdinstall.b.g i;
    private final com.bytedance.bdinstall.j.a j;
    private final com.bytedance.bdinstall.f.m k;
    private final ai l;

    @Override // com.bytedance.bdinstall.i
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.bdinstall.i
    public boolean e() {
        return true;
    }

    @Override // com.bytedance.bdinstall.i
    public String f() {
        return "r";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(ai aiVar, com.bytedance.bdinstall.f.m mVar, r rVar, com.bytedance.bdinstall.a.b bVar) {
        super((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar, a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar, mVar, rVar));
        com.bytedance.bdinstall.a.b bVar2 = (com.bytedance.bdinstall.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.bdinstall.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = mVar;
        this.l = aiVar;
        this.g = bVar2;
        this.h = rVar;
        this.i = mVar;
        this.j = (com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, String.valueOf(aiVar.a())), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static long a(Context context, ai aiVar, com.bytedance.bdinstall.f.m mVar, r rVar) {
        SharedPreferences a;
        if (rVar == null || (a = rVar.a(aiVar)) == null) {
            return 0L;
        }
        long j = a.getLong("register_time", 0L);
        ah h = mVar.h();
        if ((h != null && au.c(h.d()) && au.c(h.a())) || j == 0) {
            return j;
        }
        a.edit().putLong("register_time", 0L).apply();
        return 0L;
    }

    @Override // com.bytedance.bdinstall.i
    public long b() {
        return this.g.a() ? 21600000L : 43200000L;
    }

    @Override // com.bytedance.bdinstall.i
    public long[] c() {
        int f2 = this.k.f();
        if (f2 == 0) {
            return f;
        }
        if (f2 == 1) {
            return e;
        }
        if (f2 == 2) {
            return d;
        }
        q.a((Throwable) null);
        return e;
    }

    @Override // com.bytedance.bdinstall.i
    public boolean d() throws JSONException {
        q.a("Register#doRegister");
        JSONObject n = n();
        if (q.a()) {
            q.a("Register#doRegister result = " + n);
        }
        if (n == null) {
            return false;
        }
        boolean a = this.i.a(n, this.h, this.j);
        if (a) {
            a(System.currentTimeMillis());
        }
        return a;
    }

    private void a(long j) {
        SharedPreferences a = this.h.a(this.l);
        if (a != null) {
            a.edit().putLong("register_time", j).apply();
        }
    }

    public JSONObject n() throws JSONException {
        JSONObject o = o();
        JSONObject jSONObject = null;
        if (o == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Api.KEY_HEADER, o);
        jSONObject2.put(Api.KEY_MAGIC, Api.MSG_MAGIC);
        jSONObject2.put(Api.KEY_GEN_TIME, System.currentTimeMillis());
        if (q.a()) {
            q.a("register request header = " + jSONObject2);
        }
        String uri = Uri.parse(this.h.a().a()).buildUpon().appendQueryParameter("req_id", com.bytedance.bdinstall.l.o.a()).build().toString();
        this.c.a().b(true);
        boolean z = (TextUtils.isEmpty(o.optString(Api.KEY_DEVICE_ID)) || TextUtils.isEmpty(o.optString(Api.KEY_INSTALL_ID))) ? false : true;
        try {
            com.bytedance.bdinstall.c.c c = com.bytedance.bdinstall.l.e.a().c(this.l.a());
            if (c != null) {
                c.j();
            }
            jSONObject = d.a(this.l.c(), uri, jSONObject2, this.l.B(), this.l.K(), z);
            if (c != null) {
                c.k();
            }
            return jSONObject;
        } finally {
            this.c.a().b(false);
            com.bytedance.bdinstall.l.e.a(this.l, o, jSONObject);
        }
    }

    JSONObject o() {
        JSONObject d2 = this.k.d();
        JSONObject jSONObject = new JSONObject();
        au.a(jSONObject, d2);
        this.k.a(jSONObject, this.h);
        return jSONObject;
    }

    @Override // com.bytedance.bdinstall.i
    public void a(int i) {
        com.bytedance.bdinstall.c.c c = com.bytedance.bdinstall.l.e.a().c(this.b.a());
        if (c != null) {
            c.c(i);
        }
    }

    @Override // com.bytedance.bdinstall.i
    public void g() {
        com.bytedance.bdinstall.c.c c = com.bytedance.bdinstall.l.e.a().c(this.l.a());
        SharedPreferences a = com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.l.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.l);
        SharedPreferences.Editor edit = a.edit();
        if (!a.getBoolean("is_first_register_for_app", false) && edit != null) {
            edit.putBoolean("is_first_register_for_app", true);
            edit.apply();
            c.a(true);
        }
        com.bytedance.bdinstall.l.e.b(this.l);
    }

    @Override // com.bytedance.bdinstall.i
    public void a(boolean z) {
        com.bytedance.bdinstall.l.e.a().c(this.l.a()).setResult(z);
    }
}
