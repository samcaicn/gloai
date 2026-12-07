package com.yunke.module_api.bean;
public final class SkbPhoneQueryBean implements java.io.Serializable {
    private final String cellPhone;
    private final String companyName;
    private final String name;
    private final String position;

    public SkbPhoneQueryBean(String p1, String p2, String p3, String p4)
    {
        this.cellPhone = p1;
        this.name = p2;
        this.companyName = p3;
        this.position = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SkbPhoneQueryBean copy$default(com.yunke.module_api.bean.SkbPhoneQueryBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.cellPhone;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.companyName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.position;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.cellPhone;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.companyName;
    }

    public final String component4()
    {
        return this.position;
    }

    public final com.yunke.module_api.bean.SkbPhoneQueryBean copy(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.module_api.bean.SkbPhoneQueryBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbPhoneQueryBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.SkbPhoneQueryBean) p5).cellPhone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.SkbPhoneQueryBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.module_api.bean.SkbPhoneQueryBean) p5).companyName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.SkbPhoneQueryBean) p5).position)) {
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

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.cellPhone;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.name;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.companyName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.position;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        return s12.l(qq0.m("SkbPhoneQueryBean(cellPhone=", this.cellPhone, ", name=", this.name, ", companyName="), this.companyName, ", position=", this.position, ")");
    }
}
