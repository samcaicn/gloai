package com.yunke.remotecontrol;
final class SyncVideoEncoder$startCaptureAndEncodeLoop$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.remotecontrol.f this$0;

    public SyncVideoEncoder$startCaptureAndEncodeLoop$1(com.yunke.remotecontrol.f p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.remotecontrol.SyncVideoEncoder$startCaptureAndEncodeLoop$1 v0_1 = new com.yunke.remotecontrol.SyncVideoEncoder$startCaptureAndEncodeLoop$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.remotecontrol.SyncVideoEncoder$startCaptureAndEncodeLoop$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.m0 v6_1;
        android.media.MediaCodec$BufferInfo v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.media.MediaCodec$BufferInfo v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p11);
                v6_1 = ((kotlinx.coroutines.m0) this.L$0);
                v1_1 = new android.media.MediaCodec$BufferInfo();
                while ((this.this$0.k) && (kotlinx.coroutines.n0.e(v6_1))) {
                    long v7_3;
                    this.this$0.getClass();
                    Object v11_7 = com.yunke.base.utils.DeviceBrandUtil.a;
                    if (!v11_7.k()) {
                        String v8_1 = this.this$0.d;
                        if (v8_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            v8_1 = 0;
                        }
                        v7_3 = com.yunke.base.utils.q.a.c(v8_1);
                    } else {
                        String v8_3 = this.this$0;
                        v7_3 = com.yunke.base.utils.q.a.d(v8_3.a, v8_3.b);
                    }
                    if (v7_3 == 0) {
                        Object[] v9_1 = new Object[0];
                        timber.log.Timber.a.v("SyncVideoEncoder").p("截图失败，bitmap为null", v9_1);
                    } else {
                        com.yunke.remotecontrol.f.c(this.this$0, v7_3, v1_1);
                        v7_3.recycle();
                    }
                    if (!v11_7.k()) {
                        this.L$0 = v6_1;
                        this.L$1 = v1_1;
                        this.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(66, this) == v0_0) {
                            return v0_0;
                        }
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v1_1 = ((android.media.MediaCodec$BufferInfo) this.L$1);
                    v6_1 = ((kotlinx.coroutines.m0) this.L$0);
                } else {
                    if (v1_3 == 2) {
                        v1_1 = ((android.media.MediaCodec$BufferInfo) this.L$1);
                        v6_1 = ((kotlinx.coroutines.m0) this.L$0);
                    } else {
                        if (v1_3 != 3) {
                            timber.log.Timber$b v10_2 = new IllegalStateException;
                            v10_2("call to \'resume\' before \'invoke\' with coroutine");
                            throw v10_2;
                        } else {
                            v1_1 = ((android.media.MediaCodec$BufferInfo) this.L$1);
                            v6_1 = ((kotlinx.coroutines.m0) this.L$0);
                            kotlin.e.b(p11);
                        }
                    }
                }
                kotlin.e.b(p11);
            }
        } catch (java.util.concurrent.CancellationException) {
            Object v11_12 = new Object[0];
            timber.log.Timber.a.v("SyncVideoEncoder").a("编码循环被取消", v11_12);
        } catch (Object v11_9) {
            String v8_7 = new Object[0];
            timber.log.Timber.a.v("SyncVideoEncoder").f(v11_9, "截图编码循环异常", v8_7);
            this.L$0 = v6_1;
            this.L$1 = v1_1;
            this.label = 3;
            if (kotlinx.coroutines.DelayKt.b(100, this) == v0_0) {
                return v0_0;
            } else {
                if ((!this.this$0.k) || (!kotlinx.coroutines.n0.e(v6_1))) {
                }
            }
        }
        Object v11_13 = new Object[0];
        timber.log.Timber.a.v("SyncVideoEncoder").k("截图编码循环结束", v11_13);
        return kotlin.l.a;
    }
}
