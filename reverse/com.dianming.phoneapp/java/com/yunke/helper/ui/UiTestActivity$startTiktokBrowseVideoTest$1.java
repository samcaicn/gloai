package com.yunke.helper.ui;
final class UiTestActivity$startTiktokBrowseVideoTest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic String b;
    final synthetic int c;
    final synthetic long d;

    UiTestActivity$startTiktokBrowseVideoTest$1(String p1, int p2, long p3, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p7)
    {
        return new com.yunke.helper.ui.UiTestActivity$startTiktokBrowseVideoTest$1(this.b, this.c, this.d, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.UiTestActivity$startTiktokBrowseVideoTest$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            IllegalStateException v6_4 = this.b;
            int v1_1 = this.c;
            long v3 = this.d;
            this.a = 1;
            IllegalStateException v6_1 = com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt.startSyncTiktokBrowseVideoScript(v6_4, v1_1, v3, this);
            if (v6_1 != v0_0) {
                return v6_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
