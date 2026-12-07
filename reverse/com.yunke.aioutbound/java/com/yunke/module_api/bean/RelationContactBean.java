package com.yunke.module_api.bean;
public final class RelationContactBean implements java.io.Serializable {
    private final String cellPhone;
    private final String company;
    private final String customerName;
    private final String id;
    private final String name;
    private final String phone;
    private final String position;

    public RelationContactBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public RelationContactBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.id = p1;
        this.customerName = p2;
        this.cellPhone = p3;
        this.name = p4;
        this.phone = p5;
        this.position = p6;
        this.company = p7;
        return;
    }

    public synthetic RelationContactBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.module_api.bean.RelationContactBean copy$default(com.yunke.module_api.bean.RelationContactBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.customerName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.cellPhone;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.phone;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.position;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.company;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final String component3()
    {
        return this.cellPhone;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.phone;
    }

    public final String component6()
    {
        return this.position;
    }

    public final String component7()
    {
        return this.company;
    }

    public final com.yunke.module_api.bean.RelationContactBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        return new com.yunke.module_api.bean.RelationContactBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RelationContactBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.RelationContactBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.RelationContactBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.RelationContactBean) p5).cellPhone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.RelationContactBean) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.RelationContactBean) p5).phone)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.RelationContactBean) p5).position)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.RelationContactBean) p5).company)) {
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
            return 1;
        }
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.customerName;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.cellPhone;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.name;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.phone;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.position;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v3_1 = this.company;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v2_1 = this.cellPhone;
        String v3 = this.name;
        String v4 = this.phone;
        String v5 = this.position;
        String v9_2 = this.company;
        StringBuilder v0_1 = qq0.m("RelationContactBean(id=", this.id, ", customerName=", this.customerName, ", cellPhone=");
        qq0.x(v0_1, v2_1, ", name=", v3, ", phone=");
        qq0.x(v0_1, v4, ", position=", v5, ", company=");
        return ee.k(v0_1, v9_2, ")");
    }
}
