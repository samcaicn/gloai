package android.debug;

import android.bluetooth.BluetoothAdapterExtImpl;
import android.content.Context;
import android.content.Intent;
import android.content.res.OplusThemeResources;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BluetoothLogManager extends IDebugLogManager {
    private static final String ACTION_DEBUG_LOGGER = "com.debug.loggerui.ADB_CMD";
    private static final String BT_FW_LOG_ALWAYS_ON_PROP = "persist.sys.btfwlog.alwayson";
    private static final String BT_LOG_ALWAYS_ON_PROP = "persist.sys.btlog.alwayson";
    private static final String BT_LOG_AUTO_START = "persist.vendor.bluetooth.btsnoopautostart";
    private static final String BT_LOG_PROP = "persist.sys.btlog.enable";
    private static final String DEBUGLOGGER_PACKAGE_NAME = "com.debug.loggerui";
    private static final String EXTRA_CMD_NAME = "cmd_name";
    private static final String EXTRA_CMD_TARGET = "cmd_target";
    private static final int LOG_TYPE_BTHOST = 64;
    private static final int LOG_TYPE_CONNSYSFW = 32;
    private static final String TAG = TAG_BASE + BluetoothLogManager.class.getSimpleName();
    private static volatile BluetoothLogManager sInstance = null;
    private BluetoothAdapterExtImpl mBluetoothAdapterExt;
    private Context mContext;

    public BluetoothLogManager(Context context) {
        this.mBluetoothAdapterExt = null;
        this.mContext = context;
        this.mBluetoothAdapterExt = BluetoothAdapterExtImpl.getInstance();
    }

    public static BluetoothLogManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (BluetoothLogManager.class) {
                if (sInstance == null) {
                    sInstance = new BluetoothLogManager(context);
                }
            }
        }
        return sInstance;
    }

    @Override // android.debug.IDebugLogManager
    public void setLogLevel(int level) throws RemoteException {
        Log.d(TAG, "setLogLevel:  " + level);
    }

    @Override // android.debug.IDebugLogManager
    public void setLogOn(long maxSize, String param) {
        Log.v(TAG, "setLogOn: maxSize = " + maxSize + ", param = " + param);
        SystemProperties.set(BT_LOG_PROP, "1");
        SystemProperties.set(BT_LOG_ALWAYS_ON_PROP, "true");
        this.mBluetoothAdapterExt.oplusEnableVerboseLogging(true);
        setMtkBtHostLogState(true);
        setMtkBtFwLogState(true);
    }

    @Override // android.debug.IDebugLogManager
    public void setLogOff() {
        Log.v(TAG, "setLogOff.");
        SystemProperties.set(BT_LOG_PROP, "0");
        SystemProperties.set(BT_LOG_ALWAYS_ON_PROP, "false");
        this.mBluetoothAdapterExt.oplusEnableVerboseLogging(false);
        setMtkBtHostLogState(false);
        setMtkBtFwLogState(false);
    }

    @Override // android.debug.IDebugLogManager
    public void setLogDump() {
        Log.v(TAG, "setLogDump.");
        setMtkBtHostLogState(false);
        setMtkBtFwLogState(false);
    }

    private void setMtkBtHostLogState(boolean enable) {
        if (!isMtkPlatform()) {
            return;
        }
        SystemProperties.set(BT_LOG_AUTO_START, enable ? "true" : "false");
        Intent intent = new Intent(ACTION_DEBUG_LOGGER);
        intent.putExtra(EXTRA_CMD_NAME, enable ? "deep_start" : "deep_stop");
        intent.putExtra(EXTRA_CMD_TARGET, 64);
        intent.addFlags(16777216);
        intent.setPackage(DEBUGLOGGER_PACKAGE_NAME);
        this.mContext.sendBroadcast(intent);
    }

    private void setMtkBtFwLogState(boolean enable) {
        boolean btFWLogOn = SystemProperties.get(BT_FW_LOG_ALWAYS_ON_PROP, "false").equalsIgnoreCase("true");
        if (isMtkPlatform() && btFWLogOn) {
            Intent intent = new Intent(ACTION_DEBUG_LOGGER);
            intent.putExtra(EXTRA_CMD_NAME, enable ? "deep_start" : "deep_stop");
            intent.putExtra(EXTRA_CMD_TARGET, 32);
            intent.setPackage(DEBUGLOGGER_PACKAGE_NAME);
            this.mContext.sendBroadcast(intent);
        }
    }

    public static boolean isMtkPlatform() {
        return SystemProperties.get("ro.board.platform", OplusThemeResources.OPLUS_PACKAGE).toLowerCase().startsWith("mt");
    }
}
