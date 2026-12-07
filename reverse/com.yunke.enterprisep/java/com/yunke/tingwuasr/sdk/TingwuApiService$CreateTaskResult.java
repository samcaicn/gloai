package com.yunke.tingwuasr.sdk;
public final class TingwuApiService$CreateTaskResult {
    private final String errorMessage;
    private final String meetingJoinUrl;
    private final boolean success;
    private final String taskId;

    public TingwuApiService$CreateTaskResult(boolean p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "meetingJoinUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "errorMessage");
        this.success = p2;
        this.taskId = p3;
        this.meetingJoinUrl = p4;
        this.errorMessage = p5;
        return;
    }

    public synthetic TingwuApiService$CreateTaskResult(boolean p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult copy$default(com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult p0, boolean p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.success;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.taskId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.meetingJoinUrl;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.errorMessage;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.success;
    }

    public final String component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.meetingJoinUrl;
    }

    public final String component4()
    {
        return this.errorMessage;
    }

    public final com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult copy(boolean p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "meetingJoinUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "errorMessage");
        return new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult)) {
                if (this.success == ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p5).success) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p5).taskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.meetingJoinUrl, ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p5).meetingJoinUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.errorMessage, ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p5).errorMessage)) {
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

    public final String getErrorMessage()
    {
        return this.errorMessage;
    }

    public final String getMeetingJoinUrl()
    {
        return this.meetingJoinUrl;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        return (this.errorMessage.hashCode() + androidx.constraintlayout.core.motion.utils.a.d(this.meetingJoinUrl, androidx.constraintlayout.core.motion.utils.a.d(this.taskId, (Boolean.hashCode(this.success) * 31), 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.success;
        String v1_0 = this.taskId;
        String v2 = this.meetingJoinUrl;
        String v3 = this.errorMessage;
        StringBuilder v4_1 = new StringBuilder("CreateTaskResult(success=");
        v4_1.append(v0_0);
        v4_1.append(", taskId=");
        v4_1.append(v1_0);
        v4_1.append(", meetingJoinUrl=");
        return androidx.work.impl.f.t(v4_1, v2, ", errorMessage=", v3, ")");
    }
}
