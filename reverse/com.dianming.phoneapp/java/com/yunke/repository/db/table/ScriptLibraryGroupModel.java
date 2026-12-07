package com.yunke.repository.db.table;
public final class ScriptLibraryGroupModel {
    private java.util.Date createTime;
    private String id;
    private String name;
    private java.util.Date updateTime;
    private String userId;

    public ScriptLibraryGroupModel(String p2, String p3, String p4, java.util.Date p5, java.util.Date p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.id = p2;
        this.userId = p3;
        this.name = p4;
        this.createTime = p5;
        this.updateTime = p6;
        return;
    }

    public synthetic ScriptLibraryGroupModel(String p2, String p3, String p4, java.util.Date p5, java.util.Date p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        java.util.Date v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = 0;
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.yunke.repository.db.table.ScriptLibraryGroupModel copy$default(com.yunke.repository.db.table.ScriptLibraryGroupModel p0, String p1, String p2, String p3, java.util.Date p4, java.util.Date p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.createTime;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.name;
    }

    public final java.util.Date component4()
    {
        return this.createTime;
    }

    public final java.util.Date component5()
    {
        return this.updateTime;
    }

    public final com.yunke.repository.db.table.ScriptLibraryGroupModel copy(String p8, String p9, String p10, java.util.Date p11, java.util.Date p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        return new com.yunke.repository.db.table.ScriptLibraryGroupModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.ScriptLibraryGroupModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.db.table.ScriptLibraryGroupModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.ScriptLibraryGroupModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.db.table.ScriptLibraryGroupModel) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.db.table.ScriptLibraryGroupModel) p5).createTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.ScriptLibraryGroupModel) p5).updateTime)) {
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
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        java.util.Date v1_2;
        int v0_2 = (((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.name.hashCode()) * 31);
        java.util.Date v1_1 = this.createTime;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_5 = ((v0_2 + v1_2) * 31);
        java.util.Date v1_3 = this.updateTime;
        if (v1_3 != null) {
            v2 = v1_3.hashCode();
        }
        return (v0_5 + v2);
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.userId;
        String v2 = this.name;
        java.util.Date v3 = this.createTime;
        java.util.Date v4 = this.updateTime;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ScriptLibraryGroupModel(id=");
        v5_1.append(v0_0);
        v5_1.append(", userId=");
        v5_1.append(v1);
        v5_1.append(", name=");
        v5_1.append(v2);
        v5_1.append(", createTime=");
        v5_1.append(v3);
        v5_1.append(", updateTime=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
