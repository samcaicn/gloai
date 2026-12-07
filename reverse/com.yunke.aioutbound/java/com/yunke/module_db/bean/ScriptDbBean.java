package com.yunke.module_db.bean;
public final class ScriptDbBean implements java.io.Serializable {
    private final long createTime;
    private long id;
    private final String name;
    private final long parentId;
    private String path;
    private int position;
    private String remark;
    private int status;
    private String textContent;
    private final String type;

    public ScriptDbBean(long p1, String p3, String p4, String p5, String p6, long p7)
    {
        ax3.A(p3, p4, p5, p6);
        this.parentId = p1;
        this.type = p3;
        this.name = p4;
        this.path = p5;
        this.textContent = p6;
        this.createTime = p7;
        this.remark = "";
        return;
    }

    public synthetic ScriptDbBean(long p11, String p13, String p14, String p15, String p16, long p17, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        String v7;
        if ((p19 & 16) == 0) {
            v7 = p16;
        } else {
            v7 = "";
        }
        this(p11, p13, p14, p15, v7, p17);
        return;
    }

    public static synthetic com.yunke.module_db.bean.ScriptDbBean copy$default(com.yunke.module_db.bean.ScriptDbBean p9, long p10, String p12, String p13, String p14, String p15, long p16, int p18, Object p19)
    {
        if ((p18 & 1) != 0) {
            p10 = p9.parentId;
        }
        if ((p18 & 2) != 0) {
            p12 = p9.type;
        }
        if ((p18 & 4) != 0) {
            p13 = p9.name;
        }
        if ((p18 & 8) != 0) {
            p14 = p9.path;
        }
        if ((p18 & 16) != 0) {
            p15 = p9.textContent;
        }
        long v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = p9.createTime;
        }
        return p9.copy(p10, p12, p13, p14, p15, v7);
    }

    public final long component1()
    {
        return this.parentId;
    }

    public final String component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.path;
    }

    public final String component5()
    {
        return this.textContent;
    }

    public final long component6()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.ScriptDbBean copy(long p1, String p3, String p4, String p5, String p6, long p7)
    {
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        return new com.yunke.module_db.bean.ScriptDbBean(p1, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.ScriptDbBean)) {
                if (this.parentId == ((com.yunke.module_db.bean.ScriptDbBean) p8).parentId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_db.bean.ScriptDbBean) p8).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_db.bean.ScriptDbBean) p8).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.path, ((com.yunke.module_db.bean.ScriptDbBean) p8).path)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textContent, ((com.yunke.module_db.bean.ScriptDbBean) p8).textContent)) {
                                    if (this.createTime == ((com.yunke.module_db.bean.ScriptDbBean) p8).createTime) {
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

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final long getParentId()
    {
        return this.parentId;
    }

    public final String getPath()
    {
        return this.path;
    }

    public final int getPosition()
    {
        return this.position;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getTextContent()
    {
        return this.textContent;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b(ax3.b(ax3.b(ax3.b((Long.hashCode(this.parentId) * 31), 31, this.type), 31, this.name), 31, this.path), 31, this.textContent));
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setPath(String p1)
    {
        p1.getClass();
        this.path = p1;
        return;
    }

    public final void setPosition(int p1)
    {
        this.position = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setTextContent(String p1)
    {
        p1.getClass();
        this.textContent = p1;
        return;
    }

    public String toString()
    {
        String v3 = this.name;
        String v4 = this.path;
        String v5 = this.textContent;
        long v6 = this.createTime;
        String v9_3 = s12.n(this.parentId, "ScriptDbBean(parentId=", ", type=", this.type);
        qq0.x(v9_3, ", name=", v3, ", path=", v4);
        ec4.u(v9_3, ", textContent=", v5, ", createTime=");
        return ax3.q(v9_3, v6, ")");
    }
}
