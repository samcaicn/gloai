package com.yunke.module_db.bean;
public final class ScriptRecordDbBean {
    private int callType;
    private int cloneDuration;
    private String clonePath;
    private final long createTime;
    private int dataSource;
    private int duration;
    private long id;
    private String path;
    private int position;
    private String remark;
    private final long scriptId;
    private long serverId;
    private int status;
    private String textContent;
    private final int type;

    public ScriptRecordDbBean(long p1, long p3, int p5, String p6, String p7, long p8)
    {
        p6.getClass();
        p7.getClass();
        this.scriptId = p1;
        this.serverId = p3;
        this.type = p5;
        this.path = p6;
        this.textContent = p7;
        this.createTime = p8;
        this.callType = 1;
        this.remark = "";
        this.clonePath = "";
        return;
    }

    public synthetic ScriptRecordDbBean(long p12, long p14, int p16, String p17, String p18, long p19, int p21, kotlin.jvm.internal.DefaultConstructorMarker p22)
    {
        String v8;
        if ((p21 & 16) == 0) {
            v8 = p18;
        } else {
            v8 = "";
        }
        this(p12, p14, p16, p17, v8, p19);
        return;
    }

    public static synthetic com.yunke.module_db.bean.ScriptRecordDbBean copy$default(com.yunke.module_db.bean.ScriptRecordDbBean p10, long p11, long p13, int p15, String p16, String p17, long p18, int p20, Object p21)
    {
        if ((p20 & 1) != 0) {
            p11 = p10.scriptId;
        }
        if ((p20 & 2) != 0) {
            p13 = p10.serverId;
        }
        if ((p20 & 4) != 0) {
            p15 = p10.type;
        }
        String v6;
        if ((p20 & 8) == 0) {
            v6 = p16;
        } else {
            v6 = p10.path;
        }
        String v7;
        if ((p20 & 16) == 0) {
            v7 = p17;
        } else {
            v7 = p10.textContent;
        }
        long v8;
        if ((p20 & 32) == 0) {
            v8 = p18;
        } else {
            v8 = p10.createTime;
        }
        return p10.copy(p11, p13, p15, v6, v7, v8);
    }

    public final long component1()
    {
        return this.scriptId;
    }

    public final long component2()
    {
        return this.serverId;
    }

    public final int component3()
    {
        return this.type;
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

    public final com.yunke.module_db.bean.ScriptRecordDbBean copy(long p1, long p3, int p5, String p6, String p7, long p8)
    {
        p6.getClass();
        p7.getClass();
        return new com.yunke.module_db.bean.ScriptRecordDbBean(p1, p3, p5, p6, p7, p8);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.ScriptRecordDbBean)) {
                if (this.scriptId == ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).scriptId) {
                    if (this.serverId == ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).serverId) {
                        if (this.type == ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).type) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.path, ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).path)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textContent, ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).textContent)) {
                                    if (this.createTime == ((com.yunke.module_db.bean.ScriptRecordDbBean) p8).createTime) {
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

    public final int getCallType()
    {
        return this.callType;
    }

    public final int getCloneDuration()
    {
        return this.cloneDuration;
    }

    public final String getClonePath()
    {
        return this.clonePath;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final int getDataSource()
    {
        return this.dataSource;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final long getId()
    {
        return this.id;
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

    public final long getScriptId()
    {
        return this.scriptId;
    }

    public final long getServerId()
    {
        return this.serverId;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getTextContent()
    {
        return this.textContent;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b(ax3.b(s12.c(this.type, ee.b((Long.hashCode(this.scriptId) * 31), 31, this.serverId), 31), 31, this.path), 31, this.textContent));
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setCloneDuration(int p1)
    {
        this.cloneDuration = p1;
        return;
    }

    public final void setClonePath(String p1)
    {
        p1.getClass();
        this.clonePath = p1;
        return;
    }

    public final void setDataSource(int p1)
    {
        this.dataSource = p1;
        return;
    }

    public final void setDuration(int p1)
    {
        this.duration = p1;
        return;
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

    public final void setTextContent(String p1)
    {
        p1.getClass();
        this.textContent = p1;
        return;
    }

    public String toString()
    {
        long v2 = this.serverId;
        int v4 = this.type;
        String v5 = this.path;
        String v6 = this.textContent;
        long v7 = this.createTime;
        String v10_3 = ec4.f(this.scriptId, "ScriptRecordDbBean(scriptId=", ", serverId=");
        v10_3.append(v2);
        v10_3.append(", type=");
        v10_3.append(v4);
        qq0.x(v10_3, ", path=", v5, ", textContent=", v6);
        v10_3.append(", createTime=");
        v10_3.append(v7);
        v10_3.append(")");
        return v10_3.toString();
    }
}
