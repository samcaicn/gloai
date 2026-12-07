package com.yunke.helper.ui;
 class BaiNianSettingActivity$MyPagerAdapter extends androidx.viewpager.widget.PagerAdapter {
    private final java.util.List a;
    final synthetic com.yunke.helper.ui.BaiNianSettingActivity b;

    public BaiNianSettingActivity$MyPagerAdapter(com.yunke.helper.ui.BaiNianSettingActivity p1, java.util.List p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void destroyItem(android.view.ViewGroup p1, int p2, Object p3)
    {
        p1.removeView(((android.view.View) p3));
        return;
    }

    public int getCount()
    {
        return this.a.size();
    }

    public Object instantiateItem(android.view.ViewGroup p3, int p4)
    {
        android.widget.ImageView v0_1 = new android.widget.ImageView(this.b);
        v0_1.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
        v0_1.setImageBitmap(((android.graphics.Bitmap) this.a.get(p4)));
        p3.addView(v0_1);
        return v0_1;
    }

    public boolean isViewFromObject(android.view.View p1, Object p2)
    {
        if (p1 != p2) {
            return 0;
        } else {
            return 1;
        }
    }
}
