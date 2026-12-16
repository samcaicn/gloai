package android.view;

import android.app.IOplusCompactWindowAppManager;
import android.common.OplusFeatureCache;
import android.content.res.CompatibilityInfo;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.SystemProperties;
import android.util.Log;
import com.oplus.screenmode.IOplusAutoResolutionFeature;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DisplayExtImpl implements IDisplayExt {
    private static final boolean DEBUG = true;
    private boolean mIsUltraHdrSupport = SystemProperties.getBoolean("persist.sys.feature.uhdr.support", false);
    IOplusAutoResolutionFeature feature = (IOplusAutoResolutionFeature) OplusFeatureCache.get(IOplusAutoResolutionFeature.DEFAULT);
    IOplusCompactWindowAppManager mCompactWindowAppManager = OplusFeatureCache.getOrCreate(IOplusCompactWindowAppManager.DEFAULT, new Object[0]);

    public DisplayExtImpl(Object base) {
    }

    public boolean supportDisplayCompat() {
        return this.feature != null && this.feature.supportDisplayCompat();
    }

    public void updateCompatRealSize(DisplayInfo displayInfo, CompatibilityInfo compat, Point outSize) {
        if (supportDisplayCompat() && compat.applicationScale != 1.0f) {
            outSize.x = (int) (displayInfo.logicalWidth * compat.applicationInvertedScale);
            outSize.y = (int) (displayInfo.logicalHeight * compat.applicationInvertedScale);
            Log.d("DisplayExtImp", "updateCompatRealSize : " + outSize, new Throwable());
        }
    }

    public int getCompactWindowRotation(Resources resources) {
        if (this.mCompactWindowAppManager != null) {
            return this.mCompactWindowAppManager.getCompactWindowRotation(resources);
        }
        return -1;
    }

    public DisplayAdjustments getCompactWindowDisplayAdjustment(Resources resources) {
        DisplayAdjustments adjustments;
        if (this.mCompactWindowAppManager != null && (adjustments = this.mCompactWindowAppManager.getCompactWindowDisplayAdjustment(resources)) != null && adjustments.getConfiguration().windowConfiguration.getAppBounds() != null) {
            return adjustments;
        }
        return null;
    }

    public DisplayAdjustments getDisplayAdjustmentForCompactWindow(Resources resources, DisplayAdjustments originAdjustments) {
        DisplayAdjustments adjustments;
        if (this.mCompactWindowAppManager != null && (adjustments = this.mCompactWindowAppManager.getCompactWindowDisplayAdjustment(resources)) != null && adjustments.getConfiguration().windowConfiguration.getAppBounds() != null) {
            return adjustments;
        }
        return originAdjustments;
    }

    public boolean isUltraHdrSupport() {
        return this.mIsUltraHdrSupport;
    }
}
