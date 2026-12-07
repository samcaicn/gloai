package com.yunke.helper.ui;
public class RequestLoadingDialog extends android.app.Dialog {
    private final android.app.Activity a;
    private final android.view.WindowManager$LayoutParams b;

    public RequestLoadingDialog(android.app.Activity p3)
    {
        super(p3, 2132082974);
        super.a = p3;
        super.setContentView(android.view.LayoutInflater.from(p3).inflate(2131560500, 0));
        super.setCancelable(0);
        android.view.WindowManager$LayoutParams v3_3 = super.getWindow().getAttributes();
        super.b = v3_3;
        v3_3.gravity = 17;
        v3_3.width = -1;
        v3_3.height = -2;
        v3_3.dimAmount = 1053609165;
        super.getWindow().setAttributes(v3_3);
        return;
    }
}
