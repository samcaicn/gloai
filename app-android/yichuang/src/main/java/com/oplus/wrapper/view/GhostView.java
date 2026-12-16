package com.oplus.wrapper.view;

import android.graphics.Matrix;
import android.view.ViewParent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GhostView {
    private final android.view.GhostView mGhostView;

    public GhostView(android.view.GhostView ghostView) {
        this.mGhostView = ghostView;
    }

    public static void calculateMatrix(android.view.View view, android.view.ViewGroup host, Matrix matrix) {
        android.view.GhostView.calculateMatrix(view, host, matrix);
    }

    public static GhostView addGhost(android.view.View view, android.view.ViewGroup viewGroup, Matrix matrix) {
        return new GhostView(android.view.GhostView.addGhost(view, viewGroup, matrix));
    }

    public static void removeGhost(android.view.View view) {
        android.view.GhostView.removeGhost(view);
    }

    public void setMatrix(Matrix matrix) {
        this.mGhostView.setMatrix(matrix);
    }

    public void setAnimationMatrix(Matrix matrix) {
        this.mGhostView.setAnimationMatrix(matrix);
    }

    public Matrix getAnimationMatrix() {
        return this.mGhostView.getAnimationMatrix();
    }

    public void setVisibility(int visibility) {
        this.mGhostView.setVisibility(visibility);
    }

    public int getVisibility() {
        return this.mGhostView.getVisibility();
    }

    public static GhostView getGhost(android.view.View view) {
        return new GhostView(android.view.GhostView.getGhost(view));
    }

    public ViewParent getParent() {
        return this.mGhostView.getParent();
    }

    public boolean isAttachedToWindow() {
        return this.mGhostView.isAttachedToWindow();
    }

    public void setAlpha(float alpha) {
        this.mGhostView.setAlpha(alpha);
    }
}
