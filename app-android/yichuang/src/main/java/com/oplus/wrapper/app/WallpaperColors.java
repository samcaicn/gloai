package com.oplus.wrapper.app;

import android.graphics.Color;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WallpaperColors {
    private final android.app.WallpaperColors mTarget;

    public WallpaperColors(android.app.WallpaperColors wallpaperColors) {
        this.mTarget = wallpaperColors;
    }

    public Map<Integer, Integer> getAllColors() {
        return this.mTarget.getAllColors();
    }

    public List<Color> getMainColors() {
        return this.mTarget.getMainColors();
    }
}
