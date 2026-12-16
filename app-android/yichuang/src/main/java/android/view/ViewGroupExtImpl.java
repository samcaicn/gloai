package android.view;

import android.common.OplusFeatureCache;
import android.graphics.Canvas;
import android.graphics.IBaseCanvasExt;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.debug.IOplusViewDebugManager;
import android.view.springscroll.IOplusScrollManager;
import com.oplus.darkmode.IOplusDarkModeManager;
import com.oplus.debug.InputLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewGroupExtImpl implements IViewGroupExt {
    private ViewGroup mViewGroup;

    public ViewGroupExtImpl(Object viewGroup) {
        this.mViewGroup = null;
        this.mViewGroup = (ViewGroup) viewGroup;
    }

    public boolean isLevelDebug() {
        return InputLog.isLevelDebug();
    }

    public boolean isLevelVerbose() {
        return InputLog.isLevelVerbose();
    }

    public void d(String tag, String msg) {
        if (InputLog.isLevelDebug()) {
            InputLog.d(tag, msg);
        }
    }

    public void v(String tag, String msg) {
        if (InputLog.isLevelVerbose()) {
            InputLog.v(tag, msg);
        }
    }

    public void hookdispatchTouchEvent(MotionEvent ev, IViewExt viewExt) {
        viewExt.onTouchEvent(ev);
    }

    public void markDispatchDraw(ViewGroup viewGroup, Canvas canvas) {
        ((IOplusDarkModeManager) OplusFeatureCache.getOrCreate(IOplusDarkModeManager.DEFAULT, new Object[0])).markDispatchDraw(viewGroup, canvas);
    }

    public void markDrawChild(ViewGroup viewGroup, View view, Canvas canvas) {
        ((IOplusDarkModeManager) OplusFeatureCache.getOrCreate(IOplusDarkModeManager.DEFAULT, new Object[0])).markDrawChild(viewGroup, view, canvas);
    }

    public boolean hookdrawChild(Canvas canvas, View transientChild, long drawingTime) {
        IBaseCanvasExt baseCanvasExt = canvas.mBaseCanvasExt;
        Rect clipChldRect = null;
        if (baseCanvasExt != null) {
            clipChldRect = baseCanvasExt.getClipChildRect();
        }
        if (clipChldRect == null) {
            return true;
        }
        Rect childRect = new Rect();
        transientChild.getBoundsOnScreen(childRect, true);
        if (Rect.intersects(clipChldRect, childRect)) {
            return true;
        }
        return false;
    }

    public boolean markOnDispatchTouchEvent(MotionEvent event, View view) {
        return getViewDebugManager().markOnDispatchTouchEvent(event, view);
    }

    public void markOnAddView(View child) {
        getViewDebugManager().markOnAddView(child);
        getScrollManager().markOnAddView(child);
    }

    public void markOnRemoveView(View child) {
        getViewDebugManager().markOnRemoveView(child);
    }

    public void inputLogDebug(String content, View child) {
        getViewDebugManager().inputLogDebug(content, this.mViewGroup, child);
    }

    public void inputLogError(String content) {
        getViewDebugManager().inputLogError(content, this.mViewGroup);
    }

    public boolean isInputErrorLogOn() {
        return getViewDebugManager().isInputErrorLogOn();
    }

    public boolean isInputDebugLogOn() {
        return getViewDebugManager().isInputDebugLogOn();
    }

    public void adjustMeasureChildSizeIfNeed(ViewGroup.LayoutParams lp, ViewGroup parent, View child, int parentHeightMeasureSpec) {
        if ("com.tencent.mm".equals(parent.getContext().getPackageName()) && parent.getResources().getConfiguration().mOplusExtraConfiguration.getScenario() == 1 && parent.getClass().getName().contains("ContentFrameLayout") && child.getClass().getName().contains("LayoutListenerView")) {
            int i = lp.height;
            int parentHeight = View.MeasureSpec.getSize(parentHeightMeasureSpec);
            if (i > parentHeight) {
                lp.height = parentHeight;
            }
        }
    }

    public IOplusViewDebugManager getViewDebugManager() {
        return (IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0]);
    }

    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        return getScrollManager().onInterceptTouchEvent(viewGroup, ev);
    }

    private IOplusScrollManager getScrollManager() {
        return (IOplusScrollManager) OplusFeatureCache.getOrCreate(IOplusScrollManager.mDefault, new Object[0]);
    }
}
