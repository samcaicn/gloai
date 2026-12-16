package android.net;

import android.annotation.SystemApi;
import android.net.SocketKeepalive;
import android.net.connectivity.android.net.ISocketKeepaliveCallback;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class SocketKeepalive implements AutoCloseable {
    public static final int BINDER_DIED = -10;
    public static final int DATA_RECEIVED = -2;
    public static final int ERROR_HARDWARE_ERROR = -31;
    public static final int ERROR_INSUFFICIENT_RESOURCES = -32;
    public static final int ERROR_INVALID_INTERVAL = -24;
    public static final int ERROR_INVALID_IP_ADDRESS = -21;
    public static final int ERROR_INVALID_LENGTH = -23;
    public static final int ERROR_INVALID_NETWORK = -20;
    public static final int ERROR_INVALID_PORT = -22;
    public static final int ERROR_INVALID_SOCKET = -25;

    @SystemApi
    public static final int ERROR_NO_SUCH_SLOT = -33;
    public static final int ERROR_SOCKET_NOT_IDLE = -26;
    public static final int ERROR_STOP_REASON_UNINITIALIZED = -27;
    public static final int ERROR_UNSUPPORTED = -30;

    @SystemApi
    public static final int FLAG_AUTOMATIC_ON_OFF = 1;
    public static final int MAX_INTERVAL_SEC = 3600;
    public static final int MIN_INTERVAL_SEC = 10;
    public static final int NO_KEEPALIVE = -1;

    @SystemApi
    public static final int SUCCESS = 0;
    public static final int SUCCESS_PAUSED = 1;
    protected static final String TAG = "SocketKeepalive";
    protected final ISocketKeepaliveCallback mCallback;
    protected final Executor mExecutor;
    protected final Network mNetwork;
    protected final ParcelFileDescriptor mPfd;
    protected final IConnectivityManager mService;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface ErrorCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface KeepaliveEvent {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface StartFlags {
    }

    protected abstract void startImpl(int i, int i2, Network network);

    protected abstract void stopImpl();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class ErrorCodeException extends Exception {
        public final int error;

        public ErrorCodeException(int error, Throwable e) {
            super(e);
            this.error = error;
        }

        public ErrorCodeException(int error) {
            this.error = error;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class InvalidSocketException extends ErrorCodeException {
        public InvalidSocketException(int error, Throwable e) {
            super(error, e);
        }

        public InvalidSocketException(int error) {
            super(error);
        }
    }

    public SocketKeepalive(IConnectivityManager service, Network network, ParcelFileDescriptor pfd, Executor executor, Callback callback) {
        this.mService = service;
        this.mNetwork = network;
        this.mPfd = pfd;
        this.mExecutor = executor;
        this.mCallback = new AnonymousClass1(callback, executor);
    }

    /* renamed from: android.net.SocketKeepalive$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    class AnonymousClass1 extends ISocketKeepaliveCallback.Stub {
        final /* synthetic */ Callback val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(Callback callback, Executor executor) {
            this.val$callback = callback;
            this.val$executor = executor;
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onStarted() {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = SocketKeepalive.this.mExecutor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onStarted();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onResumed() {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = SocketKeepalive.this.mExecutor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onResumed();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onStopped() {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = this.val$executor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onStopped();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onPaused() {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = this.val$executor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onPaused();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onError(final int error) {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = this.val$executor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onError(error);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onDataReceived() {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = this.val$executor;
                final Callback callback = this.val$callback;
                executor.execute(new Runnable() { // from class: android.net.SocketKeepalive$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketKeepalive.Callback.this.onDataReceived();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }
    }

    public final void start(int intervalSec) {
        startImpl(intervalSec, 0, null);
    }

    @SystemApi(client = SystemApi.Client.PRIVILEGED_APPS)
    public final void start(int intervalSec, int flags, Network underpinnedNetwork) {
        startImpl(intervalSec, flags, underpinnedNetwork);
    }

    public final void stop() {
        stopImpl();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        stop();
        try {
            this.mPfd.close();
        } catch (IOException e) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Callback {
        public void onStarted() {
        }

        public void onResumed() {
        }

        public void onStopped() {
        }

        public void onPaused() {
        }

        public void onError(int error) {
        }

        public void onDataReceived() {
        }
    }
}
