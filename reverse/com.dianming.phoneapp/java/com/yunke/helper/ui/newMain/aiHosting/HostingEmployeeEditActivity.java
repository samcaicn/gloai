package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingEmployeeEditActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$Companion f = None;
    public static final int g = 0;
    private static final String h = "chooseRobotId";
    private static final String i = "chooseRobotName";
    private static final String j = "robotType";
    private static final String k = "robotName";
    private static final String l = "onlyOne";
    private static final String m = "isOther";
    private static final String n = "isCreate";
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;
    private final androidx.activity.result.ActivityResultLauncher c;
    private final androidx.activity.result.ActivityResultLauncher d;
    private final androidx.activity.result.ActivityResultLauncher e;

    static HostingEmployeeEditActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.f = new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.g = 8;
        return;
    }

    public HostingEmployeeEditActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$modelChooseLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…,\n            )\n        }");
        this.b = v0_3;
        androidx.activity.result.ActivityResultLauncher v0_7 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$cloudLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "registerForActivityResul…esChosen(files)\n        }");
        this.c = v0_7;
        androidx.activity.result.ActivityResultLauncher v0_10 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$fullScreenLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "registerForActivityResul…)\n            }\n        }");
        this.d = v0_10;
        androidx.activity.result.ActivityResultLauncher v0_13 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$filePickerLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "registerForActivityResul…ckedFile(uri) }\n        }");
        this.e = v0_13;
        return;
    }

    public static final synthetic android.content.Intent J(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.Q();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher K(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher L(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher M(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher N(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel O(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0)
    {
        return p0.R();
    }

    public static final synthetic void P(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p0, android.net.Uri p1)
    {
        p0.S(p1);
        return;
    }

    private final android.content.Intent Q()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        android.net.Uri v1_1 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "buildRootUri(\n          …imary\",\n                )");
        v0_1.putExtra("android.provider.extra.INITIAL_URI", v1_1);
        return v0_1;
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel R()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) this.a.getValue());
    }

    private final void S(android.net.Uri p7)
    {
        String v0_2 = this.getContentResolver().getType(p7);
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            java.io.File v2 = com.blankj.utilcode.util.s1.g(p7);
            String v1_0 = v0_2;
            String v0_1 = com.yunke.helper.utils.TaskPushFileUtils.a;
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v7_1 = v0_1.e(this, p7);
            if (v7_1 == null) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v7_2 = v2.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "file.name");
                if (v1_0 == null) {
                    v1_0 = "";
                }
                v7_1 = v0_1.d(v7_2, v1_0);
            }
            String v3_1 = v7_1;
            String v1_1 = v2.getAbsolutePath();
            long v4_1 = new StringBuilder();
            v4_1.append("n9 picked file: ");
            v4_1.append(v1_1);
            v4_1.append(" name=");
            v4_1.append(v3_1);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "file");
            if (v0_1.g(this, v2, v3_1, 52428800)) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v7_6 = this.R();
                String v0_3 = v2.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "file.absolutePath");
                v7_6.B(v3_1, v0_3);
            }
            return;
        } else {
            com.yunke.common.util.a.b(this, "无法识别文件，请重新获取");
            return;
        }
    }

    protected void initView()
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        androidx.compose.ui.platform.ComposeView v0_3;
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(this.getWindow(), 0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v7 = this.R();
        androidx.compose.ui.platform.ComposeView v0_2 = this.getIntent();
        androidx.compose.runtime.internal.ComposableLambda v2_1 = 0;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getStringExtra("chooseRobotId");
        }
        int v8;
        if (v0_3 != null) {
            v8 = v0_3;
        } else {
            v8 = "";
        }
        androidx.compose.ui.platform.ComposeView v0_6;
        androidx.compose.ui.platform.ComposeView v0_5 = this.getIntent();
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.getStringExtra("chooseRobotName");
        }
        int v9;
        if (v0_6 != null) {
            v9 = v0_6;
        } else {
            v9 = "";
        }
        androidx.compose.ui.platform.ComposeView v0_7 = this.getIntent();
        if (v0_7 != null) {
            v2_1 = v0_7.getStringExtra("robotType");
        }
        String v10;
        if (v2_1 != null) {
            v10 = v2_1;
        } else {
            v10 = "";
        }
        int v11;
        androidx.compose.ui.platform.ComposeView v0_8 = this.getIntent();
        if ((v0_8 == null) || (v0_8.getBooleanExtra("onlyOne", 1) != 1)) {
            v11 = 0;
        } else {
            v11 = 1;
        }
        int v12;
        androidx.compose.ui.platform.ComposeView v0_10 = this.getIntent();
        if ((v0_10 == null) || (v0_10.getBooleanExtra("isOther", 0) != 1)) {
            v12 = 0;
        } else {
            v12 = 1;
        }
        int v13;
        androidx.compose.ui.platform.ComposeView v0_12 = this.getIntent();
        if ((v0_12 == null) || (v0_12.getBooleanExtra("isCreate", 0) != 1)) {
            v13 = 0;
        } else {
            v13 = 1;
        }
        v7.s(v8, v9, v10, v11, v12, v13);
        androidx.compose.ui.platform.ComposeView v0_16 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v0_16.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1533565261, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$setContentId$view$1$1(this)));
        this.setRootView(v0_16);
        return 0;
    }
}
