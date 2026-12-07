package com.yunke.aioutbound.bean;
public final class PreciseClueAreaBean implements java.io.Serializable {
    private final String city;
    private final String cityCode;
    private final String district;
    private final String districtCode;
    private final String id;
    private final String name;
    private final String province;
    private final String provinceCode;

    public PreciseClueAreaBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.t(p6, p7, p8);
        this.id = p1;
        this.name = p2;
        this.province = p3;
        this.city = p4;
        this.district = p5;
        this.provinceCode = p6;
        this.cityCode = p7;
        this.districtCode = p8;
        return;
    }

    public synthetic PreciseClueAreaBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 4) != 0) {
            p4 = "";
        }
        if ((p10 & 8) != 0) {
            p5 = "";
        }
        if ((p10 & 16) != 0) {
            p6 = "";
        }
        if ((p10 & 32) != 0) {
            p7 = "";
        }
        if ((p10 & 64) != 0) {
            p8 = "";
        }
        if ((p10 & 128) != 0) {
            p9 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.PreciseClueAreaBean copy$default(com.yunke.aioutbound.bean.PreciseClueAreaBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.province;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.city;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.district;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.provinceCode;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.cityCode;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.districtCode;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.province;
    }

    public final String component4()
    {
        return this.city;
    }

    public final String component5()
    {
        return this.district;
    }

    public final String component6()
    {
        return this.provinceCode;
    }

    public final String component7()
    {
        return this.cityCode;
    }

    public final String component8()
    {
        return this.districtCode;
    }

    public final com.yunke.aioutbound.bean.PreciseClueAreaBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        p8.getClass();
        return new com.yunke.aioutbound.bean.PreciseClueAreaBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.PreciseClueAreaBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.province, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).province)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.city, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).city)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.district, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).district)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.provinceCode, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).provinceCode)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cityCode, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).cityCode)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.districtCode, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p5).districtCode)) {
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

    public final String getCity()
    {
        return this.city;
    }

    public final String getCityCode()
    {
        return this.cityCode;
    }

    public final String getDisplayName()
    {
        if (this.province.length() <= 0) {
            return this.name;
        } else {
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append(this.province);
            if (this.city.length() > 0) {
                v0_3.append("-");
                v0_3.append(this.city);
            }
            if (this.district.length() > 0) {
                v0_3.append("-");
                v0_3.append(this.district);
            }
            return v0_3.toString();
        }
    }

    public final String getDistrict()
    {
        return this.district;
    }

    public final String getDistrictCode()
    {
        return this.districtCode;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProvince()
    {
        return this.province;
    }

    public final String getProvinceCode()
    {
        return this.provinceCode;
    }

    public int hashCode()
    {
        return (this.districtCode.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.name), 31, this.province), 31, this.city), 31, this.district), 31, this.provinceCode), 31, this.cityCode));
    }

    public String toString()
    {
        String v2_1 = this.province;
        String v3 = this.city;
        String v4 = this.district;
        String v5 = this.provinceCode;
        String v6 = this.cityCode;
        String v10_2 = this.districtCode;
        StringBuilder v0_1 = qq0.m("PreciseClueAreaBean(id=", this.id, ", name=", this.name, ", province=");
        qq0.x(v0_1, v2_1, ", city=", v3, ", district=");
        qq0.x(v0_1, v4, ", provinceCode=", v5, ", cityCode=");
        return s12.l(v0_1, v6, ", districtCode=", v10_2, ")");
    }
}
