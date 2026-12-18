package com.bytedance.android.livesdk.performance;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveBatteryManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private PluginBroadcastReceiver a;
    private IntentFilter b;
    private boolean c;
    private boolean d;
    private float e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private int k;
    private int l;
    private String m;
    private boolean n;
    private boolean o;

    private c() {
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = 1;
        this.j = true;
        this.k = -1;
        this.l = -1;
        this.m = "unknow";
        this.n = false;
        this.o = false;
        k();
    }

    public void a(boolean z) {
        this.o = z;
    }

    /* compiled from: LiveBatteryManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    private void k() {
        this.a = new PluginBroadcastReceiver() { // from class: com.bytedance.android.livesdk.performance.c_.1
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                c.this.d = true;
                c.this.e = intent.getIntExtra("temperature", 0) / 10.0f;
                c.this.f = intent.getIntExtra("level", -1);
                c.this.g = intent.getIntExtra("scale", -1);
                c.this.h = intent.getIntExtra("status", 1);
                c.this.i = intent.getIntExtra("health", 1);
                c.this.j = intent.getBooleanExtra("present", true);
                c.this.k = intent.getIntExtra("plugged", -1);
                c.this.l = intent.getIntExtra("voltage", -1);
                c.this.m = intent.getStringExtra("technology") != null ? intent.getStringExtra("technology") : "unknow";
                if (c.this.h == 2 || c.this.h == 4 || c.this.h == 5) {
                    c.this.n = true;
                }
            }
        };
        this.b = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    }

    public synchronized void registerReceiver() {
        if (this.c || this.o) {
            return;
        }
        try {
            ZeusTransformUtils.registerReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDKContext.getHostService().a().context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a, this.b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = true;
        } catch (Exception unused) {
        }
    }

    public synchronized void b() {
        if (this.c) {
            try {
                ZeusTransformUtils.unregisterReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDKContext.getHostService().a().context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = false;
            } catch (Exception unused) {
            }
        }
    }

    public float c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.h;
    }

    public int g() {
        return this.i;
    }

    public boolean h() {
        return this.j;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.l;
    }
}
