package com.yunke.home.model.response;
public final class Model {
    private final String icon;
    private final String id;
    private final String logo;
    private final String model_name;
    private final String type;

    public Model(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "icon");
        this.id = p2;
        this.model_name = p3;
        this.type = p4;
        this.logo = p5;
        this.icon = p6;
        return;
    }

    public static synthetic com.yunke.home.model.response.Model copy$default(com.yunke.home.model.response.Model p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.model_name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.logo;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.icon;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.model_name;
    }

    public final String component3()
    {
        return this.type;
    }

    public final String component4()
    {
        return this.logo;
    }

    public final String component5()
    {
        return this.icon;
    }

    public final com.yunke.home.model.response.Model copy(String p7, String p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "icon");
        return new com.yunke.home.model.response.Model(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.Model)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.Model) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_name, ((com.yunke.home.model.response.Model) p5).model_name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.home.model.response.Model) p5).type)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.logo, ((com.yunke.home.model.response.Model) p5).logo)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.home.model.response.Model) p5).icon)) {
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

    public final String getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLogo()
    {
        return this.logo;
    }

    public final String getModel_name()
    {
        return this.model_name;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((this.id.hashCode() * 31) + this.model_name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.logo.hashCode()) * 31) + this.icon.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.model_name;
        String v2 = this.type;
        String v3 = this.logo;
        String v6_3 = this.icon;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("Model(id=");
        v4_1.append(v0_0);
        v4_1.append(", model_name=");
        v4_1.append(v1);
        v4_1.append(", type=");
        v4_1.append(v2);
        v4_1.append(", logo=");
        v4_1.append(v3);
        v4_1.append(", icon=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
