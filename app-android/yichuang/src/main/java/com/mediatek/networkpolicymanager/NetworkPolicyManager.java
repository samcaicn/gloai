package com.mediatek.networkpolicymanager;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.mediatek.networkpolicymanager.INetworkPolicyService;
import com.mediatek.networkpolicymanager.booster.BoosterInfo;
import com.mediatek.networkpolicymanager.booster.NPMBooster;
import com.mediatek.networkpolicymanager.fastswitch.FastSwitchInfo;
import com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener;
import com.mediatek.networkpolicymanager.fastswitch.NPMFastSwitch;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class NetworkPolicyManager {
    private static final int FLAG_APK_PAU_MONITOR = 16;
    private static final int FLAG_APK_RES_MONITOR = 8;
    private static final int FLAG_APK_STP_MONITOR = 32;
    private static final int FLAG_APK_STR_MONITOR = 4;
    private static final int FLAG_FPP_PAU_MONITOR = 1;
    private static final int FLAG_FPP_RES_MONITOR = 2;
    private static final int FLAG_INIT_MONITOR = 0;
    private static final int INOS_LISTENER_MAX = 100;
    public static final String JXNPS_APK_BOOSTER = "JXNPS_APK_BOOSTER";
    public static final String JXNPS_FAST_SWITCH = "JXNPS_FAST_SWITCH";
    public static final String JXNPS_SERVICE_NAME = "JXNetworkPolicyService";
    public static final int NAME_LOG = 0;
    private static final String TAG = "NetworkPolicyManager";
    private static final String sCurNPMcap = "1.0";
    private static final String sDefaultIfName = "default";
    private final Context mContext;
    private static NetworkPolicyManager sInstance = new NetworkPolicyManager();
    private static volatile INetworkPolicyService sNPService = null;
    private static final Object sNPServiceLock = new Object();
    private static final DeathRecipient sNPServiceDeath = new DeathRecipient();
    private static final Object sINOSListenerLock = new Object();
    private static RemoteCallbackList<INOSListener> sINOSListenerRemoteCallbackList = new RemoteCallbackList<INOSListener>() { // from class: com.mediatek.networkpolicymanager.NetworkPolicyManager.1
        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(INOSListener l, Object cookie) {
            synchronized (NetworkPolicyManager.sINOSListenerLock) {
                boolean s = true;
                Bundle b = new Bundle();
                String ifname = (String) NetworkPolicyManager.sPidIfNames.get((Integer) cookie);
                b.putString("apkcapability", (String) NetworkPolicyManager.sListenerVersions.get(l));
                b.putString("apkpid", String.valueOf(NetworkPolicyManager.sListenerPids.get(l)));
                b.putString(FastSwitchInfo.BK_APK_UID, String.valueOf(NetworkPolicyManager.sPidUids.get((Integer) cookie)));
                b.putString("interfacename", NetworkPolicyManager.sDefaultIfName.equals(ifname) ? null : ifname);
                b.putString(FastSwitchInfo.BK_REQ_SOURCE, FastSwitchInfo.BV_REQ_SOURCE_PP);
                if (NetworkPolicyManager.sPidNetTypes.get((Integer) cookie) == null) {
                    s = false;
                } else {
                    NetworkPolicyManager.getDefaultInstance().stopMonitor(((Integer) NetworkPolicyManager.sPidNetTypes.get((Integer) cookie)).intValue(), b);
                }
                if (l != null) {
                    NetworkPolicyManager.sListenerPids.remove(l);
                    NetworkPolicyManager.sListenerVersions.remove(l);
                    NetworkPolicyManager.sINOSListenerHashSet.remove(l);
                }
                if (cookie != null) {
                    NetworkPolicyManager.sPidNetTypes.remove((Integer) cookie);
                    NetworkPolicyManager.sPidVersions.remove((Integer) cookie);
                    NetworkPolicyManager.sPidIfNames.remove((Integer) cookie);
                    NetworkPolicyManager.sPidUids.remove((Integer) cookie);
                    NetworkPolicyManager.sPidOperFlag.remove((Integer) cookie);
                }
                NetworkPolicyManager.logi("onCallbackDied: FW l-" + l + ", pid-" + ((Integer) cookie) + ", s-" + s + ", size(" + NetworkPolicyManager.sListenerPids.size() + "/" + NetworkPolicyManager.sListenerVersions.size() + "/" + NetworkPolicyManager.sPidNetTypes.size() + "/" + NetworkPolicyManager.sPidUids.size() + "/" + NetworkPolicyManager.sPidVersions.size() + "/" + NetworkPolicyManager.sPidIfNames.size() + "/" + NetworkPolicyManager.sINOSListenerHashSet.size() + "/" + NetworkPolicyManager.sPidOperFlag.size() + ")");
            }
        }
    };
    private static HashSet<INOSListener> sINOSListenerHashSet = new HashSet<>();
    private static volatile IFastSwitchListener.Stub sIFastSwitchListener = null;
    private static boolean sIsIFastSwitchListenerRegistered = false;
    private static final Object sFastSwitchListenerLock = new Object();
    private static ArrayMap<Integer, Integer> sPidUids = new ArrayMap<>();
    private static ArrayMap<Integer, Integer> sPidNetTypes = new ArrayMap<>();
    private static ArrayMap<Integer, String> sPidVersions = new ArrayMap<>();
    private static ArrayMap<Integer, String> sPidIfNames = new ArrayMap<>();
    private static ArrayMap<INOSListener, Integer> sListenerPids = new ArrayMap<>();
    private static ArrayMap<INOSListener, String> sListenerVersions = new ArrayMap<>();
    private static ArrayMap<Integer, Integer> sPidOperFlag = new ArrayMap<>();

    public void onActivityStateChanged(boolean isTop, int pid, int uid, String actName, String pkgName) {
        handleActivityStateChanged(isTop, pid, uid, actName, pkgName);
    }

    private NetworkPolicyManager() {
        this.mContext = null;
    }

    public NetworkPolicyManager(Context context) {
        this.mContext = context;
    }

    public static NetworkPolicyManager getDefaultInstance() {
        return sInstance;
    }

    private INetworkPolicyService getINetworkPolicyService() {
        if (sNPService == null) {
            synchronized (sNPServiceLock) {
                if (sNPService == null) {
                    IBinder b = ServiceManager.checkService(JXNPS_SERVICE_NAME);
                    try {
                        if (b != null) {
                            sNPService = INetworkPolicyService.Stub.asInterface(b);
                            sNPService.asBinder().linkToDeath(sNPServiceDeath, 0);
                        } else {
                            loge("getINetworkPolicyService() fail");
                        }
                    } catch (RemoteException e) {
                        loge("getINetworkPolicyService() fail: " + e);
                        sNPService = null;
                    }
                }
            }
        }
        return sNPService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class DeathRecipient implements IBinder.DeathRecipient {
        private DeathRecipient() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            NetworkPolicyManager.resetNPService();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void resetNPService() {
        synchronized (sNPServiceLock) {
            if (sNPService != null) {
                sNPService.asBinder().unlinkToDeath(sNPServiceDeath, 0);
                sNPService = null;
            }
            resetFastSwitch();
            loge("resetNPService(): INetworkPolicyService died");
        }
    }

    public int versionSupported(String feature) {
        int versionSupported = 0;
        INetworkPolicyService service = getINetworkPolicyService();
        if (service == null) {
            loge("INetworkPolicyService is not supported, so " + feature + " is unsupported");
        } else {
            try {
                versionSupported = service.versionSupported(feature);
            } catch (RemoteException e) {
                loge("versionSupported fail: " + e);
            }
            if (versionSupported <= 0) {
                loge(feature + " is unsupported");
            } else {
                logi(feature + " is supported and version is " + versionSupported);
            }
        }
        return versionSupported;
    }

    public boolean addUidToBooster(int level, int uid) {
        BoosterInfo info = new BoosterInfo(level, 1, uid);
        return configBoosterInfo(info);
    }

    public boolean deleteUidFromBooster(int level, int uid) {
        BoosterInfo info = new BoosterInfo(level, 2, uid);
        return configBoosterInfo(info);
    }

    public boolean deleteAllUidsFromBooster(int level) {
        BoosterInfo info = new BoosterInfo(level, 3);
        return configBoosterInfo(info);
    }

    public boolean addLinkInfoToBooster(int level, String srcIp, String dstIp, int srcPort, int dstPort, int proto) {
        BoosterInfo info = new BoosterInfo(level, 4, srcIp, dstIp, srcPort, dstPort, proto);
        return configBoosterInfo(info);
    }

    public boolean deleteLinkInfoFromBooster(int level, String srcIp, String dstIp, int srcPort, int dstPort, int proto) {
        BoosterInfo info = new BoosterInfo(level, 5, srcIp, dstIp, srcPort, dstPort, proto);
        return configBoosterInfo(info);
    }

    public boolean deleteAllLinkInfoFromBooster(int level) {
        BoosterInfo info = new BoosterInfo(level, 6);
        return configBoosterInfo(info);
    }

    public boolean deleteAllFromBooster(int level) {
        BoosterInfo info = new BoosterInfo(level, 7);
        return configBoosterInfo(info);
    }

    public boolean doBoosterExtOperation(int level, String[] cmd, int[] val) {
        BoosterInfo info = new BoosterInfo(level, 8, cmd, val);
        return configBoosterInfo(info);
    }

    private boolean configBoosterInfo(BoosterInfo info) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            boolean status = NPMBooster.getInstance(this.mContext).configBoosterInfo(info, service);
            return status;
        }
        loge("[Booster]: INetworkPolicyService is not existed.");
        return false;
    }

    private void handleActivityStateChanged(boolean isTop, int pid, int uid, String actName, String pkgName) {
        int act;
        synchronized (sINOSListenerLock) {
            if (sPidNetTypes.containsKey(Integer.valueOf(pid))) {
                if (sPidNetTypes.get(Integer.valueOf(pid)) != null) {
                    int opFlag = sPidOperFlag.get(Integer.valueOf(pid)) != null ? sPidOperFlag.get(Integer.valueOf(pid)).intValue() : 0;
                    if (isTop && (opFlag & 1) > 0) {
                        act = 5;
                    } else if (!isTop && (opFlag & 1) == 0) {
                        act = 4;
                    } else {
                        logi("handleActivityStateChanged: isTop: " + isTop + ", pid: " + pid + ", uid: " + uid + ", actName: " + actName + ", pkgName: " + pkgName + ", opFlag: " + opFlag);
                        return;
                    }
                    Bundle b = new Bundle();
                    b.putString("apkcapability", sPidVersions.get(Integer.valueOf(pid)));
                    b.putString("apkpid", String.valueOf(pid));
                    b.putString(FastSwitchInfo.BK_APK_UID, String.valueOf(uid));
                    b.putString("interfacename", sPidIfNames.get(Integer.valueOf(pid)));
                    b.putString(FastSwitchInfo.BK_REQ_SOURCE, FastSwitchInfo.BV_REQ_SOURCE_PP);
                    FastSwitchInfo info = new FastSwitchInfo(sPidNetTypes.get(Integer.valueOf(pid)).intValue(), act, b);
                    logd("handleActivityStateChanged: isTop: " + isTop + ", pid: " + pid + ", uid: " + uid + ", actName: " + actName + ", pkgName: " + pkgName + ", opFlag: " + opFlag + ", act: " + act);
                    configFastSwitchInfo(info);
                    return;
                }
                loge("[FastSwitch]: handleActivityStateChanged why networktype is null?");
            }
        }
    }

    private int resetOperFlag(FastSwitchInfo info) {
        Bundle b = info.getBundle();
        if (b == null) {
            loge("[FastSwitch]: no bundle info for reset flag");
            return -1;
        }
        String source = b.getString(FastSwitchInfo.BK_REQ_SOURCE);
        if (TextUtils.isEmpty(source)) {
            loge("[FastSwitch]: no source info for reset flag");
            return -1;
        }
        if (!source.equals(FastSwitchInfo.BV_REQ_SOURCE_P) && !source.equals(FastSwitchInfo.BV_REQ_SOURCE_PP)) {
            logd("[FastSwitch]: non sdk/fwservice source");
            return -1;
        }
        int unset = 0;
        int set = 0;
        switch (info.getAction()) {
            case 3:
                if (source.equals(FastSwitchInfo.BV_REQ_SOURCE_P)) {
                    unset = Integer.MAX_VALUE;
                    set = 4;
                    break;
                } else {
                    loge("[FastSwitch]: wrong usage, fwservice shouldn't start monitor");
                    break;
                }
            case 4:
                if (source.equals(FastSwitchInfo.BV_REQ_SOURCE_P)) {
                    unset = 44;
                    set = 16;
                    break;
                } else {
                    unset = 2;
                    set = 1;
                    break;
                }
            case 5:
                if (source.equals(FastSwitchInfo.BV_REQ_SOURCE_P)) {
                    unset = 52;
                    set = 8;
                    break;
                } else {
                    unset = 1;
                    set = 2;
                    break;
                }
            case 6:
                if (source.equals(FastSwitchInfo.BV_REQ_SOURCE_P)) {
                    unset = 28;
                    set = 32;
                    break;
                } else {
                    logd("[FastSwitch]: ignore NPM protection stop for crashed \"platform\" APK");
                    return -1;
                }
            default:
                logd("[FastSwitch]: wrong action " + info.getAction() + " to reset flag");
                return -1;
        }
        String pid = b.getString("apkpid");
        if (TextUtils.isEmpty(pid) || sPidOperFlag.get(Integer.valueOf(pid)) == null) {
            loge("[FastSwitch]: no pid info or non-sdk user to reset flag");
            return -1;
        }
        try {
            int oflag = sPidOperFlag.get(Integer.valueOf(pid)).intValue();
            int nflag = ((~unset) & oflag) | set;
            sPidOperFlag.put(Integer.valueOf(pid), Integer.valueOf(nflag));
            return oflag;
        } catch (NullPointerException e) {
            loge("[FastSwitch]: wrong usage, pid " + pid + ", e " + e);
            return -1;
        }
    }

    private static void removeAllINOSListenerFromRemoteCallbackList() {
        int n = sINOSListenerRemoteCallbackList.beginBroadcast();
        if (n < 1) {
            loge("[FastSwitch]: removeAllINOSListenerFromRemoteCallbackList, No INOSListener");
            return;
        }
        for (int i = n - 1; i >= 0; i--) {
            logd("[FastSwitch]: removeAllINOSListenerFromRemoteCallbackList: " + n + ":" + i + ": " + sINOSListenerRemoteCallbackList.getBroadcastItem(i));
            sINOSListenerRemoteCallbackList.unregister(sINOSListenerRemoteCallbackList.getBroadcastItem(i));
        }
        sINOSListenerRemoteCallbackList.finishBroadcast();
        sINOSListenerHashSet.clear();
        sPidUids.clear();
        sPidNetTypes.clear();
        sPidVersions.clear();
        sPidIfNames.clear();
        sPidOperFlag.clear();
        sListenerVersions.clear();
        sListenerPids.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void resetFastSwitch() {
        synchronized (sFastSwitchListenerLock) {
            if (sIFastSwitchListener != null) {
                sIFastSwitchListener = null;
                sIsIFastSwitchListenerRegistered = false;
            }
        }
        synchronized (sINOSListenerLock) {
            int n = sINOSListenerRemoteCallbackList.beginBroadcast();
            if (n < 1) {
                loge("[FastSwitch]: resetFastSwitch, No INOSListener");
                return;
            }
            for (int i = 0; i < n; i++) {
                try {
                    logd("[FastSwitch]: resetFastSwitch: " + n + ":" + i + ": " + sINOSListenerRemoteCallbackList.getBroadcastItem(i));
                    sINOSListenerRemoteCallbackList.getBroadcastItem(i).onLinstenerStateChanged(false, null);
                    sINOSListenerRemoteCallbackList.getBroadcastItem(i).onServiceDie();
                } catch (RemoteException e) {
                    loge("[FastSwitch]: resetFastSwitch listener callback fail: " + e);
                } catch (Exception e2) {
                    loge("[FastSwitch]: resetFastSwitch listener callback fail, Exception: " + e2);
                }
            }
            sINOSListenerRemoteCallbackList.finishBroadcast();
            removeAllINOSListenerFromRemoteCallbackList();
            NPMFastSwitch.getInstance(null).stopGeneralReportListenerThread();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean needReport(Bundle b, INOSListener l) {
        synchronized (sINOSListenerLock) {
            if (b == null || l == null) {
                loge("[FastSwitch]: needReport, return listener is null return false");
                return false;
            }
            String c = b.getString("platformcapability") != null ? b.getString("platformcapability") : "";
            String apid = b.getString("apkpid") != null ? b.getString("apkpid") : "";
            String ifname = b.getString("interfacename") != null ? b.getString("interfacename") : "";
            List<String> apids = TextUtils.isEmpty(apid) ? null : Arrays.asList(apid.split(","));
            String cc = sListenerVersions.get(l);
            String capid = String.valueOf(sListenerPids.get(l));
            String cifname = sPidIfNames.get(sListenerPids.get(l));
            logi("[FastSwitch]: needReport, cap:" + c + ", ifname:" + ifname + ", apid:" + apid + ", ccap:" + cc + ", cifname:" + cifname + ", capid:" + capid);
            String cifname2 = sDefaultIfName.equals(cifname) ? "wlan0" : cifname;
            if (!c.equals(cc) || !ifname.equals(cifname2) || capid == null || apids == null || !apids.contains(capid)) {
                return false;
            }
            logi("[FastSwitch]: needReport, return true");
            return true;
        }
    }

    private IFastSwitchListener.Stub getIFastSwitchListener() {
        if (sIFastSwitchListener == null) {
            synchronized (sFastSwitchListenerLock) {
                if (sIFastSwitchListener == null) {
                    sIFastSwitchListener = new IFastSwitchListener.Stub() { // from class: com.mediatek.networkpolicymanager.NetworkPolicyManager.2
                        @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
                        public void onNativeFastSwitchServiceDied() {
                            NetworkPolicyManager.loge("[FastSwitch]: onNativeFastSwitchServiceDied");
                            NetworkPolicyManager.resetFastSwitch();
                        }

                        /* JADX WARN: Failed to find 'out' block for switch in B:34:0x00db. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:107:0x0154 A[Catch: all -> 0x0188, Exception -> 0x018d, RemoteException -> 0x0192, TryCatch #13 {RemoteException -> 0x0192, Exception -> 0x018d, all -> 0x0188, blocks: (B:105:0x014c, B:107:0x0154, B:109:0x015c, B:112:0x0165, B:115:0x016b), top: B:104:0x014c }] */
                        /* JADX WARN: Removed duplicated region for block: B:119:0x017d  */
                        @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onFastSwitchInfoNotify(com.mediatek.networkpolicymanager.fastswitch.FastSwitchInfo r21) {
                            /*
                                Method dump skipped, instructions count: 964
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.mediatek.networkpolicymanager.NetworkPolicyManager.AnonymousClass2.onFastSwitchInfoNotify(com.mediatek.networkpolicymanager.fastswitch.FastSwitchInfo):void");
                        }
                    };
                    logi("[FastSwitch]: getIFastSwitchListener() successfully!");
                }
            }
        }
        return sIFastSwitchListener;
    }

    private void registerIFastSwitchListener() {
        if (sIFastSwitchListener == null) {
            getIFastSwitchListener();
        }
        synchronized (sFastSwitchListenerLock) {
            if (sIFastSwitchListener != null && !sIsIFastSwitchListenerRegistered) {
                addFastSwitchListener(sIFastSwitchListener);
                sIsIFastSwitchListenerRegistered = true;
            } else {
                loge("[FastSwitch]: registerIFastSwitchListener, sIsIFastSwitchListenerRegistered:" + sIsIFastSwitchListenerRegistered);
            }
        }
    }

    private void unregisterIFastSwitchListener() {
        synchronized (sFastSwitchListenerLock) {
            if (sIFastSwitchListener != null) {
                logd("[FastSwitch]: unregisterIFastSwitchListener: " + sIFastSwitchListener);
                sIFastSwitchListener = null;
                sIsIFastSwitchListenerRegistered = false;
            } else {
                loge("[FastSwitch]: unregisterIFastSwitchListener, sIFastSwitchListener is null");
            }
        }
    }

    private String calculatePlatformCapability(String c) {
        if (TextUtils.isEmpty(c)) {
            loge("[FastSwitch]: calculatePlatformCapability c is null");
            return null;
        }
        try {
            String max = c.split(",")[0];
            String min = c.split(",").length > 1 ? c.split(",")[1] : "";
            String cap = Float.valueOf(max).floatValue() > Float.valueOf(sCurNPMcap).floatValue() ? sCurNPMcap : max;
            if (TextUtils.isEmpty(min)) {
                return cap;
            }
            if (Float.valueOf(cap).floatValue() >= Float.valueOf(min).floatValue()) {
                return cap + "," + min;
            }
            loge("[FastSwitch]: calculatePlatformCapability max:" + max + ", min:" + min + ", sCurNPMcap:" + sCurNPMcap);
            return null;
        } catch (NullPointerException e) {
            loge("[FastSwitch]: calculatePlatformCapability e:" + e);
            return null;
        } catch (NumberFormatException e2) {
            loge("[FastSwitch]: calculatePlatformCapability e:" + e2);
            return null;
        }
    }

    public String getNOSServerCapability(Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(1, 19, b);
        if (versionSupported("JXNPS_FAST_SWITCH") <= 0) {
            loge("[FastSwitch]: getNOSServerCapability fail, JXNPS_FAST_SWITCH is not supported");
            return null;
        }
        int capability = configFastSwitchInfoWithIntResult(info);
        if (capability <= 0) {
            loge("[FastSwitch]: getNOSServerCapability fail");
            return null;
        }
        String cap = String.valueOf((65280 & capability) >> 8) + "." + String.valueOf(capability & 255);
        if ((2147418112 & capability) > 0) {
            cap = cap + "," + String.valueOf((2130706432 & capability) >> 24) + "." + String.valueOf(capability & 255);
        }
        logi("[FastSwitch]: getNOSServerCapability, ret = " + capability + ", cap = " + cap);
        return calculatePlatformCapability(cap);
    }

    private String getCurrentUserCapability() {
        String str;
        synchronized (sINOSListenerLock) {
            str = sPidVersions.get(Integer.valueOf(Process.myPid()));
        }
        return str;
    }

    private String getCurrentUserMonitoredIfName() {
        String str;
        synchronized (sINOSListenerLock) {
            str = sPidIfNames.get(Integer.valueOf(Process.myPid()));
        }
        return str;
    }

    public void addINOSListener(INOSListener listener, String capability, Bundle b) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            synchronized (sINOSListenerLock) {
                if (listener != null) {
                    if (sINOSListenerHashSet.contains(listener)) {
                        loge("[FastSwitch]: addINOSListener, " + listener + " is duplicated");
                        try {
                            listener.onLinstenerStateChanged(true, null);
                        } catch (RemoteException e) {
                            loge("[FastSwitch]: addINOSListener onLinstenerStateChanged: " + e);
                        }
                        return;
                    }
                    if (versionSupported("JXNPS_FAST_SWITCH") <= 0) {
                        loge("[FastSwitch]: addINOSListener fail, JXNPS_FAST_SWITCH is not supported");
                        return;
                    }
                    if (sINOSListenerHashSet.size() >= 100) {
                        loge("[FastSwitch]: addINOSListener, >= 100, remove all old elements: " + sINOSListenerRemoteCallbackList.getRegisteredCallbackCount());
                        removeAllINOSListenerFromRemoteCallbackList();
                    }
                    if (TextUtils.isEmpty(capability)) {
                        loge("[FastSwitch]: addINOSListener, " + listener + " works on null cap");
                        return;
                    }
                    try {
                        Float.valueOf(capability).floatValue();
                        sPidVersions.put(Integer.valueOf(Process.myPid()), capability);
                        sPidOperFlag.put(Integer.valueOf(Process.myPid()), 0);
                        sListenerVersions.put(listener, capability);
                        sListenerPids.put(listener, Integer.valueOf(Process.myPid()));
                        sINOSListenerRemoteCallbackList.register(listener, Integer.valueOf(Process.myPid()));
                        sINOSListenerHashSet.add(listener);
                        logi("[FastSwitch]: addINOSListener listener: " + listener + ", capability: " + capability + ", pid: " + Process.myPid());
                        try {
                            listener.onLinstenerStateChanged(true, null);
                        } catch (RemoteException e2) {
                            loge("[FastSwitch]: addINOSListener onLinstenerStateChanged: " + e2);
                        }
                        if (!sINOSListenerHashSet.isEmpty()) {
                            registerIFastSwitchListener();
                            return;
                        }
                        return;
                    } catch (NumberFormatException e3) {
                        loge("[FastSwitch]: addINOSListener fail capability:capability");
                        return;
                    }
                }
                loge("[FastSwitch]: addINOSListener, listener is null");
                return;
            }
        }
        synchronized (sINOSListenerLock) {
            removeAllINOSListenerFromRemoteCallbackList();
        }
        unregisterIFastSwitchListener();
        loge("[FastSwitch]: addINOSListener, INetworkPolicyService is not existed.");
    }

    public void removeINOSListener(INOSListener listener) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            synchronized (sINOSListenerLock) {
                if (listener != null) {
                    if (!sINOSListenerHashSet.contains(listener)) {
                        loge("[FastSwitch]: removeINOSListener, " + listener + " is not existed");
                        return;
                    }
                    sINOSListenerRemoteCallbackList.unregister(listener);
                    sINOSListenerHashSet.remove(listener);
                    sPidUids.remove(sListenerPids.get(listener));
                    sPidNetTypes.remove(sListenerPids.get(listener));
                    sPidVersions.remove(sListenerPids.get(listener));
                    sPidIfNames.remove(sListenerPids.get(listener));
                    sListenerVersions.remove(listener);
                    sListenerPids.remove(listener);
                    try {
                        listener.onLinstenerStateChanged(false, null);
                    } catch (RemoteException e) {
                        loge("[FastSwitch]: removeINOSListener onLinstenerStateChanged: " + e);
                    }
                    return;
                }
                loge("[FastSwitch]: removeINOSListener, listener is null");
                return;
            }
        }
        synchronized (sINOSListenerLock) {
            removeAllINOSListenerFromRemoteCallbackList();
        }
        unregisterIFastSwitchListener();
        loge("[FastSwitch]: removeINOSListener, INetworkPolicyService is not existed.");
    }

    private void addFastSwitchListener(IFastSwitchListener listener) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            Bundle b = new Bundle();
            b.putString("apkpid", String.valueOf(Process.myPid()));
            b.putString(FastSwitchInfo.BK_REQ_SOURCE, FastSwitchInfo.BV_REQ_SOURCE_P);
            NPMFastSwitch.getInstance(this.mContext).addFastSwitchListener(listener, service, b);
            return;
        }
        loge("[FastSwitch]: addFastSwitchListener, INetworkPolicyService is not existed.");
    }

    private void configFastSwitchInfo(FastSwitchInfo info) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            String capability = getCurrentUserCapability();
            String ifname = getCurrentUserMonitoredIfName();
            Bundle b = info.getBundle() != null ? info.getBundle() : new Bundle();
            String source = b.getString(FastSwitchInfo.BK_REQ_SOURCE);
            if (source == null || !source.equals(FastSwitchInfo.BV_REQ_SOURCE_PP)) {
                b.putString("apkcapability", capability);
                b.putString("apkpid", String.valueOf(Process.myPid()));
                b.putString(FastSwitchInfo.BK_APK_UID, String.valueOf(Process.myUid()));
                b.putString(FastSwitchInfo.BK_REQ_SOURCE, FastSwitchInfo.BV_REQ_SOURCE_P);
                b.putString("interfacename", sDefaultIfName.equals(ifname) ? null : ifname);
                info.resetBundle(b);
            }
            synchronized (sINOSListenerLock) {
                resetOperFlag(info);
            }
            NPMFastSwitch.getInstance(this.mContext).configFastSwitchInfo(info, service);
            return;
        }
        loge("[FastSwitch]: configFastSwitchInfo, INetworkPolicyService is not existed.");
    }

    private int configFastSwitchInfoWithIntResult(FastSwitchInfo info) {
        INetworkPolicyService service = getINetworkPolicyService();
        if (service != null) {
            String capability = getCurrentUserCapability();
            String ifname = getCurrentUserMonitoredIfName();
            Bundle b = info.getBundle() != null ? info.getBundle() : new Bundle();
            b.putString("apkcapability", capability);
            b.putString("apkpid", String.valueOf(Process.myPid()));
            b.putString(FastSwitchInfo.BK_APK_UID, String.valueOf(Process.myUid()));
            b.putString(FastSwitchInfo.BK_REQ_SOURCE, FastSwitchInfo.BV_REQ_SOURCE_P);
            b.putString("interfacename", sDefaultIfName.equals(ifname) ? null : ifname);
            info.resetBundle(b);
            int ret = NPMFastSwitch.getInstance(this.mContext).configFastSwitchInfoWithIntResult(info, service);
            return ret;
        }
        loge("[FastSwitch]: configFastSwitchInfoWithIntResult, INetworkPolicyService is not existed.");
        return 0;
    }

    public void startMonitor(int networkType, Bundle b) {
        String string;
        synchronized (sINOSListenerLock) {
            sPidUids.put(Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myUid()));
            sPidNetTypes.put(Integer.valueOf(Process.myPid()), Integer.valueOf(networkType));
            ArrayMap<Integer, String> arrayMap = sPidIfNames;
            Integer valueOf = Integer.valueOf(Process.myPid());
            if (b == null) {
                string = sDefaultIfName;
            } else {
                string = b.getString("interfacename", sDefaultIfName);
            }
            arrayMap.put(valueOf, string);
        }
        FastSwitchInfo info = new FastSwitchInfo(networkType, 3, b);
        configFastSwitchInfo(info);
    }

    public void pauseMonitor(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 4, b);
        configFastSwitchInfo(info);
    }

    public void resumeMonitor(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 5, b);
        configFastSwitchInfo(info);
    }

    public void stopMonitor(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 6, b);
        configFastSwitchInfo(info);
    }

    public int getMonitorState(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 7, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    public void setMonitorSensitivity(int networkType, int sensitivity, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 8, sensitivity, b);
        configFastSwitchInfo(info);
    }

    public int getMonitorSensitivity(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 9, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    public void setUidForMonitor(int networkType, int uid, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 10, uid, b);
        configFastSwitchInfo(info);
    }

    public void removeUidFromMonitor(int networkType, int uid, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 11, uid, b);
        configFastSwitchInfo(info);
    }

    public void removeAllUidsFromMonitor(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 12, b);
        configFastSwitchInfo(info);
    }

    public void setLinkInfoForMonitor(int networkType, String srcIp, String dstIp, int srcPort, int dstPort, int proto, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 13, srcIp, dstIp, srcPort, dstPort, proto, b);
        configFastSwitchInfo(info);
    }

    public void removeLinkInfoFromMonitor(int networkType, String srcIp, String dstIp, int srcPort, int dstPort, int proto, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 14, srcIp, dstIp, srcPort, dstPort, proto, b);
        configFastSwitchInfo(info);
    }

    public void removeAllLinkInfoFromMonitor(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 15, b);
        configFastSwitchInfo(info);
    }

    public int getLocalLinkQuality(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 16, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    public int getFullLinkQuality(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 17, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    public int getSignalStrength(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 18, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    public void setCfgParm(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 20, b);
        configFastSwitchInfo(info);
    }

    public int getCfgParm(int networkType, Bundle b) {
        FastSwitchInfo info = new FastSwitchInfo(networkType, 20, b);
        return configFastSwitchInfoWithIntResult(info);
    }

    private static String getMethodName(boolean moreDepth) {
        return null;
    }

    private static void logd(String message) {
        Log.d(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logi(String message) {
        Log.i(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(boolean moreDepth, String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(moreDepth) + ":" + message);
    }
}
