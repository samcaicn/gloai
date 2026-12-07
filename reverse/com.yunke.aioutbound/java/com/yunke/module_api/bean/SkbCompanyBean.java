package com.yunke.module_api.bean;
public final class SkbCompanyBean implements java.io.Serializable {
    private int clueCount;
    private String createTime;
    private String creationTime;
    private String id;
    private String legalPerson;
    private String name;
    private String profession;
    private String regAddress;
    private String registeredCapital;

    public SkbCompanyBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public SkbCompanyBean(String p1, String p2, int p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        s12.A(p1, p2, p4, p5, p6);
        s12.t(p7, p8, p9);
        this.id = p1;
        this.name = p2;
        this.clueCount = p3;
        this.profession = p4;
        this.registeredCapital = p5;
        this.legalPerson = p6;
        this.regAddress = p7;
        this.creationTime = p8;
        this.createTime = p9;
        return;
    }

    public synthetic SkbCompanyBean(String p2, String p3, int p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = "";
        }
        if ((p11 & 256) != 0) {
            p10 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SkbCompanyBean copy$default(com.yunke.module_api.bean.SkbCompanyBean p0, String p1, String p2, int p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.clueCount;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.profession;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.registeredCapital;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.legalPerson;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.regAddress;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.creationTime;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.clueCount;
    }

    public final String component4()
    {
        return this.profession;
    }

    public final String component5()
    {
        return this.registeredCapital;
    }

    public final String component6()
    {
        return this.legalPerson;
    }

    public final String component7()
    {
        return this.regAddress;
    }

    public final String component8()
    {
        return this.creationTime;
    }

    public final String component9()
    {
        return this.createTime;
    }

    public final com.yunke.module_api.bean.SkbCompanyBean copy(String p1, String p2, int p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        s12.A(p1, p2, p4, p5, p6);
        p7.getClass();
        p8.getClass();
        p9.getClass();
        return new com.yunke.module_api.bean.SkbCompanyBean(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbCompanyBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SkbCompanyBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.SkbCompanyBean) p5).name)) {
                        if (this.clueCount == ((com.yunke.module_api.bean.SkbCompanyBean) p5).clueCount) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.profession, ((com.yunke.module_api.bean.SkbCompanyBean) p5).profession)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.registeredCapital, ((com.yunke.module_api.bean.SkbCompanyBean) p5).registeredCapital)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.legalPerson, ((com.yunke.module_api.bean.SkbCompanyBean) p5).legalPerson)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.regAddress, ((com.yunke.module_api.bean.SkbCompanyBean) p5).regAddress)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.creationTime, ((com.yunke.module_api.bean.SkbCompanyBean) p5).creationTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.SkbCompanyBean) p5).createTime)) {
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
            return 1;
        }
    }

    public final int getClueCount()
    {
        return this.clueCount;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getCreationTime()
    {
        return this.creationTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLegalPerson()
    {
        return this.legalPerson;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProfession()
    {
        return this.profession;
    }

    public final String getRegAddress()
    {
        return this.regAddress;
    }

    public final String getRegisteredCapital()
    {
        return this.registeredCapital;
    }

    public int hashCode()
    {
        return (this.createTime.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(s12.c(this.clueCount, ax3.b((this.id.hashCode() * 31), 31, this.name), 31), 31, this.profession), 31, this.registeredCapital), 31, this.legalPerson), 31, this.regAddress), 31, this.creationTime));
    }

    public final void setClueCount(int p1)
    {
        this.clueCount = p1;
        return;
    }

    public final void setCreateTime(String p1)
    {
        p1.getClass();
        this.createTime = p1;
        return;
    }

    public final void setCreationTime(String p1)
    {
        p1.getClass();
        this.creationTime = p1;
        return;
    }

    public final void setId(String p1)
    {
        p1.getClass();
        this.id = p1;
        return;
    }

    public final void setLegalPerson(String p1)
    {
        p1.getClass();
        this.legalPerson = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setProfession(String p1)
    {
        p1.getClass();
        this.profession = p1;
        return;
    }

    public final void setRegAddress(String p1)
    {
        p1.getClass();
        this.regAddress = p1;
        return;
    }

    public final void setRegisteredCapital(String p1)
    {
        p1.getClass();
        this.registeredCapital = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.clueCount;
        String v3 = this.profession;
        String v4 = this.registeredCapital;
        String v5 = this.legalPerson;
        String v6 = this.regAddress;
        String v7 = this.creationTime;
        String v11_2 = this.createTime;
        StringBuilder v0_1 = qq0.m("SkbCompanyBean(id=", this.id, ", name=", this.name, ", clueCount=");
        qq0.t(v0_1, v2_1, ", profession=", v3, ", registeredCapital=");
        qq0.x(v0_1, v4, ", legalPerson=", v5, ", regAddress=");
        qq0.x(v0_1, v6, ", creationTime=", v7, ", createTime=");
        return ee.k(v0_1, v11_2, ")");
    }
}
