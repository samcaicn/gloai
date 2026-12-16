package com.bytedance.bdinstall.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.a.a;
import com.bytedance.bdinstall.h.k;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CoolpadOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class d extends b<com.bytedance.bdinstall.h.a.a> {
    private final Context a;

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "coolpad";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super("com.coolpad.deviceidsupport");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.h.b, com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                String string = Settings.Global.getString(context2.getContentResolver(), "coolos.oaid");
                if (!TextUtils.isEmpty(string)) {
                    k.a aVar = new k.a();
                    aVar.b = string;
                    return aVar;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.c(context2);
    }

    @Override // com.bytedance.bdinstall.h.b
    public t.b<com.bytedance.bdinstall.h.a.a, String> a() {
        return new t.b<com.bytedance.bdinstall.h.a.a, String>() { // from class: com.bytedance.bdinstall.h.d.1
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.a aVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.h.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.a b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.a a(IBinder iBinder) {
                return a.AbstractBinderC0041a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.a aVar) throws Exception {
                com.bytedance.bdinstall.h.a.a aVar2 = (com.bytedance.bdinstall.h.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.h.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar2 == null) {
                    return null;
                }
                return aVar2.b(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName());
            }
        };
    }

    @Override // com.bytedance.bdinstall.h.b
    public Intent a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        return intent;
    }
}
