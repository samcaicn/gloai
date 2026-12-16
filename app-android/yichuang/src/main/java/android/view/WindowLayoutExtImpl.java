package android.view;

import android.graphics.Rect;
import android.view.WindowManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.zoomwindow.OplusZoomWindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WindowLayoutExtImpl implements IWindowLayoutExt {
    private static final boolean SUPPORT_REVISE_SQUARE_DISPLAY_ORIENTATION = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.revise_square_display_orientation");
    private WindowLayout mBase;

    public WindowLayoutExtImpl(Object base) {
        this.mBase = (WindowLayout) base;
    }

    public boolean isCutoutModeShow(int cutoutMode) {
        return cutoutMode == 5;
    }

    public boolean inZoomWindowMode(int windowMode) {
        return windowMode == 100;
    }

    public boolean ignoreDisplayCutoutEffect(WindowManager.LayoutParams attrs, int windowMode) {
        boolean ignore = inZoomWindowMode(windowMode);
        return ignore | (((attrs.oplusFlags & 16) == 0 && (attrs.oplusFlags & 128) == 0 && (attrs.oplusFlags & 256) == 0) ? false : true);
    }

    public void adjustWindowFrame(WindowManager.LayoutParams attrs, Rect windowBounds, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) {
        FlexibleWindowManager.getInstance().adjustWindowFrame(attrs, windowBounds, windowingMode, outDisplayFrame, outParentFrame);
        if (windowingMode == 100) {
            OplusZoomWindowManager.getInstance().adjustWindowFrameForZoom(attrs, windowingMode, outDisplayFrame, outParentFrame);
        }
    }

    public void adjustDisplayCutoutSafeExceptMaybeBars(WindowManager.LayoutParams attrs, Rect displayFrame, Rect displayCutoutSafeExceptMaybeBars) {
        if (attrs != null && displayFrame != null && displayCutoutSafeExceptMaybeBars != null && SUPPORT_REVISE_SQUARE_DISPLAY_ORIENTATION && attrs.layoutInDisplayCutoutMode == 1) {
            if (displayFrame.width() < displayFrame.height()) {
                displayCutoutSafeExceptMaybeBars.left = Integer.MIN_VALUE;
                displayCutoutSafeExceptMaybeBars.right = Integer.MAX_VALUE;
            } else {
                displayCutoutSafeExceptMaybeBars.top = Integer.MIN_VALUE;
                displayCutoutSafeExceptMaybeBars.bottom = Integer.MAX_VALUE;
            }
        }
    }

    public int adjustDisplayCutoutMode(WindowManager.LayoutParams attrs, InsetsState state) {
        if (state.getWrapper().getExtImpl().getExtraDisplayCutoutMode() == -1) {
            return attrs.layoutInDisplayCutoutMode;
        }
        return state.getWrapper().getExtImpl().getExtraDisplayCutoutMode();
    }
}
