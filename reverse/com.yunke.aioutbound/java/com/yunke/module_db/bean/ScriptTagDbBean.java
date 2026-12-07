package com.yunke.module_db.bean;
public final class ScriptTagDbBean implements java.io.Serializable {
    private int callType;
    private final long createTime;
    private int dataSource;
    private long id;
    private String name;
    private final long scriptId;
    private int status;

    public ScriptTagDbBean(long p1, String p3, long p4)
    {
        p3.getClass();
        this.scriptId = p1;
        this.name = p3;
        this.createTime = p4;
        this.callType = 1;
        return;
    }

    public static synthetic com.yunke.module_db.bean.ScriptTagDbBean copy$default(com.yunke.module_db.bean.ScriptTagDbBean p6, long p7, String p9, long p10, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.scriptId;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.name;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.createTime;
        }
        return p6.copy(p7, p9, p10);
    }

    public final long component1()
    {
        return this.scriptId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final long component3()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.ScriptTagDbBean copy(long p1, String p3, long p4)
    {
        p3.getClass();
        return new com.yunke.module_db.bean.ScriptTagDbBean(p1, p3, p4);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.ScriptTagDbBean)) {
                if (this.scriptId == ((com.yunke.module_db.bean.ScriptTagDbBean) p8).scriptId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_db.bean.ScriptTagDbBean) p8).name)) {
                        if (this.createTime == ((com.yunke.module_db.bean.ScriptTagDbBean) p8).createTime) {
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
            return 1;
        }
    }

    public final int getCallType()
    {
        return this.callType;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final int getDataSource()
    {
        return this.dataSource;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final long getScriptId()
    {
        return this.scriptId;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b((Long.hashCode(this.scriptId) * 31), 31, this.name));
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setDataSource(int p1)
    {
        this.dataSource = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        long v3 = this.createTime;
        String v6_3 = s12.n(this.scriptId, "ScriptTagDbBean(scriptId=", ", name=", this.name);
        v6_3.append(", createTime=");
        v6_3.append(v3);
        v6_3.append(")");
        return v6_3.toString();
    }
}
