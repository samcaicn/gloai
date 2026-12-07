package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function5 {
    int a;
    synthetic Object b;
    synthetic boolean c;
    synthetic boolean d;
    synthetic Object e;

    AssistOverlayCoordinator$b(kotlin.coroutines.Continuation p2)
    {
        super(5, p2);
        return;
    }

    public final Object a(com.yunke.helper.assistreply.model.AssistUiState p2, boolean p3, boolean p4, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$b v0_1 = new com.yunke.helper.assistreply.AssistOverlayCoordinator$b(p6);
        v0_1.b = p2;
        v0_1.c = p3;
        v0_1.d = p4;
        v0_1.e = p5;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p7, Object p8, Object p9, Object p10, Object p11)
    {
        return this.a(((com.yunke.helper.assistreply.model.AssistUiState) p7), ((Boolean) p8).booleanValue(), ((Boolean) p9).booleanValue(), ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) p10), ((kotlin.coroutines.Continuation) p11));
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            String v0_1 = this.c;
            boolean v1 = this.d;
            com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest v2_1 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) this.e);
            com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v5_2 = com.yunke.helper.assistreply.AssistReplyManager.a.Y().contains(((com.yunke.helper.assistreply.model.AssistUiState) this.b).k());
            if (v2_1 == null) {
                if (!v1) {
                    if (v0_1 == null) {
                        if (v5_2 != null) {
                            return com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a;
                        } else {
                            return com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b;
                        }
                    } else {
                        return com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.c;
                    }
                } else {
                    return com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.d;
                }
            } else {
                return v2_1.d();
            }
        }
    }
}
