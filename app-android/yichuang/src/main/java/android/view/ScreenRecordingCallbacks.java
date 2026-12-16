package android.view;

import android.os.Binder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.window.IScreenRecordingCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class ScreenRecordingCallbacks {
    private static ScreenRecordingCallbacks sInstance;
    private static final Object sLock = new Object();
    private IScreenRecordingCallback mCallbackNotifier;
    private final ArrayMap<Consumer<Integer>, Executor> mCallbacks = new ArrayMap<>();
    private int mState = 0;

    private ScreenRecordingCallbacks() {
    }

    private static IWindowManager getWindowManagerService() {
        return (IWindowManager) Objects.requireNonNull(WindowManagerGlobal.getWindowManagerService());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ScreenRecordingCallbacks getInstance() {
        ScreenRecordingCallbacks screenRecordingCallbacks;
        synchronized (sLock) {
            if (sInstance == null) {
                sInstance = new ScreenRecordingCallbacks();
            }
            screenRecordingCallbacks = sInstance;
        }
        return screenRecordingCallbacks;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int addCallback(Executor executor, Consumer<Integer> callback) {
        int i;
        int i2;
        synchronized (sLock) {
            if (this.mCallbackNotifier == null) {
                this.mCallbackNotifier = new IScreenRecordingCallback.Stub() { // from class: android.view.ScreenRecordingCallbacks.1
                    @Override // android.window.IScreenRecordingCallback
                    public void onScreenRecordingStateChanged(boolean visibleInScreenRecording) {
                        int state;
                        if (visibleInScreenRecording) {
                            state = 1;
                        } else {
                            state = 0;
                        }
                        ScreenRecordingCallbacks.this.notifyCallbacks(state);
                    }
                };
                try {
                    boolean visibleInScreenRecording = getWindowManagerService().registerScreenRecordingCallback(this.mCallbackNotifier);
                    if (visibleInScreenRecording) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    this.mState = i2;
                } catch (RemoteException e) {
                    e.rethrowFromSystemServer();
                }
            }
            this.mCallbacks.put(callback, executor);
            i = this.mState;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeCallback(Consumer<Integer> callback) {
        synchronized (sLock) {
            this.mCallbacks.remove(callback);
            if (this.mCallbacks.isEmpty()) {
                try {
                    getWindowManagerService().unregisterScreenRecordingCallback(this.mCallbackNotifier);
                } catch (RemoteException e) {
                    e.rethrowFromSystemServer();
                }
                this.mCallbackNotifier = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCallbacks(final int state) {
        synchronized (sLock) {
            this.mState = state;
            if (this.mCallbacks.isEmpty()) {
                return;
            }
            List<Runnable> callbacks = new ArrayList<>();
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                final Consumer<Integer> callback = this.mCallbacks.keyAt(i);
                final Executor executor = this.mCallbacks.valueAt(i);
                callbacks.add(new Runnable() { // from class: android.view.ScreenRecordingCallbacks$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        executor.execute(new Runnable() { // from class: android.view.ScreenRecordingCallbacks$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                r1.accept(Integer.valueOf(r2));
                            }
                        });
                    }
                });
            }
            long token = Binder.clearCallingIdentity();
            for (int i2 = 0; i2 < callbacks.size(); i2++) {
                try {
                    callbacks.get(i2).run();
                } finally {
                    Binder.restoreCallingIdentity(token);
                }
            }
        }
    }
}
