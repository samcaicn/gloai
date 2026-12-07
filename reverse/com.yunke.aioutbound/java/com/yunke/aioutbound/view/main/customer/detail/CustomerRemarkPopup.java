package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerRemarkPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int u;
    public final String s;
    public final tt0 t;

    public CustomerRemarkPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, String p2, tt0 p3)
    {
        super(p1);
        super.s = p2;
        super.t = p3;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_remark;
    }

    public final void k()
    {
        this.findViewById(jo3.ll_beizhu).setVisibility(0);
        this.findViewById(jo3.tv_key).setVisibility(8);
        this.findViewById(jo3.ll_bottom).setVisibility(8);
        ((android.widget.TextView) this.findViewById(jo3.bv_key)).setText("客户备注");
        android.widget.EditText v0_9 = ((android.widget.EditText) this.findViewById(jo3.tv_value));
        v0_9.setHint("请输入客户备注");
        v0_9.setMaxLines(1000);
        v0_9.setText(this.s);
        v0_9.setSelection(v0_9.getText().length());
        v0_9.requestFocus();
        this.findViewById(jo3.tv_queding1).setOnClickListener(new m9(23, v0_9, this));
        return;
    }
}
