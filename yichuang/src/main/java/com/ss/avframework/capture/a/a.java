package com.ss.avframework.capture.a;

import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Handler;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.buffer.c;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.opengl.e;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* compiled from: ExternalVideoCapturer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends d implements c.a {
    protected int a;
    protected int b;
    protected int c;

    /* renamed from: d, reason: collision with root package name */
    protected int f454d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f455e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f456f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f457g;
    private boolean i;
    private d.a j;
    private Handler k;
    private YuvConverter l;

    public void a(String str) {
    }

    public a(d.a aVar, Handler handler) {
        d.a aVar2 = (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a_.class, "com.byted.broadcast.lite");
        this.i = false;
        this.f455e = true;
        this.f456f = false;
        this.f457g = false;
        this.j = aVar2;
        this.k = handler;
        this.f454d = 0;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public boolean b() {
        return this.i;
    }

    @Override // com.ss.avframework.capture.a.d
    public void a(int i, int i2, int i3) {
        this.b = i2;
        this.a = i;
        this.c = i3;
        this.f454d = 1;
        d.a aVar = this.j;
        if (aVar != null) {
            aVar.V_();
        }
    }

    @Override // com.ss.avframework.capture.a.d
    public void c() {
        this.f454d = 2;
        d.a aVar = this.j;
        if (aVar != null) {
            aVar.d();
        }
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2) {
        int i4 = (i + 1) / 2;
        int i5 = (i * i2) + 0;
        int i6 = ((i2 + 1) / 2) * i4;
        int i7 = i5 + i6;
        byteBuffer.position(0);
        byteBuffer.limit(i5);
        ByteBuffer slice = byteBuffer.slice();
        byteBuffer.position(i5);
        byteBuffer.limit(i7);
        ByteBuffer slice2 = byteBuffer.slice();
        byteBuffer.position(i7);
        byteBuffer.limit(i7 + i6);
        ByteBuffer slice3 = byteBuffer.slice();
        a("Push ByteBuffer");
        h.a(this.k, new AnonymousClass1(new int[]{0}, byteBuffer, new com.ss.avframework.buffer.b[]{null}, i, i2, slice, slice2, i4, slice3, j2, j));
        return 0;
    }

    /* compiled from: ExternalVideoCapturer.java */
    /* renamed from: com.ss.avframework.capture.a.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ int[] a;
        final /* synthetic */ ByteBuffer b;
        final /* synthetic */ com.ss.avframework.buffer.b[] c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f458d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f459e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f460f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f461g;
        final /* synthetic */ int h;
        final /* synthetic */ ByteBuffer i;
        final /* synthetic */ long j;
        final /* synthetic */ long k;

        AnonymousClass1(int[] iArr, ByteBuffer byteBuffer, com.ss.avframework.buffer.b[] bVarArr, int i, int i2, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3, ByteBuffer byteBuffer4, long j, long j2) {
            this.a = iArr;
            this.b = byteBuffer;
            this.c = bVarArr;
            this.f458d = i;
            this.f459e = i2;
            this.f460f = byteBuffer2;
            this.f461g = byteBuffer3;
            this.h = i3;
            this.i = byteBuffer4;
            this.j = j;
            this.k = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f454d != 1) {
                String str = "mStatus " + a.this.f454d;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str, null, "ExternalVideoCapturer.java:pushVideoFrame5: " + str, 10000);
                this.a[0] = -1;
                return;
            }
            if (!a.this.f455e && a.this.i) {
                String str2 = "!mBufferAlreadyReturn " + (true ^ a.this.f455e) + ", mSigBufferMode " + a.this.i;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str2, null, "ExternalVideoCapturer.java:pushVideoFrame6: " + str2, 10000);
                this.a[0] = -2;
                return;
            }
            if (this.b.isDirect()) {
                com.ss.avframework.buffer.b[] bVarArr = this.c;
                int i = this.f458d;
                int i2 = this.f459e;
                ByteBuffer byteBuffer = this.f460f;
                ByteBuffer byteBuffer2 = this.f461g;
                int i3 = this.h;
                bVarArr[0] = com.ss.avframework.buffer.b.a(i, i2, byteBuffer, i, byteBuffer2, i3, this.i, i3, this.j, new Runnable() { // from class: com.ss.avframework.capture.a.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.k.post(new Runnable() { // from class: com.ss.avframework.capture.a.a.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.f455e = true;
                            }
                        });
                    }
                });
            } else {
                this.c[0] = com.ss.avframework.buffer.b.a(this.f458d, this.f459e, new Runnable() { // from class: com.ss.avframework.capture.a.a.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.f455e = true;
                    }
                });
                this.c[0].c().put(this.f460f);
                this.c[0].d().put(this.f461g);
                this.c[0].e().put(this.i);
                this.c[0].a(this.j);
            }
            if (this.c[0] == null) {
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: buffer is null", null, "ExternalVideoCapturer.java:pushVideoFrame7", 10000);
                this.a[0] = -3;
            } else {
                a.this.f455e = false;
                this.a[0] = a.this.a(this.c[0], this.f458d, this.f459e, 0, this.k);
                this.c[0].f();
            }
        }
    }

    /* compiled from: ExternalVideoCapturer.java */
    /* renamed from: com.ss.avframework.capture.a.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ int[] a;
        final /* synthetic */ Bundle b;
        final /* synthetic */ boolean c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f462d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f463e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f464f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Matrix f465g;
        final /* synthetic */ c.a h;
        final /* synthetic */ long i;
        final /* synthetic */ long j;
        final /* synthetic */ a k;

        AnonymousClass2(a aVar, int[] iArr, Bundle bundle, boolean z, int i, int i2, int i3, Matrix matrix, c.a aVar2, long j, long j2) {
            c.a aVar3 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar2, c.a.class, "com.byted.broadcast.lite");
            this.k = aVar;
            this.a = iArr;
            this.b = bundle;
            this.c = z;
            this.f462d = i;
            this.f463e = i2;
            this.f464f = i3;
            this.f465g = matrix;
            this.h = aVar3;
            this.i = j;
            this.j = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.k.f454d != 1) {
                String str = "mStatus " + this.k.f454d;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str, null, "ExternalVideoCapturer.java:pushVideoFrame1: " + str, 10000);
                this.a[0] = -1;
                return;
            }
            if (!this.k.f455e && this.k.i) {
                String str2 = "!mBufferAlreadyReturn " + (true ^ this.k.f455e) + ", mSigBufferMode " + this.k.i;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str2, null, "ExternalVideoCapturer.java:pushVideoFrame2: " + str2, 10000);
                this.a[0] = -2;
                return;
            }
            Bundle bundle = this.b;
            RoiInfo roiInfo = bundle != null ? new RoiInfo(((Integer) ZeusTransformUtils.preCheckCast(bundle.get("roi_center_pos_x"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.b.get("roi_center_pos_y"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.b.get("roi_width"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.b.get("roi_height"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Float) ZeusTransformUtils.preCheckCast(this.b.get("roi_yaw"), Float.class, "com.byted.broadcast.lite")).floatValue(), ((Float) ZeusTransformUtils.preCheckCast(this.b.get("roi_pitch"), Float.class, "com.byted.broadcast.lite")).floatValue(), ((Float) ZeusTransformUtils.preCheckCast(this.b.get("roi_roll"), Float.class, "com.byted.broadcast.lite")).floatValue()) : null;
            com.ss.avframework.buffer.c cVar = new com.ss.avframework.buffer.c(this.f462d, this.f463e, this.c ? VideoFrame.b.a.OES : VideoFrame.b.a.RGB, this.f464f, this.f465g, this.h, new Runnable() { // from class: com.ss.avframework.capture.a.a.2.1
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass2.this.k.k.post(new Runnable() { // from class: com.ss.avframework.capture.a.a.2.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.k.d();
                        }
                    });
                }
            });
            cVar.a(this.i);
            cVar.a(roiInfo);
            this.k.f455e = false;
            this.a[0] = this.k.a(cVar, this.f462d, this.f463e, 0, this.j);
            cVar.f();
        }
    }

    public int a(int i, boolean z, int i2, int i3, Matrix matrix, long j, Bundle bundle, long j2) {
        int[] iArr = {0};
        h.a(this.k, new AnonymousClass2(this, iArr, bundle, z, i2, i3, i, matrix, this, j2, j));
        return iArr[0];
    }

    /* compiled from: ExternalVideoCapturer.java */
    /* renamed from: com.ss.avframework.capture.a.a$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ int[] a;
        final /* synthetic */ float[] b;
        final /* synthetic */ int c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f466d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f467e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bundle f468f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f469g;
        final /* synthetic */ int h;
        final /* synthetic */ c.a i;
        final /* synthetic */ long j;
        final /* synthetic */ long k;
        final /* synthetic */ a l;

        AnonymousClass3(a aVar, int[] iArr, float[] fArr, int i, int i2, int i3, Bundle bundle, boolean z, int i4, c.a aVar2, long j, long j2) {
            c.a aVar3 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar2, c.a.class, "com.byted.broadcast.lite");
            this.l = aVar;
            this.a = iArr;
            this.b = fArr;
            this.c = i;
            this.f466d = i2;
            this.f467e = i3;
            this.f468f = bundle;
            this.f469g = z;
            this.h = i4;
            this.i = aVar3;
            this.j = j;
            this.k = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            if (this.l.f454d != 1) {
                String str = "mStatus " + this.l.f454d;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str, null, "ExternalVideoCapturer.java:pushVideoFrame3: " + str, 10000);
                this.a[0] = -1;
                return;
            }
            if (!this.l.f455e && this.l.i) {
                String str2 = "!mBufferAlreadyReturn " + (true ^ this.l.f455e) + ", mSigBufferMode " + this.l.i;
                AVLog.a(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: " + str2, null, "ExternalVideoCapturer.java:pushVideoFrame4: " + str2, 10000);
                this.a[0] = -2;
                return;
            }
            float[] fArr = this.b;
            Matrix a = fArr != null ? e.a(fArr) : null;
            int i3 = this.c;
            Matrix matrix = new Matrix();
            matrix.reset();
            int i4 = this.f466d;
            int i5 = this.f467e;
            if (i3 % 180 != 0) {
                i2 = i4;
                i = i5;
            } else {
                i = i4;
                i2 = i5;
            }
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preRotate(-i3);
            matrix.preScale(this.l.f456f ? -1.0f : 1.0f, this.l.f457g ? -1.0f : 1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
            if (a != null) {
                matrix.preConcat(a);
            }
            Bundle bundle = this.f468f;
            RoiInfo roiInfo = bundle != null ? new RoiInfo(((Integer) ZeusTransformUtils.preCheckCast(bundle.get("roi_center_pos_x"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_center_pos_y"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_width"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_height"), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Float) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_yaw"), Float.class, "com.byted.broadcast.lite")).floatValue(), ((Float) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_pitch"), Float.class, "com.byted.broadcast.lite")).floatValue(), ((Float) ZeusTransformUtils.preCheckCast(this.f468f.get("roi_roll"), Float.class, "com.byted.broadcast.lite")).floatValue()) : null;
            com.ss.avframework.buffer.c cVar = new com.ss.avframework.buffer.c(i, i2, this.f469g ? VideoFrame.b.a.OES : VideoFrame.b.a.RGB, this.h, matrix, this.i, new Runnable() { // from class: com.ss.avframework.capture.a.a.3.1
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass3.this.l.k.post(new Runnable() { // from class: com.ss.avframework.capture.a.a.3.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3.this.l.d();
                        }
                    });
                }
            });
            cVar.a(roiInfo);
            cVar.a(this.j);
            this.l.f455e = false;
            this.a[0] = this.l.a(cVar, i, i2, 0, this.k);
            cVar.f();
        }
    }

    public int a(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, long j2) {
        int[] iArr = {0};
        h.a(this.k, new AnonymousClass3(this, iArr, fArr, i4, i2, i3, bundle, z, i, this, j2, j));
        return iArr[0];
    }

    public void d() {
        this.f455e = true;
        if (this.f454d != 1) {
            c();
        }
    }

    public void a(boolean z, boolean z2) {
        if (z2) {
            this.f456f = z;
        } else {
            this.f457g = z;
        }
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        h.a(this.k, new Runnable() { // from class: com.ss.avframework.capture.a.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.f454d = 2;
                if (a.this.l != null) {
                    a.this.l.a();
                    a.this.l = null;
                }
            }
        });
        super.a();
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.f454d;
    }
}
