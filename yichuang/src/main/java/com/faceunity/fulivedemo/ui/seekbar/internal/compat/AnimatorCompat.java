package com.faceunity.fulivedemo.ui.seekbar.internal.compat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class AnimatorCompat {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface AnimationFrameUpdateListener {
        void onAnimationFrame(float f2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class AnimatorCompatBase extends AnimatorCompat {
        private final float mEndValue;
        private final AnimationFrameUpdateListener mListener;

        public AnimatorCompatBase(float f2, float f3, AnimationFrameUpdateListener animationFrameUpdateListener) {
            this.mListener = animationFrameUpdateListener;
            this.mEndValue = f3;
        }

        @Override // com.faceunity.fulivedemo.ui.seekbar.internal.compat.AnimatorCompat
        public void cancel() {
        }

        @Override // com.faceunity.fulivedemo.ui.seekbar.internal.compat.AnimatorCompat
        public boolean isRunning() {
            return false;
        }

        @Override // com.faceunity.fulivedemo.ui.seekbar.internal.compat.AnimatorCompat
        public void setDuration(int i) {
        }

        @Override // com.faceunity.fulivedemo.ui.seekbar.internal.compat.AnimatorCompat
        public void start() {
            this.mListener.onAnimationFrame(this.mEndValue);
        }
    }

    public static final AnimatorCompat create(float f2, float f3, AnimationFrameUpdateListener animationFrameUpdateListener) {
        return new AnimatorCompatBase(f2, f3, animationFrameUpdateListener);
    }

    public abstract void cancel();

    public abstract boolean isRunning();

    public abstract void setDuration(int i);

    public abstract void start();
}
