package com.oplus.os;

import android.os.Binder;
import android.os.IBinder;
import android.os.IOplusVibratorManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Singleton;
import android.util.Slog;
import com.oplus.os.IOplusOnVibratorStateChangedListener;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusVibratorManager {
    private static final Singleton<IOplusVibratorManager> INSTANCE = new Singleton<IOplusVibratorManager>() { // from class: com.oplus.os.OplusVibratorManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusVibratorManager m1061create() {
            try {
                IBinder b = ServiceManager.getService("vibrator_manager");
                return IOplusVibratorManager.Stub.asInterface(b.getExtension());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };
    private static final String TAG = "OplusVibratorManager";
    private final Map<OnVibratorStateChangedListener, OplusVibratorStateChangedListener> mListenerCache;
    private final Binder mToken;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnVibratorStateChangedListener {
        void onVibratorStateChanged(boolean z);
    }

    private OplusVibratorManager() {
        this.mToken = new Binder();
        this.mListenerCache = new ConcurrentHashMap(0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusVibratorManager INSTANCE = new OplusVibratorManager();

        private LazyHolder() {
        }
    }

    public static OplusVibratorManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    private static IOplusVibratorManager getService() {
        return (IOplusVibratorManager) INSTANCE.get();
    }

    public void addVibratorStateListener(OnVibratorStateChangedListener listener) {
        Objects.requireNonNull(listener, "listener can not be null");
        IOplusVibratorManager service = getService();
        if (service == null) {
            Slog.d(TAG, "addVibratorStateListener IOplusVibratorManager is null");
            return;
        }
        OplusVibratorStateChangedListener vibratorStateChangedListener = this.mListenerCache.get(listener);
        if (vibratorStateChangedListener == null) {
            vibratorStateChangedListener = new OplusVibratorStateChangedListener(listener);
            this.mListenerCache.put(listener, vibratorStateChangedListener);
        }
        try {
            service.addVibratorStateListener(vibratorStateChangedListener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeVibratorStateListener(OnVibratorStateChangedListener listener) {
        if (listener == null) {
            Slog.d(TAG, "removeVibratorStateListener: listener can't null");
            return;
        }
        IOplusVibratorManager service = getService();
        if (service == null) {
            Slog.d(TAG, "removeVibratorStateListener can't get service");
            return;
        }
        OplusVibratorStateChangedListener vibratorStateChangedListener = this.mListenerCache.get(listener);
        if (vibratorStateChangedListener == null) {
            Slog.d(TAG, "removeVibratorStateListener listener is null");
            return;
        }
        try {
            service.removeVibratorStateListener(vibratorStateChangedListener);
            this.mListenerCache.remove(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isVibrating() {
        IOplusVibratorManager service = getService();
        if (service == null) {
            Slog.d(TAG, "isVibrating: can't get service");
            return false;
        }
        try {
            return service.isVibrating();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class OplusVibratorStateChangedListener extends IOplusOnVibratorStateChangedListener.Stub {
        private final OnVibratorStateChangedListener mVibratorStateChangedListener;

        private OplusVibratorStateChangedListener(OnVibratorStateChangedListener listener) {
            this.mVibratorStateChangedListener = listener;
        }

        @Override // com.oplus.os.IOplusOnVibratorStateChangedListener
        public void onVibratorStateChanged(boolean isVibrating) throws RemoteException {
            this.mVibratorStateChangedListener.onVibratorStateChanged(isVibrating);
        }
    }

    public boolean blockVibration(String opPkg, boolean block) {
        IOplusVibratorManager service = getService();
        if (service == null) {
            Slog.d(TAG, "blockVibrationForApplication: can't get service");
            return false;
        }
        try {
            return service.blockVibration(opPkg, block, this.mToken);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
