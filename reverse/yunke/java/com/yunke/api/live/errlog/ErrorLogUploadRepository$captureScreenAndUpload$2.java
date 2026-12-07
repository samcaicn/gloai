package com.yunke.api.live.errlog;
final class ErrorLogUploadRepository$captureScreenAndUpload$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.api.live.errlog.ErrorLogUploadRepository this$0;

    public ErrorLogUploadRepository$captureScreenAndUpload$2(com.yunke.api.live.errlog.ErrorLogUploadRepository p1, android.content.Context p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$context = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.api.live.errlog.ErrorLogUploadRepository$captureScreenAndUpload$2(this.this$0, this.$context, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.errlog.ErrorLogUploadRepository$captureScreenAndUpload$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v8_3;
        long v3_2;
        long v0_1;
        StringBuilder v1_4;
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                Exception v9_2;
                if (com.android.lib.base.utils.a.c("com.yunke.enterprisep.service") >= 2108) {
                    Exception v9_1 = this.this$0;
                    StringBuilder v1_1 = this.$context;
                    long v5_0 = System.currentTimeMillis();
                    StringBuilder v7_1 = new StringBuilder();
                    v7_1.append(v5_0);
                    v7_1.append(".jpg");
                    v9_2 = com.yunke.api.live.errlog.ErrorLogUploadRepository.b(v9_1, v1_1, v7_1.toString());
                } else {
                    Exception v9_3 = this.this$0;
                    StringBuilder v1_3 = this.$context;
                    long v5_1 = System.currentTimeMillis();
                    StringBuilder v7_3 = new StringBuilder();
                    v7_3.append(v5_1);
                    v7_3.append(".jpg");
                    v9_2 = com.yunke.api.live.errlog.ErrorLogUploadRepository.a(v9_3, v1_3, v7_3.toString());
                }
                v1_4 = v9_2;
                this.L$0 = v1_4;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1500, this) != v0_0) {
                    Exception v9_6 = new java.io.File(v1_4);
                    v3_2 = "";
                    if (w.b.a(v9_6)) {
                        try {
                            this.L$0 = v9_6;
                            this.L$1 = "";
                            this.label = 2;
                            String v8_1 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v1_4, this);
                        } catch (String v8_2) {
                            v0_1 = "";
                            timber.log.Timber.a.s(v8_2);
                            v3_2 = v0_1;
                        }
                        if (v8_1 != v0_0) {
                            p9 = v8_1;
                            v8_3 = v9_6;
                            v0_1 = "";
                            if (((String) p9) != null) {
                                StringBuilder v1_7 = new StringBuilder();
                                v1_7.append("https://yk-livem-cdn.yunkecn.com/");
                                v1_7.append(((String) p9));
                                v0_1 = v1_7.toString();
                            }
                            v8_3.delete();
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 == 1) {
                    v1_4 = ((String) this.L$0);
                    kotlin.e.b(p9);
                } else {
                    if (v1_2 != 2) {
                        String v8_4 = new IllegalStateException;
                        v8_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_4;
                    } else {
                        v0_1 = ((String) this.L$1);
                        v8_3 = ((java.io.File) this.L$0);
                        kotlin.e.b(p9);
                    }
                }
            }
        } catch (String v8_6) {
            timber.log.Timber.a.s(v8_6);
            v3_2 = 0;
        } catch (String v8_2) {
        }
        return v3_2;
    }
}
