package com.yunke.material.tools.photo;
 class LookPhoto3Activity$d implements androidx.viewpager.widget.ViewPager$OnPageChangeListener {
    final synthetic com.yunke.material.tools.photo.LookPhoto3Activity a;

    LookPhoto3Activity$d(com.yunke.material.tools.photo.LookPhoto3Activity p1)
    {
        this.a = p1;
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

    public void onPageSelected(int p6)
    {
        StringBuilder v1_0 = this.a;
        com.yunke.common.h.a().i(v1_0, ((String) com.yunke.material.tools.photo.LookPhoto3Activity.J(v1_0).get(p6)), com.yunke.material.tools.photo.LookPhoto3Activity.Q(this.a));
        com.yunke.material.tools.photo.LookPhoto3Activity.O(this.a);
        com.yunke.material.tools.photo.LookPhoto3Activity.L(this.a);
        com.yunke.material.tools.photo.LookPhoto3Activity.P(this.a);
        if (com.yunke.material.tools.photo.LookPhoto3Activity.S(this.a) == 0) {
            com.yunke.material.tools.photo.LookPhoto3Activity.Q(this.a).h(com.yunke.material.tools.photo.LookPhoto3Activity.P(this.a), com.yunke.material.tools.photo.LookPhoto3Activity.K(this.a), ((Integer) com.yunke.material.tools.photo.LookPhoto3Activity.M(this.a).get(p6)).intValue(), ((Integer) com.yunke.material.tools.photo.LookPhoto3Activity.N(this.a).get(p6)).intValue());
        }
        android.widget.TextView v0_9 = com.yunke.material.tools.photo.LookPhoto3Activity.R(this.a);
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append((p6 + 1));
        v1_4.append(" / ");
        v1_4.append(com.yunke.material.tools.photo.LookPhoto3Activity.J(this.a).size());
        v0_9.setText(v1_4.toString());
        return;
    }
}
