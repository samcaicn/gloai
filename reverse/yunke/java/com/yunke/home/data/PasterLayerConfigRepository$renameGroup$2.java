package com.yunke.home.data;
final class PasterLayerConfigRepository$renameGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupName;
    final synthetic long $id;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$renameGroup$2(com.yunke.home.data.PasterLayerConfigRepository p1, String p2, long p3, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$groupName = p2;
        this.$id = p3;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$renameGroup$2(this.this$0, this.$groupName, this.$id, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$renameGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.data.PasterLayerConfigRepository.b(this.this$0).updateGroupName(this.$groupName, this.$id);
            return kotlin.l.a;
        }
    }
}
