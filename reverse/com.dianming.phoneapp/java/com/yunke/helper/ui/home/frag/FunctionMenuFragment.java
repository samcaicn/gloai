package com.yunke.helper.ui.home.frag;
public final class FunctionMenuFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FragmentFunctionMenuBinding b;

    static FunctionMenuFragment()
    {
        return;
    }

    public FunctionMenuFragment()
    {
        return;
    }

    private final int A()
    {
        int v0_1 = this.requireActivity().getResources().getDimensionPixelSize(this.requireActivity().getResources().getIdentifier("status_bar_height", "dimen", "android"));
        if (v0_1 <= 0) {
            return 100;
        } else {
            return v0_1;
        }
    }

    private final void B()
    {
        androidx.fragment.app.FragmentActivity v1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireActivity()");
        this.E(com.yunke.repository.db.AppDB.Companion.get(v1).getRpaFunctionDao().getAllRpaFunction());
        return;
    }

    private static final void F(com.yunke.helper.ui.home.frag.FunctionMenuFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.requireActivity().startActivity(new android.content.Intent(p3.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity));
        return;
    }

    private static final void G(com.yunke.helper.ui.home.frag.FunctionMenuFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.requireActivity().startActivity(new android.content.Intent(p3.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity));
        return;
    }

    private static final void H(com.yunke.helper.ui.home.frag.FunctionMenuFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.common.util.a.b(p1.requireContext(), "功能适配中，敬请期待");
        return;
    }

    private final void I(int p2, int p3, android.util.SparseIntArray p4, com.yunke.helper.ui.ActivityIntentEntity[] p5)
    {
        if (((com.yunke.helper.ui.IntentGridLayout) this.y().getRoot().findViewById(p2)).c(p4, p5, this.requireActivity())) {
            ((androidx.constraintlayout.widget.Group) this.y().getRoot().findViewById(p3)).setVisibility(0);
            return;
        } else {
            ((androidx.constraintlayout.widget.Group) this.y().getRoot().findViewById(p3)).setVisibility(8);
            return;
        }
    }

    public static synthetic void m(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.G(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.F(p0);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.w(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.u(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.v(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuFragment.H(p0);
        return;
    }

    public static final synthetic void s(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0)
    {
        p0.z();
        return;
    }

    private final void t()
    {
        this.y().tvHelp.setOnClickListener(new com.yunke.helper.ui.home.frag.h(this));
        this.y().ivSusWindow.setOnClickListener(new com.yunke.helper.ui.home.frag.i(this));
        this.y().ivBanner.setOnClickListener(new com.yunke.helper.ui.home.frag.j(this));
        return;
    }

    private static final void u(com.yunke.helper.ui.home.frag.FunctionMenuFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.BrowserUtil.b(p0.getActivity());
        return;
    }

    private static final void v(com.yunke.helper.ui.home.frag.FunctionMenuFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2.requireContext(), com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity);
        com.demon.core.DeMonActivityResult v0_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p2);
        if (v0_1 != null) {
            v0_1.c(v3_2, 0, new com.yunke.helper.ui.home.frag.FunctionMenuFragment$bindListener$lambda$3$$inlined$forActivityResult$default$1(p2));
            return;
        } else {
            return;
        }
    }

    private static final void w(com.yunke.helper.ui.home.frag.FunctionMenuFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2.requireActivity(), com.yunke.helper.ui.web.WebActivity);
        v3_2.putExtra("url", "https://www.yunkecn.com/website/article/18088?level=2&code=0113R7000IhrqM1CV2300SlxdJ23R709&state=3");
        p2.startActivity(v3_2);
        return;
    }

    private final void x()
    {
        return;
    }

    private final com.yunke.helper.ui.databinding.FragmentFunctionMenuBinding y()
    {
        com.yunke.helper.ui.databinding.FragmentFunctionMenuBinding v0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        return v0;
    }

    private final void z()
    {
        com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.ui.home.frag.FunctionMenuFragment$getFunctionalFrequency$1(this));
        return;
    }

    public final void C()
    {
        android.widget.ImageView v0_11 = this.y().clTitle.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        android.widget.ImageView v0_16 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v0_11);
        v0_16.setMargins(0, com.yunke.common.utils.b0.e("key_notch_height", 0), 0, 0);
        this.y().clTitle.setLayoutParams(v0_16);
        if ((!com.yunke.helper.j.c().h()) || (com.yunke.login.l0.A().x())) {
            this.y().ivBanner.setVisibility(8);
            return;
        } else {
            if (new java.util.Date().getTime() <= 1633147199000) {
                this.y().ivBanner.setVisibility(0);
                return;
            } else {
                this.y().ivBanner.setVisibility(8);
                return;
            }
        }
    }

    public final void D()
    {
        this.C();
        this.B();
        return;
    }

    public final void E(java.util.List p53)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "rpaModel");
        android.util.SparseIntArray v1_2 = new android.util.SparseIntArray();
        com.yunke.helper.ui.ActivityIntentEntity[] v2_14 = p53.iterator();
        while (v2_14.hasNext()) {
            int v3_81 = ((com.yunke.repository.db.table.RpaFunctionModel) v2_14.next());
            v1_2.put(v3_81.getId(), v3_81.getValue());
            if (v3_81.getId() == 107) {
                com.yunke.common.utils.b0.q("key_red_envelope", v3_81.getValue());
            }
        }
        com.yunke.helper.ui.ActivityIntentEntity[] v2_6 = new com.yunke.helper.ui.ActivityIntentEntity().m("文章库").z(94).h(2131232593).p(new com.yunke.helper.ui.home.frag.e(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "ActivityIntentEntity()\n …  )\n                    }");
        void v0_2 = this.I(2131363345, 2131363972, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v2_6}));
        com.yunke.helper.ui.ActivityIntentEntity v9_12 = new com.yunke.helper.ui.ActivityIntentEntity().m("备份好友").z(141).h(2131232529).a(com.yunke.helper.ui.AddFragmentActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_12, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("通讯录好友").z(16).h(2131232529).a(com.yunke.helper.ui.ContactAddFriendSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("群内好友").z(1).h(2131232419).a(com.yunke.helper.ui.GroupAddFriendSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("附近好友").z(50).h(2131232053).a(com.yunke.helper.ui.AddNearPeopleActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("手动输入加人").z(143).h(2131232255).a(com.yunke.helper.ui.inputAdd.InputAddMainActivity).k(2131232374), "ActivityIntentEntity()\n …R.drawable.icon_new_home)");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("验证消息").z(30).h(2131232607).a(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        int v15_10 = new com.yunke.helper.ui.ActivityIntentEntity().m("通讯录加人").z(149).h(2131231535).k(2131232374).a(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_10, "ActivityIntentEntity()\n …HomeActivity::class.java)");
        void v0_1 = v0_2.I(2131363346, 2131363973, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v9_12, v15_10}));
        com.yunke.helper.ui.ActivityIntentEntity v8_11 = new com.yunke.helper.ui.ActivityIntentEntity().m("发图文到好友").z(6).h(2131232215).a(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("发图文到群").z(5).h(2131232412).a(com.yunke.helper.ui.MassSendGroupSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity v10_10 = new com.yunke.helper.ui.ActivityIntentEntity().m("群发助手").z(4).h(2131232418).a(com.yunke.helper.ui.MassSendFriendSettingActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_10, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个好友").z(136).h(2131232404).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendFriendActivity), "ActivityIntentEntity()\n …iendActivity::class.java)");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个群组").z(138).h(2131232405).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendGroupActivity), "ActivityIntentEntity()\n …roupActivity::class.java)");
        int v14_12 = new com.yunke.helper.ui.ActivityIntentEntity().m("转发视频号").z(148).h(2131232612).k(2131232374).a(com.yunke.helper.ui.ChattingCardSendFriendActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_12, "ActivityIntentEntity()\n …iendActivity::class.java)");
        com.yunke.helper.ui.ActivityIntentEntity v12_10 = new com.yunke.helper.ui.ActivityIntentEntity().m("文件分享").z(10).h(2131232411).a(com.yunke.helper.ui.FileMassSendFriendSettingActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_10, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到好友").z(53).h(2131232413).a(com.yunke.helper.ui.GroupMiniProgramActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到群组").z(61).h(2131232414).a(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到好友").z(8).h(2131232450).a(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到群组").z(63).h(2131232403).a(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到好友").z(9).h(2131232363).a(com.yunke.helper.ui.CardMassSendFriendSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到群组").z(62).h(2131232410).a(com.yunke.helper.ui.CardMassSendGroupSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到好友").z(55).h(2131232409).a(com.yunke.helper.ui.GroupPublicSendFriendActivity), "ActivityIntentEntity()\n …va,\n                    )");
        String v4_35 = new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到群组").z(60).h(2131232408).a(com.yunke.helper.ui.GroupPublicSendGroupActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_35, "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity v18 = v10_10;
        com.yunke.helper.ui.ActivityIntentEntity v22 = v12_10;
        com.yunke.helper.ui.ActivityIntentEntity v21 = v14_12;
        void v0_3 = v0_1.I(2131363344, 2131363971, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v8_11, v4_35}));
        com.yunke.helper.ui.ActivityIntentEntity v8_14 = new com.yunke.helper.ui.ActivityIntentEntity().m("转账检测死粉").z(170).h(2131232603).a(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_14, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("消息检测死粉").z(11).h(2131232602).a(com.yunke.helper.ui.MessageDetectDieFansActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("智能清死粉").z(31).h(2131232588).a(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("清理未读消息").z(21).h(2131232561).a(com.yunke.helper.ui.CleanUnreadMessageActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("清理公众号").z(20).h(2131232415).a(com.yunke.helper.ui.CleanPublicAccountActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("群发公告").z(144).h(2131232406).a(com.yunke.helper.ui.GroupAnnouncementActivity).k(2131232374), "ActivityIntentEntity()\n …R.drawable.icon_new_home)");
        int v14_13 = new com.yunke.helper.ui.ActivityIntentEntity().m("删除群备注").z(145).h(2131232448).a(com.yunke.helper.ui.DeleteGroupRemarkActivity).k(2131232374);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_13, "ActivityIntentEntity()\n …R.drawable.icon_new_home)");
        void v0_4 = v0_3.I(2131363348, 2131363975, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v8_14, v14_13}));
        String v4_80 = new com.yunke.helper.ui.ActivityIntentEntity().m("客户同步").z(78).h(2131232160).a(com.yunke.helper.ui.SyncFriendsActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_80, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("文章库").z(94).h(2131232593).p(new com.yunke.helper.ui.home.frag.f(v0_4)), "ActivityIntentEntity()\n …  )\n                    }");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("拆分标签").z(139).h(2131231806).a(com.yunke.helper.ui.BreakUpLabelActivity), "ActivityIntentEntity()\n …va,\n                    )");
        Class v6_12 = new com.yunke.helper.ui.ActivityIntentEntity().m("复制标签").z(140).h(2131231441).a(com.yunke.helper.ui.CopyMoveLabelActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("标签合并").z(151).h(2131231373).a(com.yunke.helper.ui.LabelMergeActivity), "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity v9_22 = new com.yunke.helper.ui.ActivityIntentEntity().m("剔除标签").z(152).h(2131231919).a(com.yunke.helper.ui.LabelRemarksDeleteActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_22, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("标签排除").z(153).h(2131231374).a(com.yunke.helper.ui.LabelRemoveDuplicatesActivity), "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity v11_21 = new com.yunke.helper.ui.ActivityIntentEntity().m("提取共同好友").z(154).h(2131231376).a(com.yunke.helper.ui.LabelExtractCommonFriendsActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_21, "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("一键操作").z(167).h(2131231427).a(com.yunke.helper.ui.EasyShuttleLabelActivity), "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity v13_21 = new com.yunke.helper.ui.ActivityIntentEntity().m("点赞评论").z(142).h(2131232246).a(com.yunke.helper.ui.LikeCommentsActivity).k(2131232374);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_21, "ActivityIntentEntity()\n …R.drawable.icon_new_home)");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("评论").z(19).h(2131232098).a(com.yunke.helper.ui.AutomaticCommentSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("点赞").z(18).h(2131232103).a(com.yunke.helper.ui.AutomaticPraiseSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("九宫格切图").z(59).h(2131232280).a(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("聊天窗口转发").z(68).h(2131232142).a(com.yunke.helper.ui.GroupChatWindowActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("语音转发").z(56).h(2131232553).a(com.yunke.helper.ui.VoiceGroupActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("转发图片").z(42).h(2131233188).a(com.yunke.helper.ui.PhotoSendFriendActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("转发视频").z(41).h(2131233168).a(com.yunke.helper.ui.VideoSendFriendActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("拉人进群").z(26).h(2131232290).a(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("微信运动点赞").z(52).h(2131232467).a(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity), "ActivityIntentEntity()\n …va,\n                    )");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(new com.yunke.helper.ui.ActivityIntentEntity().m("克隆朋友圈").z(40).h(2131232640).a(com.yunke.helper.ui.CopyFriendSnsActivity), "ActivityIntentEntity()\n …va,\n                    )");
        int v3_55 = new com.yunke.helper.ui.ActivityIntentEntity().m("自动换群").z(146).h(2131232610).a(com.yunke.helper.ui.AutomaticGroupChangeActivity).k(2131232374);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_55, "ActivityIntentEntity()\n …R.drawable.icon_new_home)");
        com.yunke.helper.ui.ActivityIntentEntity v34 = v6_12;
        com.yunke.helper.ui.ActivityIntentEntity v36 = v9_22;
        com.yunke.helper.ui.ActivityIntentEntity v38 = v11_21;
        com.yunke.helper.ui.ActivityIntentEntity v40 = v13_21;
        void v0_5 = v0_4.I(2131363343, 2131363970, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v4_80, v3_55}));
        int v3_63 = new com.yunke.helper.ui.ActivityIntentEntity().m("营销素材").z(32).h(2131232447).a(com.yunke.material.MarketingMaterialActivity).n();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_63, "ActivityIntentEntity()\n …               .needVip()");
        com.yunke.helper.ui.ActivityIntentEntity v5_68 = new com.yunke.helper.ui.ActivityIntentEntity().m("海报广场").z(102).h(2131232235).k(2131232374).a(com.yunke.helper.ui.poster.PosterSquareActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_68, "ActivityIntentEntity()\n …va,\n                    )");
        com.yunke.helper.ui.ActivityIntentEntity[] v2_20 = new com.yunke.helper.ui.ActivityIntentEntity().m("关联好友").z(127).h(2131232217).a(com.yunke.helper.ui.associated.AssociatedWechatFriends);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "ActivityIntentEntity()\n …echatFriends::class.java)");
        void v0_6 = v0_5.I(2131363342, 2131363969, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v3_63, v5_68, v2_20}));
        com.yunke.helper.ui.ActivityIntentEntity[] v2_27 = new com.yunke.helper.ui.ActivityIntentEntity().m("客户分享").z(81).h(2131232216).p(new com.yunke.helper.ui.home.frag.g(v0_6));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_27, "ActivityIntentEntity()\n …ontext(), \"功能适配中，敬请期待\") }");
        int v3_78 = new com.yunke.helper.ui.ActivityIntentEntity().m("群内加客户").z(80).h(2131232419).a(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity).n();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_78, "ActivityIntentEntity()\n …               .needVip()");
        com.yunke.helper.ui.ActivityIntentEntity v5_80 = new com.yunke.helper.ui.ActivityIntentEntity().m("添加客户").z(112).h(2131231931).a(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity).n();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_80, "ActivityIntentEntity()\n …               .needVip()");
        v0_6.I(2131363347, 2131363974, v1_2, new com.yunke.helper.ui.ActivityIntentEntity[] {v2_27, v3_78, v5_80}));
        return;
    }

    public void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        this.requireActivity().getWindow().addFlags(-2080374784);
        this.requireActivity().getWindow().setNavigationBarColor(this.getResources().getColor(2131100721, 0));
        this.requireActivity().getWindow().getDecorView().setSystemUiVisibility(8192);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        this.b = com.yunke.helper.ui.databinding.FragmentFunctionMenuBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = this.y().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.B();
        this.D();
        this.x();
        this.t();
        return;
    }
}
