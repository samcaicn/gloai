package com.yunke.aioutbound.view.clue;
public final class ClueNoPermissionActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {

    public ClueNoPermissionActivity()
    {
        return;
    }

    public static synthetic kotlin.Unit h(com.yunke.aioutbound.view.clue.ClueNoPermissionActivity p0)
    {
        return com.yunke.aioutbound.view.clue.ClueNoPermissionActivity.setListener$lambda$0(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.clue.ClueNoPermissionActivity p0)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        android.widget.ImageView v0_1 = ((com.yunke.aioutbound.databinding.ActivityClueNoPermissionBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.ivBack;
            if (v0_2 != null) {
                android.widget.FrameLayout$LayoutParams v1_0 = v0_2.getLayoutParams();
                v1_0.getClass();
                android.widget.FrameLayout$LayoutParams v1_1 = ((android.widget.FrameLayout$LayoutParams) v1_0);
                v1_1.topMargin = com.yunke.lib_common.util.AppUtil.getStatusBarHeight();
                this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_6);
                v0_2.setLayoutParams(v1_1);
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(0);
        this.setStatusBarLightOrDark(0);
        return;
    }

    public void setListener()
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityClueNoPermissionBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.ivBack;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new f(this, 17));
        return;
    }
}
