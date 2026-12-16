package com.bytedance.bdinstall.f;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MigrateClear.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class t {
    public static void a(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        SharedPreferences a;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.bdinstall.l.f.a(context2, aiVar);
        au.a(aiVar.v(), new String[]{Api.KEY_DEVICE_ID, "bd_did", Api.KEY_INSTALL_ID, "device_token"});
        if (rVar != null && (a = rVar.a(aiVar)) != null) {
            au.a(a, new String[]{Api.KEY_DEVICE_ID, "bd_did", Api.KEY_INSTALL_ID, "device_token"});
        }
        try {
            au.a(context2.getSharedPreferences("snssdk_openudid", 0), new String[]{Api.KEY_C_UDID, Api.KEY_OPEN_UDID, "serial_number"});
        } catch (Exception e) {
            e.printStackTrace();
        }
        au.a(com.bytedance.bdinstall.l.j.a(context2, aiVar), new String[]{Api.KEY_C_UDID, Api.KEY_OPEN_UDID, "serial_number"});
        com.bytedance.bdinstall.l.a(context2, aiVar);
        com.bytedance.bdinstall.h.j.a(context2).f();
    }
}
