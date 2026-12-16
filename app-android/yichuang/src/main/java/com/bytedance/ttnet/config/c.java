package com.bytedance.ttnet.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    private static volatile c f;
    private static final Object g = new Object();
    private static volatile SharedPreferences h;
    private volatile Context a;
    private volatile int b;
    private volatile long c;
    private volatile int d;
    private volatile int e;

    private c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        c();
    }

    public static c a() {
        return f;
    }

    public static c a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f == null) {
            synchronized (g) {
                if (f == null) {
                    f = new c(context2);
                }
            }
        }
        return f;
    }

    private SharedPreferences b() {
        if (h == null) {
            h = this.a.getSharedPreferences("image_opt_table", 0);
        }
        return h;
    }

    private void c() {
        try {
            SharedPreferences b = b();
            this.b = b.getInt("image_opt_switch", 0);
            this.c = b.getLong("image_opt_black_interval", 0L);
            this.d = b.getInt("image_opt_failed_times", 0);
            this.e = b.getInt("image_opt_limit_count", 0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() <= 0) {
                    return;
                }
                int optInt = jSONObject.optInt("image_opt_switch", 0);
                long optLong = jSONObject.optLong("image_opt_black_interval", 0L);
                int optInt2 = jSONObject.optInt("image_opt_failed_times", 0);
                int optInt3 = jSONObject.optInt("image_opt_limit_count", 0);
                SharedPreferences.Editor edit = b().edit();
                if (optInt != this.b) {
                    edit.putInt("image_opt_switch", optInt);
                }
                if (optLong != this.c) {
                    edit.putLong("image_opt_black_interval", optLong);
                }
                if (optInt2 != this.d) {
                    edit.putInt("image_opt_failed_times", optInt2);
                }
                if (optInt3 != this.e) {
                    edit.putInt("image_opt_limit_count", optInt3);
                }
                edit.apply();
                this.b = optInt;
                this.c = optLong;
                this.d = optInt2;
                this.e = optInt3;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
