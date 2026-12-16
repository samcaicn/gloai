package com.mediatek.powerhalwrapper;

import android.app.AppGlobals;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.os.Binder;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import com.mediatek.boostfwk.identify.launch.LaunchIdentify;
import com.mediatek.scnmodule.ScnModule;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class PowerHalWrapper {
    private static final int AMS_BOOST_TIME = 10000;
    private static final int BOOST_PROCESS_CREATE_START = 1;
    private static final int BOOST_PROCESS_CREATE_STOP = 0;
    private static final String GMS_GAMES_APP_ID = "com.google.android.gms.games.APP_ID";
    public static final int IS_GAME_TRUE = 0;
    public static final int IS_GAME_UNKNOWN = 1;
    public static final int MAX_NETD_IP_FILTER_COUNT = 3;
    public static final int MTKPOWER_CMD_GET_POWER_SCN_TYPE = 105;
    public static final int MTKPOWER_CMD_GET_RILD_CAP = 40;
    private static final int MTKPOWER_HINT_ACT_SWITCH = 23;
    private static final int MTKPOWER_HINT_ALWAYS_ENABLE = 268435455;
    private static final int MTKPOWER_HINT_APP_ROTATE = 24;
    private static final int MTKPOWER_HINT_EXT_LAUNCH = 30;
    private static final int MTKPOWER_HINT_EXT_LAUNCH_ANIMATION_OFF = 60;
    private static final int MTKPOWER_HINT_EXT_LAUNCH_FOR_GAME = 55;
    private static final int MTKPOWER_HINT_GALLERY_BOOST = 26;
    private static final int MTKPOWER_HINT_HOT_LAUNCH = 64;
    private static final int MTKPOWER_HINT_PACK_SWITCH = 22;
    private static final int MTKPOWER_HINT_PMS_INSTALL = 29;
    private static final int MTKPOWER_HINT_PROCESS_CREATE = 21;
    private static final int MTKPOWER_HINT_PROCESS_CREATE_BALANCE_MODE_GAME = 63;
    private static final int MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE = 57;
    private static final int MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE_GAME = 54;
    private static final int MTKPOWER_HINT_WFD = 28;
    private static final int MTKPOWER_HINT_WIPHY_SPEED_DL = 32;
    private static final int MTKPOWER_STATE_DEAD = 3;
    private static final int MTKPOWER_STATE_DESTORYED = 2;
    private static final int MTKPOWER_STATE_PAUSED = 0;
    private static final int MTKPOWER_STATE_RESUMED = 1;
    private static final int MTKPOWER_STATE_STOPPED = 4;
    public static final int PERF_RES_NET_MD_CRASH_PID = 41992960;
    public static final int PERF_RES_NET_WIFI_SMART_PREDICT = 41959680;
    public static final int PERF_RES_POWERHAL_SCREEN_OFF_STATE = 54525952;
    public static final int POWER_HIDL_SET_SYS_INFO = 0;
    public static final int SCN_PERF_LOCK_HINT = 3;
    public static final int SCN_USER_HINT = 2;
    public static final int SCREEN_OFF_DISABLE = 0;
    public static final int SCREEN_OFF_ENABLE = 1;
    public static final int SCREEN_OFF_WAIT_RESTORE = 2;
    private static final int SETSYS_CODE_NOTIFY_SMART_LAUNCH_BOOT_INFO = 1;
    private static final int SETSYS_CODE_NOTIFY_SMART_LAUNCH_BOOT_START_END = 0;
    private static final int SETSYS_CODE_NOTIFY_SMART_LAUNCH_UNINSTALL_APP = 2;
    public static final int SETSYS_FOREGROUND_SPORTS = 3;
    public static final int SETSYS_INTERNET_STATUS = 5;
    public static final int SETSYS_MANAGEMENT_PERIODIC = 4;
    public static final int SETSYS_MANAGEMENT_PREDICT = 1;
    public static final int SETSYS_NETD_BOOSTER_CONFIG = 18;
    public static final int SETSYS_NETD_CLEAR_FASTPATH_RULES = 17;
    public static final int SETSYS_NETD_DUPLICATE_PACKET_LINK = 8;
    public static final int SETSYS_NETD_SET_FASTPATH_BY_LINKINFO = 16;
    public static final int SETSYS_NETD_SET_FASTPATH_BY_UID = 15;
    public static final int SETSYS_NETD_STATUS = 6;
    private static final int SETSYS_NOTIFY_SMART_LAUNCH_ENGINE = 27;
    public static final int SETSYS_PACKAGE_VERSION_NAME = 9;
    public static final int SETSYS_PREDICT_INFO = 7;
    public static final int SETSYS_SPORTS_APK = 2;
    private static final int SMART_LAUNCH_DATA_BOOT_END = 0;
    private static final int SMART_LAUNCH_DATA_BOOT_START = 1;
    private static final int SMART_LAUNCH_TYPE_COLD_LAUNCH = 1;
    private static final int SMART_LAUNCH_TYPE_HOT_LAUNCH = 3;
    private static final int SMART_LAUNCH_TYPE_WARM_LAUNCH = 2;
    private static final String TAG = "PowerHalWrapper";
    private static final int USER_DURATION_MAX = 30000;
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static boolean AMS_BOOST_PROCESS_CREATE = false;
    private static boolean AMS_BOOST_PROCESS_CREATE_BOOST = false;
    private static boolean AMS_BOOST_PACK_SWITCH = false;
    private static boolean AMS_BOOST_ACT_SWITCH = false;
    private static boolean AMS_BOOST_HOT_LAUNCH = false;
    private static boolean EXT_PEAK_PERF_MODE = false;
    private static final boolean ENG = true;
    private static boolean sAnimationOn = ENG;
    private static boolean mIsColdLaunch = false;
    private static boolean sSmartLaunchOn = false;
    private static PowerHalWrapper sInstance = null;
    private static Object lock = new Object();
    private static String mProcessCreatePack = null;
    private static boolean SMART_BOOST_ENABLE = SystemProperties.getBoolean("vendor.boostfwk.smartboost.enable", false);
    private static final String[] GAME_LIBS = {"libunity.so", "libhegame.so"};
    private boolean AMS_BOOST_PROCESS_CREATE_FOR_GAME = false;
    private boolean EXT_LAUNCH_FOR_GAME = false;
    public List<ScnList> scnlist = new ArrayList();
    private final int LAUNCH_VERSION = SystemProperties.getInt("vendor.boostfwk.launch.version", 0);
    private final int LAUNCH_VERSION_1 = 1;
    private Lock mLock = new ReentrantLock();
    private Map<String, Boolean> mGameCacheMap = new HashMap();

    public static native int nativeGameModeEnable(int i, int i2);

    public static native int nativeMtkCusPowerHint(int i, int i2);

    public static native int nativeMtkPowerHint(int i, int i2);

    public static native int nativeNotifyAppState(String str, String str2, int i, int i2, int i3, int i4);

    public static native int nativeNotifyFrame(String str, int i, int i2, int i3, int i4, long j, int i5);

    public static native int nativeNotifySbeRescue(int i, int i2, int i3, int i4, long j, long j2);

    public static native int nativePerfCusLockHint(int i, int i2);

    public static native int nativePerfLockAcq(int i, int i2, int... iArr);

    public static native int nativePerfLockRel(int i);

    public static native int nativeQuerySysInfo(int i, int i2);

    public static native int nativeScnConfig(int i, int i2, int i3, int i4, int i5, int i6);

    public static native int nativeScnDisable(int i);

    public static native int nativeScnEnable(int i, int i2);

    public static native int nativeScnReg();

    public static native int nativeScnUltraCfg(int i, int i2, int i3, int i4, int i5, int i6);

    public static native int nativeScnUnreg(int i);

    public static native int nativeSetSbePolicy(String str, String str2, int i, int i2, int i3, int i4);

    public static native int nativeSetSysInfo(String str, int i);

    public static native int nativeSetSysInfoAsync(String str, int i);

    static {
        System.loadLibrary("powerhalwrap_jni");
    }

    public static PowerHalWrapper getInstance() {
        PowerHalWrapper powerHalWrapper;
        log("PowerHalWrapper.getInstance");
        synchronized (lock) {
            if (sInstance == null) {
                sInstance = new PowerHalWrapper();
            }
            powerHalWrapper = sInstance;
        }
        return powerHalWrapper;
    }

    private PowerHalWrapper() {
    }

    public void mtkPowerHint(int hint, int data) {
        nativeMtkPowerHint(hint, data);
    }

    public void mtkCusPowerHint(int hint, int data) {
        nativeMtkCusPowerHint(hint, data);
    }

    public void mtkNotifySbeRescue(int tid, int start, int enhance, long frameId) {
        nativeNotifySbeRescue(tid, start, enhance, 0, 0L, frameId);
    }

    public void mtkNotifySbeRescue(int tid, int start, int enhance, int rescueType, long rescueTarget, long frameId) {
        nativeNotifySbeRescue(tid, start, enhance, rescueType, rescueTarget, frameId);
    }

    public int mtkNotifyFrame(int depMode, String depName, int num, int tid, int begin, long frameId, int frameFlags) {
        return nativeNotifyFrame(depName, depMode, num, tid, begin, frameId, frameFlags);
    }

    public int mtkSetSbePolicy(String name, String specificName, int num, int pid, int mask, int start) {
        return nativeSetSbePolicy(name, specificName, num, pid, mask, start);
    }

    public int perfLockAcquire(int handle, int duration, int... list) {
        int pid = Binder.getCallingPid();
        int uid = Binder.getCallingUid();
        int new_hdl = nativePerfLockAcq(handle, duration, list);
        if (new_hdl > 0 && new_hdl != handle && (duration > USER_DURATION_MAX || duration == 0)) {
            this.mLock.lock();
            ScnList user = new ScnList(new_hdl, pid, uid);
            this.scnlist.add(user);
            this.mLock.unlock();
        }
        return new_hdl;
    }

    public void perfLockRelease(int handle) {
        this.mLock.lock();
        if (this.scnlist != null && this.scnlist.size() > 0) {
            Iterator<ScnList> iter = this.scnlist.iterator();
            while (iter.hasNext()) {
                ScnList item = iter.next();
                if (item.gethandle() == handle) {
                    iter.remove();
                }
            }
        }
        this.mLock.unlock();
        nativePerfLockRel(handle);
    }

    public int perfCusLockHint(int hint, int duration) {
        return nativePerfCusLockHint(hint, duration);
    }

    public int scnReg() {
        loge("scnReg not support!!!");
        return -1;
    }

    public int scnConfig(int hdl, int cmd, int param_1, int param_2, int param_3, int param_4) {
        loge("scnConfig not support!!!");
        return 0;
    }

    public int scnUnreg(int hdl) {
        loge("scnUnreg not support!!!");
        return 0;
    }

    public int scnEnable(int hdl, int timeout) {
        loge("scnEnable not support!!!");
        return 0;
    }

    public int scnDisable(int hdl) {
        loge("scnDisable not support!!!");
        return 0;
    }

    public int scnUltraCfg(int hdl, int ultracmd, int param_1, int param_2, int param_3, int param_4) {
        loge("scnUltraCfg not support!!!");
        return 0;
    }

    public void getCpuCap() {
        log("getCpuCap");
    }

    public void getGpuCap() {
        log("mGpuCap");
    }

    public void getGpuRTInfo() {
        log("getGpuCap");
    }

    public void getCpuRTInfo() {
        log("mCpuRTInfo");
    }

    public void UpdateManagementPkt(int type, String packet) {
        logd("<UpdateManagementPkt> type:" + type + ", packet:" + packet);
        switch (type) {
            case 1:
                nativeSetSysInfo(packet, 1);
                return;
            case 4:
                nativeSetSysInfo(packet, 4);
                return;
            default:
                return;
        }
    }

    public int setSysInfo(int type, String data) {
        return nativeSetSysInfo(data, type);
    }

    public void setSysInfoAsync(int type, String data) {
        nativeSetSysInfoAsync(data, type);
    }

    public int querySysInfo(int cmd, int param) {
        logd("<querySysInfo> cmd:" + cmd + " param:" + param);
        return nativeQuerySysInfo(cmd, param);
    }

    public void mtkGameModeEnable(int enable, int pid) {
        log("<mtkGameModeEnable> enable: " + enable + " pid: " + pid);
        nativeGameModeEnable(enable, pid);
    }

    public void galleryBoostEnable(int timeoutMs) {
        log("<galleryBoostEnable> do boost with " + timeoutMs + "ms");
        nativeMtkPowerHint(MTKPOWER_HINT_GALLERY_BOOST, timeoutMs);
    }

    public void setRotationBoost(int boostTime) {
        log("<setRotation> do boost with " + boostTime + "ms");
        nativeMtkPowerHint(MTKPOWER_HINT_APP_ROTATE, boostTime);
    }

    public void setSpeedDownload(int timeoutMs) {
        log("<setSpeedDownload> do boost with " + timeoutMs + "ms");
        nativeMtkPowerHint(32, timeoutMs);
    }

    public void setWFD(boolean enable) {
        log("<setWFD> enable:" + enable);
        if (enable) {
            nativeMtkPowerHint(MTKPOWER_HINT_WFD, MTKPOWER_HINT_ALWAYS_ENABLE);
        } else {
            nativeMtkPowerHint(MTKPOWER_HINT_WFD, 0);
        }
    }

    public void setSportsApk(String pack) {
        log("<setSportsApk> pack:" + pack);
        nativeSetSysInfo(pack, 2);
    }

    public void NotifyAppCrash(int pid, int uid, String packageName) {
        int found = 0;
        int myPid = Process.myPid();
        if (myPid == pid) {
            log("<NotifyAppCrash> pack:" + packageName + " ,pid:" + packageName + " == myPid:" + myPid);
            return;
        }
        if (this.mGameCacheMap.containsKey(packageName)) {
            if (this.mGameCacheMap.get(packageName).booleanValue()) {
                ScnModule.notifyAppIsGameExtra(pid, packageName, null, 0, 0);
                if (DEBUG) {
                    Log.d(TAG, "use the cache true " + packageName);
                }
            } else if (DEBUG) {
                Log.d(TAG, "use the cache pass " + packageName);
            }
        } else {
            if (DEBUG) {
                Log.d(TAG, "build the cache " + packageName);
            }
            this.mGameCacheMap.put(packageName, Boolean.valueOf(ScnModule.notifyAppisGame(pid, packageName, null, 0)));
        }
        nativeNotifyAppState(packageName, packageName, pid, pid, 3, uid);
        this.mLock.lock();
        if (this.scnlist != null && this.scnlist.size() > 0) {
            Iterator<ScnList> iter = this.scnlist.iterator();
            while (iter.hasNext()) {
                ScnList item = iter.next();
                if (item.getpid() == pid) {
                    nativePerfLockRel(item.gethandle());
                    log("<NotifyAppCrash> pid:" + item.getpid() + " uid:" + item.getuid() + " handle:" + item.gethandle());
                    iter.remove();
                    found++;
                }
            }
        }
        this.mLock.unlock();
    }

    public boolean getRildCap(int uid) {
        if (nativeQuerySysInfo(40, uid) == 1) {
            return ENG;
        }
        return false;
    }

    public void setInstallationBoost(boolean enable) {
        log("<setInstallationBoost> enable:" + enable);
        if (enable) {
            nativeMtkPowerHint(MTKPOWER_HINT_PMS_INSTALL, 15000);
        } else {
            nativeMtkPowerHint(MTKPOWER_HINT_PMS_INSTALL, 0);
        }
    }

    public void amsBoostResume(String lastResumedPackageName, String nextResumedPackageName, Boolean hasAttachedToProcess) {
        int hint;
        log("<amsBoostResume> last:" + lastResumedPackageName + ", next:" + nextResumedPackageName + "hasATProcess:" + hasAttachedToProcess);
        Trace.asyncTraceBegin(64L, "amPerfBoost", 0);
        nativeMtkPowerHint(MTKPOWER_HINT_EXT_LAUNCH, 0);
        if (this.EXT_LAUNCH_FOR_GAME) {
            this.EXT_LAUNCH_FOR_GAME = false;
            nativeMtkPowerHint(MTKPOWER_HINT_EXT_LAUNCH_FOR_GAME, 0);
        }
        if (lastResumedPackageName == null || !lastResumedPackageName.equalsIgnoreCase(nextResumedPackageName)) {
            if (this.LAUNCH_VERSION >= 1) {
                if (hasAttachedToProcess.booleanValue()) {
                    AMS_BOOST_HOT_LAUNCH = ENG;
                    hint = 64;
                } else {
                    AMS_BOOST_PACK_SWITCH = ENG;
                    hint = MTKPOWER_HINT_PACK_SWITCH;
                }
            } else {
                AMS_BOOST_PACK_SWITCH = ENG;
                hint = MTKPOWER_HINT_PACK_SWITCH;
            }
            nativeMtkPowerHint(hint, AMS_BOOST_TIME);
            return;
        }
        log(" mIsColdLaunch :" + mIsColdLaunch);
        if (!mIsColdLaunch) {
            AMS_BOOST_ACT_SWITCH = ENG;
            nativeMtkPowerHint(MTKPOWER_HINT_ACT_SWITCH, AMS_BOOST_TIME);
        }
    }

    public void amsBoostProcessCreate(String hostingType, String packageName) {
        if (hostingType != null && hostingType.contains(LaunchIdentify.HOSTTYPE_ACTIVITY)) {
            log("amsBoostProcessCreate package:" + packageName);
            Trace.asyncTraceBegin(64L, "amPerfBoost", 0);
            AMS_BOOST_PROCESS_CREATE_BOOST = ENG;
            mProcessCreatePack = packageName;
            nativeMtkPowerHint(MTKPOWER_HINT_EXT_LAUNCH, 0);
            if (this.LAUNCH_VERSION >= 1) {
                if (this.EXT_LAUNCH_FOR_GAME) {
                    this.EXT_LAUNCH_FOR_GAME = false;
                    nativeMtkPowerHint(MTKPOWER_HINT_EXT_LAUNCH_FOR_GAME, 0);
                }
                if (isGameApp(packageName)) {
                    this.AMS_BOOST_PROCESS_CREATE_FOR_GAME = ENG;
                    if (sAnimationOn) {
                        nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE_BALANCE_MODE_GAME, AMS_BOOST_TIME);
                        return;
                    } else {
                        nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE_GAME, AMS_BOOST_TIME);
                        return;
                    }
                }
                AMS_BOOST_PROCESS_CREATE = ENG;
                if (sAnimationOn) {
                    if (SMART_BOOST_ENABLE && sSmartLaunchOn) {
                        amsNotifyAppLaunchInfoWithStartOrEnd(packageName, 0, 1, 1, 0);
                    }
                    nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE, AMS_BOOST_TIME);
                    return;
                }
                nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE, AMS_BOOST_TIME);
                return;
            }
            AMS_BOOST_PROCESS_CREATE = ENG;
            nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE, AMS_BOOST_TIME);
        }
    }

    public void amsBoostStop() {
        log("amsBoostStop AMS_BOOST_PACK_SWITCH:" + AMS_BOOST_PACK_SWITCH + ", AMS_BOOST_ACT_SWITCH:" + AMS_BOOST_ACT_SWITCH + ", AMS_BOOST_PROCESS_CREATE:" + AMS_BOOST_PROCESS_CREATE + ", AMS_BOOST_PROCESS_CREATE_FOR_GAME:" + this.AMS_BOOST_PROCESS_CREATE_FOR_GAME + ", AMS_BOOST_HOT_LAUNCH:" + AMS_BOOST_HOT_LAUNCH);
        if (AMS_BOOST_PACK_SWITCH) {
            AMS_BOOST_PACK_SWITCH = false;
            nativeMtkPowerHint(MTKPOWER_HINT_PACK_SWITCH, 0);
        }
        if (AMS_BOOST_ACT_SWITCH) {
            AMS_BOOST_ACT_SWITCH = false;
            nativeMtkPowerHint(MTKPOWER_HINT_ACT_SWITCH, 0);
        }
        if (AMS_BOOST_HOT_LAUNCH) {
            AMS_BOOST_HOT_LAUNCH = false;
            nativeMtkPowerHint(64, 0);
        }
        if (AMS_BOOST_PROCESS_CREATE) {
            AMS_BOOST_PROCESS_CREATE = false;
            int hint = MTKPOWER_HINT_PROCESS_CREATE;
            if (this.LAUNCH_VERSION >= 1) {
                if (sAnimationOn) {
                    hint = MTKPOWER_HINT_PROCESS_CREATE;
                } else {
                    hint = MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE;
                }
            }
            nativeMtkPowerHint(hint, 0);
        }
        if (this.AMS_BOOST_PROCESS_CREATE_FOR_GAME) {
            this.AMS_BOOST_PROCESS_CREATE_FOR_GAME = false;
            if (sAnimationOn) {
                nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE_BALANCE_MODE_GAME, 0);
            } else {
                nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE_PERF_MODE_GAME, 0);
            }
            this.EXT_LAUNCH_FOR_GAME = ENG;
        }
        Trace.asyncTraceEnd(64L, "amPerfBoost", 0);
    }

    public void notifyAppUninstall(String packageName) {
        if (this.LAUNCH_VERSION < 1 || packageName == null) {
            return;
        }
        String packageinfo = "Code:2,Package:" + packageName + ",Origin:0,LaunchType:0,Data:0,AnimTime:0,";
        log("amsNotifyPackageName packageNameinfo: " + packageinfo);
        nativeSetSysInfoAsync(packageinfo, SETSYS_NOTIFY_SMART_LAUNCH_ENGINE);
    }

    public void notifyColdLaunchState(Boolean isBeginColdLaunch) {
        mIsColdLaunch = isBeginColdLaunch.booleanValue();
    }

    public void amsNotifyAppLaunchInfoWithStartOrEnd(String packageName, int Origin, int launchType, int data, int animationTime) {
        if (this.LAUNCH_VERSION < 1 || !SMART_BOOST_ENABLE || packageName == null || !sAnimationOn || !sSmartLaunchOn) {
            return;
        }
        String packageinfo = "Code:0,Package:" + packageName + ",Origin:" + Origin + ",LaunchType:" + launchType + ",Data:" + data + ",AnimTime:" + animationTime + ",";
        log("amsNotifyAppLaunchInfoWithStartOrEnd info: " + packageinfo);
        nativeSetSysInfoAsync(packageinfo, SETSYS_NOTIFY_SMART_LAUNCH_ENGINE);
    }

    public void amsNotifyPackageTTID(String packageName, int time, int type) {
        if (this.LAUNCH_VERSION < 1 || !SMART_BOOST_ENABLE || packageName == null || !sAnimationOn || !sSmartLaunchOn) {
            return;
        }
        if (AMS_BOOST_PROCESS_CREATE) {
            amsNotifyAppLaunchInfoWithStartOrEnd("processCreatBoostStop", 0, 1, 0, 0);
            nativeMtkPowerHint(MTKPOWER_HINT_PROCESS_CREATE, 0);
        }
        String packageinfo = "Code:1,Package:" + packageName + ",Origin:0,LaunchType:" + type + ",Data:" + time + ",AnimTime:0,";
        log("amsNotifyPackageTTID packageNameinfo: " + packageinfo);
        nativeSetSysInfoAsync(packageinfo, SETSYS_NOTIFY_SMART_LAUNCH_ENGINE);
    }

    public void amsBoostNotify(int pid, String activityName, String packageName, int activityId, int uid, int state) {
        log("amsBoostNotify pid:" + pid + ",activity:" + activityName + ", package:" + packageName + ", mProcessCreatePack" + mProcessCreatePack);
        log("state: " + state);
        if (this.mGameCacheMap.containsKey(packageName)) {
            if (this.mGameCacheMap.get(packageName).booleanValue()) {
                ScnModule.notifyAppIsGameExtra(pid, packageName, activityName, state, 0);
                if (DEBUG) {
                    Log.d(TAG, "use the cache true " + packageName);
                }
            } else if (DEBUG) {
                Log.d(TAG, "use the cache pass " + packageName);
            }
        } else {
            this.mGameCacheMap.put(packageName, Boolean.valueOf(ScnModule.notifyAppisGame(pid, packageName, activityName, state)));
            if (DEBUG) {
                Log.d(TAG, "build the cache " + packageName);
            }
        }
        nativeNotifyAppState(packageName, activityName, pid, activityId, state, uid);
        log("amsBoostNotify AMS_BOOST_PROCESS_CREATE_BOOST:" + AMS_BOOST_PROCESS_CREATE_BOOST);
        if (mProcessCreatePack != null && packageName != null && AMS_BOOST_PROCESS_CREATE_BOOST && !mProcessCreatePack.equals(packageName) && state == 1) {
            AMS_BOOST_PROCESS_CREATE_BOOST = false;
        }
    }

    public void onNotifyAnimationStatus(boolean isOn) {
        sAnimationOn = isOn;
    }

    public void onNotifySmartLaunchBoostStatus(boolean isOn) {
        sSmartLaunchOn = isOn;
    }

    private boolean isGameApp(String pkgName) {
        IPackageManager pm = AppGlobals.getPackageManager();
        try {
            ApplicationInfo appInfo = pm.getApplicationInfo(pkgName, 128L, UserHandle.getCallingUserId());
            if (appInfo == null) {
                return false;
            }
            if ((appInfo.flags & 33554432) == 33554432) {
                return ENG;
            }
            if (appInfo.metaData != null && appInfo.metaData.containsKey(GMS_GAMES_APP_ID)) {
                return ENG;
            }
            for (String gameLibName : GAME_LIBS) {
                File file = new File(appInfo.nativeLibraryDir, gameLibName);
                if (file.exists()) {
                    return ENG;
                }
            }
            return false;
        } catch (RemoteException e) {
            Log.e(TAG, "judge exception :" + e);
            return false;
        }
    }

    public void setGameCacheMap(Map<String, Boolean> gameCacheMap) {
        this.mGameCacheMap = gameCacheMap;
    }

    private static void log(String info) {
        Log.i(TAG, info + " ");
    }

    private static void logd(String info) {
        Log.d(TAG, info + " ");
    }

    private static void loge(String info) {
        Log.e(TAG, "ERR: " + info + " ");
    }
}
