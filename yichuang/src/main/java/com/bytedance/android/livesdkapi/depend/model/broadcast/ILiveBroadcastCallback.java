package com.bytedance.android.livesdkapi.depend.model.broadcast;

import android.content.IntentFilter;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveBroadcastCallback {
    void registerReceiver(PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter);

    void unregisterReceiver(PluginBroadcastReceiver pluginBroadcastReceiver);
}
