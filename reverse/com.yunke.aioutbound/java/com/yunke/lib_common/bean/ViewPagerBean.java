package com.yunke.lib_common.bean;
public final class ViewPagerBean {
    private androidx.fragment.app.Fragment fragment;
    private String tabName;

    public ViewPagerBean(String p1, androidx.fragment.app.Fragment p2)
    {
        p1.getClass();
        p2.getClass();
        this.tabName = p1;
        this.fragment = p2;
        return;
    }

    public synthetic ViewPagerBean(String p1, androidx.fragment.app.Fragment p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.lib_common.bean.ViewPagerBean copy$default(com.yunke.lib_common.bean.ViewPagerBean p0, String p1, androidx.fragment.app.Fragment p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.tabName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.fragment;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.tabName;
    }

    public final androidx.fragment.app.Fragment component2()
    {
        return this.fragment;
    }

    public final com.yunke.lib_common.bean.ViewPagerBean copy(String p1, androidx.fragment.app.Fragment p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.lib_common.bean.ViewPagerBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_common.bean.ViewPagerBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tabName, ((com.yunke.lib_common.bean.ViewPagerBean) p5).tabName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fragment, ((com.yunke.lib_common.bean.ViewPagerBean) p5).fragment)) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final androidx.fragment.app.Fragment getFragment()
    {
        return this.fragment;
    }

    public final String getTabName()
    {
        return this.tabName;
    }

    public int hashCode()
    {
        return (this.fragment.hashCode() + (this.tabName.hashCode() * 31));
    }

    public final void setFragment(androidx.fragment.app.Fragment p1)
    {
        p1.getClass();
        this.fragment = p1;
        return;
    }

    public final void setTabName(String p1)
    {
        p1.getClass();
        this.tabName = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.tabName;
        String v3_1 = this.fragment;
        StringBuilder v1_1 = new StringBuilder("ViewPagerBean(tabName=");
        v1_1.append(v0_0);
        v1_1.append(", fragment=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
