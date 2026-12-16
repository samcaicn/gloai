package android.content.pm;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.PropertyInvalidatedCache;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.IOplusPackageManager;
import android.content.pm.IPackageDataObserver;
import android.content.pm.IPackageDeleteObserver;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Singleton;
import com.oplus.app.OplusAppDynamicFeatureData;
import com.oplus.content.IOplusFeatureActionObserver;
import com.oplus.content.IOplusFeatureMapObserver;
import com.oplus.content.IOplusFeatureObserver;
import com.oplus.content.IOplusHideTransferObserver;
import com.oplus.content.IOplusPackageHideObserver;
import com.oplus.content.OplusRemovableAppInfo;
import com.oplus.ota.OplusSystemUpdateInfo;
import com.oplus.wrapper.content.pm.IPackageDeleteObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusPackageManager {
    public static final int FLAG_APP_DATA_CE = 2;
    public static final int FLAG_APP_DATA_DE = 1;
    public static final int FLAG_APP_DATA_EXTERNAL_DATA = 16;
    public static final int FLAG_APP_DATA_EXTERNAL_MEDIA = 32;
    public static final int FLAG_APP_DATA_EXTERNAL_OBB = 64;
    public static final int FLAG_GET_SHORTCUTS_INTENT = 524288;
    public static final int INSTALL_FROM_OPLUS_ADB_INSTALLER = 268435456;
    public static final int INSTALL_SPEED_BACKGROUND = Integer.MIN_VALUE;
    public static final int INSTALL_SPEED_CPU_HIGH = 1073741824;
    public static final int INSTALL_SPEED_CPU_MID = 536870912;
    public static final String LIB_COMPAT_ACTIVE_MODE_DEFAULT = "default_active";
    public static final String LIB_COMPAT_ACTIVE_MODE_ENGINEER = "engineer_active";
    public static final String LIB_COMPAT_ACTIVE_MODE_INSTALLER = "installer_active";
    public static final String LIB_COMPAT_ACTIVE_MODE_RUS = "rus_active";
    public static final int MATCH_OPLUS_FREEZE_APP = 1073741824;
    public static final int OPLUS_DONT_KILL_APP = 268435456;
    public static final int OPLUS_FREEZE_FLAG_AUTO = 2;
    public static final int OPLUS_FREEZE_FLAG_MANUAL = 1;
    public static final int OPLUS_UNFREEZE_FLAG_NORMAL = 1;
    public static final int OPLUS_UNFREEZE_FLAG_TEMP = 2;
    private static final int QUERY_CODE_CLOSE_SUPER_FIREWALL = 1000;
    public static final int RE_INSTALL_DUPLICATE_PERMISSION = 1;
    public static final int STATE_OPLUS_FREEZE_FREEZED = 2;
    public static final int STATE_OPLUS_FREEZE_NORMAL = 0;
    public static final int STATE_OPLUS_FREEZE_TEMP_UNFREEZED = 1;
    private static final String TAG = "OplusPackageManager";
    private static OplusPackageManager mOplusPackageManager = null;
    private static final int sDefaultFlags = 1024;
    private final Context mContext;
    private static final PropertyInvalidatedCache<Integer, Boolean> GET_CLOSE_SUPER_FIREWALL = new PropertyInvalidatedCache<Integer, Boolean>(1, "sys.cache.get_close_super_firewall") { // from class: android.content.pm.OplusPackageManager.1
        public Boolean recompute(Integer code) {
            return Boolean.valueOf(OplusPackageManager.m66$$Nest$smgetClosedSuperFirewallValue());
        }

        public String queryToString(Integer code) {
            return String.format("code=%d", Integer.valueOf(code.intValue()));
        }
    };
    private static final Singleton<IOplusPackageManager> IOplusPackageManagerSingleton = new Singleton<IOplusPackageManager>() { // from class: android.content.pm.OplusPackageManager.2
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusPackageManager m67create() {
            try {
                IOplusPackageManager oplusPackageManager = IOplusPackageManager.Stub.asInterface(ActivityThread.getPackageManager().asBinder().getExtension());
                return oplusPackageManager;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };

    /* renamed from: -$$Nest$smgetClosedSuperFirewallValue, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m66$$Nest$smgetClosedSuperFirewallValue() {
        return getClosedSuperFirewallValue();
    }

    private static IOplusPackageManager getService() {
        return (IOplusPackageManager) IOplusPackageManagerSingleton.get();
    }

    public OplusPackageManager(Context context) {
        this.mContext = context;
    }

    public OplusPackageManager() {
        this.mContext = null;
    }

    public static OplusPackageManager getOplusPackageManager(Context context) {
        if (mOplusPackageManager != null) {
            return mOplusPackageManager;
        }
        mOplusPackageManager = new OplusPackageManager(context);
        return mOplusPackageManager;
    }

    public boolean isClosedSuperFirewall() {
        return ((Boolean) GET_CLOSE_SUPER_FIREWALL.query(1000)).booleanValue();
    }

    public Bitmap getAppIconBitmap(String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().getAppIconBitmap(packageName);
        }
        Log.e(TAG, "getAppIconBitmap failed because service has not been created");
        return null;
    }

    public Map getAppIconsCache(boolean compress) throws RemoteException {
        if (getService() != null) {
            return getService().getAppIconsCache(compress);
        }
        Log.e(TAG, "getAppIconsCache failed because service has not been created");
        return null;
    }

    public Map getActivityIconsCache(IPackageDeleteObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().getActivityIconsCache(observer);
        }
        Log.e(TAG, "getActivityIconsCache failed because service has not been created");
        return null;
    }

    public boolean prohibitChildInstallation(int userId, boolean isInstall) throws RemoteException {
        if (getService() != null) {
            return getService().prohibitChildInstallation(userId, isInstall);
        }
        Log.e(TAG, "prohibitChildInstallation failed because service has not been created");
        return false;
    }

    public int oplusFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
        if (getService() != null) {
            return getService().oplusFreezePackage(pkgName, userId, freezeFlag, flag, callingPkg);
        }
        Log.e(TAG, "oplusFreezePackage failed because service has not been created");
        return 0;
    }

    public int oplusUnFreezePackage(String pkgName, int userId, int freezeFlag, int flag, String callingPkg) throws RemoteException {
        if (getService() != null) {
            return getService().oplusUnFreezePackage(pkgName, userId, freezeFlag, flag, callingPkg);
        }
        Log.e(TAG, "oplusUnFreezePackage failed because service has not been created");
        return 0;
    }

    public int getOplusFreezePackageState(String pkgName, int userId) throws RemoteException {
        if (getService() != null) {
            return getService().getOplusFreezePackageState(pkgName, userId);
        }
        Log.e(TAG, "getOplusFreezePackageState failed because service has not been created");
        return 0;
    }

    public boolean inOplusFreezePackageList(String pkgName, int userId) throws RemoteException {
        if (getService() != null) {
            return getService().inOplusFreezePackageList(pkgName, userId);
        }
        Log.e(TAG, "inOplusFreezePackageList failed because service has not been created");
        return false;
    }

    public List<String> getOplusFreezedPackageList(int userId) throws RemoteException {
        if (getService() != null) {
            return getService().getOplusFreezedPackageList(userId);
        }
        Log.e(TAG, "getOplusFreezedPackageList failed because service has not been created");
        return null;
    }

    public int getOplusPackageFreezeFlag(String pkgName, int userId) throws RemoteException {
        if (getService() != null) {
            return getService().getOplusPackageFreezeFlag(pkgName, userId);
        }
        Log.e(TAG, "getOplusPackageFreezeFlag failed because service has not been created");
        return 0;
    }

    public boolean loadRegionFeature(String name) throws RemoteException {
        Log.e(TAG, "loadRegionFeature failed because no longer used");
        return false;
    }

    public FeatureInfo[] getOplusSystemAvailableFeatures() throws RemoteException {
        if (getService() != null) {
            return getService().getOplusSystemAvailableFeatures();
        }
        Log.e(TAG, "getOplusSystemAvailableFeatures failed because service has not been created");
        return null;
    }

    public boolean isSecurePayApp(String name) throws RemoteException {
        if (getService() != null) {
            return getService().isSecurePayApp(name);
        }
        Log.e(TAG, "isSecurePayApp failed because service has not been created");
        return false;
    }

    public boolean isSystemDataApp(String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().isSystemDataApp(packageName);
        }
        Log.e(TAG, "isSystemDataApp failed because service has not been created");
        return false;
    }

    public boolean inPmsWhiteList(int type, String verifyStr, List<String> defaultList) {
        if (getService() != null) {
            try {
                return getService().inPmsWhiteList(type, verifyStr, defaultList);
            } catch (RemoteException e) {
                Log.e(TAG, "inPmsWhiteList failed");
                return false;
            }
        }
        Log.e(TAG, "inPmsWhiteList failed because service has not been created");
        return false;
    }

    public boolean isFullFunctionMode() throws RemoteException {
        if (getService() != null) {
            return getService().isClosedSuperFirewall();
        }
        Log.e(TAG, "isFullFunctionMode failed because service has not been created");
        return false;
    }

    public Drawable getApplicationIconCacheAll(ApplicationInfo info) {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return info.loadIcon(this.mContext.getPackageManager());
    }

    public Drawable getApplicationIconCache(ApplicationInfo info) {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return info.loadIcon(this.mContext.getPackageManager());
    }

    public Drawable getApplicationIconCache(String packageName) throws PackageManager.NameNotFoundException {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return this.mContext.getPackageManager().getApplicationIcon(this.mContext.getPackageManager().getApplicationInfoAsUser(packageName, 1024, ActivityManager.getCurrentUser()));
    }

    public Drawable getApplicationIconCacheOrignal(ApplicationInfo info) {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return info.loadIcon(this.mContext.getPackageManager());
    }

    public Drawable getApplicationIconCacheOrignal(String packageName) throws PackageManager.NameNotFoundException {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return this.mContext.getPackageManager().getApplicationIcon(this.mContext.getPackageManager().getApplicationInfoAsUser(packageName, 1024, ActivityManager.getCurrentUser()));
    }

    public Drawable getActivityIconCache(ComponentName componentName) throws PackageManager.NameNotFoundException {
        if (this.mContext == null) {
            Log.e(TAG, "App must create OplusPackageManager with context parameter when using this method");
            return null;
        }
        return this.mContext.getPackageManager().getActivityInfo(componentName, 1024).loadIcon(this.mContext.getPackageManager());
    }

    public List<String> getRemovableAppList() throws RemoteException {
        if (getService() != null) {
            return getService().getRemovableAppList();
        }
        Log.e(TAG, "getRemovableAppList failed because service has not been created");
        return null;
    }

    public List<OplusRemovableAppInfo> getRemovedAppInfos() throws RemoteException {
        if (getService() != null) {
            return getService().getRemovedAppInfos();
        }
        Log.e(TAG, "getRemovedAppInfos failed because service has not been created");
        return null;
    }

    public List<OplusRemovableAppInfo> getRemovableAppInfos() throws RemoteException {
        if (getService() != null) {
            return getService().getRemovableAppInfos();
        }
        Log.e(TAG, "getRemovableAppInfos failed because service has not been created");
        return null;
    }

    public OplusRemovableAppInfo getRemovableAppInfo(String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().getRemovableAppInfo(packageName);
        }
        Log.e(TAG, "getRemovableAppInfo failed because service has not been created");
        return null;
    }

    public boolean restoreRemovableApp(String packageName, IntentSender sender, Bundle bundle) throws RemoteException {
        if (getService() != null) {
            return getService().restoreRemovableApp(packageName, sender, bundle);
        }
        Log.e(TAG, "restoreRemovableApp failed because service has not been created");
        return false;
    }

    public void checkEMMApkRuntimePermission(ComponentName cn2) throws SecurityException {
        String packageName = cn2.getPackageName();
        if (packageName == null) {
            throw new SecurityException("Package name is null");
        }
        throw new SecurityException("Peimission Denized. Deprecated API");
    }

    public boolean isSupportSessionWrite() throws RemoteException {
        if (getService() != null) {
            return getService().isSupportSessionWrite();
        }
        Log.e(TAG, "isSupportSessionWrite failed because service has not been created");
        return false;
    }

    public List<String> getCptListByType(int tag) throws RemoteException {
        if (getService() != null) {
            return getService().getCptListByType(tag);
        }
        Log.e(TAG, "getCptListByType failed because service has not been created");
        return null;
    }

    public void sendCptUpload(String pkgName, String point) throws RemoteException {
        Log.e(TAG, "sendCptUpload failed");
    }

    public boolean inCptWhiteList(int type, String verifyStr) {
        if (getService() != null) {
            try {
                return getService().inCptWhiteList(type, verifyStr);
            } catch (RemoteException e) {
                Log.e(TAG, "inCptWhiteList failed");
                return false;
            }
        }
        Log.e(TAG, "inCptWhiteList failed because service has not been created");
        return false;
    }

    public boolean inOplusStandardWhiteList(String filterName, int type, String verifyStr) throws RemoteException {
        if (getService() != null) {
            return getService().inOplusStandardWhiteList(filterName, type, verifyStr);
        }
        Log.e(TAG, "inOplusStandardWhiteList failed because service has not been created");
        return false;
    }

    public void sendMapCommonDcsUpload(String logTag, String eventId, Map map) throws RemoteException {
        if (getService() != null) {
            getService().sendMapCommonDcsUpload(logTag, eventId, map);
        } else {
            Log.e(TAG, "sendMapCommonDcsUpload failed because service has not been created");
        }
    }

    public List<ApplicationInfo> getIconPackList() {
        if (getService() != null) {
            try {
                return getService().getIconPackList();
            } catch (RemoteException e) {
                Log.e(TAG, "getIconPackList failed");
                return null;
            }
        }
        Log.e(TAG, "getIconPackList failed because service has not been created");
        return null;
    }

    public void dynamicDetectApp(OplusAppDynamicFeatureData featureData) throws RemoteException {
        if (getService() != null) {
            getService().dynamicDetectApp(featureData);
        } else {
            Log.e(TAG, "dynamicDetectApp failed because service has not been created");
        }
    }

    public boolean isDetectApp(String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().isDetectApp(packageName);
        }
        Log.e(TAG, "isDetectApp failed because service has not been created");
        return false;
    }

    public List<String> getDetectAppList() throws RemoteException {
        if (getService() != null) {
            return getService().getDetectAppList();
        }
        Log.e(TAG, "getDetectAppList failed because service has not been created");
        return null;
    }

    public boolean isCrossVersionUpdate() throws RemoteException {
        if (getService() != null) {
            return getService().isCrossVersionUpdate();
        }
        Log.e(TAG, "isCrossVersionUpdate failed because service has not been created");
        return false;
    }

    public List<String> getNotInstalledSystemApps() throws RemoteException {
        if (getService() != null) {
            return getService().getNotInstalledSystemApps();
        }
        Log.e(TAG, "getNotInstalledSystemApps failed because service has not been created");
        return null;
    }

    public List<String> getValidAppList() throws RemoteException {
        if (getService() != null) {
            return getService().getValidAppList();
        }
        Log.e(TAG, "getValidAppList failed because service has not been created");
        return null;
    }

    public List<String> getAppListFromPartition(String partition) throws RemoteException {
        if (getService() != null) {
            return getService().getAppListFromPartition(partition);
        }
        Log.e(TAG, "getAppListFromPartition failed because service has not been created");
        return null;
    }

    public void deletePackageDelegated(String packageName, int callUid, int callPid, int flags, int userId, IPackageDeleteObserver observer) throws RemoteException {
        if (getService() != null) {
            getService().deletePackageDelegated(packageName, callUid, callPid, flags, userId, observer);
        } else {
            Log.e(TAG, "deletePackageDelegated failed because service has not been created");
        }
    }

    public OplusSystemUpdateInfo getSystemUpdateInfo() throws RemoteException {
        if (getService() != null) {
            return getService().getSystemUpdateInfo();
        }
        Log.e(TAG, "getSystemUpdateInfo failed because service has not been created");
        return null;
    }

    public boolean fixupAppData(String pkgName, int flags) throws RuntimeException {
        return fixupAppData(pkgName, null, flags);
    }

    public boolean fixupAppData(String pkgName, String relativePath, int flags) throws RuntimeException {
        if (getService() != null) {
            try {
                return getService().fixupAppData(pkgName, relativePath, flags);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Log.e(TAG, "fixupAppData failed because service has not been created");
        return false;
    }

    public String getMigMappingPkgName(boolean findOldNameByNew, String refPkgName) throws RuntimeException {
        return null;
    }

    public List<String> getUninstallableAppConfig(int type) {
        if (getService() != null) {
            try {
                return getService().getUninstallableAppConfig(type);
            } catch (RemoteException e) {
                Log.e(TAG, "getUninstallableAppConfig failed");
                return null;
            }
        }
        Log.e(TAG, "getUninstallableAppConfig failed because service has not been created");
        return null;
    }

    public boolean inUninstallableAppConfig(int type, String pkgName) {
        if (TextUtils.isEmpty(pkgName)) {
            return false;
        }
        if (getService() != null) {
            try {
                return getService().inUninstallableAppConfig(type, pkgName);
            } catch (RemoteException e) {
                Log.e(TAG, "inUninstallableAppConfig failed");
            }
        } else {
            Log.e(TAG, "inUninstallableAppConfig failed because service has not been created");
        }
        return false;
    }

    public boolean setCustomizeDefaultApp(String roleName, String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().setCustomizeDefaultApp(roleName, packageName);
        }
        Log.e(TAG, "setCustomizeDefaultApp failed because service has not been created");
        return false;
    }

    public void removeCustomizeDefaultApp(String roleName) throws RemoteException {
        if (getService() != null) {
            getService().removeCustomizeDefaultApp(roleName);
        } else {
            Log.e(TAG, "removeCustomizeDefaultApp failed because service has not been created");
        }
    }

    public String getCustomizeDefaultApp(String roleName) throws RemoteException {
        if (getService() != null) {
            return getService().getCustomizeDefaultApp(roleName);
        }
        Log.e(TAG, "getCustomizeDefaultApp failed because service has not been created");
        return null;
    }

    public Map getAllCustomizeDefaultApps() {
        try {
            if (getService() == null) {
                Log.e(TAG, "getAllCustomizeDefaultApps failed because service has not been created");
                return null;
            }
            return getService().getAllCustomizeDefaultApps();
        } catch (RemoteException e) {
            Log.e(TAG, "getAllCustomizeDefaultApps failed: " + e.getMessage());
            return null;
        }
    }

    public boolean isPackageDefaultApp(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            Log.e(TAG, "isPackageDefaultApp error: package name is null");
            return false;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "isPackageDefaultApp failed: " + e.getMessage());
        }
        if (getService() != null) {
            return getService().isPackageDefaultApp(packageName);
        }
        Log.e(TAG, "isPackageDefaultApp failed because service has not been created");
        return false;
    }

    public void clearPackageDefaultApps(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            Log.e(TAG, "clearPackageDefaultApps error: package name is null");
        }
        try {
            if (getService() != null) {
                getService().clearPackageDefaultApps(packageName);
            } else {
                Log.e(TAG, "clearPackageDefaultApps failed because service has not been created");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "clearPackageDefaultApps failed: " + e.getMessage());
        }
    }

    public void clearAllPackageDefaultApps() {
        try {
            if (getService() == null) {
                Log.e(TAG, "clearAllPackageDefaultApps failed because service has not been created");
            } else {
                getService().clearAllPackageDefaultApps();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "clearAllPackageDefaultApps failed: " + e.getMessage());
        }
    }

    public boolean isFreezeEnabled() {
        if (getService() != null) {
            try {
                return getService().isFreezeEnabled();
            } catch (RemoteException e) {
                Log.e(TAG, "isFreezeEnabled failed");
                return false;
            }
        }
        Log.e(TAG, "isFreezeEnabled failed because service has not been created");
        return false;
    }

    public void setFreezeEnable(boolean enabled) {
        if (getService() != null) {
            try {
                getService().setFreezeEnable(enabled);
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "setFreezeEnable failed");
                return;
            }
        }
        Log.e(TAG, "setFreezeEnable failed because service has not been created");
    }

    public int getPackageFreezeState(String pkg, UserHandle userHandle) {
        if (getService() != null) {
            try {
                return getService().getPackageFreezeState(pkg, userHandle);
            } catch (RemoteException e) {
                Log.e(TAG, "getPackageFreezeState failed");
                return -1;
            }
        }
        Log.e(TAG, "getPackageFreezeState failed because service has not been created");
        return -1;
    }

    public int getPackageFreezeUserSetting(String pkg, UserHandle userHandle) {
        if (getService() != null) {
            try {
                return getService().getPackageFreezeUserSetting(pkg, userHandle);
            } catch (RemoteException e) {
                Log.e(TAG, "getPackageFreezeUserSetting failed");
                return -1;
            }
        }
        Log.e(TAG, "getPackageFreezeUserSetting failed because service has not been created");
        return -1;
    }

    public void setPackageFreezeState(String pkg, int state, UserHandle userHandle) {
        if (getService() != null) {
            try {
                getService().setPackageFreezeState(pkg, state, userHandle);
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "setPackageFreezeState failed");
                return;
            }
        }
        Log.e(TAG, "setPackageFreezeState failed because service has not been created");
    }

    public void setPackageFreezeUserSetting(String pkg, int setting, UserHandle userHandle) {
        if (getService() != null) {
            try {
                getService().setPackageFreezeUserSetting(pkg, setting, userHandle);
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "setPackageFreezeUserSetting failed");
                return;
            }
        }
        Log.e(TAG, "setPackageFreezeUserSetting failed because service has not been created");
    }

    public List<String> getFreezedApplicationList(UserHandle userHandle) {
        if (getService() != null) {
            try {
                return getService().getFreezedApplicationList(userHandle);
            } catch (RemoteException e) {
                Log.e(TAG, "getFreezedApplicationList failed");
                return null;
            }
        }
        Log.e(TAG, "getFreezedApplicationList failed because service has not been created");
        return null;
    }

    public List<String> getUserSettingFreezeableApplicationList(UserHandle userHandle) {
        if (getService() != null) {
            try {
                return getService().getUserSettingFreezeableApplicationList(userHandle);
            } catch (RemoteException e) {
                Log.e(TAG, "getUserSettingFreezeableApplicationList failed");
                return null;
            }
        }
        Log.e(TAG, "getUserSettingFreezeableApplicationList failed because service has not been created");
        return null;
    }

    public boolean hasFeatureIPC(String featureName, int featureID) throws RemoteException {
        if (getService() != null) {
            return getService().hasFeatureIPC(featureName, featureID);
        }
        Log.e(TAG, "hasFeature failed because service has not been created");
        return false;
    }

    public boolean enableFeature(String featureName) throws RemoteException {
        if (getService() != null) {
            return getService().enableFeature(featureName);
        }
        Log.e(TAG, "enableFeature failed because service has not been created");
        return false;
    }

    public boolean disableFeature(String featureName) throws RemoteException {
        if (getService() != null) {
            return getService().disableFeature(featureName);
        }
        Log.e(TAG, "disableFeature failed because service has not been created");
        return false;
    }

    public boolean enableFeatureMap(String featureName, int featureID) throws RemoteException {
        if (getService() != null) {
            return getService().enableFeatureMap(featureName, featureID);
        }
        Log.e(TAG, "enableFeature failed because service has not been created");
        return false;
    }

    public boolean disableFeatureMap(String featureName, int featureID) throws RemoteException {
        if (getService() != null) {
            return getService().disableFeatureMap(featureName, featureID);
        }
        Log.e(TAG, "disableFeature failed because service has not been created");
        return false;
    }

    public void notifyFeaturesUpdate(String action, String actionValue) throws RemoteException {
        if (getService() != null) {
            getService().notifyFeaturesUpdate(action, actionValue);
        } else {
            Log.e(TAG, "notifyFeaturesUpdate failed because service has not been created");
        }
    }

    public void notifyFeaturesMapUpdate(String action, String actionValue, int featureID) throws RemoteException {
        if (getService() != null) {
            getService().notifyFeaturesMapUpdate(action, actionValue, featureID);
        } else {
            Log.e(TAG, "notifyFeaturesMapUpdate failed because service has not been created");
        }
    }

    public boolean registerFeatureObserverInner(List<String> features, IOplusFeatureObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().registerFeatureObserverInner(features, observer);
        }
        Log.e(TAG, "registerFeatureObserverInner failed because service has not been created");
        return false;
    }

    public boolean unregisterFeatureObserverInner(IOplusFeatureObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().unregisterFeatureObserverInner(observer);
        }
        Log.e(TAG, "unregisterFeatureObserverInner failed because service has not been created");
        return false;
    }

    public boolean registerFeatureMapObserverInner(List<String> featureList, int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().registerFeatureMapObserverInner(featureList, featureID, observer);
        }
        Log.e(TAG, "registerFeatureObserverInner failed because service has not been created");
        return false;
    }

    public boolean unregisterFeatureMapObserverInner(int featureID, IOplusFeatureMapObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().unregisterFeatureMapObserverInner(featureID, observer);
        }
        Log.e(TAG, "unregisterFeatureObserverInner failed because service has not been created");
        return false;
    }

    public boolean registerFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().registerFeatureActionObserverInner(observer);
        }
        Log.e(TAG, "registerFeatureActionObserverInner failed because service has not been created");
        return false;
    }

    public boolean unregisterFeatureActionObserverInner(IOplusFeatureActionObserver observer) throws RemoteException {
        if (getService() != null) {
            return getService().unregisterFeatureActionObserverInner(observer);
        }
        Log.e(TAG, "unregisterFeatureActionObserverInner failed because service has not been created");
        return false;
    }

    public static Bundle appDetailsForwardToMarket(int type, Bundle bundle) {
        try {
            if (getService() != null) {
                return getService().appDetailsForwardToMarket(type, bundle);
            }
            Log.e(TAG, "appDetailsForwardToMarket failed because service has not been created");
            return null;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static boolean markResolveIntentForMarket(String token) {
        try {
            if (getService() != null) {
                return getService().markResolveIntentForMarket(token);
            }
            Log.e(TAG, "markResolveIntentForMarket failed because service has not been created");
            return false;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getAbiCheckResult(String packageName) {
        try {
            if (getService() != null) {
                return getService().getAbiCheckResult(packageName);
            }
            Log.e(TAG, "getAbiCheckResult failed because service has not been created");
            return -1;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public List<String> queryIncompatibleApplist() {
        try {
            if (getService() != null) {
                return getService().queryIncompatibleApplist();
            }
            Log.e(TAG, "queryIncompatibleApplist failed because service has not been created");
            return new ArrayList();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setMarketRecommendPause(long millseconds) {
        try {
            if (getService() != null) {
                return getService().setMarketRecommendPause(millseconds);
            }
            Log.e(TAG, "setMarketRecommendPause failed because service has not been created");
            return false;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isTranslatorWhitelistApp(String packageName) {
        try {
            if (getService() != null) {
                return getService().isTranslatorWhitelistApp(packageName);
            }
            Log.e(TAG, "isTranslatorWhitelistApp failed because service has not been created");
            return true;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setApplicationEnabledSetting(String packageName, int newState, int flags) {
        Objects.requireNonNull(this.mContext, "pls use constructor with context");
        if (packageName == null) {
            Log.d(TAG, "check packageName is null, return.");
            return;
        }
        try {
            if (getService() == null) {
                Log.e(TAG, "setApplicationEnabledSetting failed because service has not been created");
            } else {
                getService().setApplicationEnabledSetting(packageName, newState, flags, this.mContext.getUserId(), this.mContext.getOpPackageName());
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setApplicationEnabledSetting failed:" + e.getMessage());
        }
    }

    public ActivityInfo getActivityInfo(ComponentName component, long flags, int userId) {
        if (component == null) {
            Log.e(TAG, "getActivityInfo component is null, return.");
            return null;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "getActivityInfo failed:" + e.getMessage());
        }
        if (getService() != null) {
            return getService().getActivityInfo(component, flags, userId);
        }
        Log.e(TAG, "getActivityInfo failed because service has not been created");
        return null;
    }

    public void deletePackage(String packageName, final IPackageDeleteObserver observer, int flags) throws RemoteException {
        Objects.requireNonNull(this.mContext, "pls use constructor with context");
        if (packageName == null) {
            Log.e(TAG, "deletePackage package is null, return.");
            return;
        }
        IPackageDeleteObserver.Stub packageDeleteObserver = null;
        if (observer != null) {
            packageDeleteObserver = new IPackageDeleteObserver.Stub() { // from class: android.content.pm.OplusPackageManager.3
                public void packageDeleted(String packageName2, int returnCode) {
                    observer.packageDeleted(packageName2, returnCode);
                }
            };
        }
        try {
            if (getService() == null) {
                Log.e(TAG, "deletePackage failed because service has not been created");
            } else {
                getService().deletePackage(packageName, Binder.getCallingUid(), Binder.getCallingPid(), flags, this.mContext.getUserId(), packageDeleteObserver);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "deletePackage failed:" + e.getMessage());
        }
    }

    public void deletePackageAsUser(String packageName, final com.oplus.wrapper.content.pm.IPackageDeleteObserver observer, int flags, int userId) throws RemoteException {
        if (packageName == null) {
            Log.e(TAG, "deletePackageAsUser package is null, return.");
            return;
        }
        IPackageDeleteObserver.Stub packageDeleteObserver = null;
        if (observer != null) {
            packageDeleteObserver = new IPackageDeleteObserver.Stub() { // from class: android.content.pm.OplusPackageManager.4
                public void packageDeleted(String packageName2, int returnCode) {
                    observer.packageDeleted(packageName2, returnCode);
                }
            };
        }
        try {
            if (getService() == null) {
                Log.e(TAG, "deletePackageAsUser failed because service has not been created");
            } else {
                getService().deletePackageAsUser(packageName, Binder.getCallingUid(), Binder.getCallingPid(), flags, userId, packageDeleteObserver);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "deletePackageAsUser failed:" + e.getMessage());
        }
    }

    public PackageInfo getPackageInfo(String packageName, int flags) {
        if (packageName == null) {
            Log.e(TAG, "deletePackage package is null, return.");
            return null;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "getPackageInfo failed:" + e.getMessage());
        }
        if (getService() != null) {
            return getService().getPackageInfo(packageName, flags);
        }
        Log.e(TAG, "getPackageInfo failed because service has not been created");
        return null;
    }

    public PackageInfo getPackageInfoAsUser(String packageName, int flags, int userId) {
        if (packageName == null) {
            Log.e(TAG, "getPackageInfoAsUser packageName is null, return.");
            return null;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "getPackageInfoAsUser failed:" + e.getMessage());
        }
        if (getService() != null) {
            return getService().getPackageInfoAsUser(packageName, flags, userId);
        }
        Log.e(TAG, "getPackageInfoAsUser failed because service has not been created");
        return null;
    }

    public void deleteApplicationCacheFilesAsUser(String packageName, int userId, final IOplusPackageDataObserver observer) {
        if (packageName == null) {
            Log.e(TAG, "deleteApplicationCacheFilesAsUser package is null, return.");
            return;
        }
        try {
            if (getService() == null) {
                Log.e(TAG, "deleteApplicationCacheFilesAsUser failed because service has not been created");
            } else {
                IPackageDataObserver packageDataObserver = observer == null ? null : new IPackageDataObserver.Stub() { // from class: android.content.pm.OplusPackageManager.5
                    public void onRemoveCompleted(String packageName2, boolean succeeded) throws RemoteException {
                        observer.onRemoveCompleted(packageName2, succeeded);
                    }
                };
                getService().deleteApplicationCacheFilesAsUser(packageName, userId, packageDataObserver);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "deleteApplicationCacheFilesAsUser failed:" + e.getMessage());
        }
    }

    public String[] setDistractingPackageRestrictions(String[] packages, int restrictionFlags) {
        Objects.requireNonNull(this.mContext, "pls use constructor with context");
        if (packages == null) {
            Log.e(TAG, "setDistractingPackageRestrictions packages is null, return.");
            return null;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "setDistractingPackageRestrictions failed:" + e.getMessage());
        }
        if (getService() != null) {
            return getService().setDistractingPackageRestrictionsAsUser(packages, restrictionFlags, this.mContext.getUserId());
        }
        Log.e(TAG, "setDistractingPackageRestrictions failed because service has not been created");
        return null;
    }

    public void setApplicationCustomHideAsUser(List<String> packageNameList, int userId, boolean hidden, boolean isKillApp, boolean sendBroadcast, final IOplusPackageHideObserver observer) {
        try {
            if (getService() == null) {
                Log.e(TAG, "setApplicationCustomHideAsUser failed because service has not been created");
            } else {
                IOplusHideTransferObserver oplusHideTransferObserver = observer == null ? null : new IOplusHideTransferObserver.Stub() { // from class: android.content.pm.OplusPackageManager.6
                    @Override // com.oplus.content.IOplusHideTransferObserver
                    public void onHideCompleted(String packageName, boolean succeeded) throws RemoteException {
                        observer.onHideCompleted(packageName, succeeded);
                    }
                };
                getService().setApplicationOplusHideAsUser(packageNameList, userId, hidden, isKillApp, sendBroadcast, oplusHideTransferObserver);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setApplicationCustomHideAsUser failed:" + e.getMessage());
        }
    }

    public int setDataMoveFreezePackage(String packageName, boolean freeze, IBinder processMonitor) {
        try {
            if (getService() == null) {
                Log.e(TAG, "oplusTransferFreezePackage failed because service has not been created");
                return 4;
            }
            return getService().setDataMoveFreezePackage(packageName, freeze, processMonitor);
        } catch (RemoteException e) {
            Log.e(TAG, "oplusTransferFreezePackage failed:" + e.getMessage());
            return 4;
        }
    }

    public int getDataMoveFreezeState(String packageName) {
        try {
            if (getService() == null) {
                Log.e(TAG, "oplusTransferFreezeStateGet failed because service has not been created");
                return 0;
            }
            return getService().getDataMoveFreezeState(packageName);
        } catch (RemoteException e) {
            Log.e(TAG, "oplusTransferFreezeStateGet failed:" + e.getMessage());
            return 0;
        }
    }

    public boolean setSupportLibCompatibilityActive(String reason) {
        try {
            if (getService() == null) {
                return false;
            }
            boolean result = getService().setSupportLibCompatibilityActive(reason);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "setSupportLibCompatibilityActive failed:" + e.getMessage());
            return false;
        }
    }

    public List<ResolveInfo> queryIntentActivitiesAsUser(Intent intent, int flags, int userId) {
        if (intent == null) {
            Log.e(TAG, "queryIntentActivitiesAsUser intent is null, return.");
            return null;
        }
        try {
        } catch (RemoteException e) {
            Log.e(TAG, "queryIntentActivitiesAsUser failed:" + e.getMessage());
        }
        if (getService() != null) {
            return getService().queryIntentActivitiesAsUser(intent, flags, userId);
        }
        Log.e(TAG, "setDistractingPackageRestrictions failed because service has not been created");
        return null;
    }

    public List<OplusRemovableAppInfo> getBusinessAppInfos() throws RemoteException {
        if (getService() != null) {
            return getService().getBusinessAppInfos();
        }
        Log.e(TAG, "getBusinessAppInfos failed because service has not been created");
        return null;
    }

    public OplusRemovableAppInfo getBusinessAppInfo(String packageName) throws RemoteException {
        if (getService() != null) {
            return getService().getBusinessAppInfo(packageName);
        }
        Log.e(TAG, "getBusinessAppInfo failed because service has not been created");
        return null;
    }

    private static boolean getClosedSuperFirewallValue() {
        if (getService() != null) {
            try {
                return getService().isClosedSuperFirewall();
            } catch (RemoteException e) {
                Log.e(TAG, "isClosedSuperFirewall failed");
                return false;
            }
        }
        Log.e(TAG, "isClosedSuperFirewall failed because service has not been created");
        return false;
    }
}
