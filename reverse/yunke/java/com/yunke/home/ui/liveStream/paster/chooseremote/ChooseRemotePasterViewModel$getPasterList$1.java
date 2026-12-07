package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChooseRemotePasterViewModel$getPasterList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel this$0;

    public ChooseRemotePasterViewModel$getPasterList$1(String p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p2, kotlin.coroutines.c p3)
    {
        this.$groupId = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPasterList$1(this.$groupId, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPasterList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource v5_2;
        com.android.lib.base.utils.common.SingleLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_7 = this.$groupId;
                if (v5_7 != null) {
                    com.android.lib.base.data.Resource$Companion v1_4 = this.this$0;
                    this.label = 2;
                    p5 = com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.a(v1_4, v5_7, this);
                    if (p5 != v0_0) {
                        v5_2 = ((java.util.List) p5);
                        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v5_2));
                    }
                } else {
                    com.android.lib.base.data.Resource v5_1 = this.this$0;
                    this.label = 1;
                    p5 = com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.c(v5_1, this);
                    if (p5 != v0_0) {
                        v5_2 = ((java.util.List) p5);
                    } else {
                    }
                }
                return v0_0;
            } else {
                if (v1_0 == 1) {
                    kotlin.e.b(p5);
                } else {
                    if (v1_0 != 2) {
                        kotlin.l v4_1 = new IllegalStateException;
                        v4_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v4_1;
                    } else {
                        kotlin.e.b(p5);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v5_4) {
            com.android.lib.base.data.Resource$Companion v1_2 = new Object[0];
            timber.log.Timber.a.f(v5_4, "获取贴片列表失败", v1_2);
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_4));
        }
        return kotlin.l.a;
    }
}
