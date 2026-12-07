package com.yunke.live.model.response;
public final class DigitalChatRequest {
    private final String id;
    private final String input;
    private final String instructions;
    private final String model;
    private final String previous_response_id;
    private final Boolean stream;
    private final Object tools;

    public DigitalChatRequest(String p2, String p3, String p4, String p5, String p6, Object p7, Boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "input");
        this.id = p2;
        this.model = p3;
        this.input = p4;
        this.previous_response_id = p5;
        this.instructions = p6;
        this.tools = p7;
        this.stream = p8;
        return;
    }

    public synthetic DigitalChatRequest(String p2, String p3, String p4, String p5, String p6, Object p7, Boolean p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.live.model.response.DigitalChatRequest copy$default(com.yunke.live.model.response.DigitalChatRequest p0, String p1, String p2, String p3, String p4, String p5, Object p6, Boolean p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.model;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.input;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.previous_response_id;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.instructions;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.tools;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.stream;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.model;
    }

    public final String component3()
    {
        return this.input;
    }

    public final String component4()
    {
        return this.previous_response_id;
    }

    public final String component5()
    {
        return this.instructions;
    }

    public final Object component6()
    {
        return this.tools;
    }

    public final Boolean component7()
    {
        return this.stream;
    }

    public final com.yunke.live.model.response.DigitalChatRequest copy(String p9, String p10, String p11, String p12, String p13, Object p14, Boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "input");
        return new com.yunke.live.model.response.DigitalChatRequest(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.DigitalChatRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.live.model.response.DigitalChatRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.live.model.response.DigitalChatRequest) p5).model)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.input, ((com.yunke.live.model.response.DigitalChatRequest) p5).input)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.previous_response_id, ((com.yunke.live.model.response.DigitalChatRequest) p5).previous_response_id)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.instructions, ((com.yunke.live.model.response.DigitalChatRequest) p5).instructions)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tools, ((com.yunke.live.model.response.DigitalChatRequest) p5).tools)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.stream, ((com.yunke.live.model.response.DigitalChatRequest) p5).stream)) {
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
        int v2_0;
        int v0_11 = (this.id.hashCode() * 31);
        int v2_8 = this.model;
        int v3 = 0;
        if (v2_8 != 0) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_3;
        int v0_3 = b.a.a(((v0_11 + v2_0) * 31), this.input, 31);
        int v2_2 = this.previous_response_id;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.instructions;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.tools;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_10 = ((v0_8 + v2_7) * 31);
        Boolean v4_1 = this.stream;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_10 + v3);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.model;
        String v2 = this.input;
        String v3 = this.previous_response_id;
        String v4 = this.instructions;
        Object v5 = this.tools;
        String v8_3 = this.stream;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("DigitalChatRequest(id=");
        v6_1.append(v0_0);
        v6_1.append(", model=");
        v6_1.append(v1);
        v6_1.append(", input=");
        v6_1.append(v2);
        v6_1.append(", previous_response_id=");
        v6_1.append(v3);
        v6_1.append(", instructions=");
        v6_1.append(v4);
        v6_1.append(", tools=");
        v6_1.append(v5);
        v6_1.append(", stream=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
