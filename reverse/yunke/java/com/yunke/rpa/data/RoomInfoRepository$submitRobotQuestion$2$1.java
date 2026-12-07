package com.yunke.rpa.data;
final class RoomInfoRepository$submitRobotQuestion$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $language;
    final synthetic String $str;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$submitRobotQuestion$2$1(com.yunke.rpa.data.h p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$str = p2;
        this.$language = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$submitRobotQuestion$2$1(this.this$0, this.$str, this.$language, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$submitRobotQuestion$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.SubmitRobotQuestion v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            String v6_1 = ((com.yunke.rpa.data.c) this.this$0.a.getValue());
            com.yunke.rpa.model.SubmitRobotQuestion v1_1 = new com.yunke.rpa.model.SubmitRobotQuestion(0, 0, 3, 0);
            String v4_1 = this.$language;
            v1_1.setQuestion(this.$str);
            v1_1.setReplyLanguage(v4_1);
            this.label = 1;
            IllegalStateException v5_1 = v6_1.n(v1_1, this);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}
