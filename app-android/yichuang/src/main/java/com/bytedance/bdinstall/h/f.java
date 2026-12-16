package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.bdinstall.h.a.f;
import com.bytedance.bdinstall.h.k;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;

/* compiled from: HonorOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends b<com.bytedance.bdinstall.h.a.f> {
    final com.bytedance.bdinstall.d.a a;
    final com.bytedance.bdinstall.d.b b;

    static /* synthetic */ boolean a(b bVar, Context context) {
        return super.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "HONOR";
    }

    @Override // com.bytedance.bdinstall.h.b, com.bytedance.bdinstall.h.k
    public /* synthetic */ boolean b(Context context) {
        return b(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f() {
        super("com.hihonor.id");
        this.a = new com.bytedance.bdinstall.d.a();
        this.b = new com.bytedance.bdinstall.d.b();
    }

    @Override // com.bytedance.bdinstall.h.b
    public t.b<com.bytedance.bdinstall.h.a.f, String> a() {
        return new t.b<com.bytedance.bdinstall.h.a.f, String>() { // from class: com.bytedance.bdinstall.h.f.1
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.f fVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.f) ZeusTransformUtils.preCheckCast(fVar, com.bytedance.bdinstall.h.a.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.f b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.f a(IBinder iBinder) {
                return f.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.f fVar) throws Exception {
                com.bytedance.bdinstall.h.a.f fVar2 = (com.bytedance.bdinstall.h.a.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.bdinstall.h.a.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (fVar2 == null) {
                    com.bytedance.bdinstall.q.c("honor# service is null");
                    return null;
                }
                fVar2.a(f.this.a);
                fVar2.b(f.this.b);
                return "";
            }
        };
    }

    @Override // com.bytedance.bdinstall.h.b
    public Intent a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }

    @Override // com.bytedance.bdinstall.h.b, com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k.a aVar = new k.a();
        try {
            new t(context2, a(context2), a()).a();
            aVar.b = this.a.a();
            aVar.c = this.b.a();
            com.bytedance.bdinstall.q.a("honor# getOaid " + aVar.b);
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return aVar;
        }
    }

    @Proxy("support")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"com.bytedance.bdinstall.oaid.OaidApi"})
    public static boolean b(b bVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(a(bVar, context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
