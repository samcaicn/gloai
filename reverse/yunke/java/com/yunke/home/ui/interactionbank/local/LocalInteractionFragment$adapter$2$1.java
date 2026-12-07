package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment this$0;

    public LocalInteractionFragment$adapter$2$1(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.vo.InteractionDetailVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.vo.InteractionDetailVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.this$0), 0, 0, new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$adapter$2$1$1(this.this$0, p8, 0), 3, 0);
        return;
    }
}
