package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a extends com.tencent.liteav.videobase.a.a implements e.a {
    public CustomVideoProcessListener b;
    public GLConstants.PixelBufferType c;
    public GLConstants.PixelFormatType d;
    private final IVideoReporter f;
    private com.tencent.liteav.videobase.frame.l i;
    private com.tencent.liteav.videobase.videobase.e j;
    private com.tencent.liteav.videobase.frame.j k;
    private PixelFrame l;
    private PixelFrame m;
    private PixelFrame n;
    private PixelFrame o;
    private final com.tencent.liteav.base.util.n g = new com.tencent.liteav.base.util.n(0, 0);
    private final com.tencent.liteav.videobase.utils.e h = new com.tencent.liteav.videobase.utils.e();
    public boolean e = false;
    private boolean p = false;
    private int q = -1;

    public a(IVideoReporter iVideoReporter) {
        this.f = iVideoReporter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a5, code lost:
    
        if ((((r2.getPixelBufferType() == r6 && r2.getTextureId() == -1) || ((r2.getPixelBufferType() == com.tencent.liteav.videobase.base.GLConstants.PixelBufferType.BYTE_BUFFER && r2.getBuffer() == null) || (r2.getPixelBufferType() == com.tencent.liteav.videobase.base.GLConstants.PixelBufferType.BYTE_ARRAY && r2.getData() == null))) ? false : true) != false) goto L90;
     */
    @Override // com.tencent.liteav.videobase.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tencent.liteav.videobase.frame.d a(long r17, com.tencent.liteav.videobase.frame.d r19) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.producer.a.a(long, com.tencent.liteav.videobase.frame.d):com.tencent.liteav.videobase.frame.d");
    }

    public final void b(CustomVideoProcessListener customVideoProcessListener) {
        if (customVideoProcessListener == null || !this.p) {
            return;
        }
        customVideoProcessListener.onGLContextDestroy();
        this.p = false;
    }

    @Override // com.tencent.liteav.videobase.videobase.e.a
    public final void onFrameConverted(int i, PixelFrame pixelFrame) {
        if (i != 101) {
            LiteavLog.w("CustomVideoProcessListenerAdapter", "Receive frame converted, but identity is invalid(%d)", Integer.valueOf(i));
        } else {
            this.l = pixelFrame;
            pixelFrame.retain();
        }
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void b(com.tencent.liteav.videobase.frame.e eVar) {
        this.g.a(0, 0);
        this.i = new com.tencent.liteav.videobase.frame.l();
        this.n = new PixelFrame();
        this.o = new PixelFrame();
        this.m = new PixelFrame();
        com.tencent.liteav.videobase.videobase.e eVar2 = new com.tencent.liteav.videobase.videobase.e();
        this.j = eVar2;
        eVar2.a(eVar);
        this.h.a(c.a(this));
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void b() {
        boolean d = this.g.d();
        this.g.a(0, 0);
        this.i = null;
        this.n = null;
        this.o = null;
        this.l = null;
        this.m = null;
        this.j.a();
        this.j = null;
        if (d) {
            this.h.a();
            b(this.b);
        }
    }

    public final void a(GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType, CustomVideoProcessListener customVideoProcessListener) {
        LiteavLog.i("CustomVideoProcessListenerAdapter", "setCustomVideoProcessListener PixelFormatType = " + pixelFormatType + ",  PixelBufferType = " + pixelBufferType + " listener= " + customVideoProcessListener);
        this.h.a(b.a(this, pixelFormatType, pixelBufferType, customVideoProcessListener));
    }

    public final void a(CustomVideoProcessListener customVideoProcessListener) {
        if (customVideoProcessListener == null || this.p) {
            return;
        }
        customVideoProcessListener.onGLContextCreated();
        this.p = true;
    }
}
