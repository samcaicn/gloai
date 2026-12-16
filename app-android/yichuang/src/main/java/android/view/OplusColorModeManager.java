package android.view;

import android.os.SystemProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusColorModeManager {
    private static final boolean UHDRSUPPORT = SystemProperties.getBoolean("persist.sys.feature.uhdr.support", false);
    private int mColorMode = -1;
    private String TAG = "OplusColorModeManager";

    public static OplusColorModeManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void setColorMode(int colorMode) {
        this.mColorMode = colorMode;
    }

    public int getColorMode(int colorMode) {
        if (colorMode == 9 || colorMode == 10) {
            return colorMode;
        }
        if (UHDRSUPPORT && (colorMode == 2 || colorMode == 3)) {
            return colorMode;
        }
        if (this.mColorMode >= 0 && this.mColorMode <= 2) {
            return this.mColorMode;
        }
        return colorMode;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusColorModeManager INSTANCE = new OplusColorModeManager();

        private LazyHolder() {
        }
    }
}
