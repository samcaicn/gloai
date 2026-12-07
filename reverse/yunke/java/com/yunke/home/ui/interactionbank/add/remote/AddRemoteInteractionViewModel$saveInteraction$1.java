package com.yunke.home.ui.interactionbank.add.remote;
final class AddRemoteInteractionViewModel$saveInteraction$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.InteractionAction $interactionAction;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel this$0;

    public AddRemoteInteractionViewModel$saveInteraction$1(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p1, com.yunke.api.live.model.InteractionAction p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$interactionAction = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$saveInteraction$1(this.this$0, this.$interactionAction, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$saveInteraction$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.InteractionAction v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_8 = com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.a(this.this$0);
                com.yunke.api.live.model.InteractionAction v1_2 = this.$interactionAction;
                this.label = 1;
                if (v4_8.c(v1_2, this) != v0_0) {
                    com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(this.$interactionAction));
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
        } catch (com.android.lib.base.data.Resource v4_3) {
            timber.log.Timber.a.s(v4_3);
            com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v4_3));
        }
        return kotlin.l.a;
    }
}
