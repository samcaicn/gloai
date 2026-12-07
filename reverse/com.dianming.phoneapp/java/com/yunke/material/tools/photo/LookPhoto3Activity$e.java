package com.yunke.material.tools.photo;
 class LookPhoto3Activity$e extends androidx.viewpager.widget.PagerAdapter {
    final synthetic com.yunke.material.tools.photo.LookPhoto3Activity a;

    LookPhoto3Activity$e(com.yunke.material.tools.photo.LookPhoto3Activity p1)
    {
        this.a = p1;
        return;
    }

    public void destroyItem(android.view.ViewGroup p1, int p2, Object p3)
    {
        p1.removeView(((android.view.View) this.a.a.get(p2)));
        return;
    }

    public int getCount()
    {
        return com.yunke.material.tools.photo.LookPhoto3Activity.J(this.a).size();
    }

    public Object instantiateItem(android.view.ViewGroup p2, int p3)
    {
        p2.addView(((android.view.View) this.a.a.get(p3)));
        return this.a.a.get(p3);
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
