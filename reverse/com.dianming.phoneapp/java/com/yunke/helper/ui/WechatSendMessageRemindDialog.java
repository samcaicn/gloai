package com.yunke.helper.ui;
public class WechatSendMessageRemindDialog extends androidx.appcompat.app.AlertDialog {
    private android.view.View$OnClickListener a;

    protected WechatSendMessageRemindDialog(android.content.Context p1, int p2)
    {
        super(p1, p2);
        super.c();
        return;
    }

    protected WechatSendMessageRemindDialog(android.content.Context p2, android.view.View$OnClickListener p3)
    {
        this(p2, 0);
        this.a = p3;
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WechatSendMessageRemindDialog p1, android.view.View p2)
    {
        android.view.View$OnClickListener v0 = p1.a;
        if (v0 != null) {
            v0.onClick(p2);
        }
        p1.dismiss();
        return;
    }

    private void c()
    {
        android.view.Window v0_3 = android.view.LayoutInflater.from(this.getContext()).inflate(2131559148, 0);
        v0_3.findViewById(2131365199).setOnClickListener(new com.yunke.helper.ui.o8(this));
        this.setView(v0_3);
        this.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        return;
    }
}
