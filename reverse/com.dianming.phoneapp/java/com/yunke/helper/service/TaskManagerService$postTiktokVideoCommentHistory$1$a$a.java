package com.yunke.helper.service;
final class TaskManagerService$postTiktokVideoCommentHistory$1$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    int g;
    final synthetic com.yunke.entity.YunkeStringArrayEntity h;
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao i;
    final synthetic String j;

    TaskManagerService$postTiktokVideoCommentHistory$1$a$a(com.yunke.entity.YunkeStringArrayEntity p1, com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.h = p1;
        this.i = p2;
        this.j = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.service.TaskManagerService$postTiktokVideoCommentHistory$1$a$a(this.h, this.i, this.j, p5);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.TaskManagerService$postTiktokVideoCommentHistory$1$a$a) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p22)
    {
        String v11_1;
        String v8_2;
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v7_0;
        String v9_0;
        Exception v0_2;
        int v10_0;
        int v5_2;
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v2_0;
        String v9_2;
        String v17_1;
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v7_3;
        int v6_1;
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Exception v0_8 = this.g;
        int v4_0 = "postTiktokVideoCommentHistory";
        if (v0_8 == null) {
            kotlin.ResultKt.throwOnFailure(p22);
            Exception v0_0 = this.h.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "body.data");
            v7_3 = this.i;
            v5_2 = v0_0.length;
            v10_0 = v0_0;
            v9_2 = this.j;
            v6_1 = 0;
            while (v6_1 < v5_2) {
                String v8_6 = ((String) v10_0[v6_1]);
                if ((v8_6 != null) && (v8_6.length() != 0)) {
                    Exception v0_23 = new StringBuilder();
                    v0_23.append("---msgId--");
                    v0_23.append(v8_6);
                    com.yunke.util.j.c(v4_0, v0_23.toString());
                    String v11_5 = v7_3;
                    try {
                        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v12 = v8_6;
                        try {
                            long v13_0 = v10_0;
                            v10_0 = 0;
                            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v18_1 = v2_2;
                            v2_0 = v12;
                            v17_1 = v4_0;
                            v4_0 = v13_0;
                            String v3_1 = v11_5;
                            try {
                                com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v7_1 = new com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel(v12.toString(), v9_2, 0, 0, 0, 24, 0);
                                this.a = v4_0;
                                this.b = v3_1;
                                this.c = v9_2;
                                this.d = v2_0;
                                this.e = v6_1;
                                this.f = v5_2;
                                this.g = 1;
                                v0_2 = v3_1.insertOrUpdate(v7_1, this);
                                v7_0 = v18_1;
                            } catch (Exception v0_1) {
                                v11_1 = v17_1;
                                v7_0 = v18_1;
                                v10_0 = v4_0;
                                v8_2 = v9_2;
                                v9_0 = v3_1;
                            }
                            if (v0_2 != v7_0) {
                                v10_0 = v4_0;
                                v8_2 = v9_2;
                                v9_0 = v3_1;
                                try {
                                    String v3_6 = ((Number) v0_2).longValue();
                                    Exception v0_16 = new StringBuilder();
                                    v0_16.append("---当前插入结果--");
                                    v0_16.append(v3_6);
                                    v11_1 = v17_1;
                                    try {
                                        com.yunke.util.j.c(v11_1, v0_16.toString());
                                    } catch (Exception v0_1) {
                                    }
                                    v6_1++;
                                    v2_2 = v7_0;
                                    v7_3 = v9_0;
                                    v4_0 = v11_1;
                                    v9_2 = v8_2;
                                } catch (Exception v0_1) {
                                    v11_1 = v17_1;
                                }
                            } else {
                                return v7_0;
                            }
                        } catch (Exception v0_1) {
                            v7_0 = v2_0;
                            v3_1 = 0;
                            v2_0 = v12;
                            v11_1 = v4_0;
                        }
                    } catch (Exception v0_1) {
                        v7_0 = v2_2;
                        v2_0 = v8_6;
                        v3_1 = v11_5;
                    }
                } else {
                    v11_1 = v4_0;
                    String v3_4 = v7_3;
                    int v4_2 = v10_0;
                    v7_0 = v2_2;
                    com.yunke.util.j.c(v11_1, "---msgId为空，跳过---");
                    v10_0 = v4_2;
                    v8_2 = v9_2;
                    v9_0 = v3_4;
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            if (v0_8 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_2 = this.f;
                v6_1 = this.e;
                com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v7_5 = ((String) this.d);
                v8_2 = ((String) this.c);
                v9_0 = ((com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao) this.b);
                v10_0 = ((Object[]) this.a);
                try {
                    kotlin.ResultKt.throwOnFailure(p22);
                    v7_0 = v2_2;
                    v2_0 = v7_5;
                    v0_2 = p22;
                    v17_1 = "postTiktokVideoCommentHistory";
                } catch (Exception v0_1) {
                    String v11_2 = v7_0;
                    v7_0 = v2_0;
                    v2_0 = v11_2;
                    v11_1 = "postTiktokVideoCommentHistory";
                }
            }
        }
        Exception v0_3 = v0_1.getMessage();
        String v3_3 = new StringBuilder();
        v3_3.append("插入消息ID: ");
        v3_3.append(v2_0);
        v3_3.append(" 失败: ");
        v3_3.append(v0_3);
        com.yunke.util.j.c(v11_1, v3_3.toString());
    }
}
