package com.yunke.live.business.guitask;
public final class TaskExecutor$ExecuteResult {
    public static final com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion Companion;
    public final boolean a;
    public final com.yunke.guitask.service.TaskResult b;
    public final String c;

    static TaskExecutor$ExecuteResult()
    {
        com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion = new com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion(0);
        return;
    }

    public TaskExecutor$ExecuteResult(boolean p1, com.yunke.guitask.service.TaskResult p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic TaskExecutor$ExecuteResult(boolean p2, com.yunke.guitask.service.TaskResult p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public final String a()
    {
        return this.c;
    }

    public final boolean b()
    {
        return this.a;
    }

    public final com.yunke.guitask.service.TaskResult c()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.business.guitask.TaskExecutor$ExecuteResult)) {
                if (this.a == ((com.yunke.live.business.guitask.TaskExecutor$ExecuteResult) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.live.business.guitask.TaskExecutor$ExecuteResult) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.live.business.guitask.TaskExecutor$ExecuteResult) p5).c)) {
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

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (Boolean.hashCode(this.a) * 31);
        int v1_0 = this.b;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        String v3_1 = this.c;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.guitask.service.TaskResult v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ExecuteResult(success=");
        v2_1.append(v0_0);
        v2_1.append(", taskResult=");
        v2_1.append(v1);
        v2_1.append(", errorMessage=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
