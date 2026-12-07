package com.yunke.api.live.errlog;
final class ErrorLogUploadRepository$uploadError$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    final synthetic String $errorText;
    final synthetic String $errorType;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $taskRoomId;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.api.live.errlog.ErrorLogUploadRepository this$0;

    public ErrorLogUploadRepository$uploadError$2(com.yunke.api.live.errlog.ErrorLogUploadRepository p1, android.content.Context p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$context = p2;
        this.$livePlatform = p3;
        this.$taskRoomId = p4;
        this.$errorType = p5;
        this.$errorText = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2(this.this$0, this.$context, this.$livePlatform, this.$taskRoomId, this.$errorType, this.$errorText, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        Exception v0_9;
        StringBuilder v3_1;
        Exception v0_5;
        StringBuilder v8_4;
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        Exception v0_3 = this.label;
        try {
            if (v0_3 == null) {
                kotlin.e.b(p14);
                Object v14_6;
                if (com.android.lib.base.utils.a.c("com.yunke.enterprisep.service") >= 2108) {
                    Object v14_5 = this.this$0;
                    Exception v0_2 = this.$context;
                    com.yunke.api.live.errlog.ErrorLogUploadRepository v6_0 = System.currentTimeMillis();
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append(v6_0);
                    v8_1.append(".jpg");
                    v14_6 = com.yunke.api.live.errlog.ErrorLogUploadRepository.b(v14_5, v0_2, v8_1.toString());
                } else {
                    Object v14_7 = this.this$0;
                    Exception v0_4 = this.$context;
                    com.yunke.api.live.errlog.ErrorLogUploadRepository v6_1 = System.currentTimeMillis();
                    StringBuilder v8_3 = new StringBuilder();
                    v8_3.append(v6_1);
                    v8_3.append(".jpg");
                    v14_6 = com.yunke.api.live.errlog.ErrorLogUploadRepository.a(v14_7, v0_4, v8_3.toString());
                }
                v0_5 = v14_6;
                this.L$0 = v0_5;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1500, this) != v1) {
                    Object v14_10 = new java.io.File(v0_5);
                    com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1 v5_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v5_6.element = "";
                    if (!w.b.a(v14_10)) {
                        v8_4 = v5_6;
                        com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1 v5_0 = new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1(this.this$0, this.$livePlatform, v8_4, this.$taskRoomId, this.$errorType, this.$errorText, 0);
                        this.L$0 = 0;
                        this.L$1 = 0;
                        this.label = 3;
                        p14 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v5_0, this, 1, 0);
                        if (p14 == v1) {
                            return v1;
                        }
                    } else {
                        try {
                            this.L$0 = v14_10;
                            this.L$1 = v5_6;
                            this.label = 2;
                            Exception v0_7 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v0_5, this);
                        } catch (Exception v0_8) {
                            Object v14_11 = v0_8;
                            v3_1 = v5_6;
                            timber.log.Timber.a.s(v14_11);
                            v8_4 = v3_1;
                        }
                        if (v0_7 != v1) {
                            v0_9 = v14_10;
                            p14 = v0_7;
                            v3_1 = v5_6;
                            if (((String) p14) != null) {
                                com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1 v5_8 = new StringBuilder();
                                v5_8.append("https://yk-livem-cdn.yunkecn.com/");
                                v5_8.append(((String) p14));
                                v3_1.element = v5_8.toString();
                            }
                            v0_9.delete();
                        }
                    }
                } else {
                    return v1;
                }
            } else {
                if (v0_3 == 1) {
                    v0_5 = ((String) this.L$0);
                    kotlin.e.b(p14);
                } else {
                    if (v0_3 == 2) {
                        v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$1);
                        v0_9 = ((java.io.File) this.L$0);
                        kotlin.e.b(p14);
                    } else {
                        if (v0_3 != 3) {
                            IllegalStateException v13_1 = new IllegalStateException;
                            v13_1("call to \'resume\' before \'invoke\' with coroutine");
                            throw v13_1;
                        } else {
                            kotlin.e.b(p14);
                        }
                    }
                }
            }
        } catch (Exception v0_1) {
            timber.log.Timber.a.s(v0_1);
            p14 = kotlin.l.a;
        } catch (Exception v0_12) {
            v14_11 = v0_12;
        }
        return p14;
    }
}
