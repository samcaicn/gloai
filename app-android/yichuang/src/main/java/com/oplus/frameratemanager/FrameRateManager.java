package com.oplus.frameratemanager;

import android.os.Parcel;
import android.util.Slog;
import android.view.SurfaceControl;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FrameRateManager {
    public static final int END_WITH_LOW_FRAMERATE = 1;
    public static final int IS_INITIATIVE_ANIMATION = 4;
    public static final int IS_WIDESPREAD_ANIMATION = 2;
    private static final String TAG = "FrameRateManager";
    private static volatile FrameRateManager sInstance;
    private boolean mIsSupportADFR32HP;
    private boolean mIsSupportADFR32LP;

    private FrameRateManager() {
        this.mIsSupportADFR32HP = false;
        this.mIsSupportADFR32LP = false;
        this.mIsSupportADFR32HP = OplusFeatureConfigManager.getInstacne().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_HP);
        this.mIsSupportADFR32LP = OplusFeatureConfigManager.getInstacne().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_LP);
    }

    public static FrameRateManager getInstance() {
        if (sInstance == null) {
            synchronized (FrameRateManager.class) {
                if (sInstance == null) {
                    sInstance = new FrameRateManager();
                }
            }
        }
        return sInstance;
    }

    public boolean setFrameRate(SurfaceControl sc, SurfaceControl.Transaction t, int frameRate, String packageName, String description, boolean strictMode) {
        Parcel info = Parcel.obtain();
        info.writeInt(frameRate);
        info.writeString8(packageName);
        info.writeString8(description);
        info.writeBoolean(strictMode);
        info.writeInt(0);
        info.setDataPosition(0);
        try {
            t.setFrtcRequest(sc, info);
            info.recycle();
            return true;
        } catch (Throwable th) {
            info.recycle();
            throw th;
        }
    }

    public boolean setFrameRate(SurfaceControl sc, SurfaceControl.Transaction t, int frameRate, String packageName, String description, int controlInfo) {
        if (!this.mIsSupportADFR32HP && !this.mIsSupportADFR32LP) {
            Slog.w(TAG, "adfr32 is not support");
            return false;
        }
        Parcel info = Parcel.obtain();
        info.writeInt(frameRate);
        info.writeString8(packageName);
        info.writeString8(description);
        info.writeBoolean(false);
        info.writeInt(controlInfo);
        info.setDataPosition(0);
        try {
            t.setFrtcRequest(sc, info);
            info.recycle();
            return true;
        } catch (Throwable th) {
            info.recycle();
            throw th;
        }
    }
}
