package com.bytedance.bdinstall.h;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OaidFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.BRAND.equals("Pico")) {
            return new r();
        }
        if (com.bytedance.bdinstall.l.p.s()) {
            return new q(new u());
        }
        if ((com.bytedance.bdinstall.l.p.t() && u.a()) || com.bytedance.bdinstall.l.p.u()) {
            return new u();
        }
        if (p.a()) {
            return new p(context2);
        }
        if (com.bytedance.bdinstall.l.p.m() && com.bytedance.bdinstall.l.p.n()) {
            com.bytedance.bdinstall.q.a("honor# old honor oaid");
            return new e();
        }
        if (com.bytedance.bdinstall.l.p.m() && !com.bytedance.bdinstall.l.p.n()) {
            com.bytedance.bdinstall.q.a("honor# new honor oaid");
            return new f();
        }
        if (com.bytedance.bdinstall.l.p.C()) {
            return new e();
        }
        if (com.bytedance.bdinstall.l.p.x()) {
            return new q();
        }
        if (com.bytedance.bdinstall.l.p.w()) {
            return new h();
        }
        if (Build.VERSION.SDK_INT > 28) {
            if (com.bytedance.bdinstall.l.p.y()) {
                return new s();
            }
            if (com.bytedance.bdinstall.l.p.A()) {
                return new i();
            }
            if (com.bytedance.bdinstall.l.p.z()) {
                return new g();
            }
            if (com.bytedance.bdinstall.l.p.B()) {
                return new a();
            }
            d dVar = new d(context2);
            return a(dVar, context2) ? dVar : new c();
        }
        if (com.bytedance.bdinstall.l.p.o() || !e.a(context2)) {
            return null;
        }
        return new e();
    }

    @Proxy("support")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"com.bytedance.bdinstall.oaid.OaidApi"})
    public static boolean a(d dVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(dVar.b(context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
