package android.animation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAnimatorUtils {
    public static void startWithoutPulsing(Animator animator, boolean isRevert) {
        animator.startWithoutPulsing(isRevert);
    }

    public static boolean pulseAnimationFrame(Animator animator, long playTime) {
        return animator.pulseAnimationFrame(playTime);
    }

    public static void setAllowWithoutLooper(Animator animator, boolean allow) {
        animator.mExt.setAllowWithoutLooper(allow);
    }
}
