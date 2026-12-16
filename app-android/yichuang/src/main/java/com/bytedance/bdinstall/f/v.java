package com.bytedance.bdinstall.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OldSpMigrater.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class v {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, com.bytedance.bdinstall.r rVar, ai aiVar) {
        SharedPreferences a = com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
        SharedPreferences a2 = rVar.a(aiVar);
        if (a.getBoolean("dr_install_migrate", false)) {
            return;
        }
        a(aiVar, a2);
        a.edit().putBoolean("dr_install_migrate", true).apply();
    }

    private static void a(ai aiVar, SharedPreferences sharedPreferences) {
        boolean z;
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SharedPreferences v = aiVar.v();
        String string = v.getString(Api.KEY_DEVICE_ID, null);
        String string2 = v.getString("bd_did", null);
        String string3 = v.getString(Api.KEY_INSTALL_ID, null);
        String string4 = v.getString(Api.KEY_SSID, null);
        SharedPreferences.Editor edit = sharedPreferences2.edit();
        boolean z2 = true;
        if (TextUtils.isEmpty(string)) {
            z = false;
        } else {
            edit.putString(Api.KEY_DEVICE_ID, string);
            z = true;
        }
        if (!TextUtils.isEmpty(string2)) {
            edit.putString("bd_did", string2);
            z = true;
        }
        if (!TextUtils.isEmpty(string3)) {
            edit.putString(Api.KEY_INSTALL_ID, string3);
            z = true;
        }
        if (TextUtils.isEmpty(string4)) {
            z2 = z;
        } else {
            edit.putString(Api.KEY_SSID, string4);
        }
        if (z2) {
            edit.apply();
        }
    }
}
