package com.soc.bt;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import com.oplus.bt.IBtAppAcceptList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class BluetoothAppAcceptList {
    private static final boolean DBG = true;
    private static final String ENABLE_FAKE_HFP_EVENT_PROPERTY = "persist.bluetooth.enable_fake_hfp_broadcast";
    private static final String SUPPORT_BT_VOIP_ACCEPT_LIST = "persist.bluetooth.support_voip_accept_list";
    private static final String TAG = "BluetoothAppAcceptList";
    private static final String VF_FIRST_API_LEVEL_PROPERTY = "ro.board.first_api_level";
    private static boolean mEnabled = true;
    private static boolean mSupported = true;
    private static BluetoothAppAcceptList sAppAcceptList = null;
    private IBtAppAcceptList mService = null;
    private boolean mBound = false;
    private String[] acceptList = {"com.tencent.mm", "com.tencent.mobileqq", "com.skype.raider", "com.skype.rover", "com.zhiliaoapp.musically", "com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite", "com.taobao.idlefish", "com.microsoft.teams", "im.yixin", "com.immomo.momo", "com.tencent.wemeet.app", "com.systec.umeeting", "com.cisco.wx2.android", "com.cisco.webex.meetings", "com.alibaba.android.rimet", "com.smile.gifmaker", "com.ss.android.lark", "com.tencent.tmgp.sgame", "com.tencent.tmgp.pubgmhd", "com.autonavi.minimap", "com.baidu.BaiduMap", "com.android.bluetooth", "com.mediatek.engineermode"};
    private ServiceConnection connection = new ServiceConnection() { // from class: com.soc.bt.BluetoothAppAcceptList.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder service) {
            String name = componentName.getClassName();
            Log.d(BluetoothAppAcceptList.TAG, "onServiceConnected: " + name);
            BluetoothAppAcceptList.this.mService = IBtAppAcceptList.Stub.asInterface(service);
            BluetoothAppAcceptList.this.mBound = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            String name = componentName.getClassName();
            Log.d(BluetoothAppAcceptList.TAG, "onServiceDisconnected: " + name);
            BluetoothAppAcceptList.this.mService = null;
            BluetoothAppAcceptList.this.mBound = false;
        }
    };

    public static BluetoothAppAcceptList getDefaultAppAcceptList() {
        if (sAppAcceptList == null) {
            sAppAcceptList = new BluetoothAppAcceptList();
            mEnabled = SystemProperties.getBoolean(ENABLE_FAKE_HFP_EVENT_PROPERTY, true);
            mSupported = SystemProperties.getBoolean(SUPPORT_BT_VOIP_ACCEPT_LIST, true);
            Log.d(TAG, "getDefaultAppAcceptList: " + sAppAcceptList);
            Log.d(TAG, "enabled=" + isEnabled() + ";supported=" + isSupported());
        }
        return sAppAcceptList;
    }

    private String getInstallerPackageName(Context context, String packageName) {
        try {
            InstallSourceInfo source = context.getPackageManager().getInstallSourceInfo(packageName);
            String installerPkName = source.getInstallingPackageName();
            String originatingPkName = source.getOriginatingPackageName();
            String initiatingPkName = source.getInitiatingPackageName();
            if (originatingPkName != null && initiatingPkName != null) {
                ApplicationInfo ai = context.getPackageManager().getApplicationInfo(initiatingPkName, 0);
                if ((ai.flags & 1) != 0) {
                    return originatingPkName;
                }
                return installerPkName;
            }
            return packageName;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    public void sendBroadcast(Context context, Intent intent) {
        context.sendBroadcastAsUser(intent, UserHandle.ALL, "android.permission.BLUETOOTH_CONNECT", getTempAllowlistBroadcastOptions());
    }

    public void sendStickyBroadcast(Context context, Intent intent) {
        if (isEnabled()) {
            if (isSupported()) {
                Log.d(TAG, "BT Events = sendStickyBroadcast: start");
                for (String app : this.acceptList) {
                    if (getInstallerPackageName(context, app) != null) {
                        Log.d(TAG, "BT Events = sendStickyBroadcast: app=" + app);
                        intent.setPackage(app);
                        context.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
                    }
                }
                Log.d(TAG, "BT Events = sendStickyBroadcast: end");
                return;
            }
            context.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void sendBroadcast(Context context, Intent intent, String receiverPermission) {
        if (isEnabled()) {
            if (isSupported()) {
                Log.d(TAG, "BT Events = sendBroadcast: start");
                for (String app : this.acceptList) {
                    if (getInstallerPackageName(context, app) != null) {
                        Log.d(TAG, "BT Events = sendBroadcast: app=" + app);
                        intent.setPackage(app);
                        context.sendBroadcastAsUser(intent, UserHandle.ALL, receiverPermission, getTempAllowlistBroadcastOptions());
                    }
                }
                Log.d(TAG, "BT Events = sendBroadcast: end");
                return;
            }
            context.sendBroadcastAsUser(intent, UserHandle.ALL, receiverPermission, getTempAllowlistBroadcastOptions());
        }
    }

    public boolean checkAppName(String packageName) {
        boolean bExist = getAppAcceptList().contains(packageName);
        Log.d(TAG, "BT Events = checkAppName: " + packageName + " = " + bExist);
        return bExist;
    }

    public List getAppAcceptList() {
        return Arrays.asList(this.acceptList);
    }

    public static boolean isEnabled() {
        return mEnabled;
    }

    public static boolean isSupported() {
        if (!isEnabled()) {
            return false;
        }
        boolean supportd = mSupported;
        return supportd;
    }

    public void dump(StringBuilder sb) {
        sb.append("\n\tEnable mode: " + SystemProperties.get(ENABLE_FAKE_HFP_EVENT_PROPERTY));
        sb.append("\n\tSupport mode: " + SystemProperties.get(SUPPORT_BT_VOIP_ACCEPT_LIST));
    }

    static Bundle getTempAllowlistBroadcastOptions() {
        BroadcastOptions bOptions = BroadcastOptions.makeBasic();
        bOptions.setTemporaryAppAllowlist(10000L, 0, 203, "");
        return bOptions.toBundle();
    }
}
