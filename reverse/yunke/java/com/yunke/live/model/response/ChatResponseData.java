package com.yunke.live.model.response;
public final class ChatResponseData {
    private final Boolean background;
    private final Long completed_at;
    private final Long created_at;
    private final Double frequency_penalty;
    private final String id;
    private final String instructions;
    private final String model;
    private final String objectType;
    private final java.util.List output;
    private final Boolean parallel_tool_calls;
    private final Double presence_penalty;
    private final String service_tier;
    private final String status;
    private final Boolean store;
    private final Double temperature;
    private final String tool_choice;
    private final Integer top_logprobs;
    private final Double top_p;
    private final com.yunke.live.model.response.ChatUsage usage;

    public ChatResponseData()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, 0);
        return;
    }

    public ChatResponseData(Boolean p1, Long p2, Long p3, Double p4, String p5, String p6, String p7, String p8, java.util.List p9, Boolean p10, Double p11, String p12, String p13, Boolean p14, Double p15, String p16, Integer p17, Double p18, com.yunke.live.model.response.ChatUsage p19)
    {
        this.background = p1;
        this.completed_at = p2;
        this.created_at = p3;
        this.frequency_penalty = p4;
        this.id = p5;
        this.instructions = p6;
        this.model = p7;
        this.objectType = p8;
        this.output = p9;
        this.parallel_tool_calls = p10;
        this.presence_penalty = p11;
        this.service_tier = p12;
        this.status = p13;
        this.store = p14;
        this.temperature = p15;
        this.tool_choice = p16;
        this.top_logprobs = p17;
        this.top_p = p18;
        this.usage = p19;
        return;
    }

    public synthetic ChatResponseData(Boolean p21, Long p22, Long p23, Double p24, String p25, String p26, String p27, String p28, java.util.List p29, Boolean p30, Double p31, String p32, String p33, Boolean p34, Double p35, String p36, Integer p37, Double p38, com.yunke.live.model.response.ChatUsage p39, int p40, kotlin.jvm.internal.DefaultConstructorMarker p41)
    {
        Boolean v1_1;
        if ((p40 & 1) == 0) {
            v1_1 = p21;
        } else {
            v1_1 = 0;
        }
        Long v3_1;
        if ((p40 & 2) == 0) {
            v3_1 = p22;
        } else {
            v3_1 = 0;
        }
        Long v4_0;
        if ((p40 & 4) == 0) {
            v4_0 = p23;
        } else {
            v4_0 = 0;
        }
        Double v5_1;
        if ((p40 & 8) == 0) {
            v5_1 = p24;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p40 & 16) == 0) {
            v6_1 = p25;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p40 & 32) == 0) {
            v7_1 = p26;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p40 & 64) == 0) {
            v8_1 = p27;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p40 & 128) == 0) {
            v9_1 = p28;
        } else {
            v9_1 = 0;
        }
        java.util.List v10_1;
        if ((p40 & 256) == 0) {
            v10_1 = p29;
        } else {
            v10_1 = 0;
        }
        Boolean v11_1;
        if ((p40 & 512) == 0) {
            v11_1 = p30;
        } else {
            v11_1 = 0;
        }
        Double v12_1;
        if ((p40 & 1024) == 0) {
            v12_1 = p31;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p40 & 2048) == 0) {
            v13_1 = p32;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p40 & 4096) == 0) {
            v14_1 = p33;
        } else {
            v14_1 = 0;
        }
        Boolean v15_1;
        if ((p40 & 8192) == 0) {
            v15_1 = p34;
        } else {
            v15_1 = 0;
        }
        Double v2_1;
        if ((p40 & 16384) == 0) {
            v2_1 = p35;
        } else {
            v2_1 = 0;
        }
        String v16_2;
        if ((p40 & 32768) == 0) {
            v16_2 = p36;
        } else {
            v16_2 = 0;
        }
        Integer v17_2;
        if ((p40 & 65536) == 0) {
            v17_2 = p37;
        } else {
            v17_2 = 0;
        }
        Double v18_2;
        if ((p40 & 131072) == 0) {
            v18_2 = p38;
        } else {
            v18_2 = 0;
        }
        com.yunke.live.model.response.ChatUsage v40_1;
        if ((p40 & 262144) == 0) {
            v40_1 = p39;
        } else {
            v40_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v18_2, v40_1);
        return;
    }

    public static synthetic com.yunke.live.model.response.ChatResponseData copy$default(com.yunke.live.model.response.ChatResponseData p17, Boolean p18, Long p19, Long p20, Double p21, String p22, String p23, String p24, String p25, java.util.List p26, Boolean p27, Double p28, String p29, String p30, Boolean p31, Double p32, String p33, Integer p34, Double p35, com.yunke.live.model.response.ChatUsage p36, int p37, Object p38)
    {
        Double v2_1;
        if ((p37 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.background;
        }
        Long v3_1;
        if ((p37 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.completed_at;
        }
        Long v4_1;
        if ((p37 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.created_at;
        }
        Double v5_1;
        if ((p37 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.frequency_penalty;
        }
        String v6_1;
        if ((p37 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.id;
        }
        String v7_1;
        if ((p37 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.instructions;
        }
        String v8_1;
        if ((p37 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.model;
        }
        String v9_1;
        if ((p37 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.objectType;
        }
        java.util.List v10_1;
        if ((p37 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.output;
        }
        Boolean v11_1;
        if ((p37 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.parallel_tool_calls;
        }
        Double v12_1;
        if ((p37 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.presence_penalty;
        }
        String v13_1;
        if ((p37 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.service_tier;
        }
        String v14_1;
        if ((p37 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.status;
        }
        Boolean v15_1;
        if ((p37 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.store;
        }
        Double v2_3;
        if ((p37 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.temperature;
        }
        com.yunke.live.model.response.ChatUsage v1_1;
        if ((p37 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.tool_choice;
        }
        com.yunke.live.model.response.ChatUsage v1_2;
        if ((p37 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.top_logprobs;
        }
        com.yunke.live.model.response.ChatUsage v1_3;
        if ((p37 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.top_p;
        }
        Double v37_1;
        com.yunke.live.model.response.ChatUsage v36_1;
        if ((p37 & 262144) == 0) {
            v37_1 = p36;
            v36_1 = v1_3;
        } else {
            v36_1 = v1_3;
            v37_1 = p17.usage;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v36_1, v37_1);
    }

    public final Boolean component1()
    {
        return this.background;
    }

    public final Boolean component10()
    {
        return this.parallel_tool_calls;
    }

    public final Double component11()
    {
        return this.presence_penalty;
    }

    public final String component12()
    {
        return this.service_tier;
    }

    public final String component13()
    {
        return this.status;
    }

    public final Boolean component14()
    {
        return this.store;
    }

    public final Double component15()
    {
        return this.temperature;
    }

    public final String component16()
    {
        return this.tool_choice;
    }

    public final Integer component17()
    {
        return this.top_logprobs;
    }

    public final Double component18()
    {
        return this.top_p;
    }

    public final com.yunke.live.model.response.ChatUsage component19()
    {
        return this.usage;
    }

    public final Long component2()
    {
        return this.completed_at;
    }

    public final Long component3()
    {
        return this.created_at;
    }

    public final Double component4()
    {
        return this.frequency_penalty;
    }

    public final String component5()
    {
        return this.id;
    }

    public final String component6()
    {
        return this.instructions;
    }

    public final String component7()
    {
        return this.model;
    }

    public final String component8()
    {
        return this.objectType;
    }

    public final java.util.List component9()
    {
        return this.output;
    }

    public final com.yunke.live.model.response.ChatResponseData copy(Boolean p21, Long p22, Long p23, Double p24, String p25, String p26, String p27, String p28, java.util.List p29, Boolean p30, Double p31, String p32, String p33, Boolean p34, Double p35, String p36, Integer p37, Double p38, com.yunke.live.model.response.ChatUsage p39)
    {
        return new com.yunke.live.model.response.ChatResponseData(p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatResponseData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.background, ((com.yunke.live.model.response.ChatResponseData) p5).background)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.completed_at, ((com.yunke.live.model.response.ChatResponseData) p5).completed_at)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.live.model.response.ChatResponseData) p5).created_at)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.frequency_penalty, ((com.yunke.live.model.response.ChatResponseData) p5).frequency_penalty)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.live.model.response.ChatResponseData) p5).id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.instructions, ((com.yunke.live.model.response.ChatResponseData) p5).instructions)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.live.model.response.ChatResponseData) p5).model)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.objectType, ((com.yunke.live.model.response.ChatResponseData) p5).objectType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.output, ((com.yunke.live.model.response.ChatResponseData) p5).output)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.parallel_tool_calls, ((com.yunke.live.model.response.ChatResponseData) p5).parallel_tool_calls)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.presence_penalty, ((com.yunke.live.model.response.ChatResponseData) p5).presence_penalty)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.service_tier, ((com.yunke.live.model.response.ChatResponseData) p5).service_tier)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.live.model.response.ChatResponseData) p5).status)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.store, ((com.yunke.live.model.response.ChatResponseData) p5).store)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.temperature, ((com.yunke.live.model.response.ChatResponseData) p5).temperature)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.tool_choice, ((com.yunke.live.model.response.ChatResponseData) p5).tool_choice)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.top_logprobs, ((com.yunke.live.model.response.ChatResponseData) p5).top_logprobs)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.top_p, ((com.yunke.live.model.response.ChatResponseData) p5).top_p)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.usage, ((com.yunke.live.model.response.ChatResponseData) p5).usage)) {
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

    public final Boolean getBackground()
    {
        return this.background;
    }

    public final Long getCompleted_at()
    {
        return this.completed_at;
    }

    public final Long getCreated_at()
    {
        return this.created_at;
    }

    public final Double getFrequency_penalty()
    {
        return this.frequency_penalty;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getInstructions()
    {
        return this.instructions;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getObjectType()
    {
        return this.objectType;
    }

    public final java.util.List getOutput()
    {
        return this.output;
    }

    public final Boolean getParallel_tool_calls()
    {
        return this.parallel_tool_calls;
    }

    public final Double getPresence_penalty()
    {
        return this.presence_penalty;
    }

    public final String getService_tier()
    {
        return this.service_tier;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final Boolean getStore()
    {
        return this.store;
    }

    public final Double getTemperature()
    {
        return this.temperature;
    }

    public final String getTool_choice()
    {
        return this.tool_choice;
    }

    public final Integer getTop_logprobs()
    {
        return this.top_logprobs;
    }

    public final Double getTop_p()
    {
        return this.top_p;
    }

    public final com.yunke.live.model.response.ChatUsage getUsage()
    {
        return this.usage;
    }

    public int hashCode()
    {
        int v0_18;
        int v0_0 = this.background;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_18 = v0_0.hashCode();
        } else {
            v0_18 = 0;
        }
        int v2_0;
        int v0_25 = (v0_18 * 31);
        int v2_24 = this.completed_at;
        if (v2_24 != 0) {
            v2_0 = v2_24.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_25 + v2_0) * 31);
        int v2_8 = this.created_at;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_13 = ((v0_10 + v2_9) * 31);
        int v2_10 = this.frequency_penalty;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_13;
        int v0_15 = ((v0_13 + v2_11) * 31);
        int v2_12 = this.id;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_17 = ((v0_15 + v2_13) * 31);
        int v2_14 = this.instructions;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_17;
        int v0_20 = ((v0_17 + v2_15) * 31);
        int v2_16 = this.model;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_19;
        int v0_22 = ((v0_20 + v2_17) * 31);
        int v2_18 = this.objectType;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_24 = ((v0_22 + v2_19) * 31);
        int v2_20 = this.output;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v2_23;
        int v0_27 = ((v0_24 + v2_21) * 31);
        int v2_22 = this.parallel_tool_calls;
        if (v2_22 != 0) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_26;
        int v0_29 = ((v0_27 + v2_23) * 31);
        int v2_25 = this.presence_penalty;
        if (v2_25 != 0) {
            v2_26 = v2_25.hashCode();
        } else {
            v2_26 = 0;
        }
        int v2_28;
        int v0_31 = ((v0_29 + v2_26) * 31);
        int v2_27 = this.service_tier;
        if (v2_27 != 0) {
            v2_28 = v2_27.hashCode();
        } else {
            v2_28 = 0;
        }
        int v2_30;
        int v0_33 = ((v0_31 + v2_28) * 31);
        int v2_29 = this.status;
        if (v2_29 != 0) {
            v2_30 = v2_29.hashCode();
        } else {
            v2_30 = 0;
        }
        int v2_32;
        int v0_35 = ((v0_33 + v2_30) * 31);
        int v2_31 = this.store;
        if (v2_31 != 0) {
            v2_32 = v2_31.hashCode();
        } else {
            v2_32 = 0;
        }
        int v2_1;
        int v0_37 = ((v0_35 + v2_32) * 31);
        int v2_33 = this.temperature;
        if (v2_33 != 0) {
            v2_1 = v2_33.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_37 + v2_1) * 31);
        int v2_2 = this.tool_choice;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_4 = ((v0_2 + v2_3) * 31);
        int v2_4 = this.top_logprobs;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_6 = ((v0_4 + v2_5) * 31);
        int v2_6 = this.top_p;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_9 = ((v0_6 + v2_7) * 31);
        com.yunke.live.model.response.ChatUsage v3_1 = this.usage;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_9 + v1);
    }

    public String toString()
    {
        String v1_0 = this.background;
        Long v2 = this.completed_at;
        Long v3 = this.created_at;
        Double v4 = this.frequency_penalty;
        String v5 = this.id;
        String v6 = this.instructions;
        String v7 = this.model;
        String v8 = this.objectType;
        java.util.List v9 = this.output;
        Boolean v10 = this.parallel_tool_calls;
        Double v11 = this.presence_penalty;
        String v12 = this.service_tier;
        String v13 = this.status;
        Boolean v14 = this.store;
        Double v16 = this.temperature;
        String v17 = this.tool_choice;
        Integer v18 = this.top_logprobs;
        String v15_3 = this.top_p;
        com.yunke.live.model.response.ChatUsage v20_1 = this.usage;
        String v0_3 = new StringBuilder();
        Double v19 = v15_3;
        v0_3.append("ChatResponseData(background=");
        v0_3.append(v1_0);
        v0_3.append(", completed_at=");
        v0_3.append(v2);
        v0_3.append(", created_at=");
        v0_3.append(v3);
        v0_3.append(", frequency_penalty=");
        v0_3.append(v4);
        v0_3.append(", id=");
        v0_3.append(v5);
        v0_3.append(", instructions=");
        v0_3.append(v6);
        v0_3.append(", model=");
        v0_3.append(v7);
        v0_3.append(", objectType=");
        v0_3.append(v8);
        v0_3.append(", output=");
        v0_3.append(v9);
        v0_3.append(", parallel_tool_calls=");
        v0_3.append(v10);
        v0_3.append(", presence_penalty=");
        v0_3.append(v11);
        v0_3.append(", service_tier=");
        v0_3.append(v12);
        v0_3.append(", status=");
        v0_3.append(v13);
        v0_3.append(", store=");
        v0_3.append(v14);
        v0_3.append(", temperature=");
        v0_3.append(v16);
        v0_3.append(", tool_choice=");
        v0_3.append(v17);
        v0_3.append(", top_logprobs=");
        v0_3.append(v18);
        v0_3.append(", top_p=");
        v0_3.append(v19);
        v0_3.append(", usage=");
        v0_3.append(v20_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
