package com.yunke.repository.model;
public final class YxzModelInfo implements java.io.Serializable {
    private String id;
    private String model_logo;
    private String model_name;
    private String model_type;
    private String name;

    public YxzModelInfo()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public YxzModelInfo(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model_logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "model_type");
        this.id = p2;
        this.name = p3;
        this.model_name = p4;
        this.model_logo = p5;
        this.model_type = p6;
        return;
    }

    public synthetic YxzModelInfo(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        String v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = "";
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.yunke.repository.model.YxzModelInfo copy$default(com.yunke.repository.model.YxzModelInfo p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.model_name;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.model_logo;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.model_type;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.model_name;
    }

    public final String component4()
    {
        return this.model_logo;
    }

    public final String component5()
    {
        return this.model_type;
    }

    public final com.yunke.repository.model.YxzModelInfo copy(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model_logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "model_type");
        return new com.yunke.repository.model.YxzModelInfo(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.YxzModelInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.YxzModelInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.YxzModelInfo) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_name, ((com.yunke.repository.model.YxzModelInfo) p5).model_name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_logo, ((com.yunke.repository.model.YxzModelInfo) p5).model_logo)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_type, ((com.yunke.repository.model.YxzModelInfo) p5).model_type)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getModel_logo()
    {
        return this.model_logo;
    }

    public final String getModel_name()
    {
        return this.model_name;
    }

    public final String getModel_type()
    {
        return this.model_type;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.model_name.hashCode()) * 31) + this.model_logo.hashCode()) * 31) + this.model_type.hashCode());
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setModel_logo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_logo = p2;
        return;
    }

    public final void setModel_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_name = p2;
        return;
    }

    public final void setModel_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_type = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.model_name;
        String v3 = this.model_logo;
        String v4 = this.model_type;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("YxzModelInfo(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", model_name=");
        v5_1.append(v2);
        v5_1.append(", model_logo=");
        v5_1.append(v3);
        v5_1.append(", model_type=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
