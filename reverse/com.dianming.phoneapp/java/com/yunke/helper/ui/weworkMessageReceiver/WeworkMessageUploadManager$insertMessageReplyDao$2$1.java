package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$insertMessageReplyDao$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final synthetic java.util.List f;
    final synthetic com.yunke.repository.db.dao.MessageReplyDao g;
    final synthetic String h;

    WeworkMessageUploadManager$insertMessageReplyDao$2$1(java.util.List p1, com.yunke.repository.db.dao.MessageReplyDao p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2$1(this.f, this.g, this.h, p5);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.yunke.repository.db.table.MessageReplyModel v9_0;
        String v8_1;
        String v5_2;
        String v5_0;
        java.util.Iterator v6_1;
        Exception v0_8;
        com.yunke.repository.db.table.MessageReplyModel v7_0;
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Exception v0_7 = this.e;
        try {
            if (v0_7 == null) {
                kotlin.ResultKt.throwOnFailure(p18);
                v5_2 = this.g;
                v9_0 = this.h;
                v6_1 = this.f.iterator();
                if (!v6_1.hasNext()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    String v8_3 = ((String) v6_1.next());
                    Exception v0_18 = new StringBuilder();
                    v0_18.append("insertMessageReplyDao---msgId--");
                    v0_18.append(v8_3);
                    com.yunke.util.j.c("WeworkMessageUploadManager", v0_18.toString());
                    try {
                        com.yunke.repository.db.table.MessageReplyModel v7_4 = new com.yunke.repository.db.table.MessageReplyModel(v8_3, v9_0, 0, 0, 0, 24, 0);
                        this.a = v5_2;
                        this.b = v9_0;
                        this.c = v6_1;
                        this.d = v8_3;
                        this.e = 1;
                        v0_8 = v5_2.insertOrUpdate(v7_4, this);
                    } catch (Exception v0_13) {
                        v8_1 = v5_2;
                        v5_0 = v8_3;
                        v7_0 = v9_0;
                    }
                    if (v0_8 != v2_1) {
                        v8_1 = v5_2;
                        v5_0 = v8_3;
                        v7_0 = v9_0;
                        com.yunke.repository.db.table.MessageReplyModel v9_1 = ((Number) v0_8).longValue();
                        Exception v0_11 = new StringBuilder();
                        v0_11.append("insertMessageReplyDao---当前插入结果--");
                        v0_11.append(v9_1);
                        com.yunke.util.j.c("WeworkMessageUploadManager", v0_11.toString());
                        v9_0 = v7_0;
                        v5_2 = v8_1;
                    } else {
                        return v2_1;
                    }
                }
            } else {
                if (v0_7 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v5_0 = ((String) this.d);
                    v6_1 = ((java.util.Iterator) this.c);
                    v7_0 = ((String) this.b);
                    v8_1 = ((com.yunke.repository.db.dao.MessageReplyDao) this.a);
                    kotlin.ResultKt.throwOnFailure(p18);
                    v0_8 = p18;
                }
            }
        } catch (Exception v0_13) {
        }
        Exception v0_21 = v0_13.getMessage();
        com.yunke.repository.db.table.MessageReplyModel v9_3 = new StringBuilder();
        v9_3.append("insertMessageReplyDao--插入消息ID: ");
        v9_3.append(v5_0);
        v9_3.append(" 失败: ");
        v9_3.append(v0_21);
        com.yunke.util.j.c("WeworkMessageUploadManager", v9_3.toString());
    }
}
