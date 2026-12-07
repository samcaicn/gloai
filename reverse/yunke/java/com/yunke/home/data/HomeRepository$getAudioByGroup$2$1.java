package com.yunke.home.data;
final class HomeRepository$getAudioByGroup$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getAudioByGroup$2$1(com.yunke.home.data.HomeRepository p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        this.$pageSize = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.HomeRepository$getAudioByGroup$2$1(this.this$0, this.$groupId, this.$pageNum, this.$pageSize, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getAudioByGroup$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.GetListByGroupRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            String v8_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.GetListByGroupRequest v1_0 = new com.yunke.home.model.request.GetListByGroupRequest("1", this.$groupId, this.$pageNum, this.$pageSize);
            this.label = 1;
            IllegalStateException v7_1 = v8_3.g(v1_0, this);
            if (v7_1 != v0) {
                return v7_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
                return p8;
            }
        }
    }
}
