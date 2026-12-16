package com.oplus.multiapp;

import android.content.res.OplusThemeResources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.oplus.Telephony;
import android.text.TextUtils;
import android.util.Log;
import android.util.Singleton;
import com.oplus.multiuser.IOplusMultiUserManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusMultiAppManager extends BaseOplusMultiAppManager {
    public static final String ACTION_MULTI_APP_ALIAS_CHANGED = "oplus.intent.action.MULTI_APP_RENAME";
    public static final String ACTION_MULTI_APP_CONFIG_CHANGED = "oplus.intent.action.MULTI_APP_CONFIG_CHANGED";
    public static final String ACTION_MULTI_APP_HIDE_ALERT_DIALOG = "oplus.intent.action.MULTI_APP_HIDE_ALERT_DIALOG";
    public static final String ACTION_MULTI_APP_PACKAGE_ADDED = "oplus.intent.action.MULTI_APP_PACKAGE_ADDED";
    public static final String ACTION_MULTI_APP_PACKAGE_REMOVED = "oplus.intent.action.MULTI_APP_PACKAGE_REMOVED";
    public static final String ACTION_REMOVE_MULTIAPP_COMPLETED = "oplus.intent.action.REMOVE_MULTIAPP_COMPLETED";
    public static final int CHECK_MULTI_APP_USER = 2;
    public static final int DEFAULT_ACCESS = 0;
    public static final String EXTRA_ALIAS = "name";
    public static final String EXTRA_PACKAGE_NAME = "pkg";
    public static final String EXTRA_STATUS = "extra_status";
    public static final int LIST_OTHER_MULTI_APP = 2;
    public static final int LIST_RECOMMEND_MULTI_APP = 1;
    public static final int LIST_TYPE_ACROSS_AUTHORITY = 4;
    public static final int LIST_TYPE_ALLOWED = 1;
    public static final int LIST_TYPE_CREATED = 0;
    public static final int LIST_TYPE_INSTALLED = 3;
    public static final int LIST_TYPE_RELATED = 2;
    public static final int MAIN_APP_ACCESS = 1;
    public static final int MULTI_APP_STATUS_ADD = 1;
    public static final int MULTI_APP_STATUS_REMOVE = -1;
    public static final int REMOVE_MULTI_APP_USER = 3;
    public static final int RESTORE_MULTI_APP_USER = 4;
    public static final int RESULT_CHECK_ERROR_NO_RUNNING = -4;
    public static final int RESULT_CHECK_ERROR_REMOVE_MULTI_APP_USER = -7;
    public static final int RESULT_CHECK_ERROR_RUNNING_LOCKED = -5;
    public static final int RESULT_CHECK_ERROR_VOLD_CORRUPT = -6;
    public static final int RESULT_CHECK_NO_ERROR = 0;
    public static final int RESULT_ERROR_NOT_ALLOW_ADD = -4;
    public static final int RESULT_ERROR_NOT_SUPPORT = -2;
    public static final int RESULT_ERROR_NO_SPACE = -3;
    public static final int RESULT_FAILED = -1;
    public static final int RESULT_RESTORE_ERROR_NEED_RESET = -8;
    public static final int RESULT_SUCCESS = 1;
    public static final int USER_ID_MULTI_APP = 999;
    public static final String VOLUME_MAIN = "ace-0";
    public static final String VOLUME_MAIN_PATH = "/storage/ace-0";
    public static final String VOLUME_MULTI_APP = "ace-999";
    public static final String VOLUME_MULTI_APP_PATH = "/storage/ace-999";
    private Boolean mIsSupportCache;
    public static final List<String> KEEP_CROSS_VOLUME_PKG = Arrays.asList("com.google.android.providers.media.module", OplusThemeResources.FRAMEWORK_PACKAGE);
    private static final Singleton<OplusMultiAppManager> sOplusMultiAppManagerSingleton = new Singleton<OplusMultiAppManager>() { // from class: com.oplus.multiapp.OplusMultiAppManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public OplusMultiAppManager m955create() {
            return new OplusMultiAppManager();
        }
    };
    private static final Singleton<IOplusMultiUserManager> INSTANCE = new Singleton<IOplusMultiUserManager>() { // from class: com.oplus.multiapp.OplusMultiAppManager.2
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusMultiUserManager m956create() {
            try {
                IBinder oplusMultiUserBinder = ServiceManager.getService(Telephony.Carriers.USER).getExtension();
                return IOplusMultiUserManager.Stub.asInterface(oplusMultiUserBinder);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };

    private OplusMultiAppManager() {
        this.mIsSupportCache = null;
    }

    public static OplusMultiAppManager getInstance() {
        return (OplusMultiAppManager) sOplusMultiAppManagerSingleton.get();
    }

    private static IOplusMultiUserManager getService() {
        return (IOplusMultiUserManager) INSTANCE.get();
    }

    public boolean isMultiAppSupport() {
        if (getService() != null) {
            try {
                if (this.mIsSupportCache == null) {
                    this.mIsSupportCache = Boolean.valueOf(getService().getIsSupportMultiApp());
                }
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "isMultiAppSupport failed");
            }
        } else {
            this.mIsSupportCache = false;
            Log.e(BaseOplusMultiAppManager.TAG, "getIsSupportMultiApp failed because service has not been created");
        }
        return this.mIsSupportCache.booleanValue();
    }

    public int getMaxCreateNum() {
        if (getService() != null) {
            try {
                return getService().getMultiAppMaxCreateNum();
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMaxCreateNum failed");
                return 0;
            }
        }
        Log.e(BaseOplusMultiAppManager.TAG, "getMaxCreateNum failed because service has not been created");
        return 0;
    }

    public int setMultiAppStatus(String pkgName, int status) {
        if (!isMultiAppSupport()) {
            return -2;
        }
        if (TextUtils.isEmpty(pkgName)) {
            Log.e(BaseOplusMultiAppManager.TAG, "Can not setMultiAppStatus because pkgName is null");
            return -1;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppStatus(pkgName, status);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppStatus failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppStatus failed because service has not been created");
        }
        return -1;
    }

    public List<String> getMultiAppList(int type) {
        if (!isMultiAppSupport()) {
            return Collections.emptyList();
        }
        if (getService() != null) {
            try {
                return getService().getMultiAppList(type);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppList failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppList failed because service has not been created");
        }
        return Collections.emptyList();
    }

    public OplusMultiAppConfig getMultiAppConfig() {
        if (!isMultiAppSupport()) {
            return null;
        }
        if (getService() != null) {
            try {
                return getService().getMultiAppConfig();
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppConfig failed", e);
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppConfig failed because service has not been created");
        }
        return null;
    }

    public boolean setMultiAppConfig(OplusMultiAppConfig config) {
        if (!isMultiAppSupport()) {
            return false;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppConfig(config) >= 0;
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppConfig failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppConfig failed because service has not been created");
        }
        return false;
    }

    public int setMultiAppConfigInner(OplusMultiAppConfig config) {
        if (!isMultiAppSupport()) {
            return -1;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppConfig(config);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppConfig failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppConfig failed because service has not been created");
        }
        return -1;
    }

    public String getMultiAppAlias(String pkgName) {
        if (!isMultiAppSupport()) {
            return null;
        }
        if (getService() != null) {
            try {
                return getService().getMultiAppAlias(pkgName);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAlias failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAlias failed because service has not been created");
        }
        return null;
    }

    public boolean setMultiAppAlias(String pkgName, String alias) {
        if (!isMultiAppSupport()) {
            return false;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppAlias(pkgName, alias) >= 0;
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAlias failed", e);
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAlias failed because service has not been created");
        }
        return false;
    }

    public int setMultiAppAliasInner(String pkgName, String alias) {
        if (!isMultiAppSupport()) {
            return -1;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppAlias(pkgName, alias);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAlias failed", e);
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAlias failed because service has not been created");
        }
        return -1;
    }

    public Map<String, Integer> getMultiAppAllAccessMode() {
        Map<String, Integer> resMap = new HashMap<>();
        if (!isMultiAppSupport()) {
            return resMap;
        }
        if (getService() != null) {
            try {
                Bundle outBundle = new Bundle();
                getService().getMultiAppAllAccessMode(outBundle);
                List<String> packageList = outBundle.getStringArrayList("key");
                List<Integer> accessModeList = outBundle.getIntegerArrayList("value");
                if (accessModeList != null && packageList != null && accessModeList.size() != packageList.size()) {
                    for (int i = 0; i < packageList.size(); i++) {
                        resMap.put(packageList.get(i), accessModeList.get(i));
                    }
                }
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAllAccessMode failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAllAccessMode failed because service has not been created");
        }
        return resMap;
    }

    public int getMultiAppAccessMode(String pkgName) {
        if (!isMultiAppSupport()) {
            return 0;
        }
        if (getService() != null) {
            try {
                return getService().getMultiAppAccessMode(pkgName);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAccessMode failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppAccessMode failed because service has not been created");
        }
        return 0;
    }

    public boolean setMultiAppAccessMode(String pkgName, int accessMode) {
        if (!isMultiAppSupport()) {
            return false;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppAccessMode(pkgName, accessMode) >= 0;
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAccessMode failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAccessMode failed because service has not been created");
        }
        return false;
    }

    public int setMultiAppAccessModeInner(String pkgName, int accessMode) {
        if (!isMultiAppSupport()) {
            return -1;
        }
        if (getService() != null) {
            try {
                return getService().setMultiAppAccessMode(pkgName, accessMode);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAccessMode failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "setMultiAppAccessMode failed because service has not been created");
        }
        return -1;
    }

    public boolean isMultiApp(int userId, String pkgName) {
        if (!isMultiAppSupport()) {
            return false;
        }
        if (getService() != null) {
            try {
                return getService().isMultiApp(userId, pkgName);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "isMultiApp failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "isMultiApp failed because service has not been created");
        }
        return false;
    }

    public boolean isMultiAppUserHandle(UserHandle userHandle) {
        return this.oplusMultiApp.isMultiAppUserHandle(userHandle);
    }

    public UserHandle getMultiAppUserHandle() {
        return this.oplusMultiApp.getMultiAppUserHandle();
    }

    @Override // com.oplus.multiapp.BaseOplusMultiAppManager
    public void scanFileIfNeed(int userId, String path) {
        if (!isMultiAppSupport()) {
            return;
        }
        if (getService() != null) {
            try {
                getService().scanFileIfNeed(userId, path);
                return;
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "scanFileIfNeed failed");
                return;
            }
        }
        Log.e(BaseOplusMultiAppManager.TAG, "scanFileIfNeed failed because service has not been created");
    }

    public List<MultiAppInfo> getMultiAppInfos(int type) {
        if (getService() != null) {
            try {
                return getService().getMultiAppInfos(type);
            } catch (RemoteException e) {
                Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppInfos failed");
            }
        } else {
            Log.e(BaseOplusMultiAppManager.TAG, "getMultiAppInfos failed because service has not been created");
        }
        return Collections.emptyList();
    }
}
