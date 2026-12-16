package android.content;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IClipDataExt {
    default void readFromParcel(Parcel in) {
    }

    default void writeToParcel(Parcel dest, int flags) {
    }

    default void setIsWriteByUser(boolean isWriteByUser) {
    }

    default boolean isWriteByUser() {
        return true;
    }

    default void setPrimaryClipPackage(String mPrimaryClipPackage) {
    }

    default String getPrimaryClipPackage() {
        return null;
    }
}
