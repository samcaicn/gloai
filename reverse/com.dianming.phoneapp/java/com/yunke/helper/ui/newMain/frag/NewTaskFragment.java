package com.yunke.helper.ui.newMain.frag;
public final class NewTaskFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int e = 8;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private final androidx.activity.result.ActivityResultLauncher d;

    static NewTaskFragment()
    {
        return;
    }

    public NewTaskFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel), new com.yunke.helper.ui.newMain.frag.NewTaskFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.newMain.frag.NewTaskFragment$special$$inlined$activityViewModels$default$2(this));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.newMain.frag.NewTaskFragment$special$$inlined$activityViewModels$default$3(this), new com.yunke.helper.ui.newMain.frag.NewTaskFragment$special$$inlined$activityViewModels$default$4(this));
        androidx.activity.result.ActivityResultLauncher v0_6 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.frag.NewTaskFragment$createLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "registerForActivityResul…)\n            }\n        }");
        this.d = v0_6;
        return;
    }

    private final void A()
    {
        com.lxj.xpopup.core.BasePopupView v0_2 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity());
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext()");
        v0_2.r(new com.yunke.helper.dialog.EnterpriseVipDialog(v2, 7)).P();
        return;
    }

    private final void B()
    {
        this.t().s();
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel m(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0)
    {
        return p0.t();
    }

    public static final synthetic void n(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0)
    {
        p0.v();
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0, String p1)
    {
        p0.w(p1);
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0, java.time.LocalDate p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0, java.time.YearMonth p1)
    {
        p0.y(p1);
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.newMain.frag.NewTaskFragment p0)
    {
        p0.B();
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel s()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel t()
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel) this.b.getValue());
    }

    private final boolean u()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.s().N().getValue(), Boolean.TRUE)) || (!com.yunke.helper.ui.home.viewmodel.MainShareViewModel.D.a(((String) this.s().q().getValue())))) {
            return 1;
        } else {
            return 0;
        }
    }

    private final void v()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.s().I().getValue(), Boolean.FALSE)) {
            int v0_2;
            int v0_1 = this.getActivity();
            if (!(v0_1 instanceof com.yunke.helper.ui.newMain.NewMainActivity)) {
                v0_2 = 0;
            } else {
                v0_2 = ((com.yunke.helper.ui.newMain.NewMainActivity) v0_1);
            }
            if (v0_2 != 0) {
                v0_2.I0(new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateClick$2(this));
            }
            return;
        } else {
            int v0_4 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity());
            com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateClick$1 v2_0 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireActivity()");
            v0_4.r(new com.yunke.helper.dialog.AiPointReminderDialog(v2_0, 6).a0(new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateClick$1(this))).P();
            return;
        }
    }

    private final void w(String p8)
    {
        switch (p8.hashCode()) {
            case -1941865580:
                if (p8.equals("locality_tiktok_video_interaction_type")) {
                    if (this.u()) {
                        android.content.Intent v8_2;
                        androidx.activity.result.ActivityResultLauncher v0_4 = this.d;
                        androidx.fragment.app.FragmentActivity v6 = this.requireActivity();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_wechat_video_interaction_type")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_tiktok_video_interaction_type")) {
                                v8_2 = com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity;
                            } else {
                                v8_2 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity;
                            }
                        } else {
                            v8_2 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity;
                        }
                        v0_4.launch(new android.content.Intent(v6, v8_2).putExtra("fromLocalityPage", 1));
                        return;
                    } else {
                        this.A();
                        return;
                    }
                } else {
                }
            case -1668534646:
                if (p8.equals("locality_tiktok_extension_guest_type")) {
                    if (this.u()) {
                        android.content.Intent v8_13;
                        androidx.activity.result.ActivityResultLauncher v0_27 = this.d;
                        androidx.fragment.app.FragmentActivity v5_2 = this.requireActivity();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_tiktok_extension_guest_type")) {
                            v8_13 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity;
                        } else {
                            v8_13 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity;
                        }
                        v0_27.launch(new android.content.Intent(v5_2, v8_13).putExtra("fromLocalityPage", 1));
                        return;
                    } else {
                        this.A();
                        return;
                    }
                } else {
                }
            case -1266283874:
                if (p8.equals("friend")) {
                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity));
                    return;
                } else {
                }
            case -1249105629:
                if (p8.equals("locality_xhs_video_interaction_type")) {
                } else {
                }
                break;
            case -379223043:
                if (p8.equals("locality_xhs_send_video_type")) {
                    if (this.u()) {
                        this.d.launch(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity).putExtra("sendType", p8));
                        return;
                    } else {
                        this.A();
                        return;
                    }
                } else {
                }
            case 114040:
                if (p8.equals("sns")) {
                    this.d.launch(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity));
                    return;
                } else {
                }
            case 3377875:
                if (p8.equals("news")) {
                    this.d.launch(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity));
                    return;
                } else {
                }
            case 94269416:
                if (p8.equals("locality_wechat_video_interaction_type")) {
                } else {
                }
                break;
            case 141369560:
                if (p8.equals("locality_wechat_send_video_type")) {
                } else {
                }
                break;
            case 611513305:
                if (p8.equals("locality_xhs_extension_guest_type")) {
                } else {
                }
                break;
            case 1917623980:
                if (p8.equals("locality_tiktok_send_video_type")) {
                } else {
                }
                break;
            default:
        }
        return;
    }

    private final void x(java.time.LocalDate p2)
    {
        this.t().q(p2);
        return;
    }

    private final void y(java.time.YearMonth p2)
    {
        this.t().g(p2);
        return;
    }

    private final void z()
    {
        this.t().o();
        this.t().p();
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p7, android.view.ViewGroup p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "inflater");
        androidx.compose.runtime.internal.ComposableLambda v7_11 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "requireActivity().window.decorView");
        v7_11.setSystemUiVisibility(9472);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh", Boolean.TYPE).observe(this, new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$1(this));
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
        androidx.compose.ui.platform.ComposeView v0_1 = new androidx.compose.ui.platform.ComposeView(v1, 0, 0, 6, 0);
        v0_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-507256064, 1, new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1(this)));
        return v0_1;
    }

    public void onHiddenChanged(boolean p1)
    {
        super.onHiddenChanged(p1);
        if (!p1) {
            this.z();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (!this.isHidden()) {
            this.z();
        }
        return;
    }
}
