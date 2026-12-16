package com.oplus.wrapper.view;

import android.graphics.Matrix;
import android.os.IBinder;
import android.view.SurfaceControl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceControl {
    private final android.view.SurfaceControl mSurfaceControl;

    public SurfaceControl(android.view.SurfaceControl surfaceControl) {
        this.mSurfaceControl = surfaceControl;
    }

    public SurfaceControl(android.view.SurfaceControl other, String callsite) {
        this.mSurfaceControl = new android.view.SurfaceControl(other, callsite);
    }

    public int getWidth() {
        return this.mSurfaceControl.getWidth();
    }

    public int getHeight() {
        return this.mSurfaceControl.getHeight();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Transaction {
        private final SurfaceControl.Transaction mTransaction;

        public Transaction(SurfaceControl.Transaction transaction) {
            this.mTransaction = transaction;
        }

        @Deprecated
        public SurfaceControl.Transaction setBackgroundBlurRadius(android.view.SurfaceControl sc, int radius) {
            return this.mTransaction.setBackgroundBlurRadius(sc, radius);
        }

        public Transaction setBackgroundBlurRadiusNew(android.view.SurfaceControl sc, int radius) {
            this.mTransaction.setBackgroundBlurRadius(sc, radius);
            return this;
        }

        public Transaction hide(android.view.SurfaceControl sc) {
            this.mTransaction.hide(sc);
            return this;
        }

        public Transaction remove(android.view.SurfaceControl sc) {
            this.mTransaction.remove(sc);
            return this;
        }

        public Transaction show(android.view.SurfaceControl sc) {
            this.mTransaction.show(sc);
            return this;
        }

        public SurfaceControl.Transaction getTransaction() {
            return this.mTransaction;
        }

        public Transaction setMatrix(android.view.SurfaceControl sc, float dsdx, float dtdx, float dtdy, float dsdy) {
            this.mTransaction.setMatrix(sc, dsdx, dtdx, dtdy, dsdy);
            return this;
        }

        public Transaction setMatrix(android.view.SurfaceControl sc, Matrix matrix, float[] float9) {
            this.mTransaction.setMatrix(sc, matrix, float9);
            return this;
        }

        public Transaction setColor(android.view.SurfaceControl sc, float[] color) {
            this.mTransaction.setColor(sc, color);
            return this;
        }

        public Transaction setRelativeLayer(android.view.SurfaceControl sc, android.view.SurfaceControl relativeTo, int z) {
            this.mTransaction.setRelativeLayer(sc, relativeTo, z);
            return this;
        }

        public Transaction setCornerRadius(android.view.SurfaceControl sc, float cornerRadius) {
            this.mTransaction.setCornerRadius(sc, cornerRadius);
            return this;
        }

        public Transaction setAnimationTransaction() {
            this.mTransaction.setAnimationTransaction();
            return this;
        }

        public Transaction setFrameTimelineVsync(long frameTimelineVsyncId) {
            this.mTransaction.setFrameTimelineVsync(frameTimelineVsyncId);
            return this;
        }

        public static void setDefaultApplyToken(IBinder token) {
            SurfaceControl.Transaction.setDefaultApplyToken(token);
        }

        public static IBinder getDefaultApplyToken() {
            return SurfaceControl.Transaction.getDefaultApplyToken();
        }

        public Transaction setShadowRadius(android.view.SurfaceControl sc, float shadowRadius) {
            this.mTransaction.setShadowRadius(sc, shadowRadius);
            return this;
        }

        public Transaction setEarlyWakeupStart() {
            this.mTransaction.setEarlyWakeupStart();
            return this;
        }

        public Transaction setEarlyWakeupEnd() {
            this.mTransaction.setEarlyWakeupEnd();
            return this;
        }

        public Transaction setBlurRegions(android.view.SurfaceControl sc, float[][] regions) {
            this.mTransaction.setBlurRegions(sc, regions);
            return this;
        }

        public Transaction setSmoothCornerRadius(android.view.SurfaceControl sc, float cornerRadius, float weight) {
            this.mTransaction.setCornerRadiusExt(sc, cornerRadius, weight);
            return this;
        }

        public Transaction setShadowParams(android.view.SurfaceControl sc, float shadowRadius, float offsetX, float offsetY, float spotAlpha) {
            this.mTransaction.setShadowParams(sc, shadowRadius, offsetX, offsetY, spotAlpha);
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private final SurfaceControl.Builder mBuilder;

        public Builder() {
            this.mBuilder = new SurfaceControl.Builder();
        }

        public Builder(SurfaceSession surfaceSession) {
            this.mBuilder = new SurfaceControl.Builder(surfaceSession.getSurfaceSession());
        }

        public Builder setCallsite(String callsite) {
            this.mBuilder.setCallsite(callsite);
            return this;
        }

        public Builder setContainerLayer() {
            this.mBuilder.setContainerLayer();
            return this;
        }

        public SurfaceControl.Builder getBuilder() {
            return this.mBuilder;
        }

        public SurfaceControl.Builder setEffectLayer() {
            return this.mBuilder.setEffectLayer();
        }
    }
}
