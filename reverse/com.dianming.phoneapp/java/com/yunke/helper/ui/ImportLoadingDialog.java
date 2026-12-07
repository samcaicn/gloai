package com.yunke.helper.ui;
public class ImportLoadingDialog extends android.app.Dialog {
    private final android.widget.TextView a;
    private final android.app.Activity b;
    private final android.view.WindowManager$LayoutParams c;
    private android.animation.ValueAnimator d;

    public ImportLoadingDialog(android.app.Activity p3)
    {
        super(p3, 2132082974);
        super.b = p3;
        android.widget.TextView v3_4 = android.view.LayoutInflater.from(p3).inflate(2131560499, 0);
        super.setContentView(v3_4);
        super.setCancelable(0);
        int v0_3 = super.getWindow().getAttributes();
        super.c = v0_3;
        v0_3.gravity = 17;
        v0_3.width = -1;
        v0_3.height = -2;
        v0_3.dimAmount = 1053609165;
        super.getWindow().setAttributes(v0_3);
        super.a = ((android.widget.TextView) v3_4.findViewById(2131365721));
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.ImportLoadingDialog p3, android.animation.ValueAnimator p4)
    {
        int v0_0 = p3.a;
        String v1_2 = new StringBuilder();
        v1_2.append(((Integer) p4.getAnimatedValue()).intValue());
        v1_2.append("%");
        v0_0.setText(v1_2.toString());
        if (p4.getAnimatedFraction() == 1065353216) {
            com.yunke.helper.util.f.a("导入成功");
            p3.cancel();
        }
        return;
    }

    public void b()
    {
        android.animation.ValueAnimator v0_2 = android.animation.ValueAnimator.ofInt(new int[] {0, 100}));
        v0_2.setInterpolator(new android.view.animation.AccelerateInterpolator());
        v0_2.setDuration(3000);
        v0_2.addUpdateListener(new com.yunke.helper.ui.n4(this));
        v0_2.start();
        return;
    }
}
