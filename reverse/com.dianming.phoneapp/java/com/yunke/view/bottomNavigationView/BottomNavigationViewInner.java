package com.yunke.view.bottomNavigationView;
public class BottomNavigationViewInner extends com.google.android.material.bottomnavigation.BottomNavigationView {
    private static boolean p = False;
    private float a;
    private float b;
    private float c;
    private boolean d;
    private float e;
    private float f;
    private boolean g;
    private boolean h;
    private int i;
    private boolean j;
    private androidx.viewpager.widget.ViewPager k;
    private com.yunke.view.bottomNavigationView.BottomNavigationViewInner$c l;
    private com.yunke.view.bottomNavigationView.BottomNavigationViewInner$b m;
    private com.google.android.material.bottomnavigation.BottomNavigationMenuView n;
    private com.google.android.material.navigation.NavigationBarItemView[] o;

    static BottomNavigationViewInner()
    {
        return;
    }

    public BottomNavigationViewInner(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public BottomNavigationViewInner(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public BottomNavigationViewInner(android.content.Context p8, android.util.AttributeSet p9, int p10)
    {
        super(p8, p9, p10);
        super.j = 1;
        androidx.appcompat.widget.TintTypedArray v8_1 = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(p8, p9, com.google.android.material.R$styleable.BottomNavigationView, p10, com.google.android.material.R$style.Widget_Design_BottomNavigationView, new int[] {com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceInactive, com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceActive}));
        if (!v8_1.hasValue(com.google.android.material.R$styleable.NavigationBarView_itemIconTint)) {
            super.d();
        }
        v8_1.recycle();
        return;
    }

    static bridge synthetic int a(com.yunke.view.bottomNavigationView.BottomNavigationViewInner p0)
    {
        return p0.i;
    }

    static bridge synthetic boolean b()
    {
        return com.yunke.view.bottomNavigationView.BottomNavigationViewInner.p;
    }

    static bridge synthetic void c(boolean p0)
    {
        com.yunke.view.bottomNavigationView.BottomNavigationViewInner.p = p0;
        return;
    }

    public static int e(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    private Object k(Class p8, Object p9, String p10)
    {
        reflect.Field v1 = 0;
        try {
            while ((p8 != null) && (!p8.getName().toLowerCase().equals("java.lang.object"))) {
                reflect.Field[] v2_0 = p8.getDeclaredFields();
                int v4 = 0;
                while (v4 < v2_0.length) {
                    reflect.Field v5 = v2_0[v4];
                    if (!v5.getName().equals(p10)) {
                        v4++;
                    } else {
                        v1 = v5;
                        break;
                    }
                }
                if (v1 == null) {
                    p8 = p8.getSuperclass();
                } else {
                    break;
                }
            }
        } catch (Exception) {
            return 0;
        }
        if (v1 != null) {
            v1.setAccessible(1);
            return v1.get(p9);
        } else {
            return 0;
        }
    }

    private static int l(float p2)
    {
        double v0_1 = new android.graphics.Paint();
        v0_1.setTextSize(p2);
        int v2_3 = v0_1.getFontMetrics();
        return (((int) Math.ceil(((double) (v2_3.descent - v2_3.top)))) + 2);
    }

    private void r(Class p7, Object p8, String p9, Object p10)
    {
        reflect.Field v0 = 0;
        try {
            while ((p7 != null) && (!p7.getName().toLowerCase().equals("java.lang.object"))) {
                reflect.Field[] v1_0 = p7.getDeclaredFields();
                int v3 = 0;
                while (v3 < v1_0.length) {
                    reflect.Field v4 = v1_0[v3];
                    if (!v4.getName().equals(p9)) {
                        v3++;
                    } else {
                        v0 = v4;
                        break;
                    }
                }
                if (v0 == null) {
                    p7 = p7.getSuperclass();
                } else {
                    break;
                }
                return;
            }
        } catch (IllegalAccessException) {
            return;
        }
        if (v0 != null) {
            v0.setAccessible(1);
            v0.set(p8, p10);
        } else {
        }
        return;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner A(int p4)
    {
        com.google.android.material.bottomnavigation.BottomNavigationMenuView v0 = this.getBottomNavigationMenuView();
        this.r(v0.getClass(), v0, "itemHeight", Integer.valueOf(p4));
        v0.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner B(float p4)
    {
        int v0 = this.getItemCount();
        int v1 = 0;
        while (v1 < v0) {
            android.widget.TextView v2 = this.n(v1);
            if (v2 != null) {
                v2.setTextSize(p4);
            }
            v1++;
        }
        this.n.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner C(float p4)
    {
        int v0 = this.getItemCount();
        int v1 = 0;
        while (v1 < v0) {
            this.p(v1).setTextSize(p4);
            v1++;
        }
        this.n.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner D(float p1)
    {
        this.B(p1);
        this.C(p1);
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner E(int p1, android.content.res.ColorStateList p2)
    {
        this.j(p1).setTextColor(p2);
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner F(boolean p11)
    {
        this.j = p11;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView v0 = this.getBottomNavigationMenuView();
        int v1_0 = this.getBottomNavigationItemViews();
        int v2 = v1_0.length;
        int v4 = 0;
        while (v4 < v2) {
            android.widget.TextView v6_0 = v1_0[v4];
            android.widget.TextView v7_2 = ((android.widget.TextView) this.k(v6_0.getClass(), v6_0, "largeLabel"));
            android.widget.TextView v6_2 = ((android.widget.TextView) this.k(v6_0.getClass(), v6_0, "smallLabel"));
            if (p11 != 0) {
                if (!this.g) {
                    break;
                }
                v7_2.setTextSize(0, this.e);
                v6_2.setTextSize(0, this.f);
            } else {
                if ((!this.g) && (!this.d)) {
                    this.g = 1;
                    this.e = v7_2.getTextSize();
                    this.f = v6_2.getTextSize();
                }
                v7_2.setTextSize(0, 0);
                v6_2.setTextSize(0, 0);
            }
            v4++;
        }
        if (p11 != 0) {
            if (this.h) {
                this.A(this.i);
            } else {
                return this;
            }
        } else {
            if (!this.h) {
                this.h = 1;
                this.i = this.getItemHeight();
            }
            this.A((this.i - com.yunke.view.bottomNavigationView.BottomNavigationViewInner.l(this.f)));
        }
        v0.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner G(android.graphics.Typeface p4)
    {
        int v0 = this.getItemCount();
        int v1 = 0;
        while (v1 < v0) {
            this.n(v1).setTypeface(p4);
            this.p(v1).setTypeface(p4);
            v1++;
        }
        this.n.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner H(android.graphics.Typeface p4, int p5)
    {
        int v0 = this.getItemCount();
        int v1 = 0;
        while (v1 < v0) {
            this.n(v1).setTypeface(p4, p5);
            this.p(v1).setTypeface(p4, p5);
            v1++;
        }
        this.n.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner I(androidx.viewpager.widget.ViewPager p2)
    {
        return this.J(p2, 0);
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner J(androidx.viewpager.widget.ViewPager p3, boolean p4)
    {
        com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener v0_0 = this.k;
        if (v0_0 != null) {
            com.yunke.view.bottomNavigationView.BottomNavigationViewInner$c v1_2 = this.m;
            if (v1_2 != null) {
                v0_0.removeOnPageChangeListener(v1_2);
            }
        }
        if (p3 != 0) {
            this.k = p3;
            if (this.m == null) {
                this.m = new com.yunke.view.bottomNavigationView.BottomNavigationViewInner$b(this);
            }
            p3.addOnPageChangeListener(this.m);
            com.yunke.view.bottomNavigationView.BottomNavigationViewInner$c v1_1 = new com.yunke.view.bottomNavigationView.BottomNavigationViewInner$c(p3, this, p4, this.getOnNavigationItemSelectedListener());
            this.l = v1_1;
            super.setOnNavigationItemSelectedListener(v1_1);
            return this;
        } else {
            this.k = 0;
            super.setOnNavigationItemSelectedListener(0);
            return this;
        }
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner d()
    {
        this.getBottomNavigationMenuView().setIconTintList(0);
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner f(boolean p14)
    {
        com.google.android.material.bottomnavigation.BottomNavigationMenuView v0 = this.getBottomNavigationMenuView();
        com.google.android.material.navigation.NavigationBarItemView[] v1 = this.getBottomNavigationItemViews();
        int v2 = v1.length;
        int v4 = 0;
        while (v4 < v2) {
            float v5_0 = v1[v4];
            android.widget.TextView v6_2 = ((android.widget.TextView) this.k(v5_0.getClass(), v5_0, "largeLabel"));
            Class v7_3 = ((android.widget.TextView) this.k(v5_0.getClass(), v5_0, "smallLabel"));
            if (p14) {
                if (this.d) {
                    this.r(v5_0.getClass(), v5_0, "shiftAmount", Float.valueOf(this.a));
                    this.r(v5_0.getClass(), v5_0, "scaleUpFactor", Float.valueOf(this.b));
                    this.r(v5_0.getClass(), v5_0, "scaleDownFactor", Float.valueOf(this.c));
                    v6_2.setTextSize(0, this.e);
                } else {
                    return this;
                }
            } else {
                if (!this.d) {
                    this.d = 1;
                    this.a = ((Float) this.k(v5_0.getClass(), v5_0, "shiftAmount")).floatValue();
                    this.b = ((Float) this.k(v5_0.getClass(), v5_0, "scaleUpFactor")).floatValue();
                    this.c = ((Float) this.k(v5_0.getClass(), v5_0, "scaleDownFactor")).floatValue();
                    this.e = v6_2.getTextSize();
                    this.f = v7_3.getTextSize();
                }
                this.r(v5_0.getClass(), v5_0, "shiftAmount", Integer.valueOf(0));
                this.r(v5_0.getClass(), v5_0, "scaleUpFactor", Integer.valueOf(1));
                this.r(v5_0.getClass(), v5_0, "scaleDownFactor", Integer.valueOf(1));
                v6_2.setTextSize(0, this.f);
            }
            v4++;
        }
        v0.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner g(boolean p1)
    {
        this.setItemHorizontalTranslationEnabled(p1);
        return this;
    }

    public com.google.android.material.navigation.NavigationBarItemView[] getBottomNavigationItemViews()
    {
        com.google.android.material.navigation.NavigationBarItemView[] v0_0 = this.o;
        if (v0_0 == null) {
            com.google.android.material.navigation.NavigationBarItemView[] v0_1 = this.getBottomNavigationMenuView();
            com.google.android.material.navigation.NavigationBarItemView[] v0_3 = ((com.google.android.material.navigation.NavigationBarItemView[]) this.k(v0_1.getClass(), v0_1, "buttons"));
            this.o = v0_3;
            return v0_3;
        } else {
            return v0_0;
        }
    }

    public com.google.android.material.bottomnavigation.BottomNavigationMenuView getBottomNavigationMenuView()
    {
        if (this.n == null) {
            this.n = ((com.google.android.material.bottomnavigation.BottomNavigationMenuView) this.k(com.google.android.material.bottomnavigation.BottomNavigationView, this, "menuView"));
        }
        return this.n;
    }

    public int getCurrentItem()
    {
        com.google.android.material.navigation.NavigationBarItemView[] v0 = this.getBottomNavigationItemViews();
        android.view.Menu v1 = this.getMenu();
        int v3 = 0;
        while (v3 < v0.length) {
            if (!v1.getItem(v3).isChecked()) {
                v3++;
            } else {
                return v3;
            }
        }
        return 0;
    }

    public int getItemCount()
    {
        int v0_0 = this.getBottomNavigationItemViews();
        if (v0_0 != 0) {
            return v0_0.length;
        } else {
            return 0;
        }
    }

    public int getItemHeight()
    {
        int v0_0 = this.getBottomNavigationMenuView();
        return ((Integer) this.k(v0_0.getClass(), v0_0, "itemHeight")).intValue();
    }

    public com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener getOnNavigationItemSelectedListener()
    {
        return ((com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener) this.k(com.google.android.material.bottomnavigation.BottomNavigationView, this, "selectedListener"));
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner h(int p1, boolean p2)
    {
        this.j(p1).setShifting(p2);
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner i(boolean p1)
    {
        this.setLabelVisibilityMode((p1 ^ 1));
        return this;
    }

    public com.google.android.material.navigation.NavigationBarItemView j(int p2)
    {
        return this.getBottomNavigationItemViews()[p2];
    }

    public android.widget.ImageView m(int p3)
    {
        return ((android.widget.ImageView) this.k(com.google.android.material.navigation.NavigationBarItemView, this.j(p3), "icon"));
    }

    public android.widget.TextView n(int p3)
    {
        return ((android.widget.TextView) this.k(com.google.android.material.navigation.NavigationBarItemView, this.j(p3), "largeLabel"));
    }

    public int o(android.view.MenuItem p5)
    {
        int v5_1 = p5.getItemId();
        android.view.Menu v0 = this.getMenu();
        int v1 = v0.size();
        int v2 = 0;
        while (v2 < v1) {
            if (v0.getItem(v2).getItemId() != v5_1) {
                v2++;
            } else {
                return v2;
            }
        }
        return -1;
    }

    public android.widget.TextView p(int p3)
    {
        return ((android.widget.TextView) this.k(com.google.android.material.navigation.NavigationBarItemView, this.j(p3), "smallLabel"));
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner q(int p2)
    {
        this.setSelectedItemId(this.getMenu().getItem(p2).getItemId());
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner s(int p3, int p4)
    {
        this.r(com.google.android.material.navigation.NavigationBarItemView, this.j(p3), "defaultMargin", Integer.valueOf(p4));
        this.n.updateMenuView();
        return this;
    }

    public void setOnNavigationItemSelectedListener(com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener p2)
    {
        com.yunke.view.bottomNavigationView.BottomNavigationViewInner$c v0 = this.l;
        if (v0 != null) {
            v0.setOnNavigationItemSelectedListener(p2);
            return;
        } else {
            super.setOnNavigationItemSelectedListener(p2);
            return;
        }
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner t(float p2)
    {
        this.setItemIconSize(com.yunke.view.bottomNavigationView.BottomNavigationViewInner.e(this.getContext(), p2));
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner u(float p3, float p4)
    {
        int v0 = this.getItemCount();
        int v1 = 0;
        while (v1 < v0) {
            this.v(v1, p3, p4);
            v1++;
        }
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner v(int p3, float p4, float p5)
    {
        com.google.android.material.bottomnavigation.BottomNavigationMenuView v3_1 = this.m(p3);
        android.view.ViewGroup$LayoutParams v0 = v3_1.getLayoutParams();
        v0.width = com.yunke.view.bottomNavigationView.BottomNavigationViewInner.e(this.getContext(), p4);
        v0.height = com.yunke.view.bottomNavigationView.BottomNavigationViewInner.e(this.getContext(), p5);
        v3_1.setLayoutParams(v0);
        this.n.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner w(int p1, android.content.res.ColorStateList p2)
    {
        this.j(p1).setIconTintList(p2);
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner x(boolean p9)
    {
        com.google.android.material.bottomnavigation.BottomNavigationMenuView v0 = this.getBottomNavigationMenuView();
        com.yunke.view.bottomNavigationView.BottomNavigationViewInner$a v1_1 = this.getBottomNavigationItemViews();
        int v2 = v1_1.length;
        int v4 = 0;
        while (v4 < v2) {
            int v6_1;
            int v6_0 = v1_1[v4];
            android.widget.ImageView v5_0 = this.k(v6_0.getClass(), v6_0, "icon");
            if (p9 == null) {
                v6_1 = 4;
            } else {
                v6_1 = 0;
            }
            ((android.widget.ImageView) v5_0).setVisibility(v6_1);
            v4++;
        }
        if (p9 != null) {
            if (this.h) {
                this.A(this.i);
            } else {
                return this;
            }
        } else {
            if (!this.h) {
                this.h = 1;
                this.i = this.getItemHeight();
            }
            android.widget.ImageView v9_6 = v1_1[0];
            if (v9_6 != null) {
                android.widget.ImageView v9_8 = ((android.widget.ImageView) this.k(v9_6.getClass(), v9_6, "icon"));
                if (v9_8 != null) {
                    v9_8.post(new com.yunke.view.bottomNavigationView.BottomNavigationViewInner$a(this, v9_8));
                }
            }
        }
        v0.updateMenuView();
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner y(int p3)
    {
        int v0 = 0;
        while (v0 < this.getItemCount()) {
            this.s(v0, p3);
            v0++;
        }
        return this;
    }

    public com.yunke.view.bottomNavigationView.BottomNavigationViewInner z(int p1, int p2)
    {
        this.j(p1).setItemBackground(p2);
        return this;
    }
}
