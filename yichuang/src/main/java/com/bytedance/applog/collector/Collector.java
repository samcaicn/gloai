package com.bytedance.applog.collector;

import android.content.Context;
import android.content.Intent;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.log.LoggerImpl;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Collector extends PluginBroadcastReceiver {
    public static final String KEY_DATA = "K_DATA";

    public void onReceive(Context context, Intent intent) {
        String[] stringArrayExtra = intent.getStringArrayExtra(KEY_DATA);
        if (stringArrayExtra != null && stringArrayExtra.length > 0) {
            AppLogHelper.receive(stringArrayExtra);
        } else {
            LoggerImpl.global().warn("Collector onReceive empty", new Object[0]);
        }
    }
}
