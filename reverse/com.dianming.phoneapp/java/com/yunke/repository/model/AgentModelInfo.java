package com.yunke.repository.model;
public final class AgentModelInfo implements java.io.Serializable {
    private String id;
    private String model_name;
    private String type;

    public AgentModelInfo()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AgentModelInfo(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        this.id = p2;
        this.model_name = p3;
        this.type = p4;
        return;
    }

    public synthetic AgentModelInfo(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static synthetic com.yunke.repository.model.AgentModelInfo copy$default(com.yunke.repository.model.AgentModelInfo p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.model_name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.type;
        }
        return p0.copy(p1, p2, p3);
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

    public final com.yunke.repository.model.AgentModelInfo copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        return new com.yunke.repository.model.AgentModelInfo(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AgentModelInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AgentModelInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_name, ((com.yunke.repository.model.AgentModelInfo) p5).model_name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.AgentModelInfo) p5).type)) {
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

    public final String getId()
    {
        return this.id;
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
        return ((((this.id.hashCode() * 31) + this.model_name.hashCode()) * 31) + this.type.hashCode());
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setModel_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_name = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.model_name;
        String v2 = this.type;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AgentModelInfo(id=");
        v3_1.append(v0_0);
        v3_1.append(", model_name=");
        v3_1.append(v1);
        v3_1.append(", type=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
