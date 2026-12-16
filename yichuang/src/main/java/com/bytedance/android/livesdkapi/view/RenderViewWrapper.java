package com.bytedance.android.livesdkapi.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.livesdkapi.model.StrictMeasureData;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RenderViewWrapper implements IRenderView {
    private TextureView mTextureView;

    public void addRenderViewLayoutListener(IRenderView.LayoutListener layoutListener) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void addRenderViewMeasureListener(IRenderView.MeasureListener measureListener) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceHolder getSurfaceHolder() {
        return null;
    }

    public void removeRenderViewLayoutListener(IRenderView.LayoutListener layoutListener) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void removeRenderViewMeasureListener(IRenderView.MeasureListener measureListener) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setPlayerLogger(IPlayerLogger iPlayerLogger) {
    }

    public RenderViewWrapper(TextureView textureView) {
        this.mTextureView = textureView;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVideoSize(int i, int i2) {
        if (ZeusTransformUtils.instanceOf(this.mTextureView, TextureRenderView.class)) {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.mTextureView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setVideoSize(i, i2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setScaleType(int i) {
        if (ZeusTransformUtils.instanceOf(this.mTextureView, TextureRenderView.class)) {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.mTextureView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setScaleType(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getScaleType() {
        if (ZeusTransformUtils.instanceOf(this.mTextureView, TextureRenderView.class)) {
            return ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.mTextureView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getScaleType();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setStrictMeasureData(StrictMeasureData strictMeasureData) {
        if (ZeusTransformUtils.instanceOf(this.mTextureView, TextureRenderView.class)) {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.mTextureView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setStrictMeasureData(strictMeasureData);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void reset() {
        if (ZeusTransformUtils.instanceOf(this.mTextureView, TextureRenderView.class)) {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.mTextureView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reset();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVisibility(int i) {
        this.mTextureView.setVisibility(i);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public ViewGroup.LayoutParams getLayoutParams() {
        return this.mTextureView.getLayoutParams();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.mTextureView.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mTextureView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getVisibility() {
        return this.mTextureView.getVisibility();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public ViewParent getParent() {
        return this.mTextureView.getParent();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getWidth() {
        return this.mTextureView.getWidth();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getHeight() {
        return this.mTextureView.getHeight();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceTexture getSurfaceTexture() {
        return this.mTextureView.getSurfaceTexture();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public View getSelfView() {
        return this.mTextureView;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public Bitmap getBitmap() {
        TextureView textureView = this.mTextureView;
        if (textureView != null) {
            return textureView.getBitmap();
        }
        return null;
    }

    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.mTextureView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.wrapperContextForParams(surfaceTextureListener, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
