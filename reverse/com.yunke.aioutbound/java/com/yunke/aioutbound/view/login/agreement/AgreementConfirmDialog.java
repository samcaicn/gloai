package com.yunke.aioutbound.view.login.agreement;
public final class AgreementConfirmDialog extends com.lxj.xpopup.core.BottomPopupView {
    public w8 s;

    public AgreementConfirmDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    private final void setAgreementText(android.widget.TextView p5)
    {
        x8.a(p5, new s8(this, 0), new s8(this, 1), this.getContext().getString(com.yunke.lib_common.R$string.login_privacy_suffix), this.getContext().getString(com.yunke.lib_common.R$string.login_user_agreement_dialog_text));
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.dialog_login_agreement;
    }

    public final void k()
    {
        this.findViewById(jo3.sl_btn).setOnClickListener(new t8(this, 0));
        this.findViewById(jo3.sl_cancel).setOnClickListener(new t8(this, 1));
        ((android.widget.TextView) this.findViewById(jo3.tv_title)).setText(this.getContext().getString(com.yunke.lib_common.R$string.login_agreement_dialog_title));
        android.widget.TextView v0_7 = ((android.widget.TextView) this.findViewById(jo3.tv_content));
        v0_7.getClass();
        this.setAgreementText(v0_7);
        return;
    }
}
