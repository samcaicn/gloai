package android.view.accessibility;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IAccessibilityManagerExt {
    default boolean getDirectEnabledState() {
        return false;
    }

    default void setDirectEnabledState(int stateFlags) {
    }

    default boolean directEnable(boolean managerEnable) {
        return false;
    }
}
