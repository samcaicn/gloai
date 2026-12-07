package com.yunke.helper.ui;
public class RequestLoadingErrorDialog extends android.app.Dialog {
    private android.app.Activity a;
    private android.view.WindowManager$LayoutParams b;

    public RequestLoadingErrorDialog(android.app.Activity p3, String p4)
    {
        super(p3, 2132082974);
        super.a = p3;
        android.view.Window v3_8 = android.view.LayoutInflater.from(p3).inflate(2131560501, 0);
        super.setContentView(v3_8);
        ((android.widget.TextView) v3_8.findViewById(2131365517)).setText(p4);
        super.setCancelable(0);
        android.view.Window v3_5 = super.getWindow().getAttributes();
        super.b = v3_5;
        v3_5.gravity = 17;
        v3_5.width = -1;
        v3_5.height = -2;
        v3_5.dimAmount = 1053609165;
        super.getWindow().setAttributes(super.b);
        return;
    }

    public void show()
    {
        super.show();
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.v5(this), 3000);
        return;
    }
}
