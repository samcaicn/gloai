package com.yunke.helper.ui.wxcontacts.view;
public final class WechatLabelView$initView$2$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookCustomerAddLabelDialog$OnSelectListener {
    final synthetic com.yunke.helper.ui.wxcontacts.view.WechatLabelView a;
    final synthetic int b;

    WechatLabelView$initView$2$1(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        if (!android.text.TextUtils.isEmpty(p4)) {
            int v1_4 = new StringBuilder();
            v1_4.append("text:  ");
            v1_4.append(p4);
            com.yunke.util.LogUtils.a.c(v1_4.toString());
            com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity v0_2 = new com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity();
            v0_2.d(1);
            v0_2.c(p4);
            com.zhy.view.flowlayout.b v4_2 = com.yunke.helper.ui.wxcontacts.view.WechatLabelView.c(this.a);
            if (v4_2 != null) {
                v4_2.add(this.b, v0_2);
            }
            com.zhy.view.flowlayout.b v4_4 = com.yunke.helper.ui.wxcontacts.view.WechatLabelView.d(this.a);
            if (v4_4 != null) {
                v4_4.e();
            }
        }
        return;
    }

    public void onCancel()
    {
        com.yunke.util.LogUtils.a.c("取消按钮 ");
        return;
    }
}
