package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$initViews$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$initViews$2(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v3_1 = new IllegalStateException;
            v3_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_1;
        } else {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            String v0_3 = com.yunke.home.ui.liveStream.interaction.BindRoomFragment.F(this.this$0).getNameStr();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("home_live_platform_link_");
            v1_1.append(v0_3);
            String v4_4 = v4_3.b(v1_1.toString());
            if (v4_4 != null) {
                ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).etLink.setText(v4_4);
            }
            return kotlin.l.a;
        }
    }
}
