package com.ss.bytertc.engine;

import com.ss.bytertc.engine.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InternalVideoStreamDescription.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    public int a;
    public int b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f920d;

    /* renamed from: e, reason: collision with root package name */
    public b f921e;

    /* renamed from: f, reason: collision with root package name */
    public a f922f;

    /* compiled from: InternalVideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        VIDEO_STREAM_SCALE_MODE_AUTO(0),
        VIDEO_STREAM_SCALE_MODE_STRETCH(1),
        VIDEO_STREAM_SCALE_FIT_WITH_CROPPING(2),
        VIDEO_STREAM_SCALE_FIT_WITH_FILLING(3);


        /* renamed from: e, reason: collision with root package name */
        private int f931e;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.f931e = i;
        }
    }

    /* compiled from: InternalVideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        VIDEO_ENCODER_PREFERENCE_DISABLED(0),
        VIDEO_ENCODER_PREFERENCE_MAINTAIN_FRAMERATE(1),
        VIDEO_ENCODER_PREFERENCE_MAINTAIN_QUALITY(2),
        VIDEO_ENCODER_PREFERENCE_BALANCE(3);


        /* renamed from: e, reason: collision with root package name */
        private int f926e;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.f926e = i;
        }
    }

    public c(h hVar) {
        this.f921e = b.VIDEO_STREAM_SCALE_MODE_AUTO;
        this.f922f = a.VIDEO_ENCODER_PREFERENCE_MAINTAIN_FRAMERATE;
        this.a = ((Integer) ZeusTransformUtils.preCheckCast(hVar.a.first, Integer.class, "com.byted.broadcast.lite")).intValue();
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(hVar.a.second, Integer.class, "com.byted.broadcast.lite")).intValue();
        this.c = hVar.b;
        this.f920d = hVar.c;
        this.f921e = a(hVar.f982d);
        this.f922f = a(hVar.f983e);
    }

    private b a(h.c cVar) {
        b bVar = b.VIDEO_STREAM_SCALE_MODE_AUTO;
        int i = AnonymousClass1.a[cVar.ordinal()];
        if (i == 1) {
            return b.VIDEO_STREAM_SCALE_MODE_AUTO;
        }
        if (i == 2) {
            return b.VIDEO_STREAM_SCALE_MODE_STRETCH;
        }
        if (i == 3) {
            return b.VIDEO_STREAM_SCALE_FIT_WITH_CROPPING;
        }
        if (i == 4) {
            return b.VIDEO_STREAM_SCALE_FIT_WITH_FILLING;
        }
        return b.VIDEO_STREAM_SCALE_MODE_AUTO;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalVideoStreamDescription.java */
    /* renamed from: com.ss.bytertc.engine.c$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f923d;

        static {
            int[] iArr = new int[h.b.values().length];
            f923d = iArr;
            try {
                iArr[h.b.MaintainFramerate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f923d[h.b.MaintainQuality.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f923d[h.b.Balance.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[h.d.values().length];
            c = iArr2;
            try {
                iArr2[h.d.CODEC_TYPE_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[h.d.CODEC_TYPE_H264.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[h.d.CODEC_TYPE_BYTEVC1.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[h.a.values().length];
            b = iArr3;
            try {
                iArr3[h.a.CODEC_MODE_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[h.a.CODEC_MODE_HARDWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[h.a.CODEC_MODE_SOFTWARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[h.c.values().length];
            a = iArr4;
            try {
                iArr4[h.c.SCALE_MODE_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[h.c.SCALE_MODE_STRETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[h.c.SCALE_MODE_FIT_WITH_CROPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[h.c.SCALE_MODE_FIT_WITH_FILLING.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private a a(h.b bVar) {
        a aVar = a.VIDEO_ENCODER_PREFERENCE_MAINTAIN_FRAMERATE;
        int i = AnonymousClass1.f923d[bVar.ordinal()];
        if (i == 1) {
            return a.VIDEO_ENCODER_PREFERENCE_MAINTAIN_FRAMERATE;
        }
        if (i != 2) {
            return i != 3 ? aVar : a.VIDEO_ENCODER_PREFERENCE_BALANCE;
        }
        return a.VIDEO_ENCODER_PREFERENCE_MAINTAIN_QUALITY;
    }
}
