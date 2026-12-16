package com.oplus.dynamicframerate;

import android.view.SurfaceControl;
import android.view.View;
import com.oplus.wrapper.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DynamicFrameRateManager {
    public static final int END_VELOCITY = -2;
    public static final int FRAME_RATE_END = 0;
    public static final int LEVEL_DEFAULT = 0;
    public static final int LEVEL_HIGH_PRECISION = 2;
    public static final int LEVEL_LOW_PRECISION = 1;
    public static final int LOW_PRECISION_FRAME_RATE = 120;
    public static final int START_VELOCITY = -1;

    private DynamicFrameRateManager() {
    }

    public static boolean setFrameRate(View view, int frameRate, Bundle bundle) {
        return DynamicFrameRateManagerImpl.setFrameRateView(view, frameRate, null);
    }

    public static boolean setFrameRate(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int frameRate, Bundle bundle) {
        return DynamicFrameRateManagerImpl.setFrameRateWindow(surfaceControl, transaction, frameRate, null);
    }

    public static int getSuggestFrameRate(float velocity, int type) {
        return DynamicFrameRateManagerImpl.getSuggestFrameRate((int) velocity, type);
    }

    public static int getDynamicFrameRateType() {
        return DynamicFrameRateManagerImpl.getDynamicFrameRateType();
    }

    public static boolean setFrameRate(Object object, int typeId, int velocity, android.os.Bundle bundle) {
        return DynamicFrameRateManagerImpl.setFrameRateObject(object, typeId, velocity, bundle);
    }

    public static boolean setFrameRate(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int typeId, int velocity, android.os.Bundle bundle) {
        return DynamicFrameRateManagerImpl.setFrameRateWindow(surfaceControl, transaction, typeId, velocity, bundle);
    }

    public static boolean isTypeEnable(int type) {
        return DynamicFrameRateManagerImpl.isTypeEnable(type);
    }
}
