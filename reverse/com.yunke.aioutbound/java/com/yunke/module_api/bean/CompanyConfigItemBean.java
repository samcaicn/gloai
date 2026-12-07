package com.yunke.module_api.bean;
public final class CompanyConfigItemBean implements java.io.Serializable {
    private final String companyCode;
    private final Long createTime;
    private final int id;
    private final String key;
    private final String ownerId;
    private final int ownerType;
    private final Long updateTime;
    private final String value;

    public CompanyConfigItemBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public CompanyConfigItemBean(int p1, String p2, String p3, String p4, Long p5, Long p6, int p7, String p8)
    {
        this.id = p1;
        this.companyCode = p2;
        this.key = p3;
        this.value = p4;
        this.createTime = p5;
        this.updateTime = p6;
        this.ownerType = p7;
        this.ownerId = p8;
        return;
    }

    public synthetic CompanyConfigItemBean(int p3, String p4, String p5, String p6, Long p7, Long p8, int p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = 0;
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        if ((p11 & 128) != 0) {
            p10 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CompanyConfigItemBean copy$default(com.yunke.module_api.bean.CompanyConfigItemBean p0, int p1, String p2, String p3, String p4, Long p5, Long p6, int p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.companyCode;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.key;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.value;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.createTime;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.updateTime;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.ownerType;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.ownerId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.key;
    }

    public final String component4()
    {
        return this.value;
    }

    public final Long component5()
    {
        return this.createTime;
    }

    public final Long component6()
    {
        return this.updateTime;
    }

    public final int component7()
    {
        return this.ownerType;
    }

    public final String component8()
    {
        return this.ownerId;
    }

    public final com.yunke.module_api.bean.CompanyConfigItemBean copy(int p1, String p2, String p3, String p4, Long p5, Long p6, int p7, String p8)
    {
        return new com.yunke.module_api.bean.CompanyConfigItemBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CompanyConfigItemBean)) {
                if (this.id == ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).key)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).value)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).createTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).updateTime)) {
                                        if (this.ownerType == ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).ownerType) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ownerId, ((com.yunke.module_api.bean.CompanyConfigItemBean) p5).ownerId)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Long getCreateTime()
    {
        return this.createTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getOwnerId()
    {
        return this.ownerId;
    }

    public final int getOwnerType()
    {
        return this.ownerType;
    }

    public final Long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_11 = (Integer.hashCode(this.id) * 31);
        int v2_10 = this.companyCode;
        int v3 = 0;
        if (v2_10 != 0) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.key;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.value;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_7 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.createTime;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_9 = ((v0_7 + v2_6) * 31);
        int v2_7 = this.updateTime;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_13 = s12.c(this.ownerType, ((v0_9 + v2_8) * 31), 31);
        String v4_1 = this.ownerId;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_13 + v3);
    }

    public String toString()
    {
        String v2 = this.key;
        String v3 = this.value;
        Long v4 = this.createTime;
        Long v5 = this.updateTime;
        int v6 = this.ownerType;
        String v10_3 = this.ownerId;
        StringBuilder v0_1 = ax3.t("CompanyConfigItemBean(id=", this.id, ", companyCode=", this.companyCode, ", key=");
        qq0.x(v0_1, v2, ", value=", v3, ", createTime=");
        v0_1.append(v4);
        v0_1.append(", updateTime=");
        v0_1.append(v5);
        v0_1.append(", ownerType=");
        v0_1.append(v6);
        v0_1.append(", ownerId=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
