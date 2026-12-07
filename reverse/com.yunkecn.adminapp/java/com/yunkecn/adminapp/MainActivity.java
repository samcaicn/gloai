package com.yunkecn.adminapp;
public class MainActivity extends com.getcapacitor.BridgeActivity {

    public MainActivity()
    {
        return;
    }

    static synthetic androidx.core.view.WindowInsetsCompat lambda$onCreate$0(android.view.View p5, androidx.core.view.WindowInsetsCompat p6)
    {
        androidx.core.graphics.Insets v0_2 = p6.getInsets((androidx.core.view.WindowInsetsCompat$Type.systemBars() | androidx.core.view.WindowInsetsCompat$Type.displayCutout()));
        androidx.core.graphics.Insets v1_0 = p6.getInsets(androidx.core.view.WindowInsetsCompat$Type.ime());
        android.view.ViewGroup$MarginLayoutParams v2_1 = ((android.view.ViewGroup$MarginLayoutParams) p5.getLayoutParams());
        v2_1.leftMargin = v0_2.left;
        v2_1.rightMargin = v0_2.right;
        v2_1.topMargin = 0;
        v2_1.bottomMargin = Math.max(v0_2.bottom, v1_0.bottom);
        p5.setLayoutParams(v2_1);
        return p6;
    }

    public void onCreate(android.os.Bundle p3)
    {
        this.registerPlugin(com.yunkecn.adminapp.SysBarPlugin);
        super.onCreate(p3);
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(this.getWindow(), 0);
        this.getWindow().setStatusBarColor(0);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(this.findViewById(com.getcapacitor.android.R$id.webview), new com.yunkecn.adminapp.MainActivity$$ExternalSyntheticLambda0());
        return;
    }
}
