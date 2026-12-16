package com.ttnet.org.chromium.base;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.ttnet.org.chromium.base.LifeCycleMonitor;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PowerMonitor implements LifeCycleMonitor.AppStateListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static String CRONET_ACTION_BACK = null;
    private static String CRONET_ACTION_FORE = null;
    private static final String TAG = "PowerMonitor";
    private static final long TIME_TO_ENTER_SAME_STATE = 10000;
    private static String WSCHANNEL_ACTION_BACK;
    private static String WSCHANNEL_ACTION_FORE;
    private static LifeCycleMonitor mLifeCycleMonitor = new LifeCycleMonitor();
    private static boolean mListenAppStateIndependently;
    private static long receive_back_action;
    private static long receive_fore_action;
    private static AppStateReceiver receiver;
    private static PowerMonitor sInstance;
    private static String sPackageName;
    private boolean mIsBatteryPower;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class AppStateReceiver extends PluginBroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            long currentTimeMillis = System.currentTimeMillis();
            String action = intent.getAction();
            if (action.equals(PowerMonitor.CRONET_ACTION_FORE) || action.equals(PowerMonitor.WSCHANNEL_ACTION_FORE)) {
                long j = currentTimeMillis - PowerMonitor.receive_fore_action;
                long unused = PowerMonitor.receive_fore_action = currentTimeMillis;
                if (j > PowerMonitor.TIME_TO_ENTER_SAME_STATE) {
                    PowerMonitor.nativeOnResume();
                    return;
                }
                return;
            }
            if (action.equals(PowerMonitor.CRONET_ACTION_BACK) || action.equals(PowerMonitor.WSCHANNEL_ACTION_BACK)) {
                long j2 = currentTimeMillis - PowerMonitor.receive_back_action;
                long unused2 = PowerMonitor.receive_back_action = currentTimeMillis;
                if (j2 > PowerMonitor.TIME_TO_ENTER_SAME_STATE) {
                    PowerMonitor.nativeOnSuspend();
                }
            }
        }
    }

    private PowerMonitor() {
    }

    public static void create() {
        if (sInstance != null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        sInstance = new PowerMonitor();
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), "com.byted.broadcast.lite");
        if (registerReceiver != null) {
            onBatteryChargingChanged(registerReceiver);
        }
        sPackageName = context.getPackageName();
        CRONET_ACTION_BACK = sPackageName + ".cronet.APP_BACKGROUND";
        CRONET_ACTION_FORE = sPackageName + ".cronet.APP_FOREGROUND";
        WSCHANNEL_ACTION_BACK = sPackageName + ".wschannel.APP_BACKGROUND";
        WSCHANNEL_ACTION_FORE = sPackageName + ".wschannel.APP_FOREGROUND";
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        ZeusTransformUtils.registerReceiver(context, new PluginBroadcastReceiver() { // from class: com.ttnet.org.chromium.base.PowerMonitor.1
            public void onReceive(Context context2, Intent intent) {
                PowerMonitor.onBatteryChargingChanged(intent);
            }
        }, intentFilter, "com.byted.broadcast.lite");
        if (ProcessUtils.isMainProcess(context) || mListenAppStateIndependently) {
            if (ZeusTransformUtils.instanceOf(context, Application.class)) {
                Application application = (Application) ZeusTransformUtils.preCheckCast(context, Application.class, "com.byted.broadcast.lite");
                mLifeCycleMonitor.setAppStateChangedListener(sInstance);
                application.registerActivityLifecycleCallbacks(mLifeCycleMonitor);
                return;
            }
            return;
        }
        receiver = new AppStateReceiver();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(CRONET_ACTION_BACK);
        intentFilter2.addAction(CRONET_ACTION_FORE);
        intentFilter2.addAction(WSCHANNEL_ACTION_BACK);
        intentFilter2.addAction(WSCHANNEL_ACTION_FORE);
        ZeusTransformUtils.registerReceiver(context, receiver, intentFilter2, "com.byted.broadcast.lite");
    }

    public static void createForTests() {
        sInstance = new PowerMonitor();
    }

    private static boolean isBatteryPower() {
        if (sInstance == null) {
            create();
        }
        return sInstance.mIsBatteryPower;
    }

    private static native void nativeOnBatteryChargingChanged();

    private static native void nativeOnInstantResume();

    private static native void nativeOnInstantSuspend();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnResume();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnSuspend();

    /* JADX INFO: Access modifiers changed from: private */
    public static void onBatteryChargingChanged(Intent intent) {
        int intExtra = intent.getIntExtra("plugged", -1);
        sInstance.mIsBatteryPower = (intExtra == 2 || intExtra == 1) ? false : true;
        nativeOnBatteryChargingChanged();
    }

    public static void setListenAppStateIndependently(boolean z) {
        mListenAppStateIndependently = z;
    }

    @Override // com.ttnet.org.chromium.base.LifeCycleMonitor.AppStateListener
    public void onEnterToBackground() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (ProcessUtils.isMainProcess(context)) {
            Intent intent = new Intent();
            intent.setAction(CRONET_ACTION_BACK);
            if (!TextUtils.isEmpty(sPackageName)) {
                intent.setPackage(sPackageName);
            }
            context.sendBroadcast(intent);
        }
        nativeOnSuspend();
    }

    @Override // com.ttnet.org.chromium.base.LifeCycleMonitor.AppStateListener
    public void onEnterToForeground() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (ProcessUtils.isMainProcess(context)) {
            Intent intent = new Intent();
            intent.setAction(CRONET_ACTION_FORE);
            if (!TextUtils.isEmpty(sPackageName)) {
                intent.setPackage(sPackageName);
            }
            context.sendBroadcast(intent);
        }
        nativeOnResume();
    }

    @Override // com.ttnet.org.chromium.base.LifeCycleMonitor.AppStateListener
    public void onInstantEnterToBackground() {
        nativeOnInstantSuspend();
    }

    @Override // com.ttnet.org.chromium.base.LifeCycleMonitor.AppStateListener
    public void onInstantEnterToForeground() {
        nativeOnInstantResume();
    }
}
