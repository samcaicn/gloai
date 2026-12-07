package com.yunke.guitask.api;
public final class GuiTaskResponse {
    private final java.util.List choices;
    private final com.yunke.guitask.api.ErrorResponse error;
    private final String id;
    private final com.yunke.guitask.api.MetaData metadata;

    public GuiTaskResponse()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GuiTaskResponse(String p1, java.util.List p2, com.yunke.guitask.api.ErrorResponse p3, com.yunke.guitask.api.MetaData p4)
    {
        this.id = p1;
        this.choices = p2;
        this.error = p3;
        this.metadata = p4;
        return;
    }

    public synthetic GuiTaskResponse(String p2, java.util.List p3, com.yunke.guitask.api.ErrorResponse p4, com.yunke.guitask.api.MetaData p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.guitask.api.GuiTaskResponse copy$default(com.yunke.guitask.api.GuiTaskResponse p0, String p1, java.util.List p2, com.yunke.guitask.api.ErrorResponse p3, com.yunke.guitask.api.MetaData p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.choices;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.error;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.metadata;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final java.util.List component2()
    {
        return this.choices;
    }

    public final com.yunke.guitask.api.ErrorResponse component3()
    {
        return this.error;
    }

    public final com.yunke.guitask.api.MetaData component4()
    {
        return this.metadata;
    }

    public final com.yunke.guitask.api.GuiTaskResponse copy(String p1, java.util.List p2, com.yunke.guitask.api.ErrorResponse p3, com.yunke.guitask.api.MetaData p4)
    {
        this = new com.yunke.guitask.api.GuiTaskResponse;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.GuiTaskResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.guitask.api.GuiTaskResponse) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.guitask.api.GuiTaskResponse) p5).choices)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.guitask.api.GuiTaskResponse) p5).error)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.guitask.api.GuiTaskResponse) p5).metadata)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final com.yunke.guitask.api.ErrorResponse getError()
    {
        return this.error;
    }

    public final String getId()
    {
        return this.id;
    }

    public final com.yunke.guitask.api.MetaData getMetadata()
    {
        return this.metadata;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.choices;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.error;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        com.yunke.guitask.api.MetaData v3_1 = this.metadata;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        java.util.List v1 = this.choices;
        com.yunke.guitask.api.ErrorResponse v2 = this.error;
        String v5_3 = this.metadata;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GuiTaskResponse(id=");
        v3_1.append(v0_0);
        v3_1.append(", choices=");
        v3_1.append(v1);
        v3_1.append(", error=");
        v3_1.append(v2);
        v3_1.append(", metadata=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
