package com.yunke.live.model.response;
public final class ChatUsageDetail {
    private final Integer input_tokens;
    private final Integer output_tokens;
    private final com.yunke.live.model.response.ChatOutputTokenDetails output_tokens_details;
    private final Integer total_tokens;
    private final String x_billing_type;

    public ChatUsageDetail()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public ChatUsageDetail(Integer p1, Integer p2, com.yunke.live.model.response.ChatOutputTokenDetails p3, Integer p4, String p5)
    {
        this.input_tokens = p1;
        this.output_tokens = p2;
        this.output_tokens_details = p3;
        this.total_tokens = p4;
        this.x_billing_type = p5;
        return;
    }

    public synthetic ChatUsageDetail(Integer p2, Integer p3, com.yunke.live.model.response.ChatOutputTokenDetails p4, Integer p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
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

    public static synthetic com.yunke.live.model.response.ChatUsageDetail copy$default(com.yunke.live.model.response.ChatUsageDetail p0, Integer p1, Integer p2, com.yunke.live.model.response.ChatOutputTokenDetails p3, Integer p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.input_tokens;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.output_tokens;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.output_tokens_details;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.total_tokens;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.x_billing_type;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Integer component1()
    {
        return this.input_tokens;
    }

    public final Integer component2()
    {
        return this.output_tokens;
    }

    public final com.yunke.live.model.response.ChatOutputTokenDetails component3()
    {
        return this.output_tokens_details;
    }

    public final Integer component4()
    {
        return this.total_tokens;
    }

    public final String component5()
    {
        return this.x_billing_type;
    }

    public final com.yunke.live.model.response.ChatUsageDetail copy(Integer p1, Integer p2, com.yunke.live.model.response.ChatOutputTokenDetails p3, Integer p4, String p5)
    {
        return new com.yunke.live.model.response.ChatUsageDetail(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatUsageDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.input_tokens, ((com.yunke.live.model.response.ChatUsageDetail) p5).input_tokens)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.output_tokens, ((com.yunke.live.model.response.ChatUsageDetail) p5).output_tokens)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.output_tokens_details, ((com.yunke.live.model.response.ChatUsageDetail) p5).output_tokens_details)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.total_tokens, ((com.yunke.live.model.response.ChatUsageDetail) p5).total_tokens)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.x_billing_type, ((com.yunke.live.model.response.ChatUsageDetail) p5).x_billing_type)) {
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

    public final Integer getInput_tokens()
    {
        return this.input_tokens;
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

    public final String getX_billing_type()
    {
        return this.x_billing_type;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.input_tokens;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.output_tokens;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.output_tokens_details;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.total_tokens;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.x_billing_type;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.input_tokens;
        Integer v1 = this.output_tokens;
        com.yunke.live.model.response.ChatOutputTokenDetails v2 = this.output_tokens_details;
        Integer v3 = this.total_tokens;
        String v6_3 = this.x_billing_type;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ChatUsageDetail(input_tokens=");
        v4_1.append(v0_0);
        v4_1.append(", output_tokens=");
        v4_1.append(v1);
        v4_1.append(", output_tokens_details=");
        v4_1.append(v2);
        v4_1.append(", total_tokens=");
        v4_1.append(v3);
        v4_1.append(", x_billing_type=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
