package com.bytedance.bdinstall;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Activator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends i {
    private boolean d;
    private final ai e;
    private final r f;
    private f g;

    @Override // com.bytedance.bdinstall.i
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.bdinstall.i
    public long b() {
        return 0L;
    }

    @Override // com.bytedance.bdinstall.i
    public boolean e() {
        return true;
    }

    @Override // com.bytedance.bdinstall.i
    public String f() {
        return "ac";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(ai aiVar, r rVar) {
        super((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
        this.d = false;
        this.e = aiVar;
        this.f = rVar;
        if (this.c != null) {
            this.g = this.c.b();
        }
    }

    @Override // com.bytedance.bdinstall.i
    public long[] c() {
        return ar.d;
    }

    @Override // com.bytedance.bdinstall.i
    public boolean d() {
        String n = n();
        if (TextUtils.isEmpty(n)) {
            return false;
        }
        try {
            if (this.c != null) {
                this.c.a().a(true);
            }
            com.bytedance.bdinstall.c.a d = com.bytedance.bdinstall.l.e.a().d(this.e.a());
            if (d != null) {
                d.g();
            }
            boolean a = d.a(this.e.c(), n, this.e.B(), this.e.K(), this.d);
            if (d != null) {
                d.h();
            }
            if (a) {
                this.d = true;
            }
            if (a) {
                h();
            }
            return a;
        } finally {
            if (this.c != null) {
                this.c.a().a(false);
            }
        }
    }

    private String n() {
        HashMap<String, String> a;
        String b = this.f.a().b();
        f fVar = this.g;
        if (fVar != null) {
            b = fVar.a(this.a, new StringBuilder(b), (String) null, true, Level.L0);
        }
        StringBuilder sb = new StringBuilder(b);
        try {
            float p = p();
            d.a(sb, "req_id", com.bytedance.bdinstall.l.o.a());
            com.bytedance.bdinstall.e.b N = this.e.N();
            if (N != null) {
                d.a(sb, "app_trait", N.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
            d.a(sb, "timezone", p + "");
            String d = this.e.d();
            if (!TextUtils.isEmpty(d)) {
                d.a(sb, "package", d);
                d.a(sb, "real_package_name", this.a.getPackageName());
            }
            try {
                d.a(sb, "carrier", com.bytedance.bdinstall.l.q.a(this.e));
                d.a(sb, "mcc_mnc", com.bytedance.bdinstall.l.q.b(this.e));
                d.a(sb, "sim_region", com.bytedance.bdinstall.l.q.c(this.e));
            } catch (Exception e) {
                e.printStackTrace();
            }
            e.a(this.a, this.e, sb);
            d.a(sb, "app_version_minor", this.e.f());
            d.a(sb, "custom_bt", String.valueOf(o()));
            ab S = this.e.S();
            if (S != null && (a = S.a(Level.L0)) != null) {
                Iterator<Map.Entry<String, String>> it = a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    d.a(sb, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            q.a(th);
            return sb.toString();
        }
    }

    private long o() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    private float p() {
        float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
        if (rawOffset < -12.0f) {
            rawOffset = -12.0f;
        }
        if (rawOffset > 12.0f) {
            return 12.0f;
        }
        return rawOffset;
    }

    @Override // com.bytedance.bdinstall.i
    public void a(int i) {
        com.bytedance.bdinstall.c.a d = com.bytedance.bdinstall.l.e.a().d(this.b.a());
        if (d != null) {
            d.a(i);
        }
    }

    @Override // com.bytedance.bdinstall.i
    public void g() {
        com.bytedance.bdinstall.c.a d = com.bytedance.bdinstall.l.e.a().d(this.e.a());
        SharedPreferences a = com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e);
        SharedPreferences.Editor edit = a.edit();
        if (!a.getBoolean("is_first_activate_for_app", false) && edit != null) {
            edit.putBoolean("is_first_activate_for_app", true);
            edit.apply();
            d.a(true);
        }
        com.bytedance.bdinstall.l.e.c(this.e);
    }

    @Override // com.bytedance.bdinstall.i
    public void a(boolean z) {
        com.bytedance.bdinstall.l.e.a().d(this.e.a()).setResult(z);
    }
}
