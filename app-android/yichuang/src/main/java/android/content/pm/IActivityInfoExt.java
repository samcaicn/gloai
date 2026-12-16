package android.content.pm;

import android.os.Parcel;
import android.util.Printer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityInfoExt {
    public static final int OPLUS_FLAG_HAS_MINI_APP_CATEGORY = 1024;

    default void setOplusFlags(int flags) {
    }

    default int getOplusFlags() {
        return 0;
    }

    default Object getActivityInfo() {
        return null;
    }

    default void copy(IActivityInfoExt other) {
    }

    default void readFromParcel(Parcel in) {
    }

    default void writeToParcel(Parcel dest) {
    }

    default void dumpFront(Printer pw, String prefix) {
    }

    default int getRealConfigChanged(String name, int changes) {
        return changes;
    }

    default void setOverrideMinAspectRatioForCompatMode(float minAspectRatio) {
    }

    default float getRawOverrideMinAspectRatioForCompatMode() {
        return -1.0f;
    }

    default float getOverrideMinAspectRatioForCompatMode() {
        return 0.0f;
    }

    default void disableOverrideMinAspectRatioForCompatMode(boolean disable) {
    }

    default boolean inOplusCompatMode() {
        return false;
    }
}
