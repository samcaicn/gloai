package android.content;

import android.os.Parcel;
import android.util.ArrayMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IIntentFilterExt {
    default void copy(IIntentFilterExt intentFilterExt) {
    }

    default void writeToParcel(Parcel dest, int flags) {
    }

    default void createFromParcel(Parcel in) {
    }

    default ArrayMap getOplusActionFilterMap() {
        return new ArrayMap();
    }

    default void hookAddCategory(String category) {
    }

    default int getOriginPriority() {
        return -1;
    }

    default void limitPriority() {
    }
}
