package com.yunke.repository.model;
public final class TiktokSendActionModel {
    private String enterprise;
    private String id;
    private String name;

    public TiktokSendActionModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TiktokSendActionModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "enterprise");
        this.name = p2;
        this.id = p3;
        this.enterprise = p4;
        return;
    }

    public synthetic TiktokSendActionModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static synthetic com.yunke.repository.model.TiktokSendActionModel copy$default(com.yunke.repository.model.TiktokSendActionModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.enterprise;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.enterprise;
    }

    public final com.yunke.repository.model.TiktokSendActionModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "enterprise");
        return new com.yunke.repository.model.TiktokSendActionModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokSendActionModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.TiktokSendActionModel) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokSendActionModel) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.enterprise, ((com.yunke.repository.model.TiktokSendActionModel) p5).enterprise)) {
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

    public final String getEnterprise()
    {
        return this.enterprise;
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
        return ((((this.name.hashCode() * 31) + this.id.hashCode()) * 31) + this.enterprise.hashCode());
    }

    public final void setEnterprise(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.enterprise = p2;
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
        String v0_0 = this.name;
        String v1 = this.id;
        String v2 = this.enterprise;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TiktokSendActionModel(name=");
        v3_1.append(v0_0);
        v3_1.append(", id=");
        v3_1.append(v1);
        v3_1.append(", enterprise=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
