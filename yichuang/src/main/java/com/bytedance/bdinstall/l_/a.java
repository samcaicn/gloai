package com.bytedance.bdinstall.l_;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Constants.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static final r<SharedPreferences> a = new r<SharedPreferences>() { // from class: com.bytedance.bdinstall.l_.a.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedPreferences create(Object... objArr) {
            return ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("ug_install_settings_pref", 0);
        }
    };

    public static SharedPreferences a(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aiVar != null) {
            return aiVar.o() ? a(context2) : a(context2, String.valueOf(aiVar.a()));
        }
        return a(context2);
    }

    public static SharedPreferences a(Context context) {
        return (SharedPreferences) ZeusTransformUtils.preCheckCast(a.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static SharedPreferences a(Context context, String str) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("ug_install_settings_pref_" + str, 0);
    }

    public static String a(String str, com.bytedance.bdinstall.b bVar) {
        if (bVar.b()) {
            str = str + "_i18n";
        }
        if (bVar.c()) {
            str = str + "_boe";
        }
        if (!bVar.d()) {
            return str;
        }
        return str + "_cm";
    }

    public static String a(com.bytedance.bdinstall.b bVar) {
        return a("ug_install_settings_pref", bVar);
    }

    public static String a(com.bytedance.bdinstall.b bVar, String str) {
        return a("ug_install_settings_pref", bVar) + "_" + str;
    }
}
