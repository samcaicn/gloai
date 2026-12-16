package android.window;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ITransitionInfoExt {
    public static final int TRANSIT_OPLUS_FIRST_CUSTOM = 100;

    default void setExtendedInfo(Object extendedInfo) {
    }

    default Object getExtendedInfo() {
        return null;
    }

    default void writeToParcel(Parcel dest, int flags) {
    }

    default void readFromParcel(Parcel in) {
    }
}
