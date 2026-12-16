package com.tencent.liteav.videoconsumer.decoder;

import android.os.SystemClock;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import com.tencent.liteav.videoconsumer.decoder.au;
import com.tencent.liteav.videoconsumer.decoder.aw;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ag implements Runnable {
    private final VideoDecodeController a;
    private final long b;
    private final long c;

    private ag(VideoDecodeController videoDecodeController, long j, long j2) {
        this.a = videoDecodeController;
        this.b = j;
        this.c = j2;
    }

    public static Runnable a(VideoDecodeController videoDecodeController, long j, long j2) {
        return new ag(videoDecodeController, j, j2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController videoDecodeController = this.a;
        long j = this.b;
        long j2 = this.c;
        if (videoDecodeController.k) {
            videoDecodeController.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_FRAME, 0);
            d dVar = videoDecodeController.c;
            int i = dVar.q;
            if (i > 0) {
                dVar.q = i - 1;
            }
            if (dVar.l == 0) {
                LiteavLog.i(dVar.a, "decode first frame success");
            }
            dVar.l = j;
            dVar.t = 0;
            videoDecodeController.o.decrementAndGet();
            au auVar = videoDecodeController.d;
            auVar.e.a();
            au.a aVar = auVar.c;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = elapsedRealtime - aVar.d;
            aVar.f.add(Long.valueOf(j3));
            aVar.d = elapsedRealtime;
            if (!aVar.e.isEmpty()) {
                aVar.e.removeFirst();
            }
            if (elapsedRealtime - aVar.b >= TimeUnit.SECONDS.toMillis(1L)) {
                aVar.b = elapsedRealtime;
                Iterator<Long> it = aVar.f.iterator();
                long j4 = 0;
                while (it.hasNext()) {
                    j4 += it.next().longValue();
                }
                aVar.c = j4 / Math.max(aVar.f.size(), 1);
                aVar.f.clear();
            }
            au.this.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_COST, Long.valueOf(j3));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (aVar.a == 0) {
                aVar.a = elapsedRealtime2;
            }
            long j5 = aVar.a;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (elapsedRealtime2 >= j5 + timeUnit.toMillis(1L)) {
                aVar.a = elapsedRealtime2;
                long j6 = aVar.c;
                au auVar2 = au.this;
                if (auVar2.f == aw.a.HARDWARE) {
                    auVar2.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_HW_DECODE_TASK_COST, Long.valueOf(j6));
                } else {
                    auVar2.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_SW_DECODE_TASK_COST, Long.valueOf(j6));
                }
            }
            au.b bVar = auVar.d;
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bVar.b == 0) {
                bVar.b = elapsedRealtime3;
            }
            if (bVar.a == 0) {
                bVar.a = elapsedRealtime3;
            }
            if (elapsedRealtime3 > bVar.a + timeUnit.toMillis(1L) && elapsedRealtime3 > bVar.b + timeUnit.toMillis(2L)) {
                LiteavLog.e("DecodeSmoothStatistics", "frame interval [%d] > %d", Long.valueOf(elapsedRealtime3 - bVar.a), Long.valueOf(timeUnit.toMillis(1L)));
                bVar.b = elapsedRealtime3;
            }
            bVar.a = elapsedRealtime3;
            auVar.b();
            if (!auVar.g) {
                auVar.g = true;
                auVar.b.notifyEvent(i.b.EVT_VIDEO_DECODE_FIRST_FRAME_DECODED, "first frame decoded", new Object[0]);
                LiteavLog.d(auVar.a, "first frame decoded cost time: " + (SystemClock.elapsedRealtime() - auVar.h) + ", before decode first frame received: " + auVar.i);
            }
            PixelFrame a = videoDecodeController.p.a();
            if (a != null) {
                if (videoDecodeController.j != null && videoDecodeController.l()) {
                    if (a.getGLContext() == null) {
                        a.setGLContext(videoDecodeController.j.c());
                    }
                    videoDecodeController.r.a(a.getWidth(), a.getHeight());
                    videoDecodeController.r.a(a);
                    VideoDecodeController.a aVar2 = videoDecodeController.h;
                    if (aVar2 != null) {
                        aVar2.a(a, j2);
                    }
                    a.release();
                    return;
                }
                a.release();
            }
        }
    }
}
