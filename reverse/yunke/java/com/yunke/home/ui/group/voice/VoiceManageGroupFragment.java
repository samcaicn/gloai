package com.yunke.home.ui.group.voice;
public final class VoiceManageGroupFragment extends com.yunke.home.ui.group.ManageGroupFragment {
    public static final com.yunke.home.ui.group.voice.VoiceManageGroupFragment$Companion Companion;
    public final kotlin.c g;

    static VoiceManageGroupFragment()
    {
        com.yunke.home.ui.group.voice.VoiceManageGroupFragment.Companion = new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$Companion(0);
        return;
    }

    public VoiceManageGroupFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.voice.VoiceManageGroupViewModel), new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.group.voice.VoiceManageGroupFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public com.yunke.home.ui.group.ManageGroupViewModel T()
    {
        return this.Z();
    }

    public final com.yunke.home.ui.group.voice.VoiceManageGroupViewModel Z()
    {
        return ((com.yunke.home.ui.group.voice.VoiceManageGroupViewModel) this.g.getValue());
    }
}
