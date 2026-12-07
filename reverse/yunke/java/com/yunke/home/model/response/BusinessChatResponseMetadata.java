package com.yunke.home.model.response;
public final class BusinessChatResponseMetadata {
    private final String agent_id;
    private final String business_id;
    private final String charged_sub_account_id;
    private final String comment;
    private final String company_code;
    private final String conversation_id;
    private final Integer max_length;
    private final Boolean plain_text_only;
    private final Object sources;
    private final String sub_account_id;
    private final String template_id;
    private final String user_id;
    private final String user_name;

    public BusinessChatResponseMetadata()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public BusinessChatResponseMetadata(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Object p10, Integer p11, String p12, Boolean p13)
    {
        this.company_code = p1;
        this.user_id = p2;
        this.user_name = p3;
        this.conversation_id = p4;
        this.agent_id = p5;
        this.business_id = p6;
        this.sub_account_id = p7;
        this.charged_sub_account_id = p8;
        this.comment = p9;
        this.sources = p10;
        this.max_length = p11;
        this.template_id = p12;
        this.plain_text_only = p13;
        return;
    }

    public synthetic BusinessChatResponseMetadata(String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, Object p23, Integer p24, String p25, Boolean p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        if ((p27 & 1) != 0) {
            p14 = 0;
        }
        String v1_2;
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = 0;
        }
        String v3_0;
        if ((p27 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 0;
        }
        String v4_1;
        if ((p27 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = 0;
        }
        String v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = 0;
        }
        Object v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p27 & 2048) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = 0;
        }
        Boolean v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = 0;
        }
        this(p14, v1_2, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
        return;
    }

    public static synthetic com.yunke.home.model.response.BusinessChatResponseMetadata copy$default(com.yunke.home.model.response.BusinessChatResponseMetadata p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, Object p22, Integer p23, String p24, Boolean p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.company_code;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.user_id;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.user_name;
        }
        String v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.conversation_id;
        }
        String v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.agent_id;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.business_id;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.sub_account_id;
        }
        String v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.charged_sub_account_id;
        }
        String v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.comment;
        }
        Object v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.sources;
        }
        Integer v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.max_length;
        }
        String v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.template_id;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.plain_text_only;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final Object component10()
    {
        return this.sources;
    }

    public final Integer component11()
    {
        return this.max_length;
    }

    public final String component12()
    {
        return this.template_id;
    }

    public final Boolean component13()
    {
        return this.plain_text_only;
    }

    public final String component2()
    {
        return this.user_id;
    }

    public final String component3()
    {
        return this.user_name;
    }

    public final String component4()
    {
        return this.conversation_id;
    }

    public final String component5()
    {
        return this.agent_id;
    }

    public final String component6()
    {
        return this.business_id;
    }

    public final String component7()
    {
        return this.sub_account_id;
    }

    public final String component8()
    {
        return this.charged_sub_account_id;
    }

    public final String component9()
    {
        return this.comment;
    }

    public final com.yunke.home.model.response.BusinessChatResponseMetadata copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Object p10, Integer p11, String p12, Boolean p13)
    {
        return new com.yunke.home.model.response.BusinessChatResponseMetadata(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.BusinessChatResponseMetadata)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).company_code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).user_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_name, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).user_name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).conversation_id)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.agent_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).agent_id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).business_id)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sub_account_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).sub_account_id)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.charged_sub_account_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).charged_sub_account_id)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).comment)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sources, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).sources)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.max_length, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).max_length)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.template_id, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).template_id)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.plain_text_only, ((com.yunke.home.model.response.BusinessChatResponseMetadata) p5).plain_text_only)) {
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
            return 1;
        }
    }

    public final String getAgent_id()
    {
        return this.agent_id;
    }

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final String getCharged_sub_account_id()
    {
        return this.charged_sub_account_id;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getConversation_id()
    {
        return this.conversation_id;
    }

    public final Integer getMax_length()
    {
        return this.max_length;
    }

    public final Boolean getPlain_text_only()
    {
        return this.plain_text_only;
    }

    public final Object getSources()
    {
        return this.sources;
    }

    public final String getSub_account_id()
    {
        return this.sub_account_id;
    }

    public final String getTemplate_id()
    {
        return this.template_id;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public final String getUser_name()
    {
        return this.user_name;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.company_code;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.user_id;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.user_name;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.conversation_id;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.agent_id;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.business_id;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.sub_account_id;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.charged_sub_account_id;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.comment;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.sources;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_18 = this.max_length;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_22 = ((v0_20 + v2_19) * 31);
        int v2_20 = this.template_id;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v0_24 = ((v0_22 + v2_21) * 31);
        Boolean v3_1 = this.plain_text_only;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_24 + v1);
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        String v1 = this.user_id;
        String v2 = this.user_name;
        String v3 = this.conversation_id;
        String v4 = this.agent_id;
        String v5 = this.business_id;
        String v6 = this.sub_account_id;
        String v7 = this.charged_sub_account_id;
        String v8 = this.comment;
        Object v9 = this.sources;
        Integer v10 = this.max_length;
        String v11 = this.template_id;
        String v14_1 = this.plain_text_only;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("BusinessChatResponseMetadata(company_code=");
        v12_1.append(v0_0);
        v12_1.append(", user_id=");
        v12_1.append(v1);
        v12_1.append(", user_name=");
        v12_1.append(v2);
        v12_1.append(", conversation_id=");
        v12_1.append(v3);
        v12_1.append(", agent_id=");
        v12_1.append(v4);
        v12_1.append(", business_id=");
        v12_1.append(v5);
        v12_1.append(", sub_account_id=");
        v12_1.append(v6);
        v12_1.append(", charged_sub_account_id=");
        v12_1.append(v7);
        v12_1.append(", comment=");
        v12_1.append(v8);
        v12_1.append(", sources=");
        v12_1.append(v9);
        v12_1.append(", max_length=");
        v12_1.append(v10);
        v12_1.append(", template_id=");
        v12_1.append(v11);
        v12_1.append(", plain_text_only=");
        v12_1.append(v14_1);
        v12_1.append(")");
        return v12_1.toString();
    }
}
