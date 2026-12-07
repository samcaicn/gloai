package com.yunke.login;
public class LoginAgreementDialog extends com.lxj.xpopup.core.BottomPopupView {
    private com.yunke.login.LoginAgreementDialog$c w;

    public LoginAgreementDialog(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public static synthetic void V(com.yunke.login.LoginAgreementDialog p0, android.view.View p1)
    {
        p1 = p0.w;
        if (p1 != null) {
            p1.a();
        }
        p0.t();
        return;
    }

    public static synthetic void W(com.yunke.login.LoginAgreementDialog p0, android.view.View p1)
    {
        p1 = p0.w;
        if (p1 != null) {
            p1.b();
        }
        p0.t();
        return;
    }

    static bridge synthetic com.yunke.login.LoginAgreementDialog$c X(com.yunke.login.LoginAgreementDialog p0)
    {
        return p0.w;
    }

    private void setAgreementText(android.widget.TextView p8)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("新用户将自动注册");
        v0_1.append(com.blankj.utilcode.util.h.l());
        v0_1.append("，并同意相关《用户协议》");
        int v0_2 = v0_1.toString();
        int v1_1 = new StringBuilder();
        v1_1.append(v0_2);
        v1_1.append(" ");
        v1_1.append("、《隐私政策》");
        v1_1.append("，点击同意即表示你已阅读并同意全部条款 ");
        int v1_3 = v1_1.toString();
        android.text.SpannableString v2_4 = new android.text.SpannableString(v1_3);
        int v3_1 = this.getResources().getColor(com.yunke.login.R$color.label_blue_text);
        com.yunke.login.LoginAgreementDialog$a v4_2 = new com.yunke.login.LoginAgreementDialog$a(this, v3_1);
        int v0_3 = v0_2.indexOf("《用户协议》");
        v2_4.setSpan(v4_2, v0_3, (v0_3 + 6), 17);
        int v0_5 = new com.yunke.login.LoginAgreementDialog$b(this, v3_1);
        int v1_4 = v1_3.indexOf("《隐私政策》");
        v2_4.setSpan(v0_5, v1_4, (v1_4 + 6), 17);
        p8.setText(v2_4);
        p8.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        p8.setHighlightColor(0);
        return;
    }

    protected void J()
    {
        super.J();
        this.findViewById(com.yunke.login.R$id.sl_btn).setOnClickListener(new com.yunke.login.j0(this));
        this.findViewById(com.yunke.login.R$id.sl_cancel).setOnClickListener(new com.yunke.login.k0(this));
        android.widget.TextView v0_3 = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.tv_title));
        String v1_3 = new StringBuilder();
        v1_3.append("欢迎使用");
        v1_3.append(com.blankj.utilcode.util.h.l());
        v1_3.append("APP");
        v0_3.setText(v1_3.toString());
        this.setAgreementText(((android.widget.TextView) this.findViewById(com.yunke.login.R$id.tv_content)));
        return;
    }

    public com.yunke.login.LoginAgreementDialog Y(com.yunke.login.LoginAgreementDialog$c p1)
    {
        this.w = p1;
        return this;
    }

    protected int getImplLayoutId()
    {
        return com.yunke.login.R$layout.dialog_login_agreement;
    }
}
