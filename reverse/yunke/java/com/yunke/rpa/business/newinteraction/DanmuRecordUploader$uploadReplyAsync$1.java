package com.yunke.rpa.business.newinteraction;
final class DanmuRecordUploader$uploadReplyAsync$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Long $barrageId;
    final synthetic String $content;
    final synthetic String $replyType;
    Object L$0;
    int label;

    public DanmuRecordUploader$uploadReplyAsync$1(Long p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.$barrageId = p1;
        this.$replyType = p2;
        this.$content = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadReplyAsync$1(this.$barrageId, this.$replyType, this.$content, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadReplyAsync$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        timber.log.Timber$b v0_1;
        timber.log.Timber$b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p9);
                String v6_0 = this.$barrageId.longValue();
                this.label = 1;
                p9 = com.yunke.rpa.business.newinteraction.a.a(com.yunke.rpa.business.newinteraction.a.a, v6_0, this);
                if (p9 != v0_0) {
                    if (((String) p9) != null) {
                        if (((String) p9).length() != 0) {
                            Object v1_4 = new com.yunke.rpa.data.h();
                            com.yunke.rpa.model.UploadDanmuReplyRequest v3_1 = new com.yunke.rpa.model.UploadDanmuReplyRequest(((String) p9), this.$replyType, this.$content);
                            this.L$0 = ((String) p9);
                            this.label = 2;
                            if (v1_4.h(v3_1, this) != v0_0) {
                                v0_1 = ((String) p9);
                                timber.log.Timber$b v9_6 = timber.log.Timber.a.v("DanmuRecordUploader");
                                Object v1_9 = this.$replyType;
                                StringBuilder v2_3 = new StringBuilder();
                                v2_3.append("上报回复成功 uuid=");
                                v2_3.append(v0_1);
                                v2_3.append(" type=");
                                v2_3.append(v1_9);
                                Object v1_10 = new Object[0];
                                v9_6.a(v2_3.toString(), v1_10);
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    timber.log.Timber$b v9_3 = timber.log.Timber.a.v("DanmuRecordUploader");
                    timber.log.Timber$b v0_2 = this.$barrageId;
                    Object v1_7 = new StringBuilder();
                    v1_7.append("cloudUuid 未回填，放弃上报回复 barrageId=");
                    v1_7.append(v0_2);
                    Object v1_8 = new Object[0];
                    v9_3.r(v1_7.toString(), v1_8);
                    return kotlin.l.a;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p9);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v8_2 = new IllegalStateException;
                        v8_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_2;
                    } else {
                        v0_1 = ((String) this.L$0);
                        kotlin.e.b(p9);
                    }
                }
            }
        } catch (timber.log.Timber$b v9_7) {
            timber.log.Timber$b v0_8 = timber.log.Timber.a.v("DanmuRecordUploader");
            kotlin.l v8_3 = this.$barrageId;
            Object v1_12 = new StringBuilder();
            v1_12.append("上报回复失败 barrageId=");
            v1_12.append(v8_3);
            Object v1_13 = new Object[0];
            v0_8.t(v9_7, v1_12.toString(), v1_13);
        }
        return kotlin.l.a;
    }
}
