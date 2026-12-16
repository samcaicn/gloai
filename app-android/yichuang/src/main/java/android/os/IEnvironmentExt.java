package android.os;

import android.content.Context;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IEnvironmentExt {
    default void adjustListInGetInternalMediaDirectories(List<File> res, Context cxt) {
    }

    default boolean interceptMaybeTranslateEmulatedPathToInternal() {
        return false;
    }

    default boolean isWhiteListMcp() {
        return false;
    }
}
