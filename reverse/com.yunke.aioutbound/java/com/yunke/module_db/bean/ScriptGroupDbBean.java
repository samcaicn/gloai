package com.yunke.module_db.bean;
public final class ScriptGroupDbBean implements java.io.Serializable {
    private int callType;
    private final long createTime;
    private int dataSource;
    private long id;
    private String name;
    private int position;
    private String remark;
    private long serverId;
    private int status;

    public ScriptGroupDbBean(String p1, long p2)
    {
        p1.getClass();
        this.name = p1;
        this.createTime = p2;
        this.callType = 1;
        this.remark = "";
        return;
    }

    public static synthetic com.yunke.module_db.bean.ScriptGroupDbBean copy$default(com.yunke.module_db.bean.ScriptGroupDbBean p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.createTime;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final long component2()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.ScriptGroupDbBean copy(String p1, long p2)
    {
        p1.getClass();
        this = new com.yunke.module_db.bean.ScriptGroupDbBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_db.bean.ScriptGroupDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_db.bean.ScriptGroupDbBean) p6).name)) {
                    if (this.createTime == ((com.yunke.module_db.bean.ScriptGroupDbBean) p6).createTime) {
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

    public final int getPosition()
    {
        return this.position;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final long getServerId()
    {
        return this.serverId;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + (this.name.hashCode() * 31));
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

    public final void setServerId(long p1)
    {
        this.serverId = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v4_2 = ec4.g(this.createTime, "ScriptGroupDbBean(name=", this.name, ", createTime=");
        v4_2.append(")");
        return v4_2.toString();
    }
}
