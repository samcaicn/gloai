package com.oplus.wrapper.app;

import android.app.ActivityManager;
import android.app.IUidObserver;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityManagerWrapper {
    public static final int PROCESS_STATE_UNKNOWN = -1;
    private static final String TAG = "AMWrapper";
    public static final int UID_OBSERVER_ACTIVE = 8;
    public static final int UID_OBSERVER_GONE = 2;
    private android.app.ActivityManager mActivityManager;
    private android.app.TaskStackListener mListener = null;
    private ActivityManager.OnUidImportanceListener mUidImportanceListener = null;
    private final IUidObserver mUidObserver = new IUidObserver.Stub() { // from class: com.oplus.wrapper.app.ActivityManagerWrapper.3
        public void onUidGone(int uid, boolean b) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidGone(uid, b);
            }
        }

        public void onUidActive(int uid) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidActive(uid);
            }
        }

        public void onUidIdle(int i, boolean b) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidIdle(i, b);
            }
        }

        public void onUidStateChanged(int i, int i1, long l, int i2) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidStateChanged(i, i1, l, i2);
            }
        }

        public void onUidProcAdjChanged(int var1, int var2) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidProcAdjChanged(var1, var2);
            }
        }

        public void onUidCachedChanged(int i, boolean b) throws RemoteException {
            if (ActivityManagerWrapper.this.mUidObserverWrapper != null) {
                ActivityManagerWrapper.this.mUidObserverWrapper.onUidCachedChanged(i, b);
            }
        }
    };
    private IUidObserverWrapper mUidObserverWrapper;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnUidImportanceListener {
        void onUidImportance(int i, int i2);
    }

    public ActivityManagerWrapper(android.app.ActivityManager manager) {
        this.mActivityManager = null;
        this.mActivityManager = manager;
    }

    public void registerTaskStackListener(final TaskStackListener wrapper) throws RemoteException {
        this.mListener = new android.app.TaskStackListener() { // from class: com.oplus.wrapper.app.ActivityManagerWrapper.1
            public void onTaskStackChanged() {
                if (wrapper != null) {
                    wrapper.onTaskStackChanged();
                }
            }
        };
        android.app.ActivityManager.getService().registerTaskStackListener(this.mListener);
    }

    public void unregisterTaskStackListener() throws RemoteException {
        if (this.mListener != null) {
            android.app.ActivityManager.getService().unregisterTaskStackListener(this.mListener);
        }
    }

    public void addOnUidImportanceListener(final OnUidImportanceListener wrapper, int importanceCutpoint) {
        if (this.mActivityManager != null) {
            this.mUidImportanceListener = new ActivityManager.OnUidImportanceListener() { // from class: com.oplus.wrapper.app.ActivityManagerWrapper.2
                public void onUidImportance(int uid, int importance) {
                    wrapper.onUidImportance(uid, importance);
                }
            };
            this.mActivityManager.addOnUidImportanceListener(this.mUidImportanceListener, importanceCutpoint);
        }
    }

    public void removeOnUidImportanceListener() {
        if (this.mActivityManager != null && this.mUidImportanceListener != null) {
            this.mActivityManager.removeOnUidImportanceListener(this.mUidImportanceListener);
        }
    }

    public void registerUidObserver(IUidObserverWrapper observer, int which, int cutpoint, String callingPackage) {
        try {
            android.app.ActivityManager.getService().registerUidObserver(this.mUidObserver, which, cutpoint, (String) null);
            this.mUidObserverWrapper = observer;
        } catch (Exception e) {
            Log.e(TAG, "registerUidObserver fail");
        }
    }

    public void unregisterUidObserver(IUidObserverWrapper observer) {
        try {
            android.app.ActivityManager.getService().unregisterUidObserver(this.mUidObserver);
            this.mUidObserverWrapper = null;
        } catch (Exception e) {
            Log.e(TAG, "unregisterUidObserver fail");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface TaskStackListener {
        default void onTaskStackChanged() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface IUidObserverWrapper {
        default void onUidGone(int uid, boolean disabled) {
        }

        default void onUidActive(int uid) {
        }

        default void onUidIdle(int uid, boolean disabled) {
        }

        default void onUidStateChanged(int uid, int procState, long procStateSeq, int capability) {
        }

        default void onUidProcAdjChanged(int uid, int adj) {
        }

        default void onUidCachedChanged(int uid, boolean cached) {
        }
    }
}
