package com.yunke.home.ui.main.mine;
final class MineViewModel$getBindRobot$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineViewModel this$0;

    public MineViewModel$getBindRobot$1(com.yunke.home.ui.main.mine.MineViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineViewModel$getBindRobot$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineViewModel$getBindRobot$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                androidx.lifecycle.MutableLiveData v4_8 = com.yunke.home.ui.main.mine.MineViewModel.b(this.this$0);
                this.label = 1;
                p4 = v4_8.p(this);
                if (p4 != v0_0) {
                    androidx.lifecycle.MutableLiveData v4_2 = ((com.yunke.home.model.vo.PostInsertNumber) p4);
                    if ((((com.yunke.home.model.vo.PostInsertNumber) p4) == null) || (!com.yunke.home.ui.main.mine.MineViewModel.e(this.this$0, ((com.yunke.home.model.vo.PostInsertNumber) p4)))) {
                        v4_2 = 0;
                    } else {
                    }
                    if (v4_2 == null) {
                        this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.success(v4_2));
                    }
                } else {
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
        } catch (androidx.lifecycle.MutableLiveData v4_6) {
            this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.error(v4_6));
            timber.log.Timber.a.s(v4_6);
        }
        return kotlin.l.a;
    }
}
