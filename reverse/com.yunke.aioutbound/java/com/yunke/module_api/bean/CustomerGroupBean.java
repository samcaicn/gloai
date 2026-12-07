package com.yunke.module_api.bean;
public final class CustomerGroupBean implements java.io.Serializable {
    private final Long id;
    private boolean isSelected;
    private final String name;
    private final Integer sort;

    public CustomerGroupBean(Long p1, String p2, Integer p3)
    {
        this.id = p1;
        this.name = p2;
        this.sort = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CustomerGroupBean copy$default(com.yunke.module_api.bean.CustomerGroupBean p0, Long p1, String p2, Integer p3, int p4, Object p5)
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

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final Integer component3()
    {
        return this.sort;
    }

    public final com.yunke.module_api.bean.CustomerGroupBean copy(Long p1, String p2, Integer p3)
    {
        this = new com.yunke.module_api.bean.CustomerGroupBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CustomerGroupBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.CustomerGroupBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.CustomerGroupBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sort, ((com.yunke.module_api.bean.CustomerGroupBean) p5).sort)) {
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

    public final Long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Integer getSort()
    {
        return this.sort;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.name;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        Integer v3_1 = this.sort;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v4_3 = this.sort;
        StringBuilder v2_1 = new StringBuilder("CustomerGroupBean(id=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(", sort=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
