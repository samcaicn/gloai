package com.yunke.lib_call.window.idle;
final class IdleViewModel$saveCallRecord$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $dbId;
    final synthetic Integer $fallbackTipType;
    final synthetic boolean $isOrdinary;
    final synthetic String $nextContactTime;
    final synthetic String $normalTag;
    final synthetic Integer $progress;
    final synthetic String $summary;
    final synthetic String $taskSubId;
    final synthetic java.util.List $typeList;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$saveCallRecord$1(com.yunke.lib_call.window.idle.IdleViewModel p1, String p2, long p3, java.util.List p5, Integer p6, String p7, String p8, boolean p9, String p10, Integer p11, kotlin.coroutines.Continuation p12)
    {
        this.this$0 = p1;
        this.$taskSubId = p2;
        this.$dbId = p3;
        this.$typeList = p5;
        this.$progress = p6;
        this.$nextContactTime = p7;
        this.$summary = p8;
        this.$isOrdinary = p9;
        this.$normalTag = p10;
        this.$fallbackTipType = p11;
        super(2, p12);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p14, kotlin.coroutines.Continuation p15)
    {
        return new com.yunke.lib_call.window.idle.IdleViewModel$saveCallRecord$1(this.this$0, this.$taskSubId, this.$dbId, this.$typeList, this.$progress, this.$nextContactTime, this.$summary, this.$isOrdinary, this.$normalTag, this.$fallbackTipType, p15);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$saveCallRecord$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.window.idle.IdleViewModel v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p14);
            com.yunke.lib_call.window.idle.IdleViewModel v1_1 = this.this$0;
            String v2_1 = this.$taskSubId;
            long v3 = this.$dbId;
            java.util.List v5 = this.$typeList;
            Integer v6 = this.$progress;
            String v7 = this.$nextContactTime;
            String v8 = this.$summary;
            boolean v9 = this.$isOrdinary;
            String v10 = this.$normalTag;
            Integer v11 = this.$fallbackTipType;
            this.label = 1;
            if (v1_1.getCallRecord(v2_1, v3, v5, v6, v7, v8, v9, v10, v11, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p14);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
