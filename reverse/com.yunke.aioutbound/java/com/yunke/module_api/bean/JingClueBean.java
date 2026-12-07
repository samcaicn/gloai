package com.yunke.module_api.bean;
public final class JingClueBean implements java.io.Serializable {
    private String address;
    private String cellPhone;
    private String clueStatus;
    private String companyCode;
    private String companyId;
    private String companyName;
    private String createAiCallTaskTime;
    private String createTime;
    private String fetchStatus;
    private String id;
    private String intentionLevel;
    private String name;
    private String position;

    public JingClueBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public JingClueBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.A(p6, p7, p8, p9, p10);
        s12.t(p11, p12, p13);
        this.id = p1;
        this.companyCode = p2;
        this.name = p3;
        this.cellPhone = p4;
        this.position = p5;
        this.companyName = p6;
        this.companyId = p7;
        this.intentionLevel = p8;
        this.address = p9;
        this.clueStatus = p10;
        this.fetchStatus = p11;
        this.createTime = p12;
        this.createAiCallTaskTime = p13;
        return;
    }

    public synthetic JingClueBean(String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        if ((p27 & 1) != 0) {
            p14 = "";
        }
        String v1_2;
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = "";
        }
        String v3_0;
        if ((p27 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = "";
        }
        String v4_1;
        if ((p27 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p27 & 2048) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = "";
        }
        String v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = "";
        }
        this(p14, v1_2, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.JingClueBean copy$default(com.yunke.module_api.bean.JingClueBean p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.id;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.companyCode;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.name;
        }
        String v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.cellPhone;
        }
        String v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.position;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.companyName;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.companyId;
        }
        String v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.intentionLevel;
        }
        String v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.address;
        }
        String v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.clueStatus;
        }
        String v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.fetchStatus;
        }
        String v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.createTime;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.createAiCallTaskTime;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.clueStatus;
    }

    public final String component11()
    {
        return this.fetchStatus;
    }

    public final String component12()
    {
        return this.createTime;
    }

    public final String component13()
    {
        return this.createAiCallTaskTime;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.cellPhone;
    }

    public final String component5()
    {
        return this.position;
    }

    public final String component6()
    {
        return this.companyName;
    }

    public final String component7()
    {
        return this.companyId;
    }

    public final String component8()
    {
        return this.intentionLevel;
    }

    public final String component9()
    {
        return this.address;
    }

    public final com.yunke.module_api.bean.JingClueBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.A(p6, p7, p8, p9, p10);
        p11.getClass();
        p12.getClass();
        p13.getClass();
        return new com.yunke.module_api.bean.JingClueBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.JingClueBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.JingClueBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.JingClueBean) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.JingClueBean) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.JingClueBean) p5).cellPhone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.JingClueBean) p5).position)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.module_api.bean.JingClueBean) p5).companyName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyId, ((com.yunke.module_api.bean.JingClueBean) p5).companyId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentionLevel, ((com.yunke.module_api.bean.JingClueBean) p5).intentionLevel)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.address, ((com.yunke.module_api.bean.JingClueBean) p5).address)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.clueStatus, ((com.yunke.module_api.bean.JingClueBean) p5).clueStatus)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fetchStatus, ((com.yunke.module_api.bean.JingClueBean) p5).fetchStatus)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.JingClueBean) p5).createTime)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createAiCallTaskTime, ((com.yunke.module_api.bean.JingClueBean) p5).createAiCallTaskTime)) {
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
            return 1;
        }
    }

    public final String getAddress()
    {
        return this.address;
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getClueStatus()
    {
        return this.clueStatus;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCompanyId()
    {
        return this.companyId;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getCreateAiCallTaskTime()
    {
        return this.createAiCallTaskTime;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getFetchStatus()
    {
        return this.fetchStatus;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getIntentionLevel()
    {
        return this.intentionLevel;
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
        return (this.createAiCallTaskTime.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.companyCode), 31, this.name), 31, this.cellPhone), 31, this.position), 31, this.companyName), 31, this.companyId), 31, this.intentionLevel), 31, this.address), 31, this.clueStatus), 31, this.fetchStatus), 31, this.createTime));
    }

    public final void setAddress(String p1)
    {
        p1.getClass();
        this.address = p1;
        return;
    }

    public final void setCellPhone(String p1)
    {
        p1.getClass();
        this.cellPhone = p1;
        return;
    }

    public final void setClueStatus(String p1)
    {
        p1.getClass();
        this.clueStatus = p1;
        return;
    }

    public final void setCompanyCode(String p1)
    {
        p1.getClass();
        this.companyCode = p1;
        return;
    }

    public final void setCompanyId(String p1)
    {
        p1.getClass();
        this.companyId = p1;
        return;
    }

    public final void setCompanyName(String p1)
    {
        p1.getClass();
        this.companyName = p1;
        return;
    }

    public final void setCreateAiCallTaskTime(String p1)
    {
        p1.getClass();
        this.createAiCallTaskTime = p1;
        return;
    }

    public final void setCreateTime(String p1)
    {
        p1.getClass();
        this.createTime = p1;
        return;
    }

    public final void setFetchStatus(String p1)
    {
        p1.getClass();
        this.fetchStatus = p1;
        return;
    }

    public final void setId(String p1)
    {
        p1.getClass();
        this.id = p1;
        return;
    }

    public final void setIntentionLevel(String p1)
    {
        p1.getClass();
        this.intentionLevel = p1;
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

    public String toString()
    {
        String v2_0 = this.name;
        String v3 = this.cellPhone;
        String v4 = this.position;
        String v5 = this.companyName;
        String v6 = this.companyId;
        String v7 = this.intentionLevel;
        String v8 = this.address;
        String v9 = this.clueStatus;
        String v10 = this.fetchStatus;
        String v11 = this.createTime;
        String v15_1 = this.createAiCallTaskTime;
        StringBuilder v0_1 = qq0.m("JingClueBean(id=", this.id, ", companyCode=", this.companyCode, ", name=");
        qq0.x(v0_1, v2_0, ", cellPhone=", v3, ", position=");
        qq0.x(v0_1, v4, ", companyName=", v5, ", companyId=");
        qq0.x(v0_1, v6, ", intentionLevel=", v7, ", address=");
        qq0.x(v0_1, v8, ", clueStatus=", v9, ", fetchStatus=");
        qq0.x(v0_1, v10, ", createTime=", v11, ", createAiCallTaskTime=");
        return ee.k(v0_1, v15_1, ")");
    }
}
