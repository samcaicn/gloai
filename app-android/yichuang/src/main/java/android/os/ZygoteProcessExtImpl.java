package android.os;

import android.common.OplusFeatureCache;
import android.content.Context;
import android.telephony.PhoneNumberUtilsExtImpl;
import android.telephony.TelephonyManagerWrapper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TimingsTraceLog;
import com.oplus.hiddenapi.IOplusHiddenApiManager;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import oplus.util.OplusStatistics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ZygoteProcessExtImpl implements IZygoteProcessExt {
    private static final String LOG_TAG = "ZygoteProcess";
    private static final String OCOMP_LAUNCH_LIST_FILE = "/data/system/ocomp_launch_list.prop";
    private static final String OCOMP_LAUNCH_LIST_FILE_TITLE = "Ocompiler zygote launch white list properties file";
    private static final String PROP_OCOMPILER = "persist.oplus.ocompiler";
    private static final String PROP_ZYGOTE_OCOMP = "persist.oplus.zygote_ocomp";
    private static final String PROP_ZYGOTE_OCOMP_INIT = "init.svc.zygote_ocomp";
    private static final String SYSTEM_SERVER_NICE_NAME = "system_server";
    private static final String ZYGOTE_OCOMP_SUPPORT_ABI = "arm64-v8a";
    private static final String PROP_OCOMPILER_DEBUG = "persist.oplus.ocompiler.debug";
    private static final boolean DEBUG_OCOMPILER = SystemProperties.getBoolean(PROP_OCOMPILER_DEBUG, false);
    private static final String PROP_OCOMPILER_VERSION = "ro.oplus.ocompiler.version";
    private static final int OCOMPILER_VERSION = SystemProperties.getInt(PROP_OCOMPILER_VERSION, 0);
    private final boolean mApp32BoostEnabled = SystemProperties.getBoolean("ro.vendor.oplus.app32_boost_support", false);
    private Properties mOcompLaunchMap = null;
    private boolean mInitialized = false;
    private ZygoteProcess mBase = null;

    public void setBase(Object base) {
        this.mBase = (ZygoteProcess) base;
    }

    private boolean isSystemZygoteProcessExt() {
        if (this.mBase == null) {
            return false;
        }
        if (!ZygoteProcess.class.equals(this.mBase.getClass())) {
            if (DEBUG_OCOMPILER) {
                Log.d(LOG_TAG, "ZygoteProcessExtImpl.mBase.class=" + this.mBase.getClass());
            }
            return false;
        }
        if (!SYSTEM_SERVER_NICE_NAME.equals(Process.myProcessName())) {
            if (DEBUG_OCOMPILER) {
                Log.d(LOG_TAG, "ZygoteProcessExtImpl.myProcessName=" + Process.myProcessName());
            }
            return false;
        }
        return true;
    }

    public void init() {
        if (DEBUG_OCOMPILER) {
            Log.i(LOG_TAG, "ZygoteProcessExtImpl init");
        }
        if (isSystemZygoteProcessExt()) {
            TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
            if (DEBUG_OCOMPILER) {
                t.traceBegin("InitOcompLaunchMap");
            }
            initOcompLaunchMap();
            this.mInitialized = true;
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        }
    }

    public void addArgsInStartViaZygote(String packageName, ArrayList<String> argsForZygote) {
        if (packageName != null && packageName.length() > 0) {
            List<String> exemptions = null;
            try {
                exemptions = ((IOplusHiddenApiManager) OplusFeatureCache.get(IOplusHiddenApiManager.DEFAULT)).getExemptions(packageName);
            } catch (Exception ex) {
                Log.d(LOG_TAG, "fail to get hidden api exemptions: " + packageName + ", " + ex);
            }
            if (exemptions != null && !exemptions.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("--oplus-hidden-api-exemptions=");
                int sz = exemptions.size();
                for (int i = 0; i < sz; i++) {
                    if (i != 0) {
                        sb.append(PhoneNumberUtilsExtImpl.PAUSE);
                    }
                    sb.append(exemptions.get(i));
                }
                argsForZygote.add(sb.toString());
            }
        }
    }

    public void clearOcompLaunchMap() {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("ClearOcompLaunchMap");
            Log.i(LOG_TAG, "Clear OcompLaunchMap and remove ocomp_launch_list.prop");
        }
        this.mOcompLaunchMap = null;
        Path ocompLaunchListFile = Paths.get(OCOMP_LAUNCH_LIST_FILE, new String[0]);
        try {
            boolean ret = Files.deleteIfExists(ocompLaunchListFile);
            Log.i(LOG_TAG, "Remove file[" + ocompLaunchListFile + "] " + (ret ? "success" : "fail"));
        } catch (IOException e) {
            Log.e(LOG_TAG, "Remove file[" + ocompLaunchListFile + "] error", e);
        }
        if (DEBUG_OCOMPILER) {
            t.traceEnd();
        }
    }

    public void updateOcompLaunchMap(List<String> zygoteOcompAppList) {
        boolean z;
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("UpdateOcompLaunchMap");
            Log.d(LOG_TAG, "UpdateOcompLaunchMap: zygoteOcompAppList=" + zygoteOcompAppList);
        }
        try {
            if (!isZygoteOcompEnable()) {
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            if (!this.mInitialized) {
                init();
            }
            if (zygoteOcompAppList == null) {
                zygoteOcompAppList = new ArrayList(0);
            }
            if (this.mOcompLaunchMap == null) {
                this.mOcompLaunchMap = new Properties(0);
            }
            if (DEBUG_OCOMPILER) {
                Log.d(LOG_TAG, "updateOcompLaunchMap: mOcompLaunchMap=" + this.mOcompLaunchMap);
            }
            Set<String> zygoteOcompAppSet = new HashSet<>(zygoteOcompAppList);
            Set<String> ocompLaunchMapKeySet = this.mOcompLaunchMap.stringPropertyNames();
            if (zygoteOcompAppSet.equals(ocompLaunchMapKeySet)) {
                Log.i(LOG_TAG, "updateOcompLaunchMap: no update");
                if (DEBUG_OCOMPILER) {
                    t.traceEnd();
                    return;
                }
                return;
            }
            Properties tmpOcompLaunchMap = new Properties();
            for (String propKey : zygoteOcompAppSet) {
                String propValue = this.mOcompLaunchMap.getProperty(propKey, Boolean.TRUE.toString());
                tmpOcompLaunchMap.setProperty(propKey, propValue);
            }
            Log.i(LOG_TAG, "updateOcompLaunchMap: newOcompLaunchMap=" + tmpOcompLaunchMap);
            this.mOcompLaunchMap = tmpOcompLaunchMap;
            storeOcompLaunchMap();
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        } finally {
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        }
    }

    private void storeOcompLaunchMap() {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("StoreOcompLaunchMap");
        }
        Path ocompLaunchListFile = Paths.get(OCOMP_LAUNCH_LIST_FILE, new String[0]);
        try {
            OutputStream os = Files.newOutputStream(ocompLaunchListFile, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                this.mOcompLaunchMap.store(os, OCOMP_LAUNCH_LIST_FILE_TITLE);
                Log.i(LOG_TAG, "Store properties to file: /data/system/ocomp_launch_list.prop");
                if (os != null) {
                    os.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e(LOG_TAG, "Store properties to file: /data/system/ocomp_launch_list.prop error", e);
        }
        if (DEBUG_OCOMPILER) {
            t.traceEnd();
        }
    }

    private void upLoadOCompilerState(Context context, String packageName, long versionCode) {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("UpLoadAppCrashed:" + packageName);
        }
        Log.d(LOG_TAG, "UpLoadAppCrashed: packageName=" + packageName + ", versionCode=" + versionCode);
        OCompilerStatisticsHelper helper = new OCompilerStatisticsHelper(context);
        boolean isOcompilerEnable = SystemProperties.getBoolean(PROP_OCOMPILER, false);
        boolean isZygoteOcompEnable = isZygoteOcompEnable();
        helper.setOcompilerState(isOcompilerEnable);
        helper.setZygoteOcompState(isZygoteOcompEnable);
        helper.setAppCrashInfo(packageName, versionCode);
        helper.upLoadStatistics();
        if (DEBUG_OCOMPILER) {
            t.traceEnd();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class OCompilerStatisticsHelper {
        private static final int APP_CRASH_FLAG_INDEX = 2;
        private static final String KEY_CRASH_APP_PACKAGE = "crash_app_package";
        private static final String KEY_CRASH_APP_VERSION = "crash_app_version";
        private static final String KEY_OCOMPILER_STATE = "ocompiler_state";
        private static final String KEY_OCOMPILER_VERSION = "ocompiler_version";
        private static final int OCOMPILER_STATE_INDEX = 0;
        private static final int UPLOAD_APP_ID = 20089;
        private static final String UPLOAD_EVENT_ID = "ocompiler_statistics";
        private static final String UPLOAD_LOG_TAG = "20089";
        private static final int ZYGOTE_OCOMP_STATE_INDEX = 1;
        private Context mContext;
        private int mOcompilerState = 0;
        private long mAppVersion = 0;
        private String mPackageName = null;

        public OCompilerStatisticsHelper(Context context) {
            this.mContext = context;
        }

        public void setOcompilerState(boolean isOcompilerEnable) {
            if (isOcompilerEnable) {
                this.mOcompilerState |= 1;
            } else {
                this.mOcompilerState &= -2;
            }
        }

        public void setZygoteOcompState(boolean isZygoteOcompEnable) {
            if (isZygoteOcompEnable) {
                this.mOcompilerState |= 2;
            } else {
                this.mOcompilerState &= -3;
            }
        }

        public void setAppCrashInfo(String packageName, long versionCode) {
            this.mOcompilerState |= 4;
            this.mPackageName = packageName;
            this.mAppVersion = versionCode;
        }

        public void upLoadStatistics() {
            Map<String, String> logMap = new HashMap<>(4);
            logMap.put(KEY_OCOMPILER_STATE, Integer.toString(this.mOcompilerState));
            logMap.put(KEY_OCOMPILER_VERSION, Integer.toString(ZygoteProcessExtImpl.OCOMPILER_VERSION));
            logMap.put(KEY_CRASH_APP_PACKAGE, this.mPackageName);
            logMap.put(KEY_CRASH_APP_VERSION, Long.toString(this.mAppVersion));
            if (ZygoteProcessExtImpl.DEBUG_OCOMPILER) {
                Log.d(ZygoteProcessExtImpl.LOG_TAG, "upLoadStatistics: logMap=" + logMap);
            }
            OplusStatistics.onCommon(this.mContext, UPLOAD_APP_ID, UPLOAD_LOG_TAG, UPLOAD_EVENT_ID, logMap, false);
        }
    }

    public void onAppCrashed(Context context, String packageName, long versionCode) {
        if (!isZygoteOcompEnable() || TextUtils.isEmpty(packageName)) {
            return;
        }
        if (!this.mInitialized) {
            init();
        }
        if (this.mOcompLaunchMap.isEmpty() || !this.mOcompLaunchMap.containsKey(packageName)) {
            return;
        }
        String propValue = this.mOcompLaunchMap.getProperty(packageName, Boolean.FALSE.toString());
        if (Boolean.FALSE.toString().equals(propValue)) {
            return;
        }
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("AppCrashed:" + packageName);
        }
        Log.i(LOG_TAG, String.format("App{packageName=%s, versionCode=%d} crashed, Set ", packageName, Long.valueOf(versionCode)) + packageName + "=false");
        this.mOcompLaunchMap.setProperty(packageName, Boolean.FALSE.toString());
        storeOcompLaunchMap();
        if (context != null) {
            upLoadOCompilerState(context, packageName, versionCode);
        }
        if (DEBUG_OCOMPILER) {
            t.traceEnd();
        }
    }

    public boolean isZygoteOcompEnable() {
        boolean zygoteOcompEnable = SystemProperties.getBoolean(PROP_ZYGOTE_OCOMP, false);
        boolean zygoteOcompRunning = "running".equals(SystemProperties.get(PROP_ZYGOTE_OCOMP_INIT));
        if (DEBUG_OCOMPILER) {
            Log.d(LOG_TAG, "isZygoteOcompEnable zygoteOcompEnable=" + zygoteOcompEnable + ", zygoteOcompRunning=" + zygoteOcompRunning);
        }
        return zygoteOcompEnable && zygoteOcompRunning;
    }

    public boolean isInOcompWhiteList(String packageName) {
        if (packageName == null) {
            return false;
        }
        if (!this.mInitialized) {
            init();
        }
        if (this.mOcompLaunchMap == null) {
            return false;
        }
        String propValue = this.mOcompLaunchMap.getProperty(packageName, Boolean.FALSE.toString());
        if (DEBUG_OCOMPILER) {
            Log.d(LOG_TAG, "isInOcompWhiteList packageName=" + packageName + ", propValue=" + propValue);
        }
        if (!Boolean.TRUE.toString().equals(propValue)) {
            return false;
        }
        return true;
    }

    public boolean isOcompSupportedABI(String abi) {
        return ZYGOTE_OCOMP_SUPPORT_ABI.equals(abi);
    }

    public boolean shouldAttemptZygoteOcomp(String packageName, String abi) {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, 64L);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("ShouldAttemptZygoteOcomp:" + packageName);
            Log.d(LOG_TAG, "ShouldAttemptZygoteOcomp packageName=" + packageName + ", abi=" + abi + ", supported_abi=" + ZYGOTE_OCOMP_SUPPORT_ABI);
        }
        try {
            if (!isZygoteOcompEnable()) {
                if (DEBUG_OCOMPILER) {
                    Log.d(LOG_TAG, "isZygoteOcompEnable=false");
                }
                return false;
            }
            if (!isOcompSupportedABI(abi)) {
                if (DEBUG_OCOMPILER) {
                    Log.d(LOG_TAG, "isOcompSupportedABI=false");
                }
                if (DEBUG_OCOMPILER) {
                    t.traceEnd();
                }
                return false;
            }
            if (isSystemZygoteProcessExt()) {
                boolean isInOcompWhiteList = isInOcompWhiteList(packageName);
                if (DEBUG_OCOMPILER) {
                    t.traceEnd();
                }
                return isInOcompWhiteList;
            }
            if (DEBUG_OCOMPILER) {
                Log.d(LOG_TAG, "isSystemZygoteProcessExt=false");
            }
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
            return false;
        } finally {
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        }
    }

    public boolean shouldAllowUSAP() {
        return (Build.QCOM_TANGO_ON_64BIT_ONLY_CHIP && Build.OPLUS_OTRANSLATOR_64BIT_ONLY_CHIP && this.mApp32BoostEnabled) ? false : true;
    }

    public boolean shouldAttemptApp32Boost(int zygotePolicyFlags, int runtimeFlags) {
        return (Build.QCOM_TANGO_ON_64BIT_ONLY_CHIP && this.mApp32BoostEnabled) || Build.OPLUS_OTRANSLATOR_64BIT_ONLY_CHIP;
    }

    private void initOcompLaunchMap() {
        if (!isZygoteOcompEnable()) {
            return;
        }
        Path ocompLaunchListFile = Paths.get(OCOMP_LAUNCH_LIST_FILE, new String[0]);
        if (Files.notExists(ocompLaunchListFile, new LinkOption[0])) {
            return;
        }
        Log.i(LOG_TAG, "Init mOcompLaunchMap from file: /data/system/ocomp_launch_list.prop");
        this.mOcompLaunchMap = new Properties();
        try {
            InputStream is = Files.newInputStream(ocompLaunchListFile, new OpenOption[0]);
            try {
                this.mOcompLaunchMap.load(is);
                Log.i(LOG_TAG, "mOcompLaunchMap=" + this.mOcompLaunchMap);
                if (is != null) {
                    is.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e(LOG_TAG, "Load properties from file: /data/system/ocomp_launch_list.prop error", e);
            this.mOcompLaunchMap = null;
        }
    }
}
