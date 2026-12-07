package com.yunke.module_api.bean;
public final class ClueFollowItem implements java.io.Serializable {
    private String cellPhone;
    private String companyName;
    private String id;
    private String lastCallTime;
    private String name;
    private String position;
    private java.io.Serializable raw;
    private String unlockTime;

    public ClueFollowItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public ClueFollowItem(String p1, String p2, String p3, String p4, String p5, String p6, String p7, java.io.Serializable p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        this.id = p1;
        this.cellPhone = p2;
        this.name = p3;
        this.companyName = p4;
        this.position = p5;
        this.unlockTime = p6;
        this.lastCallTime = p7;
        this.raw = p8;
        return;
    }

    public synthetic ClueFollowItem(String p2, String p3, String p4, String p5, String p6, String p7, String p8, java.io.Serializable p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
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
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ClueFollowItem copy$default(com.yunke.module_api.bean.ClueFollowItem p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, java.io.Serializable p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.cellPhone;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.companyName;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.position;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.unlockTime;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.lastCallTime;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.raw;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.cellPhone;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.companyName;
    }

    public final String component5()
    {
        return this.position;
    }

    public final String component6()
    {
        return this.unlockTime;
    }

    public final String component7()
    {
        return this.lastCallTime;
    }

    public final java.io.Serializable component8()
    {
        return this.raw;
    }

    public final com.yunke.module_api.bean.ClueFollowItem copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, java.io.Serializable p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        return new com.yunke.module_api.bean.ClueFollowItem(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ClueFollowItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.ClueFollowItem) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.ClueFollowItem) p5).cellPhone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.ClueFollowItem) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.module_api.bean.ClueFollowItem) p5).companyName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.ClueFollowItem) p5).position)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.unlockTime, ((com.yunke.module_api.bean.ClueFollowItem) p5).unlockTime)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastCallTime, ((com.yunke.module_api.bean.ClueFollowItem) p5).lastCallTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.raw, ((com.yunke.module_api.bean.ClueFollowItem) p5).raw)) {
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

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLastCallTime()
    {
        return this.lastCallTime;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final java.io.Serializable getRaw()
    {
        return this.raw;
    }

    public final String getUnlockTime()
    {
        return this.unlockTime;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_6 = ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.cellPhone), 31, this.name), 31, this.companyName), 31, this.position), 31, this.unlockTime), 31, this.lastCallTime);
        int v3_1 = this.raw;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_6 + v3_2);
    }

    public final void setCellPhone(String p1)
    {
        p1.getClass();
        this.cellPhone = p1;
        return;
    }

    public final void setCompanyName(String p1)
    {
        p1.getClass();
        this.companyName = p1;
        return;
    }

    public final void setId(String p1)
    {
        p1.getClass();
        this.id = p1;
        return;
    }

    public final void setLastCallTime(String p1)
    {
        p1.getClass();
        this.lastCallTime = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setPosition(String p1)
    {
        p1.getClass();
        this.position = p1;
        return;
    }

    public final void setRaw(java.io.Serializable p1)
    {
        this.raw = p1;
        return;
    }

    public final void setUnlockTime(String p1)
    {
        p1.getClass();
        this.unlockTime = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.name;
        String v3 = this.companyName;
        String v4 = this.position;
        String v5 = this.unlockTime;
        String v6 = this.lastCallTime;
        String v10_3 = this.raw;
        StringBuilder v0_1 = qq0.m("ClueFollowItem(id=", this.id, ", cellPhone=", this.cellPhone, ", name=");
        qq0.x(v0_1, v2_1, ", companyName=", v3, ", position=");
        qq0.x(v0_1, v4, ", unlockTime=", v5, ", lastCallTime=");
        v0_1.append(v6);
        v0_1.append(", raw=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
