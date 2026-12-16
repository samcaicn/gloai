package com.tencent.liteav.videoconsumer.consumer;

import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.utils.g;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface;
import com.tencent.liteav.videoconsumer.renderer.VideoRenderListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class j {
    public CustomHandler b;

    @NonNull
    public final IVideoReporter c;
    public VideoRenderInterface d;
    public VideoRenderInterface e;
    public VideoDecodeController f;
    public b g;
    public VideoRenderListener h;
    public DisplayTarget i;
    public final com.tencent.liteav.videobase.utils.g o;
    public final com.tencent.liteav.videoconsumer.renderer.g w;
    public String a = "VideoConsumer";
    private VideoRenderListener A = new VideoRenderListener() { // from class: com.tencent.liteav.videoconsumer.consumer.j.1
        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onFocusAtPoint(int i, int i2, int i3, int i4) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderFirstFrameOnView(int i, int i2) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderFrame(PixelFrame pixelFrame) {
            j jVar = j.this;
            jVar.a(pixelFrame);
            VideoRenderListener videoRenderListener = jVar.h;
            if (videoRenderListener != null) {
                videoRenderListener.onRenderFrame(pixelFrame);
            }
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderTargetSizeChanged(int i, int i2) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onZoom(float f) {
        }
    };
    private VideoRenderListener B = new VideoRenderListener() { // from class: com.tencent.liteav.videoconsumer.consumer.j.2
        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onFocusAtPoint(int i, int i2, int i3, int i4) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderFirstFrameOnView(int i, int i2) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderFrame(PixelFrame pixelFrame) {
            j.this.a(pixelFrame);
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onRenderTargetSizeChanged(int i, int i2) {
        }

        @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderListener
        public final void onZoom(float f) {
        }
    };
    public GLConstants.GLScaleType j = GLConstants.GLScaleType.CENTER_CROP;
    public Rotation k = Rotation.NORMAL;
    public boolean l = false;

    @NonNull
    public final com.tencent.liteav.videobase.utils.e m = new com.tencent.liteav.videobase.utils.e();
    public boolean n = false;
    public a p = a.STOPPED;
    public boolean q = false;
    public int r = 0;
    public int s = 0;
    public VideoDecoderDef.ConsumerScene t = VideoDecoderDef.ConsumerScene.UNKNOWN;
    public Object u = null;
    public final AtomicLong v = new AtomicLong(0);
    public final com.tencent.liteav.videobase.utils.k x = new com.tencent.liteav.videobase.utils.k(1);
    public final Runnable y = new Runnable() { // from class: com.tencent.liteav.videoconsumer.consumer.j.3
        @Override // java.lang.Runnable
        public final void run() {
            PixelFrame a2 = j.this.x.a();
            if (a2 != null) {
                j jVar = j.this;
                int width = a2.getWidth();
                int height = a2.getHeight();
                if (jVar.r != width || jVar.s != height) {
                    IVideoReporter iVideoReporter = jVar.c;
                    if (iVideoReporter != null) {
                        iVideoReporter.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_WIDTH, Integer.valueOf(width));
                        jVar.c.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_HEIGHT, Integer.valueOf(height));
                    }
                    jVar.r = width;
                    jVar.s = height;
                    jVar.c.notifyEvent(i.b.EVT_VIDEO_RENDER_RESOLUTION_CHANGE, "resolution change to " + width + "x" + height, new Object[0]);
                }
                for (VideoRenderInterface videoRenderInterface : jVar.a()) {
                    if (videoRenderInterface != null) {
                        videoRenderInterface.renderFrame(a2);
                    }
                }
                if (jVar.g != null) {
                    a2.getTimestamp();
                }
                a2.release();
            }
        }
    };
    public final VideoDecodeController.a z = new VideoDecodeController.a() { // from class: com.tencent.liteav.videoconsumer.consumer.j.4
        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void a(PixelFrame pixelFrame, long j) {
            if (pixelFrame != null) {
                j jVar = j.this;
                if (jVar.p != a.STARTED) {
                    return;
                }
                jVar.x.a(pixelFrame);
                j jVar2 = j.this;
                jVar2.a(jVar2.y, "onDecodeFrame", false);
            }
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void a(boolean z) {
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void b() {
            j.this.a(ae.a(this), "onRequestKeyFrame", false);
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void c() {
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void d() {
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void e() {
        }

        @Override // com.tencent.liteav.videoconsumer.decoder.ax
        public final void a() {
            j.this.a(ad.a(this), "onDecodeFailed", false);
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        STOPPED,
        STARTED,
        PAUSED
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface b {
    }

    public j(@NonNull IVideoReporter iVideoReporter) {
        this.c = iVideoReporter;
        this.a += hashCode();
        this.o = new com.tencent.liteav.videobase.utils.g("VideoConsumer", 1000, new g.a(this) { // from class: com.tencent.liteav.videoconsumer.consumer.k
            private final j a;

            {
                this.a = this;
            }

            @Override // com.tencent.liteav.videobase.utils.g.a
            public final void a(double d) {
                this.a.c.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_CONSUMER_RECEIVE_FPS, Double.valueOf(d));
            }
        });
        this.w = new com.tencent.liteav.videoconsumer.renderer.g(iVideoReporter);
    }

    public final void a(boolean z) {
        a(x.a(this, z), "Stop", false);
    }

    public final void a(VideoRenderInterface videoRenderInterface) {
        if (videoRenderInterface != null) {
            videoRenderInterface.start(videoRenderInterface instanceof com.tencent.liteav.videoconsumer.consumer.a ? this.A : this.B);
            videoRenderInterface.setDisplayView(this.i, true);
            videoRenderInterface.setRenderRotation(this.k);
            videoRenderInterface.setScaleType(this.j);
            videoRenderInterface.setHorizontalMirror(this.l);
        }
    }

    public final void a(PixelFrame pixelFrame) {
        if (pixelFrame != null) {
            this.v.getAndSet(pixelFrame.getTimestamp());
            com.tencent.liteav.videoconsumer.renderer.g gVar = this.w;
            long timestamp = pixelFrame.getTimestamp();
            int width = pixelFrame.getWidth();
            int height = pixelFrame.getHeight();
            gVar.b.a();
            if (width != gVar.c || height != gVar.d) {
                gVar.c = width;
                gVar.d = height;
                gVar.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_FRAME_WIDTH, Integer.valueOf(width));
                gVar.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_FRAME_HEIGHT, Integer.valueOf(height));
            }
            if (!gVar.f) {
                LiteavLog.i("VideoRenderStatistic", "rendered first frame!");
                gVar.a.notifyEvent(i.b.EVT_VIDEO_RENDER_FIRST_FRAME, "rendered first frame", new Object[0]);
                gVar.f = true;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gVar.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_FRAME, 0);
            gVar.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_FRAME_RENDER_PTS, Long.valueOf(timestamp));
            gVar.e.a(elapsedRealtime);
        }
    }

    public final void a(Runnable runnable, String str, boolean z) {
        CustomHandler customHandler = this.b;
        if (customHandler == null) {
            LiteavLog.w(this.a, "ignore runnable: ".concat(String.valueOf(str)));
        } else if (z) {
            customHandler.sendMessage(customHandler.obtainMessage(1, 0, 0, runnable));
        } else {
            customHandler.post(runnable);
        }
    }

    public final boolean a(@NonNull Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        Runnable runnable = (Runnable) obj;
        if (this.p != a.STOPPED) {
            runnable.run();
            return true;
        }
        this.m.a(runnable);
        return true;
    }

    public final List<VideoRenderInterface> a() {
        ArrayList arrayList = new ArrayList();
        VideoRenderInterface videoRenderInterface = this.d;
        if (videoRenderInterface != null) {
            arrayList.add(videoRenderInterface);
        }
        VideoRenderInterface videoRenderInterface2 = this.e;
        if (videoRenderInterface2 != null) {
            arrayList.add(videoRenderInterface2);
        }
        return arrayList;
    }
}
