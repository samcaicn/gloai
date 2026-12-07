package com.yunke.aioutbound.bean;
public final class PhoneFilterBean implements java.io.Serializable {
    private boolean isFlexible;
    private boolean isLandline;
    private boolean isMobile;

    public PhoneFilterBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public PhoneFilterBean(boolean p1, boolean p2, boolean p3)
    {
        this.isMobile = p1;
        this.isLandline = p2;
        this.isFlexible = p3;
        return;
    }

    public synthetic PhoneFilterBean(boolean p2, boolean p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 1;
        }
        if ((p5 & 2) != 0) {
            p3 = 1;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.PhoneFilterBean copy$default(com.yunke.aioutbound.bean.PhoneFilterBean p0, boolean p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.isMobile;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.isLandline;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.isFlexible;
        }
        return p0.copy(p1, p2, p3);
    }

    public final boolean component1()
    {
        return this.isMobile;
    }

    public final boolean component2()
    {
        return this.isLandline;
    }

    public final boolean component3()
    {
        return this.isFlexible;
    }

    public final com.yunke.aioutbound.bean.PhoneFilterBean copy(boolean p1, boolean p2, boolean p3)
    {
        this = new com.yunke.aioutbound.bean.PhoneFilterBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.PhoneFilterBean)) {
                if (this.isMobile == ((com.yunke.aioutbound.bean.PhoneFilterBean) p5).isMobile) {
                    if (this.isLandline == ((com.yunke.aioutbound.bean.PhoneFilterBean) p5).isLandline) {
                        if (this.isFlexible == ((com.yunke.aioutbound.bean.PhoneFilterBean) p5).isFlexible) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isFlexible) + qq0.c((Boolean.hashCode(this.isMobile) * 31), 31, this.isLandline));
    }

    public final boolean isFlexible()
    {
        return this.isFlexible;
    }

    public final boolean isLandline()
    {
        return this.isLandline;
    }

    public final boolean isMobile()
    {
        return this.isMobile;
    }

    public final void setFlexible(boolean p1)
    {
        this.isFlexible = p1;
        return;
    }

    public final void setLandline(boolean p1)
    {
        this.isLandline = p1;
        return;
    }

    public final void setMobile(boolean p1)
    {
        this.isMobile = p1;
        return;
    }

    public String toString()
    {
        return ee.m(s12.o("PhoneFilterBean(isMobile=", this.isMobile, ", isLandline=", this.isLandline, ", isFlexible="), this.isFlexible, ")");
    }
}
