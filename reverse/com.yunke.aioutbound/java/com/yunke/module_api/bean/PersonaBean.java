package com.yunke.module_api.bean;
public final class PersonaBean implements java.io.Serializable {
    private String cellphone;
    private String name;
    private String nickname;
    private String position;
    private String remark1;
    private String remark2;
    private String remark3;
    private String remark4;
    private String skills;
    private String wechat;

    public PersonaBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public PersonaBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.A(p6, p7, p8, p9, p10);
        this.name = p1;
        this.nickname = p2;
        this.wechat = p3;
        this.cellphone = p4;
        this.position = p5;
        this.skills = p6;
        this.remark1 = p7;
        this.remark2 = p8;
        this.remark3 = p9;
        this.remark4 = p10;
        return;
    }

    public synthetic PersonaBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p2 = "";
        }
        if ((p12 & 2) != 0) {
            p3 = "";
        }
        if ((p12 & 4) != 0) {
            p4 = "";
        }
        if ((p12 & 8) != 0) {
            p5 = "";
        }
        if ((p12 & 16) != 0) {
            p6 = "";
        }
        if ((p12 & 32) != 0) {
            p7 = "";
        }
        if ((p12 & 64) != 0) {
            p8 = "";
        }
        if ((p12 & 128) != 0) {
            p9 = "";
        }
        if ((p12 & 256) != 0) {
            p10 = "";
        }
        if ((p12 & 512) != 0) {
            p11 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.module_api.bean.PersonaBean copy$default(com.yunke.module_api.bean.PersonaBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.nickname;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.wechat;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.cellphone;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.position;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.skills;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.remark1;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.remark2;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.remark3;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.remark4;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component10()
    {
        return this.remark4;
    }

    public final String component2()
    {
        return this.nickname;
    }

    public final String component3()
    {
        return this.wechat;
    }

    public final String component4()
    {
        return this.cellphone;
    }

    public final String component5()
    {
        return this.position;
    }

    public final String component6()
    {
        return this.skills;
    }

    public final String component7()
    {
        return this.remark1;
    }

    public final String component8()
    {
        return this.remark2;
    }

    public final String component9()
    {
        return this.remark3;
    }

    public final com.yunke.module_api.bean.PersonaBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        return new com.yunke.module_api.bean.PersonaBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PersonaBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.PersonaBean) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.module_api.bean.PersonaBean) p5).nickname)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechat, ((com.yunke.module_api.bean.PersonaBean) p5).wechat)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.module_api.bean.PersonaBean) p5).cellphone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.PersonaBean) p5).position)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.skills, ((com.yunke.module_api.bean.PersonaBean) p5).skills)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark1, ((com.yunke.module_api.bean.PersonaBean) p5).remark1)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark2, ((com.yunke.module_api.bean.PersonaBean) p5).remark2)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark3, ((com.yunke.module_api.bean.PersonaBean) p5).remark3)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark4, ((com.yunke.module_api.bean.PersonaBean) p5).remark4)) {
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
            return 1;
        }
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final String getRemark1()
    {
        return this.remark1;
    }

    public final String getRemark2()
    {
        return this.remark2;
    }

    public final String getRemark3()
    {
        return this.remark3;
    }

    public final String getRemark4()
    {
        return this.remark4;
    }

    public final String getSkills()
    {
        return this.skills;
    }

    public final String getWechat()
    {
        return this.wechat;
    }

    public int hashCode()
    {
        return (this.remark4.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.name.hashCode() * 31), 31, this.nickname), 31, this.wechat), 31, this.cellphone), 31, this.position), 31, this.skills), 31, this.remark1), 31, this.remark2), 31, this.remark3));
    }

    public final void setCellphone(String p1)
    {
        p1.getClass();
        this.cellphone = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setNickname(String p1)
    {
        p1.getClass();
        this.nickname = p1;
        return;
    }

    public final void setPosition(String p1)
    {
        p1.getClass();
        this.position = p1;
        return;
    }

    public final void setRemark1(String p1)
    {
        p1.getClass();
        this.remark1 = p1;
        return;
    }

    public final void setRemark2(String p1)
    {
        p1.getClass();
        this.remark2 = p1;
        return;
    }

    public final void setRemark3(String p1)
    {
        p1.getClass();
        this.remark3 = p1;
        return;
    }

    public final void setRemark4(String p1)
    {
        p1.getClass();
        this.remark4 = p1;
        return;
    }

    public final void setSkills(String p1)
    {
        p1.getClass();
        this.skills = p1;
        return;
    }

    public final void setWechat(String p1)
    {
        p1.getClass();
        this.wechat = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.wechat;
        String v3 = this.cellphone;
        String v4 = this.position;
        String v5 = this.skills;
        String v6 = this.remark1;
        String v7 = this.remark2;
        String v8 = this.remark3;
        String v12_2 = this.remark4;
        StringBuilder v0_1 = qq0.m("PersonaBean(name=", this.name, ", nickname=", this.nickname, ", wechat=");
        qq0.x(v0_1, v2_1, ", cellphone=", v3, ", position=");
        qq0.x(v0_1, v4, ", skills=", v5, ", remark1=");
        qq0.x(v0_1, v6, ", remark2=", v7, ", remark3=");
        return s12.l(v0_1, v8, ", remark4=", v12_2, ")");
    }
}
