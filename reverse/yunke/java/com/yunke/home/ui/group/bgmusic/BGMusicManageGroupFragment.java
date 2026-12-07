package com.yunke.home.ui.group.bgmusic;
public final class BGMusicManageGroupFragment extends com.yunke.home.ui.group.ManageGroupFragment {
    public final kotlin.c g;

    public BGMusicManageGroupFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel), new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public com.yunke.home.ui.group.ManageGroupViewModel T()
    {
        return this.Z();
    }

    public final com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel Z()
    {
        return ((com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel) this.g.getValue());
    }
}
