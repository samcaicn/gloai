package com.yunke.helper.entity;
public final class AiAppInstanceEntity {
    public static final int $stable = 8;
    private final String categoryName;
    private final java.util.List data;
    private final int size;

    static AiAppInstanceEntity()
    {
        return;
    }

    public AiAppInstanceEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AiAppInstanceEntity(String p2, int p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "categoryName");
        this.categoryName = p2;
        this.size = p3;
        this.data = p4;
        return;
    }

    public synthetic AiAppInstanceEntity(String p1, int p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.entity.AiAppInstanceEntity copy$default(com.yunke.helper.entity.AiAppInstanceEntity p0, String p1, int p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.categoryName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.size;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.data;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.categoryName;
    }

    public final int component2()
    {
        return this.size;
    }

    public final java.util.List component3()
    {
        return this.data;
    }

    public final com.yunke.helper.entity.AiAppInstanceEntity copy(String p2, int p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "categoryName");
        return new com.yunke.helper.entity.AiAppInstanceEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.AiAppInstanceEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.categoryName, ((com.yunke.helper.entity.AiAppInstanceEntity) p5).categoryName)) {
                    if (this.size == ((com.yunke.helper.entity.AiAppInstanceEntity) p5).size) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.helper.entity.AiAppInstanceEntity) p5).data)) {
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

    public final String getCategoryName()
    {
        return this.categoryName;
    }

    public final java.util.List getData()
    {
        return this.data;
    }

    public final int getSize()
    {
        return this.size;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_5 = (((this.categoryName.hashCode() * 31) + Integer.hashCode(this.size)) * 31);
        int v1_3 = this.data;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        return (v0_5 + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.categoryName;
        int v1 = this.size;
        java.util.List v2 = this.data;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiAppInstanceEntity(categoryName=");
        v3_1.append(v0_0);
        v3_1.append(", size=");
        v3_1.append(v1);
        v3_1.append(", data=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
