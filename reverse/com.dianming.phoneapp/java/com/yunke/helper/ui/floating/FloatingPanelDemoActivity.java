package com.yunke.helper.ui.floating;
public final class FloatingPanelDemoActivity extends androidx.activity.ComponentActivity {
    public static final int a;

    static FloatingPanelDemoActivity()
    {
        return;
    }

    public FloatingPanelDemoActivity()
    {
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        kotlin.jvm.functions.Function2 v3_1 = this.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "applicationContext");
        com.yunke.helper.floating.FloatingPanelManager.f(v3_1);
        androidx.activity.compose.ComponentActivityKt.setContent$default(this, 0, com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), 1, 0);
        return;
    }
}
