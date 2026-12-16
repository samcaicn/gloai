package com.oplus.dynamicframerate;

import android.os.Handler;
import com.oplus.dynamicframerate.AnimationSpeedAware;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SceneManager {
    private IAnimationSpeedAware mAnimationSpeedAware;
    private final boolean mIsEnable;
    private static final String TAG = SceneManager.class.getSimpleName();
    private static final DefaultAnimationSpeedAware DEFAULT_INSTANCE = new DefaultAnimationSpeedAware();

    public SceneManager(boolean isEnable) {
        this.mIsEnable = isEnable;
        if (!this.mIsEnable) {
            this.mAnimationSpeedAware = DEFAULT_INSTANCE;
        } else {
            this.mAnimationSpeedAware = new AnimationSpeedAware();
        }
    }

    public IAnimationSpeedAware getAnimationSpeedAware() {
        return this.mAnimationSpeedAware;
    }

    public AnimationSpeedAware.AnimationInfo getUpdatedAnimationInfo() {
        AnimationSpeedAware animationSpeedAware = (AnimationSpeedAware) this.mAnimationSpeedAware;
        animationSpeedAware.syncInfoTogether();
        return animationSpeedAware.getFlingTypedAnimationInfo().getAnimationInfo();
    }

    public void resetAnimationInfo() {
        AnimationSpeedAware animationSpeedAware = (AnimationSpeedAware) this.mAnimationSpeedAware;
        animationSpeedAware.resetAnimationInfo();
    }

    public void setHandler(Handler handler) {
        this.mAnimationSpeedAware.setHandler(handler);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class DefaultAnimationSpeedAware implements IAnimationSpeedAware {
        private DefaultAnimationSpeedAware() {
        }
    }
}
