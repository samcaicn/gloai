package android.net.connectivity.org.chromium.base;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class CallbackController {
    private ArrayList<WeakReference<Cancelable>> mCancelables = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Cancelable {
        void cancel();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class CancelableCallback<T> implements Cancelable, Callback<T> {
        private Callback<T> mCallback;

        private CancelableCallback(Callback<T> callback) {
            this.mCallback = callback;
        }

        @Override // android.net.connectivity.org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mCallback = null;
        }

        @Override // android.net.connectivity.org.chromium.base.Callback
        /* renamed from: onResult */
        public void lambda$bind$0(T result) {
            synchronized (CallbackController.this) {
                if (this.mCallback != null) {
                    this.mCallback.lambda$bind$0(result);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class CancelableRunnable implements Cancelable, Runnable {
        private Runnable mRunnable;

        private CancelableRunnable(Runnable runnable) {
            this.mRunnable = runnable;
        }

        @Override // android.net.connectivity.org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mRunnable = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (CallbackController.this) {
                if (this.mRunnable != null) {
                    this.mRunnable.run();
                }
            }
        }
    }

    public synchronized <T> Callback<T> makeCancelable(Callback<T> callback) {
        CancelableCallback<T> cancelable;
        checkNotCanceled();
        cancelable = new CancelableCallback<>(callback);
        addInternal(cancelable);
        return cancelable;
    }

    public synchronized Runnable makeCancelable(Runnable runnable) {
        CancelableRunnable cancelable;
        checkNotCanceled();
        cancelable = new CancelableRunnable(runnable);
        addInternal(cancelable);
        return cancelable;
    }

    private void addInternal(Cancelable cancelable) {
        ArrayList<WeakReference<Cancelable>> cancelables = this.mCancelables;
        cancelables.add(new WeakReference<>(cancelable));
        if (cancelables.size() % 1024 == 0) {
            CollectionUtil.strengthen(cancelables);
        }
    }

    public synchronized void destroy() {
        checkNotCanceled();
        for (Cancelable cancelable : CollectionUtil.strengthen(this.mCancelables)) {
            cancelable.cancel();
        }
        this.mCancelables = null;
    }

    private void checkNotCanceled() {
        Objects.requireNonNull(this.mCancelables);
    }
}
