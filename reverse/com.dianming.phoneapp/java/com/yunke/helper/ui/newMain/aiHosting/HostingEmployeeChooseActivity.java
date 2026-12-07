package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingEmployeeChooseActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$Companion c = None;
    public static final int d = 0;
    private static final String e = "robotId";
    private static final String f = "robotName";
    private static final String g = "robotType";
    private static final String h = "robotDescription";
    private static final String i = "onlyChoose";
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;

    static HostingEmployeeChooseActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity.c = new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity.d = 8;
        return;
    }

    public HostingEmployeeChooseActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$employeeEditLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…otRenamed(name)\n        }");
        this.b = v0_3;
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p0)
    {
        p0.N();
        return;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher K(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel L(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p0)
    {
        return p0.O();
    }

    public static final synthetic void M(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p1)
    {
        p0.P(p1);
        return;
    }

    private final void N()
    {
        kotlin.Pair[] v0_4 = this.O().p();
        kotlin.Pair v1_2 = ((String) v0_4.component1());
        kotlin.Pair v2_2 = ((String) v0_4.component2());
        if ((kotlin.text.StringsKt.isBlank(v1_2)) || (kotlin.text.StringsKt.isBlank(v2_2))) {
            this.finish();
            return;
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("robotId", v1_2), kotlin.TuplesKt.to("robotName", v2_2), kotlin.TuplesKt.to("robotType", ((String) v0_4.component3()))}));
            return;
        }
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel O()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) this.a.getValue());
    }

    private final void P(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p14)
    {
        if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.Companion.a()) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.o(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p14.o(), "3"))) {
                int v9 = 0;
            } else {
                v9 = 1;
            }
            int v8;
            androidx.activity.result.ActivityResultLauncher v0_4 = this.b;
            String v5 = p14.n();
            String v6 = p14.l();
            String v7 = p14.o();
            if ((v9 != 0) || (p14.m() != 2)) {
                v8 = 0;
            } else {
                v8 = 1;
            }
            v0_4.launch(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$Companion.b(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.f, this, v5, v6, v7, v8, v9, 0, 64, 0));
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        return;
    }

    public void onBackPressed()
    {
        this.N();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.O().D();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        androidx.compose.runtime.internal.ComposableLambda v0_3;
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.compose.runtime.internal.ComposableLambda v0_1 = this.getIntent();
        if ((v0_1 == null) || (v0_1.getBooleanExtra("onlyChoose", 0) != 1)) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        String v4_1;
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$setContentId$view$1$1 v3_1 = this.O();
        String v4_0 = this.getIntent();
        String v5_0 = 0;
        if (v4_0 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.getStringExtra("robotId");
        }
        String v6_1 = "";
        if (v4_1 == null) {
            v4_1 = "";
        }
        String v7_1;
        String v7_0 = this.getIntent();
        if (v7_0 == null) {
            v7_1 = 0;
        } else {
            v7_1 = v7_0.getStringExtra("robotType");
        }
        if (v7_1 == null) {
            v7_1 = "";
        }
        androidx.compose.ui.platform.ComposeView v8_1 = this.getIntent();
        if (v8_1 != null) {
            v5_0 = v8_1.getStringExtra("robotName");
        }
        if (v5_0 != null) {
            v6_1 = v5_0;
        }
        v3_1.t(v4_1, v7_1, v6_1, v0_3);
        androidx.compose.ui.platform.ComposeView v8_3 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v8_3.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(840113363, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$setContentId$view$1$1(this, v0_3)));
        this.setRootView(v8_3);
        return 0;
    }
}
