package com.bytedance.bdinstall.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.a.d;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ASUSOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a extends b<com.bytedance.bdinstall.h.a.d> {
    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "ASUS";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a() {
        super("com.asus.msa.SupplementaryDID");
    }

    @Override // com.bytedance.bdinstall.h.b
    public t.b<com.bytedance.bdinstall.h.a.d, String> a() {
        return new t.b<com.bytedance.bdinstall.h.a.d, String>() { // from class: com.bytedance.bdinstall.h.a.1
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.d dVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.bdinstall.h.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.d b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.d a(IBinder iBinder) {
                return d.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.d dVar) throws Exception {
                com.bytedance.bdinstall.h.a.d dVar2 = (com.bytedance.bdinstall.h.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.bdinstall.h.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (dVar2 == null) {
                    return null;
                }
                return dVar2.c();
            }
        };
    }

    @Override // com.bytedance.bdinstall.h.b
    public Intent a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        return intent;
    }
}
