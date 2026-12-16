package com.tencent.liteav.videoconsumer.decoder;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.decoder.aw;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class d {
    public float B;
    public String a;

    @NonNull
    public final InterfaceC0021d b;

    @NonNull
    public final IVideoReporter c;
    public boolean e;
    public boolean f;
    public aw.a h;
    public e j;
    public long k;
    public long l;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public int t;
    public boolean u;
    public long z;

    @NonNull
    public final SpsInfo d = new SpsInfo();
    public VideoDecodeController.DecodeStrategy g = VideoDecodeController.DecodeStrategy.a;
    public boolean i = false;
    public int m = 8;
    public int n = 6;
    public int s = 0;
    public boolean v = false;
    public boolean w = true;
    public boolean x = false;
    public VideoDecoderDef.ConsumerScene y = VideoDecoderDef.ConsumerScene.UNKNOWN;
    public final com.tencent.liteav.base.b.a A = new com.tencent.liteav.base.b.a(1000);
    public long C = 0;
    public long D = 0;
    public int E = 0;
    public boolean F = false;

    /* renamed from: com.tencent.liteav.videoconsumer.decoder.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.SWITCH_TO_SOFTWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.SWITCH_TO_HARDWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.RESTART_DECODER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.CONTINUE_DECODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        b a(EncodedVideoFrame encodedVideoFrame);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        public final c a;
        public final e b;

        public b(c cVar, e eVar) {
            this.a = cVar;
            this.b = eVar;
            if (cVar != c.SWITCH_TO_HARDWARE && cVar != c.SWITCH_TO_SOFTWARE && eVar != e.NONE) {
                throw new RuntimeException("SwitchReason must be NONE.)");
            }
        }

        public final String toString() {
            return "CheckResult{instruction=" + this.a + ", reason=" + this.b + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum c {
        CONTINUE_DECODE(0),
        DROP_FRAME(1),
        RESTART_DECODER(2),
        SWITCH_TO_HARDWARE(3),
        SWITCH_TO_SOFTWARE(3),
        REQUEST_KEY_FRAME(4),
        REPORT_DECODE_ERROR(5);

        private final int mPriority;

        c(int i) {
            this.mPriority = i;
        }
    }

    /* renamed from: com.tencent.liteav.videoconsumer.decoder.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0021d {
        SpsInfo a(boolean z, ByteBuffer byteBuffer);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum e {
        NONE(0),
        RPS_MODE_UPDATED(1),
        SVC_MODE_UPDATED(2),
        HARDWARE_DECODER_ABNORMAL(3),
        LOW_RESOLUTION(4),
        DECODE_ERROR(5),
        OTHERS_DO_NOT_SUPPORT_H265(6),
        AV1_SUPPORT(7);

        public final int mPriority;

        e(int i2) {
            this.mPriority = i2;
        }
    }

    public d(@NonNull InterfaceC0021d interfaceC0021d, @NonNull IVideoReporter iVideoReporter, boolean z, boolean z2) {
        this.a = "DecoderSupervisor";
        this.b = interfaceC0021d;
        this.c = iVideoReporter;
        this.e = z;
        this.f = z2;
        String str = this.a + "_" + hashCode();
        this.a = str;
        LiteavLog.i(str, "mIsSW265Supported:" + z + ",mIsHW265Supported:" + z2);
        b();
    }

    public final boolean a(EncodedVideoFrame encodedVideoFrame) {
        if (encodedVideoFrame.isH265() && !this.f) {
            return false;
        }
        VideoDecodeController.DecodeStrategy decodeStrategy = this.g;
        return decodeStrategy == VideoDecodeController.DecodeStrategy.c || decodeStrategy == VideoDecodeController.DecodeStrategy.a || decodeStrategy == VideoDecodeController.DecodeStrategy.b;
    }

    public final boolean b(EncodedVideoFrame encodedVideoFrame) {
        if (encodedVideoFrame.isH265() && !this.e) {
            return false;
        }
        VideoDecodeController.DecodeStrategy decodeStrategy = this.g;
        return decodeStrategy == VideoDecodeController.DecodeStrategy.d || decodeStrategy == VideoDecodeController.DecodeStrategy.a || decodeStrategy == VideoDecodeController.DecodeStrategy.b;
    }

    public final void a() {
        this.c.notifyError(i.a.ERR_VIDEO_NO_AVAILABLE_HEVC_DECODERS, "no available hevc decoders", new Object[0]);
    }

    public final void b() {
        this.t = 0;
        this.u = false;
        this.o = false;
        this.q = 0;
        this.C = 0L;
        this.r = false;
        this.d.set(new SpsInfo());
        this.l = 0L;
        this.k = 0L;
        this.p = 0;
        this.h = null;
        this.j = e.NONE;
        this.s = 0;
        this.B = 0.0f;
        this.z = 0L;
        this.F = false;
        this.A.a = SystemClock.elapsedRealtime();
    }
}
