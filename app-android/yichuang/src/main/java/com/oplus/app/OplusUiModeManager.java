package com.oplus.app;

import android.app.IOplusUiModeManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.util.Singleton;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusUiModeManager {
    private static final String TAG = "OplusUiModeManager";
    private final Singleton<IOplusUiModeManager> INSTANCE;

    private IOplusUiModeManager getService() {
        return (IOplusUiModeManager) this.INSTANCE.get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusUiModeManager INSTANCE = new OplusUiModeManager();

        private LazyHolder() {
        }
    }

    private OplusUiModeManager() {
        this.INSTANCE = new Singleton<IOplusUiModeManager>() { // from class: com.oplus.app.OplusUiModeManager.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: create, reason: merged with bridge method [inline-methods] */
            public IOplusUiModeManager m742create() {
                try {
                    IBinder b = ServiceManager.getService("uimode");
                    IOplusUiModeManager uiModeManager = IOplusUiModeManager.Stub.asInterface(b);
                    IOplusUiModeManager oplusUiModeManager = IOplusUiModeManager.Stub.asInterface(uiModeManager.asBinder().getExtension());
                    return oplusUiModeManager;
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        };
    }

    public static OplusUiModeManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void setNightMode(int mode) {
        if (getService() == null) {
            Log.e(TAG, "service not found ");
            return;
        }
        try {
            getService().setNightMode(mode);
        } catch (RemoteException e) {
            Log.e(TAG, "setNightMode failed ");
        }
    }

    public boolean setNightModeActivated(boolean active) {
        if (getService() == null) {
            Log.e(TAG, "service not found ");
            return false;
        }
        try {
            return getService().setNightModeActivated(active);
        } catch (RemoteException e) {
            Log.e(TAG, "setNightMode failed ");
            return false;
        }
    }
}
