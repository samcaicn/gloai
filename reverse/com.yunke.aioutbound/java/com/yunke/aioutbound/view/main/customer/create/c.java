package com.yunke.aioutbound.view.main.customer.create;
public final synthetic class c implements android.view.View$OnClickListener {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic c(int p1, Object p2, Object p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p8)
    {
        com.yunke.aioutbound.view.main.customer.create.ContactGroupAddPopup v0_0 = this.c;
        String v7_4 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.aioutbound.view.main.customer.create.ContactGroupAddPopup v0_2 = ((com.yunke.aioutbound.view.main.customer.create.ContactGroupAddPopup) v0_0);
                String v7_3 = kotlin.text.StringsKt.trim(((android.widget.EditText) v7_4).getText().toString()).toString();
                if (v7_3.length() != 0) {
                    v0_2.s.invoke(v7_3);
                    v0_2.b();
                } else {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, v0_2.getContext(), "群组名称不能为空", 0, 4, 0);
                }
                return;
            default:
                String v7_5 = ((com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter) v7_4);
                com.yunke.aioutbound.view.main.customer.create.ContactGroupAddPopup v0_1 = ((com.yunke.module_api.bean.CustomerGroupBean) v0_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5.a, v0_1.getId())) {
                    v7_5.a = v0_1.getId();
                    v7_5.notifyDataSetChanged();
                }
                return;
        }
    }
}
