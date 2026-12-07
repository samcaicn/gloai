package com.yunke.module_db.bean;
public final class ScriptListDbBean implements java.io.Serializable {
    private int callType;
    private final long createTime;
    private int dataSource;
    private final long groupId;
    private long id;
    private int position;
    private String remark;
    private long serverId;
    private int status;

    public ScriptListDbBean(long p1, long p3)
    {
        this.groupId = p1;
        this.createTime = p3;
        this.callType = 1;
        this.remark = "";
        return;
    }

    public static synthetic com.yunke.module_db.bean.ScriptListDbBean copy$default(com.yunke.module_db.bean.ScriptListDbBean p0, long p1, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.groupId;
        }
        if ((p5 & 2) != 0) {
            p3 = p0.createTime;
        }
        return p0.copy(p1, p3);
    }

    public final long component1()
    {
        return this.groupId;
    }

    public final long component2()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.ScriptListDbBean copy(long p1, long p3)
    {
        this = new com.yunke.module_db.bean.ScriptListDbBean;
        this(p1, p3);
        return this;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.ScriptListDbBean)) {
                if (this.groupId == ((com.yunke.module_db.bean.ScriptListDbBean) p8).groupId) {
                    if (this.createTime == ((com.yunke.module_db.bean.ScriptListDbBean) p8).createTime) {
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

    public final long getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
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
        return (Long.hashCode(this.createTime) + (Long.hashCode(this.groupId) * 31));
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
        return ax3.q(ec4.f(this.groupId, "ScriptListDbBean(groupId=", ", createTime="), this.createTime, ")");
    }
}
