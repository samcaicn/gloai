package com.yunke.helper.script.notification;
public final class WechatSendSmallRoutineNineManager$XcxTaskExecutionResult {
    public static final int $stable;
    private final int failCount;
    private final int remainingCount;
    private final int successCount;

    static WechatSendSmallRoutineNineManager$XcxTaskExecutionResult()
    {
        return;
    }

    public WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(int p1, int p2, int p3)
    {
        this.successCount = p1;
        this.failCount = p2;
        this.remainingCount = p3;
        return;
    }

    public static synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult copy$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.successCount;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.failCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.remainingCount;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.successCount;
    }

    public final int component2()
    {
        return this.failCount;
    }

    public final int component3()
    {
        return this.remainingCount;
    }

    public final com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult copy(int p2, int p3, int p4)
    {
        return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult)) {
                if (this.successCount == ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) p5).successCount) {
                    if (this.failCount == ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) p5).failCount) {
                        if (this.remainingCount == ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) p5).remainingCount) {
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
            return 1;
        }
    }

    public final int getFailCount()
    {
        return this.failCount;
    }

    public final int getRemainingCount()
    {
        return this.remainingCount;
    }

    public final int getSuccessCount()
    {
        return this.successCount;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.successCount) * 31) + Integer.hashCode(this.failCount)) * 31) + Integer.hashCode(this.remainingCount));
    }

    public String toString()
    {
        String v0_0 = this.successCount;
        int v1 = this.failCount;
        int v2 = this.remainingCount;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("XcxTaskExecutionResult(successCount=");
        v3_1.append(v0_0);
        v3_1.append(", failCount=");
        v3_1.append(v1);
        v3_1.append(", remainingCount=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
