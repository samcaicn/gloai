package android.view;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IRemoteAnimationTargetExt {
    default Object getOplusLaunchViewInfo() {
        return null;
    }

    default void setOplusLaunchViewInfo(Object viewInfo) {
    }

    default SurfaceControl getTaskLeash() {
        return null;
    }

    default void setTaskLeash(SurfaceControl taskLeash) {
    }

    default void markMismatchBoundsTarget(boolean mismatchBounds) {
    }

    default boolean hasMismatchBoundsTarget() {
        return false;
    }

    default void setMergeBackAnimationToRecents(boolean mergeBackAnimationToRecents) {
    }

    default boolean getMergeBackAnimationToRecents() {
        return false;
    }

    default boolean getIsBalAllow() {
        return false;
    }

    default void setIsBalAllow(boolean isBalAllow) {
    }

    default void setIsTaskNotInRecents(boolean inRecents) {
    }

    default boolean getIsTaskNotInRecents() {
        return false;
    }

    default int getRequestTransitionTaskId() {
        return -1;
    }

    default void setRequestTransitionTaskId(int requestTransitionTaskId) {
    }

    default void writeToParcel(Parcel dest, int flags) {
    }

    default void readFromParcel(Parcel in) {
    }
}
