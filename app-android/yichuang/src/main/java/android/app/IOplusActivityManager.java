package android.app;

import android.app.ActivityManager;
import android.app.IApplicationThread;
import android.app.usage.UsageStats;
import android.content.Intent;
import android.content.pm.IPackageDataObserver;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SharedMemory;
import android.os.UserHandle;
import android.view.MotionEvent;
import com.oplus.app.IOplusAppStartController;
import com.oplus.app.IOplusGameSpaceController;
import com.oplus.app.IOplusHansListener;
import com.oplus.app.IOplusPermissionRecordController;
import com.oplus.app.IOplusProtectConnection;
import com.oplus.app.IProcessTerminateObserver;
import com.oplus.app.ITerminateObserver;
import com.oplus.compatmode.IOplusCompatModeSession;
import com.oplus.darkmode.OplusDarkModeData;
import com.oplus.eap.IOplusEapDataCallback;
import com.oplus.eventhub.sdk.aidl.IEventCallback;
import com.oplus.favorite.IOplusFavoriteQueryCallback;
import com.oplus.osense.complexscene.IComplexSceneObserver;
import com.oplus.util.OplusAccidentallyTouchData;
import com.oplus.util.OplusDisplayCompatData;
import com.oplus.util.OplusDisplayOptimizationData;
import com.oplus.util.OplusPackageFreezeData;
import com.oplus.util.OplusProcDependData;
import com.oplus.util.OplusReflectData;
import com.oplus.util.OplusResolveData;
import com.oplus.util.OplusSecureKeyboardData;
import com.oplus.util.OplusUXIconData;
import com.oplus.verifycode.IOplusVerifyCodeListener;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusActivityManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.IOplusActivityManager";

    void activeGc(int[] iArr) throws RemoteException;

    void addBackgroundRestrictedInfo(String str, List<String> list) throws RemoteException;

    void addFastAppThirdLogin(String str, String str2) throws RemoteException;

    void addFastAppWCPay(String str, String str2) throws RemoteException;

    void addMiniProgramShare(String str, String str2, String str3) throws RemoteException;

    void addOplusLoopLoadTime(long j, String str) throws RemoteException;

    boolean addOrRemoveOplusVerifyCodeListener(boolean z, IOplusVerifyCodeListener iOplusVerifyCodeListener) throws RemoteException;

    void addPreventIndulgeList(List<String> list) throws RemoteException;

    void addStageProtectInfo(String str, String str2, List<String> list, String str3, long j, IOplusProtectConnection iOplusProtectConnection) throws RemoteException;

    void anrViaTheiaEvent(int i, String str) throws RemoteException;

    void asyncReportDalvikMem(Bundle bundle, int i, long j, long j2, long j3) throws RemoteException;

    void asyncReportFrames(String str, int i) throws RemoteException;

    Bundle autoLayoutCall(Bundle bundle) throws RemoteException;

    void cleanPackageResources(String str, int i) throws RemoteException;

    boolean clearApplicationUserData(String str, boolean z, IPackageDataObserver iPackageDataObserver, int i) throws RemoteException;

    boolean clearFastStartConfig() throws RemoteException;

    void compactProcess(Bundle bundle, int i, int i2) throws RemoteException;

    boolean dumpProcPerfData(Bundle bundle) throws RemoteException;

    void enterFastFreezer(String str, int[] iArr, long j, String str2) throws RemoteException;

    boolean enterFastStart(List<String> list, int i, IBinder iBinder) throws RemoteException;

    void executeResPreload(String str, int i, int i2, String str2) throws RemoteException;

    void exitFastFreezer(String str, String str2) throws RemoteException;

    boolean exitFastStart(IBinder iBinder) throws RemoteException;

    void favoriteQueryRule(String str, IOplusFavoriteQueryCallback iOplusFavoriteQueryCallback) throws RemoteException;

    boolean finishFlexibleActivityOnTouchOutside(IBinder iBinder) throws RemoteException;

    void finishNotOrderReceiver(IBinder iBinder, int i, int i2, String str, Bundle bundle, boolean z) throws RemoteException;

    void forceStopPackageAndSaveActivity(String str, int i) throws RemoteException;

    void forceTrimAppMemory(int i) throws RemoteException;

    OplusAccidentallyTouchData getAccidentallyTouchData() throws RemoteException;

    List<OplusDarkModeData> getAllDarkModeData() throws RemoteException;

    List<ActivityManager.RecentTaskInfo> getAllVisibleTasksInfo(int i) throws RemoteException;

    IOplusCompatModeSession getCompatModeSession() throws RemoteException;

    Bundle getConfigInfo(String str, int i, int i2) throws RemoteException;

    SharedMemory getCpuLimitLatestLogs(String str) throws RemoteException;

    List<String> getCpuWorkingStats() throws RemoteException;

    int getCurrentUser() throws RemoteException;

    OplusDarkModeData getDarkModeData(String str) throws RemoteException;

    OplusDisplayCompatData getDisplayCompatData() throws RemoteException;

    OplusDisplayOptimizationData getDisplayOptimizationData() throws RemoteException;

    List<OplusPackageFreezeData> getDownloadingList(int i, boolean z) throws RemoteException;

    String getFastAppReplacePkg(String str) throws RemoteException;

    int getFontVariationAdaptionData(String str) throws RemoteException;

    List<String> getGlobalPkgWhiteList(int i) throws RemoteException;

    List<String> getGlobalProcessWhiteList() throws RemoteException;

    int getLoopCpuLoad() throws RemoteException;

    List<OplusPackageFreezeData> getPackageFreezeDataInfos(Bundle bundle) throws RemoteException;

    int getPayJoyFlag() throws RemoteException;

    List<String> getPkgPreloadFiles(String str) throws RemoteException;

    long getPreloadIOSize() throws RemoteException;

    Bundle getPreloadPkgList() throws RemoteException;

    boolean getPreloadStatus(String str, int i) throws RemoteException;

    List<String> getProcCmdline(int[] iArr) throws RemoteException;

    List<String> getProcCommonInfoList(int i) throws RemoteException;

    List<OplusProcDependData> getProcDependency(int i) throws RemoteException;

    List<OplusProcDependData> getProcDependencyByUserId(String str, int i) throws RemoteException;

    Debug.MemoryInfo[] getProcessMemoryInfo(int[] iArr) throws RemoteException;

    OplusReflectData getReflectData() throws RemoteException;

    Bundle getResPreloadInfo(int i, int i2) throws RemoteException;

    OplusResolveData getResolveData() throws RemoteException;

    List<ActivityManager.RunningAppProcessInfo> getRunningAppProcessInfos(Bundle bundle) throws RemoteException;

    List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException;

    int[] getRunningPidsByUid(int i) throws RemoteException;

    List<OplusPackageFreezeData> getRunningProcesses() throws RemoteException;

    List<ActivityManager.RunningServiceInfo> getRunningServices(int i) throws RemoteException;

    List<ActivityManager.RunningTaskInfo> getRunningTasks(int i) throws RemoteException;

    OplusSecureKeyboardData getSecureKeyboardData() throws RemoteException;

    List<String> getStageProtectList(int i) throws RemoteException;

    List<String> getStageProtectListAsUser(int i, int i2) throws RemoteException;

    List<String> getStageProtectListFromPkg(String str, int i) throws RemoteException;

    List<String> getStageProtectListFromPkgAsUser(String str, int i, int i2) throws RemoteException;

    Bundle getStartPermission(List<String> list) throws RemoteException;

    List<String> getTaskPkgList(int i) throws RemoteException;

    int[] getTerminateObservers() throws RemoteException;

    List<String> getTopLoadPidsInfos(int i) throws RemoteException;

    long getTotalCpuLoadPercent() throws RemoteException;

    String getTrafficBytesList(Bundle bundle, Bundle bundle2) throws RemoteException;

    String getTrafficPacketList(Bundle bundle, Bundle bundle2) throws RemoteException;

    OplusUXIconData getUXIconData() throws RemoteException;

    List<String> getUidCpuWorkingStats() throws RemoteException;

    void grantOplusPermissionByGroup(String str, String str2) throws RemoteException;

    void grantUriPermissionToUser(IApplicationThread iApplicationThread, String str, Uri uri, int i, int i2) throws RemoteException;

    void handleAppForNotification(String str, int i, int i2) throws RemoteException;

    void handleAppFromControlCenter(String str, int i) throws RemoteException;

    void hookAfterBindApplicationFinished(String str, int i, int i2, int i3, String str2) throws RemoteException;

    boolean inDownloading(int i, int i2, boolean z) throws RemoteException;

    boolean isFrozenByHans(String str, int i) throws RemoteException;

    boolean isNightMode() throws RemoteException;

    boolean isPermissionInterceptEnabled() throws RemoteException;

    void killPidForce(int i) throws RemoteException;

    void notifyAppKillReason(int i, int i2, int i3, int i4, String str) throws RemoteException;

    void notifyAthenaOnekeyClearRunning(int i) throws RemoteException;

    int notifyGameStatus(Bundle bundle) throws RemoteException;

    void notifyProcessTerminate(int[] iArr, String str) throws RemoteException;

    void notifyProcessTerminateFinish(IProcessTerminateObserver iProcessTerminateObserver) throws RemoteException;

    void notifyUiSwitched(String str, int i) throws RemoteException;

    void onBackPressedOnTheiaMonitor(long j) throws RemoteException;

    boolean putConfigInfo(String str, Bundle bundle, int i, int i2) throws RemoteException;

    boolean putFastStartConfig(String str) throws RemoteException;

    String queryProcessNameFromPid(int i) throws RemoteException;

    List<UsageStats> queryUsageStats(int i, long j, long j2) throws RemoteException;

    void registerAbConfigCallback(IEventCallback iEventCallback, String str) throws RemoteException;

    boolean registerComplexSceneObserver(Bundle bundle, IComplexSceneObserver iComplexSceneObserver) throws RemoteException;

    void registerEapDataCallback(IOplusEapDataCallback iOplusEapDataCallback) throws RemoteException;

    void registerErrorInfoCallback(IEventCallback iEventCallback) throws RemoteException;

    boolean registerHansListener(String str, IOplusHansListener iOplusHansListener) throws RemoteException;

    boolean registerTerminateObserver(IProcessTerminateObserver iProcessTerminateObserver) throws RemoteException;

    boolean registerTerminateStateObserver(ITerminateObserver iTerminateObserver) throws RemoteException;

    void removeFastAppThirdLogin(String str, String str2) throws RemoteException;

    void removeFastAppWCPay(String str, String str2) throws RemoteException;

    void removeMiniProgramShare(String str, String str2, String str3) throws RemoteException;

    void removeStageProtectInfo(String str, String str2) throws RemoteException;

    boolean removeTask(int i) throws RemoteException;

    void reportBindApplicationFinished(String str, int i, int i2) throws RemoteException;

    void reportSkippedFrames(long j, boolean z, boolean z2, long j2) throws RemoteException;

    void reportSkippedFramesActivityName(long j, boolean z, boolean z2, long j2, String str, String str2) throws RemoteException;

    void reportSkippedFramesProcName(long j, boolean z, boolean z2, long j2, String str) throws RemoteException;

    boolean requestDeviceFolded(int i, boolean z) throws RemoteException;

    void revokeOplusPermissionByGroup(String str, String str2) throws RemoteException;

    void sendFlingTransit(MotionEvent motionEvent, int i) throws RemoteException;

    void sendTheiaEvent(long j, Intent intent) throws RemoteException;

    boolean setAppFreeze(String str, Bundle bundle) throws RemoteException;

    void setAppStartMonitorController(IOplusAppStartController iOplusAppStartController) throws RemoteException;

    boolean setDynamicBlackList(List<String> list) throws RemoteException;

    void setGameSpaceController(IOplusGameSpaceController iOplusGameSpaceController) throws RemoteException;

    void setGlThreads(int i, int i2) throws RemoteException;

    void setHwuiTaskThreads(int i, int i2) throws RemoteException;

    boolean setPayJoyFlag(int i) throws RemoteException;

    void setPermissionInterceptEnable(boolean z) throws RemoteException;

    void setPermissionRecordController(IOplusPermissionRecordController iOplusPermissionRecordController) throws RemoteException;

    void setPreventIndulgeController(IOplusAppStartController iOplusAppStartController) throws RemoteException;

    void setSceneActionTransit(String str, String str2, int i) throws RemoteException;

    void startActivity(Intent intent) throws RemoteException;

    void startActivityAsUser(Intent intent, Bundle bundle, UserHandle userHandle) throws RemoteException;

    int startProcess(String str, int i) throws RemoteException;

    boolean startUserInBackground(int i) throws RemoteException;

    boolean switchUser(int i) throws RemoteException;

    void syncPermissionRecord() throws RemoteException;

    void trimSystemMemory(int i, boolean z) throws RemoteException;

    void unfreezeForKernel(int i, int i2, int i3, String str, int i4) throws RemoteException;

    void unfreezeForKernelTargetPid(int i, int i2, int i3, int i4, int i5, String str, int i6) throws RemoteException;

    void unregisterAbConfigCallback(IEventCallback iEventCallback) throws RemoteException;

    boolean unregisterComplexSceneObserver(Bundle bundle, IComplexSceneObserver iComplexSceneObserver) throws RemoteException;

    void unregisterEapDataCallback(IOplusEapDataCallback iOplusEapDataCallback) throws RemoteException;

    void unregisterErrorInfoCallback(IEventCallback iEventCallback) throws RemoteException;

    boolean unregisterHansListener(String str, IOplusHansListener iOplusHansListener) throws RemoteException;

    boolean unregisterTerminateObserver(IProcessTerminateObserver iProcessTerminateObserver) throws RemoteException;

    boolean unregisterTerminateStateObserver(ITerminateObserver iTerminateObserver) throws RemoteException;

    void updateANRDumpState(SharedMemory sharedMemory) throws RemoteException;

    boolean updateConfiguration(Configuration configuration) throws RemoteException;

    float updateCpuTracker(long j) throws RemoteException;

    void updatePermissionChoice(String str, String str2, int i) throws RemoteException;

    void updateUidCpuTracker() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusActivityManager {
        @Override // android.app.IOplusActivityManager
        public void unfreezeForKernel(int type, int callerPid, int targetUid, String rpcName, int code) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void unfreezeForKernelTargetPid(int type, int callerPid, int callerUid, int targetPid, int targetUid, String rpcName, int code) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setHwuiTaskThreads(int pid, int tid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setGlThreads(int glID, int tid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void onBackPressedOnTheiaMonitor(long pressNow) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void sendTheiaEvent(long category, Intent args) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void reportBindApplicationFinished(String pkgName, int userId, int pid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void hookAfterBindApplicationFinished(String pkgName, int userId, int pid, int uid, String processName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void favoriteQueryRule(String packageName, IOplusFavoriteQueryCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public OplusAccidentallyTouchData getAccidentallyTouchData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public OplusSecureKeyboardData getSecureKeyboardData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void updatePermissionChoice(String packageName, String permission, int choice) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setPermissionInterceptEnable(boolean enabled) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean isPermissionInterceptEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void grantOplusPermissionByGroup(String packageName, String permission) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void revokeOplusPermissionByGroup(String packageName, String permission) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void killPidForce(int pid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void handleAppForNotification(String pkgName, int uid, int otherInfo) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setGameSpaceController(IOplusGameSpaceController watcher) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getGlobalPkgWhiteList(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getGlobalProcessWhiteList() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void addStageProtectInfo(String callerPkg, String protectPkg, List<String> processList, String reason, long timeout, IOplusProtectConnection connection) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void removeStageProtectInfo(String protectPkg, String callerPkg) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public OplusDisplayOptimizationData getDisplayOptimizationData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getStageProtectListFromPkg(String pkg, int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getStageProtectListFromPkgAsUser(String pkg, int type, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void handleAppFromControlCenter(String pkgName, int uid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public OplusDisplayCompatData getDisplayCompatData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void addMiniProgramShare(String shareAppPkgName, String miniProgramPkgName, String miniProgramSignature) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void removeMiniProgramShare(String shareAppPkgName, String miniProgramPkgName, String miniProgramSignature) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public OplusResolveData getResolveData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public OplusReflectData getReflectData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void addFastAppWCPay(String originAppCpn, String fastAppCpn) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void removeFastAppWCPay(String originAppCpn, String fastAppCpn) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusPackageFreezeData> getRunningProcesses() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void setAppStartMonitorController(IOplusAppStartController watcher) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void addFastAppThirdLogin(String callerPkg, String replacePkg) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void removeFastAppThirdLogin(String callerPkg, String replacePkg) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void addBackgroundRestrictedInfo(String callerPkg, List<String> targetPkgList) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setPreventIndulgeController(IOplusAppStartController controller) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void addPreventIndulgeList(List<String> pkgNames) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean putConfigInfo(String configName, Bundle bundle, int flag, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public Bundle getConfigInfo(String configName, int flag, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public float updateCpuTracker(long lastUpdateTime) throws RemoteException {
            return 0.0f;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getCpuWorkingStats() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void forceTrimAppMemory(int level) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setPermissionRecordController(IOplusPermissionRecordController watcher) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public OplusDarkModeData getDarkModeData(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusDarkModeData> getAllDarkModeData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public boolean isNightMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean dumpProcPerfData(Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getProcCommonInfoList(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusProcDependData> getProcDependency(int pid) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusProcDependData> getProcDependencyByUserId(String packageName, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getTaskPkgList(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void syncPermissionRecord() throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void updateUidCpuTracker() throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getUidCpuWorkingStats() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public long getTotalCpuLoadPercent() throws RemoteException {
            return 0L;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getTopLoadPidsInfos(int num) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public SharedMemory getCpuLimitLatestLogs(String pkgName) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getProcCmdline(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void activeGc(int[] pids) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void finishNotOrderReceiver(IBinder who, int hasCode, int resultCode, String resultData, Bundle resultExtras, boolean resultAbort) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void reportSkippedFrames(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void reportSkippedFramesProcName(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames, String pckName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void reportSkippedFramesActivityName(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames, String pckName, String activityName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public String queryProcessNameFromPid(int pid) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void notifyAppKillReason(int pid, int uid, int reason, int subReason, String msg) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public int getFontVariationAdaptionData(String packagename) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public boolean registerHansListener(String callerPkg, IOplusHansListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean unregisterHansListener(String callerPkg, IOplusHansListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean setAppFreeze(String callerPkg, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void notifyAthenaOnekeyClearRunning(int state) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void executeResPreload(String pkgName, int userId, int preloadType, String preloadReason) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public Bundle getResPreloadInfo(int days, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public long getPreloadIOSize() throws RemoteException {
            return 0L;
        }

        @Override // android.app.IOplusActivityManager
        public boolean getPreloadStatus(String pkgName, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public Bundle getPreloadPkgList() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getPkgPreloadFiles(String pkgName) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void enterFastFreezer(String callerPkg, int[] uids, long timeout, String reason) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void exitFastFreezer(String callerPkg, String reason) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean isFrozenByHans(String packageName, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public String getTrafficBytesList(Bundle uids, Bundle outBundle) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public String getTrafficPacketList(Bundle uids, Bundle outBundle) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void registerEapDataCallback(IOplusEapDataCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void unregisterEapDataCallback(IOplusEapDataCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void updateANRDumpState(SharedMemory sharedMemory) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void registerAbConfigCallback(IEventCallback callback, String packageName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void unregisterAbConfigCallback(IEventCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void registerErrorInfoCallback(IEventCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void unregisterErrorInfoCallback(IEventCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public List<ActivityManager.RecentTaskInfo> getAllVisibleTasksInfo(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void anrViaTheiaEvent(int pid, String reason) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getStageProtectList(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<String> getStageProtectListAsUser(int type, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public OplusUXIconData getUXIconData() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void compactProcess(Bundle pids, int compactionFlags, int advice) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean inDownloading(int uid, int thresholdSpeed, boolean rough) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusPackageFreezeData> getDownloadingList(int thresholdSpeed, boolean rough) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<UsageStats> queryUsageStats(int intervalType, long beginTime, long endTime) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcessInfos(Bundle pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<OplusPackageFreezeData> getPackageFreezeDataInfos(Bundle pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void notifyUiSwitched(String uiInfo, int status) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean addOrRemoveOplusVerifyCodeListener(boolean add, IOplusVerifyCodeListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void cleanPackageResources(String packageName, int uid) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void forceStopPackageAndSaveActivity(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public int[] getRunningPidsByUid(int uid) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void asyncReportFrames(String pkgName, int skippedFrames) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean requestDeviceFolded(int folded, boolean enableSecDisplay) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void sendFlingTransit(MotionEvent ev, int duration) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void setSceneActionTransit(String scene, String action, int timeout) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public IOplusCompatModeSession getCompatModeSession() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public boolean registerTerminateObserver(IProcessTerminateObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean unregisterTerminateObserver(IProcessTerminateObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public int[] getTerminateObservers() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void notifyProcessTerminate(int[] pids, String reason) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void notifyProcessTerminateFinish(IProcessTerminateObserver observer) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean registerTerminateStateObserver(ITerminateObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean unregisterTerminateStateObserver(ITerminateObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void asyncReportDalvikMem(Bundle bundle, int pid, long dalvikMax, long dalvikUsed, long uptime) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean registerComplexSceneObserver(Bundle bundle, IComplexSceneObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean unregisterComplexSceneObserver(Bundle bundle, IComplexSceneObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public String getFastAppReplacePkg(String callerPkg) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public int getLoopCpuLoad() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public void addOplusLoopLoadTime(long timeEnd, String msg) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public Bundle autoLayoutCall(Bundle inBundle) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public void grantUriPermissionToUser(IApplicationThread caller, String targetPkg, Uri uri, int modeFlags, int userId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void trimSystemMemory(int level, boolean needGc) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public boolean finishFlexibleActivityOnTouchOutside(IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public int notifyGameStatus(Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public boolean setPayJoyFlag(int payjoyFlag) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public int getPayJoyFlag() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public boolean removeTask(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public List<ActivityManager.RunningTaskInfo> getRunningTasks(int maxValue) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public int getCurrentUser() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public boolean updateConfiguration(Configuration configuration) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public boolean switchUser(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public List<ActivityManager.RunningServiceInfo> getRunningServices(int maxNum) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityManager
        public boolean startUserInBackground(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public void startActivity(Intent intent) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public void startActivityAsUser(Intent intent, Bundle options, UserHandle userHandle) throws RemoteException {
        }

        @Override // android.app.IOplusActivityManager
        public int startProcess(String packageName, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityManager
        public boolean putFastStartConfig(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean clearFastStartConfig() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean enterFastStart(List<String> pkgList, int duration, IBinder binder) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean setDynamicBlackList(List<String> blackList) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public boolean exitFastStart(IBinder binder) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityManager
        public Bundle getStartPermission(List<String> packageList) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusActivityManager {
        static final int TRANSACTION_activeGc = 63;
        static final int TRANSACTION_addBackgroundRestrictedInfo = 39;
        static final int TRANSACTION_addFastAppThirdLogin = 37;
        static final int TRANSACTION_addFastAppWCPay = 33;
        static final int TRANSACTION_addMiniProgramShare = 29;
        static final int TRANSACTION_addOplusLoopLoadTime = 126;
        static final int TRANSACTION_addOrRemoveOplusVerifyCodeListener = 105;
        static final int TRANSACTION_addPreventIndulgeList = 41;
        static final int TRANSACTION_addStageProtectInfo = 22;
        static final int TRANSACTION_anrViaTheiaEvent = 94;
        static final int TRANSACTION_asyncReportDalvikMem = 121;
        static final int TRANSACTION_asyncReportFrames = 109;
        static final int TRANSACTION_autoLayoutCall = 127;
        static final int TRANSACTION_cleanPackageResources = 106;
        static final int TRANSACTION_clearApplicationUserData = 136;
        static final int TRANSACTION_clearFastStartConfig = 148;
        static final int TRANSACTION_compactProcess = 98;
        static final int TRANSACTION_dumpProcPerfData = 51;
        static final int TRANSACTION_enterFastFreezer = 81;
        static final int TRANSACTION_enterFastStart = 149;
        static final int TRANSACTION_executeResPreload = 75;
        static final int TRANSACTION_exitFastFreezer = 82;
        static final int TRANSACTION_exitFastStart = 151;
        static final int TRANSACTION_favoriteQueryRule = 9;
        static final int TRANSACTION_finishFlexibleActivityOnTouchOutside = 130;
        static final int TRANSACTION_finishNotOrderReceiver = 64;
        static final int TRANSACTION_forceStopPackageAndSaveActivity = 107;
        static final int TRANSACTION_forceTrimAppMemory = 46;
        static final int TRANSACTION_getAccidentallyTouchData = 10;
        static final int TRANSACTION_getAllDarkModeData = 49;
        static final int TRANSACTION_getAllVisibleTasksInfo = 93;
        static final int TRANSACTION_getCompatModeSession = 113;
        static final int TRANSACTION_getConfigInfo = 43;
        static final int TRANSACTION_getCpuLimitLatestLogs = 61;
        static final int TRANSACTION_getCpuWorkingStats = 45;
        static final int TRANSACTION_getCurrentUser = 137;
        static final int TRANSACTION_getDarkModeData = 48;
        static final int TRANSACTION_getDisplayCompatData = 28;
        static final int TRANSACTION_getDisplayOptimizationData = 24;
        static final int TRANSACTION_getDownloadingList = 100;
        static final int TRANSACTION_getFastAppReplacePkg = 124;
        static final int TRANSACTION_getFontVariationAdaptionData = 70;
        static final int TRANSACTION_getGlobalPkgWhiteList = 20;
        static final int TRANSACTION_getGlobalProcessWhiteList = 21;
        static final int TRANSACTION_getLoopCpuLoad = 125;
        static final int TRANSACTION_getPackageFreezeDataInfos = 103;
        static final int TRANSACTION_getPayJoyFlag = 133;
        static final int TRANSACTION_getPkgPreloadFiles = 80;
        static final int TRANSACTION_getPreloadIOSize = 77;
        static final int TRANSACTION_getPreloadPkgList = 79;
        static final int TRANSACTION_getPreloadStatus = 78;
        static final int TRANSACTION_getProcCmdline = 62;
        static final int TRANSACTION_getProcCommonInfoList = 52;
        static final int TRANSACTION_getProcDependency = 53;
        static final int TRANSACTION_getProcDependencyByUserId = 54;
        static final int TRANSACTION_getProcessMemoryInfo = 139;
        static final int TRANSACTION_getReflectData = 32;
        static final int TRANSACTION_getResPreloadInfo = 76;
        static final int TRANSACTION_getResolveData = 31;
        static final int TRANSACTION_getRunningAppProcessInfos = 102;
        static final int TRANSACTION_getRunningAppProcesses = 140;
        static final int TRANSACTION_getRunningPidsByUid = 108;
        static final int TRANSACTION_getRunningProcesses = 35;
        static final int TRANSACTION_getRunningServices = 142;
        static final int TRANSACTION_getRunningTasks = 135;
        static final int TRANSACTION_getSecureKeyboardData = 11;
        static final int TRANSACTION_getStageProtectList = 95;
        static final int TRANSACTION_getStageProtectListAsUser = 96;
        static final int TRANSACTION_getStageProtectListFromPkg = 25;
        static final int TRANSACTION_getStageProtectListFromPkgAsUser = 26;
        static final int TRANSACTION_getStartPermission = 152;
        static final int TRANSACTION_getTaskPkgList = 55;
        static final int TRANSACTION_getTerminateObservers = 116;
        static final int TRANSACTION_getTopLoadPidsInfos = 60;
        static final int TRANSACTION_getTotalCpuLoadPercent = 59;
        static final int TRANSACTION_getTrafficBytesList = 84;
        static final int TRANSACTION_getTrafficPacketList = 85;
        static final int TRANSACTION_getUXIconData = 97;
        static final int TRANSACTION_getUidCpuWorkingStats = 58;
        static final int TRANSACTION_grantOplusPermissionByGroup = 15;
        static final int TRANSACTION_grantUriPermissionToUser = 128;
        static final int TRANSACTION_handleAppForNotification = 18;
        static final int TRANSACTION_handleAppFromControlCenter = 27;
        static final int TRANSACTION_hookAfterBindApplicationFinished = 8;
        static final int TRANSACTION_inDownloading = 99;
        static final int TRANSACTION_isFrozenByHans = 83;
        static final int TRANSACTION_isNightMode = 50;
        static final int TRANSACTION_isPermissionInterceptEnabled = 14;
        static final int TRANSACTION_killPidForce = 17;
        static final int TRANSACTION_notifyAppKillReason = 69;
        static final int TRANSACTION_notifyAthenaOnekeyClearRunning = 74;
        static final int TRANSACTION_notifyGameStatus = 131;
        static final int TRANSACTION_notifyProcessTerminate = 117;
        static final int TRANSACTION_notifyProcessTerminateFinish = 118;
        static final int TRANSACTION_notifyUiSwitched = 104;
        static final int TRANSACTION_onBackPressedOnTheiaMonitor = 5;
        static final int TRANSACTION_putConfigInfo = 42;
        static final int TRANSACTION_putFastStartConfig = 147;
        static final int TRANSACTION_queryProcessNameFromPid = 68;
        static final int TRANSACTION_queryUsageStats = 101;
        static final int TRANSACTION_registerAbConfigCallback = 89;
        static final int TRANSACTION_registerComplexSceneObserver = 122;
        static final int TRANSACTION_registerEapDataCallback = 86;
        static final int TRANSACTION_registerErrorInfoCallback = 91;
        static final int TRANSACTION_registerHansListener = 71;
        static final int TRANSACTION_registerTerminateObserver = 114;
        static final int TRANSACTION_registerTerminateStateObserver = 119;
        static final int TRANSACTION_removeFastAppThirdLogin = 38;
        static final int TRANSACTION_removeFastAppWCPay = 34;
        static final int TRANSACTION_removeMiniProgramShare = 30;
        static final int TRANSACTION_removeStageProtectInfo = 23;
        static final int TRANSACTION_removeTask = 134;
        static final int TRANSACTION_reportBindApplicationFinished = 7;
        static final int TRANSACTION_reportSkippedFrames = 65;
        static final int TRANSACTION_reportSkippedFramesActivityName = 67;
        static final int TRANSACTION_reportSkippedFramesProcName = 66;
        static final int TRANSACTION_requestDeviceFolded = 110;
        static final int TRANSACTION_revokeOplusPermissionByGroup = 16;
        static final int TRANSACTION_sendFlingTransit = 111;
        static final int TRANSACTION_sendTheiaEvent = 6;
        static final int TRANSACTION_setAppFreeze = 73;
        static final int TRANSACTION_setAppStartMonitorController = 36;
        static final int TRANSACTION_setDynamicBlackList = 150;
        static final int TRANSACTION_setGameSpaceController = 19;
        static final int TRANSACTION_setGlThreads = 4;
        static final int TRANSACTION_setHwuiTaskThreads = 3;
        static final int TRANSACTION_setPayJoyFlag = 132;
        static final int TRANSACTION_setPermissionInterceptEnable = 13;
        static final int TRANSACTION_setPermissionRecordController = 47;
        static final int TRANSACTION_setPreventIndulgeController = 40;
        static final int TRANSACTION_setSceneActionTransit = 112;
        static final int TRANSACTION_startActivity = 144;
        static final int TRANSACTION_startActivityAsUser = 145;
        static final int TRANSACTION_startProcess = 146;
        static final int TRANSACTION_startUserInBackground = 143;
        static final int TRANSACTION_switchUser = 141;
        static final int TRANSACTION_syncPermissionRecord = 56;
        static final int TRANSACTION_trimSystemMemory = 129;
        static final int TRANSACTION_unfreezeForKernel = 1;
        static final int TRANSACTION_unfreezeForKernelTargetPid = 2;
        static final int TRANSACTION_unregisterAbConfigCallback = 90;
        static final int TRANSACTION_unregisterComplexSceneObserver = 123;
        static final int TRANSACTION_unregisterEapDataCallback = 87;
        static final int TRANSACTION_unregisterErrorInfoCallback = 92;
        static final int TRANSACTION_unregisterHansListener = 72;
        static final int TRANSACTION_unregisterTerminateObserver = 115;
        static final int TRANSACTION_unregisterTerminateStateObserver = 120;
        static final int TRANSACTION_updateANRDumpState = 88;
        static final int TRANSACTION_updateConfiguration = 138;
        static final int TRANSACTION_updateCpuTracker = 44;
        static final int TRANSACTION_updatePermissionChoice = 12;
        static final int TRANSACTION_updateUidCpuTracker = 57;

        public Stub() {
            attachInterface(this, IOplusActivityManager.DESCRIPTOR);
        }

        public static IOplusActivityManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusActivityManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusActivityManager)) {
                return (IOplusActivityManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "unfreezeForKernel";
                case 2:
                    return "unfreezeForKernelTargetPid";
                case 3:
                    return "setHwuiTaskThreads";
                case 4:
                    return "setGlThreads";
                case 5:
                    return "onBackPressedOnTheiaMonitor";
                case 6:
                    return "sendTheiaEvent";
                case 7:
                    return "reportBindApplicationFinished";
                case 8:
                    return "hookAfterBindApplicationFinished";
                case 9:
                    return "favoriteQueryRule";
                case 10:
                    return "getAccidentallyTouchData";
                case 11:
                    return "getSecureKeyboardData";
                case 12:
                    return "updatePermissionChoice";
                case 13:
                    return "setPermissionInterceptEnable";
                case 14:
                    return "isPermissionInterceptEnabled";
                case 15:
                    return "grantOplusPermissionByGroup";
                case 16:
                    return "revokeOplusPermissionByGroup";
                case 17:
                    return "killPidForce";
                case 18:
                    return "handleAppForNotification";
                case 19:
                    return "setGameSpaceController";
                case 20:
                    return "getGlobalPkgWhiteList";
                case 21:
                    return "getGlobalProcessWhiteList";
                case 22:
                    return "addStageProtectInfo";
                case 23:
                    return "removeStageProtectInfo";
                case 24:
                    return "getDisplayOptimizationData";
                case 25:
                    return "getStageProtectListFromPkg";
                case 26:
                    return "getStageProtectListFromPkgAsUser";
                case 27:
                    return "handleAppFromControlCenter";
                case 28:
                    return "getDisplayCompatData";
                case 29:
                    return "addMiniProgramShare";
                case 30:
                    return "removeMiniProgramShare";
                case 31:
                    return "getResolveData";
                case 32:
                    return "getReflectData";
                case 33:
                    return "addFastAppWCPay";
                case 34:
                    return "removeFastAppWCPay";
                case 35:
                    return "getRunningProcesses";
                case 36:
                    return "setAppStartMonitorController";
                case 37:
                    return "addFastAppThirdLogin";
                case 38:
                    return "removeFastAppThirdLogin";
                case 39:
                    return "addBackgroundRestrictedInfo";
                case 40:
                    return "setPreventIndulgeController";
                case 41:
                    return "addPreventIndulgeList";
                case 42:
                    return "putConfigInfo";
                case 43:
                    return "getConfigInfo";
                case 44:
                    return "updateCpuTracker";
                case 45:
                    return "getCpuWorkingStats";
                case 46:
                    return "forceTrimAppMemory";
                case 47:
                    return "setPermissionRecordController";
                case 48:
                    return "getDarkModeData";
                case 49:
                    return "getAllDarkModeData";
                case 50:
                    return "isNightMode";
                case 51:
                    return "dumpProcPerfData";
                case 52:
                    return "getProcCommonInfoList";
                case 53:
                    return "getProcDependency";
                case 54:
                    return "getProcDependencyByUserId";
                case 55:
                    return "getTaskPkgList";
                case 56:
                    return "syncPermissionRecord";
                case 57:
                    return "updateUidCpuTracker";
                case 58:
                    return "getUidCpuWorkingStats";
                case 59:
                    return "getTotalCpuLoadPercent";
                case 60:
                    return "getTopLoadPidsInfos";
                case 61:
                    return "getCpuLimitLatestLogs";
                case 62:
                    return "getProcCmdline";
                case 63:
                    return "activeGc";
                case 64:
                    return "finishNotOrderReceiver";
                case 65:
                    return "reportSkippedFrames";
                case 66:
                    return "reportSkippedFramesProcName";
                case 67:
                    return "reportSkippedFramesActivityName";
                case 68:
                    return "queryProcessNameFromPid";
                case 69:
                    return "notifyAppKillReason";
                case 70:
                    return "getFontVariationAdaptionData";
                case 71:
                    return "registerHansListener";
                case 72:
                    return "unregisterHansListener";
                case 73:
                    return "setAppFreeze";
                case 74:
                    return "notifyAthenaOnekeyClearRunning";
                case 75:
                    return "executeResPreload";
                case 76:
                    return "getResPreloadInfo";
                case 77:
                    return "getPreloadIOSize";
                case 78:
                    return "getPreloadStatus";
                case 79:
                    return "getPreloadPkgList";
                case 80:
                    return "getPkgPreloadFiles";
                case 81:
                    return "enterFastFreezer";
                case 82:
                    return "exitFastFreezer";
                case 83:
                    return "isFrozenByHans";
                case 84:
                    return "getTrafficBytesList";
                case 85:
                    return "getTrafficPacketList";
                case 86:
                    return "registerEapDataCallback";
                case 87:
                    return "unregisterEapDataCallback";
                case 88:
                    return "updateANRDumpState";
                case 89:
                    return "registerAbConfigCallback";
                case 90:
                    return "unregisterAbConfigCallback";
                case 91:
                    return "registerErrorInfoCallback";
                case 92:
                    return "unregisterErrorInfoCallback";
                case 93:
                    return "getAllVisibleTasksInfo";
                case 94:
                    return "anrViaTheiaEvent";
                case 95:
                    return "getStageProtectList";
                case 96:
                    return "getStageProtectListAsUser";
                case 97:
                    return "getUXIconData";
                case 98:
                    return "compactProcess";
                case 99:
                    return "inDownloading";
                case 100:
                    return "getDownloadingList";
                case 101:
                    return "queryUsageStats";
                case 102:
                    return "getRunningAppProcessInfos";
                case 103:
                    return "getPackageFreezeDataInfos";
                case 104:
                    return "notifyUiSwitched";
                case 105:
                    return "addOrRemoveOplusVerifyCodeListener";
                case 106:
                    return "cleanPackageResources";
                case 107:
                    return "forceStopPackageAndSaveActivity";
                case 108:
                    return "getRunningPidsByUid";
                case 109:
                    return "asyncReportFrames";
                case 110:
                    return "requestDeviceFolded";
                case 111:
                    return "sendFlingTransit";
                case 112:
                    return "setSceneActionTransit";
                case 113:
                    return "getCompatModeSession";
                case 114:
                    return "registerTerminateObserver";
                case 115:
                    return "unregisterTerminateObserver";
                case 116:
                    return "getTerminateObservers";
                case 117:
                    return "notifyProcessTerminate";
                case 118:
                    return "notifyProcessTerminateFinish";
                case 119:
                    return "registerTerminateStateObserver";
                case 120:
                    return "unregisterTerminateStateObserver";
                case 121:
                    return "asyncReportDalvikMem";
                case 122:
                    return "registerComplexSceneObserver";
                case 123:
                    return "unregisterComplexSceneObserver";
                case 124:
                    return "getFastAppReplacePkg";
                case 125:
                    return "getLoopCpuLoad";
                case 126:
                    return "addOplusLoopLoadTime";
                case 127:
                    return "autoLayoutCall";
                case 128:
                    return "grantUriPermissionToUser";
                case 129:
                    return "trimSystemMemory";
                case 130:
                    return "finishFlexibleActivityOnTouchOutside";
                case 131:
                    return "notifyGameStatus";
                case 132:
                    return "setPayJoyFlag";
                case 133:
                    return "getPayJoyFlag";
                case 134:
                    return "removeTask";
                case 135:
                    return "getRunningTasks";
                case 136:
                    return "clearApplicationUserData";
                case 137:
                    return "getCurrentUser";
                case 138:
                    return "updateConfiguration";
                case 139:
                    return "getProcessMemoryInfo";
                case 140:
                    return "getRunningAppProcesses";
                case 141:
                    return "switchUser";
                case 142:
                    return "getRunningServices";
                case 143:
                    return "startUserInBackground";
                case 144:
                    return "startActivity";
                case 145:
                    return "startActivityAsUser";
                case 146:
                    return "startProcess";
                case 147:
                    return "putFastStartConfig";
                case 148:
                    return "clearFastStartConfig";
                case 149:
                    return "enterFastStart";
                case 150:
                    return "setDynamicBlackList";
                case 151:
                    return "exitFastStart";
                case 152:
                    return "getStartPermission";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusActivityManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusActivityManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    String _arg3 = data.readString();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    unfreezeForKernel(_arg0, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    int _arg42 = data.readInt();
                    String _arg5 = data.readString();
                    int _arg6 = data.readInt();
                    data.enforceNoDataAvail();
                    unfreezeForKernelTargetPid(_arg02, _arg12, _arg22, _arg32, _arg42, _arg5, _arg6);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    setHwuiTaskThreads(_arg03, _arg13);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    setGlThreads(_arg04, _arg14);
                    return true;
                case 5:
                    long _arg05 = data.readLong();
                    data.enforceNoDataAvail();
                    onBackPressedOnTheiaMonitor(_arg05);
                    return true;
                case 6:
                    long _arg06 = data.readLong();
                    Intent _arg15 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    sendTheiaEvent(_arg06, _arg15);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    int _arg16 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    reportBindApplicationFinished(_arg07, _arg16, _arg23);
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    int _arg17 = data.readInt();
                    int _arg24 = data.readInt();
                    int _arg33 = data.readInt();
                    String _arg43 = data.readString();
                    data.enforceNoDataAvail();
                    hookAfterBindApplicationFinished(_arg08, _arg17, _arg24, _arg33, _arg43);
                    return true;
                case 9:
                    String _arg09 = data.readString();
                    IOplusFavoriteQueryCallback _arg18 = IOplusFavoriteQueryCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    favoriteQueryRule(_arg09, _arg18);
                    return true;
                case 10:
                    OplusAccidentallyTouchData _result = getAccidentallyTouchData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 11:
                    OplusSecureKeyboardData _result2 = getSecureKeyboardData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 12:
                    String _arg010 = data.readString();
                    String _arg19 = data.readString();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    updatePermissionChoice(_arg010, _arg19, _arg25);
                    reply.writeNoException();
                    return true;
                case 13:
                    boolean _arg011 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPermissionInterceptEnable(_arg011);
                    reply.writeNoException();
                    return true;
                case 14:
                    boolean _result3 = isPermissionInterceptEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 15:
                    String _arg012 = data.readString();
                    String _arg110 = data.readString();
                    data.enforceNoDataAvail();
                    grantOplusPermissionByGroup(_arg012, _arg110);
                    reply.writeNoException();
                    return true;
                case 16:
                    String _arg013 = data.readString();
                    String _arg111 = data.readString();
                    data.enforceNoDataAvail();
                    revokeOplusPermissionByGroup(_arg013, _arg111);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    killPidForce(_arg014);
                    reply.writeNoException();
                    return true;
                case 18:
                    String _arg015 = data.readString();
                    int _arg112 = data.readInt();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    handleAppForNotification(_arg015, _arg112, _arg26);
                    reply.writeNoException();
                    return true;
                case 19:
                    IOplusGameSpaceController _arg016 = IOplusGameSpaceController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setGameSpaceController(_arg016);
                    reply.writeNoException();
                    return true;
                case 20:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result4 = getGlobalPkgWhiteList(_arg017);
                    reply.writeNoException();
                    reply.writeStringList(_result4);
                    return true;
                case 21:
                    List<String> _result5 = getGlobalProcessWhiteList();
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                case 22:
                    String _arg018 = data.readString();
                    String _arg113 = data.readString();
                    List<String> _arg27 = data.createStringArrayList();
                    String _arg34 = data.readString();
                    long _arg44 = data.readLong();
                    IOplusProtectConnection _arg52 = IOplusProtectConnection.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addStageProtectInfo(_arg018, _arg113, _arg27, _arg34, _arg44, _arg52);
                    reply.writeNoException();
                    return true;
                case 23:
                    String _arg019 = data.readString();
                    String _arg114 = data.readString();
                    data.enforceNoDataAvail();
                    removeStageProtectInfo(_arg019, _arg114);
                    reply.writeNoException();
                    return true;
                case 24:
                    OplusDisplayOptimizationData _result6 = getDisplayOptimizationData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 25:
                    String _arg020 = data.readString();
                    int _arg115 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result7 = getStageProtectListFromPkg(_arg020, _arg115);
                    reply.writeNoException();
                    reply.writeStringList(_result7);
                    return true;
                case 26:
                    String _arg021 = data.readString();
                    int _arg116 = data.readInt();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result8 = getStageProtectListFromPkgAsUser(_arg021, _arg116, _arg28);
                    reply.writeNoException();
                    reply.writeStringList(_result8);
                    return true;
                case 27:
                    String _arg022 = data.readString();
                    int _arg117 = data.readInt();
                    data.enforceNoDataAvail();
                    handleAppFromControlCenter(_arg022, _arg117);
                    reply.writeNoException();
                    return true;
                case 28:
                    OplusDisplayCompatData _result9 = getDisplayCompatData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 29:
                    String _arg023 = data.readString();
                    String _arg118 = data.readString();
                    String _arg29 = data.readString();
                    data.enforceNoDataAvail();
                    addMiniProgramShare(_arg023, _arg118, _arg29);
                    reply.writeNoException();
                    return true;
                case 30:
                    String _arg024 = data.readString();
                    String _arg119 = data.readString();
                    String _arg210 = data.readString();
                    data.enforceNoDataAvail();
                    removeMiniProgramShare(_arg024, _arg119, _arg210);
                    reply.writeNoException();
                    return true;
                case 31:
                    OplusResolveData _result10 = getResolveData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 32:
                    OplusReflectData _result11 = getReflectData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 33:
                    String _arg025 = data.readString();
                    String _arg120 = data.readString();
                    data.enforceNoDataAvail();
                    addFastAppWCPay(_arg025, _arg120);
                    reply.writeNoException();
                    return true;
                case 34:
                    String _arg026 = data.readString();
                    String _arg121 = data.readString();
                    data.enforceNoDataAvail();
                    removeFastAppWCPay(_arg026, _arg121);
                    reply.writeNoException();
                    return true;
                case 35:
                    List<OplusPackageFreezeData> _result12 = getRunningProcesses();
                    reply.writeNoException();
                    reply.writeTypedList(_result12, 1);
                    return true;
                case 36:
                    IOplusAppStartController _arg027 = IOplusAppStartController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setAppStartMonitorController(_arg027);
                    reply.writeNoException();
                    return true;
                case 37:
                    String _arg028 = data.readString();
                    String _arg122 = data.readString();
                    data.enforceNoDataAvail();
                    addFastAppThirdLogin(_arg028, _arg122);
                    reply.writeNoException();
                    return true;
                case 38:
                    String _arg029 = data.readString();
                    String _arg123 = data.readString();
                    data.enforceNoDataAvail();
                    removeFastAppThirdLogin(_arg029, _arg123);
                    reply.writeNoException();
                    return true;
                case 39:
                    String _arg030 = data.readString();
                    List<String> _arg124 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    addBackgroundRestrictedInfo(_arg030, _arg124);
                    reply.writeNoException();
                    return true;
                case 40:
                    IOplusAppStartController _arg031 = IOplusAppStartController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setPreventIndulgeController(_arg031);
                    reply.writeNoException();
                    return true;
                case 41:
                    List<String> _arg032 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    addPreventIndulgeList(_arg032);
                    reply.writeNoException();
                    return true;
                case 42:
                    String _arg033 = data.readString();
                    Bundle _arg125 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg211 = data.readInt();
                    int _arg35 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result13 = putConfigInfo(_arg033, _arg125, _arg211, _arg35);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 43:
                    String _arg034 = data.readString();
                    int _arg126 = data.readInt();
                    int _arg212 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result14 = getConfigInfo(_arg034, _arg126, _arg212);
                    reply.writeNoException();
                    reply.writeTypedObject(_result14, 1);
                    return true;
                case 44:
                    long _arg035 = data.readLong();
                    data.enforceNoDataAvail();
                    float _result15 = updateCpuTracker(_arg035);
                    reply.writeNoException();
                    reply.writeFloat(_result15);
                    return true;
                case 45:
                    List<String> _result16 = getCpuWorkingStats();
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                case 46:
                    int _arg036 = data.readInt();
                    data.enforceNoDataAvail();
                    forceTrimAppMemory(_arg036);
                    reply.writeNoException();
                    return true;
                case 47:
                    IOplusPermissionRecordController _arg037 = IOplusPermissionRecordController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setPermissionRecordController(_arg037);
                    reply.writeNoException();
                    return true;
                case 48:
                    String _arg038 = data.readString();
                    data.enforceNoDataAvail();
                    OplusDarkModeData _result17 = getDarkModeData(_arg038);
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 49:
                    List<OplusDarkModeData> _result18 = getAllDarkModeData();
                    reply.writeNoException();
                    reply.writeTypedList(_result18, 1);
                    return true;
                case 50:
                    boolean _result19 = isNightMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 51:
                    Bundle _arg039 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result20 = dumpProcPerfData(_arg039);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 52:
                    int _arg040 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result21 = getProcCommonInfoList(_arg040);
                    reply.writeNoException();
                    reply.writeStringList(_result21);
                    return true;
                case 53:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    List<OplusProcDependData> _result22 = getProcDependency(_arg041);
                    reply.writeNoException();
                    reply.writeTypedList(_result22, 1);
                    return true;
                case 54:
                    String _arg042 = data.readString();
                    int _arg127 = data.readInt();
                    data.enforceNoDataAvail();
                    List<OplusProcDependData> _result23 = getProcDependencyByUserId(_arg042, _arg127);
                    reply.writeNoException();
                    reply.writeTypedList(_result23, 1);
                    return true;
                case 55:
                    int _arg043 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result24 = getTaskPkgList(_arg043);
                    reply.writeNoException();
                    reply.writeStringList(_result24);
                    return true;
                case 56:
                    syncPermissionRecord();
                    reply.writeNoException();
                    return true;
                case 57:
                    updateUidCpuTracker();
                    reply.writeNoException();
                    return true;
                case 58:
                    List<String> _result25 = getUidCpuWorkingStats();
                    reply.writeNoException();
                    reply.writeStringList(_result25);
                    return true;
                case 59:
                    long _result26 = getTotalCpuLoadPercent();
                    reply.writeNoException();
                    reply.writeLong(_result26);
                    return true;
                case 60:
                    int _arg044 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result27 = getTopLoadPidsInfos(_arg044);
                    reply.writeNoException();
                    reply.writeStringList(_result27);
                    return true;
                case 61:
                    String _arg045 = data.readString();
                    data.enforceNoDataAvail();
                    SharedMemory _result28 = getCpuLimitLatestLogs(_arg045);
                    reply.writeNoException();
                    reply.writeTypedObject(_result28, 1);
                    return true;
                case 62:
                    int[] _arg046 = data.createIntArray();
                    data.enforceNoDataAvail();
                    List<String> _result29 = getProcCmdline(_arg046);
                    reply.writeNoException();
                    reply.writeStringList(_result29);
                    return true;
                case 63:
                    int[] _arg047 = data.createIntArray();
                    data.enforceNoDataAvail();
                    activeGc(_arg047);
                    return true;
                case 64:
                    IBinder _arg048 = data.readStrongBinder();
                    int _arg128 = data.readInt();
                    int _arg213 = data.readInt();
                    String _arg36 = data.readString();
                    Bundle _arg45 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    boolean _arg53 = data.readBoolean();
                    data.enforceNoDataAvail();
                    finishNotOrderReceiver(_arg048, _arg128, _arg213, _arg36, _arg45, _arg53);
                    reply.writeNoException();
                    return true;
                case 65:
                    long _arg049 = data.readLong();
                    boolean _arg129 = data.readBoolean();
                    boolean _arg214 = data.readBoolean();
                    long _arg37 = data.readLong();
                    data.enforceNoDataAvail();
                    reportSkippedFrames(_arg049, _arg129, _arg214, _arg37);
                    reply.writeNoException();
                    return true;
                case 66:
                    long _arg050 = data.readLong();
                    boolean _arg130 = data.readBoolean();
                    boolean _arg215 = data.readBoolean();
                    long _arg38 = data.readLong();
                    String _arg46 = data.readString();
                    data.enforceNoDataAvail();
                    reportSkippedFramesProcName(_arg050, _arg130, _arg215, _arg38, _arg46);
                    reply.writeNoException();
                    return true;
                case 67:
                    long _arg051 = data.readLong();
                    boolean _arg131 = data.readBoolean();
                    boolean _arg216 = data.readBoolean();
                    long _arg39 = data.readLong();
                    String _arg47 = data.readString();
                    String _arg54 = data.readString();
                    data.enforceNoDataAvail();
                    reportSkippedFramesActivityName(_arg051, _arg131, _arg216, _arg39, _arg47, _arg54);
                    reply.writeNoException();
                    return true;
                case 68:
                    int _arg052 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result30 = queryProcessNameFromPid(_arg052);
                    reply.writeNoException();
                    reply.writeString(_result30);
                    return true;
                case 69:
                    int _arg053 = data.readInt();
                    int _arg132 = data.readInt();
                    int _arg217 = data.readInt();
                    int _arg310 = data.readInt();
                    String _arg48 = data.readString();
                    data.enforceNoDataAvail();
                    notifyAppKillReason(_arg053, _arg132, _arg217, _arg310, _arg48);
                    return true;
                case 70:
                    String _arg054 = data.readString();
                    data.enforceNoDataAvail();
                    int _result31 = getFontVariationAdaptionData(_arg054);
                    reply.writeNoException();
                    reply.writeInt(_result31);
                    return true;
                case 71:
                    String _arg055 = data.readString();
                    IOplusHansListener _arg133 = IOplusHansListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result32 = registerHansListener(_arg055, _arg133);
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 72:
                    String _arg056 = data.readString();
                    IOplusHansListener _arg134 = IOplusHansListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result33 = unregisterHansListener(_arg056, _arg134);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 73:
                    String _arg057 = data.readString();
                    Bundle _arg135 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result34 = setAppFreeze(_arg057, _arg135);
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 74:
                    int _arg058 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyAthenaOnekeyClearRunning(_arg058);
                    return true;
                case 75:
                    String _arg059 = data.readString();
                    int _arg136 = data.readInt();
                    int _arg218 = data.readInt();
                    String _arg311 = data.readString();
                    data.enforceNoDataAvail();
                    executeResPreload(_arg059, _arg136, _arg218, _arg311);
                    return true;
                case 76:
                    int _arg060 = data.readInt();
                    int _arg137 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result35 = getResPreloadInfo(_arg060, _arg137);
                    reply.writeNoException();
                    reply.writeTypedObject(_result35, 1);
                    return true;
                case 77:
                    long _result36 = getPreloadIOSize();
                    reply.writeNoException();
                    reply.writeLong(_result36);
                    return true;
                case 78:
                    String _arg061 = data.readString();
                    int _arg138 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result37 = getPreloadStatus(_arg061, _arg138);
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 79:
                    Bundle _result38 = getPreloadPkgList();
                    reply.writeNoException();
                    reply.writeTypedObject(_result38, 1);
                    return true;
                case 80:
                    String _arg062 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result39 = getPkgPreloadFiles(_arg062);
                    reply.writeNoException();
                    reply.writeStringList(_result39);
                    return true;
                case 81:
                    String _arg063 = data.readString();
                    int[] _arg139 = data.createIntArray();
                    long _arg219 = data.readLong();
                    String _arg312 = data.readString();
                    data.enforceNoDataAvail();
                    enterFastFreezer(_arg063, _arg139, _arg219, _arg312);
                    reply.writeNoException();
                    return true;
                case 82:
                    String _arg064 = data.readString();
                    String _arg140 = data.readString();
                    data.enforceNoDataAvail();
                    exitFastFreezer(_arg064, _arg140);
                    reply.writeNoException();
                    return true;
                case 83:
                    String _arg065 = data.readString();
                    int _arg141 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result40 = isFrozenByHans(_arg065, _arg141);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 84:
                    Bundle _arg066 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    Bundle _arg142 = new Bundle();
                    data.enforceNoDataAvail();
                    String _result41 = getTrafficBytesList(_arg066, _arg142);
                    reply.writeNoException();
                    reply.writeString(_result41);
                    reply.writeTypedObject(_arg142, 1);
                    return true;
                case 85:
                    Bundle _arg067 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    Bundle _arg143 = new Bundle();
                    data.enforceNoDataAvail();
                    String _result42 = getTrafficPacketList(_arg067, _arg143);
                    reply.writeNoException();
                    reply.writeString(_result42);
                    reply.writeTypedObject(_arg143, 1);
                    return true;
                case 86:
                    IOplusEapDataCallback _arg068 = IOplusEapDataCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerEapDataCallback(_arg068);
                    reply.writeNoException();
                    return true;
                case 87:
                    IOplusEapDataCallback _arg069 = IOplusEapDataCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterEapDataCallback(_arg069);
                    reply.writeNoException();
                    return true;
                case 88:
                    SharedMemory _arg070 = (SharedMemory) data.readTypedObject(SharedMemory.CREATOR);
                    data.enforceNoDataAvail();
                    updateANRDumpState(_arg070);
                    reply.writeNoException();
                    return true;
                case 89:
                    IEventCallback _arg071 = IEventCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg144 = data.readString();
                    data.enforceNoDataAvail();
                    registerAbConfigCallback(_arg071, _arg144);
                    reply.writeNoException();
                    return true;
                case 90:
                    IEventCallback _arg072 = IEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAbConfigCallback(_arg072);
                    reply.writeNoException();
                    return true;
                case 91:
                    IEventCallback _arg073 = IEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerErrorInfoCallback(_arg073);
                    reply.writeNoException();
                    return true;
                case 92:
                    IEventCallback _arg074 = IEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterErrorInfoCallback(_arg074);
                    reply.writeNoException();
                    return true;
                case 93:
                    int _arg075 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RecentTaskInfo> _result43 = getAllVisibleTasksInfo(_arg075);
                    reply.writeNoException();
                    reply.writeTypedList(_result43, 1);
                    return true;
                case 94:
                    int _arg076 = data.readInt();
                    String _arg145 = data.readString();
                    data.enforceNoDataAvail();
                    anrViaTheiaEvent(_arg076, _arg145);
                    reply.writeNoException();
                    return true;
                case 95:
                    int _arg077 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result44 = getStageProtectList(_arg077);
                    reply.writeNoException();
                    reply.writeStringList(_result44);
                    return true;
                case 96:
                    int _arg078 = data.readInt();
                    int _arg146 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result45 = getStageProtectListAsUser(_arg078, _arg146);
                    reply.writeNoException();
                    reply.writeStringList(_result45);
                    return true;
                case 97:
                    OplusUXIconData _result46 = getUXIconData();
                    reply.writeNoException();
                    reply.writeTypedObject(_result46, 1);
                    return true;
                case 98:
                    Bundle _arg079 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg147 = data.readInt();
                    int _arg220 = data.readInt();
                    data.enforceNoDataAvail();
                    compactProcess(_arg079, _arg147, _arg220);
                    reply.writeNoException();
                    return true;
                case 99:
                    int _arg080 = data.readInt();
                    int _arg148 = data.readInt();
                    boolean _arg221 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result47 = inDownloading(_arg080, _arg148, _arg221);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 100:
                    int _arg081 = data.readInt();
                    boolean _arg149 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<OplusPackageFreezeData> _result48 = getDownloadingList(_arg081, _arg149);
                    reply.writeNoException();
                    reply.writeTypedList(_result48, 1);
                    return true;
                case 101:
                    int _arg082 = data.readInt();
                    long _arg150 = data.readLong();
                    long _arg222 = data.readLong();
                    data.enforceNoDataAvail();
                    List<UsageStats> _result49 = queryUsageStats(_arg082, _arg150, _arg222);
                    reply.writeNoException();
                    reply.writeTypedList(_result49, 1);
                    return true;
                case 102:
                    Bundle _arg083 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningAppProcessInfo> _result50 = getRunningAppProcessInfos(_arg083);
                    reply.writeNoException();
                    reply.writeTypedList(_result50, 1);
                    return true;
                case 103:
                    Bundle _arg084 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    List<OplusPackageFreezeData> _result51 = getPackageFreezeDataInfos(_arg084);
                    reply.writeNoException();
                    reply.writeTypedList(_result51, 1);
                    return true;
                case 104:
                    String _arg085 = data.readString();
                    int _arg151 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyUiSwitched(_arg085, _arg151);
                    return true;
                case 105:
                    boolean _arg086 = data.readBoolean();
                    IOplusVerifyCodeListener _arg152 = IOplusVerifyCodeListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result52 = addOrRemoveOplusVerifyCodeListener(_arg086, _arg152);
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 106:
                    String _arg087 = data.readString();
                    int _arg153 = data.readInt();
                    data.enforceNoDataAvail();
                    cleanPackageResources(_arg087, _arg153);
                    reply.writeNoException();
                    return true;
                case 107:
                    String _arg088 = data.readString();
                    int _arg154 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackageAndSaveActivity(_arg088, _arg154);
                    reply.writeNoException();
                    return true;
                case 108:
                    int _arg089 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result53 = getRunningPidsByUid(_arg089);
                    reply.writeNoException();
                    reply.writeIntArray(_result53);
                    return true;
                case 109:
                    String _arg090 = data.readString();
                    int _arg155 = data.readInt();
                    data.enforceNoDataAvail();
                    asyncReportFrames(_arg090, _arg155);
                    return true;
                case 110:
                    int _arg091 = data.readInt();
                    boolean _arg156 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result54 = requestDeviceFolded(_arg091, _arg156);
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 111:
                    MotionEvent _arg092 = (MotionEvent) data.readTypedObject(MotionEvent.CREATOR);
                    int _arg157 = data.readInt();
                    data.enforceNoDataAvail();
                    sendFlingTransit(_arg092, _arg157);
                    return true;
                case 112:
                    String _arg093 = data.readString();
                    String _arg158 = data.readString();
                    int _arg223 = data.readInt();
                    data.enforceNoDataAvail();
                    setSceneActionTransit(_arg093, _arg158, _arg223);
                    return true;
                case 113:
                    IOplusCompatModeSession _result55 = getCompatModeSession();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result55);
                    return true;
                case 114:
                    IProcessTerminateObserver _arg094 = IProcessTerminateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result56 = registerTerminateObserver(_arg094);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 115:
                    IProcessTerminateObserver _arg095 = IProcessTerminateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result57 = unregisterTerminateObserver(_arg095);
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 116:
                    int[] _result58 = getTerminateObservers();
                    reply.writeNoException();
                    reply.writeIntArray(_result58);
                    return true;
                case 117:
                    int[] _arg096 = data.createIntArray();
                    String _arg159 = data.readString();
                    data.enforceNoDataAvail();
                    notifyProcessTerminate(_arg096, _arg159);
                    reply.writeNoException();
                    return true;
                case 118:
                    IProcessTerminateObserver _arg097 = IProcessTerminateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    notifyProcessTerminateFinish(_arg097);
                    reply.writeNoException();
                    return true;
                case 119:
                    ITerminateObserver _arg098 = ITerminateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result59 = registerTerminateStateObserver(_arg098);
                    reply.writeNoException();
                    reply.writeBoolean(_result59);
                    return true;
                case 120:
                    ITerminateObserver _arg099 = ITerminateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result60 = unregisterTerminateStateObserver(_arg099);
                    reply.writeNoException();
                    reply.writeBoolean(_result60);
                    return true;
                case 121:
                    Bundle _arg0100 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg160 = data.readInt();
                    long _arg224 = data.readLong();
                    long _arg313 = data.readLong();
                    long _arg49 = data.readLong();
                    data.enforceNoDataAvail();
                    asyncReportDalvikMem(_arg0100, _arg160, _arg224, _arg313, _arg49);
                    return true;
                case 122:
                    Bundle _arg0101 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IComplexSceneObserver _arg161 = IComplexSceneObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result61 = registerComplexSceneObserver(_arg0101, _arg161);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 123:
                    Bundle _arg0102 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IComplexSceneObserver _arg162 = IComplexSceneObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result62 = unregisterComplexSceneObserver(_arg0102, _arg162);
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                case 124:
                    String _arg0103 = data.readString();
                    data.enforceNoDataAvail();
                    String _result63 = getFastAppReplacePkg(_arg0103);
                    reply.writeNoException();
                    reply.writeString(_result63);
                    return true;
                case 125:
                    int _result64 = getLoopCpuLoad();
                    reply.writeNoException();
                    reply.writeInt(_result64);
                    return true;
                case 126:
                    long _arg0104 = data.readLong();
                    String _arg163 = data.readString();
                    data.enforceNoDataAvail();
                    addOplusLoopLoadTime(_arg0104, _arg163);
                    reply.writeNoException();
                    return true;
                case 127:
                    Bundle _arg0105 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result65 = autoLayoutCall(_arg0105);
                    reply.writeNoException();
                    reply.writeTypedObject(_result65, 1);
                    return true;
                case 128:
                    IApplicationThread _arg0106 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg164 = data.readString();
                    Uri _arg225 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg314 = data.readInt();
                    int _arg410 = data.readInt();
                    data.enforceNoDataAvail();
                    grantUriPermissionToUser(_arg0106, _arg164, _arg225, _arg314, _arg410);
                    reply.writeNoException();
                    return true;
                case 129:
                    int _arg0107 = data.readInt();
                    boolean _arg165 = data.readBoolean();
                    data.enforceNoDataAvail();
                    trimSystemMemory(_arg0107, _arg165);
                    return true;
                case 130:
                    IBinder _arg0108 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result66 = finishFlexibleActivityOnTouchOutside(_arg0108);
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 131:
                    Bundle _arg0109 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result67 = notifyGameStatus(_arg0109);
                    reply.writeNoException();
                    reply.writeInt(_result67);
                    return true;
                case 132:
                    int _arg0110 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result68 = setPayJoyFlag(_arg0110);
                    reply.writeNoException();
                    reply.writeBoolean(_result68);
                    return true;
                case 133:
                    int _result69 = getPayJoyFlag();
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 134:
                    int _arg0111 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result70 = removeTask(_arg0111);
                    reply.writeNoException();
                    reply.writeBoolean(_result70);
                    return true;
                case 135:
                    int _arg0112 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningTaskInfo> _result71 = getRunningTasks(_arg0112);
                    reply.writeNoException();
                    reply.writeTypedList(_result71, 1);
                    return true;
                case 136:
                    String _arg0113 = data.readString();
                    boolean _arg166 = data.readBoolean();
                    IPackageDataObserver _arg226 = IPackageDataObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg315 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result72 = clearApplicationUserData(_arg0113, _arg166, _arg226, _arg315);
                    reply.writeNoException();
                    reply.writeBoolean(_result72);
                    return true;
                case 137:
                    int _result73 = getCurrentUser();
                    reply.writeNoException();
                    reply.writeInt(_result73);
                    return true;
                case 138:
                    Configuration _arg0114 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result74 = updateConfiguration(_arg0114);
                    reply.writeNoException();
                    reply.writeBoolean(_result74);
                    reply.writeTypedObject(_arg0114, 1);
                    return true;
                case 139:
                    int[] _arg0115 = data.createIntArray();
                    data.enforceNoDataAvail();
                    Debug.MemoryInfo[] _result75 = getProcessMemoryInfo(_arg0115);
                    reply.writeNoException();
                    reply.writeTypedArray(_result75, 1);
                    return true;
                case 140:
                    List<ActivityManager.RunningAppProcessInfo> _result76 = getRunningAppProcesses();
                    reply.writeNoException();
                    reply.writeTypedList(_result76, 1);
                    return true;
                case 141:
                    int _arg0116 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result77 = switchUser(_arg0116);
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 142:
                    int _arg0117 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningServiceInfo> _result78 = getRunningServices(_arg0117);
                    reply.writeNoException();
                    reply.writeTypedList(_result78, 1);
                    return true;
                case 143:
                    int _arg0118 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result79 = startUserInBackground(_arg0118);
                    reply.writeNoException();
                    reply.writeBoolean(_result79);
                    return true;
                case 144:
                    Intent _arg0119 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    startActivity(_arg0119);
                    reply.writeNoException();
                    return true;
                case 145:
                    Intent _arg0120 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg167 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    UserHandle _arg227 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    startActivityAsUser(_arg0120, _arg167, _arg227);
                    reply.writeNoException();
                    return true;
                case 146:
                    String _arg0121 = data.readString();
                    int _arg168 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result80 = startProcess(_arg0121, _arg168);
                    reply.writeNoException();
                    reply.writeInt(_result80);
                    return true;
                case 147:
                    String _arg0122 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result81 = putFastStartConfig(_arg0122);
                    reply.writeNoException();
                    reply.writeBoolean(_result81);
                    return true;
                case 148:
                    boolean _result82 = clearFastStartConfig();
                    reply.writeNoException();
                    reply.writeBoolean(_result82);
                    return true;
                case 149:
                    List<String> _arg0123 = data.createStringArrayList();
                    int _arg169 = data.readInt();
                    IBinder _arg228 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result83 = enterFastStart(_arg0123, _arg169, _arg228);
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 150:
                    List<String> _arg0124 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result84 = setDynamicBlackList(_arg0124);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 151:
                    IBinder _arg0125 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result85 = exitFastStart(_arg0125);
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 152:
                    List<String> _arg0126 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    Bundle _result86 = getStartPermission(_arg0126);
                    reply.writeNoException();
                    reply.writeTypedObject(_result86, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Proxy implements IOplusActivityManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusActivityManager.DESCRIPTOR;
            }

            @Override // android.app.IOplusActivityManager
            public void unfreezeForKernel(int type, int callerPid, int targetUid, String rpcName, int code) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(callerPid);
                    _data.writeInt(targetUid);
                    _data.writeString(rpcName);
                    _data.writeInt(code);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void unfreezeForKernelTargetPid(int type, int callerPid, int callerUid, int targetPid, int targetUid, String rpcName, int code) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(callerPid);
                    _data.writeInt(callerUid);
                    _data.writeInt(targetPid);
                    _data.writeInt(targetUid);
                    _data.writeString(rpcName);
                    _data.writeInt(code);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setHwuiTaskThreads(int pid, int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(tid);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setGlThreads(int glID, int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(glID);
                    _data.writeInt(tid);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void onBackPressedOnTheiaMonitor(long pressNow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(pressNow);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void sendTheiaEvent(long category, Intent args) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(category);
                    _data.writeTypedObject(args, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void reportBindApplicationFinished(String pkgName, int userId, int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeInt(pid);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void hookAfterBindApplicationFinished(String pkgName, int userId, int pid, int uid, String processName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeString(processName);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void favoriteQueryRule(String packageName, IOplusFavoriteQueryCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusAccidentallyTouchData getAccidentallyTouchData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    OplusAccidentallyTouchData _result = (OplusAccidentallyTouchData) _reply.readTypedObject(OplusAccidentallyTouchData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusSecureKeyboardData getSecureKeyboardData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    OplusSecureKeyboardData _result = (OplusSecureKeyboardData) _reply.readTypedObject(OplusSecureKeyboardData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void updatePermissionChoice(String packageName, String permission, int choice) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(permission);
                    _data.writeInt(choice);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setPermissionInterceptEnable(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean isPermissionInterceptEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void grantOplusPermissionByGroup(String packageName, String permission) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(permission);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void revokeOplusPermissionByGroup(String packageName, String permission) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(permission);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void killPidForce(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void handleAppForNotification(String pkgName, int uid, int otherInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(uid);
                    _data.writeInt(otherInfo);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setGameSpaceController(IOplusGameSpaceController watcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getGlobalPkgWhiteList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getGlobalProcessWhiteList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addStageProtectInfo(String callerPkg, String protectPkg, List<String> processList, String reason, long timeout, IOplusProtectConnection connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeString(protectPkg);
                    _data.writeStringList(processList);
                    _data.writeString(reason);
                    _data.writeLong(timeout);
                    _data.writeStrongInterface(connection);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void removeStageProtectInfo(String protectPkg, String callerPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(protectPkg);
                    _data.writeString(callerPkg);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusDisplayOptimizationData getDisplayOptimizationData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    OplusDisplayOptimizationData _result = (OplusDisplayOptimizationData) _reply.readTypedObject(OplusDisplayOptimizationData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getStageProtectListFromPkg(String pkg, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(type);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getStageProtectListFromPkgAsUser(String pkg, int type, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(type);
                    _data.writeInt(userId);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void handleAppFromControlCenter(String pkgName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(uid);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusDisplayCompatData getDisplayCompatData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    OplusDisplayCompatData _result = (OplusDisplayCompatData) _reply.readTypedObject(OplusDisplayCompatData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addMiniProgramShare(String shareAppPkgName, String miniProgramPkgName, String miniProgramSignature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(shareAppPkgName);
                    _data.writeString(miniProgramPkgName);
                    _data.writeString(miniProgramSignature);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void removeMiniProgramShare(String shareAppPkgName, String miniProgramPkgName, String miniProgramSignature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(shareAppPkgName);
                    _data.writeString(miniProgramPkgName);
                    _data.writeString(miniProgramSignature);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusResolveData getResolveData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    OplusResolveData _result = (OplusResolveData) _reply.readTypedObject(OplusResolveData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusReflectData getReflectData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    OplusReflectData _result = (OplusReflectData) _reply.readTypedObject(OplusReflectData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addFastAppWCPay(String originAppCpn, String fastAppCpn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(originAppCpn);
                    _data.writeString(fastAppCpn);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void removeFastAppWCPay(String originAppCpn, String fastAppCpn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(originAppCpn);
                    _data.writeString(fastAppCpn);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusPackageFreezeData> getRunningProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    List<OplusPackageFreezeData> _result = _reply.createTypedArrayList(OplusPackageFreezeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setAppStartMonitorController(IOplusAppStartController watcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addFastAppThirdLogin(String callerPkg, String replacePkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeString(replacePkg);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void removeFastAppThirdLogin(String callerPkg, String replacePkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeString(replacePkg);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addBackgroundRestrictedInfo(String callerPkg, List<String> targetPkgList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeStringList(targetPkgList);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setPreventIndulgeController(IOplusAppStartController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addPreventIndulgeList(List<String> pkgNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean putConfigInfo(String configName, Bundle bundle, int flag, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(configName);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeInt(flag);
                    _data.writeInt(userId);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Bundle getConfigInfo(String configName, int flag, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(configName);
                    _data.writeInt(flag);
                    _data.writeInt(userId);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public float updateCpuTracker(long lastUpdateTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(lastUpdateTime);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getCpuWorkingStats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void forceTrimAppMemory(int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(level);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setPermissionRecordController(IOplusPermissionRecordController watcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusDarkModeData getDarkModeData(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    OplusDarkModeData _result = (OplusDarkModeData) _reply.readTypedObject(OplusDarkModeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusDarkModeData> getAllDarkModeData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    List<OplusDarkModeData> _result = _reply.createTypedArrayList(OplusDarkModeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean isNightMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean dumpProcPerfData(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getProcCommonInfoList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusProcDependData> getProcDependency(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    List<OplusProcDependData> _result = _reply.createTypedArrayList(OplusProcDependData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusProcDependData> getProcDependencyByUserId(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    List<OplusProcDependData> _result = _reply.createTypedArrayList(OplusProcDependData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getTaskPkgList(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void syncPermissionRecord() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void updateUidCpuTracker() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getUidCpuWorkingStats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public long getTotalCpuLoadPercent() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getTopLoadPidsInfos(int num) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(num);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public SharedMemory getCpuLimitLatestLogs(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    SharedMemory _result = (SharedMemory) _reply.readTypedObject(SharedMemory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getProcCmdline(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void activeGc(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(63, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void finishNotOrderReceiver(IBinder who, int hasCode, int resultCode, String resultData, Bundle resultExtras, boolean resultAbort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongBinder(who);
                    _data.writeInt(hasCode);
                    _data.writeInt(resultCode);
                    _data.writeString(resultData);
                    _data.writeTypedObject(resultExtras, 0);
                    _data.writeBoolean(resultAbort);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void reportSkippedFrames(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(currentTime);
                    _data.writeBoolean(isAnimation);
                    _data.writeBoolean(isForeground);
                    _data.writeLong(skippedFrames);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void reportSkippedFramesProcName(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames, String pckName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(currentTime);
                    _data.writeBoolean(isAnimation);
                    _data.writeBoolean(isForeground);
                    _data.writeLong(skippedFrames);
                    _data.writeString(pckName);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void reportSkippedFramesActivityName(long currentTime, boolean isAnimation, boolean isForeground, long skippedFrames, String pckName, String activityName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(currentTime);
                    _data.writeBoolean(isAnimation);
                    _data.writeBoolean(isForeground);
                    _data.writeLong(skippedFrames);
                    _data.writeString(pckName);
                    _data.writeString(activityName);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public String queryProcessNameFromPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void notifyAppKillReason(int pid, int uid, int reason, int subReason, String msg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(reason);
                    _data.writeInt(subReason);
                    _data.writeString(msg);
                    this.mRemote.transact(69, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int getFontVariationAdaptionData(String packagename) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packagename);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean registerHansListener(String callerPkg, IOplusHansListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean unregisterHansListener(String callerPkg, IOplusHansListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean setAppFreeze(String callerPkg, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void notifyAthenaOnekeyClearRunning(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(74, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void executeResPreload(String pkgName, int userId, int preloadType, String preloadReason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeInt(preloadType);
                    _data.writeString(preloadReason);
                    this.mRemote.transact(75, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Bundle getResPreloadInfo(int days, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(days);
                    _data.writeInt(userId);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public long getPreloadIOSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean getPreloadStatus(String pkgName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Bundle getPreloadPkgList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getPkgPreloadFiles(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void enterFastFreezer(String callerPkg, int[] uids, long timeout, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeIntArray(uids);
                    _data.writeLong(timeout);
                    _data.writeString(reason);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void exitFastFreezer(String callerPkg, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    _data.writeString(reason);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean isFrozenByHans(String packageName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public String getTrafficBytesList(Bundle uids, Bundle outBundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(uids, 0);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    if (_reply.readInt() != 0) {
                        outBundle.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public String getTrafficPacketList(Bundle uids, Bundle outBundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(uids, 0);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    if (_reply.readInt() != 0) {
                        outBundle.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void registerEapDataCallback(IOplusEapDataCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void unregisterEapDataCallback(IOplusEapDataCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void updateANRDumpState(SharedMemory sharedMemory) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(sharedMemory, 0);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void registerAbConfigCallback(IEventCallback callback, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeString(packageName);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void unregisterAbConfigCallback(IEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void registerErrorInfoCallback(IEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void unregisterErrorInfoCallback(IEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<ActivityManager.RecentTaskInfo> getAllVisibleTasksInfo(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RecentTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RecentTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void anrViaTheiaEvent(int pid, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeString(reason);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getStageProtectList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<String> getStageProtectListAsUser(int type, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(userId);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public OplusUXIconData getUXIconData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    OplusUXIconData _result = (OplusUXIconData) _reply.readTypedObject(OplusUXIconData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void compactProcess(Bundle pids, int compactionFlags, int advice) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(pids, 0);
                    _data.writeInt(compactionFlags);
                    _data.writeInt(advice);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean inDownloading(int uid, int thresholdSpeed, boolean rough) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(thresholdSpeed);
                    _data.writeBoolean(rough);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusPackageFreezeData> getDownloadingList(int thresholdSpeed, boolean rough) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(thresholdSpeed);
                    _data.writeBoolean(rough);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    List<OplusPackageFreezeData> _result = _reply.createTypedArrayList(OplusPackageFreezeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<UsageStats> queryUsageStats(int intervalType, long beginTime, long endTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(intervalType);
                    _data.writeLong(beginTime);
                    _data.writeLong(endTime);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                    List<UsageStats> _result = _reply.createTypedArrayList(UsageStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcessInfos(Bundle pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(pids, 0);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningAppProcessInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningAppProcessInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<OplusPackageFreezeData> getPackageFreezeDataInfos(Bundle pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(pids, 0);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    List<OplusPackageFreezeData> _result = _reply.createTypedArrayList(OplusPackageFreezeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void notifyUiSwitched(String uiInfo, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(uiInfo);
                    _data.writeInt(status);
                    this.mRemote.transact(104, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean addOrRemoveOplusVerifyCodeListener(boolean add, IOplusVerifyCodeListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeBoolean(add);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void cleanPackageResources(String packageName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void forceStopPackageAndSaveActivity(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int[] getRunningPidsByUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void asyncReportFrames(String pkgName, int skippedFrames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(skippedFrames);
                    this.mRemote.transact(109, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean requestDeviceFolded(int folded, boolean enableSecDisplay) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(folded);
                    _data.writeBoolean(enableSecDisplay);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void sendFlingTransit(MotionEvent ev, int duration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(ev, 0);
                    _data.writeInt(duration);
                    this.mRemote.transact(111, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void setSceneActionTransit(String scene, String action, int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(scene);
                    _data.writeString(action);
                    _data.writeInt(timeout);
                    this.mRemote.transact(112, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public IOplusCompatModeSession getCompatModeSession() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    IOplusCompatModeSession _result = IOplusCompatModeSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean registerTerminateObserver(IProcessTerminateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean unregisterTerminateObserver(IProcessTerminateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int[] getTerminateObservers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void notifyProcessTerminate(int[] pids, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void notifyProcessTerminateFinish(IProcessTerminateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean registerTerminateStateObserver(ITerminateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean unregisterTerminateStateObserver(ITerminateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void asyncReportDalvikMem(Bundle bundle, int pid, long dalvikMax, long dalvikUsed, long uptime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeInt(pid);
                    _data.writeLong(dalvikMax);
                    _data.writeLong(dalvikUsed);
                    _data.writeLong(uptime);
                    this.mRemote.transact(121, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean registerComplexSceneObserver(Bundle bundle, IComplexSceneObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean unregisterComplexSceneObserver(Bundle bundle, IComplexSceneObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public String getFastAppReplacePkg(String callerPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(callerPkg);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int getLoopCpuLoad() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void addOplusLoopLoadTime(long timeEnd, String msg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeLong(timeEnd);
                    _data.writeString(msg);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Bundle autoLayoutCall(Bundle inBundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(inBundle, 0);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void grantUriPermissionToUser(IApplicationThread caller, String targetPkg, Uri uri, int modeFlags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(targetPkg);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(modeFlags);
                    _data.writeInt(userId);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void trimSystemMemory(int level, boolean needGc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(level);
                    _data.writeBoolean(needGc);
                    this.mRemote.transact(129, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean finishFlexibleActivityOnTouchOutside(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int notifyGameStatus(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean setPayJoyFlag(int payjoyFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(payjoyFlag);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int getPayJoyFlag() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean removeTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<ActivityManager.RunningTaskInfo> getRunningTasks(int maxValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(maxValue);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(keepState);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(userId);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int getCurrentUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean updateConfiguration(Configuration configuration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(configuration, 0);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        configuration.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                    Debug.MemoryInfo[] _result = (Debug.MemoryInfo[]) _reply.createTypedArray(Debug.MemoryInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningAppProcessInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningAppProcessInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean switchUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public List<ActivityManager.RunningServiceInfo> getRunningServices(int maxNum) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningServiceInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningServiceInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean startUserInBackground(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void startActivity(Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public void startActivityAsUser(Intent intent, Bundle options, UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(options, 0);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public int startProcess(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean putFastStartConfig(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean clearFastStartConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean enterFastStart(List<String> pkgList, int duration, IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStringList(pkgList);
                    _data.writeInt(duration);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean setDynamicBlackList(List<String> blackList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStringList(blackList);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public boolean exitFastStart(IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityManager
            public Bundle getStartPermission(List<String> packageList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityManager.DESCRIPTOR);
                    _data.writeStringList(packageList);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 151;
        }
    }
}
