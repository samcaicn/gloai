package com.yunke.home.ui.main.mine;
final class MineViewModel$getHBXBindInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineViewModel this$0;

    public MineViewModel$getHBXBindInfo$1(com.yunke.home.ui.main.mine.MineViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineViewModel$getHBXBindInfo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineViewModel$getHBXBindInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_9 = com.yunke.home.ui.main.mine.MineViewModel.a(this.this$0);
                this.label = 1;
                p4 = v4_9.B(this);
                if (p4 != v0_0) {
                    if (((com.yunke.api.home.model.HBXBindInfo) p4) != null) {
                        com.yunke.home.ui.main.mine.MineViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.api.home.model.HBXBindInfo) p4)));
                    } else {
                        com.yunke.home.ui.main.mine.MineViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                        this = kotlin.l.a;
                        return this;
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
        } catch (com.android.lib.base.data.Resource v4_6) {
            timber.log.Timber.a.s(v4_6);
            com.yunke.home.ui.main.mine.MineViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v4_6));
        }
        return kotlin.l.a;
    }
}
