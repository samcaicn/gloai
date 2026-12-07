package com.yunke.helper.ui;
 class WindowContactInfo$2 extends androidx.viewpager.widget.PagerAdapter {
    final synthetic java.util.List a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.helper.ui.WindowContactInfo c;

    WindowContactInfo$2(com.yunke.helper.ui.WindowContactInfo p1, java.util.List p2, android.content.Context p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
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

    public CharSequence getPageTitle(int p2)
    {
        return ((CharSequence) this.a.get(p2));
    }

    public Object instantiateItem(android.view.ViewGroup p3, int p4)
    {
        com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo v0_3;
        com.yunke.helper.ui.WindowContactInfo v4_8 = ((String) this.a.get(p4));
        if (!"基本信息".equals(v4_8)) {
            if (!"企业信息".equals(v4_8)) {
                if (!"客户标签".equals(v4_8)) {
                    v0_3 = 0;
                } else {
                    com.yunke.helper.ui.WindowContactInfo.j(this.c, new com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo(this.b));
                    if (com.yunke.helper.ui.WindowContactInfo.f(this.c).d()) {
                        com.yunke.helper.ui.WindowContactInfo.f(this.c).e(com.yunke.helper.ui.WindowContactInfo.h(this.c));
                    }
                    v0_3 = com.yunke.helper.ui.WindowContactInfo.f(this.c);
                }
            } else {
                com.yunke.helper.ui.WindowContactInfo v4_11 = this.c;
                v0_3 = new com.yunke.helper.ui.WxCustomerCompanyInfo(this.b);
                com.yunke.helper.ui.WindowContactInfo.i(v4_11, v0_3);
            }
        } else {
            com.yunke.helper.ui.WindowContactInfo v4_12 = this.c;
            v0_3 = new com.yunke.helper.ui.WxCustomerBaseInfo(this.b);
            com.yunke.helper.ui.WindowContactInfo.k(v4_12, v0_3);
        }
        p3.addView(v0_3);
        return v0_3;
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
