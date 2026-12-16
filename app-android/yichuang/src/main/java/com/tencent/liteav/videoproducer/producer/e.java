package com.tencent.liteav.videoproducer.producer;

import android.util.LongSparseArray;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class e {
    public final LongSparseArray<a> a = new LongSparseArray<>();
    public long b = -1;
    public CaptureSourceInterface.SourceType c = CaptureSourceInterface.SourceType.NONE;
    public Rotation d = Rotation.NORMAL;
    public VideoProducerDef.HomeOrientation e = VideoProducerDef.HomeOrientation.UNSET;
    public VideoProducerDef.GSensorMode f = VideoProducerDef.GSensorMode.UI_FIX_LAYOUT;

    /* renamed from: com.tencent.liteav.videoproducer.producer.e$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoProducerDef.HomeOrientation.values().length];
            a = iArr;
            try {
                iArr[VideoProducerDef.HomeOrientation.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoProducerDef.HomeOrientation.UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[VideoProducerDef.HomeOrientation.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[VideoProducerDef.HomeOrientation.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[VideoProducerDef.HomeOrientation.UNSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        public boolean a = false;
        public boolean b = false;
    }

    public final void a(CaptureSourceInterface.SourceType sourceType) {
        if (sourceType == null) {
            sourceType = CaptureSourceInterface.SourceType.NONE;
        }
        this.c = sourceType;
    }

    public final a b(long j) {
        a aVar = this.a.get(j);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a((byte) 0);
        this.a.put(j, aVar2);
        return aVar2;
    }

    public final boolean c(long j) {
        a b2 = b(j);
        return b2.a ? b2.b != GLConstants.MirrorMode.DISABLE : b2.b == GLConstants.MirrorMode.ENABLE;
    }

    public final void a(long j, GLConstants.MirrorMode mirrorMode) {
        b(j).b = mirrorMode;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public boolean a;
        public GLConstants.MirrorMode b;
        public boolean c;

        private a() {
            this.a = false;
            this.b = GLConstants.MirrorMode.AUTO;
            this.c = false;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public final void a(long j, boolean z) {
        b(j).c = z;
    }

    public final b a(long j) {
        Rotation rotation;
        b bVar = new b();
        a b2 = b(j);
        CaptureSourceInterface.SourceType sourceType = this.c;
        if (sourceType == CaptureSourceInterface.SourceType.CUSTOM) {
            bVar.a = b2.c;
            return bVar;
        }
        if (sourceType == CaptureSourceInterface.SourceType.CAMERA && b2.c) {
            int i = AnonymousClass1.a[this.e.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    bVar.b = b2.c;
                    return bVar;
                }
                if (i != 5) {
                    return bVar;
                }
                if (this.f != VideoProducerDef.GSensorMode.DISABLE && ((rotation = this.d) == Rotation.ROTATION_90 || rotation == Rotation.ROTATION_270)) {
                    bVar.b = b2.c;
                } else {
                    bVar.a = b2.c;
                }
                return bVar;
            }
            bVar.a = b2.c;
        }
        return bVar;
    }
}
