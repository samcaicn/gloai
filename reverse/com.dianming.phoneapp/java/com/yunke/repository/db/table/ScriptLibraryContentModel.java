package com.yunke.repository.db.table;
public final class ScriptLibraryContentModel {
    private String content;
    private java.util.Date createTime;
    private String groupId;
    private int id;
    private java.util.Date updateTime;
    private String userId;

    public ScriptLibraryContentModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ScriptLibraryContentModel(int p2, String p3, String p4, String p5, java.util.Date p6, java.util.Date p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "content");
        this.id = p2;
        this.userId = p3;
        this.groupId = p4;
        this.content = p5;
        this.createTime = p6;
        this.updateTime = p7;
        return;
    }

    public synthetic ScriptLibraryContentModel(int p2, String p3, String p4, String p5, java.util.Date p6, java.util.Date p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        int v4_1;
        com.yunke.repository.db.table.ScriptLibraryContentModel v3_1;
        String v7_1;
        String v8_2;
        int v6_1;
        com.yunke.repository.db.table.ScriptLibraryContentModel v5_1;
        String v9_3;
        if ((p8 & 32) == 0) {
            v9_3 = p7;
            v8_2 = p6;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        } else {
            v9_3 = 0;
            v7_1 = p5;
            v8_2 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_2, v9_3);
        return;
    }

    public static synthetic com.yunke.repository.db.table.ScriptLibraryContentModel copy$default(com.yunke.repository.db.table.ScriptLibraryContentModel p0, int p1, String p2, String p3, String p4, java.util.Date p5, java.util.Date p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.groupId;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.content;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.createTime;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.groupId;
    }

    public final String component4()
    {
        return this.content;
    }

    public final java.util.Date component5()
    {
        return this.createTime;
    }

    public final java.util.Date component6()
    {
        return this.updateTime;
    }

    public final com.yunke.repository.db.table.ScriptLibraryContentModel copy(int p9, String p10, String p11, String p12, java.util.Date p13, java.util.Date p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        return new com.yunke.repository.db.table.ScriptLibraryContentModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.ScriptLibraryContentModel)) {
                if (this.id == ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).groupId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).content)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).createTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p5).updateTime)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final int getId()
    {
        return this.id;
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
        java.util.Date v1_4;
        int v0_4 = (((((((Integer.hashCode(this.id) * 31) + this.userId.hashCode()) * 31) + this.groupId.hashCode()) * 31) + this.content.hashCode()) * 31);
        java.util.Date v1_3 = this.createTime;
        int v2 = 0;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_4 + v1_4) * 31);
        java.util.Date v1_5 = this.updateTime;
        if (v1_5 != null) {
            v2 = v1_5.hashCode();
        }
        return (v0_7 + v2);
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setGroupId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupId = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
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
        String v2 = this.groupId;
        String v3 = this.content;
        java.util.Date v4 = this.createTime;
        java.util.Date v5 = this.updateTime;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ScriptLibraryContentModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", userId=");
        v6_1.append(v1);
        v6_1.append(", groupId=");
        v6_1.append(v2);
        v6_1.append(", content=");
        v6_1.append(v3);
        v6_1.append(", createTime=");
        v6_1.append(v4);
        v6_1.append(", updateTime=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
