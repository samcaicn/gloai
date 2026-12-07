package com.yunke.lib_call.postcall.retry;
public final class DialogueRetryPayload extends uk1 {
    private final String actionId;
    private final long callDurationMs;
    private final int direction;
    private final String historyTextJson;
    private final String recordUrl;
    private final com.yunke.lib_call.postcall.ReportStep step;

    public DialogueRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, long p4, String p6, int p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        this.step = p1;
        this.actionId = p2;
        this.recordUrl = p3;
        this.callDurationMs = p4;
        this.historyTextJson = p6;
        this.direction = p7;
        return;
    }

    public synthetic DialogueRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, long p4, String p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p1 = com.yunke.lib_call.postcall.ReportStep.DIALOGUE;
        }
        if ((p8 & 32) != 0) {
            p7 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        }
        this(p1, p2, p3, p4, p6, p7);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.DialogueRetryPayload copy$default(com.yunke.lib_call.postcall.retry.DialogueRetryPayload p0, com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, long p4, String p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.step;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.actionId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.recordUrl;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.callDurationMs;
        }
        if ((p8 & 16) != 0) {
            p6 = p0.historyTextJson;
        }
        if ((p8 & 32) != 0) {
            p7 = p0.direction;
        }
        return p0.copy(p1, p2, p3, p4, p6, p7);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final String component2()
    {
        return this.actionId;
    }

    public final String component3()
    {
        return this.recordUrl;
    }

    public final long component4()
    {
        return this.callDurationMs;
    }

    public final String component5()
    {
        return this.historyTextJson;
    }

    public final int component6()
    {
        return this.direction;
    }

    public final com.yunke.lib_call.postcall.retry.DialogueRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, long p4, String p6, int p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        return new com.yunke.lib_call.postcall.retry.DialogueRetryPayload(p1, p2, p3, p4, p6, p7);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.retry.DialogueRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).actionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordUrl, ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).recordUrl)) {
                            if (this.callDurationMs == ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).callDurationMs) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.historyTextJson, ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).historyTextJson)) {
                                    if (this.direction == ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) p8).direction) {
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

    public final String getActionId()
    {
        return this.actionId;
    }

    public final long getCallDurationMs()
    {
        return this.callDurationMs;
    }

    public final int getDirection()
    {
        return this.direction;
    }

    public final String getHistoryTextJson()
    {
        return this.historyTextJson;
    }

    public final String getRecordUrl()
    {
        return this.recordUrl;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.direction) + ax3.b(ee.b(ax3.b(ax3.b((this.step.hashCode() * 31), 31, this.actionId), 31, this.recordUrl), 31, this.callDurationMs), 31, this.historyTextJson));
    }

    public String toString()
    {
        String v0_0 = this.step;
        String v1 = this.actionId;
        String v2 = this.recordUrl;
        long v3 = this.callDurationMs;
        String v5 = this.historyTextJson;
        String v8_3 = this.direction;
        StringBuilder v6_1 = new StringBuilder("DialogueRetryPayload(step=");
        v6_1.append(v0_0);
        v6_1.append(", actionId=");
        v6_1.append(v1);
        v6_1.append(", recordUrl=");
        v6_1.append(v2);
        v6_1.append(", callDurationMs=");
        v6_1.append(v3);
        v6_1.append(", historyTextJson=");
        v6_1.append(v5);
        v6_1.append(", direction=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
