package com.yunke.module_api.bean;
public final class PersonnelBean implements java.io.Serializable {
    private final String id;
    private final boolean isDept;
    private boolean isSelect;
    private boolean isUnfold;
    private java.util.List mList;
    private final String major;
    private String name;
    private final String pid;
    private final Integer userCount;

    public PersonnelBean(String p1, String p2, String p3, String p4, boolean p5, Integer p6)
    {
        s12.t(p1, p2, p3);
        this.id = p1;
        this.pid = p2;
        this.name = p3;
        this.major = p4;
        this.isDept = p5;
        this.userCount = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PersonnelBean copy$default(com.yunke.module_api.bean.PersonnelBean p0, String p1, String p2, String p3, String p4, boolean p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.pid;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.major;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.isDept;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.userCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.pid;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.major;
    }

    public final boolean component5()
    {
        return this.isDept;
    }

    public final Integer component6()
    {
        return this.userCount;
    }

    public final com.yunke.module_api.bean.PersonnelBean copy(String p1, String p2, String p3, String p4, boolean p5, Integer p6)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.PersonnelBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PersonnelBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.PersonnelBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.module_api.bean.PersonnelBean) p5).pid)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.PersonnelBean) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.major, ((com.yunke.module_api.bean.PersonnelBean) p5).major)) {
                                if (this.isDept == ((com.yunke.module_api.bean.PersonnelBean) p5).isDept) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userCount, ((com.yunke.module_api.bean.PersonnelBean) p5).userCount)) {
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
            return 1;
        }
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getMList()
    {
        return this.mList;
    }

    public final String getMajor()
    {
        return this.major;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPid()
    {
        return this.pid;
    }

    public final Integer getUserCount()
    {
        return this.userCount;
    }

    public int hashCode()
    {
        boolean v2_1;
        int v0_1 = ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.pid), 31, this.name);
        boolean v2_0 = this.major;
        int v3 = 0;
        if (v2_0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_5 = qq0.c(((v0_1 + v2_1) * 31), 31, this.isDept);
        Integer v4_1 = this.userCount;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_5 + v3);
    }

    public final boolean isDept()
    {
        return this.isDept;
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final boolean isUnfold()
    {
        return this.isUnfold;
    }

    public final void setMList(java.util.List p1)
    {
        this.mList = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public final void setUnfold(boolean p1)
    {
        this.isUnfold = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.name;
        String v3 = this.major;
        boolean v4 = this.isDept;
        String v8_3 = this.userCount;
        StringBuilder v0_1 = qq0.m("PersonnelBean(id=", this.id, ", pid=", this.pid, ", name=");
        qq0.x(v0_1, v2, ", major=", v3, ", isDept=");
        v0_1.append(v4);
        v0_1.append(", userCount=");
        v0_1.append(v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
