package com.yunke.util;
public final class TaskCompleteFailRecord$FailModel {
    private final String instance;
    private final String key;
    private final String platform;
    private final long time;

    public TaskCompleteFailRecord$FailModel(String p2, String p3, String p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "instance");
        this.key = p2;
        this.platform = p3;
        this.instance = p4;
        this.time = p5;
        return;
    }

    public static synthetic com.yunke.util.TaskCompleteFailRecord$FailModel copy$default(com.yunke.util.TaskCompleteFailRecord$FailModel p0, String p1, String p2, String p3, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.platform;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.instance;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.time;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.platform;
    }

    public final String component3()
    {
        return this.instance;
    }

    public final long component4()
    {
        return this.time;
    }

    public final com.yunke.util.TaskCompleteFailRecord$FailModel copy(String p8, String p9, String p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "instance");
        return new com.yunke.util.TaskCompleteFailRecord$FailModel(p8, p9, p10, p11);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.util.TaskCompleteFailRecord$FailModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.util.TaskCompleteFailRecord$FailModel) p8).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.util.TaskCompleteFailRecord$FailModel) p8).platform)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.instance, ((com.yunke.util.TaskCompleteFailRecord$FailModel) p8).instance)) {
                            if (this.time == ((com.yunke.util.TaskCompleteFailRecord$FailModel) p8).time) {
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

    public final String getInstance()
    {
        return this.instance;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final long getTime()
    {
        return this.time;
    }

    public int hashCode()
    {
        return ((((((this.key.hashCode() * 31) + this.platform.hashCode()) * 31) + this.instance.hashCode()) * 31) + Long.hashCode(this.time));
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("FailModel(key=");
        v0_1.append(this.key);
        v0_1.append(", platform=");
        v0_1.append(this.platform);
        v0_1.append(", instance=");
        v0_1.append(this.instance);
        v0_1.append(", time=");
        v0_1.append(this.time);
        v0_1.append(41);
        return v0_1.toString();
    }
}
