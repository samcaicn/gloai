package com.oplus.wrapper.window;

import android.window.BackEvent;
import android.window.BackProgressAnimator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackProgressAnimator {
    private final android.window.BackProgressAnimator mBackProgressAnimator = new android.window.BackProgressAnimator();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ProgressCallback {
        void onProgressUpdate(BackEvent backEvent);
    }

    public void reset() {
        this.mBackProgressAnimator.reset();
    }

    public void onBackProgressed(BackMotionEvent event) {
        this.mBackProgressAnimator.onBackProgressed(event.getBackMotionEvent());
    }

    public void onBackStarted(BackMotionEvent event, ProgressCallback callback) {
        this.mBackProgressAnimator.onBackStarted(event.getBackMotionEvent(), new ProgressCallbackImpl(callback));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class ProgressCallbackImpl implements BackProgressAnimator.ProgressCallback {
        private final ProgressCallback mProgressCallback;

        public ProgressCallbackImpl(ProgressCallback progressCallback) {
            this.mProgressCallback = progressCallback;
        }

        public void onProgressUpdate(BackEvent event) {
            this.mProgressCallback.onProgressUpdate(event);
        }
    }
}
