package com.oplus.wrapper.app.prediction;

import android.app.prediction.AppPredictor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppPredictor {
    private final android.app.prediction.AppPredictor mTarget;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface Callback {
        void onTargetsAvailable(List<AppTarget> list);
    }

    public AppPredictor(android.app.prediction.AppPredictor target) {
        this.mTarget = target;
    }

    public void requestPredictionUpdate() {
        this.mTarget.requestPredictionUpdate();
    }

    public void notifyAppTargetEvent(AppTargetEvent event) {
        this.mTarget.notifyAppTargetEvent(event.getAppTargetEvent());
    }

    public void destroy() {
        this.mTarget.destroy();
    }

    public void registerPredictionUpdates(Executor callbackExecutor, Callback callback) {
        this.mTarget.registerPredictionUpdates(callbackExecutor, new CallbackImpl(callback));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class CallbackImpl implements AppPredictor.Callback {
        private final Callback mCallback;

        CallbackImpl(Callback callback) {
            this.mCallback = callback;
        }

        public void onTargetsAvailable(List<android.app.prediction.AppTarget> targets) {
            List<AppTarget> oplusTarget = new ArrayList<>(targets.size());
            for (int i = 0; i < targets.size(); i++) {
                oplusTarget.add(new AppTarget(targets.get(i)));
            }
            this.mCallback.onTargetsAvailable(oplusTarget);
        }
    }
}
