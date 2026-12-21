package com.android.internal.telephony;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSmsStorageMonitor extends IOplusCommonFeature {
    public static final IOplusSmsStorageMonitor DEFAULT = new IOplusSmsStorageMonitor() { // from class: com.android.internal.telephony.IOplusSmsStorageMonitor.1
    };
    public static final int DELAYED_SEND_ICC_FULL_TIME = 5000;
    public static final int EVENT_DELAYED_SEND_ICC_FULL = 101;
    public static final int EVENT_ME_FULL = 100;
    public static final String TAG = "IOplusSmsStorageMonitor";

    default void handleIccFull() {
    }

    default void handleIccFullExt() {
    }

    default void handleMeFull(PowerManager.WakeLock wakeLock) {
    }

    default void initSmsStorageMonitorOem(CommandsInterface commandsInterface, IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
    }

    default void receiveContrl(Context context, Intent intent) {
    }

    default void unInitSmsStorageMonitorOem(CommandsInterface commandsInterface, BroadcastReceiver broadcastReceiver) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSmsStorageMonitor;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
