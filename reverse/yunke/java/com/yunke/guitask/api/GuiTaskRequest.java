package com.yunke.guitask.api;
public final class GuiTaskRequest {
    private final java.util.List messages;
    private final com.yunke.guitask.api.MetaData metadata;
    private final String model;
    private final boolean stream;
    private final double temperature;

    public GuiTaskRequest(String p2, java.util.List p3, double p4, boolean p6, com.yunke.guitask.api.MetaData p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.model = p2;
        this.messages = p3;
        this.temperature = p4;
        this.stream = p6;
        this.metadata = p7;
        return;
    }

    public synthetic GuiTaskRequest(String p1, java.util.List p2, double p3, boolean p5, com.yunke.guitask.api.MetaData p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p1 = "default";
        }
        if ((p7 & 4) != 0) {
            p3 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p1, p2, p3, p5, p6);
        return;
    }

    public static synthetic com.yunke.guitask.api.GuiTaskRequest copy$default(com.yunke.guitask.api.GuiTaskRequest p0, String p1, java.util.List p2, double p3, boolean p5, com.yunke.guitask.api.MetaData p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.model;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.messages;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.temperature;
        }
        if ((p7 & 8) != 0) {
            p5 = p0.stream;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.metadata;
        }
        return p0.copy(p1, p2, p3, p5, p6);
    }

    public final String component1()
    {
        return this.model;
    }

    public final java.util.List component2()
    {
        return this.messages;
    }

    public final double component3()
    {
        return this.temperature;
    }

    public final boolean component4()
    {
        return this.stream;
    }

    public final com.yunke.guitask.api.MetaData component5()
    {
        return this.metadata;
    }

    public final com.yunke.guitask.api.GuiTaskRequest copy(String p8, java.util.List p9, double p10, boolean p12, com.yunke.guitask.api.MetaData p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "messages");
        return new com.yunke.guitask.api.GuiTaskRequest(p8, p9, p10, p12, p13);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.guitask.api.GuiTaskRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.guitask.api.GuiTaskRequest) p8).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.guitask.api.GuiTaskRequest) p8).messages)) {
                        if (Double.compare(this.temperature, ((com.yunke.guitask.api.GuiTaskRequest) p8).temperature) == 0) {
                            if (this.stream == ((com.yunke.guitask.api.GuiTaskRequest) p8).stream) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.guitask.api.GuiTaskRequest) p8).metadata)) {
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

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final com.yunke.guitask.api.MetaData getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final boolean getStream()
    {
        return this.stream;
    }

    public final double getTemperature()
    {
        return this.temperature;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_4 = (((((((this.model.hashCode() * 31) + this.messages.hashCode()) * 31) + Double.hashCode(this.temperature)) * 31) + Boolean.hashCode(this.stream)) * 31);
        int v3_1 = this.metadata;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_4 + v3_2);
    }

    public String toString()
    {
        String v0_0 = this.model;
        java.util.List v1 = this.messages;
        double v2 = this.temperature;
        boolean v4 = this.stream;
        String v7_3 = this.metadata;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("GuiTaskRequest(model=");
        v5_1.append(v0_0);
        v5_1.append(", messages=");
        v5_1.append(v1);
        v5_1.append(", temperature=");
        v5_1.append(v2);
        v5_1.append(", stream=");
        v5_1.append(v4);
        v5_1.append(", metadata=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
