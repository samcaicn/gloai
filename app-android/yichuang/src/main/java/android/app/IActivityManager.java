package android.app;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.ApplicationErrorReport;
import android.app.IActivityController;
import android.app.IApplicationStartInfoCompleteListener;
import android.app.IApplicationThread;
import android.app.IForegroundServiceObserver;
import android.app.IInstrumentationWatcher;
import android.app.IProcessObserver;
import android.app.IServiceConnection;
import android.app.IStopUserCallback;
import android.app.ITaskStackListener;
import android.app.IUiAutomationConnection;
import android.app.IUidFrozenStateChangedCallback;
import android.app.IUidObserver;
import android.app.IUserSwitchObserver;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.IIntentSender;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.LocusId;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageDataObserver;
import android.content.pm.ParceledListSlice;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IProgressListener;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.WorkSource;
import android.text.TextUtils;
import com.android.internal.os.IResultReceiver;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityManager extends IInterface {
    void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener iApplicationStartInfoCompleteListener, int i) throws RemoteException;

    void addInstrumentationResults(IApplicationThread iApplicationThread, Bundle bundle) throws RemoteException;

    void addOverridePermissionState(int i, int i2, String str, int i3) throws RemoteException;

    void addPackageDependency(String str) throws RemoteException;

    void addStartInfoTimestamp(int i, long j, int i2) throws RemoteException;

    void addUidToObserver(IBinder iBinder, String str, int i) throws RemoteException;

    void appNotResponding(String str) throws RemoteException;

    void appNotRespondingViaProvider(IBinder iBinder) throws RemoteException;

    void attachApplication(IApplicationThread iApplicationThread, long j) throws RemoteException;

    void backgroundAllowlistUid(int i) throws RemoteException;

    void backupAgentCreated(String str, IBinder iBinder, int i) throws RemoteException;

    boolean bindBackupAgent(String str, int i, int i2, int i3) throws RemoteException;

    int bindService(IApplicationThread iApplicationThread, IBinder iBinder, Intent intent, String str, IServiceConnection iServiceConnection, long j, String str2, int i) throws RemoteException;

    int bindServiceInstance(IApplicationThread iApplicationThread, IBinder iBinder, Intent intent, String str, IServiceConnection iServiceConnection, long j, String str2, String str3, int i) throws RemoteException;

    void bootAnimationComplete() throws RemoteException;

    @Deprecated
    int broadcastIntent(IApplicationThread iApplicationThread, Intent intent, String str, IIntentReceiver iIntentReceiver, int i, String str2, Bundle bundle, String[] strArr, int i2, Bundle bundle2, boolean z, boolean z2, int i3) throws RemoteException;

    int broadcastIntentWithFeature(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IIntentReceiver iIntentReceiver, int i, String str3, Bundle bundle, String[] strArr, String[] strArr2, String[] strArr3, int i2, Bundle bundle2, boolean z, boolean z2, int i3) throws RemoteException;

    void cancelIntentSender(IIntentSender iIntentSender) throws RemoteException;

    void cancelTaskWindowTransition(int i) throws RemoteException;

    int checkContentUriPermissionFull(Uri uri, int i, int i2, int i3, int i4) throws RemoteException;

    int checkPermission(String str, int i, int i2) throws RemoteException;

    int checkPermissionForDevice(String str, int i, int i2, int i3) throws RemoteException;

    int checkUriPermission(Uri uri, int i, int i2, int i3, int i4, IBinder iBinder) throws RemoteException;

    int[] checkUriPermissions(List<Uri> list, int i, int i2, int i3, int i4, IBinder iBinder) throws RemoteException;

    void clearAllOverridePermissionStates(int i) throws RemoteException;

    boolean clearApplicationUserData(String str, boolean z, IPackageDataObserver iPackageDataObserver, int i) throws RemoteException;

    void clearOverridePermissionStates(int i, int i2) throws RemoteException;

    void closeSystemDialogs(String str) throws RemoteException;

    void crashApplicationWithType(int i, int i2, String str, int i3, String str2, boolean z, int i4) throws RemoteException;

    void crashApplicationWithTypeWithExtras(int i, int i2, String str, int i3, String str2, boolean z, int i4, Bundle bundle) throws RemoteException;

    boolean dumpHeap(String str, int i, boolean z, boolean z2, boolean z3, String str2, String str3, ParcelFileDescriptor parcelFileDescriptor, RemoteCallback remoteCallback) throws RemoteException;

    void dumpHeapFinished(String str) throws RemoteException;

    boolean enableAppFreezer(boolean z) throws RemoteException;

    boolean enableFgsNotificationRateLimit(boolean z) throws RemoteException;

    void enterSafeMode() throws RemoteException;

    boolean finishActivity(IBinder iBinder, int i, Intent intent, int i2) throws RemoteException;

    void finishAttachApplication(long j, long j2) throws RemoteException;

    void finishHeavyWeightApp() throws RemoteException;

    void finishInstrumentation(IApplicationThread iApplicationThread, int i, Bundle bundle) throws RemoteException;

    void finishReceiver(IBinder iBinder, int i, String str, Bundle bundle, boolean z, int i2) throws RemoteException;

    void forceDelayBroadcastDelivery(String str, long j) throws RemoteException;

    void forceStopPackage(String str, int i) throws RemoteException;

    void forceStopPackageEvenWhenStopping(String str, int i) throws RemoteException;

    void frozenBinderTransactionDetected(int i, int i2, int i3, int i4) throws RemoteException;

    List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException;

    int getBackgroundRestrictionExemptionReason(int i) throws RemoteException;

    int getBindingUidProcessState(int i, String str) throws RemoteException;

    List<String> getBugreportWhitelistedPackages() throws RemoteException;

    Configuration getConfiguration() throws RemoteException;

    ContentProviderHolder getContentProvider(IApplicationThread iApplicationThread, String str, String str2, int i, boolean z) throws RemoteException;

    ContentProviderHolder getContentProviderExternal(String str, int i, IBinder iBinder, String str2) throws RemoteException;

    UserInfo getCurrentUser() throws RemoteException;

    int getCurrentUserId() throws RemoteException;

    List<String> getDelegatedShellPermissions() throws RemoteException;

    int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException;

    ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException;

    int getForegroundServiceType(ComponentName componentName, IBinder iBinder) throws RemoteException;

    ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String str, int i, int i2, int i3) throws RemoteException;

    ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String str, int i, int i2) throws RemoteException;

    ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender iIntentSender) throws RemoteException;

    Intent getIntentForIntentSender(IIntentSender iIntentSender) throws RemoteException;

    @Deprecated
    IIntentSender getIntentSender(int i, String str, IBinder iBinder, String str2, int i2, Intent[] intentArr, String[] strArr, int i3, Bundle bundle, int i4) throws RemoteException;

    IIntentSender getIntentSenderWithFeature(int i, String str, String str2, IBinder iBinder, String str3, int i2, Intent[] intentArr, String[] strArr, int i3, Bundle bundle, int i4) throws RemoteException;

    String getLaunchedFromPackage(IBinder iBinder) throws RemoteException;

    int getLaunchedFromUid(IBinder iBinder) throws RemoteException;

    ParcelFileDescriptor getLifeMonitor() throws RemoteException;

    int getLockTaskModeState() throws RemoteException;

    void getMemoryInfo(ActivityManager.MemoryInfo memoryInfo) throws RemoteException;

    int getMemoryTrimLevel() throws RemoteException;

    void getMimeTypeFilterAsync(Uri uri, int i, RemoteCallback remoteCallback) throws RemoteException;

    void getMyMemoryState(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) throws RemoteException;

    int getPackageProcessState(String str, String str2) throws RemoteException;

    int getProcessLimit() throws RemoteException;

    Debug.MemoryInfo[] getProcessMemoryInfo(int[] iArr) throws RemoteException;

    long[] getProcessPss(int[] iArr) throws RemoteException;

    List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException;

    ParceledListSlice getRecentTasks(int i, int i2, int i3) throws RemoteException;

    List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException;

    List<ApplicationInfo> getRunningExternalApplications() throws RemoteException;

    PendingIntent getRunningServiceControlPanel(ComponentName componentName) throws RemoteException;

    int[] getRunningUserIds() throws RemoteException;

    List<ActivityManager.RunningServiceInfo> getServices(int i, int i2) throws RemoteException;

    String getSwitchingFromUserMessage() throws RemoteException;

    String getSwitchingToUserMessage() throws RemoteException;

    String getTagForIntentSender(IIntentSender iIntentSender, String str) throws RemoteException;

    Rect getTaskBounds(int i) throws RemoteException;

    int getTaskForActivity(IBinder iBinder, boolean z) throws RemoteException;

    List<ActivityManager.RunningTaskInfo> getTasks(int i) throws RemoteException;

    int[] getUidFrozenState(int[] iArr) throws RemoteException;

    long getUidLastIdleElapsedTime(int i, String str) throws RemoteException;

    int getUidProcessCapabilities(int i, String str) throws RemoteException;

    int getUidProcessState(int i, String str) throws RemoteException;

    void grantUriPermission(IApplicationThread iApplicationThread, String str, Uri uri, int i, int i2) throws RemoteException;

    void handleApplicationCrash(IBinder iBinder, ApplicationErrorReport.ParcelableCrashInfo parcelableCrashInfo) throws RemoteException;

    void handleApplicationStrictModeViolation(IBinder iBinder, int i, StrictMode.ViolationInfo violationInfo) throws RemoteException;

    boolean handleApplicationWtf(IBinder iBinder, String str, boolean z, ApplicationErrorReport.ParcelableCrashInfo parcelableCrashInfo, int i) throws RemoteException;

    int handleIncomingUser(int i, int i2, int i3, boolean z, boolean z2, String str, String str2) throws RemoteException;

    void hang(IBinder iBinder, boolean z) throws RemoteException;

    boolean hasServiceTimeLimitExceeded(ComponentName componentName, IBinder iBinder) throws RemoteException;

    void holdLock(IBinder iBinder, int i) throws RemoteException;

    boolean isAppFreezerEnabled() throws RemoteException;

    boolean isAppFreezerSupported() throws RemoteException;

    boolean isBackgroundRestricted(String str) throws RemoteException;

    boolean isInLockTaskMode() throws RemoteException;

    boolean isIntentSenderAnActivity(IIntentSender iIntentSender) throws RemoteException;

    boolean isIntentSenderTargetedToPackage(IIntentSender iIntentSender) throws RemoteException;

    boolean isProcessFrozen(int i) throws RemoteException;

    boolean isTopActivityImmersive() throws RemoteException;

    boolean isTopOfTask(IBinder iBinder) throws RemoteException;

    boolean isUidActive(int i, String str) throws RemoteException;

    boolean isUserAMonkey() throws RemoteException;

    boolean isUserRunning(int i, int i2) throws RemoteException;

    boolean isVrModePackageEnabled(ComponentName componentName) throws RemoteException;

    void killAllBackgroundProcesses() throws RemoteException;

    void killApplication(String str, int i, int i2, String str2, int i3) throws RemoteException;

    void killApplicationProcess(String str, int i) throws RemoteException;

    void killBackgroundProcesses(String str, int i) throws RemoteException;

    void killPackageDependents(String str, int i) throws RemoteException;

    boolean killPids(int[] iArr, String str, boolean z) throws RemoteException;

    boolean killProcessesBelowForeground(String str) throws RemoteException;

    void killProcessesWhenImperceptible(int[] iArr, String str) throws RemoteException;

    void killUid(int i, int i2, String str) throws RemoteException;

    void killUidForPermissionChange(int i, int i2, String str) throws RemoteException;

    boolean launchBugReportHandlerApp() throws RemoteException;

    void logFgsApiBegin(int i, int i2, int i3) throws RemoteException;

    void logFgsApiEnd(int i, int i2, int i3) throws RemoteException;

    void logFgsApiStateChanged(int i, int i2, int i3, int i4) throws RemoteException;

    void makePackageIdle(String str, int i) throws RemoteException;

    boolean moveActivityTaskToBack(IBinder iBinder, boolean z) throws RemoteException;

    void moveTaskToFront(IApplicationThread iApplicationThread, String str, int i, int i2, Bundle bundle) throws RemoteException;

    void moveTaskToRootTask(int i, int i2, boolean z) throws RemoteException;

    void noteAlarmFinish(IIntentSender iIntentSender, WorkSource workSource, int i, String str) throws RemoteException;

    void noteAlarmStart(IIntentSender iIntentSender, WorkSource workSource, int i, String str) throws RemoteException;

    void noteAppRestrictionEnabled(String str, int i, int i2, boolean z, int i3, String str2, int i4, long j) throws RemoteException;

    void noteWakeupAlarm(IIntentSender iIntentSender, WorkSource workSource, int i, String str, String str2) throws RemoteException;

    void notifyCleartextNetwork(int i, byte[] bArr) throws RemoteException;

    void notifyLockedProfile(int i) throws RemoteException;

    ParcelFileDescriptor openContentUri(String str) throws RemoteException;

    IBinder peekService(Intent intent, String str, String str2) throws RemoteException;

    void performIdleMaintenance() throws RemoteException;

    boolean profileControl(String str, int i, boolean z, ProfilerInfo profilerInfo, int i2) throws RemoteException;

    void publishContentProviders(IApplicationThread iApplicationThread, List<ContentProviderHolder> list) throws RemoteException;

    void publishService(IBinder iBinder, Intent intent, IBinder iBinder2) throws RemoteException;

    ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender iIntentSender, int i) throws RemoteException;

    boolean refContentProvider(IBinder iBinder, int i, int i2) throws RemoteException;

    boolean registerForegroundServiceObserver(IForegroundServiceObserver iForegroundServiceObserver) throws RemoteException;

    boolean registerIntentSenderCancelListenerEx(IIntentSender iIntentSender, IResultReceiver iResultReceiver) throws RemoteException;

    void registerProcessObserver(IProcessObserver iProcessObserver) throws RemoteException;

    Intent registerReceiver(IApplicationThread iApplicationThread, String str, IIntentReceiver iIntentReceiver, IntentFilter intentFilter, String str2, int i, int i2) throws RemoteException;

    Intent registerReceiverWithFeature(IApplicationThread iApplicationThread, String str, String str2, String str3, IIntentReceiver iIntentReceiver, IntentFilter intentFilter, String str4, int i, int i2) throws RemoteException;

    void registerStrictModeCallback(IBinder iBinder) throws RemoteException;

    void registerTaskStackListener(ITaskStackListener iTaskStackListener) throws RemoteException;

    void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback iUidFrozenStateChangedCallback) throws RemoteException;

    void registerUidObserver(IUidObserver iUidObserver, int i, int i2, String str) throws RemoteException;

    IBinder registerUidObserverForUids(IUidObserver iUidObserver, int i, int i2, String str, int[] iArr) throws RemoteException;

    void registerUserSwitchObserver(IUserSwitchObserver iUserSwitchObserver, String str) throws RemoteException;

    void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener iApplicationStartInfoCompleteListener, int i) throws RemoteException;

    void removeContentProvider(IBinder iBinder, boolean z) throws RemoteException;

    @Deprecated
    void removeContentProviderExternal(String str, IBinder iBinder) throws RemoteException;

    void removeContentProviderExternalAsUser(String str, IBinder iBinder, int i) throws RemoteException;

    void removeOverridePermissionState(int i, int i2, String str) throws RemoteException;

    boolean removeTask(int i) throws RemoteException;

    void removeUidFromObserver(IBinder iBinder, String str, int i) throws RemoteException;

    void reportStartInfoViewTimestamps(long j, long j2) throws RemoteException;

    void requestBugReport(int i) throws RemoteException;

    void requestBugReportWithDescription(String str, String str2, int i) throws RemoteException;

    void requestBugReportWithExtraAttachment(Uri uri) throws RemoteException;

    void requestFullBugReport() throws RemoteException;

    void requestInteractiveBugReport() throws RemoteException;

    void requestInteractiveBugReportWithDescription(String str, String str2) throws RemoteException;

    void requestRemoteBugReport(long j) throws RemoteException;

    void requestSystemServerHeapDump() throws RemoteException;

    void requestTelephonyBugReport(String str, String str2) throws RemoteException;

    void requestWifiBugReport(String str, String str2) throws RemoteException;

    void resetAppErrors() throws RemoteException;

    void resizeTask(int i, Rect rect, int i2) throws RemoteException;

    void restart() throws RemoteException;

    int restartUserInBackground(int i, int i2) throws RemoteException;

    void resumeAppSwitches() throws RemoteException;

    void revokeUriPermission(IApplicationThread iApplicationThread, String str, Uri uri, int i, int i2) throws RemoteException;

    void scheduleApplicationInfoChanged(List<String> list, int i) throws RemoteException;

    void sendIdleJobTrigger() throws RemoteException;

    int sendIntentSender(IApplicationThread iApplicationThread, IIntentSender iIntentSender, IBinder iBinder, int i, Intent intent, String str, IIntentReceiver iIntentReceiver, String str2, Bundle bundle) throws RemoteException;

    void serviceDoneExecuting(IBinder iBinder, int i, int i2, int i3, Intent intent) throws RemoteException;

    void setActivityController(IActivityController iActivityController, boolean z) throws RemoteException;

    void setActivityLocusContext(ComponentName componentName, LocusId locusId, IBinder iBinder) throws RemoteException;

    void setAgentApp(String str, String str2) throws RemoteException;

    void setAlwaysFinish(boolean z) throws RemoteException;

    void setDebugApp(String str, boolean z, boolean z2) throws RemoteException;

    void setDeterministicUidIdle(boolean z) throws RemoteException;

    void setDumpHeapDebugLimit(String str, int i, long j, String str2) throws RemoteException;

    void setFocusedRootTask(int i) throws RemoteException;

    void setHasTopUi(boolean z) throws RemoteException;

    void setPackageScreenCompatMode(String str, int i) throws RemoteException;

    void setPersistentVrThread(int i) throws RemoteException;

    void setProcessImportant(IBinder iBinder, int i, boolean z, String str) throws RemoteException;

    void setProcessLimit(int i) throws RemoteException;

    boolean setProcessMemoryTrimLevel(String str, int i, int i2) throws RemoteException;

    void setProcessStateSummary(byte[] bArr) throws RemoteException;

    void setRenderThread(int i) throws RemoteException;

    void setRequestedOrientation(IBinder iBinder, int i) throws RemoteException;

    void setServiceForeground(ComponentName componentName, IBinder iBinder, int i, Notification notification, int i2, int i3) throws RemoteException;

    void setStopUserOnSwitch(int i) throws RemoteException;

    void setTaskResizeable(int i, int i2) throws RemoteException;

    void setThemeOverlayReady(int i) throws RemoteException;

    void setUserIsMonkey(boolean z) throws RemoteException;

    boolean shouldServiceTimeOut(ComponentName componentName, IBinder iBinder) throws RemoteException;

    void showBootMessage(CharSequence charSequence, boolean z) throws RemoteException;

    void showWaitingForDebugger(IApplicationThread iApplicationThread, boolean z) throws RemoteException;

    boolean shutdown(int i) throws RemoteException;

    void signalPersistentProcesses(int i) throws RemoteException;

    @Deprecated
    int startActivity(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle) throws RemoteException;

    @Deprecated
    int startActivityAsUser(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle, int i3) throws RemoteException;

    int startActivityAsUserWithFeature(IApplicationThread iApplicationThread, String str, String str2, Intent intent, String str3, IBinder iBinder, String str4, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle, int i3) throws RemoteException;

    int startActivityFromRecents(int i, Bundle bundle) throws RemoteException;

    int startActivityWithFeature(IApplicationThread iApplicationThread, String str, String str2, Intent intent, String str3, IBinder iBinder, String str4, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle) throws RemoteException;

    boolean startBinderTracking() throws RemoteException;

    void startConfirmDeviceCredentialIntent(Intent intent, Bundle bundle) throws RemoteException;

    void startDelegateShellPermissionIdentity(int i, String[] strArr) throws RemoteException;

    boolean startInstrumentation(ComponentName componentName, String str, int i, Bundle bundle, IInstrumentationWatcher iInstrumentationWatcher, IUiAutomationConnection iUiAutomationConnection, int i2, String str2) throws RemoteException;

    boolean startProfile(int i) throws RemoteException;

    boolean startProfileWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    ComponentName startService(IApplicationThread iApplicationThread, Intent intent, String str, boolean z, String str2, String str3, int i) throws RemoteException;

    void startSystemLockTaskMode(int i) throws RemoteException;

    boolean startUserInBackground(int i) throws RemoteException;

    boolean startUserInBackgroundVisibleOnDisplay(int i, int i2, IProgressListener iProgressListener) throws RemoteException;

    boolean startUserInBackgroundWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    boolean startUserInForegroundWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    void stopAppForUser(String str, int i) throws RemoteException;

    void stopAppSwitches() throws RemoteException;

    boolean stopBinderTrackingAndDump(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    void stopDelegateShellPermissionIdentity() throws RemoteException;

    boolean stopProfile(int i) throws RemoteException;

    int stopService(IApplicationThread iApplicationThread, Intent intent, String str, int i) throws RemoteException;

    boolean stopServiceToken(ComponentName componentName, IBinder iBinder, int i) throws RemoteException;

    int stopUser(int i, boolean z, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserExceptCertainProfiles(int i, boolean z, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserWithCallback(int i, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserWithDelayedLocking(int i, IStopUserCallback iStopUserCallback) throws RemoteException;

    void suppressResizeConfigChanges(boolean z) throws RemoteException;

    boolean switchUser(int i) throws RemoteException;

    void unbindBackupAgent(ApplicationInfo applicationInfo) throws RemoteException;

    void unbindFinished(IBinder iBinder, Intent intent, boolean z) throws RemoteException;

    boolean unbindService(IServiceConnection iServiceConnection) throws RemoteException;

    void unbroadcastIntent(IApplicationThread iApplicationThread, Intent intent, int i) throws RemoteException;

    void unhandledBack() throws RemoteException;

    @Deprecated
    boolean unlockUser(int i, byte[] bArr, byte[] bArr2, IProgressListener iProgressListener) throws RemoteException;

    boolean unlockUser2(int i, IProgressListener iProgressListener) throws RemoteException;

    void unregisterIntentSenderCancelListener(IIntentSender iIntentSender, IResultReceiver iResultReceiver) throws RemoteException;

    void unregisterProcessObserver(IProcessObserver iProcessObserver) throws RemoteException;

    void unregisterReceiver(IIntentReceiver iIntentReceiver) throws RemoteException;

    void unregisterTaskStackListener(ITaskStackListener iTaskStackListener) throws RemoteException;

    void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback iUidFrozenStateChangedCallback) throws RemoteException;

    void unregisterUidObserver(IUidObserver iUidObserver) throws RemoteException;

    void unregisterUserSwitchObserver(IUserSwitchObserver iUserSwitchObserver) throws RemoteException;

    void unstableProviderDied(IBinder iBinder) throws RemoteException;

    boolean updateConfiguration(Configuration configuration) throws RemoteException;

    void updateLockTaskPackages(int i, String[] strArr) throws RemoteException;

    boolean updateMccMncConfiguration(String str, String str2) throws RemoteException;

    void updatePersistentConfiguration(Configuration configuration) throws RemoteException;

    void updatePersistentConfigurationWithAttribution(Configuration configuration, String str, String str2) throws RemoteException;

    void updateServiceGroup(IServiceConnection iServiceConnection, int i, int i2) throws RemoteException;

    void waitForBroadcastBarrier() throws RemoteException;

    void waitForBroadcastIdle() throws RemoteException;

    void waitForNetworkStateUpdate(long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IActivityManager {
        @Override // android.app.IActivityManager
        public ParcelFileDescriptor openContentUri(String uriString) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void registerUidObserver(IUidObserver observer, int which, int cutpoint, String callingPackage) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUidObserver(IUidObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public IBinder registerUidObserverForUids(IUidObserver observer, int which, int cutpoint, String callingPackage, int[] uids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void addUidToObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeUidFromObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isUidActive(int uid, String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int getUidProcessState(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkPermission(String permission, int pid, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void logFgsApiBegin(int apiType, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void logFgsApiEnd(int apiType, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void logFgsApiStateChanged(int apiType, int state, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void handleApplicationCrash(IBinder app, ApplicationErrorReport.ParcelableCrashInfo crashInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int startActivity(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int startActivityWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unhandledBack() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean finishActivity(IBinder token, int code, Intent data, int finishTask) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public Intent registerReceiver(IApplicationThread caller, String callerPackage, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public Intent registerReceiverWithFeature(IApplicationThread caller, String callerPackage, String callingFeatureId, String receiverId, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void unregisterReceiver(IIntentReceiver receiver) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int broadcastIntent(IApplicationThread caller, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int broadcastIntentWithFeature(IApplicationThread caller, String callingFeatureId, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, String[] excludePermissions, String[] excludePackages, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unbroadcastIntent(IApplicationThread caller, Intent intent, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishReceiver(IBinder who, int resultCode, String resultData, Bundle map, boolean abortBroadcast, int flags) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void attachApplication(IApplicationThread app, long startSeq) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishAttachApplication(long startSeq, long timestampApplicationOnCreateNs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningTaskInfo> getTasks(int maxNum) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void moveTaskToFront(IApplicationThread caller, String callingPackage, int task, int flags, Bundle options) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getTaskForActivity(IBinder token, boolean onlyRoot) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public ContentProviderHolder getContentProvider(IApplicationThread caller, String callingPackage, String name, int userId, boolean stable) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void publishContentProviders(IApplicationThread caller, List<ContentProviderHolder> providers) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean refContentProvider(IBinder connection, int stableDelta, int unstableDelta) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public PendingIntent getRunningServiceControlPanel(ComponentName service) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public ComponentName startService(IApplicationThread caller, Intent service, String resolvedType, boolean requireForeground, String callingPackage, String callingFeatureId, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int stopService(IApplicationThread caller, Intent service, String resolvedType, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int bindService(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String callingPackage, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int bindServiceInstance(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String instanceName, String callingPackage, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void updateServiceGroup(IServiceConnection connection, int group, int importance) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean unbindService(IServiceConnection connection) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void publishService(IBinder token, Intent intent, IBinder service) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setDebugApp(String packageName, boolean waitForDebugger, boolean persistent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAgentApp(String packageName, String agent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAlwaysFinish(boolean enabled) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startInstrumentation(ComponentName className, String profileFile, int flags, Bundle arguments, IInstrumentationWatcher watcher, IUiAutomationConnection connection, int userId, String abiOverride) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void addInstrumentationResults(IApplicationThread target, Bundle results) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishInstrumentation(IApplicationThread target, int resultCode, Bundle results) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Configuration getConfiguration() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean updateConfiguration(Configuration values) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean updateMccMncConfiguration(String mcc, String mnc) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopServiceToken(ComponentName className, IBinder token, int startId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setProcessLimit(int max) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getProcessLimit() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkUriPermission(Uri uri, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkContentUriPermissionFull(Uri uri, int pid, int uid, int mode, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int[] checkUriPermissions(List<Uri> uris, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void grantUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void revokeUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setActivityController(IActivityController watcher, boolean imAMonkey) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void showWaitingForDebugger(IApplicationThread who, boolean waiting) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void signalPersistentProcesses(int signal) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice getRecentTasks(int maxNum, int flags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void serviceDoneExecuting(IBinder token, int type, int startId, int res, Intent intent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public IIntentSender getIntentSender(int type, String packageName, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public IIntentSender getIntentSenderWithFeature(int type, String packageName, String featureId, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void cancelIntentSender(IIntentSender sender) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender sender) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean registerIntentSenderCancelListenerEx(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void unregisterIntentSenderCancelListener(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void enterSafeMode() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteWakeupAlarm(IIntentSender sender, WorkSource workSource, int sourceUid, String sourcePkg, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeContentProvider(IBinder connection, boolean stable) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setRequestedOrientation(IBinder token, int requestedOrientation) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unbindFinished(IBinder token, Intent service, boolean doRebind) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessImportant(IBinder token, int pid, boolean isForeground, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setServiceForeground(ComponentName className, IBinder token, int id, Notification notification, int flags, int foregroundServiceType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getForegroundServiceType(ComponentName className, IBinder token) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean moveActivityTaskToBack(IBinder token, boolean nonRoot) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void getMemoryInfo(ActivityManager.MemoryInfo outInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void stopAppForUser(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean registerForegroundServiceObserver(IForegroundServiceObserver callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void forceStopPackage(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void forceStopPackageEvenWhenStopping(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean killPids(int[] pids, String reason, boolean secure) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningServiceInfo> getServices(int maxNum, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public IBinder peekService(Intent service, String resolvedType, String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean profileControl(String process, int userId, boolean start, ProfilerInfo profilerInfo, int profileType) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean shutdown(int timeout) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void stopAppSwitches() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resumeAppSwitches() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean bindBackupAgent(String packageName, int backupRestoreMode, int targetUserId, int backupDestination) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void backupAgentCreated(String packageName, IBinder agent, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unbindBackupAgent(ApplicationInfo appInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int handleIncomingUser(int callingPid, int callingUid, int userId, boolean allowAll, boolean requireFull, String name, String callerPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void addPackageDependency(String packageName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void killApplication(String pkg, int appId, int userId, String reason, int exitInfoReason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void closeSystemDialogs(String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killApplicationProcess(String processName, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean handleApplicationWtf(IBinder app, String tag, boolean system, ApplicationErrorReport.ParcelableCrashInfo crashInfo, int immediateCallerPid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killBackgroundProcesses(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isUserAMonkey() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<ApplicationInfo> getRunningExternalApplications() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void finishHeavyWeightApp() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void handleApplicationStrictModeViolation(IBinder app, int penaltyMask, StrictMode.ViolationInfo crashInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerStrictModeCallback(IBinder binder) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isTopActivityImmersive() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void crashApplicationWithType(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void crashApplicationWithTypeWithExtras(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId, Bundle extras) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void getMimeTypeFilterAsync(Uri uri, int userId, RemoteCallback resultCallback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean dumpHeap(String process, int userId, boolean managed, boolean mallocInfo, boolean runGc, String dumpBitmaps, String path, ParcelFileDescriptor fd, RemoteCallback finishCallback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isUserRunning(int userid, int flags) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setPackageScreenCompatMode(String packageName, int mode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean switchUser(int userid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public String getSwitchingFromUserMessage() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String getSwitchingToUserMessage() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void setStopUserOnSwitch(int value) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean removeTask(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void registerProcessObserver(IProcessObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterProcessObserver(IProcessObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isIntentSenderTargetedToPackage(IIntentSender sender) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void updatePersistentConfiguration(Configuration values) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updatePersistentConfigurationWithAttribution(Configuration values, String callingPackageName, String callingAttributionTag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public long[] getProcessPss(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void showBootMessage(CharSequence msg, boolean always) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void killAllBackgroundProcesses() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ContentProviderHolder getContentProviderExternal(String name, int userId, IBinder token, String tag) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void removeContentProviderExternal(String name, IBinder token) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeContentProviderExternalAsUser(String name, IBinder token, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void getMyMemoryState(ActivityManager.RunningAppProcessInfo outInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean killProcessesBelowForeground(String reason) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public UserInfo getCurrentUser() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int getCurrentUserId() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int getLaunchedFromUid(IBinder activityToken) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unstableProviderDied(IBinder connection) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isIntentSenderAnActivity(IIntentSender sender) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int startActivityAsUser(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int startActivityAsUserWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUser(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserWithCallback(int userid, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserExceptCertainProfiles(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserWithDelayedLocking(int userid, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void registerUserSwitchObserver(IUserSwitchObserver observer, String name) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUserSwitchObserver(IUserSwitchObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int[] getRunningUserIds() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void requestSystemServerHeapDump() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReport(int bugreportType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReportWithDescription(String shareTitle, String shareDescription, int bugreportType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestTelephonyBugReport(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestWifiBugReport(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestInteractiveBugReportWithDescription(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestInteractiveBugReport() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReportWithExtraAttachment(Uri extraAttachment) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestFullBugReport() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestRemoteBugReport(long nonce) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean launchBugReportHandlerApp() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<String> getBugreportWhitelistedPackages() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public Intent getIntentForIntentSender(IIntentSender sender) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String getLaunchedFromPackage(IBinder activityToken) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killUid(int appId, int userId, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setUserIsMonkey(boolean monkey) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void hang(IBinder who, boolean allowRestart) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void moveTaskToRootTask(int taskId, int rootTaskId, boolean toTop) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setFocusedRootTask(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void restart() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void performIdleMaintenance() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void appNotRespondingViaProvider(IBinder connection) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Rect getTaskBounds(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean setProcessMemoryTrimLevel(String process, int userId, int level) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public String getTagForIntentSender(IIntentSender sender, String prefix) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackground(int userid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isInLockTaskMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int startActivityFromRecents(int taskId, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void startSystemLockTaskMode(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isTopOfTask(IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void bootAnimationComplete() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setThemeOverlayReady(int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerTaskStackListener(ITaskStackListener listener) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterTaskStackListener(ITaskStackListener listener) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyCleartextNetwork(int uid, byte[] firstPacket) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setTaskResizeable(int taskId, int resizeableMode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resizeTask(int taskId, Rect bounds, int resizeMode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getLockTaskModeState() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void setDumpHeapDebugLimit(String processName, int uid, long maxMemSize, String reportPackage) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void dumpHeapFinished(String path) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAlarmStart(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAlarmFinish(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getPackageProcessState(String packageName, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean startBinderTracking() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopBinderTrackingAndDump(ParcelFileDescriptor fd) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void suppressResizeConfigChanges(boolean suppress) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean unlockUser(int userid, byte[] token, byte[] secret, IProgressListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean unlockUser2(int userId, IProgressListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killPackageDependents(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void makePackageIdle(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setDeterministicUidIdle(boolean deterministic) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getMemoryTrimLevel() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean isVrModePackageEnabled(ComponentName packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void notifyLockedProfile(int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void startConfirmDeviceCredentialIntent(Intent intent, Bundle options) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void sendIdleJobTrigger() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int sendIntentSender(IApplicationThread caller, IIntentSender target, IBinder whitelistToken, int code, Intent intent, String resolvedType, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean isBackgroundRestricted(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setRenderThread(int tid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setHasTopUi(boolean hasTopUi) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void cancelTaskWindowTransition(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void scheduleApplicationInfoChanged(List<String> packageNames, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setPersistentVrThread(int tid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void waitForNetworkStateUpdate(long procStateSeq) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void backgroundAllowlistUid(int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackgroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void startDelegateShellPermissionIdentity(int uid, String[] permissions) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void stopDelegateShellPermissionIdentity() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<String> getDelegatedShellPermissions() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public ParcelFileDescriptor getLifeMonitor() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInForegroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void appNotResponding(String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String packageName, int maxNum, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void addStartInfoTimestamp(int key, long timestampNs, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void reportStartInfoViewTimestamps(long renderThreadDrawStartTimeNs, long framePresentedTimeNs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String packageName, int pid, int maxNum, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killProcessesWhenImperceptible(int[] pids, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setActivityLocusContext(ComponentName activity, LocusId locusId, IBinder appToken) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessStateSummary(byte[] state) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isAppFreezerSupported() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isAppFreezerEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killUidForPermissionChange(int appId, int userId, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resetAppErrors() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean enableAppFreezer(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean enableFgsNotificationRateLimit(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void holdLock(IBinder token, int durationMs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender sender, int matchFlags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int getUidProcessCapabilities(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void waitForBroadcastIdle() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void waitForBroadcastBarrier() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void forceDelayBroadcastDelivery(String targetPackage, long delayedDurationMs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isProcessFrozen(int pid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int getBackgroundRestrictionExemptionReason(int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackgroundVisibleOnDisplay(int userid, int displayId, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean startProfileWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int restartUserInBackground(int userId, int userStartMode) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean shouldServiceTimeOut(ComponentName className, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean hasServiceTimeLimitExceeded(ComponentName className, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int[] getUidFrozenState(int[] uids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int checkPermissionForDevice(String permission, int pid, int uid, int deviceId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void frozenBinderTransactionDetected(int debugPid, int code, int flags, int err) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getBindingUidProcessState(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public long getUidLastIdleElapsedTime(int uid, String callingPackage) throws RemoteException {
            return 0L;
        }

        @Override // android.app.IActivityManager
        public void addOverridePermissionState(int originatingUid, int uid, String permission, int result) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeOverridePermissionState(int originatingUid, int uid, String permission) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void clearOverridePermissionStates(int originatingUid, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void clearAllOverridePermissionStates(int originatingUid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAppRestrictionEnabled(String packageName, int uid, int restrictionType, boolean enabled, int reason, String subReason, int source, long threshold) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IActivityManager {
        public static final String DESCRIPTOR = "android.app.IActivityManager";
        static final int TRANSACTION_addApplicationStartInfoCompleteListener = 224;
        static final int TRANSACTION_addInstrumentationResults = 45;
        static final int TRANSACTION_addOverridePermissionState = 261;
        static final int TRANSACTION_addPackageDependency = 97;
        static final int TRANSACTION_addStartInfoTimestamp = 226;
        static final int TRANSACTION_addUidToObserver = 5;
        static final int TRANSACTION_appNotResponding = 222;
        static final int TRANSACTION_appNotRespondingViaProvider = 171;
        static final int TRANSACTION_attachApplication = 25;
        static final int TRANSACTION_backgroundAllowlistUid = 215;
        static final int TRANSACTION_backupAgentCreated = 94;
        static final int TRANSACTION_bindBackupAgent = 93;
        static final int TRANSACTION_bindService = 36;
        static final int TRANSACTION_bindServiceInstance = 37;
        static final int TRANSACTION_bootAnimationComplete = 180;
        static final int TRANSACTION_broadcastIntent = 21;
        static final int TRANSACTION_broadcastIntentWithFeature = 22;
        static final int TRANSACTION_cancelIntentSender = 65;
        static final int TRANSACTION_cancelTaskWindowTransition = 211;
        static final int TRANSACTION_checkContentUriPermissionFull = 54;
        static final int TRANSACTION_checkPermission = 9;
        static final int TRANSACTION_checkPermissionForDevice = 257;
        static final int TRANSACTION_checkUriPermission = 53;
        static final int TRANSACTION_checkUriPermissions = 55;
        static final int TRANSACTION_clearAllOverridePermissionStates = 264;
        static final int TRANSACTION_clearApplicationUserData = 80;
        static final int TRANSACTION_clearOverridePermissionStates = 263;
        static final int TRANSACTION_closeSystemDialogs = 99;
        static final int TRANSACTION_crashApplicationWithType = 110;
        static final int TRANSACTION_crashApplicationWithTypeWithExtras = 111;
        static final int TRANSACTION_dumpHeap = 113;
        static final int TRANSACTION_dumpHeapFinished = 189;
        static final int TRANSACTION_enableAppFreezer = 236;
        static final int TRANSACTION_enableFgsNotificationRateLimit = 237;
        static final int TRANSACTION_enterSafeMode = 69;
        static final int TRANSACTION_finishActivity = 17;
        static final int TRANSACTION_finishAttachApplication = 26;
        static final int TRANSACTION_finishHeavyWeightApp = 106;
        static final int TRANSACTION_finishInstrumentation = 46;
        static final int TRANSACTION_finishReceiver = 24;
        static final int TRANSACTION_forceDelayBroadcastDelivery = 245;
        static final int TRANSACTION_forceStopPackage = 83;
        static final int TRANSACTION_forceStopPackageEvenWhenStopping = 84;
        static final int TRANSACTION_frozenBinderTransactionDetected = 258;
        static final int TRANSACTION_getAllRootTaskInfos = 165;
        static final int TRANSACTION_getBackgroundRestrictionExemptionReason = 247;
        static final int TRANSACTION_getBindingUidProcessState = 259;
        static final int TRANSACTION_getBugreportWhitelistedPackages = 159;
        static final int TRANSACTION_getConfiguration = 47;
        static final int TRANSACTION_getContentProvider = 30;
        static final int TRANSACTION_getContentProviderExternal = 129;
        static final int TRANSACTION_getCurrentUser = 134;
        static final int TRANSACTION_getCurrentUserId = 135;
        static final int TRANSACTION_getDelegatedShellPermissions = 219;
        static final int TRANSACTION_getDisplayIdsForStartingVisibleBackgroundUsers = 251;
        static final int TRANSACTION_getFocusedRootTaskInfo = 168;
        static final int TRANSACTION_getForegroundServiceType = 76;
        static final int TRANSACTION_getHistoricalProcessExitReasons = 228;
        static final int TRANSACTION_getHistoricalProcessStartReasons = 223;
        static final int TRANSACTION_getInfoForIntentSender = 66;
        static final int TRANSACTION_getIntentForIntentSender = 160;
        static final int TRANSACTION_getIntentSender = 63;
        static final int TRANSACTION_getIntentSenderWithFeature = 64;
        static final int TRANSACTION_getLaunchedFromPackage = 161;
        static final int TRANSACTION_getLaunchedFromUid = 136;
        static final int TRANSACTION_getLifeMonitor = 220;
        static final int TRANSACTION_getLockTaskModeState = 187;
        static final int TRANSACTION_getMemoryInfo = 78;
        static final int TRANSACTION_getMemoryTrimLevel = 202;
        static final int TRANSACTION_getMimeTypeFilterAsync = 112;
        static final int TRANSACTION_getMyMemoryState = 132;
        static final int TRANSACTION_getPackageProcessState = 193;
        static final int TRANSACTION_getProcessLimit = 52;
        static final int TRANSACTION_getProcessMemoryInfo = 100;
        static final int TRANSACTION_getProcessPss = 126;
        static final int TRANSACTION_getProcessesInErrorState = 79;
        static final int TRANSACTION_getRecentTasks = 61;
        static final int TRANSACTION_getRunningAppProcesses = 87;
        static final int TRANSACTION_getRunningExternalApplications = 105;
        static final int TRANSACTION_getRunningServiceControlPanel = 33;
        static final int TRANSACTION_getRunningUserIds = 147;
        static final int TRANSACTION_getServices = 86;
        static final int TRANSACTION_getSwitchingFromUserMessage = 117;
        static final int TRANSACTION_getSwitchingToUserMessage = 118;
        static final int TRANSACTION_getTagForIntentSender = 174;
        static final int TRANSACTION_getTaskBounds = 172;
        static final int TRANSACTION_getTaskForActivity = 29;
        static final int TRANSACTION_getTasks = 27;
        static final int TRANSACTION_getUidFrozenState = 256;
        static final int TRANSACTION_getUidLastIdleElapsedTime = 260;
        static final int TRANSACTION_getUidProcessCapabilities = 242;
        static final int TRANSACTION_getUidProcessState = 8;
        static final int TRANSACTION_grantUriPermission = 56;
        static final int TRANSACTION_handleApplicationCrash = 13;
        static final int TRANSACTION_handleApplicationStrictModeViolation = 107;
        static final int TRANSACTION_handleApplicationWtf = 102;
        static final int TRANSACTION_handleIncomingUser = 96;
        static final int TRANSACTION_hang = 164;
        static final int TRANSACTION_hasServiceTimeLimitExceeded = 253;
        static final int TRANSACTION_holdLock = 238;
        static final int TRANSACTION_isAppFreezerEnabled = 233;
        static final int TRANSACTION_isAppFreezerSupported = 232;
        static final int TRANSACTION_isBackgroundRestricted = 208;
        static final int TRANSACTION_isInLockTaskMode = 176;
        static final int TRANSACTION_isIntentSenderAnActivity = 138;
        static final int TRANSACTION_isIntentSenderTargetedToPackage = 123;
        static final int TRANSACTION_isProcessFrozen = 246;
        static final int TRANSACTION_isTopActivityImmersive = 109;
        static final int TRANSACTION_isTopOfTask = 179;
        static final int TRANSACTION_isUidActive = 7;
        static final int TRANSACTION_isUserAMonkey = 104;
        static final int TRANSACTION_isUserRunning = 114;
        static final int TRANSACTION_isVrModePackageEnabled = 203;
        static final int TRANSACTION_killAllBackgroundProcesses = 128;
        static final int TRANSACTION_killApplication = 98;
        static final int TRANSACTION_killApplicationProcess = 101;
        static final int TRANSACTION_killBackgroundProcesses = 103;
        static final int TRANSACTION_killPackageDependents = 199;
        static final int TRANSACTION_killPids = 85;
        static final int TRANSACTION_killProcessesBelowForeground = 133;
        static final int TRANSACTION_killProcessesWhenImperceptible = 229;
        static final int TRANSACTION_killUid = 162;
        static final int TRANSACTION_killUidForPermissionChange = 234;
        static final int TRANSACTION_launchBugReportHandlerApp = 158;
        static final int TRANSACTION_logFgsApiBegin = 10;
        static final int TRANSACTION_logFgsApiEnd = 11;
        static final int TRANSACTION_logFgsApiStateChanged = 12;
        static final int TRANSACTION_makePackageIdle = 200;
        static final int TRANSACTION_moveActivityTaskToBack = 77;
        static final int TRANSACTION_moveTaskToFront = 28;
        static final int TRANSACTION_moveTaskToRootTask = 166;
        static final int TRANSACTION_noteAlarmFinish = 192;
        static final int TRANSACTION_noteAlarmStart = 191;
        static final int TRANSACTION_noteAppRestrictionEnabled = 265;
        static final int TRANSACTION_noteWakeupAlarm = 70;
        static final int TRANSACTION_notifyCleartextNetwork = 184;
        static final int TRANSACTION_notifyLockedProfile = 204;
        static final int TRANSACTION_openContentUri = 1;
        static final int TRANSACTION_peekService = 88;
        static final int TRANSACTION_performIdleMaintenance = 170;
        static final int TRANSACTION_profileControl = 89;
        static final int TRANSACTION_publishContentProviders = 31;
        static final int TRANSACTION_publishService = 40;
        static final int TRANSACTION_queryIntentComponentsForIntentSender = 241;
        static final int TRANSACTION_refContentProvider = 32;
        static final int TRANSACTION_registerForegroundServiceObserver = 82;
        static final int TRANSACTION_registerIntentSenderCancelListenerEx = 67;
        static final int TRANSACTION_registerProcessObserver = 121;
        static final int TRANSACTION_registerReceiver = 18;
        static final int TRANSACTION_registerReceiverWithFeature = 19;
        static final int TRANSACTION_registerStrictModeCallback = 108;
        static final int TRANSACTION_registerTaskStackListener = 182;
        static final int TRANSACTION_registerUidFrozenStateChangedCallback = 254;
        static final int TRANSACTION_registerUidObserver = 2;
        static final int TRANSACTION_registerUidObserverForUids = 4;
        static final int TRANSACTION_registerUserSwitchObserver = 145;
        static final int TRANSACTION_removeApplicationStartInfoCompleteListener = 225;
        static final int TRANSACTION_removeContentProvider = 71;
        static final int TRANSACTION_removeContentProviderExternal = 130;
        static final int TRANSACTION_removeContentProviderExternalAsUser = 131;
        static final int TRANSACTION_removeOverridePermissionState = 262;
        static final int TRANSACTION_removeTask = 120;
        static final int TRANSACTION_removeUidFromObserver = 6;
        static final int TRANSACTION_reportStartInfoViewTimestamps = 227;
        static final int TRANSACTION_requestBugReport = 149;
        static final int TRANSACTION_requestBugReportWithDescription = 150;
        static final int TRANSACTION_requestBugReportWithExtraAttachment = 155;
        static final int TRANSACTION_requestFullBugReport = 156;
        static final int TRANSACTION_requestInteractiveBugReport = 154;
        static final int TRANSACTION_requestInteractiveBugReportWithDescription = 153;
        static final int TRANSACTION_requestRemoteBugReport = 157;
        static final int TRANSACTION_requestSystemServerHeapDump = 148;
        static final int TRANSACTION_requestTelephonyBugReport = 151;
        static final int TRANSACTION_requestWifiBugReport = 152;
        static final int TRANSACTION_resetAppErrors = 235;
        static final int TRANSACTION_resizeTask = 186;
        static final int TRANSACTION_restart = 169;
        static final int TRANSACTION_restartUserInBackground = 250;
        static final int TRANSACTION_resumeAppSwitches = 92;
        static final int TRANSACTION_revokeUriPermission = 57;
        static final int TRANSACTION_scheduleApplicationInfoChanged = 212;
        static final int TRANSACTION_sendIdleJobTrigger = 206;
        static final int TRANSACTION_sendIntentSender = 207;
        static final int TRANSACTION_serviceDoneExecuting = 62;
        static final int TRANSACTION_setActivityController = 58;
        static final int TRANSACTION_setActivityLocusContext = 230;
        static final int TRANSACTION_setAgentApp = 42;
        static final int TRANSACTION_setAlwaysFinish = 43;
        static final int TRANSACTION_setDebugApp = 41;
        static final int TRANSACTION_setDeterministicUidIdle = 201;
        static final int TRANSACTION_setDumpHeapDebugLimit = 188;
        static final int TRANSACTION_setFocusedRootTask = 167;
        static final int TRANSACTION_setHasTopUi = 210;
        static final int TRANSACTION_setPackageScreenCompatMode = 115;
        static final int TRANSACTION_setPersistentVrThread = 213;
        static final int TRANSACTION_setProcessImportant = 74;
        static final int TRANSACTION_setProcessLimit = 51;
        static final int TRANSACTION_setProcessMemoryTrimLevel = 173;
        static final int TRANSACTION_setProcessStateSummary = 231;
        static final int TRANSACTION_setRenderThread = 209;
        static final int TRANSACTION_setRequestedOrientation = 72;
        static final int TRANSACTION_setServiceForeground = 75;
        static final int TRANSACTION_setStopUserOnSwitch = 119;
        static final int TRANSACTION_setTaskResizeable = 185;
        static final int TRANSACTION_setThemeOverlayReady = 181;
        static final int TRANSACTION_setUserIsMonkey = 163;
        static final int TRANSACTION_shouldServiceTimeOut = 252;
        static final int TRANSACTION_showBootMessage = 127;
        static final int TRANSACTION_showWaitingForDebugger = 59;
        static final int TRANSACTION_shutdown = 90;
        static final int TRANSACTION_signalPersistentProcesses = 60;
        static final int TRANSACTION_startActivity = 14;
        static final int TRANSACTION_startActivityAsUser = 139;
        static final int TRANSACTION_startActivityAsUserWithFeature = 140;
        static final int TRANSACTION_startActivityFromRecents = 177;
        static final int TRANSACTION_startActivityWithFeature = 15;
        static final int TRANSACTION_startBinderTracking = 194;
        static final int TRANSACTION_startConfirmDeviceCredentialIntent = 205;
        static final int TRANSACTION_startDelegateShellPermissionIdentity = 217;
        static final int TRANSACTION_startInstrumentation = 44;
        static final int TRANSACTION_startProfile = 239;
        static final int TRANSACTION_startProfileWithListener = 249;
        static final int TRANSACTION_startService = 34;
        static final int TRANSACTION_startSystemLockTaskMode = 178;
        static final int TRANSACTION_startUserInBackground = 175;
        static final int TRANSACTION_startUserInBackgroundVisibleOnDisplay = 248;
        static final int TRANSACTION_startUserInBackgroundWithListener = 216;
        static final int TRANSACTION_startUserInForegroundWithListener = 221;
        static final int TRANSACTION_stopAppForUser = 81;
        static final int TRANSACTION_stopAppSwitches = 91;
        static final int TRANSACTION_stopBinderTrackingAndDump = 195;
        static final int TRANSACTION_stopDelegateShellPermissionIdentity = 218;
        static final int TRANSACTION_stopProfile = 240;
        static final int TRANSACTION_stopService = 35;
        static final int TRANSACTION_stopServiceToken = 50;
        static final int TRANSACTION_stopUser = 141;
        static final int TRANSACTION_stopUserExceptCertainProfiles = 143;
        static final int TRANSACTION_stopUserWithCallback = 142;
        static final int TRANSACTION_stopUserWithDelayedLocking = 144;
        static final int TRANSACTION_suppressResizeConfigChanges = 196;
        static final int TRANSACTION_switchUser = 116;
        static final int TRANSACTION_unbindBackupAgent = 95;
        static final int TRANSACTION_unbindFinished = 73;
        static final int TRANSACTION_unbindService = 39;
        static final int TRANSACTION_unbroadcastIntent = 23;
        static final int TRANSACTION_unhandledBack = 16;
        static final int TRANSACTION_unlockUser = 197;
        static final int TRANSACTION_unlockUser2 = 198;
        static final int TRANSACTION_unregisterIntentSenderCancelListener = 68;
        static final int TRANSACTION_unregisterProcessObserver = 122;
        static final int TRANSACTION_unregisterReceiver = 20;
        static final int TRANSACTION_unregisterTaskStackListener = 183;
        static final int TRANSACTION_unregisterUidFrozenStateChangedCallback = 255;
        static final int TRANSACTION_unregisterUidObserver = 3;
        static final int TRANSACTION_unregisterUserSwitchObserver = 146;
        static final int TRANSACTION_unstableProviderDied = 137;
        static final int TRANSACTION_updateConfiguration = 48;
        static final int TRANSACTION_updateLockTaskPackages = 190;
        static final int TRANSACTION_updateMccMncConfiguration = 49;
        static final int TRANSACTION_updatePersistentConfiguration = 124;
        static final int TRANSACTION_updatePersistentConfigurationWithAttribution = 125;
        static final int TRANSACTION_updateServiceGroup = 38;
        static final int TRANSACTION_waitForBroadcastBarrier = 244;
        static final int TRANSACTION_waitForBroadcastIdle = 243;
        static final int TRANSACTION_waitForNetworkStateUpdate = 214;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IActivityManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IActivityManager)) {
                return (IActivityManager) iin;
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
                    return "openContentUri";
                case 2:
                    return "registerUidObserver";
                case 3:
                    return "unregisterUidObserver";
                case 4:
                    return "registerUidObserverForUids";
                case 5:
                    return "addUidToObserver";
                case 6:
                    return "removeUidFromObserver";
                case 7:
                    return "isUidActive";
                case 8:
                    return "getUidProcessState";
                case 9:
                    return "checkPermission";
                case 10:
                    return "logFgsApiBegin";
                case 11:
                    return "logFgsApiEnd";
                case 12:
                    return "logFgsApiStateChanged";
                case 13:
                    return "handleApplicationCrash";
                case 14:
                    return "startActivity";
                case 15:
                    return "startActivityWithFeature";
                case 16:
                    return "unhandledBack";
                case 17:
                    return "finishActivity";
                case 18:
                    return "registerReceiver";
                case 19:
                    return "registerReceiverWithFeature";
                case 20:
                    return "unregisterReceiver";
                case 21:
                    return "broadcastIntent";
                case 22:
                    return "broadcastIntentWithFeature";
                case 23:
                    return "unbroadcastIntent";
                case 24:
                    return "finishReceiver";
                case 25:
                    return "attachApplication";
                case 26:
                    return "finishAttachApplication";
                case 27:
                    return "getTasks";
                case 28:
                    return "moveTaskToFront";
                case 29:
                    return "getTaskForActivity";
                case 30:
                    return "getContentProvider";
                case 31:
                    return "publishContentProviders";
                case 32:
                    return "refContentProvider";
                case 33:
                    return "getRunningServiceControlPanel";
                case 34:
                    return "startService";
                case 35:
                    return "stopService";
                case 36:
                    return "bindService";
                case 37:
                    return "bindServiceInstance";
                case 38:
                    return "updateServiceGroup";
                case 39:
                    return "unbindService";
                case 40:
                    return "publishService";
                case 41:
                    return "setDebugApp";
                case 42:
                    return "setAgentApp";
                case 43:
                    return "setAlwaysFinish";
                case 44:
                    return "startInstrumentation";
                case 45:
                    return "addInstrumentationResults";
                case 46:
                    return "finishInstrumentation";
                case 47:
                    return "getConfiguration";
                case 48:
                    return "updateConfiguration";
                case 49:
                    return "updateMccMncConfiguration";
                case 50:
                    return "stopServiceToken";
                case 51:
                    return "setProcessLimit";
                case 52:
                    return "getProcessLimit";
                case 53:
                    return "checkUriPermission";
                case 54:
                    return "checkContentUriPermissionFull";
                case 55:
                    return "checkUriPermissions";
                case 56:
                    return "grantUriPermission";
                case 57:
                    return "revokeUriPermission";
                case 58:
                    return "setActivityController";
                case 59:
                    return "showWaitingForDebugger";
                case 60:
                    return "signalPersistentProcesses";
                case 61:
                    return "getRecentTasks";
                case 62:
                    return "serviceDoneExecuting";
                case 63:
                    return "getIntentSender";
                case 64:
                    return "getIntentSenderWithFeature";
                case 65:
                    return "cancelIntentSender";
                case 66:
                    return "getInfoForIntentSender";
                case 67:
                    return "registerIntentSenderCancelListenerEx";
                case 68:
                    return "unregisterIntentSenderCancelListener";
                case 69:
                    return "enterSafeMode";
                case 70:
                    return "noteWakeupAlarm";
                case 71:
                    return "removeContentProvider";
                case 72:
                    return "setRequestedOrientation";
                case 73:
                    return "unbindFinished";
                case 74:
                    return "setProcessImportant";
                case 75:
                    return "setServiceForeground";
                case 76:
                    return "getForegroundServiceType";
                case 77:
                    return "moveActivityTaskToBack";
                case 78:
                    return "getMemoryInfo";
                case 79:
                    return "getProcessesInErrorState";
                case 80:
                    return "clearApplicationUserData";
                case 81:
                    return "stopAppForUser";
                case 82:
                    return "registerForegroundServiceObserver";
                case 83:
                    return "forceStopPackage";
                case 84:
                    return "forceStopPackageEvenWhenStopping";
                case 85:
                    return "killPids";
                case 86:
                    return "getServices";
                case 87:
                    return "getRunningAppProcesses";
                case 88:
                    return "peekService";
                case 89:
                    return "profileControl";
                case 90:
                    return "shutdown";
                case 91:
                    return "stopAppSwitches";
                case 92:
                    return "resumeAppSwitches";
                case 93:
                    return "bindBackupAgent";
                case 94:
                    return "backupAgentCreated";
                case 95:
                    return "unbindBackupAgent";
                case 96:
                    return "handleIncomingUser";
                case 97:
                    return "addPackageDependency";
                case 98:
                    return "killApplication";
                case 99:
                    return "closeSystemDialogs";
                case 100:
                    return "getProcessMemoryInfo";
                case 101:
                    return "killApplicationProcess";
                case 102:
                    return "handleApplicationWtf";
                case 103:
                    return "killBackgroundProcesses";
                case 104:
                    return "isUserAMonkey";
                case 105:
                    return "getRunningExternalApplications";
                case 106:
                    return "finishHeavyWeightApp";
                case 107:
                    return "handleApplicationStrictModeViolation";
                case 108:
                    return "registerStrictModeCallback";
                case 109:
                    return "isTopActivityImmersive";
                case 110:
                    return "crashApplicationWithType";
                case 111:
                    return "crashApplicationWithTypeWithExtras";
                case 112:
                    return "getMimeTypeFilterAsync";
                case 113:
                    return "dumpHeap";
                case 114:
                    return "isUserRunning";
                case 115:
                    return "setPackageScreenCompatMode";
                case 116:
                    return "switchUser";
                case 117:
                    return "getSwitchingFromUserMessage";
                case 118:
                    return "getSwitchingToUserMessage";
                case 119:
                    return "setStopUserOnSwitch";
                case 120:
                    return "removeTask";
                case 121:
                    return "registerProcessObserver";
                case 122:
                    return "unregisterProcessObserver";
                case 123:
                    return "isIntentSenderTargetedToPackage";
                case 124:
                    return "updatePersistentConfiguration";
                case 125:
                    return "updatePersistentConfigurationWithAttribution";
                case 126:
                    return "getProcessPss";
                case 127:
                    return "showBootMessage";
                case 128:
                    return "killAllBackgroundProcesses";
                case 129:
                    return "getContentProviderExternal";
                case 130:
                    return "removeContentProviderExternal";
                case 131:
                    return "removeContentProviderExternalAsUser";
                case 132:
                    return "getMyMemoryState";
                case 133:
                    return "killProcessesBelowForeground";
                case 134:
                    return "getCurrentUser";
                case 135:
                    return "getCurrentUserId";
                case 136:
                    return "getLaunchedFromUid";
                case 137:
                    return "unstableProviderDied";
                case 138:
                    return "isIntentSenderAnActivity";
                case 139:
                    return "startActivityAsUser";
                case 140:
                    return "startActivityAsUserWithFeature";
                case 141:
                    return "stopUser";
                case 142:
                    return "stopUserWithCallback";
                case 143:
                    return "stopUserExceptCertainProfiles";
                case 144:
                    return "stopUserWithDelayedLocking";
                case 145:
                    return "registerUserSwitchObserver";
                case 146:
                    return "unregisterUserSwitchObserver";
                case 147:
                    return "getRunningUserIds";
                case 148:
                    return "requestSystemServerHeapDump";
                case 149:
                    return "requestBugReport";
                case 150:
                    return "requestBugReportWithDescription";
                case 151:
                    return "requestTelephonyBugReport";
                case 152:
                    return "requestWifiBugReport";
                case 153:
                    return "requestInteractiveBugReportWithDescription";
                case 154:
                    return "requestInteractiveBugReport";
                case 155:
                    return "requestBugReportWithExtraAttachment";
                case 156:
                    return "requestFullBugReport";
                case 157:
                    return "requestRemoteBugReport";
                case 158:
                    return "launchBugReportHandlerApp";
                case 159:
                    return "getBugreportWhitelistedPackages";
                case 160:
                    return "getIntentForIntentSender";
                case 161:
                    return "getLaunchedFromPackage";
                case 162:
                    return "killUid";
                case 163:
                    return "setUserIsMonkey";
                case 164:
                    return "hang";
                case 165:
                    return "getAllRootTaskInfos";
                case 166:
                    return "moveTaskToRootTask";
                case 167:
                    return "setFocusedRootTask";
                case 168:
                    return "getFocusedRootTaskInfo";
                case 169:
                    return "restart";
                case 170:
                    return "performIdleMaintenance";
                case 171:
                    return "appNotRespondingViaProvider";
                case 172:
                    return "getTaskBounds";
                case 173:
                    return "setProcessMemoryTrimLevel";
                case 174:
                    return "getTagForIntentSender";
                case 175:
                    return "startUserInBackground";
                case 176:
                    return "isInLockTaskMode";
                case 177:
                    return "startActivityFromRecents";
                case 178:
                    return "startSystemLockTaskMode";
                case 179:
                    return "isTopOfTask";
                case 180:
                    return "bootAnimationComplete";
                case 181:
                    return "setThemeOverlayReady";
                case 182:
                    return "registerTaskStackListener";
                case 183:
                    return "unregisterTaskStackListener";
                case 184:
                    return "notifyCleartextNetwork";
                case 185:
                    return "setTaskResizeable";
                case 186:
                    return "resizeTask";
                case 187:
                    return "getLockTaskModeState";
                case 188:
                    return "setDumpHeapDebugLimit";
                case 189:
                    return "dumpHeapFinished";
                case 190:
                    return "updateLockTaskPackages";
                case 191:
                    return "noteAlarmStart";
                case 192:
                    return "noteAlarmFinish";
                case 193:
                    return "getPackageProcessState";
                case 194:
                    return "startBinderTracking";
                case 195:
                    return "stopBinderTrackingAndDump";
                case 196:
                    return "suppressResizeConfigChanges";
                case 197:
                    return "unlockUser";
                case 198:
                    return "unlockUser2";
                case 199:
                    return "killPackageDependents";
                case 200:
                    return "makePackageIdle";
                case 201:
                    return "setDeterministicUidIdle";
                case 202:
                    return "getMemoryTrimLevel";
                case 203:
                    return "isVrModePackageEnabled";
                case 204:
                    return "notifyLockedProfile";
                case 205:
                    return "startConfirmDeviceCredentialIntent";
                case 206:
                    return "sendIdleJobTrigger";
                case 207:
                    return "sendIntentSender";
                case 208:
                    return "isBackgroundRestricted";
                case 209:
                    return "setRenderThread";
                case 210:
                    return "setHasTopUi";
                case 211:
                    return "cancelTaskWindowTransition";
                case 212:
                    return "scheduleApplicationInfoChanged";
                case 213:
                    return "setPersistentVrThread";
                case 214:
                    return "waitForNetworkStateUpdate";
                case 215:
                    return "backgroundAllowlistUid";
                case 216:
                    return "startUserInBackgroundWithListener";
                case 217:
                    return "startDelegateShellPermissionIdentity";
                case 218:
                    return "stopDelegateShellPermissionIdentity";
                case 219:
                    return "getDelegatedShellPermissions";
                case 220:
                    return "getLifeMonitor";
                case 221:
                    return "startUserInForegroundWithListener";
                case 222:
                    return "appNotResponding";
                case 223:
                    return "getHistoricalProcessStartReasons";
                case 224:
                    return "addApplicationStartInfoCompleteListener";
                case 225:
                    return "removeApplicationStartInfoCompleteListener";
                case 226:
                    return "addStartInfoTimestamp";
                case 227:
                    return "reportStartInfoViewTimestamps";
                case 228:
                    return "getHistoricalProcessExitReasons";
                case 229:
                    return "killProcessesWhenImperceptible";
                case 230:
                    return "setActivityLocusContext";
                case 231:
                    return "setProcessStateSummary";
                case 232:
                    return "isAppFreezerSupported";
                case 233:
                    return "isAppFreezerEnabled";
                case 234:
                    return "killUidForPermissionChange";
                case 235:
                    return "resetAppErrors";
                case 236:
                    return "enableAppFreezer";
                case 237:
                    return "enableFgsNotificationRateLimit";
                case 238:
                    return "holdLock";
                case 239:
                    return "startProfile";
                case 240:
                    return "stopProfile";
                case 241:
                    return "queryIntentComponentsForIntentSender";
                case 242:
                    return "getUidProcessCapabilities";
                case 243:
                    return "waitForBroadcastIdle";
                case 244:
                    return "waitForBroadcastBarrier";
                case 245:
                    return "forceDelayBroadcastDelivery";
                case 246:
                    return "isProcessFrozen";
                case 247:
                    return "getBackgroundRestrictionExemptionReason";
                case 248:
                    return "startUserInBackgroundVisibleOnDisplay";
                case 249:
                    return "startProfileWithListener";
                case 250:
                    return "restartUserInBackground";
                case 251:
                    return "getDisplayIdsForStartingVisibleBackgroundUsers";
                case 252:
                    return "shouldServiceTimeOut";
                case 253:
                    return "hasServiceTimeLimitExceeded";
                case 254:
                    return "registerUidFrozenStateChangedCallback";
                case 255:
                    return "unregisterUidFrozenStateChangedCallback";
                case 256:
                    return "getUidFrozenState";
                case 257:
                    return "checkPermissionForDevice";
                case 258:
                    return "frozenBinderTransactionDetected";
                case 259:
                    return "getBindingUidProcessState";
                case 260:
                    return "getUidLastIdleElapsedTime";
                case 261:
                    return "addOverridePermissionState";
                case 262:
                    return "removeOverridePermissionState";
                case 263:
                    return "clearOverridePermissionStates";
                case 264:
                    return "clearAllOverridePermissionStates";
                case 265:
                    return "noteAppRestrictionEnabled";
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
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result = openContentUri(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    IUidObserver _arg02 = IUidObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    registerUidObserver(_arg02, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 3:
                    IUidObserver _arg03 = IUidObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUidObserver(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    IUidObserver _arg04 = IUidObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    String _arg32 = data.readString();
                    int[] _arg4 = data.createIntArray();
                    data.enforceNoDataAvail();
                    IBinder _result2 = registerUidObserverForUids(_arg04, _arg12, _arg22, _arg32, _arg4);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result2);
                    return true;
                case 5:
                    IBinder _arg05 = data.readStrongBinder();
                    String _arg13 = data.readString();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    addUidToObserver(_arg05, _arg13, _arg23);
                    reply.writeNoException();
                    return true;
                case 6:
                    IBinder _arg06 = data.readStrongBinder();
                    String _arg14 = data.readString();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    removeUidFromObserver(_arg06, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    String _arg15 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = isUidActive(_arg07, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    int _result4 = getUidProcessState(_arg08, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 9:
                    String _arg09 = data.readString();
                    int _arg17 = data.readInt();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = checkPermission(_arg09, _arg17, _arg25);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    int _arg18 = data.readInt();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    logFgsApiBegin(_arg010, _arg18, _arg26);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    int _arg19 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    logFgsApiEnd(_arg011, _arg19, _arg27);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    int _arg110 = data.readInt();
                    int _arg28 = data.readInt();
                    int _arg33 = data.readInt();
                    data.enforceNoDataAvail();
                    logFgsApiStateChanged(_arg012, _arg110, _arg28, _arg33);
                    return true;
                case 13:
                    IBinder _arg013 = data.readStrongBinder();
                    ApplicationErrorReport.ParcelableCrashInfo _arg111 = (ApplicationErrorReport.ParcelableCrashInfo) data.readTypedObject(ApplicationErrorReport.ParcelableCrashInfo.CREATOR);
                    data.enforceNoDataAvail();
                    handleApplicationCrash(_arg013, _arg111);
                    reply.writeNoException();
                    return true;
                case 14:
                    IApplicationThread _arg014 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg112 = data.readString();
                    Intent _arg29 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg34 = data.readString();
                    IBinder _arg42 = data.readStrongBinder();
                    String _arg5 = data.readString();
                    int _arg6 = data.readInt();
                    int _arg7 = data.readInt();
                    ProfilerInfo _arg8 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
                    Bundle _arg9 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result6 = startActivity(_arg014, _arg112, _arg29, _arg34, _arg42, _arg5, _arg6, _arg7, _arg8, _arg9);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 15:
                    IApplicationThread _arg015 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg113 = data.readString();
                    String _arg210 = data.readString();
                    Intent _arg35 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg43 = data.readString();
                    IBinder _arg52 = data.readStrongBinder();
                    String _arg62 = data.readString();
                    int _arg72 = data.readInt();
                    int _arg82 = data.readInt();
                    ProfilerInfo _arg92 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
                    Bundle _arg10 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result7 = startActivityWithFeature(_arg015, _arg113, _arg210, _arg35, _arg43, _arg52, _arg62, _arg72, _arg82, _arg92, _arg10);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 16:
                    unhandledBack();
                    reply.writeNoException();
                    return true;
                case 17:
                    IBinder _arg016 = data.readStrongBinder();
                    int _arg114 = data.readInt();
                    Intent _arg211 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg36 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = finishActivity(_arg016, _arg114, _arg211, _arg36);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 18:
                    IApplicationThread _arg017 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg115 = data.readString();
                    IIntentReceiver _arg212 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    IntentFilter _arg37 = (IntentFilter) data.readTypedObject(IntentFilter.CREATOR);
                    String _arg44 = data.readString();
                    int _arg53 = data.readInt();
                    int _arg63 = data.readInt();
                    data.enforceNoDataAvail();
                    Intent _result9 = registerReceiver(_arg017, _arg115, _arg212, _arg37, _arg44, _arg53, _arg63);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 19:
                    IApplicationThread _arg018 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg116 = data.readString();
                    String _arg213 = data.readString();
                    String _arg38 = data.readString();
                    IIntentReceiver _arg45 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    IntentFilter _arg54 = (IntentFilter) data.readTypedObject(IntentFilter.CREATOR);
                    String _arg64 = data.readString();
                    int _arg73 = data.readInt();
                    int _arg83 = data.readInt();
                    data.enforceNoDataAvail();
                    Intent _result10 = registerReceiverWithFeature(_arg018, _arg116, _arg213, _arg38, _arg45, _arg54, _arg64, _arg73, _arg83);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 20:
                    IIntentReceiver _arg019 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterReceiver(_arg019);
                    reply.writeNoException();
                    return true;
                case 21:
                    IApplicationThread _arg020 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Intent _arg117 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg214 = data.readString();
                    IIntentReceiver _arg39 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    int _arg46 = data.readInt();
                    String _arg55 = data.readString();
                    Bundle _arg65 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    String[] _arg74 = data.createStringArray();
                    int _arg84 = data.readInt();
                    Bundle _arg93 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    boolean _arg102 = data.readBoolean();
                    boolean _arg11 = data.readBoolean();
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result11 = broadcastIntent(_arg020, _arg117, _arg214, _arg39, _arg46, _arg55, _arg65, _arg74, _arg84, _arg93, _arg102, _arg11, _arg122);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 22:
                    IApplicationThread _arg021 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg118 = data.readString();
                    Intent _arg215 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg310 = data.readString();
                    IIntentReceiver _arg47 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    int _arg56 = data.readInt();
                    String _arg66 = data.readString();
                    Bundle _arg75 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    String[] _arg85 = data.createStringArray();
                    String[] _arg94 = data.createStringArray();
                    String[] _arg103 = data.createStringArray();
                    int _arg119 = data.readInt();
                    Bundle _arg123 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    boolean _arg132 = data.readBoolean();
                    boolean _arg142 = data.readBoolean();
                    int _arg152 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = broadcastIntentWithFeature(_arg021, _arg118, _arg215, _arg310, _arg47, _arg56, _arg66, _arg75, _arg85, _arg94, _arg103, _arg119, _arg123, _arg132, _arg142, _arg152);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 23:
                    IApplicationThread _arg022 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Intent _arg120 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg216 = data.readInt();
                    data.enforceNoDataAvail();
                    unbroadcastIntent(_arg022, _arg120, _arg216);
                    reply.writeNoException();
                    return true;
                case 24:
                    IBinder _arg023 = data.readStrongBinder();
                    int _arg121 = data.readInt();
                    String _arg217 = data.readString();
                    Bundle _arg311 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    boolean _arg48 = data.readBoolean();
                    int _arg57 = data.readInt();
                    data.enforceNoDataAvail();
                    finishReceiver(_arg023, _arg121, _arg217, _arg311, _arg48, _arg57);
                    return true;
                case 25:
                    IApplicationThread _arg024 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    long _arg124 = data.readLong();
                    data.enforceNoDataAvail();
                    attachApplication(_arg024, _arg124);
                    reply.writeNoException();
                    return true;
                case 26:
                    long _arg025 = data.readLong();
                    long _arg125 = data.readLong();
                    data.enforceNoDataAvail();
                    finishAttachApplication(_arg025, _arg125);
                    reply.writeNoException();
                    return true;
                case 27:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningTaskInfo> _result13 = getTasks(_arg026);
                    reply.writeNoException();
                    reply.writeTypedList(_result13, 1);
                    return true;
                case 28:
                    IApplicationThread _arg027 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg126 = data.readString();
                    int _arg218 = data.readInt();
                    int _arg312 = data.readInt();
                    Bundle _arg49 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    moveTaskToFront(_arg027, _arg126, _arg218, _arg312, _arg49);
                    reply.writeNoException();
                    return true;
                case 29:
                    IBinder _arg028 = data.readStrongBinder();
                    boolean _arg127 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result14 = getTaskForActivity(_arg028, _arg127);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 30:
                    IApplicationThread _arg029 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg128 = data.readString();
                    String _arg219 = data.readString();
                    int _arg313 = data.readInt();
                    boolean _arg410 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ContentProviderHolder _result15 = getContentProvider(_arg029, _arg128, _arg219, _arg313, _arg410);
                    reply.writeNoException();
                    reply.writeTypedObject(_result15, 1);
                    return true;
                case 31:
                    IApplicationThread _arg030 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    List<ContentProviderHolder> _arg129 = data.createTypedArrayList(ContentProviderHolder.CREATOR);
                    data.enforceNoDataAvail();
                    publishContentProviders(_arg030, _arg129);
                    reply.writeNoException();
                    return true;
                case 32:
                    IBinder _arg031 = data.readStrongBinder();
                    int _arg130 = data.readInt();
                    int _arg220 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result16 = refContentProvider(_arg031, _arg130, _arg220);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 33:
                    ComponentName _arg032 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    PendingIntent _result17 = getRunningServiceControlPanel(_arg032);
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 34:
                    IApplicationThread _arg033 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Intent _arg131 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg221 = data.readString();
                    boolean _arg314 = data.readBoolean();
                    String _arg411 = data.readString();
                    String _arg58 = data.readString();
                    int _arg67 = data.readInt();
                    data.enforceNoDataAvail();
                    ComponentName _result18 = startService(_arg033, _arg131, _arg221, _arg314, _arg411, _arg58, _arg67);
                    reply.writeNoException();
                    reply.writeTypedObject(_result18, 1);
                    return true;
                case 35:
                    IApplicationThread _arg034 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Intent _arg133 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg222 = data.readString();
                    int _arg315 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result19 = stopService(_arg034, _arg133, _arg222, _arg315);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 36:
                    IApplicationThread _arg035 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    IBinder _arg134 = data.readStrongBinder();
                    Intent _arg223 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg316 = data.readString();
                    IServiceConnection _arg412 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
                    long _arg59 = data.readLong();
                    String _arg68 = data.readString();
                    int _arg76 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result20 = bindService(_arg035, _arg134, _arg223, _arg316, _arg412, _arg59, _arg68, _arg76);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 37:
                    IApplicationThread _arg036 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    IBinder _arg135 = data.readStrongBinder();
                    Intent _arg224 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg317 = data.readString();
                    IServiceConnection _arg413 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
                    long _arg510 = data.readLong();
                    String _arg69 = data.readString();
                    String _arg77 = data.readString();
                    int _arg86 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result21 = bindServiceInstance(_arg036, _arg135, _arg224, _arg317, _arg413, _arg510, _arg69, _arg77, _arg86);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 38:
                    IServiceConnection _arg037 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
                    int _arg136 = data.readInt();
                    int _arg225 = data.readInt();
                    data.enforceNoDataAvail();
                    updateServiceGroup(_arg037, _arg136, _arg225);
                    reply.writeNoException();
                    return true;
                case 39:
                    IServiceConnection _arg038 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result22 = unbindService(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 40:
                    IBinder _arg039 = data.readStrongBinder();
                    Intent _arg137 = (Intent) data.readTypedObject(Intent.CREATOR);
                    IBinder _arg226 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    publishService(_arg039, _arg137, _arg226);
                    reply.writeNoException();
                    return true;
                case 41:
                    String _arg040 = data.readString();
                    boolean _arg138 = data.readBoolean();
                    boolean _arg227 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDebugApp(_arg040, _arg138, _arg227);
                    reply.writeNoException();
                    return true;
                case 42:
                    String _arg041 = data.readString();
                    String _arg139 = data.readString();
                    data.enforceNoDataAvail();
                    setAgentApp(_arg041, _arg139);
                    reply.writeNoException();
                    return true;
                case 43:
                    boolean _arg042 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setAlwaysFinish(_arg042);
                    reply.writeNoException();
                    return true;
                case 44:
                    ComponentName _arg043 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    String _arg140 = data.readString();
                    int _arg228 = data.readInt();
                    Bundle _arg318 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IInstrumentationWatcher _arg414 = IInstrumentationWatcher.Stub.asInterface(data.readStrongBinder());
                    IUiAutomationConnection _arg511 = IUiAutomationConnection.Stub.asInterface(data.readStrongBinder());
                    int _arg610 = data.readInt();
                    String _arg78 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result23 = startInstrumentation(_arg043, _arg140, _arg228, _arg318, _arg414, _arg511, _arg610, _arg78);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 45:
                    IApplicationThread _arg044 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Bundle _arg141 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    addInstrumentationResults(_arg044, _arg141);
                    reply.writeNoException();
                    return true;
                case 46:
                    IApplicationThread _arg045 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    int _arg143 = data.readInt();
                    Bundle _arg229 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    finishInstrumentation(_arg045, _arg143, _arg229);
                    reply.writeNoException();
                    return true;
                case 47:
                    Configuration _result24 = getConfiguration();
                    reply.writeNoException();
                    reply.writeTypedObject(_result24, 1);
                    return true;
                case 48:
                    Configuration _arg046 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result25 = updateConfiguration(_arg046);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 49:
                    String _arg047 = data.readString();
                    String _arg144 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result26 = updateMccMncConfiguration(_arg047, _arg144);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 50:
                    ComponentName _arg048 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg145 = data.readStrongBinder();
                    int _arg230 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result27 = stopServiceToken(_arg048, _arg145, _arg230);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 51:
                    int _arg049 = data.readInt();
                    data.enforceNoDataAvail();
                    setProcessLimit(_arg049);
                    reply.writeNoException();
                    return true;
                case 52:
                    int _result28 = getProcessLimit();
                    reply.writeNoException();
                    reply.writeInt(_result28);
                    return true;
                case 53:
                    Uri _arg050 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg146 = data.readInt();
                    int _arg231 = data.readInt();
                    int _arg319 = data.readInt();
                    int _arg415 = data.readInt();
                    IBinder _arg512 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result29 = checkUriPermission(_arg050, _arg146, _arg231, _arg319, _arg415, _arg512);
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 54:
                    Uri _arg051 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg147 = data.readInt();
                    int _arg232 = data.readInt();
                    int _arg320 = data.readInt();
                    int _arg416 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result30 = checkContentUriPermissionFull(_arg051, _arg147, _arg232, _arg320, _arg416);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 55:
                    List<Uri> _arg052 = data.createTypedArrayList(Uri.CREATOR);
                    int _arg148 = data.readInt();
                    int _arg233 = data.readInt();
                    int _arg321 = data.readInt();
                    int _arg417 = data.readInt();
                    IBinder _arg513 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int[] _result31 = checkUriPermissions(_arg052, _arg148, _arg233, _arg321, _arg417, _arg513);
                    reply.writeNoException();
                    reply.writeIntArray(_result31);
                    return true;
                case 56:
                    IApplicationThread _arg053 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg149 = data.readString();
                    Uri _arg234 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg322 = data.readInt();
                    int _arg418 = data.readInt();
                    data.enforceNoDataAvail();
                    grantUriPermission(_arg053, _arg149, _arg234, _arg322, _arg418);
                    reply.writeNoException();
                    return true;
                case 57:
                    IApplicationThread _arg054 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg150 = data.readString();
                    Uri _arg235 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg323 = data.readInt();
                    int _arg419 = data.readInt();
                    data.enforceNoDataAvail();
                    revokeUriPermission(_arg054, _arg150, _arg235, _arg323, _arg419);
                    reply.writeNoException();
                    return true;
                case 58:
                    IActivityController _arg055 = IActivityController.Stub.asInterface(data.readStrongBinder());
                    boolean _arg151 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setActivityController(_arg055, _arg151);
                    reply.writeNoException();
                    return true;
                case 59:
                    IApplicationThread _arg056 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    boolean _arg153 = data.readBoolean();
                    data.enforceNoDataAvail();
                    showWaitingForDebugger(_arg056, _arg153);
                    reply.writeNoException();
                    return true;
                case 60:
                    int _arg057 = data.readInt();
                    data.enforceNoDataAvail();
                    signalPersistentProcesses(_arg057);
                    reply.writeNoException();
                    return true;
                case 61:
                    int _arg058 = data.readInt();
                    int _arg154 = data.readInt();
                    int _arg236 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result32 = getRecentTasks(_arg058, _arg154, _arg236);
                    reply.writeNoException();
                    reply.writeTypedObject(_result32, 1);
                    return true;
                case 62:
                    IBinder _arg059 = data.readStrongBinder();
                    int _arg155 = data.readInt();
                    int _arg237 = data.readInt();
                    int _arg324 = data.readInt();
                    Intent _arg420 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    serviceDoneExecuting(_arg059, _arg155, _arg237, _arg324, _arg420);
                    return true;
                case 63:
                    int _arg060 = data.readInt();
                    String _arg156 = data.readString();
                    IBinder _arg238 = data.readStrongBinder();
                    String _arg325 = data.readString();
                    int _arg421 = data.readInt();
                    Intent[] _arg514 = (Intent[]) data.createTypedArray(Intent.CREATOR);
                    String[] _arg611 = data.createStringArray();
                    int _arg79 = data.readInt();
                    Bundle _arg87 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg95 = data.readInt();
                    data.enforceNoDataAvail();
                    IIntentSender _result33 = getIntentSender(_arg060, _arg156, _arg238, _arg325, _arg421, _arg514, _arg611, _arg79, _arg87, _arg95);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result33);
                    return true;
                case 64:
                    int _arg061 = data.readInt();
                    String _arg157 = data.readString();
                    String _arg239 = data.readString();
                    IBinder _arg326 = data.readStrongBinder();
                    String _arg422 = data.readString();
                    int _arg515 = data.readInt();
                    Intent[] _arg612 = (Intent[]) data.createTypedArray(Intent.CREATOR);
                    String[] _arg710 = data.createStringArray();
                    int _arg88 = data.readInt();
                    Bundle _arg96 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg104 = data.readInt();
                    data.enforceNoDataAvail();
                    IIntentSender _result34 = getIntentSenderWithFeature(_arg061, _arg157, _arg239, _arg326, _arg422, _arg515, _arg612, _arg710, _arg88, _arg96, _arg104);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result34);
                    return true;
                case 65:
                    IIntentSender _arg062 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    cancelIntentSender(_arg062);
                    reply.writeNoException();
                    return true;
                case 66:
                    IIntentSender _arg063 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    ActivityManager.PendingIntentInfo _result35 = getInfoForIntentSender(_arg063);
                    reply.writeNoException();
                    reply.writeTypedObject(_result35, 1);
                    return true;
                case 67:
                    IIntentSender _arg064 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    IResultReceiver _arg158 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result36 = registerIntentSenderCancelListenerEx(_arg064, _arg158);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 68:
                    IIntentSender _arg065 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    IResultReceiver _arg159 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterIntentSenderCancelListener(_arg065, _arg159);
                    reply.writeNoException();
                    return true;
                case 69:
                    enterSafeMode();
                    reply.writeNoException();
                    return true;
                case 70:
                    IIntentSender _arg066 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    WorkSource _arg160 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    int _arg240 = data.readInt();
                    String _arg327 = data.readString();
                    String _arg423 = data.readString();
                    data.enforceNoDataAvail();
                    noteWakeupAlarm(_arg066, _arg160, _arg240, _arg327, _arg423);
                    reply.writeNoException();
                    return true;
                case 71:
                    IBinder _arg067 = data.readStrongBinder();
                    boolean _arg161 = data.readBoolean();
                    data.enforceNoDataAvail();
                    removeContentProvider(_arg067, _arg161);
                    return true;
                case 72:
                    IBinder _arg068 = data.readStrongBinder();
                    int _arg162 = data.readInt();
                    data.enforceNoDataAvail();
                    setRequestedOrientation(_arg068, _arg162);
                    reply.writeNoException();
                    return true;
                case 73:
                    IBinder _arg069 = data.readStrongBinder();
                    Intent _arg163 = (Intent) data.readTypedObject(Intent.CREATOR);
                    boolean _arg241 = data.readBoolean();
                    data.enforceNoDataAvail();
                    unbindFinished(_arg069, _arg163, _arg241);
                    reply.writeNoException();
                    return true;
                case 74:
                    IBinder _arg070 = data.readStrongBinder();
                    int _arg164 = data.readInt();
                    boolean _arg242 = data.readBoolean();
                    String _arg328 = data.readString();
                    data.enforceNoDataAvail();
                    setProcessImportant(_arg070, _arg164, _arg242, _arg328);
                    reply.writeNoException();
                    return true;
                case 75:
                    ComponentName _arg071 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg165 = data.readStrongBinder();
                    int _arg243 = data.readInt();
                    Notification _arg329 = (Notification) data.readTypedObject(Notification.CREATOR);
                    int _arg424 = data.readInt();
                    int _arg516 = data.readInt();
                    data.enforceNoDataAvail();
                    setServiceForeground(_arg071, _arg165, _arg243, _arg329, _arg424, _arg516);
                    reply.writeNoException();
                    return true;
                case 76:
                    ComponentName _arg072 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg166 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result37 = getForegroundServiceType(_arg072, _arg166);
                    reply.writeNoException();
                    reply.writeInt(_result37);
                    return true;
                case 77:
                    IBinder _arg073 = data.readStrongBinder();
                    boolean _arg167 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result38 = moveActivityTaskToBack(_arg073, _arg167);
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 78:
                    ActivityManager.MemoryInfo _arg074 = new ActivityManager.MemoryInfo();
                    data.enforceNoDataAvail();
                    getMemoryInfo(_arg074);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg074, 1);
                    return true;
                case 79:
                    List<ActivityManager.ProcessErrorStateInfo> _result39 = getProcessesInErrorState();
                    reply.writeNoException();
                    reply.writeTypedList(_result39, 1);
                    return true;
                case 80:
                    String _arg075 = data.readString();
                    boolean _arg168 = data.readBoolean();
                    IPackageDataObserver _arg244 = IPackageDataObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg330 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result40 = clearApplicationUserData(_arg075, _arg168, _arg244, _arg330);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 81:
                    String _arg076 = data.readString();
                    int _arg169 = data.readInt();
                    data.enforceNoDataAvail();
                    stopAppForUser(_arg076, _arg169);
                    reply.writeNoException();
                    return true;
                case 82:
                    IForegroundServiceObserver _arg077 = IForegroundServiceObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result41 = registerForegroundServiceObserver(_arg077);
                    reply.writeNoException();
                    reply.writeBoolean(_result41);
                    return true;
                case 83:
                    String _arg078 = data.readString();
                    int _arg170 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackage(_arg078, _arg170);
                    reply.writeNoException();
                    return true;
                case 84:
                    String _arg079 = data.readString();
                    int _arg171 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackageEvenWhenStopping(_arg079, _arg171);
                    reply.writeNoException();
                    return true;
                case 85:
                    int[] _arg080 = data.createIntArray();
                    String _arg172 = data.readString();
                    boolean _arg245 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result42 = killPids(_arg080, _arg172, _arg245);
                    reply.writeNoException();
                    reply.writeBoolean(_result42);
                    return true;
                case 86:
                    int _arg081 = data.readInt();
                    int _arg173 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningServiceInfo> _result43 = getServices(_arg081, _arg173);
                    reply.writeNoException();
                    reply.writeTypedList(_result43, 1);
                    return true;
                case 87:
                    List<ActivityManager.RunningAppProcessInfo> _result44 = getRunningAppProcesses();
                    reply.writeNoException();
                    reply.writeTypedList(_result44, 1);
                    return true;
                case 88:
                    Intent _arg082 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg174 = data.readString();
                    String _arg246 = data.readString();
                    data.enforceNoDataAvail();
                    IBinder _result45 = peekService(_arg082, _arg174, _arg246);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result45);
                    return true;
                case 89:
                    String _arg083 = data.readString();
                    int _arg175 = data.readInt();
                    boolean _arg247 = data.readBoolean();
                    ProfilerInfo _arg331 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
                    int _arg425 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result46 = profileControl(_arg083, _arg175, _arg247, _arg331, _arg425);
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 90:
                    int _arg084 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result47 = shutdown(_arg084);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 91:
                    stopAppSwitches();
                    reply.writeNoException();
                    return true;
                case 92:
                    resumeAppSwitches();
                    reply.writeNoException();
                    return true;
                case 93:
                    String _arg085 = data.readString();
                    int _arg176 = data.readInt();
                    int _arg248 = data.readInt();
                    int _arg332 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result48 = bindBackupAgent(_arg085, _arg176, _arg248, _arg332);
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 94:
                    String _arg086 = data.readString();
                    IBinder _arg177 = data.readStrongBinder();
                    int _arg249 = data.readInt();
                    data.enforceNoDataAvail();
                    backupAgentCreated(_arg086, _arg177, _arg249);
                    reply.writeNoException();
                    return true;
                case 95:
                    ApplicationInfo _arg087 = (ApplicationInfo) data.readTypedObject(ApplicationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    unbindBackupAgent(_arg087);
                    reply.writeNoException();
                    return true;
                case 96:
                    int _arg088 = data.readInt();
                    int _arg178 = data.readInt();
                    int _arg250 = data.readInt();
                    boolean _arg333 = data.readBoolean();
                    boolean _arg426 = data.readBoolean();
                    String _arg517 = data.readString();
                    String _arg613 = data.readString();
                    data.enforceNoDataAvail();
                    int _result49 = handleIncomingUser(_arg088, _arg178, _arg250, _arg333, _arg426, _arg517, _arg613);
                    reply.writeNoException();
                    reply.writeInt(_result49);
                    return true;
                case 97:
                    String _arg089 = data.readString();
                    data.enforceNoDataAvail();
                    addPackageDependency(_arg089);
                    reply.writeNoException();
                    return true;
                case 98:
                    String _arg090 = data.readString();
                    int _arg179 = data.readInt();
                    int _arg251 = data.readInt();
                    String _arg334 = data.readString();
                    int _arg427 = data.readInt();
                    data.enforceNoDataAvail();
                    killApplication(_arg090, _arg179, _arg251, _arg334, _arg427);
                    reply.writeNoException();
                    return true;
                case 99:
                    String _arg091 = data.readString();
                    data.enforceNoDataAvail();
                    closeSystemDialogs(_arg091);
                    reply.writeNoException();
                    return true;
                case 100:
                    int[] _arg092 = data.createIntArray();
                    data.enforceNoDataAvail();
                    Debug.MemoryInfo[] _result50 = getProcessMemoryInfo(_arg092);
                    reply.writeNoException();
                    reply.writeTypedArray(_result50, 1);
                    return true;
                case 101:
                    String _arg093 = data.readString();
                    int _arg180 = data.readInt();
                    data.enforceNoDataAvail();
                    killApplicationProcess(_arg093, _arg180);
                    reply.writeNoException();
                    return true;
                case 102:
                    IBinder _arg094 = data.readStrongBinder();
                    String _arg181 = data.readString();
                    boolean _arg252 = data.readBoolean();
                    ApplicationErrorReport.ParcelableCrashInfo _arg335 = (ApplicationErrorReport.ParcelableCrashInfo) data.readTypedObject(ApplicationErrorReport.ParcelableCrashInfo.CREATOR);
                    int _arg428 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result51 = handleApplicationWtf(_arg094, _arg181, _arg252, _arg335, _arg428);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 103:
                    String _arg095 = data.readString();
                    int _arg182 = data.readInt();
                    data.enforceNoDataAvail();
                    killBackgroundProcesses(_arg095, _arg182);
                    reply.writeNoException();
                    return true;
                case 104:
                    boolean _result52 = isUserAMonkey();
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 105:
                    List<ApplicationInfo> _result53 = getRunningExternalApplications();
                    reply.writeNoException();
                    reply.writeTypedList(_result53, 1);
                    return true;
                case 106:
                    finishHeavyWeightApp();
                    reply.writeNoException();
                    return true;
                case 107:
                    IBinder _arg096 = data.readStrongBinder();
                    int _arg183 = data.readInt();
                    StrictMode.ViolationInfo _arg253 = (StrictMode.ViolationInfo) data.readTypedObject(StrictMode.ViolationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    handleApplicationStrictModeViolation(_arg096, _arg183, _arg253);
                    reply.writeNoException();
                    return true;
                case 108:
                    IBinder _arg097 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    registerStrictModeCallback(_arg097);
                    reply.writeNoException();
                    return true;
                case 109:
                    boolean _result54 = isTopActivityImmersive();
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 110:
                    int _arg098 = data.readInt();
                    int _arg184 = data.readInt();
                    String _arg254 = data.readString();
                    int _arg336 = data.readInt();
                    String _arg429 = data.readString();
                    boolean _arg518 = data.readBoolean();
                    int _arg614 = data.readInt();
                    data.enforceNoDataAvail();
                    crashApplicationWithType(_arg098, _arg184, _arg254, _arg336, _arg429, _arg518, _arg614);
                    reply.writeNoException();
                    return true;
                case 111:
                    int _arg099 = data.readInt();
                    int _arg185 = data.readInt();
                    String _arg255 = data.readString();
                    int _arg337 = data.readInt();
                    String _arg430 = data.readString();
                    boolean _arg519 = data.readBoolean();
                    int _arg615 = data.readInt();
                    Bundle _arg711 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    crashApplicationWithTypeWithExtras(_arg099, _arg185, _arg255, _arg337, _arg430, _arg519, _arg615, _arg711);
                    reply.writeNoException();
                    return true;
                case 112:
                    Uri _arg0100 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg186 = data.readInt();
                    RemoteCallback _arg256 = (RemoteCallback) data.readTypedObject(RemoteCallback.CREATOR);
                    data.enforceNoDataAvail();
                    getMimeTypeFilterAsync(_arg0100, _arg186, _arg256);
                    return true;
                case 113:
                    String _arg0101 = data.readString();
                    int _arg187 = data.readInt();
                    boolean _arg257 = data.readBoolean();
                    boolean _arg338 = data.readBoolean();
                    boolean _arg431 = data.readBoolean();
                    String _arg520 = data.readString();
                    String _arg616 = data.readString();
                    ParcelFileDescriptor _arg712 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    RemoteCallback _arg89 = (RemoteCallback) data.readTypedObject(RemoteCallback.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result55 = dumpHeap(_arg0101, _arg187, _arg257, _arg338, _arg431, _arg520, _arg616, _arg712, _arg89);
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 114:
                    int _arg0102 = data.readInt();
                    int _arg188 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result56 = isUserRunning(_arg0102, _arg188);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 115:
                    String _arg0103 = data.readString();
                    int _arg189 = data.readInt();
                    data.enforceNoDataAvail();
                    setPackageScreenCompatMode(_arg0103, _arg189);
                    reply.writeNoException();
                    return true;
                case 116:
                    int _arg0104 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result57 = switchUser(_arg0104);
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 117:
                    String _result58 = getSwitchingFromUserMessage();
                    reply.writeNoException();
                    reply.writeString(_result58);
                    return true;
                case 118:
                    String _result59 = getSwitchingToUserMessage();
                    reply.writeNoException();
                    reply.writeString(_result59);
                    return true;
                case 119:
                    int _arg0105 = data.readInt();
                    data.enforceNoDataAvail();
                    setStopUserOnSwitch(_arg0105);
                    reply.writeNoException();
                    return true;
                case 120:
                    int _arg0106 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result60 = removeTask(_arg0106);
                    reply.writeNoException();
                    reply.writeBoolean(_result60);
                    return true;
                case 121:
                    IProcessObserver _arg0107 = IProcessObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerProcessObserver(_arg0107);
                    reply.writeNoException();
                    return true;
                case 122:
                    IProcessObserver _arg0108 = IProcessObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterProcessObserver(_arg0108);
                    reply.writeNoException();
                    return true;
                case 123:
                    IIntentSender _arg0109 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result61 = isIntentSenderTargetedToPackage(_arg0109);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 124:
                    Configuration _arg0110 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    data.enforceNoDataAvail();
                    updatePersistentConfiguration(_arg0110);
                    reply.writeNoException();
                    return true;
                case 125:
                    Configuration _arg0111 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    String _arg190 = data.readString();
                    String _arg258 = data.readString();
                    data.enforceNoDataAvail();
                    updatePersistentConfigurationWithAttribution(_arg0111, _arg190, _arg258);
                    reply.writeNoException();
                    return true;
                case 126:
                    int[] _arg0112 = data.createIntArray();
                    data.enforceNoDataAvail();
                    long[] _result62 = getProcessPss(_arg0112);
                    reply.writeNoException();
                    reply.writeLongArray(_result62);
                    return true;
                case 127:
                    CharSequence _arg0113 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    boolean _arg191 = data.readBoolean();
                    data.enforceNoDataAvail();
                    showBootMessage(_arg0113, _arg191);
                    reply.writeNoException();
                    return true;
                case 128:
                    killAllBackgroundProcesses();
                    reply.writeNoException();
                    return true;
                case 129:
                    String _arg0114 = data.readString();
                    int _arg192 = data.readInt();
                    IBinder _arg259 = data.readStrongBinder();
                    String _arg339 = data.readString();
                    data.enforceNoDataAvail();
                    ContentProviderHolder _result63 = getContentProviderExternal(_arg0114, _arg192, _arg259, _arg339);
                    reply.writeNoException();
                    reply.writeTypedObject(_result63, 1);
                    return true;
                case 130:
                    String _arg0115 = data.readString();
                    IBinder _arg193 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    removeContentProviderExternal(_arg0115, _arg193);
                    reply.writeNoException();
                    return true;
                case 131:
                    String _arg0116 = data.readString();
                    IBinder _arg194 = data.readStrongBinder();
                    int _arg260 = data.readInt();
                    data.enforceNoDataAvail();
                    removeContentProviderExternalAsUser(_arg0116, _arg194, _arg260);
                    reply.writeNoException();
                    return true;
                case 132:
                    ActivityManager.RunningAppProcessInfo _arg0117 = new ActivityManager.RunningAppProcessInfo();
                    data.enforceNoDataAvail();
                    getMyMemoryState(_arg0117);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg0117, 1);
                    return true;
                case 133:
                    String _arg0118 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result64 = killProcessesBelowForeground(_arg0118);
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 134:
                    UserInfo _result65 = getCurrentUser();
                    reply.writeNoException();
                    reply.writeTypedObject(_result65, 1);
                    return true;
                case 135:
                    int _result66 = getCurrentUserId();
                    reply.writeNoException();
                    reply.writeInt(_result66);
                    return true;
                case 136:
                    IBinder _arg0119 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result67 = getLaunchedFromUid(_arg0119);
                    reply.writeNoException();
                    reply.writeInt(_result67);
                    return true;
                case 137:
                    IBinder _arg0120 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    unstableProviderDied(_arg0120);
                    reply.writeNoException();
                    return true;
                case 138:
                    IIntentSender _arg0121 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result68 = isIntentSenderAnActivity(_arg0121);
                    reply.writeNoException();
                    reply.writeBoolean(_result68);
                    return true;
                case 139:
                    IApplicationThread _arg0122 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg195 = data.readString();
                    Intent _arg261 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg340 = data.readString();
                    IBinder _arg432 = data.readStrongBinder();
                    String _arg521 = data.readString();
                    int _arg617 = data.readInt();
                    int _arg713 = data.readInt();
                    ProfilerInfo _arg810 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
                    Bundle _arg97 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg105 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result69 = startActivityAsUser(_arg0122, _arg195, _arg261, _arg340, _arg432, _arg521, _arg617, _arg713, _arg810, _arg97, _arg105);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 140:
                    IApplicationThread _arg0123 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    String _arg196 = data.readString();
                    String _arg262 = data.readString();
                    Intent _arg341 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg433 = data.readString();
                    IBinder _arg522 = data.readStrongBinder();
                    String _arg618 = data.readString();
                    int _arg714 = data.readInt();
                    int _arg811 = data.readInt();
                    ProfilerInfo _arg98 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
                    Bundle _arg106 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg1110 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result70 = startActivityAsUserWithFeature(_arg0123, _arg196, _arg262, _arg341, _arg433, _arg522, _arg618, _arg714, _arg811, _arg98, _arg106, _arg1110);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 141:
                    int _arg0124 = data.readInt();
                    boolean _arg197 = data.readBoolean();
                    IStopUserCallback _arg263 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result71 = stopUser(_arg0124, _arg197, _arg263);
                    reply.writeNoException();
                    reply.writeInt(_result71);
                    return true;
                case 142:
                    int _arg0125 = data.readInt();
                    IStopUserCallback _arg198 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result72 = stopUserWithCallback(_arg0125, _arg198);
                    reply.writeNoException();
                    reply.writeInt(_result72);
                    return true;
                case 143:
                    int _arg0126 = data.readInt();
                    boolean _arg199 = data.readBoolean();
                    IStopUserCallback _arg264 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result73 = stopUserExceptCertainProfiles(_arg0126, _arg199, _arg264);
                    reply.writeNoException();
                    reply.writeInt(_result73);
                    return true;
                case 144:
                    int _arg0127 = data.readInt();
                    IStopUserCallback _arg1100 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result74 = stopUserWithDelayedLocking(_arg0127, _arg1100);
                    reply.writeNoException();
                    reply.writeInt(_result74);
                    return true;
                case 145:
                    IUserSwitchObserver _arg0128 = IUserSwitchObserver.Stub.asInterface(data.readStrongBinder());
                    String _arg1101 = data.readString();
                    data.enforceNoDataAvail();
                    registerUserSwitchObserver(_arg0128, _arg1101);
                    reply.writeNoException();
                    return true;
                case 146:
                    IUserSwitchObserver _arg0129 = IUserSwitchObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUserSwitchObserver(_arg0129);
                    reply.writeNoException();
                    return true;
                case 147:
                    int[] _result75 = getRunningUserIds();
                    reply.writeNoException();
                    reply.writeIntArray(_result75);
                    return true;
                case 148:
                    requestSystemServerHeapDump();
                    reply.writeNoException();
                    return true;
                case 149:
                    int _arg0130 = data.readInt();
                    data.enforceNoDataAvail();
                    requestBugReport(_arg0130);
                    reply.writeNoException();
                    return true;
                case 150:
                    String _arg0131 = data.readString();
                    String _arg1102 = data.readString();
                    int _arg265 = data.readInt();
                    data.enforceNoDataAvail();
                    requestBugReportWithDescription(_arg0131, _arg1102, _arg265);
                    reply.writeNoException();
                    return true;
                case 151:
                    String _arg0132 = data.readString();
                    String _arg1103 = data.readString();
                    data.enforceNoDataAvail();
                    requestTelephonyBugReport(_arg0132, _arg1103);
                    reply.writeNoException();
                    return true;
                case 152:
                    String _arg0133 = data.readString();
                    String _arg1104 = data.readString();
                    data.enforceNoDataAvail();
                    requestWifiBugReport(_arg0133, _arg1104);
                    reply.writeNoException();
                    return true;
                case 153:
                    String _arg0134 = data.readString();
                    String _arg1105 = data.readString();
                    data.enforceNoDataAvail();
                    requestInteractiveBugReportWithDescription(_arg0134, _arg1105);
                    reply.writeNoException();
                    return true;
                case 154:
                    requestInteractiveBugReport();
                    reply.writeNoException();
                    return true;
                case 155:
                    Uri _arg0135 = (Uri) data.readTypedObject(Uri.CREATOR);
                    data.enforceNoDataAvail();
                    requestBugReportWithExtraAttachment(_arg0135);
                    reply.writeNoException();
                    return true;
                case 156:
                    requestFullBugReport();
                    reply.writeNoException();
                    return true;
                case 157:
                    long _arg0136 = data.readLong();
                    data.enforceNoDataAvail();
                    requestRemoteBugReport(_arg0136);
                    reply.writeNoException();
                    return true;
                case 158:
                    boolean _result76 = launchBugReportHandlerApp();
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 159:
                    List<String> _result77 = getBugreportWhitelistedPackages();
                    reply.writeNoException();
                    reply.writeStringList(_result77);
                    return true;
                case 160:
                    IBinder _arg0137 = data.readStrongBinder();
                    IIntentSender _arg0138 = IIntentSender.Stub.asInterface(_arg0137);
                    data.enforceNoDataAvail();
                    Intent _result78 = getIntentForIntentSender(_arg0138);
                    reply.writeNoException();
                    reply.writeTypedObject(_result78, 1);
                    return true;
                case 161:
                    IBinder _arg0139 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    String _result79 = getLaunchedFromPackage(_arg0139);
                    reply.writeNoException();
                    reply.writeString(_result79);
                    return true;
                case 162:
                    int _arg0140 = data.readInt();
                    int _arg1106 = data.readInt();
                    String _arg266 = data.readString();
                    data.enforceNoDataAvail();
                    killUid(_arg0140, _arg1106, _arg266);
                    reply.writeNoException();
                    return true;
                case 163:
                    boolean _arg0141 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setUserIsMonkey(_arg0141);
                    reply.writeNoException();
                    return true;
                case 164:
                    IBinder _arg0142 = data.readStrongBinder();
                    boolean _arg1107 = data.readBoolean();
                    data.enforceNoDataAvail();
                    hang(_arg0142, _arg1107);
                    reply.writeNoException();
                    return true;
                case 165:
                    List<ActivityTaskManager.RootTaskInfo> _result80 = getAllRootTaskInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result80, 1);
                    return true;
                case 166:
                    int _arg0143 = data.readInt();
                    int _arg1108 = data.readInt();
                    boolean _arg267 = data.readBoolean();
                    data.enforceNoDataAvail();
                    moveTaskToRootTask(_arg0143, _arg1108, _arg267);
                    reply.writeNoException();
                    return true;
                case 167:
                    int _arg0144 = data.readInt();
                    data.enforceNoDataAvail();
                    setFocusedRootTask(_arg0144);
                    reply.writeNoException();
                    return true;
                case 168:
                    ActivityTaskManager.RootTaskInfo _result81 = getFocusedRootTaskInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result81, 1);
                    return true;
                case 169:
                    restart();
                    reply.writeNoException();
                    return true;
                case 170:
                    performIdleMaintenance();
                    reply.writeNoException();
                    return true;
                case 171:
                    IBinder _arg0145 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    appNotRespondingViaProvider(_arg0145);
                    reply.writeNoException();
                    return true;
                case 172:
                    int _arg0146 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result82 = getTaskBounds(_arg0146);
                    reply.writeNoException();
                    reply.writeTypedObject(_result82, 1);
                    return true;
                case 173:
                    String _arg0147 = data.readString();
                    int _arg1109 = data.readInt();
                    int _arg268 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result83 = setProcessMemoryTrimLevel(_arg0147, _arg1109, _arg268);
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 174:
                    IIntentSender _arg0148 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    String _arg1111 = data.readString();
                    data.enforceNoDataAvail();
                    String _result84 = getTagForIntentSender(_arg0148, _arg1111);
                    reply.writeNoException();
                    reply.writeString(_result84);
                    return true;
                case 175:
                    int _arg0149 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result85 = startUserInBackground(_arg0149);
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 176:
                    boolean _result86 = isInLockTaskMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result86);
                    return true;
                case 177:
                    int _arg0150 = data.readInt();
                    Bundle _arg1112 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result87 = startActivityFromRecents(_arg0150, _arg1112);
                    reply.writeNoException();
                    reply.writeInt(_result87);
                    return true;
                case 178:
                    int _arg0151 = data.readInt();
                    data.enforceNoDataAvail();
                    startSystemLockTaskMode(_arg0151);
                    reply.writeNoException();
                    return true;
                case 179:
                    IBinder _arg0152 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result88 = isTopOfTask(_arg0152);
                    reply.writeNoException();
                    reply.writeBoolean(_result88);
                    return true;
                case 180:
                    bootAnimationComplete();
                    reply.writeNoException();
                    return true;
                case 181:
                    int _arg0153 = data.readInt();
                    data.enforceNoDataAvail();
                    setThemeOverlayReady(_arg0153);
                    reply.writeNoException();
                    return true;
                case 182:
                    ITaskStackListener _arg0154 = ITaskStackListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTaskStackListener(_arg0154);
                    reply.writeNoException();
                    return true;
                case 183:
                    ITaskStackListener _arg0155 = ITaskStackListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterTaskStackListener(_arg0155);
                    reply.writeNoException();
                    return true;
                case 184:
                    int _arg0156 = data.readInt();
                    byte[] _arg1113 = data.createByteArray();
                    data.enforceNoDataAvail();
                    notifyCleartextNetwork(_arg0156, _arg1113);
                    reply.writeNoException();
                    return true;
                case 185:
                    int _arg0157 = data.readInt();
                    int _arg1114 = data.readInt();
                    data.enforceNoDataAvail();
                    setTaskResizeable(_arg0157, _arg1114);
                    reply.writeNoException();
                    return true;
                case 186:
                    int _arg0158 = data.readInt();
                    Rect _arg1115 = (Rect) data.readTypedObject(Rect.CREATOR);
                    int _arg269 = data.readInt();
                    data.enforceNoDataAvail();
                    resizeTask(_arg0158, _arg1115, _arg269);
                    reply.writeNoException();
                    return true;
                case 187:
                    int _result89 = getLockTaskModeState();
                    reply.writeNoException();
                    reply.writeInt(_result89);
                    return true;
                case 188:
                    String _arg0159 = data.readString();
                    int _arg1116 = data.readInt();
                    long _arg270 = data.readLong();
                    String _arg342 = data.readString();
                    data.enforceNoDataAvail();
                    setDumpHeapDebugLimit(_arg0159, _arg1116, _arg270, _arg342);
                    reply.writeNoException();
                    return true;
                case 189:
                    String _arg0160 = data.readString();
                    data.enforceNoDataAvail();
                    dumpHeapFinished(_arg0160);
                    reply.writeNoException();
                    return true;
                case 190:
                    int _arg0161 = data.readInt();
                    String[] _arg1117 = data.createStringArray();
                    data.enforceNoDataAvail();
                    updateLockTaskPackages(_arg0161, _arg1117);
                    reply.writeNoException();
                    return true;
                case 191:
                    IIntentSender _arg0162 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    WorkSource _arg1118 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    int _arg271 = data.readInt();
                    String _arg343 = data.readString();
                    data.enforceNoDataAvail();
                    noteAlarmStart(_arg0162, _arg1118, _arg271, _arg343);
                    reply.writeNoException();
                    return true;
                case 192:
                    IIntentSender _arg0163 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    WorkSource _arg1119 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    int _arg272 = data.readInt();
                    String _arg344 = data.readString();
                    data.enforceNoDataAvail();
                    noteAlarmFinish(_arg0163, _arg1119, _arg272, _arg344);
                    reply.writeNoException();
                    return true;
                case 193:
                    String _arg0164 = data.readString();
                    String _arg1120 = data.readString();
                    data.enforceNoDataAvail();
                    int _result90 = getPackageProcessState(_arg0164, _arg1120);
                    reply.writeNoException();
                    reply.writeInt(_result90);
                    return true;
                case 194:
                    boolean _result91 = startBinderTracking();
                    reply.writeNoException();
                    reply.writeBoolean(_result91);
                    return true;
                case 195:
                    ParcelFileDescriptor _arg0165 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result92 = stopBinderTrackingAndDump(_arg0165);
                    reply.writeNoException();
                    reply.writeBoolean(_result92);
                    return true;
                case 196:
                    boolean _arg0166 = data.readBoolean();
                    data.enforceNoDataAvail();
                    suppressResizeConfigChanges(_arg0166);
                    reply.writeNoException();
                    return true;
                case 197:
                    int _arg0167 = data.readInt();
                    byte[] _arg1121 = data.createByteArray();
                    byte[] _arg273 = data.createByteArray();
                    IProgressListener _arg345 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result93 = unlockUser(_arg0167, _arg1121, _arg273, _arg345);
                    reply.writeNoException();
                    reply.writeBoolean(_result93);
                    return true;
                case 198:
                    int _arg0168 = data.readInt();
                    IProgressListener _arg1122 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result94 = unlockUser2(_arg0168, _arg1122);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 199:
                    String _arg0169 = data.readString();
                    int _arg1123 = data.readInt();
                    data.enforceNoDataAvail();
                    killPackageDependents(_arg0169, _arg1123);
                    reply.writeNoException();
                    return true;
                case 200:
                    String _arg0170 = data.readString();
                    int _arg1124 = data.readInt();
                    data.enforceNoDataAvail();
                    makePackageIdle(_arg0170, _arg1124);
                    reply.writeNoException();
                    return true;
                case 201:
                    boolean _arg0171 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDeterministicUidIdle(_arg0171);
                    reply.writeNoException();
                    return true;
                case 202:
                    int _result95 = getMemoryTrimLevel();
                    reply.writeNoException();
                    reply.writeInt(_result95);
                    return true;
                case 203:
                    ComponentName _arg0172 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result96 = isVrModePackageEnabled(_arg0172);
                    reply.writeNoException();
                    reply.writeBoolean(_result96);
                    return true;
                case 204:
                    int _arg0173 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyLockedProfile(_arg0173);
                    reply.writeNoException();
                    return true;
                case 205:
                    Intent _arg0174 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg1125 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    startConfirmDeviceCredentialIntent(_arg0174, _arg1125);
                    reply.writeNoException();
                    return true;
                case 206:
                    sendIdleJobTrigger();
                    reply.writeNoException();
                    return true;
                case 207:
                    IApplicationThread _arg0175 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    IIntentSender _arg1126 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    IBinder _arg274 = data.readStrongBinder();
                    int _arg346 = data.readInt();
                    Intent _arg434 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg523 = data.readString();
                    IIntentReceiver _arg619 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    String _arg715 = data.readString();
                    Bundle _arg812 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result97 = sendIntentSender(_arg0175, _arg1126, _arg274, _arg346, _arg434, _arg523, _arg619, _arg715, _arg812);
                    reply.writeNoException();
                    reply.writeInt(_result97);
                    return true;
                case 208:
                    String _arg0176 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result98 = isBackgroundRestricted(_arg0176);
                    reply.writeNoException();
                    reply.writeBoolean(_result98);
                    return true;
                case 209:
                    int _arg0177 = data.readInt();
                    data.enforceNoDataAvail();
                    setRenderThread(_arg0177);
                    reply.writeNoException();
                    return true;
                case 210:
                    boolean _arg0178 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setHasTopUi(_arg0178);
                    reply.writeNoException();
                    return true;
                case 211:
                    int _arg0179 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelTaskWindowTransition(_arg0179);
                    reply.writeNoException();
                    return true;
                case 212:
                    List<String> _arg0180 = data.createStringArrayList();
                    int _arg1127 = data.readInt();
                    data.enforceNoDataAvail();
                    scheduleApplicationInfoChanged(_arg0180, _arg1127);
                    reply.writeNoException();
                    return true;
                case 213:
                    int _arg0181 = data.readInt();
                    data.enforceNoDataAvail();
                    setPersistentVrThread(_arg0181);
                    reply.writeNoException();
                    return true;
                case 214:
                    long _arg0182 = data.readLong();
                    data.enforceNoDataAvail();
                    waitForNetworkStateUpdate(_arg0182);
                    reply.writeNoException();
                    return true;
                case 215:
                    int _arg0183 = data.readInt();
                    data.enforceNoDataAvail();
                    backgroundAllowlistUid(_arg0183);
                    reply.writeNoException();
                    return true;
                case 216:
                    int _arg0184 = data.readInt();
                    IProgressListener _arg1128 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result99 = startUserInBackgroundWithListener(_arg0184, _arg1128);
                    reply.writeNoException();
                    reply.writeBoolean(_result99);
                    return true;
                case 217:
                    int _arg0185 = data.readInt();
                    String[] _arg1129 = data.createStringArray();
                    data.enforceNoDataAvail();
                    startDelegateShellPermissionIdentity(_arg0185, _arg1129);
                    reply.writeNoException();
                    return true;
                case 218:
                    stopDelegateShellPermissionIdentity();
                    reply.writeNoException();
                    return true;
                case 219:
                    List<String> _result100 = getDelegatedShellPermissions();
                    reply.writeNoException();
                    reply.writeStringList(_result100);
                    return true;
                case 220:
                    ParcelFileDescriptor _result101 = getLifeMonitor();
                    reply.writeNoException();
                    reply.writeTypedObject(_result101, 1);
                    return true;
                case 221:
                    int _arg0186 = data.readInt();
                    IProgressListener _arg1130 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result102 = startUserInForegroundWithListener(_arg0186, _arg1130);
                    reply.writeNoException();
                    reply.writeBoolean(_result102);
                    return true;
                case 222:
                    String _arg0187 = data.readString();
                    data.enforceNoDataAvail();
                    appNotResponding(_arg0187);
                    reply.writeNoException();
                    return true;
                case 223:
                    String _arg0188 = data.readString();
                    int _arg1131 = data.readInt();
                    int _arg275 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice<ApplicationStartInfo> _result103 = getHistoricalProcessStartReasons(_arg0188, _arg1131, _arg275);
                    reply.writeNoException();
                    reply.writeTypedObject(_result103, 1);
                    return true;
                case 224:
                    IApplicationStartInfoCompleteListener _arg0189 = IApplicationStartInfoCompleteListener.Stub.asInterface(data.readStrongBinder());
                    int _arg1132 = data.readInt();
                    data.enforceNoDataAvail();
                    addApplicationStartInfoCompleteListener(_arg0189, _arg1132);
                    reply.writeNoException();
                    return true;
                case 225:
                    IApplicationStartInfoCompleteListener _arg0190 = IApplicationStartInfoCompleteListener.Stub.asInterface(data.readStrongBinder());
                    int _arg1133 = data.readInt();
                    data.enforceNoDataAvail();
                    removeApplicationStartInfoCompleteListener(_arg0190, _arg1133);
                    reply.writeNoException();
                    return true;
                case 226:
                    int _arg0191 = data.readInt();
                    long _arg1134 = data.readLong();
                    int _arg276 = data.readInt();
                    data.enforceNoDataAvail();
                    addStartInfoTimestamp(_arg0191, _arg1134, _arg276);
                    reply.writeNoException();
                    return true;
                case 227:
                    long _arg0192 = data.readLong();
                    long _arg1135 = data.readLong();
                    data.enforceNoDataAvail();
                    reportStartInfoViewTimestamps(_arg0192, _arg1135);
                    return true;
                case 228:
                    String _arg0193 = data.readString();
                    int _arg1136 = data.readInt();
                    int _arg277 = data.readInt();
                    int _arg347 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice<ApplicationExitInfo> _result104 = getHistoricalProcessExitReasons(_arg0193, _arg1136, _arg277, _arg347);
                    reply.writeNoException();
                    reply.writeTypedObject(_result104, 1);
                    return true;
                case 229:
                    int[] _arg0194 = data.createIntArray();
                    String _arg1137 = data.readString();
                    data.enforceNoDataAvail();
                    killProcessesWhenImperceptible(_arg0194, _arg1137);
                    reply.writeNoException();
                    return true;
                case 230:
                    ComponentName _arg0195 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    LocusId _arg1138 = (LocusId) data.readTypedObject(LocusId.CREATOR);
                    IBinder _arg278 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    setActivityLocusContext(_arg0195, _arg1138, _arg278);
                    reply.writeNoException();
                    return true;
                case 231:
                    byte[] _arg0196 = data.createByteArray();
                    data.enforceNoDataAvail();
                    setProcessStateSummary(_arg0196);
                    reply.writeNoException();
                    return true;
                case 232:
                    boolean _result105 = isAppFreezerSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result105);
                    return true;
                case 233:
                    boolean _result106 = isAppFreezerEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 234:
                    int _arg0197 = data.readInt();
                    int _arg1139 = data.readInt();
                    String _arg279 = data.readString();
                    data.enforceNoDataAvail();
                    killUidForPermissionChange(_arg0197, _arg1139, _arg279);
                    reply.writeNoException();
                    return true;
                case 235:
                    resetAppErrors();
                    reply.writeNoException();
                    return true;
                case 236:
                    boolean _arg0198 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result107 = enableAppFreezer(_arg0198);
                    reply.writeNoException();
                    reply.writeBoolean(_result107);
                    return true;
                case 237:
                    boolean _arg0199 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result108 = enableFgsNotificationRateLimit(_arg0199);
                    reply.writeNoException();
                    reply.writeBoolean(_result108);
                    return true;
                case 238:
                    IBinder _arg0200 = data.readStrongBinder();
                    int _arg1140 = data.readInt();
                    data.enforceNoDataAvail();
                    holdLock(_arg0200, _arg1140);
                    reply.writeNoException();
                    return true;
                case 239:
                    int _arg0201 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result109 = startProfile(_arg0201);
                    reply.writeNoException();
                    reply.writeBoolean(_result109);
                    return true;
                case 240:
                    int _arg0202 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result110 = stopProfile(_arg0202);
                    reply.writeNoException();
                    reply.writeBoolean(_result110);
                    return true;
                case 241:
                    IIntentSender _arg0203 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    int _arg1141 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result111 = queryIntentComponentsForIntentSender(_arg0203, _arg1141);
                    reply.writeNoException();
                    reply.writeTypedObject(_result111, 1);
                    return true;
                case 242:
                    int _arg0204 = data.readInt();
                    String _arg1142 = data.readString();
                    data.enforceNoDataAvail();
                    int _result112 = getUidProcessCapabilities(_arg0204, _arg1142);
                    reply.writeNoException();
                    reply.writeInt(_result112);
                    return true;
                case 243:
                    waitForBroadcastIdle();
                    reply.writeNoException();
                    return true;
                case 244:
                    waitForBroadcastBarrier();
                    reply.writeNoException();
                    return true;
                case 245:
                    String _arg0205 = data.readString();
                    long _arg1143 = data.readLong();
                    data.enforceNoDataAvail();
                    forceDelayBroadcastDelivery(_arg0205, _arg1143);
                    reply.writeNoException();
                    return true;
                case 246:
                    int _arg0206 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result113 = isProcessFrozen(_arg0206);
                    reply.writeNoException();
                    reply.writeBoolean(_result113);
                    return true;
                case 247:
                    int _arg0207 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result114 = getBackgroundRestrictionExemptionReason(_arg0207);
                    reply.writeNoException();
                    reply.writeInt(_result114);
                    return true;
                case 248:
                    int _arg0208 = data.readInt();
                    int _arg1144 = data.readInt();
                    IProgressListener _arg280 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result115 = startUserInBackgroundVisibleOnDisplay(_arg0208, _arg1144, _arg280);
                    reply.writeNoException();
                    reply.writeBoolean(_result115);
                    return true;
                case 249:
                    int _arg0209 = data.readInt();
                    IProgressListener _arg1145 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result116 = startProfileWithListener(_arg0209, _arg1145);
                    reply.writeNoException();
                    reply.writeBoolean(_result116);
                    return true;
                case 250:
                    int _arg0210 = data.readInt();
                    int _arg1146 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result117 = restartUserInBackground(_arg0210, _arg1146);
                    reply.writeNoException();
                    reply.writeInt(_result117);
                    return true;
                case 251:
                    int[] _result118 = getDisplayIdsForStartingVisibleBackgroundUsers();
                    reply.writeNoException();
                    reply.writeIntArray(_result118);
                    return true;
                case 252:
                    ComponentName _arg0211 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg1147 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result119 = shouldServiceTimeOut(_arg0211, _arg1147);
                    reply.writeNoException();
                    reply.writeBoolean(_result119);
                    return true;
                case 253:
                    ComponentName _arg0212 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg1148 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result120 = hasServiceTimeLimitExceeded(_arg0212, _arg1148);
                    reply.writeNoException();
                    reply.writeBoolean(_result120);
                    return true;
                case 254:
                    IUidFrozenStateChangedCallback _arg0213 = IUidFrozenStateChangedCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerUidFrozenStateChangedCallback(_arg0213);
                    reply.writeNoException();
                    return true;
                case 255:
                    IUidFrozenStateChangedCallback _arg0214 = IUidFrozenStateChangedCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUidFrozenStateChangedCallback(_arg0214);
                    reply.writeNoException();
                    return true;
                case 256:
                    int[] _arg0215 = data.createIntArray();
                    data.enforceNoDataAvail();
                    int[] _result121 = getUidFrozenState(_arg0215);
                    reply.writeNoException();
                    reply.writeIntArray(_result121);
                    return true;
                case 257:
                    String _arg0216 = data.readString();
                    int _arg1149 = data.readInt();
                    int _arg281 = data.readInt();
                    int _arg348 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result122 = checkPermissionForDevice(_arg0216, _arg1149, _arg281, _arg348);
                    reply.writeNoException();
                    reply.writeInt(_result122);
                    return true;
                case 258:
                    int _arg0217 = data.readInt();
                    int _arg1150 = data.readInt();
                    int _arg282 = data.readInt();
                    int _arg349 = data.readInt();
                    data.enforceNoDataAvail();
                    frozenBinderTransactionDetected(_arg0217, _arg1150, _arg282, _arg349);
                    return true;
                case 259:
                    int _arg0218 = data.readInt();
                    String _arg1151 = data.readString();
                    data.enforceNoDataAvail();
                    int _result123 = getBindingUidProcessState(_arg0218, _arg1151);
                    reply.writeNoException();
                    reply.writeInt(_result123);
                    return true;
                case 260:
                    int _arg0219 = data.readInt();
                    String _arg1152 = data.readString();
                    data.enforceNoDataAvail();
                    long _result124 = getUidLastIdleElapsedTime(_arg0219, _arg1152);
                    reply.writeNoException();
                    reply.writeLong(_result124);
                    return true;
                case 261:
                    int _arg0220 = data.readInt();
                    int _arg1153 = data.readInt();
                    String _arg283 = data.readString();
                    int _arg350 = data.readInt();
                    data.enforceNoDataAvail();
                    addOverridePermissionState(_arg0220, _arg1153, _arg283, _arg350);
                    reply.writeNoException();
                    return true;
                case 262:
                    int _arg0221 = data.readInt();
                    int _arg1154 = data.readInt();
                    String _arg284 = data.readString();
                    data.enforceNoDataAvail();
                    removeOverridePermissionState(_arg0221, _arg1154, _arg284);
                    reply.writeNoException();
                    return true;
                case 263:
                    int _arg0222 = data.readInt();
                    int _arg1155 = data.readInt();
                    data.enforceNoDataAvail();
                    clearOverridePermissionStates(_arg0222, _arg1155);
                    reply.writeNoException();
                    return true;
                case 264:
                    int _arg0223 = data.readInt();
                    data.enforceNoDataAvail();
                    clearAllOverridePermissionStates(_arg0223);
                    reply.writeNoException();
                    return true;
                case 265:
                    String _arg0224 = data.readString();
                    int _arg1156 = data.readInt();
                    int _arg285 = data.readInt();
                    boolean _arg351 = data.readBoolean();
                    int _arg435 = data.readInt();
                    String _arg524 = data.readString();
                    int _arg620 = data.readInt();
                    long _arg716 = data.readLong();
                    data.enforceNoDataAvail();
                    noteAppRestrictionEnabled(_arg0224, _arg1156, _arg285, _arg351, _arg435, _arg524, _arg620, _arg716);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IActivityManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.app.IActivityManager
            public ParcelFileDescriptor openContentUri(String uriString) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(uriString);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUidObserver(IUidObserver observer, int which, int cutpoint, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(which);
                    _data.writeInt(cutpoint);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUidObserver(IUidObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IBinder registerUidObserverForUids(IUidObserver observer, int which, int cutpoint, String callingPackage, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(which);
                    _data.writeInt(cutpoint);
                    _data.writeString(callingPackage);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addUidToObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observerToken);
                    _data.writeString(callingPackage);
                    _data.writeInt(uid);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeUidFromObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observerToken);
                    _data.writeString(callingPackage);
                    _data.writeInt(uid);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUidActive(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getUidProcessState(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkPermission(String permission, int pid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiBegin(int apiType, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiEnd(int apiType, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiStateChanged(int apiType, int state, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(state);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void handleApplicationCrash(IBinder app, ApplicationErrorReport.ParcelableCrashInfo crashInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeTypedObject(crashInfo, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivity(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeTypedObject(intent, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongBinder(resultTo);
                    _data.writeString(resultWho);
                    _data.writeInt(requestCode);
                    _data.writeInt(flags);
                    _data.writeTypedObject(profilerInfo, 0);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    try {
                        _data.writeString(callingPackage);
                        try {
                            _data.writeString(callingFeatureId);
                            try {
                                _data.writeTypedObject(intent, 0);
                            } catch (Throwable th) {
                                th = th;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resolvedType);
                        try {
                            _data.writeStrongBinder(resultTo);
                            try {
                                _data.writeString(resultWho);
                                try {
                                    _data.writeInt(requestCode);
                                } catch (Throwable th4) {
                                    th = th4;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                        try {
                            _data.writeInt(flags);
                            try {
                                _data.writeTypedObject(profilerInfo, 0);
                                try {
                                    _data.writeTypedObject(options, 0);
                                    try {
                                        this.mRemote.transact(15, _data, _reply, 0);
                                        _reply.readException();
                                        int _result = _reply.readInt();
                                        _reply.recycle();
                                        _data.recycle();
                                        return _result;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        _reply.recycle();
                                        _data.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
            }

            @Override // android.app.IActivityManager
            public void unhandledBack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean finishActivity(IBinder token, int code, Intent data, int finishTask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(code);
                    _data.writeTypedObject(data, 0);
                    _data.writeInt(finishTask);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent registerReceiver(IApplicationThread caller, String callerPackage, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callerPackage);
                    _data.writeStrongInterface(receiver);
                    _data.writeTypedObject(filter, 0);
                    _data.writeString(requiredPermission);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent registerReceiverWithFeature(IApplicationThread caller, String callerPackage, String callingFeatureId, String receiverId, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callerPackage);
                    _data.writeString(callingFeatureId);
                    _data.writeString(receiverId);
                    _data.writeStrongInterface(receiver);
                    _data.writeTypedObject(filter, 0);
                    _data.writeString(requiredPermission);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterReceiver(IIntentReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int broadcastIntent(IApplicationThread caller, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(intent, 0);
                    try {
                        _data.writeString(resolvedType);
                        try {
                            _data.writeStrongInterface(resultTo);
                        } catch (Throwable th) {
                            th = th;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    _data.writeInt(resultCode);
                    try {
                        _data.writeString(resultData);
                        try {
                            _data.writeTypedObject(map, 0);
                            try {
                                _data.writeStringArray(requiredPermissions);
                                try {
                                    _data.writeInt(appOp);
                                    try {
                                        _data.writeTypedObject(options, 0);
                                        try {
                                            _data.writeBoolean(serialized);
                                            try {
                                                _data.writeBoolean(sticky);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                _reply.recycle();
                                                _data.recycle();
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            _reply.recycle();
                                            _data.recycle();
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        _reply.recycle();
                                        _data.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(userId);
                        this.mRemote.transact(21, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public int broadcastIntentWithFeature(IApplicationThread caller, String callingFeatureId, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, String[] excludePermissions, String[] excludePackages, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingFeatureId);
                    try {
                        _data.writeTypedObject(intent, 0);
                    } catch (Throwable th) {
                        th = th;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    _data.writeString(resolvedType);
                    try {
                        _data.writeStrongInterface(resultTo);
                        try {
                            _data.writeInt(resultCode);
                            try {
                                _data.writeString(resultData);
                                try {
                                    _data.writeTypedObject(map, 0);
                                    try {
                                        _data.writeStringArray(requiredPermissions);
                                        try {
                                            _data.writeStringArray(excludePermissions);
                                            try {
                                                _data.writeStringArray(excludePackages);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                _reply.recycle();
                                                _data.recycle();
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            _reply.recycle();
                                            _data.recycle();
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        _reply.recycle();
                                        _data.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(appOp);
                        try {
                            _data.writeTypedObject(options, 0);
                            _data.writeBoolean(serialized);
                            _data.writeBoolean(sticky);
                            _data.writeInt(userId);
                            this.mRemote.transact(22, _data, _reply, 0);
                            _reply.readException();
                            int _result = _reply.readInt();
                            _reply.recycle();
                            _data.recycle();
                            return _result;
                        } catch (Throwable th10) {
                            th = th10;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public void unbroadcastIntent(IApplicationThread caller, Intent intent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishReceiver(IBinder who, int resultCode, String resultData, Bundle map, boolean abortBroadcast, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(who);
                    _data.writeInt(resultCode);
                    _data.writeString(resultData);
                    _data.writeTypedObject(map, 0);
                    _data.writeBoolean(abortBroadcast);
                    _data.writeInt(flags);
                    this.mRemote.transact(24, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void attachApplication(IApplicationThread app, long startSeq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(app);
                    _data.writeLong(startSeq);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishAttachApplication(long startSeq, long timestampApplicationOnCreateNs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(startSeq);
                    _data.writeLong(timestampApplicationOnCreateNs);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningTaskInfo> getTasks(int maxNum) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void moveTaskToFront(IApplicationThread caller, String callingPackage, int task, int flags, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeInt(task);
                    _data.writeInt(flags);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getTaskForActivity(IBinder token, boolean onlyRoot) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(onlyRoot);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ContentProviderHolder getContentProvider(IApplicationThread caller, String callingPackage, String name, int userId, boolean stable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeString(name);
                    _data.writeInt(userId);
                    _data.writeBoolean(stable);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    ContentProviderHolder _result = (ContentProviderHolder) _reply.readTypedObject(ContentProviderHolder.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void publishContentProviders(IApplicationThread caller, List<ContentProviderHolder> providers) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedList(providers, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean refContentProvider(IBinder connection, int stableDelta, int unstableDelta) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    _data.writeInt(stableDelta);
                    _data.writeInt(unstableDelta);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public PendingIntent getRunningServiceControlPanel(ComponentName service) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(service, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    PendingIntent _result = (PendingIntent) _reply.readTypedObject(PendingIntent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ComponentName startService(IApplicationThread caller, Intent service, String resolvedType, boolean requireForeground, String callingPackage, String callingFeatureId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeBoolean(requireForeground);
                    _data.writeString(callingPackage);
                    _data.writeString(callingFeatureId);
                    _data.writeInt(userId);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopService(IApplicationThread caller, Intent service, String resolvedType, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeInt(userId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int bindService(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String callingPackage, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(connection);
                    _data.writeLong(flags);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int bindServiceInstance(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String instanceName, String callingPackage, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(connection);
                    _data.writeLong(flags);
                    _data.writeString(instanceName);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateServiceGroup(IServiceConnection connection, int group, int importance) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(connection);
                    _data.writeInt(group);
                    _data.writeInt(importance);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unbindService(IServiceConnection connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(connection);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void publishService(IBinder token, Intent intent, IBinder service) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(intent, 0);
                    _data.writeStrongBinder(service);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDebugApp(String packageName, boolean waitForDebugger, boolean persistent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(waitForDebugger);
                    _data.writeBoolean(persistent);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAgentApp(String packageName, String agent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(agent);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAlwaysFinish(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startInstrumentation(ComponentName className, String profileFile, int flags, Bundle arguments, IInstrumentationWatcher watcher, IUiAutomationConnection connection, int userId, String abiOverride) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeString(profileFile);
                    _data.writeInt(flags);
                    _data.writeTypedObject(arguments, 0);
                    _data.writeStrongInterface(watcher);
                    _data.writeStrongInterface(connection);
                    _data.writeInt(userId);
                    _data.writeString(abiOverride);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addInstrumentationResults(IApplicationThread target, Bundle results) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(target);
                    _data.writeTypedObject(results, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishInstrumentation(IApplicationThread target, int resultCode, Bundle results) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(target);
                    _data.writeInt(resultCode);
                    _data.writeTypedObject(results, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Configuration getConfiguration() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    Configuration _result = (Configuration) _reply.readTypedObject(Configuration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean updateConfiguration(Configuration values) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean updateMccMncConfiguration(String mcc, String mnc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(mcc);
                    _data.writeString(mnc);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopServiceToken(ComponentName className, IBinder token, int startId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    _data.writeInt(startId);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessLimit(int max) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(max);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getProcessLimit() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkUriPermission(Uri uri, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(callerToken);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkContentUriPermissionFull(Uri uri, int pid, int uid, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] checkUriPermissions(List<Uri> uris, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(uris, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(callerToken);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void grantUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(targetPkg);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void revokeUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(targetPkg);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setActivityController(IActivityController watcher, boolean imAMonkey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    _data.writeBoolean(imAMonkey);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void showWaitingForDebugger(IApplicationThread who, boolean waiting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(who);
                    _data.writeBoolean(waiting);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void signalPersistentProcesses(int signal) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(signal);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice getRecentTasks(int maxNum, int flags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void serviceDoneExecuting(IBinder token, int type, int startId, int res, Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(type);
                    _data.writeInt(startId);
                    _data.writeInt(res);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(62, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IIntentSender getIntentSender(int type, String packageName, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(packageName);
                    _data.writeStrongBinder(token);
                    _data.writeString(resultWho);
                    _data.writeInt(requestCode);
                    _data.writeTypedArray(intents, 0);
                    _data.writeStringArray(resolvedTypes);
                    _data.writeInt(flags);
                    _data.writeTypedObject(options, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    IIntentSender _result = IIntentSender.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IIntentSender getIntentSenderWithFeature(int type, String packageName, String featureId, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(packageName);
                    try {
                        _data.writeString(featureId);
                        try {
                            _data.writeStrongBinder(token);
                            try {
                                _data.writeString(resultWho);
                            } catch (Throwable th2) {
                                th = th2;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(requestCode);
                        try {
                            _data.writeTypedArray(intents, 0);
                            try {
                                _data.writeStringArray(resolvedTypes);
                                try {
                                    _data.writeInt(flags);
                                } catch (Throwable th5) {
                                    th = th5;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                        try {
                            _data.writeTypedObject(options, 0);
                            try {
                                _data.writeInt(userId);
                                try {
                                    this.mRemote.transact(64, _data, _reply, 0);
                                    _reply.readException();
                                    IIntentSender _result = IIntentSender.Stub.asInterface(_reply.readStrongBinder());
                                    _reply.recycle();
                                    _data.recycle();
                                    return _result;
                                } catch (Throwable th8) {
                                    th = th8;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public void cancelIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    ActivityManager.PendingIntentInfo _result = (ActivityManager.PendingIntentInfo) _reply.readTypedObject(ActivityManager.PendingIntentInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean registerIntentSenderCancelListenerEx(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterIntentSenderCancelListener(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void enterSafeMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteWakeupAlarm(IIntentSender sender, WorkSource workSource, int sourceUid, String sourcePkg, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(sourcePkg);
                    _data.writeString(tag);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProvider(IBinder connection, boolean stable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    _data.writeBoolean(stable);
                    this.mRemote.transact(71, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setRequestedOrientation(IBinder token, int requestedOrientation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(requestedOrientation);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unbindFinished(IBinder token, Intent service, boolean doRebind) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeBoolean(doRebind);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessImportant(IBinder token, int pid, boolean isForeground, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(pid);
                    _data.writeBoolean(isForeground);
                    _data.writeString(reason);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setServiceForeground(ComponentName className, IBinder token, int id, Notification notification, int flags, int foregroundServiceType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    _data.writeInt(id);
                    _data.writeTypedObject(notification, 0);
                    _data.writeInt(flags);
                    _data.writeInt(foregroundServiceType);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getForegroundServiceType(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean moveActivityTaskToBack(IBinder token, boolean nonRoot) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(nonRoot);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMemoryInfo(ActivityManager.MemoryInfo outInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outInfo.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.ProcessErrorStateInfo> _result = _reply.createTypedArrayList(ActivityManager.ProcessErrorStateInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(keepState);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(userId);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopAppForUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean registerForegroundServiceObserver(IForegroundServiceObserver callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackage(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackageEvenWhenStopping(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean killPids(int[] pids, String reason, boolean secure) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    _data.writeBoolean(secure);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningServiceInfo> getServices(int maxNum, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeInt(flags);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningServiceInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningServiceInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningAppProcessInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningAppProcessInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IBinder peekService(Intent service, String resolvedType, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean profileControl(String process, int userId, boolean start, ProfilerInfo profilerInfo, int profileType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeBoolean(start);
                    _data.writeTypedObject(profilerInfo, 0);
                    _data.writeInt(profileType);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean shutdown(int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(timeout);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopAppSwitches() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resumeAppSwitches() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean bindBackupAgent(String packageName, int backupRestoreMode, int targetUserId, int backupDestination) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(backupRestoreMode);
                    _data.writeInt(targetUserId);
                    _data.writeInt(backupDestination);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void backupAgentCreated(String packageName, IBinder agent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStrongBinder(agent);
                    _data.writeInt(userId);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unbindBackupAgent(ApplicationInfo appInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(appInfo, 0);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int handleIncomingUser(int callingPid, int callingUid, int userId, boolean allowAll, boolean requireFull, String name, String callerPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeInt(callingUid);
                    _data.writeInt(userId);
                    _data.writeBoolean(allowAll);
                    _data.writeBoolean(requireFull);
                    _data.writeString(name);
                    _data.writeString(callerPackage);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addPackageDependency(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killApplication(String pkg, int appId, int userId, String reason, int exitInfoReason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    _data.writeInt(exitInfoReason);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void closeSystemDialogs(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    Debug.MemoryInfo[] _result = (Debug.MemoryInfo[]) _reply.createTypedArray(Debug.MemoryInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killApplicationProcess(String processName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(processName);
                    _data.writeInt(uid);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean handleApplicationWtf(IBinder app, String tag, boolean system, ApplicationErrorReport.ParcelableCrashInfo crashInfo, int immediateCallerPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeString(tag);
                    _data.writeBoolean(system);
                    _data.writeTypedObject(crashInfo, 0);
                    _data.writeInt(immediateCallerPid);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killBackgroundProcesses(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUserAMonkey() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ApplicationInfo> getRunningExternalApplications() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    List<ApplicationInfo> _result = _reply.createTypedArrayList(ApplicationInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishHeavyWeightApp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void handleApplicationStrictModeViolation(IBinder app, int penaltyMask, StrictMode.ViolationInfo crashInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeInt(penaltyMask);
                    _data.writeTypedObject(crashInfo, 0);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerStrictModeCallback(IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isTopActivityImmersive() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void crashApplicationWithType(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(initialPid);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(message);
                    _data.writeBoolean(force);
                    _data.writeInt(exceptionTypeId);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void crashApplicationWithTypeWithExtras(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId, Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(initialPid);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(message);
                    _data.writeBoolean(force);
                    _data.writeInt(exceptionTypeId);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMimeTypeFilterAsync(Uri uri, int userId, RemoteCallback resultCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(resultCallback, 0);
                    this.mRemote.transact(112, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean dumpHeap(String process, int userId, boolean managed, boolean mallocInfo, boolean runGc, String dumpBitmaps, String path, ParcelFileDescriptor fd, RemoteCallback finishCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeBoolean(managed);
                    _data.writeBoolean(mallocInfo);
                    _data.writeBoolean(runGc);
                    _data.writeString(dumpBitmaps);
                    _data.writeString(path);
                    _data.writeTypedObject(fd, 0);
                    _data.writeTypedObject(finishCallback, 0);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUserRunning(int userid, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeInt(flags);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setPackageScreenCompatMode(String packageName, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(mode);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean switchUser(int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getSwitchingFromUserMessage() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getSwitchingToUserMessage() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setStopUserOnSwitch(int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(value);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean removeTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerProcessObserver(IProcessObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterProcessObserver(IProcessObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isIntentSenderTargetedToPackage(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updatePersistentConfiguration(Configuration values) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updatePersistentConfigurationWithAttribution(Configuration values, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public long[] getProcessPss(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    long[] _result = _reply.createLongArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void showBootMessage(CharSequence msg, boolean always) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (msg != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(msg, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeBoolean(always);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killAllBackgroundProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ContentProviderHolder getContentProviderExternal(String name, int userId, IBinder token, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(token);
                    _data.writeString(tag);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    ContentProviderHolder _result = (ContentProviderHolder) _reply.readTypedObject(ContentProviderHolder.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProviderExternal(String name, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProviderExternalAsUser(String name, IBinder token, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStrongBinder(token);
                    _data.writeInt(userId);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMyMemoryState(ActivityManager.RunningAppProcessInfo outInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outInfo.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean killProcessesBelowForeground(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public UserInfo getCurrentUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getCurrentUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getLaunchedFromUid(IBinder activityToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unstableProviderDied(IBinder connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isIntentSenderAnActivity(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityAsUser(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    try {
                        _data.writeString(callingPackage);
                        try {
                            _data.writeTypedObject(intent, 0);
                            try {
                                _data.writeString(resolvedType);
                            } catch (Throwable th) {
                                th = th;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStrongBinder(resultTo);
                        try {
                            _data.writeString(resultWho);
                            try {
                                _data.writeInt(requestCode);
                                try {
                                    _data.writeInt(flags);
                                } catch (Throwable th4) {
                                    th = th4;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                        try {
                            _data.writeTypedObject(profilerInfo, 0);
                            try {
                                _data.writeTypedObject(options, 0);
                                try {
                                    _data.writeInt(userId);
                                    try {
                                        this.mRemote.transact(139, _data, _reply, 0);
                                        _reply.readException();
                                        int _result = _reply.readInt();
                                        _reply.recycle();
                                        _data.recycle();
                                        return _result;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        _reply.recycle();
                                        _data.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityAsUserWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(callingFeatureId);
                    try {
                        _data.writeTypedObject(intent, 0);
                        try {
                            _data.writeString(resolvedType);
                            try {
                                _data.writeStrongBinder(resultTo);
                            } catch (Throwable th2) {
                                th = th2;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resultWho);
                        try {
                            _data.writeInt(requestCode);
                            try {
                                _data.writeInt(flags);
                                try {
                                    _data.writeTypedObject(profilerInfo, 0);
                                } catch (Throwable th5) {
                                    th = th5;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                        try {
                            _data.writeTypedObject(options, 0);
                            try {
                                _data.writeInt(userId);
                                try {
                                    this.mRemote.transact(140, _data, _reply, 0);
                                    _reply.readException();
                                    int _result = _reply.readInt();
                                    _reply.recycle();
                                    _data.recycle();
                                    return _result;
                                } catch (Throwable th8) {
                                    th = th8;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public int stopUser(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeBoolean(stopProfileRegardlessOfParent);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserWithCallback(int userid, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserExceptCertainProfiles(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeBoolean(stopProfileRegardlessOfParent);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserWithDelayedLocking(int userid, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUserSwitchObserver(IUserSwitchObserver observer, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeString(name);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUserSwitchObserver(IUserSwitchObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getRunningUserIds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestSystemServerHeapDump() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReport(int bugreportType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(bugreportType);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReportWithDescription(String shareTitle, String shareDescription, int bugreportType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    _data.writeInt(bugreportType);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestTelephonyBugReport(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestWifiBugReport(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestInteractiveBugReportWithDescription(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestInteractiveBugReport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReportWithExtraAttachment(Uri extraAttachment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(extraAttachment, 0);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestFullBugReport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestRemoteBugReport(long nonce) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(nonce);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean launchBugReportHandlerApp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<String> getBugreportWhitelistedPackages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent getIntentForIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getLaunchedFromPackage(IBinder activityToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killUid(int appId, int userId, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setUserIsMonkey(boolean monkey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(monkey);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void hang(IBinder who, boolean allowRestart) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(who);
                    _data.writeBoolean(allowRestart);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityTaskManager.RootTaskInfo> _result = _reply.createTypedArrayList(ActivityTaskManager.RootTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void moveTaskToRootTask(int taskId, int rootTaskId, boolean toTop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(rootTaskId);
                    _data.writeBoolean(toTop);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setFocusedRootTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    ActivityTaskManager.RootTaskInfo _result = (ActivityTaskManager.RootTaskInfo) _reply.readTypedObject(ActivityTaskManager.RootTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void restart() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void performIdleMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void appNotRespondingViaProvider(IBinder connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Rect getTaskBounds(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setProcessMemoryTrimLevel(String process, int userId, int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeInt(level);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getTagForIntentSender(IIntentSender sender, String prefix) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeString(prefix);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackground(int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    this.mRemote.transact(175, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isInLockTaskMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityFromRecents(int taskId, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startSystemLockTaskMode(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isTopOfTask(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void bootAnimationComplete() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setThemeOverlayReady(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(181, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerTaskStackListener(ITaskStackListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterTaskStackListener(ITaskStackListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyCleartextNetwork(int uid, byte[] firstPacket) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeByteArray(firstPacket);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setTaskResizeable(int taskId, int resizeableMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(resizeableMode);
                    this.mRemote.transact(185, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resizeTask(int taskId, Rect bounds, int resizeMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bounds, 0);
                    _data.writeInt(resizeMode);
                    this.mRemote.transact(186, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getLockTaskModeState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDumpHeapDebugLimit(String processName, int uid, long maxMemSize, String reportPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(processName);
                    _data.writeInt(uid);
                    _data.writeLong(maxMemSize);
                    _data.writeString(reportPackage);
                    this.mRemote.transact(188, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void dumpHeapFinished(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeStringArray(packages);
                    this.mRemote.transact(190, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAlarmStart(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(tag);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAlarmFinish(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(tag);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getPackageProcessState(String packageName, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startBinderTracking() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopBinderTrackingAndDump(ParcelFileDescriptor fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(fd, 0);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void suppressResizeConfigChanges(boolean suppress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(suppress);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unlockUser(int userid, byte[] token, byte[] secret, IProgressListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeByteArray(token);
                    _data.writeByteArray(secret);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unlockUser2(int userId, IProgressListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(198, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killPackageDependents(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(199, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void makePackageIdle(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(200, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDeterministicUidIdle(boolean deterministic) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(deterministic);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getMemoryTrimLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isVrModePackageEnabled(ComponentName packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(packageName, 0);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyLockedProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startConfirmDeviceCredentialIntent(Intent intent, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(205, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void sendIdleJobTrigger() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(206, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int sendIntentSender(IApplicationThread caller, IIntentSender target, IBinder whitelistToken, int code, Intent intent, String resolvedType, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongInterface(target);
                    _data.writeStrongBinder(whitelistToken);
                    _data.writeInt(code);
                    _data.writeTypedObject(intent, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(finishedReceiver);
                    _data.writeString(requiredPermission);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(207, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isBackgroundRestricted(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setRenderThread(int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(tid);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setHasTopUi(boolean hasTopUi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(hasTopUi);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void cancelTaskWindowTransition(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void scheduleApplicationInfoChanged(List<String> packageNames, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(packageNames);
                    _data.writeInt(userId);
                    this.mRemote.transact(212, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setPersistentVrThread(int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(tid);
                    this.mRemote.transact(213, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForNetworkStateUpdate(long procStateSeq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(procStateSeq);
                    this.mRemote.transact(214, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void backgroundAllowlistUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(215, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackgroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(216, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startDelegateShellPermissionIdentity(int uid, String[] permissions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeStringArray(permissions);
                    this.mRemote.transact(217, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopDelegateShellPermissionIdentity() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(218, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<String> getDelegatedShellPermissions() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(219, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParcelFileDescriptor getLifeMonitor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(220, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInForegroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(221, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void appNotResponding(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(222, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String packageName, int maxNum, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(maxNum);
                    _data.writeInt(userId);
                    this.mRemote.transact(223, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<ApplicationStartInfo> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(userId);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(userId);
                    this.mRemote.transact(225, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addStartInfoTimestamp(int key, long timestampNs, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeLong(timestampNs);
                    _data.writeInt(userId);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void reportStartInfoViewTimestamps(long renderThreadDrawStartTimeNs, long framePresentedTimeNs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(renderThreadDrawStartTimeNs);
                    _data.writeLong(framePresentedTimeNs);
                    this.mRemote.transact(227, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String packageName, int pid, int maxNum, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(pid);
                    _data.writeInt(maxNum);
                    _data.writeInt(userId);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<ApplicationExitInfo> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killProcessesWhenImperceptible(int[] pids, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    this.mRemote.transact(229, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setActivityLocusContext(ComponentName activity, LocusId locusId, IBinder appToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(activity, 0);
                    _data.writeTypedObject(locusId, 0);
                    _data.writeStrongBinder(appToken);
                    this.mRemote.transact(230, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessStateSummary(byte[] state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByteArray(state);
                    this.mRemote.transact(231, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isAppFreezerSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(232, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isAppFreezerEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killUidForPermissionChange(int appId, int userId, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    this.mRemote.transact(234, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resetAppErrors() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(235, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean enableAppFreezer(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(236, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean enableFgsNotificationRateLimit(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(237, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void holdLock(IBinder token, int durationMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(durationMs);
                    this.mRemote.transact(238, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(239, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(240, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender sender, int matchFlags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeInt(matchFlags);
                    this.mRemote.transact(241, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getUidProcessCapabilities(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForBroadcastIdle() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForBroadcastBarrier() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceDelayBroadcastDelivery(String targetPackage, long delayedDurationMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(targetPackage);
                    _data.writeLong(delayedDurationMs);
                    this.mRemote.transact(245, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isProcessFrozen(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(246, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getBackgroundRestrictionExemptionReason(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(247, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackgroundVisibleOnDisplay(int userid, int displayId, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(248, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startProfileWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(249, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int restartUserInBackground(int userId, int userStartMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeInt(userStartMode);
                    this.mRemote.transact(250, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(251, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean shouldServiceTimeOut(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(252, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean hasServiceTimeLimitExceeded(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(253, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(254, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(255, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getUidFrozenState(int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(256, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkPermissionForDevice(String permission, int pid, int uid, int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(257, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void frozenBinderTransactionDetected(int debugPid, int code, int flags, int err) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(debugPid);
                    _data.writeInt(code);
                    _data.writeInt(flags);
                    _data.writeInt(err);
                    this.mRemote.transact(258, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getBindingUidProcessState(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(259, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public long getUidLastIdleElapsedTime(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(260, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addOverridePermissionState(int originatingUid, int uid, String permission, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    _data.writeString(permission);
                    _data.writeInt(result);
                    this.mRemote.transact(261, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeOverridePermissionState(int originatingUid, int uid, String permission) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    _data.writeString(permission);
                    this.mRemote.transact(262, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void clearOverridePermissionStates(int originatingUid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    this.mRemote.transact(263, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void clearAllOverridePermissionStates(int originatingUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    this.mRemote.transact(264, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAppRestrictionEnabled(String packageName, int uid, int restrictionType, boolean enabled, int reason, String subReason, int source, long threshold) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(restrictionType);
                    _data.writeBoolean(enabled);
                    _data.writeInt(reason);
                    _data.writeString(subReason);
                    _data.writeInt(source);
                    _data.writeLong(threshold);
                    this.mRemote.transact(265, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 264;
        }
    }
}
