package com.bytedance.android.livesdkapi.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class KeepSurfaceTextureRenderView extends TextureRenderView {
    private static final String TAG = "KeepSurfaceTextureRenderView";
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView.SurfaceTextureListener mSurfaceTextureListener;
    private boolean mTextureAvailable;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldForceToKeepSurface() {
        return false;
    }

    public KeepSurfaceTextureRenderView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public KeepSurfaceTextureRenderView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public KeepSurfaceTextureRenderView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        init();
    }

    private void init() {
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.bytedance.android.livesdkapi.view.KeepSurfaceTextureRenderView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                KeepSurfaceTextureRenderView.this.releaseSurface();
                if (KeepSurfaceTextureRenderView.this.mSurfaceTexture == null) {
                    KeepSurfaceTextureRenderView.this.mSurfaceTexture = surfaceTexture;
                    KeepSurfaceTextureRenderView.this.mSurface = new Surface(KeepSurfaceTextureRenderView.this.mSurfaceTexture);
                }
                KeepSurfaceTextureRenderView.this.mTextureAvailable = true;
                if (KeepSurfaceTextureRenderView.this.mSurfaceTextureListener != null) {
                    KeepSurfaceTextureRenderView.this.mSurfaceTextureListener.onSurfaceTextureAvailable(KeepSurfaceTextureRenderView.this.mSurfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                if (KeepSurfaceTextureRenderView.this.mSurfaceTextureListener != null) {
                    KeepSurfaceTextureRenderView.this.mSurfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                boolean z = false;
                KeepSurfaceTextureRenderView.this.mTextureAvailable = false;
                if (((KeepSurfaceTextureRenderView.this.mSurfaceTextureListener != null && KeepSurfaceTextureRenderView.this.mSurfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) || KeepSurfaceTextureRenderView.this.mSurfaceTextureListener == null) && !KeepSurfaceTextureRenderView.this.shouldForceToKeepSurface()) {
                    z = true;
                }
                if (z) {
                    KeepSurfaceTextureRenderView.this.releaseSurface();
                }
                return z;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                if (KeepSurfaceTextureRenderView.this.mSurfaceTextureListener != null) {
                    KeepSurfaceTextureRenderView.this.mSurfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }
        });
    }

    public void resume() {
        Surface surface;
        if (this.mSurfaceTexture != null && (surface = this.mSurface) != null && surface.isValid()) {
            if (this.mTextureAvailable) {
                return;
            }
            if (this.mSurfaceTexture != getSurfaceTexture()) {
                try {
                    if (Build.VERSION.SDK_INT >= 16) {
                        setSurfaceTexture(this.mSurfaceTexture);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.mTextureAvailable = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(this.mSurfaceTexture, getWidth(), getHeight());
                    return;
                }
                return;
            }
            releaseSurface(!shouldForceToKeepSurface());
            return;
        }
        releaseSurface(!shouldForceToKeepSurface());
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            resume();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.TextureRenderView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (shouldForceToKeepSurface()) {
            releaseSurface();
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.mSurfaceTextureListener = (TextureView.SurfaceTextureListener) ZeusTransformUtils.wrapperContextForParams(surfaceTextureListener, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseSurface() {
        releaseSurface(true);
    }

    private void releaseSurface(boolean z) {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null && z) {
            surfaceTexture.release();
            this.mSurfaceTexture = null;
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
    }

    public boolean isTextureAvailable() {
        return this.mTextureAvailable;
    }
}
