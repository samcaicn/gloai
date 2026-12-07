package com.yunke.material;
 class LookPhotoActivity$b extends androidx.viewpager.widget.PagerAdapter {
    java.util.ArrayList a;
    android.content.Context b;
    final synthetic com.yunke.material.LookPhotoActivity c;

    public LookPhotoActivity$b(com.yunke.material.LookPhotoActivity p1)
    {
        this.c = p1;
        this.a = new java.util.ArrayList();
        return;
    }

    public LookPhotoActivity$b(com.yunke.material.LookPhotoActivity p1, android.content.Context p2)
    {
        this.c = p1;
        this.b = p2;
        this.a = new java.util.ArrayList();
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        this.a.clear();
        if (p2 != null) {
            this.a.addAll(p2);
        }
        this.notifyDataSetChanged();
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

    public Object instantiateItem(android.view.ViewGroup p6, int p7)
    {
        com.github.chrisbanes.photoview.PhotoView v0_1 = new com.github.chrisbanes.photoview.PhotoView(this.b);
        v0_1.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
        String v7_1 = ((String) this.a.get(p7));
        com.yunke.common.h v1_1 = com.yunke.common.h.a();
        android.content.Context v2 = this.b;
        if ((!v7_1.startsWith("http://")) && (!v7_1.startsWith("https://"))) {
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("file://");
            v3_5.append(v7_1);
            v7_1 = v3_5.toString();
        }
        v1_1.i(v2, v7_1, v0_1);
        p6.addView(v0_1);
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
