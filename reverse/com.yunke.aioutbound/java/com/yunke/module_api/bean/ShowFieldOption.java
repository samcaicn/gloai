package com.yunke.module_api.bean;
public final class ShowFieldOption implements java.io.Serializable {
    private final java.util.List childList;
    private final int id;
    private final String n;

    public ShowFieldOption()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ShowFieldOption(int p1, String p2, java.util.List p3)
    {
        this.id = p1;
        this.n = p2;
        this.childList = p3;
        return;
    }

    public synthetic ShowFieldOption(int p2, String p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ShowFieldOption copy$default(com.yunke.module_api.bean.ShowFieldOption p0, int p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.n;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.childList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.n;
    }

    public final java.util.List component3()
    {
        return this.childList;
    }

    public final com.yunke.module_api.bean.ShowFieldOption copy(int p1, String p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.ShowFieldOption;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ShowFieldOption)) {
                if (this.id == ((com.yunke.module_api.bean.ShowFieldOption) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.module_api.bean.ShowFieldOption) p5).n)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.childList, ((com.yunke.module_api.bean.ShowFieldOption) p5).childList)) {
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

    public final java.util.List getChildList()
    {
        return this.childList;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getN()
    {
        return this.n;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (Integer.hashCode(this.id) * 31);
        int v1_0 = this.n;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        java.util.List v3_1 = this.childList;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        return ax3.r(ax3.t("ShowFieldOption(id=", this.id, ", n=", this.n, ", childList="), this.childList, ")");
    }
}
