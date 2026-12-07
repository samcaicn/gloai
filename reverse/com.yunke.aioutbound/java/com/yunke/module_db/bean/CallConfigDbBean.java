package com.yunke.module_db.bean;
public final class CallConfigDbBean implements java.io.Serializable {
    private int callType;
    private final String config;
    private final long createTime;
    private long endTime;
    private long id;
    private String newConfig;
    private String remark;

    public CallConfigDbBean(String p1, int p2, String p3, long p4)
    {
        p1.getClass();
        p3.getClass();
        this.config = p1;
        this.callType = p2;
        this.newConfig = p3;
        this.createTime = p4;
        this.remark = "";
        return;
    }

    public synthetic CallConfigDbBean(String p7, int p8, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = "";
        }
        this(p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.module_db.bean.CallConfigDbBean copy$default(com.yunke.module_db.bean.CallConfigDbBean p0, String p1, int p2, String p3, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.config;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.callType;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.newConfig;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.config;
    }

    public final int component2()
    {
        return this.callType;
    }

    public final String component3()
    {
        return this.newConfig;
    }

    public final long component4()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.CallConfigDbBean copy(String p1, int p2, String p3, long p4)
    {
        p1.getClass();
        p3.getClass();
        return new com.yunke.module_db.bean.CallConfigDbBean(p1, p2, p3, p4);
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_db.bean.CallConfigDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.config, ((com.yunke.module_db.bean.CallConfigDbBean) p6).config)) {
                    if (this.callType == ((com.yunke.module_db.bean.CallConfigDbBean) p6).callType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.newConfig, ((com.yunke.module_db.bean.CallConfigDbBean) p6).newConfig)) {
                            if (this.createTime == ((com.yunke.module_db.bean.CallConfigDbBean) p6).createTime) {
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
            return 1;
        }
    }

    public final int getCallType()
    {
        return this.callType;
    }

    public final String getConfig()
    {
        return this.config;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getNewConfig()
    {
        return this.newConfig;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b(s12.c(this.callType, (this.config.hashCode() * 31), 31), 31, this.newConfig));
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setNewConfig(String p1)
    {
        p1.getClass();
        this.newConfig = p1;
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
        String v2 = this.newConfig;
        long v3 = this.createTime;
        String v7_3 = ec4.h("CallConfigDbBean(config=", this.callType, this.config, ", callType=", ", newConfig=");
        v7_3.append(v2);
        v7_3.append(", createTime=");
        v7_3.append(v3);
        v7_3.append(")");
        return v7_3.toString();
    }
}
