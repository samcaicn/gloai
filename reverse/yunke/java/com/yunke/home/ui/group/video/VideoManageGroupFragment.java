package com.yunke.home.ui.group.video;
public final class VideoManageGroupFragment extends com.yunke.home.ui.group.ManageGroupFragment {
    public static final com.yunke.home.ui.group.video.VideoManageGroupFragment$Companion Companion;
    public final kotlin.c g;

    static VideoManageGroupFragment()
    {
        com.yunke.home.ui.group.video.VideoManageGroupFragment.Companion = new com.yunke.home.ui.group.video.VideoManageGroupFragment$Companion(0);
        return;
    }

    public VideoManageGroupFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.group.video.VideoManageGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.group.video.VideoManageGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.video.VideoManageGroupViewModel), new com.yunke.home.ui.group.video.VideoManageGroupFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.group.video.VideoManageGroupFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.group.video.VideoManageGroupFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public com.yunke.home.ui.group.ManageGroupViewModel T()
    {
        return this.Z();
    }

    public final com.yunke.home.ui.group.video.VideoManageGroupViewModel Z()
    {
        return ((com.yunke.home.ui.group.video.VideoManageGroupViewModel) this.g.getValue());
    }
}
