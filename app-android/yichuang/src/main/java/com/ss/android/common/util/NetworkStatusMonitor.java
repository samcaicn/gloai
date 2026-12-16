package com.ss.android.common.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NetworkStatusMonitor {
    static final String TAG = "NetworkStatusMonitor";
    final Context mContext;
    PluginBroadcastReceiver mNetworkStateReceiver;
    NetworkUtils.NetworkType mNetworkType;
    boolean mReceiverOn;

    public NetworkStatusMonitor(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.mReceiverOn = false;
        this.mNetworkType = NetworkUtils.NetworkType.MOBILE;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.mContext = wrapperContext;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        PluginBroadcastReceiver pluginBroadcastReceiver = new PluginBroadcastReceiver() { // from class: com.ss.android.common.util.NetworkStatusMonitor.1
            public void onReceive(Context context3, Intent intent) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    try {
                        NetworkStatusMonitor networkStatusMonitor = NetworkStatusMonitor.this;
                        networkStatusMonitor.mNetworkType = NetworkUtils.getNetworkType(networkStatusMonitor.mContext);
                    } catch (Exception e2) {
                        Log.w(NetworkStatusMonitor.TAG, "receive connectivity exception: " + e2);
                    }
                }
            }
        };
        this.mNetworkStateReceiver = pluginBroadcastReceiver;
        this.mReceiverOn = true;
        try {
            ZeusTransformUtils.registerReceiver(wrapperContext, pluginBroadcastReceiver, intentFilter, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
        }
        this.mNetworkType = NetworkUtils.getNetworkType(this.mContext);
    }

    public void onResume() {
        this.mNetworkType = NetworkUtils.getNetworkType(this.mContext);
    }

    public void onDestroy() {
        if (this.mReceiverOn) {
            this.mReceiverOn = false;
            ZeusTransformUtils.unregisterReceiver(this.mContext, this.mNetworkStateReceiver, "com.byted.broadcast.lite");
            this.mNetworkStateReceiver = null;
        }
    }

    public NetworkUtils.NetworkType getNetworkType() {
        return this.mNetworkType;
    }

    public boolean isWifiOn() {
        return NetworkUtils.NetworkType.WIFI == this.mNetworkType;
    }

    public boolean isNetworkOn() {
        return NetworkUtils.NetworkType.NONE != this.mNetworkType;
    }
}
