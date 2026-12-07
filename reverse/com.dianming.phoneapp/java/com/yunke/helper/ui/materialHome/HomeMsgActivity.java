package com.yunke.helper.ui.materialHome;
public final class HomeMsgActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private final kotlin.Lazy a;
    private final kotlin.jvm.functions.Function0 b;
    private final androidx.compose.runtime.MutableState c;

    static HomeMsgActivity()
    {
        return;
    }

    public HomeMsgActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel), new com.yunke.helper.ui.materialHome.HomeMsgActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.HomeMsgActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.HomeMsgActivity$special$$inlined$viewModels$default$3(0, this));
        this.b = new com.yunke.helper.ui.materialHome.HomeMsgActivity$onBackRemembered$1(this);
        this.c = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
        return;
    }

    public static final synthetic kotlin.jvm.functions.Function0 J(com.yunke.helper.ui.materialHome.HomeMsgActivity p0)
    {
        return p0.b;
    }

    public static final synthetic boolean K(com.yunke.helper.ui.materialHome.HomeMsgActivity p0)
    {
        return p0.Q();
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel L(com.yunke.helper.ui.materialHome.HomeMsgActivity p0)
    {
        return p0.R();
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.HomeMsgActivity p0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.HomeMsgActivity p0, kotlin.jvm.functions.Function1 p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.HomeMsgActivity p0, boolean p1)
    {
        p0.U(p1);
        return;
    }

    private final boolean P()
    {
        boolean v0_1;
        if (android.os.Build$VERSION.SDK_INT < 30) {
            v0_1 = "android.permission.WRITE_SETTINGS";
        } else {
            v0_1 = "android.permission.POST_NOTIFICATIONS";
        }
        return com.hjq.permissions.g0.j(this, new String[] {v0_1}));
    }

    private final boolean Q()
    {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel R()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel) this.a.getValue());
    }

    private final void S(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent p3)
    {
        if (!(p3 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenTaskDetails)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenBrowseMsg.a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p3, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenSwitchEnterprise.a)) {
                    android.content.Intent v3_2 = new android.content.Intent();
                    v3_2.setClass(this, com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                    v3_2.putExtra("userId", com.yunke.common.i.d().getUserId());
                    v3_2.putExtra("phone", com.yunke.common.i.d().getPhone());
                    v3_2.putExtra("type", 1);
                    this.startActivity(v3_2);
                }
                return;
            } else {
                android.content.Intent v3_4 = new android.content.Intent();
                v3_4.putExtra("title", "文章浏览消息");
                v3_4.putExtra("fragment", "browsing");
                v3_4.setClass(this, com.yunke.helper.ui.AddFragmentActivity);
                this.startActivity(v3_4);
                return;
            }
        } else {
            String v0_13 = new android.content.Intent();
            v0_13.putExtra("task_key", ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenTaskDetails) p3).d());
            v0_13.setClass(this, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity);
            this.startActivity(v0_13);
            return;
        }
    }

    private final void T(kotlin.jvm.functions.Function1 p4)
    {
        com.yunke.helper.ui.materialHome.HomeMsgActivity$requestNotifyPermission$1 v1_3;
        com.hjq.permissions.g0 v0_0 = com.hjq.permissions.g0.a0(this);
        if (android.os.Build$VERSION.SDK_INT < 30) {
            v1_3 = "android.permission.WRITE_SETTINGS";
        } else {
            v1_3 = "android.permission.POST_NOTIFICATIONS";
        }
        v0_0.q(new String[] {v1_3})).s(new com.yunke.helper.ui.materialHome.HomeMsgActivity$requestNotifyPermission$1(p4, this));
        return;
    }

    private final void U(boolean p2)
    {
        this.c.setValue(Boolean.valueOf(p2));
        return;
    }

    protected void initView()
    {
        com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_task_refresh").observe(this, new com.yunke.helper.ui.materialHome.HomeMsgActivity$initView$1(this));
        com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_sys_refresh").observe(this, new com.yunke.helper.ui.materialHome.HomeMsgActivity$initView$2(this));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.U(this.P());
        this.R().r();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        this.U(this.P());
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.compose.ui.platform.ComposeView v2_1 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-933981248, 1, new com.yunke.helper.ui.materialHome.HomeMsgActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
