package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.a.c;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LenovoOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g extends b<com.bytedance.bdinstall.h.a.c> {
    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Lenovo";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g() {
        super("com.zui.deviceidservice");
    }

    @Override // com.bytedance.bdinstall.h.b
    public t.b<com.bytedance.bdinstall.h.a.c, String> a() {
        return new t.b<com.bytedance.bdinstall.h.a.c, String>() { // from class: com.bytedance.bdinstall.h.g.1
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.c cVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.c) ZeusTransformUtils.preCheckCast(cVar, com.bytedance.bdinstall.h.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.c b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.c a(IBinder iBinder) {
                return c.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.c cVar) throws Exception {
                com.bytedance.bdinstall.h.a.c cVar2 = (com.bytedance.bdinstall.h.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.bdinstall.h.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar2 == null) {
                    return null;
                }
                return cVar2.a();
            }
        };
    }

    @Override // com.bytedance.bdinstall.h.b
    public Intent a(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        return intent;
    }
}
