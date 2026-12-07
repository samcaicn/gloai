package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionTabFragment$showAddGroupDialog$1$onSave$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.ui.dialog.AddGroupDialog $dialogView;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment this$0;

    public LocalInteractionTabFragment$showAddGroupDialog$1$onSave$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p1, String p2, com.yunke.home.ui.dialog.AddGroupDialog p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$dialogView = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$showAddGroupDialog$1$onSave$1(this.this$0, this.$name, this.$dialogView, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$showAddGroupDialog$1$onSave$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel v4_9 = com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment.E(this.this$0);
            String v1_1 = this.$name;
            this.label = 1;
            p4 = v4_9.i(v1_1, this);
            if (p4 == v0_0) {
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
        if (!((Boolean) p4).booleanValue()) {
            this.$dialogView.p();
            com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment.E(this.this$0).b(this.$name);
            return kotlin.l.a;
        } else {
            kotlin.l v3_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_5, "分组名称重复");
            return kotlin.l.a;
        }
    }
}
