package com.yunke.repository.model;
public final class YxzSubAccountInfo implements java.io.Serializable {
    private String email;
    private String id;
    private String name;

    public YxzSubAccountInfo()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public YxzSubAccountInfo(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "email");
        this.id = p2;
        this.name = p3;
        this.email = p4;
        return;
    }

    public synthetic YxzSubAccountInfo(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.YxzSubAccountInfo copy$default(com.yunke.repository.model.YxzSubAccountInfo p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.email;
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

    public final String component3()
    {
        return this.email;
    }

    public final com.yunke.repository.model.YxzSubAccountInfo copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "email");
        return new com.yunke.repository.model.YxzSubAccountInfo(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.YxzSubAccountInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.YxzSubAccountInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.YxzSubAccountInfo) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.email, ((com.yunke.repository.model.YxzSubAccountInfo) p5).email)) {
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

    public final String getEmail()
    {
        return this.email;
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
        return ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.email.hashCode());
    }

    public final void setEmail(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.email = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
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
        String v2 = this.email;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("YxzSubAccountInfo(id=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", email=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
