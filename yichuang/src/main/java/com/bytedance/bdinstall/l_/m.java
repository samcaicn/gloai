package com.bytedance.bdinstall.l_;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NetworkStatusProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private static volatile PluginBroadcastReceiver a;
    private static volatile m c;
    private static volatile NetworkUtils.NetworkType d = NetworkUtils.NetworkType.MOBILE;
    private static final AtomicInteger e = new AtomicInteger(0);
    private Context b;

    public static m a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c == null) {
            synchronized (m.class) {
                if (c == null) {
                    c = new m(context2);
                }
            }
        }
        return c;
    }

    public static m a() {
        return c;
    }

    private m(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f();
    }

    public static void b() {
        e.incrementAndGet();
        com.bytedance.bdinstall.q.a("NetworkStatusProvider increment reference count");
    }

    private void f() {
        com.bytedance.bdinstall.q.a("NetworkStatusProvider init monitor...");
        d = NetworkUtils.getNetworkType(this.b);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        a = new PluginBroadcastReceiver() { // from class: com.bytedance.bdinstall.l_.m.1
            public void onReceive(Context context, Intent intent) {
                NetworkUtils.NetworkType unused = m.d = NetworkUtils.getNetworkType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(m.this.b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                com.bytedance.bdinstall.q.a("NetworkStatusProvider init broadcast receive that network type is " + m.d.name());
            }
        };
        ZeusTransformUtils.registerReceiver(this.b, a, intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public NetworkUtils.NetworkType c() {
        return d;
    }

    public synchronized void d() {
        AtomicInteger atomicInteger = e;
        if (atomicInteger.get() == 1 && a != null) {
            ZeusTransformUtils.unregisterReceiver(this.b, a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a = null;
            atomicInteger.decrementAndGet();
            com.bytedance.bdinstall.q.a("NetworkStatusProvider stop monitor");
        } else if (atomicInteger.get() > 0) {
            atomicInteger.decrementAndGet();
            com.bytedance.bdinstall.q.a("NetworkStatusProvider decrement reference count");
        }
    }
}
