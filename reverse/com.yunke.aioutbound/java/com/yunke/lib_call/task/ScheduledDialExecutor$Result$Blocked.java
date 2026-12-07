package com.yunke.lib_call.task;
public final class ScheduledDialExecutor$Result$Blocked extends hx3 {
    public final gx3 a;
    public final String b;
    public final String c;
    public final com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy d;

    public ScheduledDialExecutor$Result$Blocked(gx3 p1, String p2, String p3, com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p4)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic ScheduledDialExecutor$Result$Blocked(gx3 p2, String p3, String p4, com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked)) {
                if (this.a == ((com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked) p5).d)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v2_3;
        int v0_7 = (this.a.hashCode() * 31);
        int v1 = 0;
        int v2_2 = this.b;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_1;
        int v0_2 = ((v0_7 + v2_3) * 31);
        int v2_0 = this.c;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_4 = ((v0_2 + v2_1) * 31);
        com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy v3_1 = this.d;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Blocked(reason=");
        v0_1.append(this.a);
        v0_1.append(", userMsg=");
        v0_1.append(this.b);
        v0_1.append(", title=");
        v0_1.append(this.c);
        v0_1.append(", bleUnhealthy=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
