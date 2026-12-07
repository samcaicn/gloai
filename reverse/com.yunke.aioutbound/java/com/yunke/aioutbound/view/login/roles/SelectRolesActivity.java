package com.yunke.aioutbound.view.login.roles;
public final class SelectRolesActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final d24 Companion = None;
    public static final String EXTRA_PHONE = "phone";
    private String phone;

    static SelectRolesActivity()
    {
        com.yunke.aioutbound.view.login.roles.SelectRolesActivity.Companion = new d24();
        return;
    }

    public SelectRolesActivity()
    {
        this.phone = "";
        return;
    }

    private final boolean checkAgreement()
    {
        boolean v2_2 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v2_2) {
            boolean v2_3 = v2_2.checkbox;
            if ((v2_3) && (v2_3.isChecked() == 1)) {
                return 1;
            }
        }
        return 0;
    }

    public static synthetic void l(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.roles.SelectRolesActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.roles.SelectRolesActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.roles.SelectRolesActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.roles.SelectRolesActivity.setListener$lambda$3(p0, p1);
        return;
    }

    private final void setAgreementText()
    {
        androidx.appcompat.widget.AppCompatTextView v1_2 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_3 = v1_2.tvText;
            if (v1_3 != null) {
                x8.a(v1_3, 0, 0, 0, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p2, android.view.View p3)
    {
        android.content.Intent v3_1 = new android.content.Intent(p2, com.yunke.aioutbound.view.login.reg.EntRegActivity);
        v3_1.putExtra("phone", p2.phone);
        p2.startActivity(v3_1);
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p2, android.view.View p3)
    {
        android.content.Intent v3_1 = new android.content.Intent(p2, com.yunke.aioutbound.view.login.reg.PersonalRegActivity);
        v3_1.putExtra("phone", p2.phone);
        p2.startActivity(v3_1);
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.login.roles.SelectRolesActivity p0, android.view.View p1)
    {
        int v0_3;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) p0.viewBinding());
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.checkbox;
        }
        if (v0_3 != 0) {
            v0_3.setChecked((v0_3.isChecked() ^ 1));
        }
        return;
    }

    public void initData()
    {
        String v0_2 = ((com.yunke.aioutbound.view.login.roles.SelectRolesViewModel) this.viewModel());
        if (v0_2 != null) {
            String v1_1 = this.getApplicationContext();
            v1_1.getClass();
            v0_2.loadData(v1_1);
        }
        String v0_1 = this.getIntent().getStringExtra("phone");
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.phone = v0_1;
        this.setAgreementText();
        return;
    }

    public void setListener()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_4.ibBack;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new c24(this, 0));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.btnRegEnt;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new c24(this, 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.btnRegPersonal;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new c24(this, 2));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = ((com.yunke.aioutbound.databinding.ActivitySelectRolesBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_10 = v0_9.clAgreement;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new c24(this, 3));
            }
        }
        return;
    }
}
