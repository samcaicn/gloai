package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionFragment$adapter$2$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment this$0;

    public LocalInteractionFragment$adapter$2$4(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.db.table.InteractionMaterialEntity) p1), ((com.yunke.home.model.db.table.InteractionMaterialEntity) p2));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.db.table.InteractionMaterialEntity p2, com.yunke.home.model.db.table.InteractionMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item2");
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.P(this.this$0).j(p2, p3);
        return;
    }
}
