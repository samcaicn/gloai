package com.yunke.home.model.request;
public final class ScriptCategorySaveRequest {
    private final Integer id;
    private final String name;
    private final int sort;

    public ScriptCategorySaveRequest(Integer p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.sort = p4;
        return;
    }

    public synthetic ScriptCategorySaveRequest(Integer p1, String p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.request.ScriptCategorySaveRequest copy$default(com.yunke.home.model.request.ScriptCategorySaveRequest p0, Integer p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.sort;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.sort;
    }

    public final com.yunke.home.model.request.ScriptCategorySaveRequest copy(Integer p1, String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.model.request.ScriptCategorySaveRequest v0_1 = new com.yunke.home.model.request.ScriptCategorySaveRequest;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.ScriptCategorySaveRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.request.ScriptCategorySaveRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.ScriptCategorySaveRequest) p5).name)) {
                        if (this.sort == ((com.yunke.home.model.request.ScriptCategorySaveRequest) p5).sort) {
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

    public final Integer getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getSort()
    {
        return this.sort;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.id;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return ((((v0_3 * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.sort));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v4_3 = this.sort;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ScriptCategorySaveRequest(id=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(", sort=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
