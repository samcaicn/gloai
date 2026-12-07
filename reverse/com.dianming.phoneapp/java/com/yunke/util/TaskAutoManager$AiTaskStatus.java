package com.yunke.util;
public final class TaskAutoManager$AiTaskStatus {
    private final int a;
    private final int b;

    public TaskAutoManager$AiTaskStatus(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic com.yunke.util.TaskAutoManager$AiTaskStatus d(com.yunke.util.TaskAutoManager$AiTaskStatus p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final int a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final com.yunke.util.TaskAutoManager$AiTaskStatus c(int p2, int p3)
    {
        return new com.yunke.util.TaskAutoManager$AiTaskStatus(p2, p3);
    }

    public final int e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.util.TaskAutoManager$AiTaskStatus)) {
                if (this.a == ((com.yunke.util.TaskAutoManager$AiTaskStatus) p5).a) {
                    if (this.b == ((com.yunke.util.TaskAutoManager$AiTaskStatus) p5).b) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b));
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AiTaskStatus(aiSnsAnalysis=");
        v0_1.append(this.a);
        v0_1.append(", aiSns=");
        v0_1.append(this.b);
        v0_1.append(41);
        return v0_1.toString();
    }
}
