package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HttpDns;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.util.LifeCycleMonitor;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3AppMonitor implements LifeCycleMonitor.AppStateListener {
    private static final String TAG = "OkHttp3AppMonitor";
    private LifeCycleMonitor mLifeCycleMonitor = new LifeCycleMonitor();
    private PluginBroadcastReceiver mNetworkStateReceiver = new PluginBroadcastReceiver() { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3AppMonitor.1
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                HttpDns.getService().onNetworkChanged();
            }
        }
    };

    private void registerForeBackgroundCallback(Context context) {
        Application application;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Logger.d(TAG, "register activity forground and background switch Callback");
        if (!ZeusTransformUtils.instanceOf(context2, Application.class) || (application = (Application) ZeusTransformUtils.preCheckCast(context2, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        this.mLifeCycleMonitor.setAppStateChangedListener(this);
        application.registerActivityLifecycleCallbacks(this.mLifeCycleMonitor);
    }

    private void registerNetworkStateChanged(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            ZeusTransformUtils.registerReceiver(context2, this.mNetworkStateReceiver, intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Logger.d(TAG, "register network state changed completed");
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.util.LifeCycleMonitor.AppStateListener
    public void onEnterToBackground() {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.util.LifeCycleMonitor.AppStateListener
    public void onEnterToForeground() {
        HttpDns.getService().onResume();
    }

    public void registerAppMonitorListener(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        registerNetworkStateChanged(context2);
        registerForeBackgroundCallback(context2);
    }
}
