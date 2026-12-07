package com.yunke.module_api.bean;
public final class IndustryClassifyBean implements java.io.Serializable {
    private final java.util.List children;
    private final String id;
    private final String name;

    public IndustryClassifyBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public IndustryClassifyBean(String p1, String p2, java.util.List p3)
    {
        p1.getClass();
        p2.getClass();
        this.id = p1;
        this.name = p2;
        this.children = p3;
        return;
    }

    public synthetic IndustryClassifyBean(String p2, String p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.IndustryClassifyBean copy$default(com.yunke.module_api.bean.IndustryClassifyBean p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.children;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final java.util.List component3()
    {
        return this.children;
    }

    public final com.yunke.module_api.bean.IndustryClassifyBean copy(String p1, String p2, java.util.List p3)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.IndustryClassifyBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.IndustryClassifyBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.IndustryClassifyBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.IndustryClassifyBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.children, ((com.yunke.module_api.bean.IndustryClassifyBean) p5).children)) {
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

    public final java.util.List getChildren()
    {
        return this.children;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v3_1;
        int v0_4 = ax3.b((this.id.hashCode() * 31), 31, this.name);
        int v3_2 = this.children;
        if (v3_2 != 0) {
            v3_1 = v3_2.hashCode();
        } else {
            v3_1 = 0;
        }
        return (v0_4 + v3_1);
    }

    public String toString()
    {
        return ax3.r(qq0.m("IndustryClassifyBean(id=", this.id, ", name=", this.name, ", children="), this.children, ")");
    }
}
