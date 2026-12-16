package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScreenObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bk {
    private Context a;
    private a b = new a();
    private b c;

    /* compiled from: ScreenObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void h();

        void i();

        void j();
    }

    public bk(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(b bVar) {
        this.c = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b();
    }

    public void a() {
        c();
    }

    private void b() {
        if (this.a != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            ZeusTransformUtils.registerReceiver(this.a, this.b, intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    private void c() {
        Context context = this.a;
        if (context != null) {
            ZeusTransformUtils.unregisterReceiver(context, this.b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScreenObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends PluginBroadcastReceiver {
        private String b;

        private a() {
            this.b = null;
        }

        public void onReceive(Context context, Intent intent) {
            this.b = intent.getAction();
            if (bk.this.c == null) {
                return;
            }
            if ("android.intent.action.SCREEN_ON".equals(this.b)) {
                bk.this.c.i();
            } else if ("android.intent.action.SCREEN_OFF".equals(this.b)) {
                bk.this.c.h();
            } else if ("android.intent.action.USER_PRESENT".equals(this.b)) {
                bk.this.c.j();
            }
        }
    }
}
