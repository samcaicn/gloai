package com.oplus.multiapp;

import android.os.IBinder;
import android.os.IUserManager;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.oplus.Telephony;
import android.text.TextUtils;
import android.util.Log;
import android.util.Singleton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusMultiAppImpl implements IOplusMultiApp {
    private static final List<String> FILTER_PROFILE_PACKAGE = new ArrayList();
    private static final String TAG = "MultiApp-Impl";
    private static final Singleton<IUserManager> iUserManagerSingleton;
    private OplusMultiAppManager mOplusMultiAppManager;

    static {
        FILTER_PROFILE_PACKAGE.add("com.android.settings");
        FILTER_PROFILE_PACKAGE.add("com.android.managedprovisioning");
        iUserManagerSingleton = new Singleton<IUserManager>() { // from class: com.oplus.multiapp.OplusMultiAppImpl.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: create, reason: merged with bridge method [inline-methods] */
            public IUserManager m954create() {
                IBinder b = ServiceManager.getService(Telephony.Carriers.USER);
                return IUserManager.Stub.asInterface(b);
            }
        };
    }

    private static IUserManager getUserManagerService() {
        return (IUserManager) iUserManagerSingleton.get();
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public List<String> getMultiAppList(int type) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.getMultiAppList(type);
        } catch (Exception e) {
            Log.e(TAG, "getMultiAppList failed", e);
            return new ArrayList();
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int setMultiAppConfig(OplusMultiAppConfig config) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.setMultiAppConfigInner(config);
        } catch (Exception e) {
            Log.e(TAG, "setMultiAppConfig failed", e);
            return -1;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public OplusMultiAppConfig getMultiAppConfig() {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.getMultiAppConfig();
        } catch (Exception e) {
            Log.e(TAG, "setMultiAppConfig failed", e);
            return null;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public String getMultiAppAlias(String pkgName) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.getMultiAppAlias(pkgName);
        } catch (Exception e) {
            Log.e(TAG, "getMultiAppAlias failed", e);
            return null;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int setMultiAppAlias(String pkgName, String alias) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.setMultiAppAliasInner(pkgName, alias);
        } catch (Exception e) {
            Log.e(TAG, "setMultiAppAlias failed", e);
            return -1;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int getMultiAppAccessMode(String pkgName) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.getMultiAppAccessMode(pkgName);
        } catch (Exception e) {
            Log.e(TAG, "getMultiAppAccessMode failed", e);
            return 0;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int setMultiAppAccessMode(String pkgName, int accessMode) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.setMultiAppAccessModeInner(pkgName, accessMode);
        } catch (Exception e) {
            Log.e(TAG, "setMultiAppAccessMode failed", e);
            return -1;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public Map<String, Integer> getMultiAppAllAccessMode() {
        Map<String, Integer> resMap = new HashMap<>();
        getOplusMultiAppManagerIfNeed();
        try {
            Map<String, Integer> resMap2 = this.mOplusMultiAppManager.getMultiAppAllAccessMode();
            return resMap2;
        } catch (Exception e) {
            Log.e(TAG, "getMultiAppAllAccessMode failed", e);
            return resMap;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isMultiApp(int userId, String pkgName) {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.isMultiApp(userId, pkgName);
        } catch (Exception e) {
            Log.e(TAG, "isMultiApp failed", e);
            return false;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int setMultiAppPackageStatus(String pkgName, int status) {
        getOplusMultiAppManagerIfNeed();
        if (TextUtils.isEmpty(pkgName)) {
            Log.e(TAG, "setMultiAppPackageStatus pkgName is null");
            return -1;
        }
        try {
            return this.mOplusMultiAppManager.setMultiAppStatus(pkgName, status);
        } catch (Exception e) {
            Log.e(TAG, "setMultiAppStatus failed", e);
            return -1;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public int getMaxCreateNum() {
        getOplusMultiAppManagerIfNeed();
        try {
            return this.mOplusMultiAppManager.getMaxCreateNum();
        } catch (Exception e) {
            Log.e(TAG, "getMaxCreateNum failed", e);
            return 0;
        }
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isMultiAppSupport() {
        getOplusMultiAppManagerIfNeed();
        return this.mOplusMultiAppManager.isMultiAppSupport();
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isMultiAppUserHandle(UserHandle userHandle) {
        getOplusMultiAppManagerIfNeed();
        if (userHandle != null) {
            return userHandle.getIdentifier() == 999;
        }
        Log.e(TAG, "isMultiAppUserHandle userHandle is null error!");
        return false;
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public UserHandle getMultiAppUserHandle() {
        if (!isMultiAppSupport()) {
            return null;
        }
        IUserManager userManager = getUserManagerService();
        if (userManager == null) {
            Log.e(TAG, "getMultiAppUserHandle userManager is null");
            return null;
        }
        try {
            int[] userIds = userManager.getProfileIds(0, true);
            for (int id : userIds) {
                if (999 == id) {
                    return new UserHandle(id);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "getMultiAppUserHandle", e);
        }
        Log.v(TAG, "getMultiAppUserHandle return null");
        return null;
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isMultiAppUserId(int userId) {
        return isMultiAppSupport() && 999 == userId;
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isCrossUserAuthority(String authority, int userId) {
        if (!isMultiAppSupport() || !isMultiAppUserId(userId)) {
            return false;
        }
        List<String> crossAuthorityList = getMultiAppList(4);
        if (crossAuthorityList == null || !crossAuthorityList.contains(authority)) {
            Log.d(TAG, "multi app ->  isCrossUserAuthority not allow for " + authority);
            return false;
        }
        Log.d(TAG, "multi app ->  isCrossUserAuthority allow for " + authority);
        return true;
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public boolean isProfileFilterPackage(String pkgName) {
        if (!isMultiAppSupport()) {
            return false;
        }
        return FILTER_PROFILE_PACKAGE.contains(pkgName);
    }

    @Override // com.oplus.multiapp.IOplusMultiApp
    public void scanFileIfNeed(int userId, String path) {
        getOplusMultiAppManagerIfNeed();
        this.mOplusMultiAppManager.scanFileIfNeed(userId, path);
    }

    private void getOplusMultiAppManagerIfNeed() {
        if (this.mOplusMultiAppManager == null) {
            this.mOplusMultiAppManager = OplusMultiAppManager.getInstance();
        }
    }
}
