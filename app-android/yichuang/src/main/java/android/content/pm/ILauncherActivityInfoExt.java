package android.content.pm;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface ILauncherActivityInfoExt {
    default boolean isOplusIcons() {
        return false;
    }

    default Drawable getBadgedIcon(int density, PackageManager pm, UserHandle user, ActivityInfo info) {
        return null;
    }
}
