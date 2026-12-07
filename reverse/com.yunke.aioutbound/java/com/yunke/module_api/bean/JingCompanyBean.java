package com.yunke.module_api.bean;
public final class JingCompanyBean implements java.io.Serializable {
    private String actualAddress;
    private int clueCount;
    private String companyCode;
    private String creationTime;
    private String id;
    private String insuredNum;
    private String legalPerson;
    private String name;
    private String product;
    private String profession;
    private String regAddress;
    private String registeredCapital;
    private String staffNumber;
    private String status;
    private String uncId;
    private String website;

    public JingCompanyBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        return;
    }

    public JingCompanyBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, int p16)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.A(p6, p7, p8, p9, p10);
        s12.A(p11, p12, p13, p14, p15);
        this.id = p1;
        this.name = p2;
        this.website = p3;
        this.regAddress = p4;
        this.legalPerson = p5;
        this.insuredNum = p6;
        this.product = p7;
        this.profession = p8;
        this.companyCode = p9;
        this.uncId = p10;
        this.staffNumber = p11;
        this.creationTime = p12;
        this.status = p13;
        this.registeredCapital = p14;
        this.actualAddress = p15;
        this.clueCount = p16;
        return;
    }

    public synthetic JingCompanyBean(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
    {
        int v1_1;
        String v2 = "";
        if ((p33 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p33 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p33 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p33 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p33 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p33 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p33 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p33 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p33 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p33 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p33 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p33 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p33 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = "";
        }
        if ((p33 & 16384) == 0) {
            v2 = p31;
        }
        int v33_1;
        if ((p33 & 32768) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2, v33_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.JingCompanyBean copy$default(com.yunke.module_api.bean.JingCompanyBean p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, int p33, int p34, Object p35)
    {
        String v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.name;
        }
        String v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.website;
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.regAddress;
        }
        String v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.legalPerson;
        }
        String v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.insuredNum;
        }
        String v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.product;
        }
        String v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.profession;
        }
        String v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.companyCode;
        }
        String v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.uncId;
        }
        String v12_1;
        if ((p34 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.staffNumber;
        }
        String v13_1;
        if ((p34 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.creationTime;
        }
        String v14_1;
        if ((p34 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.status;
        }
        String v15_1;
        if ((p34 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.registeredCapital;
        }
        String v2_3;
        if ((p34 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.actualAddress;
        }
        int v34_1;
        if ((p34 & 32768) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p17.clueCount;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v34_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.uncId;
    }

    public final String component11()
    {
        return this.staffNumber;
    }

    public final String component12()
    {
        return this.creationTime;
    }

    public final String component13()
    {
        return this.status;
    }

    public final String component14()
    {
        return this.registeredCapital;
    }

    public final String component15()
    {
        return this.actualAddress;
    }

    public final int component16()
    {
        return this.clueCount;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.website;
    }

    public final String component4()
    {
        return this.regAddress;
    }

    public final String component5()
    {
        return this.legalPerson;
    }

    public final String component6()
    {
        return this.insuredNum;
    }

    public final String component7()
    {
        return this.product;
    }

    public final String component8()
    {
        return this.profession;
    }

    public final String component9()
    {
        return this.companyCode;
    }

    public final com.yunke.module_api.bean.JingCompanyBean copy(String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, int p33)
    {
        s12.A(p18, p19, p20, p21, p22);
        s12.A(p23, p24, p25, p26, p27);
        p28.getClass();
        p29.getClass();
        p30.getClass();
        p31.getClass();
        p32.getClass();
        return new com.yunke.module_api.bean.JingCompanyBean(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.JingCompanyBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.JingCompanyBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.JingCompanyBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.website, ((com.yunke.module_api.bean.JingCompanyBean) p5).website)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.regAddress, ((com.yunke.module_api.bean.JingCompanyBean) p5).regAddress)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.legalPerson, ((com.yunke.module_api.bean.JingCompanyBean) p5).legalPerson)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.insuredNum, ((com.yunke.module_api.bean.JingCompanyBean) p5).insuredNum)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.product, ((com.yunke.module_api.bean.JingCompanyBean) p5).product)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.profession, ((com.yunke.module_api.bean.JingCompanyBean) p5).profession)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.JingCompanyBean) p5).companyCode)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.uncId, ((com.yunke.module_api.bean.JingCompanyBean) p5).uncId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.staffNumber, ((com.yunke.module_api.bean.JingCompanyBean) p5).staffNumber)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.creationTime, ((com.yunke.module_api.bean.JingCompanyBean) p5).creationTime)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.JingCompanyBean) p5).status)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.registeredCapital, ((com.yunke.module_api.bean.JingCompanyBean) p5).registeredCapital)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.actualAddress, ((com.yunke.module_api.bean.JingCompanyBean) p5).actualAddress)) {
                                                                            if (this.clueCount == ((com.yunke.module_api.bean.JingCompanyBean) p5).clueCount) {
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

    public final String getActualAddress()
    {
        return this.actualAddress;
    }

    public final int getClueCount()
    {
        return this.clueCount;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCreationTime()
    {
        return this.creationTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getInsuredNum()
    {
        return this.insuredNum;
    }

    public final String getLegalPerson()
    {
        return this.legalPerson;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProduct()
    {
        return this.product;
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

    public final String getStaffNumber()
    {
        return this.staffNumber;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getUncId()
    {
        return this.uncId;
    }

    public final String getWebsite()
    {
        return this.website;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.clueCount) + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.name), 31, this.website), 31, this.regAddress), 31, this.legalPerson), 31, this.insuredNum), 31, this.product), 31, this.profession), 31, this.companyCode), 31, this.uncId), 31, this.staffNumber), 31, this.creationTime), 31, this.status), 31, this.registeredCapital), 31, this.actualAddress));
    }

    public final void setActualAddress(String p1)
    {
        p1.getClass();
        this.actualAddress = p1;
        return;
    }

    public final void setClueCount(int p1)
    {
        this.clueCount = p1;
        return;
    }

    public final void setCompanyCode(String p1)
    {
        p1.getClass();
        this.companyCode = p1;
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

    public final void setInsuredNum(String p1)
    {
        p1.getClass();
        this.insuredNum = p1;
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

    public final void setProduct(String p1)
    {
        p1.getClass();
        this.product = p1;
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

    public final void setStaffNumber(String p1)
    {
        p1.getClass();
        this.staffNumber = p1;
        return;
    }

    public final void setStatus(String p1)
    {
        p1.getClass();
        this.status = p1;
        return;
    }

    public final void setUncId(String p1)
    {
        p1.getClass();
        this.uncId = p1;
        return;
    }

    public final void setWebsite(String p1)
    {
        p1.getClass();
        this.website = p1;
        return;
    }

    public String toString()
    {
        String v3_0 = this.website;
        String v4 = this.regAddress;
        String v5 = this.legalPerson;
        String v6 = this.insuredNum;
        String v7 = this.product;
        String v8 = this.profession;
        String v9 = this.companyCode;
        String v10 = this.uncId;
        String v11 = this.staffNumber;
        String v12 = this.creationTime;
        String v14 = this.registeredCapital;
        int v18_1 = this.clueCount;
        String v16 = this.actualAddress;
        String v17 = this.status;
        String v0_3 = qq0.m("JingCompanyBean(id=", this.id, ", name=", this.name, ", website=");
        qq0.x(v0_3, v3_0, ", regAddress=", v4, ", legalPerson=");
        qq0.x(v0_3, v5, ", insuredNum=", v6, ", product=");
        qq0.x(v0_3, v7, ", profession=", v8, ", companyCode=");
        qq0.x(v0_3, v9, ", uncId=", v10, ", staffNumber=");
        qq0.x(v0_3, v11, ", creationTime=", v12, ", status=");
        qq0.x(v0_3, v17, ", registeredCapital=", v14, ", actualAddress=");
        v0_3.append(v16);
        v0_3.append(", clueCount=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
