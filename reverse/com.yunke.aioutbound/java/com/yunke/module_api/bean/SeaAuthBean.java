package com.yunke.module_api.bean;
public final class SeaAuthBean implements java.io.Serializable {
    private java.util.List customerList;
    private final Long id;
    private boolean isUnfold;
    private final Integer newly;
    private final String seaName;

    public SeaAuthBean(Integer p1, Long p2, String p3, java.util.List p4)
    {
        this.newly = p1;
        this.id = p2;
        this.seaName = p3;
        this.customerList = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SeaAuthBean copy$default(com.yunke.module_api.bean.SeaAuthBean p0, Integer p1, Long p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.newly;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.seaName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.customerList;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final Integer component1()
    {
        return this.newly;
    }

    public final Long component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.seaName;
    }

    public final java.util.List component4()
    {
        return this.customerList;
    }

    public final com.yunke.module_api.bean.SeaAuthBean copy(Integer p1, Long p2, String p3, java.util.List p4)
    {
        this = new com.yunke.module_api.bean.SeaAuthBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SeaAuthBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.newly, ((com.yunke.module_api.bean.SeaAuthBean) p5).newly)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SeaAuthBean) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.seaName, ((com.yunke.module_api.bean.SeaAuthBean) p5).seaName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerList, ((com.yunke.module_api.bean.SeaAuthBean) p5).customerList)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List getCustomerList()
    {
        return this.customerList;
    }

    public final Long getId()
    {
        return this.id;
    }

    public final Integer getNewly()
    {
        return this.newly;
    }

    public final String getSeaName()
    {
        return this.seaName;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.newly;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.id;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.seaName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v3_1 = this.customerList;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final boolean isUnfold()
    {
        return this.isUnfold;
    }

    public final void setCustomerList(java.util.List p1)
    {
        this.customerList = p1;
        return;
    }

    public final void setUnfold(boolean p1)
    {
        this.isUnfold = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.newly;
        Long v1 = this.id;
        String v2 = this.seaName;
        String v5_3 = this.customerList;
        StringBuilder v3_1 = new StringBuilder("SeaAuthBean(newly=");
        v3_1.append(v0_0);
        v3_1.append(", id=");
        v3_1.append(v1);
        v3_1.append(", seaName=");
        v3_1.append(v2);
        v3_1.append(", customerList=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
