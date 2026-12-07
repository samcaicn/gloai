package com.yunke.repository.entity;
public final class ScriptLibraryRawResult {
    private final String content;
    private final String groupId;
    private final String key;

    public ScriptLibraryRawResult(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        this.groupId = p2;
        this.key = p3;
        this.content = p4;
        return;
    }

    public static synthetic com.yunke.repository.entity.ScriptLibraryRawResult copy$default(com.yunke.repository.entity.ScriptLibraryRawResult p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.groupId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.key;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.content;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.groupId;
    }

    public final String component2()
    {
        return this.key;
    }

    public final String component3()
    {
        return this.content;
    }

    public final com.yunke.repository.entity.ScriptLibraryRawResult copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        return new com.yunke.repository.entity.ScriptLibraryRawResult(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.entity.ScriptLibraryRawResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.entity.ScriptLibraryRawResult) p5).groupId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.entity.ScriptLibraryRawResult) p5).key)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.entity.ScriptLibraryRawResult) p5).content)) {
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

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getKey()
    {
        return this.key;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_5 = (this.groupId.hashCode() * 31);
        String v1_1 = this.key;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        String v1_0 = this.content;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.groupId;
        String v1 = this.key;
        String v2 = this.content;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ScriptLibraryRawResult(groupId=");
        v3_1.append(v0_0);
        v3_1.append(", key=");
        v3_1.append(v1);
        v3_1.append(", content=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
