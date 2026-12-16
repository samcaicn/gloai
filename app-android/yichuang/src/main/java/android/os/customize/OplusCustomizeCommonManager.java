package android.os.customize;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.customize.IOplusCustomizeCommonManagerService;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCustomizeCommonManager {
    private static final String SERVICE_NAME = "OplusCustomizeCommonManagerService";
    private static final String TAG = "OplusCustomizeCommonManager";
    private static final Object mLock = new Object();
    private static final Object mServiceLock = new Object();
    private static volatile OplusCustomizeCommonManager sInstance;
    private OplusCustomizeCacheManager mCacheManager = null;
    private Context mContext;
    private IOplusCustomizeCommonManagerService mOplusCustomizeCommonManagerService;

    private OplusCustomizeCommonManager(Context context) {
        this.mContext = context;
        getOplusCustomizeCommonManagerService();
    }

    public static final OplusCustomizeCommonManager getInstance(Context context) {
        OplusCustomizeCommonManager oplusCustomizeCommonManager;
        if (sInstance == null) {
            synchronized (mLock) {
                if (sInstance == null) {
                    sInstance = new OplusCustomizeCommonManager(context);
                }
                oplusCustomizeCommonManager = sInstance;
            }
            return oplusCustomizeCommonManager;
        }
        return sInstance;
    }

    private IOplusCustomizeCommonManagerService getOplusCustomizeCommonManagerService() {
        IOplusCustomizeCommonManagerService iOplusCustomizeCommonManagerService;
        synchronized (mServiceLock) {
            if (this.mOplusCustomizeCommonManagerService == null) {
                this.mOplusCustomizeCommonManagerService = IOplusCustomizeCommonManagerService.Stub.asInterface(OplusCustomizeManager.getInstance().getDeviceManagerServiceByName(SERVICE_NAME));
            }
            iOplusCustomizeCommonManagerService = this.mOplusCustomizeCommonManagerService;
        }
        return iOplusCustomizeCommonManagerService;
    }

    private OplusCustomizeCacheManager getCustomizeCacheManager() {
        OplusCustomizeCacheManager oplusCustomizeCacheManager;
        synchronized (mServiceLock) {
            if (this.mCacheManager == null) {
                this.mCacheManager = OplusCustomizeCacheManager.getInstance(this.mContext);
            }
            oplusCustomizeCacheManager = this.mCacheManager;
        }
        return oplusCustomizeCacheManager;
    }

    public void handleCmd(int cmd, Bundle param) {
        try {
            getOplusCustomizeCommonManagerService().handleCmd(cmd, param);
            Slog.d(TAG, "handleCmd: succeeded");
        } catch (RemoteException e) {
            Slog.e(TAG, "handleCmd fail!", e);
        } catch (Exception e2) {
            Slog.e(TAG, "handleCmd fail!", e2);
        }
    }

    public Bundle handleCmdExt(int cmd, Bundle param) {
        Bundle bundle = new Bundle();
        try {
            bundle = getOplusCustomizeCommonManagerService().handleCmdExt(cmd, param);
            Slog.d(TAG, "handleCmdExt: succeeded");
            return bundle;
        } catch (RemoteException e) {
            Slog.e(TAG, "handleCmdExt fail!", e);
            return bundle;
        } catch (Exception e2) {
            Slog.e(TAG, "handleCmdExt fail!", e2);
            return bundle;
        }
    }

    public Bundle getPolicy(int cmd, Bundle param) {
        Bundle bundle = new Bundle();
        try {
            Bundle bundle2 = getCustomizeCacheManager().queryCache(cmd, param);
            return bundle2;
        } catch (Exception e) {
            Slog.e(TAG, "getPolicy fail!", e);
            return bundle;
        }
    }
}
