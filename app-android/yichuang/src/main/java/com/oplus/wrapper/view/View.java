package com.oplus.wrapper.view;

import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class View {
    public static final int DRAG_FLAG_REQUEST_SURFACE_FOR_RETURN_ANIMATION = getDragFlagRequestSurfaceForReturnAnimation();
    private final android.view.View mView;

    public View(android.view.View view) {
        this.mView = view;
    }

    public boolean isVisibleToUser() {
        return this.mView.isVisibleToUser();
    }

    public boolean requestAccessibilityFocus() {
        return this.mView.requestAccessibilityFocus();
    }

    public boolean isLayoutRtl() {
        return this.mView.isLayoutRtl();
    }

    public ViewRootImpl getViewRootImpl() {
        android.view.ViewRootImpl viewRootImpl = this.mView.getViewRootImpl();
        if (viewRootImpl == null) {
            return null;
        }
        return new ViewRootImpl(viewRootImpl);
    }

    public void notifyViewAccessibilityStateChangedIfNeeded(int changeType) {
        this.mView.notifyViewAccessibilityStateChangedIfNeeded(changeType);
    }

    public void onMovedToDisplay(int displayId, Configuration config) {
        this.mView.onMovedToDisplay(displayId, config);
    }

    public void clearAccessibilityFocus() {
        this.mView.clearAccessibilityFocus();
    }

    public final boolean hasIdentityMatrix() {
        return this.mView.hasIdentityMatrix();
    }

    public final Matrix getInverseMatrix() {
        return this.mView.getInverseMatrix();
    }

    public int[] getLocationOnScreen() {
        return this.mView.getLocationOnScreen();
    }

    public int getPrivateFlags() {
        return this.mView.mPrivateFlags;
    }

    public void setPrivateFlags(int privateFlags) {
        this.mView.mPrivateFlags = privateFlags;
    }

    public boolean isForegroundInsidePadding() {
        return this.mView.isForegroundInsidePadding();
    }

    private static int getDragFlagRequestSurfaceForReturnAnimation() {
        return 2048;
    }

    public void getBoundsOnScreen(Rect outRect) {
        this.mView.getBoundsOnScreen(outRect);
    }

    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        return this.mView.createAccessibilityNodeInfo();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class AccessibilityDelegate {
        private final View.AccessibilityDelegate mAccessibilityDelegate;

        public AccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
            this.mAccessibilityDelegate = accessibilityDelegate;
        }

        public AccessibilityNodeInfo createAccessibilityNodeInfo(android.view.View host) {
            return this.mAccessibilityDelegate.createAccessibilityNodeInfo(host);
        }
    }
}
