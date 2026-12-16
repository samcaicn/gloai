package com.oplus.wrapper.app;

import android.content.ComponentName;
import android.content.Context;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WallpaperManager {
    private final android.app.WallpaperManager mWallpaperManager;

    public WallpaperManager(android.app.WallpaperManager wallpaperManager) {
        this.mWallpaperManager = wallpaperManager;
    }

    public static InputStream openDefaultWallpaper(Context context, int which) {
        return android.app.WallpaperManager.openDefaultWallpaper(context, which);
    }

    public ParcelFileDescriptor getWallpaperFile(int which, int userId) {
        return this.mWallpaperManager.getWallpaperFile(which, userId);
    }

    public boolean setWallpaperComponent(ComponentName name) {
        return this.mWallpaperManager.setWallpaperComponent(name);
    }

    public void clearWallpaper(int which, int userId) {
        this.mWallpaperManager.clearWallpaper(which, userId);
    }

    public boolean setWallpaperComponentWithFlags(ComponentName name, int which) {
        return this.mWallpaperManager.setWallpaperComponentWithFlags(name, which);
    }
}
