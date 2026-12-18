package com.bytedance.bdinstall.migrate;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.l_.j;
import com.bytedance.bdinstall.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MigrateDetector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a {
    private static int e = -1;
    private final PackageManager a;
    private final ComponentName b;
    private final boolean c;
    private final SharedPreferences d;

    private static String a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "STATE_DISABLED" : "STATE_ENABLED" : "STATE_DEFAULT";
    }

    public a(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = j.a(context2, aiVar);
        this.a = context3.getPackageManager();
        this.b = new ComponentName(context2, (Class<?>) MigrateDetectorActivity.class);
        boolean d = d();
        this.c = d;
        q.a("MigrateDetector#constructor migrate=" + d);
    }

    public void a() {
        q.a("MigrateDetector#disableComponent");
        try {
            ZeusTransformUtils.setComponentEnabledSetting(this.a, this.b, 2, 1);
            this.d.edit().putInt("component_state", 2).apply();
        } catch (Exception e2) {
            e2.printStackTrace();
            q.b("MigrateDetector#disableComponent error", e2);
        }
    }

    public boolean b() {
        return this.c;
    }

    private int c() {
        return this.a.getComponentEnabledSetting(this.b);
    }

    private boolean d() {
        int i = e;
        if (i == -1) {
            try {
                i = c();
                e = i;
            } catch (Exception unused) {
                return false;
            }
        }
        int i2 = this.d.getInt("component_state", 0);
        q.a("MigrateDetector#isMigrateInternal cs=" + a(i) + " ss=" + a(i2));
        return i == 0 && i2 == 2;
    }

    public static void a(Context context, ai aiVar, String str, boolean z) {
        SharedPreferences.Editor edit = j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar).edit();
        edit.putString("old_did", str);
        if (z) {
            edit.putBoolean("is_migrate", true);
        } else {
            edit.remove("is_migrate");
        }
        edit.apply();
    }

    public static String a(Context context, ai aiVar) {
        return j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar).getString("old_did", null);
    }

    public static boolean b(Context context, ai aiVar) {
        return j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar).getBoolean("is_migrate", false);
    }
}
