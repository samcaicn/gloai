package com.yunke.helper.ui;
public final class VoiceGroupActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int c = 8;
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;

    static VoiceGroupActivity()
    {
        return;
    }

    public VoiceGroupActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.voice.VoiceViewModel), new com.yunke.helper.ui.VoiceGroupActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.VoiceGroupActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.VoiceGroupActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.VoiceGroupActivity$recordLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…VoiceRecorded()\n        }");
        this.b = v0_3;
        return;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher J(com.yunke.helper.ui.VoiceGroupActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.voice.VoiceViewModel K(com.yunke.helper.ui.VoiceGroupActivity p0)
    {
        return p0.M();
    }

    public static final synthetic void L(com.yunke.helper.ui.VoiceGroupActivity p0, Class p1, com.yunke.helper.ui.voice.VoiceUiModel p2)
    {
        p0.N(p1, p2);
        return;
    }

    private final com.yunke.helper.ui.voice.VoiceViewModel M()
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel) this.a.getValue());
    }

    private final void N(Class p3, com.yunke.helper.ui.voice.VoiceUiModel p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(this, p3);
        v0_1.putExtra("path", p4.q());
        v0_1.putExtra("voiceFlag", p4.t());
        v0_1.putExtra("collect", (p4.u() ^ 1));
        v0_1.putExtra("voiceLength", p4.p());
        this.startActivity(v0_1);
        return;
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
        this.M().M(this.getApplicationContext());
        androidx.compose.ui.platform.ComposeView v2_0 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_0.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(915428158, 1, new com.yunke.helper.ui.VoiceGroupActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_0);
        this.getLifecycle().addObserver(new com.yunke.helper.ui.VoiceGroupActivity$setContentId$1(this));
        return 0;
    }
}
