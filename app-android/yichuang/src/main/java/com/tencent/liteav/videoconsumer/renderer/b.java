package com.tencent.liteav.videoconsumer.renderer;

import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final a a;
    private final DisplayTarget b;

    private b(a aVar, DisplayTarget displayTarget) {
        this.a = aVar;
        this.b = displayTarget;
    }

    public static Runnable a(a aVar, DisplayTarget displayTarget) {
        return new b(aVar, displayTarget);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        DisplayTarget displayTarget = this.b;
        if (displayTarget == null) {
            if (aVar.a()) {
                if (aVar.e.getType() == DisplayTarget.a.SURFACE) {
                    aVar.a((Surface) null);
                } else if (aVar.e.getType() == DisplayTarget.a.SURFACEVIEW) {
                    aVar.a((SurfaceView) null);
                } else if (aVar.e.getType() == DisplayTarget.a.TEXTUREVIEW) {
                    aVar.b(null);
                } else if (aVar.e.getType() == DisplayTarget.a.TXCLOUDVIEW) {
                    aVar.e();
                    aVar.b();
                    aVar.c();
                }
                aVar.e = null;
                return;
            }
            return;
        }
        if (displayTarget.getType() == DisplayTarget.a.SURFACEVIEW) {
            aVar.a(displayTarget.getSurfaceView());
            aVar.e = displayTarget;
            return;
        }
        if (displayTarget.getType() == DisplayTarget.a.TEXTUREVIEW) {
            aVar.b(displayTarget.getTextureView());
            aVar.e = displayTarget;
            return;
        }
        if (displayTarget.getType() == DisplayTarget.a.SURFACE) {
            aVar.a(displayTarget.getSurface());
            aVar.a(displayTarget.getWidth(), displayTarget.getHeight());
            aVar.e = displayTarget;
            return;
        }
        if (displayTarget.getType() == DisplayTarget.a.TXCLOUDVIEW) {
            TXCloudVideoView tXCloudVideoView = displayTarget.getTXCloudVideoView();
            if (tXCloudVideoView != null) {
                DisplayTarget displayTarget2 = new DisplayTarget(displayTarget);
                SurfaceView surfaceView = tXCloudVideoView.getSurfaceView();
                TextureView videoView = tXCloudVideoView.getVideoView();
                if (surfaceView != null) {
                    displayTarget2.setSurfaceView(surfaceView);
                    aVar.a(surfaceView);
                } else if (videoView != null) {
                    displayTarget2.setTextureView(videoView);
                    aVar.b(videoView);
                } else {
                    LiteavLog.e("VideoRenderer.DisplayViewWrapper", "surfaceView and textureView is null.");
                }
                aVar.e = displayTarget2;
                return;
            }
            if (aVar.a()) {
                aVar.e();
                aVar.b();
                aVar.c();
            }
            aVar.e = displayTarget;
        }
    }
}
