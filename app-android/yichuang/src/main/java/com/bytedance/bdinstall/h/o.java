package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OaidSp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class o {
    private final SharedPreferences a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Context context) {
        this.a = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("device_register_oaid_refine", 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(m mVar) {
        if (mVar == null) {
            return;
        }
        this.a.edit().putString("oaid", mVar.b().toString()).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m a() {
        return m.a(this.a.getString("oaid", ""));
    }

    public void b() {
        au.a(this.a, new String[]{"oaid"});
    }
}
