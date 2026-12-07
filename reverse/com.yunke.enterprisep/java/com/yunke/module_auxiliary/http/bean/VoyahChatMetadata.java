package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatMetadata implements java.io.Serializable {
    private final String company_code;
    private final String conversation_id;
    private final boolean is_opening;
    private final String leads_id;
    private final String phone;
    private final com.yunke.module_auxiliary.http.bean.VoyahChatRag rag;
    private final String template_id;
    private final String user_id;

    public VoyahChatMetadata(String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, com.yunke.module_auxiliary.http.bean.VoyahChatRag p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "template_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "rag");
        this.user_id = p2;
        this.phone = p3;
        this.leads_id = p4;
        this.conversation_id = p5;
        this.template_id = p6;
        this.company_code = p7;
        this.is_opening = p8;
        this.rag = p9;
        return;
    }

    public synthetic VoyahChatMetadata(String p11, String p12, String p13, String p14, String p15, String p16, boolean p17, com.yunke.module_auxiliary.http.bean.VoyahChatRag p18, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        String v4;
        if ((p19 & 4) == 0) {
            v4 = p13;
        } else {
            v4 = 0;
        }
        this(p11, p12, v4, p14, p15, p16, p17, p18);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatMetadata copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatMetadata p9, String p10, String p11, String p12, String p13, String p14, String p15, boolean p16, com.yunke.module_auxiliary.http.bean.VoyahChatRag p17, int p18, Object p19)
    {
        String v2_1;
        if ((p18 & 1) == 0) {
            v2_1 = p10;
        } else {
            v2_1 = p9.user_id;
        }
        String v3_1;
        if ((p18 & 2) == 0) {
            v3_1 = p11;
        } else {
            v3_1 = p9.phone;
        }
        String v4_1;
        if ((p18 & 4) == 0) {
            v4_1 = p12;
        } else {
            v4_1 = p9.leads_id;
        }
        String v5_1;
        if ((p18 & 8) == 0) {
            v5_1 = p13;
        } else {
            v5_1 = p9.conversation_id;
        }
        String v6_1;
        if ((p18 & 16) == 0) {
            v6_1 = p14;
        } else {
            v6_1 = p9.template_id;
        }
        String v7_1;
        if ((p18 & 32) == 0) {
            v7_1 = p15;
        } else {
            v7_1 = p9.company_code;
        }
        boolean v8_1;
        if ((p18 & 64) == 0) {
            v8_1 = p16;
        } else {
            v8_1 = p9.is_opening;
        }
        com.yunke.module_auxiliary.http.bean.VoyahChatRag v1_2;
        if ((p18 & 128) == 0) {
            v1_2 = p17;
        } else {
            v1_2 = p9.rag;
        }
        return p9.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v1_2);
    }

    public final String component1()
    {
        return this.user_id;
    }

    public final String component2()
    {
        return this.phone;
    }

    public final String component3()
    {
        return this.leads_id;
    }

    public final String component4()
    {
        return this.conversation_id;
    }

    public final String component5()
    {
        return this.template_id;
    }

    public final String component6()
    {
        return this.company_code;
    }

    public final boolean component7()
    {
        return this.is_opening;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatRag component8()
    {
        return this.rag;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatMetadata copy(String p11, String p12, String p13, String p14, String p15, String p16, boolean p17, com.yunke.module_auxiliary.http.bean.VoyahChatRag p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "template_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "rag");
        com.yunke.module_auxiliary.http.bean.VoyahChatMetadata v0_2 = new com.yunke.module_auxiliary.http.bean.VoyahChatMetadata;
        v0_2(p11, p12, p13, p14, p15, p16, p17, p18);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatMetadata)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).user_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).phone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.leads_id, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).leads_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).conversation_id)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.template_id, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).template_id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).company_code)) {
                                        if (this.is_opening == ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).is_opening) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.rag, ((com.yunke.module_auxiliary.http.bean.VoyahChatMetadata) p5).rag)) {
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
            return 1;
        }
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getConversation_id()
    {
        return this.conversation_id;
    }

    public final String getLeads_id()
    {
        return this.leads_id;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatRag getRag()
    {
        return this.rag;
    }

    public final String getTemplate_id()
    {
        return this.template_id;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_12 = androidx.constraintlayout.core.motion.utils.a.d(this.phone, (this.user_id.hashCode() * 31), 31);
        int v1_9 = this.leads_id;
        int v2_0 = 0;
        if (v1_9 != 0) {
            v1_0 = v1_9.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_12 + v1_0) * 31);
        int v1_1 = this.conversation_id;
        if (v1_1 != 0) {
            v2_0 = v1_1.hashCode();
        }
        return (this.rag.hashCode() + ((Boolean.hashCode(this.is_opening) + androidx.constraintlayout.core.motion.utils.a.d(this.company_code, androidx.constraintlayout.core.motion.utils.a.d(this.template_id, ((v0_2 + v2_0) * 31), 31), 31)) * 31));
    }

    public final boolean is_opening()
    {
        return this.is_opening;
    }

    public String toString()
    {
        String v2_1 = this.leads_id;
        String v3 = this.conversation_id;
        String v4 = this.template_id;
        String v5 = this.company_code;
        boolean v6 = this.is_opening;
        com.yunke.module_auxiliary.http.bean.VoyahChatRag v7 = this.rag;
        String v0_1 = androidx.constraintlayout.core.motion.utils.a.u("VoyahChatMetadata(user_id=", this.user_id, ", phone=", this.phone, ", leads_id=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_1, v2_1, ", conversation_id=", v3, ", template_id=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_1, v4, ", company_code=", v5, ", is_opening=");
        v0_1.append(v6);
        v0_1.append(", rag=");
        v0_1.append(v7);
        v0_1.append(")");
        return v0_1.toString();
    }
}
