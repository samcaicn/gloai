package com.oplus.globalgesture;

import android.app.OplusActivityTaskManager;
import android.content.Context;
import android.graphics.Point;
import android.os.ILongPressScreenshotCallback;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.MotionEvent;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusGestureScreenShotManager {
    private static final String TAG = "OplusGestureScreenShotManager";
    private static volatile OplusGestureScreenShotManager sInstance;
    private final Map<OnScreenshotEventObserver, ILongPressScreenshotCallback> mScreenshotObservers = new ArrayMap();
    private OplusActivityTaskManager mOAms = OplusActivityTaskManager.getInstance();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnScreenshotEventObserver {
        void deliverPointers(MotionEvent motionEvent);
    }

    private OplusGestureScreenShotManager() {
    }

    public static OplusGestureScreenShotManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusGestureScreenShotManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusGestureScreenShotManager();
                }
            }
        }
        return sInstance;
    }

    public void setRegionScreenshot(boolean following) {
        try {
            if (this.mOAms != null) {
                this.mOAms.setRegionScreenshot(following);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "registerRegionScreenshot RemoteException, err: " + e);
        }
    }

    public boolean releaseScreenshotRegion() {
        try {
            if (this.mOAms != null) {
                return this.mOAms.releaseScreenshotRegion();
            }
            return false;
        } catch (RemoteException e) {
            Log.e(TAG, "registerRegionScreenshot RemoteException, err: " + e);
            return false;
        }
    }

    public List<Point> getLastEvent() {
        try {
            if (this.mOAms != null) {
                return this.mOAms.getLastEvent();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "registerRegionScreenshot RemoteException, err: " + e);
            return null;
        }
    }

    public boolean registerRegionScreenshot(Context context, OnScreenshotEventObserver observer) {
        if (observer == null || context == null) {
            Log.e(TAG, "context is null or observer is null, registerRegionScreenshot failed.");
            return false;
        }
        Log.i(TAG, "start registerRegionScreenshot, pkg: " + context.getPackageName());
        synchronized (this.mScreenshotObservers) {
            if (this.mScreenshotObservers.get(observer) != null) {
                Log.e(TAG, "already registered before");
                return false;
            }
            OnScreenshotEventDelegate delegate = new OnScreenshotEventDelegate(observer);
            try {
            } catch (RemoteException e) {
                Log.e(TAG, "registerRegionScreenshot RemoteException, err: " + e);
            }
            if (this.mOAms == null) {
                return false;
            }
            String observerFingerPrint = observer.hashCode() + context.getPackageName();
            boolean result = this.mOAms.registerRegionScreenshot(observerFingerPrint, delegate);
            if (result) {
                this.mScreenshotObservers.put(observer, delegate);
            }
            return result;
        }
    }

    public boolean unRegisterRegionScreenshot(Context context, OnScreenshotEventObserver observer) {
        if (observer == null || context == null) {
            Log.e(TAG, "context is null or observer is null, unregisterKeyEventObserver failed.");
            return false;
        }
        Log.i(TAG, "start unRegisterRegionScreenshot, pkg: " + context.getPackageName());
        synchronized (this.mScreenshotObservers) {
            ILongPressScreenshotCallback delegate = this.mScreenshotObservers.get(observer);
            if (delegate != null) {
                try {
                    if (this.mOAms != null) {
                        this.mScreenshotObservers.remove(observer);
                        String observerFingerPrint = observer.hashCode() + context.getPackageName();
                        return this.mOAms.unRegisterRegionScreenshot(observerFingerPrint, false);
                    }
                } catch (RemoteException e) {
                    Log.e(TAG, "unregisterKeyEventObserver RemoteException, err: " + e);
                }
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class OnScreenshotEventDelegate extends ILongPressScreenshotCallback.Stub {
        private final OnScreenshotEventObserver mObserver;

        public OnScreenshotEventDelegate(OnScreenshotEventObserver callback) {
            this.mObserver = callback;
        }

        @Override // android.os.ILongPressScreenshotCallback
        public void deliverPointers(MotionEvent event) {
            if (this.mObserver != null) {
                this.mObserver.deliverPointers(event);
            }
        }
    }
}
