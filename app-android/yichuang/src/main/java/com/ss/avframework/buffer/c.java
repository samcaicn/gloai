package com.ss.avframework.buffer;

import android.graphics.Matrix;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.TimeUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextureBufferImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements VideoFrame.b {
    protected RoiInfo a;
    private final int b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final VideoFrame.b.a f450d;

    /* renamed from: e, reason: collision with root package name */
    private final int f451e;

    /* renamed from: f, reason: collision with root package name */
    private final Matrix f452f;

    /* renamed from: g, reason: collision with root package name */
    private final SurfaceTextureHelper f453g;
    private final Runnable h;
    private final Object i;
    private int j;
    private a k;
    private VideoFrame.a l;
    private long m;

    /* compiled from: TextureBufferImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    public void e() {
    }

    public c(int i, int i2, VideoFrame.b.a aVar, int i3, Matrix matrix, SurfaceTextureHelper surfaceTextureHelper, Runnable runnable) {
        this(i, i2, aVar, i3, matrix, surfaceTextureHelper, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (VideoFrame.a) null);
    }

    public c(int i, int i2, VideoFrame.b.a aVar, int i3, Matrix matrix, SurfaceTextureHelper surfaceTextureHelper, Runnable runnable, VideoFrame.a aVar2) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        VideoFrame.a aVar3 = (VideoFrame.a) ZeusTransformUtils.wrapperContextForParams(aVar2, VideoFrame.a.class, "com.byted.broadcast.lite");
        this.i = new Object();
        this.b = i;
        this.c = i2;
        this.f450d = aVar;
        this.f451e = i3;
        this.f452f = matrix;
        this.f453g = surfaceTextureHelper;
        this.h = runnable2;
        this.k = null;
        this.l = aVar3;
        this.j = 1;
    }

    public c(int i, int i2, VideoFrame.b.a aVar, int i3, Matrix matrix, a aVar2, Runnable runnable) {
        this(i, i2, aVar, i3, matrix, (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (VideoFrame.a) null);
    }

    public c(int i, int i2, VideoFrame.b.a aVar, int i3, Matrix matrix, a aVar2, Runnable runnable, VideoFrame.a aVar3) {
        a aVar4 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        VideoFrame.a aVar5 = (VideoFrame.a) ZeusTransformUtils.wrapperContextForParams(aVar3, VideoFrame.a.class, "com.byted.broadcast.lite");
        this.i = new Object();
        this.b = i;
        this.c = i2;
        this.f450d = aVar;
        this.f451e = i3;
        this.f452f = matrix;
        this.f453g = null;
        this.h = runnable2;
        this.k = aVar4;
        this.l = aVar5;
        this.m = TimeUtils.b();
        this.j = 1;
    }

    public void a(RoiInfo roiInfo) {
        RoiInfo roiInfo2 = this.a;
        if (roiInfo2 != roiInfo) {
            if (roiInfo2 != null) {
                roiInfo2.a();
            }
            this.a = roiInfo;
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.b
    public VideoFrame.b.a getType() {
        return this.f450d;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.b
    public int c() {
        return this.f451e;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.b
    public Matrix d() {
        return this.f452f;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int a() {
        return this.b;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int b() {
        return this.c;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void f() {
        synchronized (this.i) {
            int i = this.j - 1;
            this.j = i;
            if (i <= 0) {
                Runnable runnable = this.h;
                if (runnable != null) {
                    runnable.run();
                } else {
                    e();
                }
                RoiInfo roiInfo = this.a;
                if (roiInfo != null) {
                    roiInfo.a();
                    this.a = null;
                }
            }
        }
    }

    public void a(long j) {
        this.m = j;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public long g() {
        return this.m;
    }
}
