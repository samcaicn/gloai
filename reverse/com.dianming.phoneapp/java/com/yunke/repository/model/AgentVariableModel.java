package com.yunke.repository.model;
public final class AgentVariableModel implements java.io.Serializable {
    private String data_type;
    private String default_value;
    private boolean is_required;
    private String variable_name;

    public AgentVariableModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public AgentVariableModel(String p2, String p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "default_value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "variable_name");
        this.data_type = p2;
        this.default_value = p3;
        this.is_required = p4;
        this.variable_name = p5;
        return;
    }

    public synthetic AgentVariableModel(String p2, String p3, boolean p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.AgentVariableModel copy$default(com.yunke.repository.model.AgentVariableModel p0, String p1, String p2, boolean p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.data_type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.default_value;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.is_required;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.variable_name;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.data_type;
    }

    public final String component2()
    {
        return this.default_value;
    }

    public final boolean component3()
    {
        return this.is_required;
    }

    public final String component4()
    {
        return this.variable_name;
    }

    public final com.yunke.repository.model.AgentVariableModel copy(String p2, String p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "default_value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "variable_name");
        return new com.yunke.repository.model.AgentVariableModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AgentVariableModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.data_type, ((com.yunke.repository.model.AgentVariableModel) p5).data_type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.default_value, ((com.yunke.repository.model.AgentVariableModel) p5).default_value)) {
                        if (this.is_required == ((com.yunke.repository.model.AgentVariableModel) p5).is_required) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.variable_name, ((com.yunke.repository.model.AgentVariableModel) p5).variable_name)) {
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
            return 1;
        }
    }

    public final String getData_type()
    {
        return this.data_type;
    }

    public final String getDefault_value()
    {
        return this.default_value;
    }

    public final String getVariable_name()
    {
        return this.variable_name;
    }

    public int hashCode()
    {
        int v0_6 = ((this.data_type.hashCode() * 31) + this.default_value.hashCode());
        int v1_0 = this.is_required;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((((v0_6 * 31) + v1_0) * 31) + this.variable_name.hashCode());
    }

    public final boolean is_required()
    {
        return this.is_required;
    }

    public final void setData_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.data_type = p2;
        return;
    }

    public final void setDefault_value(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.default_value = p2;
        return;
    }

    public final void setVariable_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.variable_name = p2;
        return;
    }

    public final void set_required(boolean p1)
    {
        this.is_required = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.data_type;
        String v1 = this.default_value;
        boolean v2 = this.is_required;
        String v3 = this.variable_name;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AgentVariableModel(data_type=");
        v4_1.append(v0_0);
        v4_1.append(", default_value=");
        v4_1.append(v1);
        v4_1.append(", is_required=");
        v4_1.append(v2);
        v4_1.append(", variable_name=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
