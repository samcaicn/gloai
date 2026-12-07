package com.yunke.module_api.bean;
public final class RechargePackageBean implements java.io.Serializable {
    private final int applicableModelScope;
    private final String description;
    private final String id;
    private boolean isSelect;
    private final java.util.List largeModelList;
    private final java.util.Map largeModelMap;
    private final String largeModels;
    private final int marketPrice;
    private final int minutes;
    private float oldPrice;
    private final String packageName;
    private final int packageType;
    private float price;
    private final int sellingPrice;
    private final String title;

    public RechargePackageBean(String p1, String p2, int p3, int p4, int p5, int p6, String p7, String p8, int p9, String p10, java.util.List p11, java.util.Map p12)
    {
        ax3.A(p1, p2, p7, p8);
        this.id = p1;
        this.packageName = p2;
        this.packageType = p3;
        this.marketPrice = p4;
        this.sellingPrice = p5;
        this.minutes = p6;
        this.title = p7;
        this.description = p8;
        this.applicableModelScope = p9;
        this.largeModels = p10;
        this.largeModelList = p11;
        this.largeModelMap = p12;
        return;
    }

    public synthetic RechargePackageBean(String p16, String p17, int p18, int p19, int p20, int p21, String p22, String p23, int p24, String p25, java.util.List p26, java.util.Map p27, int p28, kotlin.jvm.internal.DefaultConstructorMarker p29)
    {
        int v11;
        if ((p28 & 256) == 0) {
            v11 = p24;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p28 & 512) == 0) {
            v12 = p25;
        } else {
            v12 = 0;
        }
        java.util.List v13;
        if ((p28 & 1024) == 0) {
            v13 = p26;
        } else {
            v13 = 0;
        }
        int v5;
        String v3;
        String v10;
        int v8;
        java.util.Map v14;
        int v6;
        String v4;
        String v9;
        com.yunke.module_api.bean.RechargePackageBean v2_0;
        int v7;
        if ((p28 & 2048) == 0) {
            v14 = p27;
            v2_0 = this;
            v3 = p16;
            v4 = p17;
            v5 = p18;
            v6 = p19;
            v7 = p20;
            v8 = p21;
            v9 = p22;
            v10 = p23;
        } else {
            v14 = 0;
            v3 = p16;
            v4 = p17;
            v5 = p18;
            v6 = p19;
            v7 = p20;
            v8 = p21;
            v9 = p22;
            v10 = p23;
            v2_0 = this;
        }
        v2_0(v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14);
        return;
    }

    public static synthetic com.yunke.module_api.bean.RechargePackageBean copy$default(com.yunke.module_api.bean.RechargePackageBean p0, String p1, String p2, int p3, int p4, int p5, int p6, String p7, String p8, int p9, String p10, java.util.List p11, java.util.Map p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.packageName;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.packageType;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.marketPrice;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.sellingPrice;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.minutes;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.title;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.description;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.applicableModelScope;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.largeModels;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.largeModelList;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.largeModelMap;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.largeModels;
    }

    public final java.util.List component11()
    {
        return this.largeModelList;
    }

    public final java.util.Map component12()
    {
        return this.largeModelMap;
    }

    public final String component2()
    {
        return this.packageName;
    }

    public final int component3()
    {
        return this.packageType;
    }

    public final int component4()
    {
        return this.marketPrice;
    }

    public final int component5()
    {
        return this.sellingPrice;
    }

    public final int component6()
    {
        return this.minutes;
    }

    public final String component7()
    {
        return this.title;
    }

    public final String component8()
    {
        return this.description;
    }

    public final int component9()
    {
        return this.applicableModelScope;
    }

    public final com.yunke.module_api.bean.RechargePackageBean copy(String p1, String p2, int p3, int p4, int p5, int p6, String p7, String p8, int p9, String p10, java.util.List p11, java.util.Map p12)
    {
        p1.getClass();
        p2.getClass();
        p7.getClass();
        p8.getClass();
        return new com.yunke.module_api.bean.RechargePackageBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RechargePackageBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.RechargePackageBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageName, ((com.yunke.module_api.bean.RechargePackageBean) p5).packageName)) {
                        if (this.packageType == ((com.yunke.module_api.bean.RechargePackageBean) p5).packageType) {
                            if (this.marketPrice == ((com.yunke.module_api.bean.RechargePackageBean) p5).marketPrice) {
                                if (this.sellingPrice == ((com.yunke.module_api.bean.RechargePackageBean) p5).sellingPrice) {
                                    if (this.minutes == ((com.yunke.module_api.bean.RechargePackageBean) p5).minutes) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.RechargePackageBean) p5).title)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.module_api.bean.RechargePackageBean) p5).description)) {
                                                if (this.applicableModelScope == ((com.yunke.module_api.bean.RechargePackageBean) p5).applicableModelScope) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModels, ((com.yunke.module_api.bean.RechargePackageBean) p5).largeModels)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModelList, ((com.yunke.module_api.bean.RechargePackageBean) p5).largeModelList)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModelMap, ((com.yunke.module_api.bean.RechargePackageBean) p5).largeModelMap)) {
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

    public final int getApplicableModelScope()
    {
        return this.applicableModelScope;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getLargeModelList()
    {
        return this.largeModelList;
    }

    public final java.util.Map getLargeModelMap()
    {
        return this.largeModelMap;
    }

    public final String getLargeModels()
    {
        return this.largeModels;
    }

    public final int getMarketPrice()
    {
        return this.marketPrice;
    }

    public final int getMinutes()
    {
        return this.minutes;
    }

    public final float getOldPrice()
    {
        return this.oldPrice;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final int getPackageType()
    {
        return this.packageType;
    }

    public final float getPrice()
    {
        return this.price;
    }

    public final int getSellingPrice()
    {
        return this.sellingPrice;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v2_7;
        int v0_8 = s12.c(this.applicableModelScope, ax3.b(ax3.b(s12.c(this.minutes, s12.c(this.sellingPrice, s12.c(this.marketPrice, s12.c(this.packageType, ax3.b((this.id.hashCode() * 31), 31, this.packageName), 31), 31), 31), 31), 31, this.title), 31, this.description), 31);
        int v2_6 = this.largeModels;
        int v3 = 0;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        int v2_8 = this.largeModelList;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v0_13 = ((v0_10 + v2_9) * 31);
        java.util.Map v4_1 = this.largeModelMap;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_13 + v3);
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setOldPrice(float p1)
    {
        this.oldPrice = p1;
        return;
    }

    public final void setPrice(float p1)
    {
        this.price = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v2_0 = this.packageType;
        int v3 = this.marketPrice;
        int v4 = this.sellingPrice;
        int v5 = this.minutes;
        String v6 = this.title;
        String v7 = this.description;
        int v8 = this.applicableModelScope;
        String v9 = this.largeModels;
        java.util.List v10 = this.largeModelList;
        String v14_1 = this.largeModelMap;
        StringBuilder v0_1 = qq0.m("RechargePackageBean(id=", this.id, ", packageName=", this.packageName, ", packageType=");
        ax3.B(v0_1, v2_0, ", marketPrice=", v3, ", sellingPrice=");
        ax3.B(v0_1, v4, ", minutes=", v5, ", title=");
        qq0.x(v0_1, v6, ", description=", v7, ", applicableModelScope=");
        qq0.t(v0_1, v8, ", largeModels=", v9, ", largeModelList=");
        v0_1.append(v10);
        v0_1.append(", largeModelMap=");
        v0_1.append(v14_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
