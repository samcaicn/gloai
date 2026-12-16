package com.oplus.media;

import android.media.IOplusAudioManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Singleton;
import android.util.Slog;
import com.oplus.util.OplusResolverIntentUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAudioManager {
    private static final Singleton<IOplusAudioManager> INSTANCE = new Singleton<IOplusAudioManager>() { // from class: com.oplus.media.OplusAudioManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusAudioManager m939create() {
            try {
                IBinder b = ServiceManager.getService(OplusResolverIntentUtil.DEFAULT_APP_AUDIO);
                return IOplusAudioManager.Stub.asInterface(b.getExtension());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };
    private static final String TAG = "OplusAudioManager";

    private OplusAudioManager() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class InstanceHolder {
        private static final OplusAudioManager INSTANCE = new OplusAudioManager();

        private InstanceHolder() {
        }
    }

    public static OplusAudioManager getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private static IOplusAudioManager getService() {
        return (IOplusAudioManager) INSTANCE.get();
    }

    public void setRingerModeInternal(int ringerMode) {
        if (getService() != null) {
            try {
                getService().setRingerModeInternal(ringerMode);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setRingerModeInternal failed because service has not been created");
    }
}
