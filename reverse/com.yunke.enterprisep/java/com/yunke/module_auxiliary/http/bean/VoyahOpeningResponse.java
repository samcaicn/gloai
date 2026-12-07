package com.yunke.module_auxiliary.http.bean;
public final class VoyahOpeningResponse implements java.io.Serializable {
    private final String code;
    private final String message;
    private final java.util.List messages;
    private final String opening_scenario;
    private final String opening_script;
    private final String scenario_prompt;
    private final Boolean success;

    public VoyahOpeningResponse()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public VoyahOpeningResponse(java.util.List p1, String p2, String p3, String p4, Boolean p5, String p6, String p7)
    {
        this.messages = p1;
        this.opening_scenario = p2;
        this.opening_script = p3;
        this.scenario_prompt = p4;
        this.success = p5;
        this.code = p6;
        this.message = p7;
        return;
    }

    public synthetic VoyahOpeningResponse(java.util.List p7, String p8, String p9, String p10, Boolean p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        java.util.List v15_1;
        if ((p14 & 1) == 0) {
            v15_1 = p7;
        } else {
            v15_1 = 0;
        }
        String v1;
        if ((p14 & 2) == 0) {
            v1 = p8;
        } else {
            v1 = 0;
        }
        String v2;
        if ((p14 & 4) == 0) {
            v2 = p9;
        } else {
            v2 = 0;
        }
        String v3;
        if ((p14 & 8) == 0) {
            v3 = p10;
        } else {
            v3 = 0;
        }
        Boolean v4;
        if ((p14 & 16) == 0) {
            v4 = p11;
        } else {
            v4 = 0;
        }
        String v5;
        if ((p14 & 32) == 0) {
            v5 = p12;
        } else {
            v5 = 0;
        }
        String v14_1;
        if ((p14 & 64) == 0) {
            v14_1 = p13;
        } else {
            v14_1 = 0;
        }
        this(v15_1, v1, v2, v3, v4, v5, v14_1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse copy$default(com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p5, java.util.List p6, String p7, String p8, String p9, Boolean p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p6 = p5.messages;
        }
        if ((p13 & 2) != 0) {
            p7 = p5.opening_scenario;
        }
        if ((p13 & 4) != 0) {
            p8 = p5.opening_script;
        }
        if ((p13 & 8) != 0) {
            p9 = p5.scenario_prompt;
        }
        if ((p13 & 16) != 0) {
            p10 = p5.success;
        }
        if ((p13 & 32) != 0) {
            p11 = p5.code;
        }
        if ((p13 & 64) != 0) {
            p12 = p5.message;
        }
        return p5.copy(p6, p7, p8, p9, p10, p11, p12);
    }

    public final java.util.List component1()
    {
        return this.messages;
    }

    public final String component2()
    {
        return this.opening_scenario;
    }

    public final String component3()
    {
        return this.opening_script;
    }

    public final String component4()
    {
        return this.scenario_prompt;
    }

    public final Boolean component5()
    {
        return this.success;
    }

    public final String component6()
    {
        return this.code;
    }

    public final String component7()
    {
        return this.message;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse copy(java.util.List p10, String p11, String p12, String p13, Boolean p14, String p15, String p16)
    {
        com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse v8 = new com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse;
        v8(p10, p11, p12, p13, p14, p15, p16);
        return v8;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).messages)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.opening_scenario, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).opening_scenario)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.opening_script, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).opening_script)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scenario_prompt, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).scenario_prompt)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.success, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).success)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).code)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) p5).message)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final String getOpening_scenario()
    {
        return this.opening_scenario;
    }

    public final String getOpening_script()
    {
        return this.opening_script;
    }

    public final String getScenario_prompt()
    {
        return this.scenario_prompt;
    }

    public final Boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.messages;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        String v2_0;
        int v0_13 = (v0_9 * 31);
        String v2_10 = this.opening_scenario;
        if (v2_10 != null) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        String v2_1 = this.opening_script;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.scenario_prompt;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        String v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.success;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        String v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v2_7 = this.code;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v2_9 = this.message;
        if (v2_9 != null) {
            v1 = v2_9.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v0_0 = this.messages;
        String v1_0 = this.opening_scenario;
        String v2 = this.opening_script;
        String v3 = this.scenario_prompt;
        Boolean v4 = this.success;
        String v5 = this.code;
        String v6 = this.message;
        StringBuilder v7_1 = new StringBuilder("VoyahOpeningResponse(messages=");
        v7_1.append(v0_0);
        v7_1.append(", opening_scenario=");
        v7_1.append(v1_0);
        v7_1.append(", opening_script=");
        androidx.constraintlayout.core.motion.utils.a.z(v7_1, v2, ", scenario_prompt=", v3, ", success=");
        v7_1.append(v4);
        v7_1.append(", code=");
        v7_1.append(v5);
        v7_1.append(", message=");
        return g.q(v7_1, v6, ")");
    }
}
