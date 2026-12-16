package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.a.h;
import com.bytedance.bdinstall.h.k;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommonOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c extends b<com.bytedance.bdinstall.h.a.h> {
    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Common";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c() {
        super("com.mdid.msa");
    }

    @Override // com.bytedance.bdinstall.h.b, com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(context2, context2.getPackageName());
        return super.c(context2);
    }

    @Override // com.bytedance.bdinstall.h.b
    public t.b<com.bytedance.bdinstall.h.a.h, String> a() {
        return new t.b<com.bytedance.bdinstall.h.a.h, String>() { // from class: com.bytedance.bdinstall.h.c.1
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.h hVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.h) ZeusTransformUtils.preCheckCast(hVar, com.bytedance.bdinstall.h.a.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.h b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.h a(IBinder iBinder) {
                return h.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.h hVar) throws Exception {
                com.bytedance.bdinstall.h.a.h hVar2 = (com.bytedance.bdinstall.h.a.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.bdinstall.h.a.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (hVar2 == null) {
                    return null;
                }
                return hVar2.a();
            }
        };
    }

    @Override // com.bytedance.bdinstall.h.b
    public Intent a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", context2.getPackageName());
        return intent;
    }

    private void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            ZeusTransformUtils.startService(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
