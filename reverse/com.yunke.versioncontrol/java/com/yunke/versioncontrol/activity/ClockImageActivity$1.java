package com.yunke.versioncontrol.activity;
 class ClockImageActivity$1 implements A0.l {
    final synthetic com.yunke.versioncontrol.activity.ClockImageActivity this$0;

    public ClockImageActivity$1(com.yunke.versioncontrol.activity.ClockImageActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        return;
    }

    public void onPageSelected(int p3)
    {
        android.widget.TextView v0_1 = com.yunke.versioncontrol.activity.ClockImageActivity.access$100(this.this$0);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append((p3 + 1));
        v1_1.append("/");
        v1_1.append(com.yunke.versioncontrol.activity.ClockImageActivity.access$000(this.this$0).size());
        v0_1.setText(v1_1.toString());
        return;
    }
}
