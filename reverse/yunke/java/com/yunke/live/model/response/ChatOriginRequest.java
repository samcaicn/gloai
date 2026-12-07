package com.yunke.live.model.response;
public final class ChatOriginRequest {
    private final String input;
    private final String instructions;
    private final String model;
    private final String previous_response_id;
    private final Boolean stream;
    private final Object tools;

    public ChatOriginRequest(String p2, String p3, String p4, String p5, Object p6, Boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "input");
        this.model = p2;
        this.input = p3;
        this.previous_response_id = p4;
        this.instructions = p5;
        this.tools = p6;
        this.stream = p7;
        return;
    }

    public synthetic ChatOriginRequest(String p2, String p3, String p4, String p5, Object p6, Boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.live.model.response.ChatOriginRequest copy$default(com.yunke.live.model.response.ChatOriginRequest p0, String p1, String p2, String p3, String p4, Object p5, Boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.model;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.input;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.previous_response_id;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.instructions;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.tools;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.stream;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.model;
    }

    public final String component2()
    {
        return this.input;
    }

    public final String component3()
    {
        return this.previous_response_id;
    }

    public final String component4()
    {
        return this.instructions;
    }

    public final Object component5()
    {
        return this.tools;
    }

    public final Boolean component6()
    {
        return this.stream;
    }

    public final com.yunke.live.model.response.ChatOriginRequest copy(String p8, String p9, String p10, String p11, Object p12, Boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "input");
        return new com.yunke.live.model.response.ChatOriginRequest(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatOriginRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.live.model.response.ChatOriginRequest) p5).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.input, ((com.yunke.live.model.response.ChatOriginRequest) p5).input)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.previous_response_id, ((com.yunke.live.model.response.ChatOriginRequest) p5).previous_response_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.instructions, ((com.yunke.live.model.response.ChatOriginRequest) p5).instructions)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tools, ((com.yunke.live.model.response.ChatOriginRequest) p5).tools)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.stream, ((com.yunke.live.model.response.ChatOriginRequest) p5).stream)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getInput()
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

    public final String getPrevious_response_id()
    {
        return this.previous_response_id;
    }

    public final Boolean getStream()
    {
        return this.stream;
    }

    public final Object getTools()
    {
        return this.tools;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.model;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v3_1;
        int v0_1 = b.a.a((v0_9 * 31), this.input, 31);
        int v3_0 = this.previous_response_id;
        if (v3_0 != 0) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        int v3_3;
        int v0_3 = ((v0_1 + v3_1) * 31);
        int v3_2 = this.instructions;
        if (v3_2 != 0) {
            v3_3 = v3_2.hashCode();
        } else {
            v3_3 = 0;
        }
        int v3_5;
        int v0_5 = ((v0_3 + v3_3) * 31);
        int v3_4 = this.tools;
        if (v3_4 != 0) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        int v0_7 = ((v0_5 + v3_5) * 31);
        Boolean v4_1 = this.stream;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_7 + v1);
    }

    public String toString()
    {
        String v0_0 = this.model;
        String v1 = this.input;
        String v2 = this.previous_response_id;
        String v3 = this.instructions;
        Object v4 = this.tools;
        String v7_3 = this.stream;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ChatOriginRequest(model=");
        v5_1.append(v0_0);
        v5_1.append(", input=");
        v5_1.append(v1);
        v5_1.append(", previous_response_id=");
        v5_1.append(v2);
        v5_1.append(", instructions=");
        v5_1.append(v3);
        v5_1.append(", tools=");
        v5_1.append(v4);
        v5_1.append(", stream=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
