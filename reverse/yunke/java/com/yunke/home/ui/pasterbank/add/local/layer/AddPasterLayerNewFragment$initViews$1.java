package com.yunke.home.ui.pasterbank.add.local.layer;
final class AddPasterLayerNewFragment$initViews$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment this$0;

    public AddPasterLayerNewFragment$initViews$1(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$initViews$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$initViews$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_6 = new IllegalStateException;
            v2_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_6;
        } else {
            kotlin.e.b(p3);
            String v3_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().getBoolean("home_show_paster_tips", 1);
            IllegalStateException v2_4 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.this$0.getVb()).llTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "llTips");
            x.c.s(v2_4, v3_4);
            return kotlin.l.a;
        }
    }
}
