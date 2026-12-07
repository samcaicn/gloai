package com.yunke.login;
public class VerifyPhoneActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.login.databinding.ActivityVerifyPhoneBinding a;

    public VerifyPhoneActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.login.databinding.ActivityVerifyPhoneBinding J(com.yunke.login.VerifyPhoneActivity p0)
    {
        return p0.a;
    }

    private void K()
    {
        this.a.editCodePhone.addTextChangedListener(new com.yunke.login.VerifyPhoneActivity$a(this));
        return;
    }

    protected void initView()
    {
        this.a.phoneGroup.setVisibility(0);
        this.a.codeGroup.setVisibility(8);
        this.a.tvSend.setEnabled(0);
        this.a.tvSend.setOnClickListener(this);
        this.K();
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() != this.a.tvSend.getId()) {
            this.a.tvBtn.getId();
            return;
        } else {
            if (!com.yunke.common.utils.g.i(this.a.editCodePhone.getText().toString())) {
                com.yunke.common.util.a.b(this, "请输入正确的手机格式！");
            }
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.login.databinding.ActivityVerifyPhoneBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
