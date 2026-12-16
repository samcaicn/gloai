package com.tencent.liteav.videoconsumer.decoder;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.utils.g;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.decoder.aw;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class au {

    @NonNull
    public final IVideoReporter b;

    @NonNull
    public final a c;

    @NonNull
    public final b d;
    public aw.a f;
    public boolean g;
    public String a = "VideoDecodeControllerStatistics";
    public long h = 0;
    public long i = 0;
    private boolean k = false;
    public long j = 0;
    private long l = 0;

    @NonNull
    public final com.tencent.liteav.videobase.utils.g e = new com.tencent.liteav.videobase.utils.g("videoDecoder", 1000, new g.a(this) { // from class: com.tencent.liteav.videoconsumer.decoder.av
        private final au a;

        {
            this.a = this;
        }

        @Override // com.tencent.liteav.videobase.utils.g.a
        public final void a(double d) {
            this.a.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_FRAMERATE, Double.valueOf(d));
        }
    });

    public au(@NonNull IVideoReporter iVideoReporter) {
        byte b2 = 0;
        this.b = iVideoReporter;
        this.c = new a(this, b2);
        this.d = new b(b2);
        this.a += "_" + hashCode();
        a();
    }

    public final void a() {
        this.c.a();
        this.d.a();
        this.e.b();
        this.g = false;
        this.f = null;
        this.g = false;
        this.k = false;
        this.i = 0L;
    }

    public final void b() {
        if (this.l == 0) {
            this.l = SystemClock.elapsedRealtime();
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.l + TimeUnit.SECONDS.toMillis(1L) < elapsedRealtime) {
            this.l = elapsedRealtime;
            this.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_ERROR, Long.valueOf(this.j));
            this.j = 0L;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        public long a;
        public long b;

        private b() {
            this.a = 0L;
            this.b = 0L;
        }

        public final void a() {
            this.b = 0L;
            this.a = 0L;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class a {
        public long a;
        public long b;
        public long c;
        public long d;
        public final Deque<Long> e;
        public final List<Long> f;

        private a() {
            this.a = 0L;
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
            this.e = new LinkedList();
            this.f = new ArrayList();
        }

        public final void a() {
            this.a = 0L;
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
            this.e.clear();
            this.f.clear();
        }

        public final void a(long j) {
            if (this.e.isEmpty()) {
                this.d = SystemClock.elapsedRealtime();
            }
            this.e.addLast(Long.valueOf(j));
        }

        public /* synthetic */ a(au auVar, byte b) {
            this();
        }
    }

    public final void a(EncodedVideoFrame encodedVideoFrame) {
        if (!this.k && encodedVideoFrame.isIDRFrame()) {
            this.h = SystemClock.elapsedRealtime();
            this.k = true;
            this.b.notifyEvent(i.b.EVT_VIDEO_DECODE_START_DECODE_FIRST_FRAME, "Start decode first frame", new Object[0]);
            LiteavLog.d(this.a, "received first I frame.");
        }
        if (!this.g) {
            this.i++;
        }
        this.c.a(encodedVideoFrame.pts);
    }

    public final void a(aw.a aVar, CodecType codecType) {
        this.f = aVar;
        if (codecType == CodecType.H265 && aVar == aw.a.SOFTWARE) {
            aVar = aw.a.CUSTOM;
        }
        this.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_TYPE, new VideoDecoderDef.DecoderProperty(aVar, codecType));
    }
}
