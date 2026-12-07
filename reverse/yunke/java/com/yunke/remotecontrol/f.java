package com.yunke.remotecontrol;
public final class f {
    public int a;
    public int b;
    public int c;
    public android.content.Context d;
    public android.media.MediaCodec e;
    public android.media.MediaFormat f;
    public android.view.Surface g;
    public android.graphics.Canvas h;
    public final android.graphics.Paint i;
    public final android.graphics.Rect j;
    public boolean k;
    public boolean l;
    public kotlinx.coroutines.u1 m;
    public final kotlinx.coroutines.y n;
    public final kotlinx.coroutines.m0 o;
    public j4.l p;
    public byte[] q;

    public f()
    {
        kotlinx.coroutines.m0 v0_4 = new android.graphics.Paint(1);
        v0_4.setFilterBitmap(1);
        this.i = v0_4;
        this.j = new android.graphics.Rect();
        kotlinx.coroutines.m0 v0_1 = kotlinx.coroutines.m2.b(0, 1, 0);
        this.n = v0_1;
        this.o = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.a().plus(v0_1));
        return;
    }

    public static final void c(com.yunke.remotecontrol.f p4, android.graphics.Bitmap p5, android.media.MediaCodec$BufferInfo p6)
    {
        if (p4.k) {
            String v0_1 = p4.g;
            if (v0_1 != null) {
                String v0_4 = v0_1.lockCanvas(p4.j);
                p4.h = v0_4;
                if (v0_4 != null) {
                    v0_4.drawBitmap(p5, 0, p4.j, p4.i);
                    timber.log.Timber$b v5_2 = p4.g;
                    if (v5_2 != null) {
                        v5_2.unlockCanvasAndPost(v0_4);
                    }
                }
                p4.b(p6);
                return;
            }
        }
        return;
    }

    public final void a()
    {
        timber.log.Timber$b v0_3 = android.media.MediaFormat.createVideoFormat("video/x-vnd.on2.vp8", this.a, this.b);
        v0_3.setInteger("color-format", 2130708361);
        v0_3.setInteger("bitrate", this.c);
        v0_3.setInteger("frame-rate", 14);
        v0_3.setInteger("i-frame-interval", 3);
        this.f = v0_3;
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("SyncVideoEncoder");
        Object[] v1_4 = this.a;
        int v2_3 = this.b;
        String v5_1 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MediaFormat创建完成: ");
        v3_1.append(v1_4);
        v3_1.append("x");
        v3_1.append(v2_3);
        v3_1.append(", 比特率: ");
        v3_1.append(v5_1);
        Object[] v1_8 = new Object[0];
        v0_2.a(v3_1.toString(), v1_8);
        return;
    }

    public final void b(android.media.MediaCodec$BufferInfo p7)
    {
        if (this.k) {
            String v1_0 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            String v1_3 = v1_0.dequeueOutputBuffer(p7, 10000);
            if (v1_3 >= null) {
                j4.l v2_4 = this.e;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                j4.l v2_0 = v2_4.getOutputBuffer(v1_3);
                if (v2_0 != null) {
                    int v3 = p7.size;
                    if (v3 > 0) {
                        int v4_0 = this.q;
                        if (v4_0 == 0) {
                            int v4_4 = new byte[Math.min((v3 * 2), 1048576)];
                            this.q = v4_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                            if (v4_0.length < v3) {
                            }
                        }
                        v2_0.position(p7.offset);
                        v2_0.limit((p7.offset + p7.size));
                        byte[] v7_2 = this.q;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
                        v2_0.get(v7_2, 0, v3);
                        byte[] v7_3 = new byte[v3];
                        j4.l v2_1 = this.q;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                        System.arraycopy(v2_1, 0, v7_3, 0, v3);
                        j4.l v2_2 = this.p;
                        if (v2_2 != null) {
                            v2_2.invoke(v7_3);
                        }
                    }
                }
                android.media.MediaCodec v6_1 = this.e;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                v6_1.releaseOutputBuffer(v1_3, 0);
            }
        }
        return;
    }

    public final boolean d(com.yunke.remotecontrol.RemoteControlService p5, int p6, int p7, j4.l p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onDataEncoded");
        RuntimeException v5_10 = p5.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "getApplicationContext(...)");
        this.d = v5_10;
        this.a = p6;
        this.b = p7;
        this.c = 150000;
        this.p = p8;
        int v8_1 = timber.log.Timber.a;
        int v1_2 = new StringBuilder();
        v1_2.append("mWidth:");
        v1_2.append(p6);
        v1_2.append(", mHeight:");
        v1_2.append(p7);
        v1_2.append(", mBitRate:");
        v1_2.append(150000);
        String v7_1 = new Object[0];
        v8_1.a(v1_2.toString(), v7_1);
        this.a();
        RuntimeException v5_4 = android.media.MediaCodec.createEncoderByType("video/x-vnd.on2.vp8");
        android.view.Surface v2_1 = 0;
        v5_4.configure(this.f, 0, 0, 1);
        this.e = v5_4;
        Object[] v3 = new Object[0];
        v8_1.v("SyncVideoEncoder").k("编码器创建成功", v3);
        RuntimeException v5_6 = this.e;
        if (v5_6 != null) {
            v2_1 = v5_6.createInputSurface();
        }
        this.g = v2_1;
        if (v2_1 == null) {
            throw new RuntimeException("创建InputSurface失败");
        } else {
            int v8_2 = new Object[0];
            v8_1.v("SyncVideoEncoder").k("InputSurface创建成功", v8_2);
            this.j.set(0, 0, this.a, this.b);
            return 1;
        }
    }

    public final void e()
    {
        this.g();
        kotlinx.coroutines.u1$a.b(this.n, 0, 1, 0);
        String v2_5 = this.g;
        if (v2_5 != null) {
            v2_5.release();
        }
        this.g = 0;
        this.h = 0;
        String v2_0 = this.e;
        if (v2_0 != null) {
            v2_0.release();
        }
        this.e = 0;
        this.f = 0;
        this.q = 0;
        this.p = 0;
        Object[] v3_0 = new Object[0];
        timber.log.Timber.a.v("SyncVideoEncoder").k("编码器资源已释放", v3_0);
        return;
    }

    public final boolean f()
    {
        int v0_1 = this.e;
        if (v0_1 != 0) {
            v0_1.start();
        }
        this.l = 1;
        this.k = 1;
        this.m = kotlinx.coroutines.g.b(this.o, 0, 0, new com.yunke.remotecontrol.SyncVideoEncoder$startCaptureAndEncodeLoop$1(this, 0), 3, 0);
        Object[] v5_1 = new Object[0];
        timber.log.Timber.a.v("SyncVideoEncoder").k("编码器启动成功", v5_1);
        return 1;
    }

    public final void g()
    {
        this.k = 0;
        Exception v1_2 = this.m;
        this.m = 0;
        if (v1_2 != null) {
            try {
                kotlinx.coroutines.g.d(0, new com.yunke.remotecontrol.SyncVideoEncoder$stopEncoder$1$1(v1_2, 0), 1, 0);
            } catch (Exception v1_0) {
                Object[] v4_0 = new Object[0];
                timber.log.Timber.a.v("SyncVideoEncoder").c(v1_0, "等待编码协程结束", v4_0);
            }
        }
        if (this.l) {
            Exception v1_3 = this.e;
            if (v1_3 != null) {
                try {
                    v1_3.stop();
                } catch (Exception v1_4) {
                    Object[] v4_1 = new Object[0];
                    timber.log.Timber.a.v("SyncVideoEncoder").t(v1_4, "MediaCodec.stop 失败", v4_1);
                }
                this.l = 0;
            }
        }
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.v("SyncVideoEncoder").k("编码器已停止（未释放 native 资源）", v0_1);
        return;
    }
}
