package com.lynx.tasm.behavior.ui;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.a_;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class UIGroup<T extends ViewGroup> extends LynxUI<T> implements a, g {
    private int mCurrentDrawIndex;
    private LynxBaseUI mCurrentDrawUI;
    private h mDrawingOrderHelper;
    private boolean mIsInsertViewCalled;
    private Rect mOverflowClipRect;
    private static WeakHashMap<View, Integer> mZIndexHash = new WeakHashMap<>();
    private static final float[] mEventCoords = new float[2];
    private static final PointF mTempPoint = new PointF();
    private static final float[] mMatrixTransformCoords = new float[2];
    private static final Matrix mInverseMatrix = new Matrix();

    @Override // com.lynx.tasm.behavior.ui.a
    public void afterDrawChild(Canvas canvas, View view, long j) {
    }

    public boolean enableAutoClipRadius() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return false;
    }

    public boolean isInsertViewCalled() {
        return this.mIsInsertViewCalled;
    }

    public UIGroup(j jVar) {
        this((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public UIGroup(j jVar, Object obj) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj);
        this.mCurrentDrawIndex = 0;
        this.mCurrentDrawUI = this.mDrawHead;
        this.mOverflowClipRect = new Rect();
        this.mIsInsertViewCalled = false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        this.mDrawingOrderHelper = new h((ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (ZeusTransformUtils.instanceOf(this.mView, a.InterfaceC0156a.class)) {
            ((a.InterfaceC0156a) ZeusTransformUtils.preCheckCast(this.mView, a.InterfaceC0156a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).bindDrawChildHook(this);
        }
    }

    public View getRealParentView() {
        return this.mView;
    }

    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        lynxBaseUI.setOffsetDescendantRectToLynxView(getOffsetDescendantRectToLynxView());
        this.mChildren.add(i, lynxBaseUI);
        lynxBaseUI.setParent(this);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        onInsertChild(lynxBaseUI, i);
        this.mIsInsertViewCalled = true;
    }

    public void insertView(LynxUI lynxUI) {
        int i = -1;
        for (LynxBaseUI lynxBaseUI = this.mDrawHead; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
                i++;
            }
            if (lynxBaseUI == lynxUI) {
                break;
            }
        }
        if (lynxUI.mView.getParent() != null && ZeusTransformUtils.instanceOf(lynxUI.mView.getParent(), ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast((ViewGroup) ZeusTransformUtils.preCheckCast(lynxUI.mView.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(lynxUI.mView);
            onRemoveChildUI(lynxUI);
        }
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(lynxUI.mView, i);
        onAddChildUI(lynxUI, i);
    }

    public boolean onRemoveChild(LynxBaseUI lynxBaseUI) {
        if (!this.mChildren.remove(lynxBaseUI)) {
            return false;
        }
        lynxBaseUI.setParent(null);
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        if (onRemoveChild(lynxBaseUI)) {
            removeView(lynxBaseUI);
        }
    }

    public void removeView(LynxBaseUI lynxBaseUI) {
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mView);
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIList.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(((UIList) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d());
            }
            onRemoveChildUI((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        invalidate();
    }

    public void removeAll() {
        for (LynxBaseUI lynxBaseUI = this.mDrawHead; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            lynxBaseUI.setDrawParent(null);
        }
        this.mDrawHead = null;
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent(null);
        }
        this.mChildren.clear();
        if (this.mView != 0) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllViews();
        }
    }

    public void measureChildren() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).measure();
        }
    }

    public void layoutChildren() {
        for (int i = 0; i < this.mChildren.size(); i++) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!needCustomLayout()) {
                if (!lynxBaseUI.isFlatten()) {
                    ((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout();
                } else {
                    ((LynxFlattenUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFlattenUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(lynxBaseUI.getOriginLeft(), lynxBaseUI.getOriginTop(), null);
                }
            } else if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIGroup.class)) {
                ((UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layoutChildren();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        if (((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLayoutRequested()) {
            measureChildren();
            super.measure();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        if (((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLayoutRequested()) {
            super.layout();
            layoutChildren();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.a
    public void beforeDispatchDraw(Canvas canvas) {
        Path f;
        int i;
        this.mCurrentDrawUI = this.mDrawHead;
        int i2 = 0;
        this.mCurrentDrawIndex = 0;
        if (getClipToRadius() || (this.mContext.b() && this.mOverflow == 0 && enableAutoClipRadius())) {
            BackgroundDrawable c = getLynxBackground() != null ? getLynxBackground().c() : null;
            if (c != null && ZeusTransformUtils.instanceOf(c, BackgroundDrawable.class) && (f = ((BackgroundDrawable) ZeusTransformUtils.preCheckCast(c, BackgroundDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f()) != null) {
                canvas.clipPath(f);
            }
        }
        if (Build.VERSION.SDK_INT >= 18 || getOverflow() == 3) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        DisplayMetrics c2 = this.mContext.c();
        if ((getOverflow() & 1) != 0) {
            i = 0 - c2.widthPixels;
            width += c2.widthPixels * 2;
        } else {
            i = 0;
        }
        if ((getOverflow() & 2) != 0) {
            i2 = 0 - c2.heightPixels;
            height += c2.heightPixels * 2;
        }
        this.mOverflowClipRect.set(i, i2, width + i, height + i2);
        canvas.clipRect(this.mOverflowClipRect);
    }

    @Override // com.lynx.tasm.behavior.ui.a
    public void afterDispatchDraw(Canvas canvas) {
        for (LynxBaseUI lynxBaseUI = this.mCurrentDrawUI; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (lynxBaseUI.isFlatten() && !ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class)) {
                drawChild((LynxFlattenUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFlattenUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), canvas);
            }
        }
    }

    private Rect drawFlattenUIBefore(Canvas canvas, View view, long j) {
        for (LynxBaseUI lynxBaseUI = this.mCurrentDrawUI; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (!lynxBaseUI.isFlatten()) {
                if (((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView() == view) {
                    Rect bound = lynxBaseUI.getBound();
                    this.mCurrentDrawUI = lynxBaseUI.mNextDrawUI;
                    return bound;
                }
            } else if (lynxBaseUI.isFlatten()) {
                drawChild((LynxFlattenUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFlattenUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), canvas);
            }
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.a
    public Rect beforeDrawChild(Canvas canvas, View view, long j) {
        return drawFlattenUIBefore(canvas, view, j);
    }

    @Override // com.lynx.tasm.behavior.ui.a
    public int getChildDrawingOrder(int i, int i2) {
        h hVar = this.mDrawingOrderHelper;
        return hVar != null ? hVar.a(i, i2) : i2;
    }

    @Override // com.lynx.tasm.behavior.ui.a
    public boolean hasOverlappingRendering() {
        return hasOverlappingRenderingEnabled();
    }

    public void drawChild(LynxFlattenUI lynxFlattenUI, Canvas canvas) {
        Rect bound = lynxFlattenUI.getBound();
        if (bound == null) {
            lynxFlattenUI.a(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(bound);
        lynxFlattenUI.a(canvas);
        canvas.restore();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).destroy();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        dispatchOnAttach();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        dispatchOnDetach();
    }

    public void dispatchOnAttach() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onAttach();
        }
    }

    public void dispatchOnDetach() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getIndex(LynxBaseUI lynxBaseUI) {
        return this.mChildren.indexOf(lynxBaseUI);
    }

    public int getChildCount() {
        return this.mChildren.size();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI getChildAt(int i) {
        return (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.lynx.tasm.behavior.a_.a findUIWithCustomLayout(float f, float f2, UIGroup uIGroup) {
        HashMap hashMap = new HashMap();
        for (int childCount = uIGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            LynxBaseUI childAt = uIGroup.getChildAt(childCount);
            if (ZeusTransformUtils.instanceOf(childAt, UIShadowProxy.class)) {
                childAt = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(childAt, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            if (ZeusTransformUtils.instanceOf(childAt, LynxUI.class)) {
                hashMap.put(((LynxUI) ZeusTransformUtils.preCheckCast(childAt, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), (LynxUI) ZeusTransformUtils.preCheckCast(childAt, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                LLog.a(new RuntimeException("ui that need custom layout should not have flatten child!"));
            }
        }
        float[] fArr = {f, f2};
        LynxUI findTouchTargetOnViewChian = findTouchTargetOnViewChian(fArr, (ViewGroup) ZeusTransformUtils.preCheckCast(uIGroup.getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), hashMap);
        if (findTouchTargetOnViewChian == null) {
            return uIGroup;
        }
        if (findTouchTargetOnViewChian.needCustomLayout() && ZeusTransformUtils.instanceOf(findTouchTargetOnViewChian, UIGroup.class)) {
            return ((UIGroup) ZeusTransformUtils.preCheckCast(findTouchTargetOnViewChian, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findUIWithCustomLayout(fArr[0], fArr[1], (UIGroup) ZeusTransformUtils.preCheckCast(findTouchTargetOnViewChian, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return findTouchTargetOnViewChian.hitTest(fArr[0] + findTouchTargetOnViewChian.getScrollX(), fArr[1] + findTouchTargetOnViewChian.getScrollY());
    }

    private static LynxUI findTouchTargetOnViewChian(float[] fArr, ViewGroup viewGroup, Map<View, LynxUI> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxUI lynxUI = null;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            PointF pointF = mTempPoint;
            if (isTransformedTouchPointInView(fArr[0], fArr[1], viewGroup, childAt, pointF)) {
                float f = fArr[0];
                float f2 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                if (map2.containsKey(childAt)) {
                    lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(map2.get(childAt), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } else if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                    lynxUI = findTouchTargetOnViewChian(fArr, (ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), map2);
                }
                if (lynxUI != null) {
                    return lynxUI;
                }
                fArr[0] = f;
                fArr[1] = f2;
            }
        }
        return lynxUI;
    }

    private static boolean isTransformedTouchPointInView(float f, float f2, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f2 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = mMatrixTransformCoords;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = mInverseMatrix;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            scrollX = fArr[0];
            scrollY = fArr[1];
        }
        if (scrollX < 0.0f || scrollX >= view.getRight() - view.getLeft() || scrollY < 0.0f || scrollY >= view.getBottom() - view.getTop()) {
            return false;
        }
        pointF.set(scrollX, scrollY);
        return true;
    }

    private void onAddChildUI(LynxUI lynxUI, int i) {
        if (ENABLE_ZINDEX) {
            this.mDrawingOrderHelper.a(lynxUI.getView());
            setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.a());
        }
    }

    private void onRemoveChildUI(LynxUI lynxUI) {
        if (ENABLE_ZINDEX) {
            this.mDrawingOrderHelper.b(lynxUI.getView());
            setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.a());
        }
    }

    public static void setViewZIndex(View view, int i) {
        mZIndexHash.put(view, Integer.valueOf(i));
    }

    public static Integer getViewZIndex(View view) {
        return (Integer) ZeusTransformUtils.preCheckCast(mZIndexHash.get(view), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void updateDrawingOrder() {
        this.mDrawingOrderHelper.update();
        setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.a());
        invalidate();
    }

    private void setChildrenDrawingOrderEnabledHelper(boolean z) {
        if (ZeusTransformUtils.instanceOf(this.mView, com.lynx.tasm.behavior.ui.view.a.class)) {
            ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setChildrenDrawingOrderEnabled(z);
        } else if (ZeusTransformUtils.instanceOf(this.mView, UIBody.a.class)) {
            ((UIBody.a) ZeusTransformUtils.preCheckCast(this.mView, UIBody.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setChildrenDrawingOrderEnabled(z);
        }
    }
}
