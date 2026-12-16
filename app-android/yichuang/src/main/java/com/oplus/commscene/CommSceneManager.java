package com.oplus.commscene;

import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.oplus.bluetooth.OplusBluetoothQoSData$$ExternalSyntheticLambda0;
import com.oplus.commscene.ICommScene;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class CommSceneManager {
    public static final String COMMSCENE_SERVICE = "commscene";
    private static final String TAG = "CommSceneManager";
    private static volatile CommSceneManager sInstance;
    private static ICommScene sService = null;

    private CommSceneManager() {
        if (sService == null) {
            try {
                sService = ICommScene.Stub.asInterface(ServiceManager.getServiceOrThrow(COMMSCENE_SERVICE));
            } catch (ServiceManager.ServiceNotFoundException e) {
                sService = null;
                Log.e(TAG, "failed to get service!");
            }
        }
    }

    public static CommSceneManager getInstance() {
        if (sInstance == null) {
            synchronized (CommSceneManager.class) {
                if (sInstance == null) {
                    sInstance = new CommSceneManager();
                }
            }
        }
        return sInstance;
    }

    public void listenSceneState(ICommSceneListener callback, Set<Integer> scenes, boolean addFlag) {
        try {
            if (!scenes.isEmpty()) {
                if (sService != null) {
                    sService.listenSceneState(callback, scenes.stream().mapToInt(new OplusBluetoothQoSData$$ExternalSyntheticLambda0()).toArray(), addFlag);
                    return;
                } else {
                    Log.e(TAG, "sService is null");
                    return;
                }
            }
            if (sService != null) {
                sService.listenSceneState(callback, null, addFlag);
            } else {
                Log.e(TAG, "sService is null");
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int inquireSceneState(int scene, int phoneId) {
        try {
            if (sService != null) {
                return sService.inquireSceneState(scene, phoneId);
            }
            Log.e(TAG, "sService is null");
            return -1;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
