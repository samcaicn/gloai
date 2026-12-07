package com.yunke.helper.ui;
public class BaiNianSettingActivity$ScalePageTransformer implements androidx.viewpager.widget.ViewPager$PageTransformer {
    public static final float b = 16192;
    final synthetic com.yunke.helper.ui.BaiNianSettingActivity a;

    public BaiNianSettingActivity$ScalePageTransformer(com.yunke.helper.ui.BaiNianSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void transformPage(android.view.View p4, float p5)
    {
        float v5_2 = ((androidx.viewpager.widget.ViewPager) p4.getParent());
        int v0_4 = ((((float) (p4.getLeft() - v5_2.getScrollX())) - (((float) (v5_2.getMeasuredWidth() - p4.getWidth())) / 1073741824)) / ((float) ((v5_2.getMeasuredWidth() - v5_2.getPaddingLeft()) - v5_2.getPaddingRight())));
        if (v0_4 >= -1082130432) {
            if (v0_4 > 1065353216) {
                p4.setScaleX(1061158912);
                p4.setScaleY(1061158912);
                return;
            } else {
                float v5_12 = (((1065353216 - Math.abs(v0_4)) * 1048576000) + 1061158912);
                p4.setScaleX(v5_12);
                p4.setScaleY(v5_12);
                return;
            }
        } else {
            p4.setScaleX(1061158912);
            p4.setScaleY(1061158912);
            return;
        }
    }
}
