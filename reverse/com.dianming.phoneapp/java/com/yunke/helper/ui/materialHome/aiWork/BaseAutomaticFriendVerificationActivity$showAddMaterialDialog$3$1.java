package com.yunke.helper.ui.materialHome.aiWork;
final class BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$3$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity c;

    BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$3$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$3$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$3$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        IllegalStateException v0_1;
        IllegalStateException v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_5 = this.c;
            android.app.Activity v3 = v6_5.getCurrentActivity();
            this.a = v6_5;
            this.b = 1;
            Object v1_0 = com.yunke.helper.utils.AddMaterialNewsUtil.a.b(v3, 2, 1, this);
            if (v1_0 != v0_0) {
                v0_1 = v6_5;
                p6 = v1_0;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_1 = ((com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity) this.a);
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        v0_1.addMaterialResult(((java.util.List) p6));
        return kotlin.Unit.INSTANCE;
    }
}
