package com.yunke.repository.entity;
public final class ScriptLibraryResult {
    private java.util.List contents;
    private String groupId;
    private java.util.List keys;

    public ScriptLibraryResult(String p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        this.groupId = p2;
        this.keys = p3;
        this.contents = p4;
        return;
    }

    public static synthetic com.yunke.repository.entity.ScriptLibraryResult copy$default(com.yunke.repository.entity.ScriptLibraryResult p0, String p1, java.util.List p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.groupId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.keys;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.contents;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.groupId;
    }

    public final java.util.List component2()
    {
        return this.keys;
    }

    public final java.util.List component3()
    {
        return this.contents;
    }

    public final com.yunke.repository.entity.ScriptLibraryResult copy(String p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        return new com.yunke.repository.entity.ScriptLibraryResult(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.entity.ScriptLibraryResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.entity.ScriptLibraryResult) p5).groupId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keys, ((com.yunke.repository.entity.ScriptLibraryResult) p5).keys)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.repository.entity.ScriptLibraryResult) p5).contents)) {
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

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final java.util.List getKeys()
    {
        return this.keys;
    }

    public int hashCode()
    {
        java.util.List v1_2;
        int v0_5 = (this.groupId.hashCode() * 31);
        java.util.List v1_1 = this.keys;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        java.util.List v1_0 = this.contents;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public final void setContents(java.util.List p1)
    {
        this.contents = p1;
        return;
    }

    public final void setGroupId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupId = p2;
        return;
    }

    public final void setKeys(java.util.List p1)
    {
        this.keys = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.groupId;
        java.util.List v1 = this.keys;
        java.util.List v2 = this.contents;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ScriptLibraryResult(groupId=");
        v3_1.append(v0_0);
        v3_1.append(", keys=");
        v3_1.append(v1);
        v3_1.append(", contents=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
