package com.oplus.wrapper.service.wallpaper;

import android.service.wallpaper.WallpaperService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WallpaperService {
    private WallpaperService() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Engine {
        private final WallpaperService.Engine mEngine;

        public Engine(WallpaperService.Engine engine) {
            this.mEngine = engine;
        }

        public void setFixedSizeAllowed(boolean allowed) {
            if (this.mEngine != null) {
                this.mEngine.setFixedSizeAllowed(allowed);
            }
        }
    }
}
