package com.yunke.module_db.bean;
public final class PendingTaskSubStatusRecord {
    private final String cellphone;
    private final boolean connected;
    private final long createTime;
    private final long id;
    private final int kind;
    private final long lastCallTime;
    private final String taskSubId;
    private final int unconnectedTimes;
    private final long updateTime;

    public PendingTaskSubStatusRecord()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public PendingTaskSubStatusRecord(long p1, String p3, String p4, long p5, long p7, int p9, boolean p10, int p11, long p12)
    {
        p3.getClass();
        p4.getClass();
        this.id = p1;
        this.taskSubId = p3;
        this.cellphone = p4;
        this.createTime = p5;
        this.updateTime = p7;
        this.kind = p9;
        this.connected = p10;
        this.unconnectedTimes = p11;
        this.lastCallTime = p12;
        return;
    }

    public synthetic PendingTaskSubStatusRecord(long p16, String p18, String p19, long p20, long p22, int p24, boolean p25, int p26, long p27, int p29, kotlin.jvm.internal.DefaultConstructorMarker p30)
    {
        long v4;
        if ((p29 & 1) == 0) {
            v4 = p16;
        } else {
            v4 = 0;
        }
        String v1_1;
        String v6 = "";
        if ((p29 & 2) == 0) {
            v1_1 = p18;
        } else {
            v1_1 = "";
        }
        if ((p29 & 4) == 0) {
            v6 = p19;
        }
        long v7_2;
        if ((p29 & 8) == 0) {
            v7_2 = p20;
        } else {
            v7_2 = 0;
        }
        long v9_1;
        if ((p29 & 16) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = 0;
        }
        int v11_1;
        int v12 = 0;
        if ((p29 & 32) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        boolean v13_1;
        if ((p29 & 64) == 0) {
            v13_1 = p25;
        } else {
            v13_1 = 0;
        }
        if ((p29 & 128) == 0) {
            v12 = p26;
        }
        long v28;
        if ((p29 & 256) == 0) {
            v28 = p27;
        } else {
            v28 = 0;
        }
        this(v4, v1_1, v6, v7_2, v9_1, v11_1, v13_1, v12, v28);
        return;
    }

    public static synthetic com.yunke.module_db.bean.PendingTaskSubStatusRecord copy$default(com.yunke.module_db.bean.PendingTaskSubStatusRecord p14, long p15, String p17, String p18, long p19, long p21, int p23, boolean p24, int p25, long p26, int p28, Object p29)
    {
        long v1_1;
        if ((p28 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.id;
        }
        String v3_1;
        if ((p28 & 2) == 0) {
            v3_1 = p17;
        } else {
            v3_1 = p14.taskSubId;
        }
        String v4_0;
        if ((p28 & 4) == 0) {
            v4_0 = p18;
        } else {
            v4_0 = p14.cellphone;
        }
        long v5_1;
        if ((p28 & 8) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.createTime;
        }
        long v7_1;
        if ((p28 & 16) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.updateTime;
        }
        int v9_1;
        if ((p28 & 32) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.kind;
        }
        boolean v10_1;
        if ((p28 & 64) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.connected;
        }
        int v11_1;
        if ((p28 & 128) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.unconnectedTimes;
        }
        long v27;
        if ((p28 & 256) == 0) {
            v27 = p26;
        } else {
            v27 = p14.lastCallTime;
        }
        return p14.copy(v1_1, v3_1, v4_0, v5_1, v7_1, v9_1, v10_1, v11_1, v27);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.taskSubId;
    }

    public final String component3()
    {
        return this.cellphone;
    }

    public final long component4()
    {
        return this.createTime;
    }

    public final long component5()
    {
        return this.updateTime;
    }

    public final int component6()
    {
        return this.kind;
    }

    public final boolean component7()
    {
        return this.connected;
    }

    public final int component8()
    {
        return this.unconnectedTimes;
    }

    public final long component9()
    {
        return this.lastCallTime;
    }

    public final com.yunke.module_db.bean.PendingTaskSubStatusRecord copy(long p1, String p3, String p4, long p5, long p7, int p9, boolean p10, int p11, long p12)
    {
        p3.getClass();
        p4.getClass();
        return new com.yunke.module_db.bean.PendingTaskSubStatusRecord(p1, p3, p4, p5, p7, p9, p10, p11, p12);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.PendingTaskSubStatusRecord)) {
                if (this.id == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).taskSubId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).cellphone)) {
                            if (this.createTime == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).createTime) {
                                if (this.updateTime == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).updateTime) {
                                    if (this.kind == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).kind) {
                                        if (this.connected == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).connected) {
                                            if (this.unconnectedTimes == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).unconnectedTimes) {
                                                if (this.lastCallTime == ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p8).lastCallTime) {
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
            return 1;
        }
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final boolean getConnected()
    {
        return this.connected;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getKind()
    {
        return this.kind;
    }

    public final long getLastCallTime()
    {
        return this.lastCallTime;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final int getUnconnectedTimes()
    {
        return this.unconnectedTimes;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.lastCallTime) + s12.c(this.unconnectedTimes, qq0.c(s12.c(this.kind, ee.b(ee.b(ax3.b(ax3.b((Long.hashCode(this.id) * 31), 31, this.taskSubId), 31, this.cellphone), 31, this.createTime), 31, this.updateTime), 31), 31, this.connected), 31));
    }

    public String toString()
    {
        String v3 = this.cellphone;
        long v4 = this.createTime;
        long v6 = this.updateTime;
        int v8 = this.kind;
        boolean v9 = this.connected;
        int v10 = this.unconnectedTimes;
        long v11 = this.lastCallTime;
        String v14_1 = s12.n(this.id, "PendingTaskSubStatusRecord(id=", ", taskSubId=", this.taskSubId);
        ec4.u(v14_1, ", cellphone=", v3, ", createTime=");
        v14_1.append(v4);
        ec4.s(v14_1, ", updateTime=", v6, ", kind=");
        v14_1.append(v8);
        v14_1.append(", connected=");
        v14_1.append(v9);
        v14_1.append(", unconnectedTimes=");
        v14_1.append(v10);
        v14_1.append(", lastCallTime=");
        v14_1.append(v11);
        v14_1.append(")");
        return v14_1.toString();
    }
}
