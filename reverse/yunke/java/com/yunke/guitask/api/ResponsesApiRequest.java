package com.yunke.guitask.api;
public final class ResponsesApiRequest {
    private final java.util.List input;
    private final String instructions;
    private final String model;
    private final String previousResponseId;
    private final boolean stream;

    public ResponsesApiRequest(String p2, java.util.List p3, String p4, String p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "input");
        this.model = p2;
        this.input = p3;
        this.instructions = p4;
        this.previousResponseId = p5;
        this.stream = p6;
        return;
    }

    public synthetic ResponsesApiRequest(String p2, java.util.List p3, String p4, String p5, boolean p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "doubao-seed-2-0-mini-260428";
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponsesApiRequest copy$default(com.yunke.guitask.api.ResponsesApiRequest p0, String p1, java.util.List p2, String p3, String p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.model;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.input;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.instructions;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.previousResponseId;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.stream;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.model;
    }

    public final java.util.List component2()
    {
        return this.input;
    }

    public final String component3()
    {
        return this.instructions;
    }

    public final String component4()
    {
        return this.previousResponseId;
    }

    public final boolean component5()
    {
        return this.stream;
    }

    public final com.yunke.guitask.api.ResponsesApiRequest copy(String p7, java.util.List p8, String p9, String p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        return new com.yunke.guitask.api.ResponsesApiRequest(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponsesApiRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.guitask.api.ResponsesApiRequest) p5).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.input, ((com.yunke.guitask.api.ResponsesApiRequest) p5).input)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.instructions, ((com.yunke.guitask.api.ResponsesApiRequest) p5).instructions)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.previousResponseId, ((com.yunke.guitask.api.ResponsesApiRequest) p5).previousResponseId)) {
                                if (this.stream == ((com.yunke.guitask.api.ResponsesApiRequest) p5).stream) {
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

    public final java.util.List getInput()
    {
        return this.input;
    }

    public final String getInstructions()
    {
        return this.instructions;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getPreviousResponseId()
    {
        return this.previousResponseId;
    }

    public final boolean getStream()
    {
        return this.stream;
    }

    public int hashCode()
    {
        String v1_0;
        int v0_9 = (((this.model.hashCode() * 31) + this.input.hashCode()) * 31);
        String v1_4 = this.instructions;
        int v2 = 0;
        if (v1_4 != null) {
            v1_0 = v1_4.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_9 + v1_0) * 31);
        String v1_1 = this.previousResponseId;
        if (v1_1 != null) {
            v2 = v1_1.hashCode();
        }
        return (((v0_2 + v2) * 31) + Boolean.hashCode(this.stream));
    }

    public String toString()
    {
        String v0_0 = this.model;
        java.util.List v1 = this.input;
        String v2 = this.instructions;
        String v3 = this.previousResponseId;
        String v6_3 = this.stream;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ResponsesApiRequest(model=");
        v4_1.append(v0_0);
        v4_1.append(", input=");
        v4_1.append(v1);
        v4_1.append(", instructions=");
        v4_1.append(v2);
        v4_1.append(", previousResponseId=");
        v4_1.append(v3);
        v4_1.append(", stream=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
