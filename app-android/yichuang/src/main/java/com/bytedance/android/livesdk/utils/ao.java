package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: LiveNetworkBroadcastReceiver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ao extends PluginBroadcastReceiver {
    private WeakReference<Context> b;
    NetworkUtils.NetworkType a = NetworkUtils.NetworkType.NONE;
    private List<WeakReference<a>> c = new ArrayList();

    /* compiled from: LiveNetworkBroadcastReceiver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void onNetworkTypeChange(NetworkUtils.NetworkType networkType);
    }

    public void onReceive(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            return;
        }
        NetworkUtils.NetworkType networkType = this.a;
        NetworkUtils.NetworkType networkType2 = NetworkUtils.getNetworkType(context2);
        this.a = networkType2;
        List<WeakReference<a>> list = this.c;
        if (list == null || networkType == networkType2) {
            return;
        }
        Iterator<WeakReference<a>> it = list.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (weakReference != null) {
                ((a) ZeusTransformUtils.preCheckCast(weakReference.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onNetworkTypeChange(this.a);
            }
        }
    }

    public void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new WeakReference<>(context2);
        if (context2 != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            try {
                ZeusTransformUtils.registerReceiver(context2, this, intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.a = NetworkUtils.getNetworkType(context2);
    }

    public void a() {
        WeakReference<Context> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        try {
            ZeusTransformUtils.unregisterReceiver((Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
        }
    }

    public void a(a aVar) {
        this.c.add(new WeakReference<>((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public void b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<WeakReference<a>> it = this.c.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (weakReference != null && weakReference.get() == aVar2) {
                this.c.remove(weakReference);
                return;
            }
        }
    }
}
