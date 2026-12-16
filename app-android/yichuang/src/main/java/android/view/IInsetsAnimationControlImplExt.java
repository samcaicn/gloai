package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInsetsAnimationControlImplExt {
    default void setInsetsAnimationDurationMS(long duration) {
    }

    default boolean adjustThreeButtonInsetsHintForAnimation(InsetsSourceControl control, int insetType) {
        return false;
    }
}
