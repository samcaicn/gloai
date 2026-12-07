package com.yunke.module_api.bean;
public final class PhotoListBean implements java.io.Serializable {
    private final java.util.List customerList;
    private final Integer duplicateCount;
    private final Integer invalidCount;
    private final Integer totalCount;
    private final Integer totalImported;
    private final Integer validCount;

    public PhotoListBean(java.util.List p1, Integer p2, Integer p3, Integer p4, Integer p5, Integer p6)
    {
        p1.getClass();
        this.customerList = p1;
        this.totalImported = p2;
        this.totalCount = p3;
        this.validCount = p4;
        this.invalidCount = p5;
        this.duplicateCount = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PhotoListBean copy$default(com.yunke.module_api.bean.PhotoListBean p0, java.util.List p1, Integer p2, Integer p3, Integer p4, Integer p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.customerList;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.totalImported;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.totalCount;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.validCount;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.invalidCount;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.duplicateCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final java.util.List component1()
    {
        return this.customerList;
    }

    public final Integer component2()
    {
        return this.totalImported;
    }

    public final Integer component3()
    {
        return this.totalCount;
    }

    public final Integer component4()
    {
        return this.validCount;
    }

    public final Integer component5()
    {
        return this.invalidCount;
    }

    public final Integer component6()
    {
        return this.duplicateCount;
    }

    public final com.yunke.module_api.bean.PhotoListBean copy(java.util.List p1, Integer p2, Integer p3, Integer p4, Integer p5, Integer p6)
    {
        p1.getClass();
        return new com.yunke.module_api.bean.PhotoListBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PhotoListBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerList, ((com.yunke.module_api.bean.PhotoListBean) p5).customerList)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.totalImported, ((com.yunke.module_api.bean.PhotoListBean) p5).totalImported)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.totalCount, ((com.yunke.module_api.bean.PhotoListBean) p5).totalCount)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.validCount, ((com.yunke.module_api.bean.PhotoListBean) p5).validCount)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.invalidCount, ((com.yunke.module_api.bean.PhotoListBean) p5).invalidCount)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.duplicateCount, ((com.yunke.module_api.bean.PhotoListBean) p5).duplicateCount)) {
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

    public final Integer getDuplicateCount()
    {
        return this.duplicateCount;
    }

    public final Integer getInvalidCount()
    {
        return this.invalidCount;
    }

    public final Integer getTotalCount()
    {
        return this.totalCount;
    }

    public final Integer getTotalImported()
    {
        return this.totalImported;
    }

    public final Integer getValidCount()
    {
        return this.validCount;
    }

    public int hashCode()
    {
        int v1_7;
        int v0_8 = (this.customerList.hashCode() * 31);
        int v1_6 = this.totalImported;
        int v2 = 0;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_7) * 31);
        int v1_0 = this.totalCount;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.validCount;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.invalidCount;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v0_10 = ((v0_7 + v1_5) * 31);
        Integer v3_1 = this.duplicateCount;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_10 + v2);
    }

    public String toString()
    {
        String v0_0 = this.customerList;
        String v1_0 = this.totalImported;
        Integer v2 = this.totalCount;
        Integer v3 = this.validCount;
        Integer v4 = this.invalidCount;
        String v7_3 = this.duplicateCount;
        StringBuilder v5_1 = new StringBuilder("PhotoListBean(customerList=");
        v5_1.append(v0_0);
        v5_1.append(", totalImported=");
        v5_1.append(v1_0);
        v5_1.append(", totalCount=");
        s12.x(v5_1, v2, ", validCount=", v3, ", invalidCount=");
        v5_1.append(v4);
        v5_1.append(", duplicateCount=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
