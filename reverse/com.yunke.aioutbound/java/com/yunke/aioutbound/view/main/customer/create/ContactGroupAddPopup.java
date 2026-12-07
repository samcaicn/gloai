package com.yunke.aioutbound.view.main.customer.create;
final class ContactGroupAddPopup extends com.lxj.xpopup.core.CenterPopupView {
    public static final synthetic int t;
    public final zl0 s;

    public ContactGroupAddPopup(android.content.Context p1, zl0 p2)
    {
        super(p1);
        super.s = p2;
        return;
    }

    public final int getImplLayoutId()
    {
        return ap3.popup_contact_group_add;
    }

    public final void k()
    {
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(jo3.et_group_name));
        this.findViewById(jo3.tv_cancel).setOnClickListener(new com.yunke.aioutbound.view.main.customer.create.b(this));
        this.findViewById(jo3.tv_confirm).setOnClickListener(new com.yunke.aioutbound.view.main.customer.create.c(0, v0_2, this));
        return;
    }
}
