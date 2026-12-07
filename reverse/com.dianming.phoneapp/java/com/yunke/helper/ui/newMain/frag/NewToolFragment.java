package com.yunke.helper.ui.newMain.frag;
public final class NewToolFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int d = 8;
    private final kotlin.Lazy b;
    private final androidx.activity.result.ActivityResultLauncher c;

    static NewToolFragment()
    {
        return;
    }

    public NewToolFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel), new com.yunke.helper.ui.newMain.frag.NewToolFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.newMain.frag.NewToolFragment$special$$inlined$activityViewModels$default$2(this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.frag.NewToolFragment$floatSettingLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…)\n            }\n        }");
        this.c = v0_3;
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel m(com.yunke.helper.ui.newMain.frag.NewToolFragment p0)
    {
        return p0.p();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher n(com.yunke.helper.ui.newMain.frag.NewToolFragment p0)
    {
        return p0.c;
    }

    public static final synthetic void o(com.yunke.helper.ui.newMain.frag.NewToolFragment p0, com.yunke.helper.ui.newMain.model.WorkTool p1)
    {
        p0.q(p1);
        return;
    }

    private final com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p()
    {
        return ((com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel) this.b.getValue());
    }

    private final void q(com.yunke.helper.ui.newMain.model.WorkTool p2)
    {
        com.yunke.repository.model.HomeFunctionItem v2_1 = p2.i();
        if (v2_1 != null) {
            com.yunke.helper.ui.newMain.HomeFunctionRouter.a.d(this, v2_1);
            return;
        } else {
            return;
        }
    }

    private final void r()
    {
        this.p().g();
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p7, android.view.ViewGroup p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "inflater");
        androidx.compose.runtime.internal.ComposableLambda v7_9 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "requireActivity().window.decorView");
        v7_9.setSystemUiVisibility(9472);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
        androidx.compose.ui.platform.ComposeView v0_1 = new androidx.compose.ui.platform.ComposeView(v1, 0, 0, 6, 0);
        v0_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1439821018, 1, new com.yunke.helper.ui.newMain.frag.NewToolFragment$onCreateView$1$1(this)));
        return v0_1;
    }

    public void onHiddenChanged(boolean p1)
    {
        super.onHiddenChanged(p1);
        if (!p1) {
            this.r();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (!this.isHidden()) {
            this.r();
        }
        return;
    }
}
