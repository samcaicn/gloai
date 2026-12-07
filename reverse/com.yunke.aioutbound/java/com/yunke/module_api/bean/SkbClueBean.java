package com.yunke.module_api.bean;
public final class SkbClueBean implements java.io.Serializable {
    private String cellPhone;
    private String companyName;
    private String createAiCallTaskTime;
    private String createTime;
    private boolean fetchStatus;
    private String id;
    private String name;
    private String position;

    public SkbClueBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public SkbClueBean(String p1, String p2, String p3, String p4, String p5, boolean p6, String p7, String p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p7.getClass();
        p8.getClass();
        this.id = p1;
        this.name = p2;
        this.cellPhone = p3;
        this.position = p4;
        this.companyName = p5;
        this.fetchStatus = p6;
        this.createAiCallTaskTime = p7;
        this.createTime = p8;
        return;
    }

    public synthetic SkbClueBean(String p2, String p3, String p4, String p5, String p6, boolean p7, String p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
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
            p7 = 0;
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

    public static synthetic com.yunke.module_api.bean.SkbClueBean copy$default(com.yunke.module_api.bean.SkbClueBean p0, String p1, String p2, String p3, String p4, String p5, boolean p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.cellPhone;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.position;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.companyName;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.fetchStatus;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.createAiCallTaskTime;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.createTime;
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
        return this.cellPhone;
    }

    public final String component4()
    {
        return this.position;
    }

    public final String component5()
    {
        return this.companyName;
    }

    public final boolean component6()
    {
        return this.fetchStatus;
    }

    public final String component7()
    {
        return this.createAiCallTaskTime;
    }

    public final String component8()
    {
        return this.createTime;
    }

    public final com.yunke.module_api.bean.SkbClueBean copy(String p1, String p2, String p3, String p4, String p5, boolean p6, String p7, String p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p7.getClass();
        p8.getClass();
        return new com.yunke.module_api.bean.SkbClueBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbClueBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SkbClueBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.SkbClueBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.SkbClueBean) p5).cellPhone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.SkbClueBean) p5).position)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.module_api.bean.SkbClueBean) p5).companyName)) {
                                    if (this.fetchStatus == ((com.yunke.module_api.bean.SkbClueBean) p5).fetchStatus) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createAiCallTaskTime, ((com.yunke.module_api.bean.SkbClueBean) p5).createAiCallTaskTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.SkbClueBean) p5).createTime)) {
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

    public final String getCreateAiCallTaskTime()
    {
        return this.createAiCallTaskTime;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final boolean getFetchStatus()
    {
        return this.fetchStatus;
    }

    public final String getId()
    {
        return this.id;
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
        return (this.createTime.hashCode() + ax3.b(qq0.c(ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.name), 31, this.cellPhone), 31, this.position), 31, this.companyName), 31, this.fetchStatus), 31, this.createAiCallTaskTime));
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

    public final void setFetchStatus(boolean p1)
    {
        this.fetchStatus = p1;
        return;
    }

    public final void setId(String p1)
    {
        p1.getClass();
        this.id = p1;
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
        String v2_1 = this.cellPhone;
        String v3 = this.position;
        String v4 = this.companyName;
        boolean v5 = this.fetchStatus;
        String v6 = this.createAiCallTaskTime;
        String v10_2 = this.createTime;
        StringBuilder v0_1 = qq0.m("SkbClueBean(id=", this.id, ", name=", this.name, ", cellPhone=");
        qq0.x(v0_1, v2_1, ", position=", v3, ", companyName=");
        qq0.y(v0_1, v4, ", fetchStatus=", v5, ", createAiCallTaskTime=");
        return s12.l(v0_1, v6, ", createTime=", v10_2, ")");
    }
}
