package com.yunke.repository.repository.material;
final class MaterialGroupRepository$getMeterialGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int label;
    final synthetic com.yunke.repository.repository.material.MaterialGroupRepository this$0;

    MaterialGroupRepository$getMeterialGroup$2(com.yunke.repository.repository.material.MaterialGroupRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.repository.repository.material.MaterialGroupRepository$getMeterialGroup$2(this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.repository.repository.material.MaterialGroupRepository$getMeterialGroup$2) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Map v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_5 = com.yunke.repository.repository.material.MaterialGroupRepository.access$getMaterial(this.this$0);
            java.util.Map v1_0 = kotlin.collections.MapsKt.emptyMap();
            this.label = 1;
            IllegalStateException v4_1 = v4_5.getMeterialGroup(v1_0, this);
            if (v4_1 != v0_0) {
                return v4_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
