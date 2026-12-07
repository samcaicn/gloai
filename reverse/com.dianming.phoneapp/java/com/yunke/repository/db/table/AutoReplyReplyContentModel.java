package com.yunke.repository.db.table;
public final class AutoReplyReplyContentModel {
    private int id;
    private String key;
    private int matchModel;
    private String message;
    private String pid;
    private String suffix;

    public AutoReplyReplyContentModel(int p2, int p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "message");
        this.id = p2;
        this.matchModel = p3;
        this.key = p4;
        this.pid = p5;
        this.suffix = p6;
        this.message = p7;
        return;
    }

    public static synthetic com.yunke.repository.db.table.AutoReplyReplyContentModel copy$default(com.yunke.repository.db.table.AutoReplyReplyContentModel p0, int p1, int p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.matchModel;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.key;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.pid;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.suffix;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.matchModel;
    }

    public final String component3()
    {
        return this.key;
    }

    public final String component4()
    {
        return this.pid;
    }

    public final String component5()
    {
        return this.suffix;
    }

    public final String component6()
    {
        return this.message;
    }

    public final com.yunke.repository.db.table.AutoReplyReplyContentModel copy(int p9, int p10, String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "pid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "message");
        return new com.yunke.repository.db.table.AutoReplyReplyContentModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.AutoReplyReplyContentModel)) {
                if (this.id == ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).id) {
                    if (this.matchModel == ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).matchModel) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).key)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).pid)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.suffix, ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).suffix)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.db.table.AutoReplyReplyContentModel) p5).message)) {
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

    public final int getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final int getMatchModel()
    {
        return this.matchModel;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getPid()
    {
        return this.pid;
    }

    public final String getSuffix()
    {
        return this.suffix;
    }

    public int hashCode()
    {
        return ((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.matchModel)) * 31) + this.key.hashCode()) * 31) + this.pid.hashCode()) * 31) + this.suffix.hashCode()) * 31) + this.message.hashCode());
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setMatchModel(int p1)
    {
        this.matchModel = p1;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setPid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pid = p2;
        return;
    }

    public final void setSuffix(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.suffix = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.matchModel;
        String v2 = this.key;
        String v3 = this.pid;
        String v4 = this.suffix;
        String v5 = this.message;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("AutoReplyReplyContentModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", matchModel=");
        v6_1.append(v1);
        v6_1.append(", key=");
        v6_1.append(v2);
        v6_1.append(", pid=");
        v6_1.append(v3);
        v6_1.append(", suffix=");
        v6_1.append(v4);
        v6_1.append(", message=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
