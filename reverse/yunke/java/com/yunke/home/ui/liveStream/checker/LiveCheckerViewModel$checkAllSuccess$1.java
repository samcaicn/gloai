package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$checkAllSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $liveCheckVOList;
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$checkAllSuccess$1(java.util.List p1, com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p2, kotlin.coroutines.c p3)
    {
        this.$liveCheckVOList = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$checkAllSuccess$1(this.$liveCheckVOList, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$checkAllSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.data.Resource v6_15 = this.$liveCheckVOList.iterator();
            while (v6_15.hasNext()) {
                String v1_3 = ((com.yunke.home.model.vo.LiveCheckVO) v6_15.next());
                if (!v1_3.isError()) {
                    if (v1_3.isLoading()) {
                        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.loading());
                        return kotlin.l.a;
                    }
                } else {
                    com.android.lib.base.data.Resource$Companion v0_1 = com.android.lib.base.data.Resource.Companion;
                    com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.e(this.this$0).setValue(v0_1.success(d4.a.a(0)));
                    if ((v1_3.getCode() == 2) || (v1_3.getCode() == 3)) {
                        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.e(this.this$0).setValue(v0_1.error(new Exception("图层初始化失败，请确保网络正常后，重启导播台")));
                    }
                    return kotlin.l.a;
                }
            }
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1500, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v5_7 = new IllegalStateException;
                v5_7("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_7;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
        return kotlin.l.a;
    }
}
