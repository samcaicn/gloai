package com.yunke.rpa.data;
final class HBXDataRepository$pushDanmuInteract$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $content;
    final synthetic int $roomId;
    final synthetic String $userName;
    int label;
    final synthetic com.yunke.rpa.data.b this$0;

    public HBXDataRepository$pushDanmuInteract$2$1(com.yunke.rpa.data.b p1, String p2, String p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$userName = p2;
        this.$content = p3;
        this.$roomId = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.rpa.data.HBXDataRepository$pushDanmuInteract$2$1(this.this$0, this.$userName, this.$content, this.$roomId, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.data.HBXDataRepository$pushDanmuInteract$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            String v13_1 = ((com.yunke.rpa.data.a) this.this$0.a.getValue());
            com.yunke.rpa.model.HBPushRequest v3_1 = new com.yunke.rpa.model.HBPushRequest(this.$userName, 0, 1, 1, this.$content, this.$roomId, 2, 0);
            this.label = 1;
            IllegalStateException v12_1 = v13_1.b(v3_1, this);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
