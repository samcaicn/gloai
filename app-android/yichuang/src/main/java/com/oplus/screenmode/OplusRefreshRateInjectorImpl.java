package com.oplus.screenmode;

import android.content.Context;
import android.os.IBinder;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.view.InsetsController;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import com.android.internal.view.RootViewSurfaceTaker;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRefreshRateInjectorImpl extends OplusRefreshRateInjector {
    private static final float FACTOR_FILTER = 0.6f;
    private static final int REFRESH_RATE_60 = 2;
    private boolean mDisableSurfaceViewStrict;
    private int mOverrideRefreshRateId;
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static ArraySet<String> sDisableOverrideViewList = null;

    OplusRefreshRateInjectorImpl() {
        this.mOverrideRefreshRateId = 0;
        this.mDisableSurfaceViewStrict = false;
    }

    OplusRefreshRateInjectorImpl(Context context) {
        this.mOverrideRefreshRateId = 0;
        this.mDisableSurfaceViewStrict = false;
        if (sDisableOverrideViewList == null) {
            sDisableOverrideViewList = getDisableOverrideViewList(context);
        }
        this.mDisableSurfaceViewStrict = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_SV_DISABLE_STRICT);
    }

    private static ArraySet<String> parseOverrideViewList(String viewList) {
        try {
            if (!TextUtils.isEmpty(viewList)) {
                ArraySet<String> result = new ArraySet<>();
                String[] strs = viewList.split(",");
                result.addAll(Arrays.asList(strs));
                return result;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private static ArraySet<String> getDisableOverrideViewList(Context context) {
        return null;
    }

    @Override // com.oplus.screenmode.OplusRefreshRateInjector
    public void setRefreshRateIfNeed(Context context, ViewGroup viewGroup, IBinder token) {
        int rateId = 0;
        Trace.traceBegin(8L, "setRefreshRateIfNeed");
        try {
            if (viewGroup instanceof RootViewSurfaceTaker) {
                rateId = ((RootViewSurfaceTaker) viewGroup).willYouTakeTheSurface() != null ? 2 : 0;
            }
            if (rateId == 0 && (this.mDisableSurfaceViewStrict || !isSysBarVisible(viewGroup))) {
                boolean isLandscape = context.getResources().getConfiguration().orientation == 2;
                int threshold = getAreaThreshold(viewGroup.getWidth(), viewGroup.getHeight(), isLandscape);
                rateId = getRefreshRateId(viewGroup, threshold);
            }
            if (this.mOverrideRefreshRateId != rateId) {
                OplusDisplayModeManager.getInstance().overrideWindowRefreshRate(token, rateId);
                this.mOverrideRefreshRateId = rateId;
            }
        } catch (Exception e) {
        } catch (Throwable th) {
            Trace.traceEnd(8L);
            throw th;
        }
        Trace.traceEnd(8L);
    }

    public boolean isSysBarVisible(ViewGroup viewGroup) {
        ViewRootImpl viewRootImpl;
        InsetsController insetsController;
        if (viewGroup == null) {
            viewRootImpl = null;
        } else {
            try {
                viewRootImpl = viewGroup.getViewRootImpl();
            } catch (Exception e) {
                Log.e("RefreshRateInjector", "isSysBarVisible false " + e.toString());
                return false;
            }
        }
        if (viewRootImpl == null || (insetsController = viewRootImpl.getInsetsController()) == null) {
            return false;
        }
        InsetsState insetsState = insetsController.getState();
        for (int i = 0; i < insetsState.sourceSize(); i++) {
            InsetsSource source = insetsState.sourceAt(i);
            if (source != null && ((source.getType() == WindowInsets.Type.statusBars() || source.getType() == WindowInsets.Type.navigationBars()) && source.isVisible())) {
                return true;
            }
        }
        return false;
    }

    private int getRefreshRateId(ViewGroup viewGroup, int threshold) {
        int rateId;
        boolean needCheck = viewGroup.getVisibility() == 0 && viewGroup.getWidth() * viewGroup.getHeight() >= threshold;
        if (needCheck) {
            int rateId2 = getRefreshRateIdFromView(viewGroup, threshold);
            if (rateId2 != 0) {
                return rateId2;
            }
            int count = viewGroup.getChildCount();
            for (int i = 0; i < count; i++) {
                View child = viewGroup.getChildAt(i);
                if (child instanceof ViewGroup) {
                    rateId = getRefreshRateId((ViewGroup) child, threshold);
                } else {
                    rateId = getRefreshRateIdFromView(child, threshold);
                }
                if (rateId != 0) {
                    return rateId;
                }
            }
        }
        return 0;
    }

    private boolean surfaceViewAvailable(View view) {
        SurfaceView surfaceV;
        if ((view instanceof SurfaceView) && (surfaceV = (SurfaceView) view) != null && !surfaceV.isZOrderedOnTop()) {
            return true;
        }
        return false;
    }

    private int getRefreshRateIdFromView(View view, int threshold) {
        boolean useLowRate = view.getVisibility() == 0 && (surfaceViewAvailable(view) || (view instanceof TextureView)) && view.getWidth() * view.getHeight() >= threshold && !disableViewOverride(view.getClass().getSimpleName());
        if (useLowRate && DEBUG) {
            Log.v("RefreshRateInjector", view + " request low refresh rate");
        }
        return useLowRate ? 2 : 0;
    }

    private int getAreaThreshold(int windowW, int windowH, boolean isLandscape) {
        if (isLandscape) {
            int shortSide = Math.min(windowW, windowH);
            return shortSide * shortSide;
        }
        return (int) (windowW * windowH * 0.6f);
    }

    private boolean disableViewOverride(String key) {
        return sDisableOverrideViewList != null && (sDisableOverrideViewList.contains("All") || sDisableOverrideViewList.contains(key));
    }

    public static void enterPSMode(boolean enter) {
        OplusDisplayModeManager.getInstance().enterPSMode(enter);
    }

    public static void enterPSModeOnRate(boolean enter, int rate) {
        OplusDisplayModeManager.getInstance().enterPSModeOnRate(enter, rate);
    }

    @Override // com.oplus.screenmode.OplusRefreshRateInjector
    public boolean setHighTemperatureStatus(int status, int rate) {
        return OplusDisplayModeManager.getInstance().setHighTemperatureStatus(status, rate);
    }
}
