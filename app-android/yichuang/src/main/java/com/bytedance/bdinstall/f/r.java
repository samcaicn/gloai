package com.bytedance.bdinstall.f;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.BDInstall;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LocaleDeviceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r extends m {
    public r(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar, rVar);
    }

    @Override // com.bytedance.bdinstall.f.m
    public void c() {
        super.c();
        if (this.b.o() ? BDInstall.getAdIdConfig().b() : BDInstall.getInstance(String.valueOf(this.b.a())).q().b()) {
            com.bytedance.bdinstall.h.j.a(this.a).a();
        }
    }

    @Override // com.bytedance.bdinstall.f.m
    public void a() {
        super.a();
        if (this.b.O() || !this.b.P()) {
            return;
        }
        if (com.bytedance.bdinstall.l.p.E() && com.bytedance.bdinstall.l.p.a(this.a)) {
            com.bytedance.bdinstall.q.a("target r, not clean");
        } else {
            com.bytedance.bdinstall.t.b(this.b.b(), new k(this.b));
        }
    }
}
