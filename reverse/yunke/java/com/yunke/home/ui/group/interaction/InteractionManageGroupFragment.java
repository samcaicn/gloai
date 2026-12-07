package com.yunke.home.ui.group.interaction;
public final class InteractionManageGroupFragment extends com.yunke.home.ui.group.ManageGroupFragment {
    public static final com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$Companion Companion;
    public final kotlin.c g;

    static InteractionManageGroupFragment()
    {
        com.yunke.home.ui.group.interaction.InteractionManageGroupFragment.Companion = new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$Companion(0);
        return;
    }

    public InteractionManageGroupFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel), new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public com.yunke.home.ui.group.ManageGroupViewModel T()
    {
        return this.Z();
    }

    public final com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel Z()
    {
        return ((com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel) this.g.getValue());
    }
}
