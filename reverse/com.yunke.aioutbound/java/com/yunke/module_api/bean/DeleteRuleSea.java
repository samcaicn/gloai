package com.yunke.module_api.bean;
public final class DeleteRuleSea implements java.io.Serializable {
    private final Integer id;
    private final String seaName;

    public DeleteRuleSea()
    {
        this(0, 0, 3, 0);
        return;
    }

    public DeleteRuleSea(Integer p1, String p2)
    {
        this.id = p1;
        this.seaName = p2;
        return;
    }

    public synthetic DeleteRuleSea(Integer p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.DeleteRuleSea copy$default(com.yunke.module_api.bean.DeleteRuleSea p0, Integer p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.seaName;
        }
        return p0.copy(p1, p2);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.seaName;
    }

    public final com.yunke.module_api.bean.DeleteRuleSea copy(Integer p1, String p2)
    {
        this = new com.yunke.module_api.bean.DeleteRuleSea;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DeleteRuleSea)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.DeleteRuleSea) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.seaName, ((com.yunke.module_api.bean.DeleteRuleSea) p5).seaName)) {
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
            return 1;
        }
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final String getSeaName()
    {
        return this.seaName;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.seaName;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.seaName;
        StringBuilder v1_1 = new StringBuilder("DeleteRuleSea(id=");
        v1_1.append(v0_0);
        v1_1.append(", seaName=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
