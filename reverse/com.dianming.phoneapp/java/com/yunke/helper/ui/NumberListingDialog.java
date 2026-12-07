package com.yunke.helper.ui;
public class NumberListingDialog extends androidx.fragment.app.DialogFragment {
    private static android.app.Activity b;
    private static int c;
    private static String d;
    private com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding a;

    public NumberListingDialog()
    {
        return;
    }

    public static com.yunke.helper.ui.NumberListingDialog m(android.app.Activity p0, int p1, String p2)
    {
        com.yunke.helper.ui.NumberListingDialog.b = p0;
        com.yunke.helper.ui.NumberListingDialog.c = p1;
        com.yunke.helper.ui.NumberListingDialog.d = p2;
        com.yunke.helper.ui.NumberListingDialog v0_2 = new com.yunke.helper.ui.NumberListingDialog();
        v0_2.setArguments(new android.os.Bundle());
        return v0_2;
    }

    private String n()
    {
        return "发送消息共用：2000次\n加好友共用：200次\n验证消息：300人";
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(com.yunke.helper.ui.NumberListingDialog.b).inflate(2131559179, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_2 = v5_1.getWindow();
        int v1_3 = v0_2.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_2.setAttributes(v1_3);
        v0_2.setGravity(17);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        this.a = v1_2;
        return v1_2.getRoot();
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        this.a.image.setImageResource(com.yunke.helper.ui.NumberListingDialog.c);
        this.a.tvPattern.setText(com.yunke.helper.ui.NumberListingDialog.d);
        this.a.tvMessage.setText(this.n());
        this.a.btn.setOnClickListener(new com.yunke.helper.ui.NumberListingDialog$1(this));
        return;
    }
}
