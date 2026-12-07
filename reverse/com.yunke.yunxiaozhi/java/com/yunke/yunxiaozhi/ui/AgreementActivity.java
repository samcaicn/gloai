package com.yunke.yunxiaozhi.ui;
public class AgreementActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final String EXTRA_TYPE = "extra_type";
    public static final String TYPE_PRIVACY = "privacy";
    public static final String TYPE_SERVICE = "service";
    private com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper edgeSwipeBackHelper;

    public AgreementActivity()
    {
        return;
    }

    public static void open(android.content.Context p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.yunxiaozhi.ui.AgreementActivity);
        v0_1.putExtra("extra_type", p3);
        p2.startActivity(v0_1);
        return;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p2)
    {
        boolean v0_0 = this.edgeSwipeBackHelper;
        if ((!v0_0) || (!v0_0.handleDispatchTouchEvent(p2))) {
            return super.dispatchTouchEvent(p2);
        } else {
            return 1;
        }
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-AgreementActivity(android.view.View p1)
    {
        this.finish();
        return;
    }

    protected void onCreate(android.os.Bundle p4)
    {
        int v4_7;
        super.onCreate(p4);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyLightStatusBar(this);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_agreement);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyStatusBarTopMargin(this.findViewById(com.yunke.yunxiaozhi.R$id.top_bar), 0);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyBottomSafeAreaInsets(this.findViewById(com.yunke.yunxiaozhi.R$id.tv_content), 0);
        this.edgeSwipeBackHelper = com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper.attach(this);
        this.findViewById(com.yunke.yunxiaozhi.R$id.iv_back).setOnClickListener(new com.yunke.yunxiaozhi.ui.AgreementActivity$$ExternalSyntheticLambda0(this));
        if (this.getIntent() == null) {
            v4_7 = "service";
        } else {
            v4_7 = this.getIntent().getStringExtra("extra_type");
        }
        int v2;
        int v4_9 = "privacy".equals(v4_7);
        android.widget.TextView v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_content));
        if (v4_9 == 0) {
            v2 = com.yunke.yunxiaozhi.R$string.agreement_title_service;
        } else {
            v2 = com.yunke.yunxiaozhi.R$string.agreement_title_privacy;
        }
        int v4_11;
        ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_title)).setText(v2);
        if (v4_9 == 0) {
            v4_11 = com.yunke.yunxiaozhi.R$string.agreement_service_content;
        } else {
            v4_11 = com.yunke.yunxiaozhi.R$string.agreement_privacy_content;
        }
        v1_2.setText(v4_11);
        return;
    }
}
