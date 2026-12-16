package com.oplus.wallpaper;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceControl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWallpaperServiceEngine {
    private OplusWallpaperServiceEngine() {
    }

    public static SurfaceControl getBBQSurfaceControl(WallpaperService.Engine engine) {
        if (engine == null) {
            return null;
        }
        return engine.getWrapper().getBBQSurfaceControl();
    }
}
