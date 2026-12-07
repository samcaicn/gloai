package com.yunke.live.model.response;
public final class ChatUsage {
    private final Integer input_tokens;
    private final com.yunke.live.model.response.ChatTokenDetails input_tokens_details;
    private final Integer output_tokens;
    private final com.yunke.live.model.response.ChatOutputTokenDetails output_tokens_details;
    private final Integer total_tokens;
    private final java.util.List x_details;

    public ChatUsage()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ChatUsage(Integer p1, com.yunke.live.model.response.ChatTokenDetails p2, Integer p3, com.yunke.live.model.response.ChatOutputTokenDetails p4, Integer p5, java.util.List p6)
    {
        this.input_tokens = p1;
        this.input_tokens_details = p2;
        this.output_tokens = p3;
        this.output_tokens_details = p4;
        this.total_tokens = p5;
        this.x_details = p6;
        return;
    }

    public synthetic ChatUsage(Integer p2, com.yunke.live.model.response.ChatTokenDetails p3, Integer p4, com.yunke.live.model.response.ChatOutputTokenDetails p5, Integer p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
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

    public static synthetic com.yunke.live.model.response.ChatUsage copy$default(com.yunke.live.model.response.ChatUsage p0, Integer p1, com.yunke.live.model.response.ChatTokenDetails p2, Integer p3, com.yunke.live.model.response.ChatOutputTokenDetails p4, Integer p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.input_tokens;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.input_tokens_details;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.output_tokens;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.output_tokens_details;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.total_tokens;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.x_details;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final Integer component1()
    {
        return this.input_tokens;
    }

    public final com.yunke.live.model.response.ChatTokenDetails component2()
    {
        return this.input_tokens_details;
    }

    public final Integer component3()
    {
        return this.output_tokens;
    }

    public final com.yunke.live.model.response.ChatOutputTokenDetails component4()
    {
        return this.output_tokens_details;
    }

    public final Integer component5()
    {
        return this.total_tokens;
    }

    public final java.util.List component6()
    {
        return this.x_details;
    }

    public final com.yunke.live.model.response.ChatUsage copy(Integer p1, com.yunke.live.model.response.ChatTokenDetails p2, Integer p3, com.yunke.live.model.response.ChatOutputTokenDetails p4, Integer p5, java.util.List p6)
    {
        return new com.yunke.live.model.response.ChatUsage(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatUsage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.input_tokens, ((com.yunke.live.model.response.ChatUsage) p5).input_tokens)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.input_tokens_details, ((com.yunke.live.model.response.ChatUsage) p5).input_tokens_details)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.output_tokens, ((com.yunke.live.model.response.ChatUsage) p5).output_tokens)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.output_tokens_details, ((com.yunke.live.model.response.ChatUsage) p5).output_tokens_details)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.total_tokens, ((com.yunke.live.model.response.ChatUsage) p5).total_tokens)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.x_details, ((com.yunke.live.model.response.ChatUsage) p5).x_details)) {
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

    public final Integer getInput_tokens()
    {
        return this.input_tokens;
    }

    public final com.yunke.live.model.response.ChatTokenDetails getInput_tokens_details()
    {
        return this.input_tokens_details;
    }

    public final Integer getOutput_tokens()
    {
        return this.output_tokens;
    }

    public final com.yunke.live.model.response.ChatOutputTokenDetails getOutput_tokens_details()
    {
        return this.output_tokens_details;
    }

    public final Integer getTotal_tokens()
    {
        return this.total_tokens;
    }

    public final java.util.List getX_details()
    {
        return this.x_details;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.input_tokens;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.input_tokens_details;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.output_tokens;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.output_tokens_details;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.total_tokens;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        java.util.List v3_1 = this.x_details;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v0_0 = this.input_tokens;
        com.yunke.live.model.response.ChatTokenDetails v1 = this.input_tokens_details;
        Integer v2 = this.output_tokens;
        com.yunke.live.model.response.ChatOutputTokenDetails v3 = this.output_tokens_details;
        Integer v4 = this.total_tokens;
        String v7_3 = this.x_details;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ChatUsage(input_tokens=");
        v5_1.append(v0_0);
        v5_1.append(", input_tokens_details=");
        v5_1.append(v1);
        v5_1.append(", output_tokens=");
        v5_1.append(v2);
        v5_1.append(", output_tokens_details=");
        v5_1.append(v3);
        v5_1.append(", total_tokens=");
        v5_1.append(v4);
        v5_1.append(", x_details=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
