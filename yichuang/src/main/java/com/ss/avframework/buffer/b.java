package com.ss.avframework.buffer;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.TimeUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* compiled from: JavaI420Buffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements VideoFrame.I420Buffer {
    private final int a;
    private final int b;
    private final ByteBuffer c;

    /* renamed from: d, reason: collision with root package name */
    private final ByteBuffer f446d;

    /* renamed from: e, reason: collision with root package name */
    private final ByteBuffer f447e;

    /* renamed from: f, reason: collision with root package name */
    private final int f448f;

    /* renamed from: g, reason: collision with root package name */
    private final int f449g;
    private final int h;
    private final Runnable i;
    private final Object j;
    private int k;
    private long l;

    private b(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.j = new Object();
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
        this.f446d = byteBuffer2;
        this.f447e = byteBuffer3;
        this.f448f = i3;
        this.f449g = i4;
        this.h = i5;
        this.i = runnable2;
        this.l = TimeUtils.b();
        this.k = 1;
    }

    @Deprecated
    public static b a(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw new IllegalArgumentException("Data buffers cannot be null.");
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        }
        ByteBuffer slice = byteBuffer.slice();
        ByteBuffer slice2 = byteBuffer2.slice();
        ByteBuffer slice3 = byteBuffer3.slice();
        int i6 = (i2 + 1) / 2;
        int i7 = i3 * i2;
        int i8 = i4 * i6;
        int i9 = i6 * i5;
        if (slice.capacity() < i7) {
            throw new IllegalArgumentException("Y-buffer must be at least " + i7 + " bytes.");
        }
        if (slice2.capacity() < i8) {
            throw new IllegalArgumentException("U-buffer must be at least " + i8 + " bytes.");
        }
        if (slice3.capacity() < i9) {
            throw new IllegalArgumentException("V-buffer must be at least " + i9 + " bytes.");
        }
        return new b(i, i2, slice, i3, slice2, i4, slice3, i5, runnable2);
    }

    public static b a(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, long j, Runnable runnable) {
        b a = a(i, i2, byteBuffer, i3, byteBuffer2, i4, byteBuffer3, i5, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
        a.l = j;
        return a;
    }

    public static b a(int i, int i2, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        int i3 = (i2 + 1) / 2;
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = i5 + 0;
        int i7 = i4 * i3;
        int i8 = i6 + i7;
        ByteBuffer nativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i5 + (i4 * 2 * i3));
        nativeAllocateByteBuffer.position(0);
        nativeAllocateByteBuffer.limit(i6);
        ByteBuffer slice = nativeAllocateByteBuffer.slice();
        nativeAllocateByteBuffer.position(i6);
        nativeAllocateByteBuffer.limit(i8);
        ByteBuffer slice2 = nativeAllocateByteBuffer.slice();
        nativeAllocateByteBuffer.position(i8);
        nativeAllocateByteBuffer.limit(i8 + i7);
        return new b(i, i2, slice, i, slice2, i4, nativeAllocateByteBuffer.slice(), i4, new Runnable(nativeAllocateByteBuffer, runnable2) { // from class: com.ss.avframework.buffer.b.1
            final /* synthetic */ ByteBuffer a;
            final /* synthetic */ Runnable b;

            {
                this.b = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public void run() {
                JniCommon.nativeFreeByteBuffer(this.a);
                Runnable runnable3 = this.b;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        });
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int a() {
        return this.a;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int b() {
        return this.b;
    }

    public ByteBuffer c() {
        return this.c.slice();
    }

    public ByteBuffer d() {
        return this.f446d.slice();
    }

    public ByteBuffer e() {
        return this.f447e.slice();
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void f() {
        Runnable runnable;
        synchronized (this.j) {
            int i = this.k - 1;
            this.k = i;
            if (i == 0 && (runnable = this.i) != null) {
                runnable.run();
            }
        }
    }

    public void a(long j) {
        this.l = j;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public long g() {
        return this.l;
    }
}
