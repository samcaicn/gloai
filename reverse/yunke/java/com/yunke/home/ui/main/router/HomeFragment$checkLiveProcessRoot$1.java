package com.yunke.home.ui.main.router;
final class HomeFragment$checkLiveProcessRoot$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.router.HomeFragment this$0;

    public HomeFragment$checkLiveProcessRoot$1(com.yunke.home.ui.main.router.HomeFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.router.HomeFragment$checkLiveProcessRoot$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.router.HomeFragment$checkLiveProcessRoot$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        timber.log.Timber$a v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        if (com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isRoot()) {
            String v1_1 = new Object[0];
            timber.log.Timber.a.a("live 进程已获取 root 权限", v1_1);
        } else {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.r("live 进程未获取 root 权限", v2_1);
            com.yunke.home.ui.main.router.HomeFragment.z(this.this$0);
        }
        return kotlin.l.a;
    }
}
