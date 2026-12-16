package com.mediatek.networkpolicymanager;

import android.os.Bundle;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class NOSManager {
    public static final String BK_APK_CAP = "apkcapability";
    public static final String BK_APK_PID = "apkpid";
    public static final String BK_ERR_REASON = "errorreason";
    public static final String BK_IF_INDEX = "interfaceindex";
    public static final String BK_IF_NAME = "interfacename";
    public static final String BK_NW_TYPE = "networktype";
    public static final String BK_PARM_DEBUG = "parmdebug";
    public static final String BK_PARM_L2RTT_IE_THR = "parml2rttiethr";
    public static final String BK_PARM_L2RTT_THR = "parml2rttthr";
    public static final String BK_PARM_L4RTT_THR = "parml4rttthr";
    public static final String BK_PARM_REC_THR = "parmreconfirmthr";
    public static final String BK_PARM_RSSI_LWEI_THR = "parmrssilweithr";
    public static final String BK_PARM_RSSI_THR = "parmrssithr";
    public static final String BK_PF_CAP = "platformcapability";
    public static final String BK_TIMEOUT_INMS = "TIMEOUTINMS";
    public static final int BOOSTER_LEVEL_FAST = 3;
    public static final int BOOSTER_LEVEL_FASTER = 2;
    public static final int BOOSTER_LEVEL_FASTEST = 1;
    public static final int BOOSTER_LEVEL_NORMAL = 4;
    public static final String BV_PARM_DEF = "JXNDEF";
    public static final String BV_PARM_QRY = "JXNQRY";
    public static final String BV_PARM_SVR = "JXNSVR";
    public static final String JXNPS_APK_BOOSTER = "JXNPS_APK_BOOSTER";
    public static final String JXNPS_FAST_SWITCH = "JXNPS_FAST_SWITCH";
    private static final String TAG = "NOSManager";
    private static NOSManager sInstance = new NOSManager();

    public static NOSManager getInstance() {
        return sInstance;
    }

    public int versionSupported(String feature) {
        return NetworkPolicyManager.getDefaultInstance().versionSupported(feature);
    }

    public boolean addUidToBooster(int level, int uid) {
        return NetworkPolicyManager.getDefaultInstance().addUidToBooster(level, uid);
    }

    public boolean deleteUidFromBooster(int level, int uid) {
        return NetworkPolicyManager.getDefaultInstance().deleteUidFromBooster(level, uid);
    }

    public boolean deleteAllUidsFromBooster(int level) {
        return NetworkPolicyManager.getDefaultInstance().deleteAllUidsFromBooster(level);
    }

    public boolean addLinkInfoToBooster(int level, String srcIp, String dstIp, int srcPort, int dstPort, int proto) {
        return NetworkPolicyManager.getDefaultInstance().addLinkInfoToBooster(level, srcIp, dstIp, srcPort, dstPort, proto);
    }

    public boolean deleteLinkInfoFromBooster(int level, String srcIp, String dstIp, int srcPort, int dstPort, int proto) {
        return NetworkPolicyManager.getDefaultInstance().deleteLinkInfoFromBooster(level, srcIp, dstIp, srcPort, dstPort, proto);
    }

    public boolean deleteAllLinkInfoFromBooster(int level) {
        return NetworkPolicyManager.getDefaultInstance().deleteAllLinkInfoFromBooster(level);
    }

    public boolean deleteAllFromBooster(int level) {
        return NetworkPolicyManager.getDefaultInstance().deleteAllFromBooster(level);
    }

    public boolean doBoosterExtOperation(int level, String[] cmd, int[] val) {
        return NetworkPolicyManager.getDefaultInstance().doBoosterExtOperation(level, cmd, val);
    }

    public String getNOSServerCapability(Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getNOSServerCapability(b);
    }

    public void addINOSListener(INOSListener listener, String capability, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().addINOSListener(listener, capability, b);
    }

    public void addINOSListener(INOSListener listener) {
        NetworkPolicyManager.getDefaultInstance().addINOSListener(listener, null, null);
    }

    public void removeINOSListener(INOSListener listener) {
        NetworkPolicyManager.getDefaultInstance().removeINOSListener(listener);
    }

    public void startMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().startMonitor(networkType, b);
    }

    public void pauseMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().pauseMonitor(networkType, b);
    }

    public void resumeMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().resumeMonitor(networkType, b);
    }

    public void stopMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().stopMonitor(networkType, b);
    }

    public int getMonitorState(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getMonitorState(networkType, b);
    }

    public void setMonitorSensitivity(int networkType, int sensitivity, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().setMonitorSensitivity(networkType, sensitivity, b);
    }

    public int getMonitorSensitivity(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getMonitorSensitivity(networkType, b);
    }

    public void setUidForMonitor(int networkType, int uid, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().setUidForMonitor(networkType, uid, b);
    }

    public void removeUidFromMonitor(int networkType, int uid, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().removeUidFromMonitor(networkType, uid, b);
    }

    public void removeAllUidsFromMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().removeAllUidsFromMonitor(networkType, b);
    }

    public void setLinkInfoForMonitor(int networkType, String srcIp, String dstIp, int srcPort, int dstPort, int proto, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().setLinkInfoForMonitor(networkType, srcIp, dstIp, srcPort, dstPort, proto, b);
    }

    public void removeLinkInfoFromMonitor(int networkType, String srcIp, String dstIp, int srcPort, int dstPort, int proto, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().removeLinkInfoFromMonitor(networkType, srcIp, dstIp, srcPort, dstPort, proto, b);
    }

    public void removeAllLinkInfoFromMonitor(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().removeAllLinkInfoFromMonitor(networkType, b);
    }

    public int getLocalLinkQuality(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getLocalLinkQuality(networkType, b);
    }

    public int getFullLinkQuality(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getFullLinkQuality(networkType, b);
    }

    public int getSignalStrength(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getSignalStrength(networkType, b);
    }

    public void setCfgParm(int networkType, Bundle b) {
        NetworkPolicyManager.getDefaultInstance().setCfgParm(networkType, b);
    }

    public int getCfgParm(int networkType, Bundle b) {
        return NetworkPolicyManager.getDefaultInstance().getCfgParm(networkType, b);
    }

    private static String getMethodName(boolean moreDepth) {
        return null;
    }

    private static void logd(String message) {
        Log.d(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void logi(String message) {
        Log.i(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(boolean moreDepth, String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(moreDepth) + ":" + message);
    }
}
