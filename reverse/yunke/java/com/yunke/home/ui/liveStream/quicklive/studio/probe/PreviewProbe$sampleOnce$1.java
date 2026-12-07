package com.yunke.home.ui.liveStream.quicklive.studio.probe;
final class PreviewProbe$sampleOnce$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.graphics.Bitmap $bitmap;
    final synthetic String $id;
    final synthetic long $mono;
    final synthetic long $seqNo;
    final synthetic int $srcH;
    final synthetic int $srcW;
    final synthetic long $stageMs;
    final synthetic boolean $takeShot;
    final synthetic long $ts;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe this$0;

    public PreviewProbe$sampleOnce$1(android.graphics.Bitmap p1, boolean p2, com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe p3, long p4, long p6, String p8, long p9, long p11, int p13, int p14, kotlin.coroutines.c p15)
    {
        this.$bitmap = p1;
        this.$takeShot = p2;
        this.this$0 = p3;
        this.$seqNo = p4;
        this.$ts = p6;
        this.$id = p8;
        this.$stageMs = p9;
        this.$mono = p11;
        this.$srcW = p13;
        this.$srcH = p14;
        super(2, p15);
        return;
    }

    public final kotlin.coroutines.c create(Object p17, kotlin.coroutines.c p18)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$sampleOnce$1 v0_0 = this;
        return new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$sampleOnce$1(v0_0.$bitmap, v0_0.$takeShot, v0_0.this$0, v0_0.$seqNo, v0_0.$ts, v0_0.$id, v0_0.$stageMs, v0_0.$mono, v0_0.$srcW, this.$srcH, p18);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$sampleOnce$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p24)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p24);
            try {
                kotlin.l v0_1 = com.yunke.base.probe.b.a.a(this.$bitmap);
            } catch (kotlin.l v0_8) {
                try {
                    String v4_6 = new Object[0];
                    timber.log.Timber.a.v("PreviewProbe").t(v0_8, "analyze failed", v4_6);
                } catch (kotlin.l v0_9) {
                    this.$bitmap.recycle();
                    throw v0_9;
                }
                this.$bitmap.recycle();
                return kotlin.l.a;
            }
            if (v0_1 != null) {
                com.yunke.base.probe.e v20 = com.yunke.base.probe.d.a.a(v0_1);
                String v4_2 = "";
                if ((this.$takeShot) && (com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe.b(this.this$0).get() < 120)) {
                    v4_2 = com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe.d(this.this$0, this.$bitmap, this.$seqNo, this.$ts);
                    if (v4_2.length() > 0) {
                        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe.b(this.this$0).incrementAndGet();
                    }
                }
                Object[] v21 = v4_2;
                String v4_4 = com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe.a(this.this$0);
                if (v4_4 == null) {
                } else {
                    int v16_0 = v0_1;
                    kotlin.l v0_5 = com.yunke.base.probe.g.a.c(this.$id, "A", this.$seqNo, this.$ts, this.$stageMs, this.$mono, this.$srcW, this.$srcH, v16_0.d(), v16_0.b(), v20, v21, "");
                    v4_4.y(java.util.Arrays.copyOf(v0_5, v0_5.length));
                }
            } else {
                java.util.concurrent.atomic.AtomicInteger v5_8 = new Object[0];
                timber.log.Timber.a.v("PreviewProbe").r("canonicalize failed", v5_8);
                this.$bitmap.recycle();
                return kotlin.l.a;
            }
        }
    }
}
