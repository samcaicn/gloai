package com.yunke.helper.script;
final class FriendInfoScript$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.entity.LanTuInfoEntity b;

    FriendInfoScript$d(com.yunke.common.net.entity.LanTuInfoEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.FriendInfoScript$d(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.FriendInfoScript$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.util.j.d("--准备启动界面--");
            String v0_2 = new android.content.Intent();
            v0_2.putExtra("lantu_info", this.b);
            v0_2.addFlags(268435456);
            v0_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.web.LanTuWebActivity);
            com.yunke.helper.UiApp.mContext.startActivity(v0_2);
            return kotlin.Unit.INSTANCE;
        }
    }
}
