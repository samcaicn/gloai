package com.yunke.home.ui.task.detail;
public final class TaskDetailFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.task.detail.TaskDetailFragment$Companion Companion;
    public final kotlin.c a;
    public String b;
    public final j4.l c;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final kotlin.c g;

    static TaskDetailFragment()
    {
        com.yunke.home.ui.task.detail.TaskDetailFragment.Companion = new com.yunke.home.ui.task.detail.TaskDetailFragment$Companion(0);
        return;
    }

    public TaskDetailFragment()
    {
        kotlin.c v0_18 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.task.detail.TaskDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.task.detail.TaskDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.task.detail.TaskDetailViewModel), new com.yunke.home.ui.task.detail.TaskDetailFragment$special$$inlined$viewModels$default$3(v0_18), new com.yunke.home.ui.task.detail.TaskDetailFragment$special$$inlined$viewModels$default$4(0, v0_18), new com.yunke.home.ui.task.detail.TaskDetailFragment$special$$inlined$viewModels$default$5(this, v0_18));
        this.b = "";
        this.c = new com.yunke.home.ui.task.detail.TaskDetailFragment$onPlayClick$1(this);
        this.d = kotlin.d.a(new com.yunke.home.ui.task.detail.TaskDetailFragment$frontVideoAdapter$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.task.detail.TaskDetailFragment$backVideoAdapter$2(this));
        this.f = kotlin.d.a(new com.yunke.home.ui.task.detail.TaskDetailFragment$audioAdapter$2(this));
        this.g = kotlin.d.a(new com.yunke.home.ui.task.detail.TaskDetailFragment$musicAudioAdapter$2(this));
        return;
    }

    public static final synthetic j4.l A(com.yunke.home.ui.task.detail.TaskDetailFragment p0)
    {
        return p0.c;
    }

    private final void N()
    {
        com.gyf.immersionbar.i.m0(this.requireActivity()).f0(1, 1045220557).E();
        ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.task.detail.TaskDetailFragment$b(this));
        return;
    }

    private final void O()
    {
        androidx.lifecycle.LiveData v0_1 = this.K().d();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.task.detail.TaskDetailFragment$a v3_1 = new com.yunke.home.ui.task.detail.TaskDetailFragment$a;
        v3_1(new com.yunke.home.ui.task.detail.TaskDetailFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.task.detail.TaskDetailFragment p0, com.yunke.api.live.model.CurrentTaskResponse p1)
    {
        p0.C(p1);
        return;
    }

    public final void B(com.yunke.api.live.model.CurrentTaskResponse p13)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        String v4_19 = p13.getFrontVideo();
        String v5 = 0;
        if (v4_19 != null) {
            String v4_3 = v4_19.iterator();
            while (v4_3.hasNext()) {
                String v6_2 = ((com.yunke.api.live.model.VideoInfo) v4_3.next());
                v0_1.add(new com.yunke.home.ui.task.detail.c(v6_2.getName(), v6_2.getRealSourceUrl(), "前景视频", 0));
            }
        }
        String v4_4 = p13.getBackVideo();
        if (v4_4 != null) {
            String v4_5 = v4_4.iterator();
            while (v4_5.hasNext()) {
                String v7_5 = ((com.yunke.api.live.model.VideoInfo) v4_5.next());
                v1_1.add(new com.yunke.home.ui.task.detail.c(v7_5.getName(), v7_5.getRealSourceUrl(), "背景视频", 1));
            }
        }
        String v4_6 = p13.getAudio();
        if (v4_6 != null) {
            String v4_7 = v4_6.iterator();
            while (v4_7.hasNext()) {
                String v7_2 = ((com.yunke.api.live.model.AudioInfo) v4_7.next());
                v2_1.add(new com.yunke.home.ui.task.detail.c(v7_2.getName(), v7_2.getRealSourceUrl(), "音频", 2));
            }
        }
        boolean v13_4 = p13.getMusicAudio();
        if (v13_4) {
            boolean v13_5 = v13_4.iterator();
            while (v13_5.hasNext()) {
                String v4_1 = ((com.yunke.api.live.model.AudioInfo) v13_5.next());
                v3_1.add(new com.yunke.home.ui.task.detail.c(v4_1.getName(), v4_1.getRealSourceUrl(), "背景音乐", 3));
            }
        }
        this.F().b(v0_1);
        this.E().b(v1_1);
        this.D().b(v2_1);
        this.G().b(v3_1);
        boolean v13_12 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvFrontVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_12, "rvFrontVideo");
        x.c.s(v13_12, (v0_1.isEmpty() ^ 1));
        boolean v13_15 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvBackVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_15, "rvBackVideo");
        x.c.s(v13_15, (v1_1.isEmpty() ^ 1));
        boolean v13_18 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvAudio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_18, "rvAudio");
        x.c.s(v13_18, (v2_1.isEmpty() ^ 1));
        boolean v13_21 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvMusicAudio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_21, "rvMusicAudio");
        x.c.s(v13_21, (v3_1.isEmpty() ^ 1));
        if ((!v0_1.isEmpty()) || ((!v1_1.isEmpty()) || ((!v2_1.isEmpty()) || (!v3_1.isEmpty())))) {
            v5 = 1;
        }
        androidx.cardview.widget.CardView v12_3 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).cardMaterialInfo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "cardMaterialInfo");
        x.c.s(v12_3, v5);
        return;
    }

    public final void C(com.yunke.api.live.model.CurrentTaskResponse p5)
    {
        android.widget.TextView v0_1 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb());
        String v1_2 = v0_1.tvTaskName;
        int v2_13 = p5.getName();
        if (v2_13 == 0) {
            v2_13 = "未知任务";
        }
        v1_2.setText(v2_13);
        v0_1.tvTaskType.setText(this.J(Integer.valueOf(p5.getType())));
        v0_1.tvPlatform.setText(this.H(p5.getPlatform()));
        v0_1.tvStatus.setText(this.I(Integer.valueOf(p5.getStatus())));
        v0_1.tvDuration.setText(a3.k.b(((long) p5.getDuration())));
        String v1_4 = v0_1.tvStartTime;
        int v2_11 = p5.getStart();
        String v3 = "未设置";
        if (v2_11 == 0) {
            v2_11 = "未设置";
        }
        v1_4.setText(v2_11);
        String v1_5 = v0_1.tvEndTime;
        int v2_12 = p5.getEnd();
        if (v2_12 != 0) {
            v3 = v2_12;
        }
        String v1_7;
        v1_5.setText(v3);
        if (p5.getLiveRadio() != 1) {
            v1_7 = "否";
        } else {
            v1_7 = "是";
        }
        v0_1.tvLiveRadio.setText(v1_7);
        this.B(p5);
        return;
    }

    public final com.yunke.home.ui.task.detail.MaterialAdapter D()
    {
        return ((com.yunke.home.ui.task.detail.MaterialAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.task.detail.MaterialAdapter E()
    {
        return ((com.yunke.home.ui.task.detail.MaterialAdapter) this.e.getValue());
    }

    public final com.yunke.home.ui.task.detail.MaterialAdapter F()
    {
        return ((com.yunke.home.ui.task.detail.MaterialAdapter) this.d.getValue());
    }

    public final com.yunke.home.ui.task.detail.MaterialAdapter G()
    {
        return ((com.yunke.home.ui.task.detail.MaterialAdapter) this.g.getValue());
    }

    public final String H(String p3)
    {
        if (p3 != 0) {
            switch (p3.hashCode()) {
                case -1325936172:
                    if (p3.equals("douyin")) {
                        String v2_10 = this.getString(com.yunke.home.R$string.home_dy);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "getString(...)");
                        return v2_10;
                    }
                case -881000146:
                    if (p3.equals("taobao")) {
                        String v2_9 = this.getString(com.yunke.home.R$string.home_tb);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "getString(...)");
                        return v2_9;
                    }
                case -873713414:
                    if (p3.equals("tiktok")) {
                        return "Tiktok";
                    }
                case -791770330:
                    if (p3.equals("wechat")) {
                        String v2_5 = this.getString(com.yunke.home.R$string.home_wx);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getString(...)");
                        return v2_5;
                    }
                case -444414699:
                    if (p3.equals("pinduoduo")) {
                        String v2_4 = this.getString(com.yunke.home.R$string.home_pdd);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getString(...)");
                        return v2_4;
                    }
                case 945738687:
                    if (p3.equals("meituan")) {
                        String v2_3 = this.getString(com.yunke.home.R$string.home_mt);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getString(...)");
                        return v2_3;
                    }
                case 1138387213:
                    if (p3.equals("kuaishou")) {
                        String v2_2 = this.getString(com.yunke.home.R$string.home_ks);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
                        return v2_2;
                    }
                case 1997822977:
                    if (p3.equals("xiaohongshu")) {
                        String v2_1 = this.getString(com.yunke.home.R$string.home_xhs);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
                        return v2_1;
                    }
                default:
            }
        }
        return "自定义";
    }

    public final String I(Integer p2)
    {
        if ((p2 == 0) || (p2.intValue() != 0)) {
            if ((p2 == 0) || (p2.intValue() != 1)) {
                if ((p2 == 0) || (p2.intValue() != 2)) {
                    if ((p2 == 0) || (p2.intValue() != 3)) {
                        if ((p2 == 0) || (p2.intValue() != 4)) {
                            return "未知状态";
                        } else {
                            return "作废";
                        }
                    } else {
                        return "直播中断";
                    }
                } else {
                    return "直播结束";
                }
            } else {
                return "直播中";
            }
        } else {
            return "未开始";
        }
    }

    public final String J(Integer p4)
    {
        if ((p4 == 0) || (p4.intValue() != 1)) {
            if ((p4 == 0) || (p4.intValue() != 2)) {
                if ((p4 == 0) || (p4.intValue() != 3)) {
                    if ((p4 == 0) || (p4.intValue() != 4)) {
                        if ((p4 == 0) || (p4.intValue() != 6)) {
                            return "未知类型";
                        } else {
                            String v3_4 = this.getString(com.yunke.home.R$string.home_live_room);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getString(...)");
                            return v3_4;
                        }
                    } else {
                        String v3_3 = this.getString(com.yunke.home.R$string.home_green);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getString(...)");
                        return v3_3;
                    }
                } else {
                    String v3_2 = this.getString(com.yunke.home.R$string.home_rh);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getString(...)");
                    return v3_2;
                }
            } else {
                String v3_1 = this.getString(com.yunke.home.R$string.home_sj);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
                return v3_1;
            }
        } else {
            String v3_6 = this.getString(com.yunke.home.R$string.home_lb);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "getString(...)");
            return v3_6;
        }
    }

    public final com.yunke.home.ui.task.detail.TaskDetailViewModel K()
    {
        return ((com.yunke.home.ui.task.detail.TaskDetailViewModel) this.a.getValue());
    }

    public final void L()
    {
        if (this.b.length() <= 0) {
            int v1_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "任务ID不能为空");
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            this.K().e(this.b);
            return;
        }
    }

    public final void M()
    {
        androidx.recyclerview.widget.RecyclerView v0_8 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvFrontVideo;
        v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_8.setAdapter(this.F());
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvBackVideo;
        v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_3.setAdapter(this.E());
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvAudio;
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_7.setAdapter(this.D());
        androidx.recyclerview.widget.RecyclerView v0_11 = ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.getVb()).rvMusicAudio;
        v0_11.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_11.setAdapter(this.G());
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.transition.Transition v2_5;
        super.onCreate(p2);
        androidx.transition.Transition v2_4 = this.getArguments();
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.getString("task_id");
        }
        if (v2_5 == null) {
            v2_5 = "";
        }
        this.b = v2_5;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.N();
        this.M();
        this.O();
        this.L();
        return;
    }
}
