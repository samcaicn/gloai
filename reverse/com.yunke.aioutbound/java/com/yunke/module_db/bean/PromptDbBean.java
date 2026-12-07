package com.yunke.module_db.bean;
public final class PromptDbBean implements java.io.Serializable {
    private final String content;
    private final long createTime;
    private int dataSource;
    private long id;
    private final String name;
    private String remark;

    public PromptDbBean(String p1, String p2, long p3)
    {
        p1.getClass();
        p2.getClass();
        this.name = p1;
        this.content = p2;
        this.createTime = p3;
        this.remark = "";
        return;
    }

    public static synthetic com.yunke.module_db.bean.PromptDbBean copy$default(com.yunke.module_db.bean.PromptDbBean p0, String p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.createTime;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.content;
    }

    public final long component3()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.PromptDbBean copy(String p1, String p2, long p3)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_db.bean.PromptDbBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_db.bean.PromptDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_db.bean.PromptDbBean) p6).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_db.bean.PromptDbBean) p6).content)) {
                        if (this.createTime == ((com.yunke.module_db.bean.PromptDbBean) p6).createTime) {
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

    public final String getContent()
    {
        return this.content;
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

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b((this.name.hashCode() * 31), 31, this.content));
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

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public String toString()
    {
        return ax3.q(qq0.m("PromptDbBean(name=", this.name, ", content=", this.content, ", createTime="), this.createTime, ")");
    }
}
