package com.yunke.module_auxiliary.http.bean;
public final class CallScriptDone implements java.io.Serializable {
    private final String code;
    private final String degradeReason;
    private final boolean degraded;
    private final Long elapsedMs;
    private final String msg;
    private final String script;

    public CallScriptDone()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public CallScriptDone(String p1, String p2, String p3, boolean p4, String p5, Long p6)
    {
        this.code = p1;
        this.msg = p2;
        this.script = p3;
        this.degraded = p4;
        this.degradeReason = p5;
        this.elapsedMs = p6;
        return;
    }

    public synthetic CallScriptDone(String p6, String p7, String p8, boolean p9, String p10, Long p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        String v13_1;
        if ((p12 & 1) == 0) {
            v13_1 = p6;
        } else {
            v13_1 = 0;
        }
        String v1;
        if ((p12 & 2) == 0) {
            v1 = p7;
        } else {
            v1 = 0;
        }
        String v2;
        if ((p12 & 4) == 0) {
            v2 = p8;
        } else {
            v2 = 0;
        }
        if ((p12 & 8) != 0) {
            p9 = 0;
        }
        String v4;
        if ((p12 & 16) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        Long v12_1;
        if ((p12 & 32) == 0) {
            v12_1 = p11;
        } else {
            v12_1 = 0;
        }
        this(v13_1, v1, v2, p9, v4, v12_1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallScriptDone copy$default(com.yunke.module_auxiliary.http.bean.CallScriptDone p4, String p5, String p6, String p7, boolean p8, String p9, Long p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p5 = p4.code;
        }
        if ((p11 & 2) != 0) {
            p6 = p4.msg;
        }
        if ((p11 & 4) != 0) {
            p7 = p4.script;
        }
        if ((p11 & 8) != 0) {
            p8 = p4.degraded;
        }
        if ((p11 & 16) != 0) {
            p9 = p4.degradeReason;
        }
        if ((p11 & 32) != 0) {
            p10 = p4.elapsedMs;
        }
        return p4.copy(p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.msg;
    }

    public final String component3()
    {
        return this.script;
    }

    public final boolean component4()
    {
        return this.degraded;
    }

    public final String component5()
    {
        return this.degradeReason;
    }

    public final Long component6()
    {
        return this.elapsedMs;
    }

    public final com.yunke.module_auxiliary.http.bean.CallScriptDone copy(String p9, String p10, String p11, boolean p12, String p13, Long p14)
    {
        com.yunke.module_auxiliary.http.bean.CallScriptDone v7 = new com.yunke.module_auxiliary.http.bean.CallScriptDone;
        v7(p9, p10, p11, p12, p13, p14);
        return v7;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.CallScriptDone)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).msg)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.script, ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).script)) {
                            if (this.degraded == ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).degraded) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.degradeReason, ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).degradeReason)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.elapsedMs, ((com.yunke.module_auxiliary.http.bean.CallScriptDone) p5).elapsedMs)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final String getDegradeReason()
    {
        return this.degradeReason;
    }

    public final boolean getDegraded()
    {
        return this.degraded;
    }

    public final Long getElapsedMs()
    {
        return this.elapsedMs;
    }

    public final String getMsg()
    {
        return this.msg;
    }

    public final String getScript()
    {
        return this.script;
    }

    public int hashCode()
    {
        Long v0_8;
        Long v0_0 = this.code;
        int v1 = 0;
        if (v0_0 != null) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        Long v0_9 = (v0_8 * 31);
        int v2_10 = this.msg;
        if (v2_10 != 0) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        Long v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.script;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        Long v0_6;
        int v2_6 = ((Boolean.hashCode(this.degraded) + ((v0_2 + v2_2) * 31)) * 31);
        Long v0_5 = this.degradeReason;
        if (v0_5 != null) {
            v0_6 = v0_5.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_8 = ((v2_6 + v0_6) * 31);
        Long v0_7 = this.elapsedMs;
        if (v0_7 != null) {
            v1 = v0_7.hashCode();
        }
        return (v2_8 + v1);
    }

    public String toString()
    {
        String v2 = this.script;
        boolean v3 = this.degraded;
        String v4 = this.degradeReason;
        Long v5 = this.elapsedMs;
        String v0_1 = androidx.constraintlayout.core.motion.utils.a.u("CallScriptDone(code=", this.code, ", msg=", this.msg, ", script=");
        v0_1.append(v2);
        v0_1.append(", degraded=");
        v0_1.append(v3);
        v0_1.append(", degradeReason=");
        v0_1.append(v4);
        v0_1.append(", elapsedMs=");
        v0_1.append(v5);
        v0_1.append(")");
        return v0_1.toString();
    }
}
