package android.app;

import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.graphics.Bitmap;
import android.service.wallpaper.WallpaperService;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IWallpaperManagerExt {
    public static final float DARK_MODE_WINDOW_ALPHA = 0.76f;
    public static final int FLAG_FAST_SET = 65536;
    public static final float NORMAL_MODE_WINDOW_ALPHA = 1.0f;

    default void init(IWallpaperManager service) {
    }

    default InputStream openDefaultWallpaper(Context context, int which) {
        return null;
    }

    default ComponentName getDefaultWallpaperComponent(Context context) {
        return null;
    }

    default String getModuleWallpaperFileName(Context context, int which) {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }

    default boolean checkCustomizeWallpaperDir() {
        return false;
    }

    default float getDarkModeWallpaperWindowAlpha(Context context, float alpha, WallpaperService.Engine engine) {
        return alpha;
    }

    default int getWallpaperType(int which) {
        return which;
    }

    default boolean isNotAvailableWhichWithSinglePhysicalDisplayFlag(int which) {
        return (which == 1 || which == 2) ? false : true;
    }

    default boolean isSupportWCG2(Context context) {
        return false;
    }

    default Bitmap getCurrentWallpaperForFlipDevice(Context context, int which, int userId, boolean hardware, WallpaperManager.ColorManagementProxy cmProxy, IWallpaperManagerCallback cb) {
        return null;
    }
}
