package android.content.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.IPackageDataObserver;
import android.content.pm.IPackageDeleteObserver;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.UserHandle;
import com.oplus.app.OplusAppDynamicFeatureData;
import com.oplus.content.IOplusFeatureActionObserver;
import com.oplus.content.IOplusFeatureMapObserver;
import com.oplus.content.IOplusFeatureObserver;
import com.oplus.content.IOplusHideTransferObserver;
import com.oplus.content.OplusRemovableAppInfo;
import com.oplus.ota.OplusSystemUpdateInfo;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusPackageManager extends IInterface {
    public static final String DESCRIPTOR = "android.content.pm.IOplusPackageManager";

    Bundle appDetailsForwardToMarket(int i, Bundle bundle) throws RemoteException;

    void clearAllPackageDefaultApps() throws RemoteException;

    void clearPackageDefaultApps(String str) throws RemoteException;

    void deleteApplicationCacheFilesAsUser(String str, int i, IPackageDataObserver iPackageDataObserver) throws RemoteException;

    void deletePackage(String str, int i, int i2, int i3, int i4, IPackageDeleteObserver iPackageDeleteObserver) throws RemoteException;

    void deletePackageAsUser(String str, int i, int i2, int i3, int i4, IPackageDeleteObserver iPackageDeleteObserver) throws RemoteException;

    void deletePackageDelegated(String str, int i, int i2, int i3, int i4, IPackageDeleteObserver iPackageDeleteObserver) throws RemoteException;

    boolean disableFeature(String str) throws RemoteException;

    boolean disableFeatureMap(String str, int i) throws RemoteException;

    void dynamicDetectApp(OplusAppDynamicFeatureData oplusAppDynamicFeatureData) throws RemoteException;

    boolean enableFeature(String str) throws RemoteException;

    boolean enableFeatureMap(String str, int i) throws RemoteException;

    boolean fixupAppData(String str, String str2, int i) throws RemoteException;

    int getAbiCheckResult(String str) throws RemoteException;

    Map getActivityIconsCache(IPackageDeleteObserver iPackageDeleteObserver) throws RemoteException;

    ActivityInfo getActivityInfo(ComponentName componentName, long j, int i) throws RemoteException;

    Map getAllCustomizeDefaultApps() throws RemoteException;

    Bitmap getAppIconBitmap(String str) throws RemoteException;

    Map getAppIconsCache(boolean z) throws RemoteException;

    List<String> getAppListFromPartition(String str) throws RemoteException;

    OplusRemovableAppInfo getBusinessAppInfo(String str) throws RemoteException;

    List<OplusRemovableAppInfo> getBusinessAppInfos() throws RemoteException;

    List<String> getCptListByType(int i) throws RemoteException;

    String getCustomizeDefaultApp(String str) throws RemoteException;

    int getDataMoveFreezeState(String str) throws RemoteException;

    List<String> getDetectAppList() throws RemoteException;

    List<String> getFreezedApplicationList(UserHandle userHandle) throws RemoteException;

    List<ApplicationInfo> getIconPackList() throws RemoteException;

    String getMigMappingPkgName(boolean z, String str) throws RemoteException;

    List<String> getNotInstalledSystemApps() throws RemoteException;

    int getOplusFreezePackageState(String str, int i) throws RemoteException;

    List<String> getOplusFreezedPackageList(int i) throws RemoteException;

    int getOplusPackageFreezeFlag(String str, int i) throws RemoteException;

    FeatureInfo[] getOplusSystemAvailableFeatures() throws RemoteException;

    int getPackageFreezeState(String str, UserHandle userHandle) throws RemoteException;

    int getPackageFreezeUserSetting(String str, UserHandle userHandle) throws RemoteException;

    PackageInfo getPackageInfo(String str, int i) throws RemoteException;

    PackageInfo getPackageInfoAsUser(String str, int i, int i2) throws RemoteException;

    OplusRemovableAppInfo getRemovableAppInfo(String str) throws RemoteException;

    List<OplusRemovableAppInfo> getRemovableAppInfos() throws RemoteException;

    List<String> getRemovableAppList() throws RemoteException;

    List<OplusRemovableAppInfo> getRemovedAppInfos() throws RemoteException;

    OplusSystemUpdateInfo getSystemUpdateInfo() throws RemoteException;

    List<String> getUninstallableAppConfig(int i) throws RemoteException;

    List<String> getUserSettingFreezeableApplicationList(UserHandle userHandle) throws RemoteException;

    List<String> getValidAppList() throws RemoteException;

    boolean hasFeatureIPC(String str, int i) throws RemoteException;

    boolean inCptWhiteList(int i, String str) throws RemoteException;

    boolean inOplusFreezePackageList(String str, int i) throws RemoteException;

    boolean inOplusStandardWhiteList(String str, int i, String str2) throws RemoteException;

    boolean inPmsWhiteList(int i, String str, List<String> list) throws RemoteException;

    boolean inUninstallableAppConfig(int i, String str) throws RemoteException;

    boolean isClosedSuperFirewall() throws RemoteException;

    boolean isCrossVersionUpdate() throws RemoteException;

    boolean isDetectApp(String str) throws RemoteException;

    boolean isFreezeEnabled() throws RemoteException;

    boolean isPackageDefaultApp(String str) throws RemoteException;

    boolean isSecurePayApp(String str) throws RemoteException;

    boolean isSupportSessionWrite() throws RemoteException;

    boolean isSystemDataApp(String str) throws RemoteException;

    boolean isTranslatorWhitelistApp(String str) throws RemoteException;

    boolean markResolveIntentForMarket(String str) throws RemoteException;

    void notifyFeaturesMapUpdate(String str, String str2, int i) throws RemoteException;

    void notifyFeaturesUpdate(String str, String str2) throws RemoteException;

    int oplusFreezePackage(String str, int i, int i2, int i3, String str2) throws RemoteException;

    int oplusUnFreezePackage(String str, int i, int i2, int i3, String str2) throws RemoteException;

    boolean prohibitChildInstallation(int i, boolean z) throws RemoteException;

    List<String> queryIncompatibleApplist() throws RemoteException;

    List<ResolveInfo> queryIntentActivitiesAsUser(Intent intent, int i, int i2) throws RemoteException;

    boolean registerFeatureActionObserverInner(IOplusFeatureActionObserver iOplusFeatureActionObserver) throws RemoteException;

    boolean registerFeatureMapObserverInner(List<String> list, int i, IOplusFeatureMapObserver iOplusFeatureMapObserver) throws RemoteException;

    boolean registerFeatureObserverInner(List<String> list, IOplusFeatureObserver iOplusFeatureObserver) throws RemoteException;

    void removeCustomizeDefaultApp(String str) throws RemoteException;

    boolean restoreRemovableApp(String str, IntentSender intentSender, Bundle bundle) throws RemoteException;

    void sendMapCommonDcsUpload(String str, String str2, Map map) throws RemoteException;

    void setApplicationEnabledSetting(String str, int i, int i2, int i3, String str2) throws RemoteException;

    void setApplicationOplusHideAsUser(List<String> list, int i, boolean z, boolean z2, boolean z3, IOplusHideTransferObserver iOplusHideTransferObserver) throws RemoteException;

    boolean setCustomizeDefaultApp(String str, String str2) throws RemoteException;

    int setDataMoveFreezePackage(String str, boolean z, IBinder iBinder) throws RemoteException;

    String[] setDistractingPackageRestrictionsAsUser(String[] strArr, int i, int i2) throws RemoteException;

    void setFreezeEnable(boolean z) throws RemoteException;

    boolean setMarketRecommendPause(long j) throws RemoteException;

    void setPackageFreezeState(String str, int i, UserHandle userHandle) throws RemoteException;

    void setPackageFreezeUserSetting(String str, int i, UserHandle userHandle) throws RemoteException;

    boolean setSupportLibCompatibilityActive(String str) throws RemoteException;

    boolean unregisterFeatureActionObserverInner(IOplusFeatureActionObserver iOplusFeatureActionObserver) throws RemoteException;

    boolean unregisterFeatureMapObserverInner(int i, IOplusFeatureMapObserver iOplusFeatureMapObserver) throws RemoteException;

    boolean unregisterFeatureObserverInner(IOplusFeatureObserver iOplusFeatureObserver) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusPackageManager {
        @Override // android.content.pm.IOplusPackageManager
        public boolean isClosedSuperFirewall() throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public Bitmap getAppIconBitmap(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public Map getAppIconsCache(boolean compress) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public Map getActivityIconsCache(IPackageDeleteObserver observer) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean prohibitChildInstallation(int userId, boolean isInstall) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int oplusFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int oplusUnFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getOplusFreezePackageState(String pkgName, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean inOplusFreezePackageList(String pkgName, int userId) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getOplusFreezedPackageList(int userId) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getOplusPackageFreezeFlag(String pkgName, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public FeatureInfo[] getOplusSystemAvailableFeatures() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isSecurePayApp(String name) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isSystemDataApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean inPmsWhiteList(int type, String verifyStr, List<String> defaultList) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getRemovableAppList() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<OplusRemovableAppInfo> getRemovedAppInfos() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<OplusRemovableAppInfo> getRemovableAppInfos() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public OplusRemovableAppInfo getRemovableAppInfo(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean restoreRemovableApp(String packageName, IntentSender sender, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isSupportSessionWrite() throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getCptListByType(int tag) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean inCptWhiteList(int type, String verifyStr) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean inOplusStandardWhiteList(String filterName, int type, String verifyStr) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void sendMapCommonDcsUpload(String logTag, String eventId, Map map) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<ApplicationInfo> getIconPackList() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void dynamicDetectApp(OplusAppDynamicFeatureData featureData) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isDetectApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getDetectAppList() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isCrossVersionUpdate() throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getNotInstalledSystemApps() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getValidAppList() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getAppListFromPartition(String partition) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void deletePackageDelegated(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public OplusSystemUpdateInfo getSystemUpdateInfo() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean setCustomizeDefaultApp(String roleName, String packageName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void removeCustomizeDefaultApp(String roleName) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public String getCustomizeDefaultApp(String roleName) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public Map getAllCustomizeDefaultApps() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isPackageDefaultApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void clearPackageDefaultApps(String packageName) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public void clearAllPackageDefaultApps() throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean fixupAppData(String pkgName, String relativePath, int flags) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public String getMigMappingPkgName(boolean findOldNameByNew, String refPkgName) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getUninstallableAppConfig(int type) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean inUninstallableAppConfig(int type, String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isFreezeEnabled() throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void setFreezeEnable(boolean enabled) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getPackageFreezeState(String pkg, UserHandle userHandle) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getPackageFreezeUserSetting(String pkg, UserHandle userHandle) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void setPackageFreezeState(String pkg, int state, UserHandle userHandle) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public void setPackageFreezeUserSetting(String pkg, int setting, UserHandle userHandle) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getFreezedApplicationList(UserHandle userHandle) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> getUserSettingFreezeableApplicationList(UserHandle userHandle) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean hasFeatureIPC(String featureName, int featureID) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean enableFeature(String featureName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean disableFeature(String featureName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean enableFeatureMap(String featureName, int featureID) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean disableFeatureMap(String featureName, int featureID) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void notifyFeaturesUpdate(String action, String actionValue) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public void notifyFeaturesMapUpdate(String action, String actionValue, int featureID) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean registerFeatureObserverInner(List<String> features, IOplusFeatureObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean unregisterFeatureObserverInner(IOplusFeatureObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean registerFeatureMapObserverInner(List<String> featureList, int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean unregisterFeatureMapObserverInner(int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean registerFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean unregisterFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public Bundle appDetailsForwardToMarket(int type, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean markResolveIntentForMarket(String token) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getAbiCheckResult(String packageName) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<String> queryIncompatibleApplist() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean setMarketRecommendPause(long millseconds) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean isTranslatorWhitelistApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public boolean setSupportLibCompatibilityActive(String reason) throws RemoteException {
            return false;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void setApplicationEnabledSetting(String appPackageName, int newState, int flags, int userId, String callingPackage) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public ActivityInfo getActivityInfo(ComponentName component, long flags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public PackageInfo getPackageInfo(String packageName, int flags) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public PackageInfo getPackageInfoAsUser(String packageName, int flags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void deleteApplicationCacheFilesAsUser(String packageName, int userId, IPackageDataObserver observer) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public String[] setDistractingPackageRestrictionsAsUser(String[] packages, int restrictionFlags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<ResolveInfo> queryIntentActivitiesAsUser(Intent intent, int flags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public void deletePackage(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public void deletePackageAsUser(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public void setApplicationOplusHideAsUser(List<String> packageNameList, int userId, boolean hidden, boolean isKillApp, boolean sendBroadcast, IOplusHideTransferObserver observer) throws RemoteException {
        }

        @Override // android.content.pm.IOplusPackageManager
        public int setDataMoveFreezePackage(String packageName, boolean freeze, IBinder processMonitor) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public int getDataMoveFreezeState(String packageName) throws RemoteException {
            return 0;
        }

        @Override // android.content.pm.IOplusPackageManager
        public List<OplusRemovableAppInfo> getBusinessAppInfos() throws RemoteException {
            return null;
        }

        @Override // android.content.pm.IOplusPackageManager
        public OplusRemovableAppInfo getBusinessAppInfo(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusPackageManager {
        static final int TRANSACTION_appDetailsForwardToMarket = 68;
        static final int TRANSACTION_clearAllPackageDefaultApps = 42;
        static final int TRANSACTION_clearPackageDefaultApps = 41;
        static final int TRANSACTION_deleteApplicationCacheFilesAsUser = 79;
        static final int TRANSACTION_deletePackage = 82;
        static final int TRANSACTION_deletePackageAsUser = 83;
        static final int TRANSACTION_deletePackageDelegated = 34;
        static final int TRANSACTION_disableFeature = 57;
        static final int TRANSACTION_disableFeatureMap = 59;
        static final int TRANSACTION_dynamicDetectApp = 27;
        static final int TRANSACTION_enableFeature = 56;
        static final int TRANSACTION_enableFeatureMap = 58;
        static final int TRANSACTION_fixupAppData = 43;
        static final int TRANSACTION_getAbiCheckResult = 70;
        static final int TRANSACTION_getActivityIconsCache = 4;
        static final int TRANSACTION_getActivityInfo = 76;
        static final int TRANSACTION_getAllCustomizeDefaultApps = 39;
        static final int TRANSACTION_getAppIconBitmap = 2;
        static final int TRANSACTION_getAppIconsCache = 3;
        static final int TRANSACTION_getAppListFromPartition = 33;
        static final int TRANSACTION_getBusinessAppInfo = 88;
        static final int TRANSACTION_getBusinessAppInfos = 87;
        static final int TRANSACTION_getCptListByType = 22;
        static final int TRANSACTION_getCustomizeDefaultApp = 38;
        static final int TRANSACTION_getDataMoveFreezeState = 86;
        static final int TRANSACTION_getDetectAppList = 29;
        static final int TRANSACTION_getFreezedApplicationList = 53;
        static final int TRANSACTION_getIconPackList = 26;
        static final int TRANSACTION_getMigMappingPkgName = 44;
        static final int TRANSACTION_getNotInstalledSystemApps = 31;
        static final int TRANSACTION_getOplusFreezePackageState = 8;
        static final int TRANSACTION_getOplusFreezedPackageList = 10;
        static final int TRANSACTION_getOplusPackageFreezeFlag = 11;
        static final int TRANSACTION_getOplusSystemAvailableFeatures = 12;
        static final int TRANSACTION_getPackageFreezeState = 49;
        static final int TRANSACTION_getPackageFreezeUserSetting = 50;
        static final int TRANSACTION_getPackageInfo = 77;
        static final int TRANSACTION_getPackageInfoAsUser = 78;
        static final int TRANSACTION_getRemovableAppInfo = 19;
        static final int TRANSACTION_getRemovableAppInfos = 18;
        static final int TRANSACTION_getRemovableAppList = 16;
        static final int TRANSACTION_getRemovedAppInfos = 17;
        static final int TRANSACTION_getSystemUpdateInfo = 35;
        static final int TRANSACTION_getUninstallableAppConfig = 45;
        static final int TRANSACTION_getUserSettingFreezeableApplicationList = 54;
        static final int TRANSACTION_getValidAppList = 32;
        static final int TRANSACTION_hasFeatureIPC = 55;
        static final int TRANSACTION_inCptWhiteList = 23;
        static final int TRANSACTION_inOplusFreezePackageList = 9;
        static final int TRANSACTION_inOplusStandardWhiteList = 24;
        static final int TRANSACTION_inPmsWhiteList = 15;
        static final int TRANSACTION_inUninstallableAppConfig = 46;
        static final int TRANSACTION_isClosedSuperFirewall = 1;
        static final int TRANSACTION_isCrossVersionUpdate = 30;
        static final int TRANSACTION_isDetectApp = 28;
        static final int TRANSACTION_isFreezeEnabled = 47;
        static final int TRANSACTION_isPackageDefaultApp = 40;
        static final int TRANSACTION_isSecurePayApp = 13;
        static final int TRANSACTION_isSupportSessionWrite = 21;
        static final int TRANSACTION_isSystemDataApp = 14;
        static final int TRANSACTION_isTranslatorWhitelistApp = 73;
        static final int TRANSACTION_markResolveIntentForMarket = 69;
        static final int TRANSACTION_notifyFeaturesMapUpdate = 61;
        static final int TRANSACTION_notifyFeaturesUpdate = 60;
        static final int TRANSACTION_oplusFreezePackage = 6;
        static final int TRANSACTION_oplusUnFreezePackage = 7;
        static final int TRANSACTION_prohibitChildInstallation = 5;
        static final int TRANSACTION_queryIncompatibleApplist = 71;
        static final int TRANSACTION_queryIntentActivitiesAsUser = 81;
        static final int TRANSACTION_registerFeatureActionObserverInner = 66;
        static final int TRANSACTION_registerFeatureMapObserverInner = 64;
        static final int TRANSACTION_registerFeatureObserverInner = 62;
        static final int TRANSACTION_removeCustomizeDefaultApp = 37;
        static final int TRANSACTION_restoreRemovableApp = 20;
        static final int TRANSACTION_sendMapCommonDcsUpload = 25;
        static final int TRANSACTION_setApplicationEnabledSetting = 75;
        static final int TRANSACTION_setApplicationOplusHideAsUser = 84;
        static final int TRANSACTION_setCustomizeDefaultApp = 36;
        static final int TRANSACTION_setDataMoveFreezePackage = 85;
        static final int TRANSACTION_setDistractingPackageRestrictionsAsUser = 80;
        static final int TRANSACTION_setFreezeEnable = 48;
        static final int TRANSACTION_setMarketRecommendPause = 72;
        static final int TRANSACTION_setPackageFreezeState = 51;
        static final int TRANSACTION_setPackageFreezeUserSetting = 52;
        static final int TRANSACTION_setSupportLibCompatibilityActive = 74;
        static final int TRANSACTION_unregisterFeatureActionObserverInner = 67;
        static final int TRANSACTION_unregisterFeatureMapObserverInner = 65;
        static final int TRANSACTION_unregisterFeatureObserverInner = 63;

        public Stub() {
            attachInterface(this, IOplusPackageManager.DESCRIPTOR);
        }

        public static IOplusPackageManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusPackageManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusPackageManager)) {
                return (IOplusPackageManager) iin;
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
                    return "isClosedSuperFirewall";
                case 2:
                    return "getAppIconBitmap";
                case 3:
                    return "getAppIconsCache";
                case 4:
                    return "getActivityIconsCache";
                case 5:
                    return "prohibitChildInstallation";
                case 6:
                    return "oplusFreezePackage";
                case 7:
                    return "oplusUnFreezePackage";
                case 8:
                    return "getOplusFreezePackageState";
                case 9:
                    return "inOplusFreezePackageList";
                case 10:
                    return "getOplusFreezedPackageList";
                case 11:
                    return "getOplusPackageFreezeFlag";
                case 12:
                    return "getOplusSystemAvailableFeatures";
                case 13:
                    return "isSecurePayApp";
                case 14:
                    return "isSystemDataApp";
                case 15:
                    return "inPmsWhiteList";
                case 16:
                    return "getRemovableAppList";
                case 17:
                    return "getRemovedAppInfos";
                case 18:
                    return "getRemovableAppInfos";
                case 19:
                    return "getRemovableAppInfo";
                case 20:
                    return "restoreRemovableApp";
                case 21:
                    return "isSupportSessionWrite";
                case 22:
                    return "getCptListByType";
                case 23:
                    return "inCptWhiteList";
                case 24:
                    return "inOplusStandardWhiteList";
                case 25:
                    return "sendMapCommonDcsUpload";
                case 26:
                    return "getIconPackList";
                case 27:
                    return "dynamicDetectApp";
                case 28:
                    return "isDetectApp";
                case 29:
                    return "getDetectAppList";
                case 30:
                    return "isCrossVersionUpdate";
                case 31:
                    return "getNotInstalledSystemApps";
                case 32:
                    return "getValidAppList";
                case 33:
                    return "getAppListFromPartition";
                case 34:
                    return "deletePackageDelegated";
                case 35:
                    return "getSystemUpdateInfo";
                case 36:
                    return "setCustomizeDefaultApp";
                case 37:
                    return "removeCustomizeDefaultApp";
                case 38:
                    return "getCustomizeDefaultApp";
                case 39:
                    return "getAllCustomizeDefaultApps";
                case 40:
                    return "isPackageDefaultApp";
                case 41:
                    return "clearPackageDefaultApps";
                case 42:
                    return "clearAllPackageDefaultApps";
                case 43:
                    return "fixupAppData";
                case 44:
                    return "getMigMappingPkgName";
                case 45:
                    return "getUninstallableAppConfig";
                case 46:
                    return "inUninstallableAppConfig";
                case 47:
                    return "isFreezeEnabled";
                case 48:
                    return "setFreezeEnable";
                case 49:
                    return "getPackageFreezeState";
                case 50:
                    return "getPackageFreezeUserSetting";
                case 51:
                    return "setPackageFreezeState";
                case 52:
                    return "setPackageFreezeUserSetting";
                case 53:
                    return "getFreezedApplicationList";
                case 54:
                    return "getUserSettingFreezeableApplicationList";
                case 55:
                    return "hasFeatureIPC";
                case 56:
                    return "enableFeature";
                case 57:
                    return "disableFeature";
                case 58:
                    return "enableFeatureMap";
                case 59:
                    return "disableFeatureMap";
                case 60:
                    return "notifyFeaturesUpdate";
                case 61:
                    return "notifyFeaturesMapUpdate";
                case 62:
                    return "registerFeatureObserverInner";
                case 63:
                    return "unregisterFeatureObserverInner";
                case 64:
                    return "registerFeatureMapObserverInner";
                case 65:
                    return "unregisterFeatureMapObserverInner";
                case 66:
                    return "registerFeatureActionObserverInner";
                case 67:
                    return "unregisterFeatureActionObserverInner";
                case 68:
                    return "appDetailsForwardToMarket";
                case 69:
                    return "markResolveIntentForMarket";
                case 70:
                    return "getAbiCheckResult";
                case 71:
                    return "queryIncompatibleApplist";
                case 72:
                    return "setMarketRecommendPause";
                case 73:
                    return "isTranslatorWhitelistApp";
                case 74:
                    return "setSupportLibCompatibilityActive";
                case 75:
                    return "setApplicationEnabledSetting";
                case 76:
                    return "getActivityInfo";
                case 77:
                    return "getPackageInfo";
                case 78:
                    return "getPackageInfoAsUser";
                case 79:
                    return "deleteApplicationCacheFilesAsUser";
                case 80:
                    return "setDistractingPackageRestrictionsAsUser";
                case 81:
                    return "queryIntentActivitiesAsUser";
                case 82:
                    return "deletePackage";
                case 83:
                    return "deletePackageAsUser";
                case 84:
                    return "setApplicationOplusHideAsUser";
                case 85:
                    return "setDataMoveFreezePackage";
                case 86:
                    return "getDataMoveFreezeState";
                case 87:
                    return "getBusinessAppInfos";
                case 88:
                    return "getBusinessAppInfo";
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
                data.enforceInterface(IOplusPackageManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusPackageManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = isClosedSuperFirewall();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    Bitmap _result2 = getAppIconBitmap(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Map _result3 = getAppIconsCache(_arg02);
                    reply.writeNoException();
                    reply.writeMap(_result3);
                    return true;
                case 4:
                    IPackageDeleteObserver _arg03 = IPackageDeleteObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    Map _result4 = getActivityIconsCache(_arg03);
                    reply.writeNoException();
                    reply.writeMap(_result4);
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result5 = prohibitChildInstallation(_arg04, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    String _arg4 = data.readString();
                    data.enforceNoDataAvail();
                    int _result6 = oplusFreezePackage(_arg05, _arg12, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    int _arg13 = data.readInt();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    String _arg42 = data.readString();
                    data.enforceNoDataAvail();
                    int _result7 = oplusUnFreezePackage(_arg06, _arg13, _arg22, _arg32, _arg42);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    String _arg07 = data.readString();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result8 = getOplusFreezePackageState(_arg07, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    String _arg08 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = inOplusFreezePackageList(_arg08, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 10:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result10 = getOplusFreezedPackageList(_arg09);
                    reply.writeNoException();
                    reply.writeStringList(_result10);
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result11 = getOplusPackageFreezeFlag(_arg010, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 12:
                    FeatureInfo[] _result12 = getOplusSystemAvailableFeatures();
                    reply.writeNoException();
                    reply.writeTypedArray(_result12, 1);
                    return true;
                case 13:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = isSecurePayApp(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 14:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result14 = isSystemDataApp(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 15:
                    int _arg013 = data.readInt();
                    String _arg17 = data.readString();
                    List<String> _arg23 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result15 = inPmsWhiteList(_arg013, _arg17, _arg23);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 16:
                    List<String> _result16 = getRemovableAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                case 17:
                    List<OplusRemovableAppInfo> _result17 = getRemovedAppInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result17, 1);
                    return true;
                case 18:
                    List<OplusRemovableAppInfo> _result18 = getRemovableAppInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result18, 1);
                    return true;
                case 19:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    OplusRemovableAppInfo _result19 = getRemovableAppInfo(_arg014);
                    reply.writeNoException();
                    reply.writeTypedObject(_result19, 1);
                    return true;
                case 20:
                    String _arg015 = data.readString();
                    IntentSender _arg18 = (IntentSender) data.readTypedObject(IntentSender.CREATOR);
                    Bundle _arg24 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result20 = restoreRemovableApp(_arg015, _arg18, _arg24);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 21:
                    boolean _result21 = isSupportSessionWrite();
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 22:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result22 = getCptListByType(_arg016);
                    reply.writeNoException();
                    reply.writeStringList(_result22);
                    return true;
                case 23:
                    int _arg017 = data.readInt();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result23 = inCptWhiteList(_arg017, _arg19);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 24:
                    String _arg018 = data.readString();
                    int _arg110 = data.readInt();
                    String _arg25 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result24 = inOplusStandardWhiteList(_arg018, _arg110, _arg25);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 25:
                    String _arg019 = data.readString();
                    String _arg111 = data.readString();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg26 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    sendMapCommonDcsUpload(_arg019, _arg111, _arg26);
                    reply.writeNoException();
                    return true;
                case 26:
                    List<ApplicationInfo> _result25 = getIconPackList();
                    reply.writeNoException();
                    reply.writeTypedList(_result25, 1);
                    return true;
                case 27:
                    OplusAppDynamicFeatureData _arg020 = (OplusAppDynamicFeatureData) data.readTypedObject(OplusAppDynamicFeatureData.CREATOR);
                    data.enforceNoDataAvail();
                    dynamicDetectApp(_arg020);
                    return true;
                case 28:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result26 = isDetectApp(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 29:
                    List<String> _result27 = getDetectAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result27);
                    return true;
                case 30:
                    boolean _result28 = isCrossVersionUpdate();
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 31:
                    List<String> _result29 = getNotInstalledSystemApps();
                    reply.writeNoException();
                    reply.writeStringList(_result29);
                    return true;
                case 32:
                    List<String> _result30 = getValidAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result30);
                    return true;
                case 33:
                    String _arg022 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result31 = getAppListFromPartition(_arg022);
                    reply.writeNoException();
                    reply.writeStringList(_result31);
                    return true;
                case 34:
                    String _arg023 = data.readString();
                    int _arg112 = data.readInt();
                    int _arg27 = data.readInt();
                    int _arg33 = data.readInt();
                    int _arg43 = data.readInt();
                    IPackageDeleteObserver _arg5 = IPackageDeleteObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    deletePackageDelegated(_arg023, _arg112, _arg27, _arg33, _arg43, _arg5);
                    reply.writeNoException();
                    return true;
                case 35:
                    OplusSystemUpdateInfo _result32 = getSystemUpdateInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result32, 1);
                    return true;
                case 36:
                    String _arg024 = data.readString();
                    String _arg113 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result33 = setCustomizeDefaultApp(_arg024, _arg113);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 37:
                    String _arg025 = data.readString();
                    data.enforceNoDataAvail();
                    removeCustomizeDefaultApp(_arg025);
                    reply.writeNoException();
                    return true;
                case 38:
                    String _arg026 = data.readString();
                    data.enforceNoDataAvail();
                    String _result34 = getCustomizeDefaultApp(_arg026);
                    reply.writeNoException();
                    reply.writeString(_result34);
                    return true;
                case 39:
                    Map _result35 = getAllCustomizeDefaultApps();
                    reply.writeNoException();
                    reply.writeMap(_result35);
                    return true;
                case 40:
                    String _arg027 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result36 = isPackageDefaultApp(_arg027);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 41:
                    String _arg028 = data.readString();
                    data.enforceNoDataAvail();
                    clearPackageDefaultApps(_arg028);
                    reply.writeNoException();
                    return true;
                case 42:
                    clearAllPackageDefaultApps();
                    reply.writeNoException();
                    return true;
                case 43:
                    String _arg029 = data.readString();
                    String _arg114 = data.readString();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result37 = fixupAppData(_arg029, _arg114, _arg28);
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 44:
                    boolean _arg030 = data.readBoolean();
                    String _arg115 = data.readString();
                    data.enforceNoDataAvail();
                    String _result38 = getMigMappingPkgName(_arg030, _arg115);
                    reply.writeNoException();
                    reply.writeString(_result38);
                    return true;
                case 45:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result39 = getUninstallableAppConfig(_arg031);
                    reply.writeNoException();
                    reply.writeStringList(_result39);
                    return true;
                case 46:
                    int _arg032 = data.readInt();
                    String _arg116 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result40 = inUninstallableAppConfig(_arg032, _arg116);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 47:
                    boolean _result41 = isFreezeEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result41);
                    return true;
                case 48:
                    boolean _arg033 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setFreezeEnable(_arg033);
                    reply.writeNoException();
                    return true;
                case 49:
                    String _arg034 = data.readString();
                    UserHandle _arg117 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result42 = getPackageFreezeState(_arg034, _arg117);
                    reply.writeNoException();
                    reply.writeInt(_result42);
                    return true;
                case 50:
                    String _arg035 = data.readString();
                    UserHandle _arg118 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result43 = getPackageFreezeUserSetting(_arg035, _arg118);
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case 51:
                    String _arg036 = data.readString();
                    int _arg119 = data.readInt();
                    UserHandle _arg29 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    setPackageFreezeState(_arg036, _arg119, _arg29);
                    reply.writeNoException();
                    return true;
                case 52:
                    String _arg037 = data.readString();
                    int _arg120 = data.readInt();
                    UserHandle _arg210 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    setPackageFreezeUserSetting(_arg037, _arg120, _arg210);
                    reply.writeNoException();
                    return true;
                case 53:
                    UserHandle _arg038 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    List<String> _result44 = getFreezedApplicationList(_arg038);
                    reply.writeNoException();
                    reply.writeStringList(_result44);
                    return true;
                case 54:
                    UserHandle _arg039 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    List<String> _result45 = getUserSettingFreezeableApplicationList(_arg039);
                    reply.writeNoException();
                    reply.writeStringList(_result45);
                    return true;
                case 55:
                    String _arg040 = data.readString();
                    int _arg121 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result46 = hasFeatureIPC(_arg040, _arg121);
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 56:
                    String _arg041 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result47 = enableFeature(_arg041);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 57:
                    String _arg042 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result48 = disableFeature(_arg042);
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 58:
                    String _arg043 = data.readString();
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result49 = enableFeatureMap(_arg043, _arg122);
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case 59:
                    String _arg044 = data.readString();
                    int _arg123 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result50 = disableFeatureMap(_arg044, _arg123);
                    reply.writeNoException();
                    reply.writeBoolean(_result50);
                    return true;
                case 60:
                    String _arg045 = data.readString();
                    String _arg124 = data.readString();
                    data.enforceNoDataAvail();
                    notifyFeaturesUpdate(_arg045, _arg124);
                    reply.writeNoException();
                    return true;
                case 61:
                    String _arg046 = data.readString();
                    String _arg125 = data.readString();
                    int _arg211 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyFeaturesMapUpdate(_arg046, _arg125, _arg211);
                    reply.writeNoException();
                    return true;
                case 62:
                    List<String> _arg047 = data.createStringArrayList();
                    IOplusFeatureObserver _arg126 = IOplusFeatureObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result51 = registerFeatureObserverInner(_arg047, _arg126);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 63:
                    IOplusFeatureObserver _arg048 = IOplusFeatureObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result52 = unregisterFeatureObserverInner(_arg048);
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 64:
                    List<String> _arg049 = data.createStringArrayList();
                    int _arg127 = data.readInt();
                    IOplusFeatureMapObserver _arg212 = IOplusFeatureMapObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result53 = registerFeatureMapObserverInner(_arg049, _arg127, _arg212);
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 65:
                    int _arg050 = data.readInt();
                    IOplusFeatureMapObserver _arg128 = IOplusFeatureMapObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result54 = unregisterFeatureMapObserverInner(_arg050, _arg128);
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 66:
                    IOplusFeatureActionObserver _arg051 = IOplusFeatureActionObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result55 = registerFeatureActionObserverInner(_arg051);
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 67:
                    IOplusFeatureActionObserver _arg052 = IOplusFeatureActionObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result56 = unregisterFeatureActionObserverInner(_arg052);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 68:
                    int _arg053 = data.readInt();
                    Bundle _arg129 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result57 = appDetailsForwardToMarket(_arg053, _arg129);
                    reply.writeNoException();
                    reply.writeTypedObject(_result57, 1);
                    return true;
                case 69:
                    String _arg054 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result58 = markResolveIntentForMarket(_arg054);
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 70:
                    String _arg055 = data.readString();
                    data.enforceNoDataAvail();
                    int _result59 = getAbiCheckResult(_arg055);
                    reply.writeNoException();
                    reply.writeInt(_result59);
                    return true;
                case 71:
                    List<String> _result60 = queryIncompatibleApplist();
                    reply.writeNoException();
                    reply.writeStringList(_result60);
                    return true;
                case 72:
                    long _arg056 = data.readLong();
                    data.enforceNoDataAvail();
                    boolean _result61 = setMarketRecommendPause(_arg056);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 73:
                    String _arg057 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result62 = isTranslatorWhitelistApp(_arg057);
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                case 74:
                    String _arg058 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result63 = setSupportLibCompatibilityActive(_arg058);
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 75:
                    String _arg059 = data.readString();
                    int _arg130 = data.readInt();
                    int _arg213 = data.readInt();
                    int _arg34 = data.readInt();
                    String _arg44 = data.readString();
                    data.enforceNoDataAvail();
                    setApplicationEnabledSetting(_arg059, _arg130, _arg213, _arg34, _arg44);
                    reply.writeNoException();
                    return true;
                case 76:
                    ComponentName _arg060 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    long _arg131 = data.readLong();
                    int _arg214 = data.readInt();
                    data.enforceNoDataAvail();
                    ActivityInfo _result64 = getActivityInfo(_arg060, _arg131, _arg214);
                    reply.writeNoException();
                    reply.writeTypedObject(_result64, 1);
                    return true;
                case 77:
                    String _arg061 = data.readString();
                    int _arg132 = data.readInt();
                    data.enforceNoDataAvail();
                    PackageInfo _result65 = getPackageInfo(_arg061, _arg132);
                    reply.writeNoException();
                    reply.writeTypedObject(_result65, 1);
                    return true;
                case 78:
                    String _arg062 = data.readString();
                    int _arg133 = data.readInt();
                    int _arg215 = data.readInt();
                    data.enforceNoDataAvail();
                    PackageInfo _result66 = getPackageInfoAsUser(_arg062, _arg133, _arg215);
                    reply.writeNoException();
                    reply.writeTypedObject(_result66, 1);
                    return true;
                case 79:
                    String _arg063 = data.readString();
                    int _arg134 = data.readInt();
                    IPackageDataObserver _arg216 = IPackageDataObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    deleteApplicationCacheFilesAsUser(_arg063, _arg134, _arg216);
                    reply.writeNoException();
                    return true;
                case 80:
                    String[] _arg064 = data.createStringArray();
                    int _arg135 = data.readInt();
                    int _arg217 = data.readInt();
                    data.enforceNoDataAvail();
                    String[] _result67 = setDistractingPackageRestrictionsAsUser(_arg064, _arg135, _arg217);
                    reply.writeNoException();
                    reply.writeStringArray(_result67);
                    return true;
                case 81:
                    Intent _arg065 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg136 = data.readInt();
                    int _arg218 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ResolveInfo> _result68 = queryIntentActivitiesAsUser(_arg065, _arg136, _arg218);
                    reply.writeNoException();
                    reply.writeTypedList(_result68, 1);
                    return true;
                case 82:
                    String _arg066 = data.readString();
                    int _arg137 = data.readInt();
                    int _arg219 = data.readInt();
                    int _arg35 = data.readInt();
                    int _arg45 = data.readInt();
                    IPackageDeleteObserver _arg52 = IPackageDeleteObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    deletePackage(_arg066, _arg137, _arg219, _arg35, _arg45, _arg52);
                    reply.writeNoException();
                    return true;
                case 83:
                    String _arg067 = data.readString();
                    int _arg138 = data.readInt();
                    int _arg220 = data.readInt();
                    int _arg36 = data.readInt();
                    int _arg46 = data.readInt();
                    IPackageDeleteObserver _arg53 = IPackageDeleteObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    deletePackageAsUser(_arg067, _arg138, _arg220, _arg36, _arg46, _arg53);
                    reply.writeNoException();
                    return true;
                case 84:
                    List<String> _arg068 = data.createStringArrayList();
                    int _arg139 = data.readInt();
                    boolean _arg221 = data.readBoolean();
                    boolean _arg37 = data.readBoolean();
                    boolean _arg47 = data.readBoolean();
                    IOplusHideTransferObserver _arg54 = IOplusHideTransferObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setApplicationOplusHideAsUser(_arg068, _arg139, _arg221, _arg37, _arg47, _arg54);
                    reply.writeNoException();
                    return true;
                case 85:
                    String _arg069 = data.readString();
                    boolean _arg140 = data.readBoolean();
                    IBinder _arg222 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result69 = setDataMoveFreezePackage(_arg069, _arg140, _arg222);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 86:
                    String _arg070 = data.readString();
                    data.enforceNoDataAvail();
                    int _result70 = getDataMoveFreezeState(_arg070);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 87:
                    List<OplusRemovableAppInfo> _result71 = getBusinessAppInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result71, 1);
                    return true;
                case 88:
                    String _arg071 = data.readString();
                    data.enforceNoDataAvail();
                    OplusRemovableAppInfo _result72 = getBusinessAppInfo(_arg071);
                    reply.writeNoException();
                    reply.writeTypedObject(_result72, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusPackageManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusPackageManager.DESCRIPTOR;
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isClosedSuperFirewall() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public Bitmap getAppIconBitmap(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public Map getAppIconsCache(boolean compress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeBoolean(compress);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public Map getActivityIconsCache(IPackageDeleteObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean prohibitChildInstallation(int userId, boolean isInstall) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(isInstall);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int oplusFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeInt(freezeFlag);
                    _data.writeInt(flag);
                    _data.writeString(callingPkg);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int oplusUnFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeInt(freezeFlag);
                    _data.writeInt(flag);
                    _data.writeString(callingPkg);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getOplusFreezePackageState(String pkgName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean inOplusFreezePackageList(String pkgName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getOplusFreezedPackageList(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getOplusPackageFreezeFlag(String pkgName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public FeatureInfo[] getOplusSystemAvailableFeatures() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    FeatureInfo[] _result = (FeatureInfo[]) _reply.createTypedArray(FeatureInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isSecurePayApp(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isSystemDataApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean inPmsWhiteList(int type, String verifyStr, List<String> defaultList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(verifyStr);
                    _data.writeStringList(defaultList);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getRemovableAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<OplusRemovableAppInfo> getRemovedAppInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    List<OplusRemovableAppInfo> _result = _reply.createTypedArrayList(OplusRemovableAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<OplusRemovableAppInfo> getRemovableAppInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    List<OplusRemovableAppInfo> _result = _reply.createTypedArrayList(OplusRemovableAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public OplusRemovableAppInfo getRemovableAppInfo(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    OplusRemovableAppInfo _result = (OplusRemovableAppInfo) _reply.readTypedObject(OplusRemovableAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean restoreRemovableApp(String packageName, IntentSender sender, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(sender, 0);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isSupportSessionWrite() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getCptListByType(int tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(tag);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean inCptWhiteList(int type, String verifyStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(verifyStr);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean inOplusStandardWhiteList(String filterName, int type, String verifyStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(filterName);
                    _data.writeInt(type);
                    _data.writeString(verifyStr);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void sendMapCommonDcsUpload(String logTag, String eventId, Map map) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(logTag);
                    _data.writeString(eventId);
                    _data.writeMap(map);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<ApplicationInfo> getIconPackList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    List<ApplicationInfo> _result = _reply.createTypedArrayList(ApplicationInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void dynamicDetectApp(OplusAppDynamicFeatureData featureData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeTypedObject(featureData, 0);
                    this.mRemote.transact(27, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isDetectApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getDetectAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isCrossVersionUpdate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getNotInstalledSystemApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getValidAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getAppListFromPartition(String partition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(partition);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void deletePackageDelegated(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(callUid);
                    _data.writeInt(callPid);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public OplusSystemUpdateInfo getSystemUpdateInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    OplusSystemUpdateInfo _result = (OplusSystemUpdateInfo) _reply.readTypedObject(OplusSystemUpdateInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean setCustomizeDefaultApp(String roleName, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(roleName);
                    _data.writeString(packageName);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void removeCustomizeDefaultApp(String roleName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(roleName);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public String getCustomizeDefaultApp(String roleName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(roleName);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public Map getAllCustomizeDefaultApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isPackageDefaultApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void clearPackageDefaultApps(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void clearAllPackageDefaultApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean fixupAppData(String pkgName, String relativePath, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(relativePath);
                    _data.writeInt(flags);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public String getMigMappingPkgName(boolean findOldNameByNew, String refPkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeBoolean(findOldNameByNew);
                    _data.writeString(refPkgName);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getUninstallableAppConfig(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean inUninstallableAppConfig(int type, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(pkgName);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isFreezeEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void setFreezeEnable(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getPackageFreezeState(String pkg, UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getPackageFreezeUserSetting(String pkg, UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void setPackageFreezeState(String pkg, int state, UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(state);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void setPackageFreezeUserSetting(String pkg, int setting, UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(setting);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getFreezedApplicationList(UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> getUserSettingFreezeableApplicationList(UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean hasFeatureIPC(String featureName, int featureID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    _data.writeInt(featureID);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean enableFeature(String featureName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean disableFeature(String featureName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean enableFeatureMap(String featureName, int featureID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    _data.writeInt(featureID);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean disableFeatureMap(String featureName, int featureID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    _data.writeInt(featureID);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void notifyFeaturesUpdate(String action, String actionValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(action);
                    _data.writeString(actionValue);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void notifyFeaturesMapUpdate(String action, String actionValue, int featureID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(action);
                    _data.writeString(actionValue);
                    _data.writeInt(featureID);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean registerFeatureObserverInner(List<String> features, IOplusFeatureObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStringList(features);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean unregisterFeatureObserverInner(IOplusFeatureObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean registerFeatureMapObserverInner(List<String> featureList, int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStringList(featureList);
                    _data.writeInt(featureID);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean unregisterFeatureMapObserverInner(int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(featureID);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean registerFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean unregisterFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public Bundle appDetailsForwardToMarket(int type, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean markResolveIntentForMarket(String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(token);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getAbiCheckResult(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<String> queryIncompatibleApplist() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean setMarketRecommendPause(long millseconds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeLong(millseconds);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean isTranslatorWhitelistApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public boolean setSupportLibCompatibilityActive(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void setApplicationEnabledSetting(String appPackageName, int newState, int flags, int userId, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(appPackageName);
                    _data.writeInt(newState);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public ActivityInfo getActivityInfo(ComponentName component, long flags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeTypedObject(component, 0);
                    _data.writeLong(flags);
                    _data.writeInt(userId);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    ActivityInfo _result = (ActivityInfo) _reply.readTypedObject(ActivityInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public PackageInfo getPackageInfo(String packageName, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(flags);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    PackageInfo _result = (PackageInfo) _reply.readTypedObject(PackageInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public PackageInfo getPackageInfoAsUser(String packageName, int flags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    PackageInfo _result = (PackageInfo) _reply.readTypedObject(PackageInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void deleteApplicationCacheFilesAsUser(String packageName, int userId, IPackageDataObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public String[] setDistractingPackageRestrictionsAsUser(String[] packages, int restrictionFlags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStringArray(packages);
                    _data.writeInt(restrictionFlags);
                    _data.writeInt(userId);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<ResolveInfo> queryIntentActivitiesAsUser(Intent intent, int flags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    List<ResolveInfo> _result = _reply.createTypedArrayList(ResolveInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void deletePackage(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(callUid);
                    _data.writeInt(callPid);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void deletePackageAsUser(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(callUid);
                    _data.writeInt(callPid);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public void setApplicationOplusHideAsUser(List<String> packageNameList, int userId, boolean hidden, boolean isKillApp, boolean sendBroadcast, IOplusHideTransferObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeStringList(packageNameList);
                    _data.writeInt(userId);
                    _data.writeBoolean(hidden);
                    _data.writeBoolean(isKillApp);
                    _data.writeBoolean(sendBroadcast);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int setDataMoveFreezePackage(String packageName, boolean freeze, IBinder processMonitor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(freeze);
                    _data.writeStrongBinder(processMonitor);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public int getDataMoveFreezeState(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public List<OplusRemovableAppInfo> getBusinessAppInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    List<OplusRemovableAppInfo> _result = _reply.createTypedArrayList(OplusRemovableAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.content.pm.IOplusPackageManager
            public OplusRemovableAppInfo getBusinessAppInfo(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPackageManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    OplusRemovableAppInfo _result = (OplusRemovableAppInfo) _reply.readTypedObject(OplusRemovableAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 87;
        }
    }
}
