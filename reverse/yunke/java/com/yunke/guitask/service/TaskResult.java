package com.yunke.guitask.service;
public final class TaskResult implements android.os.Parcelable {
    public static final com.yunke.guitask.service.TaskResult$a CREATOR;
    private final String errorMessage;
    private final String message;
    private final boolean success;
    private final String taskDescription;
    private final int totalRounds;

    static TaskResult()
    {
        com.yunke.guitask.service.TaskResult.CREATOR = new com.yunke.guitask.service.TaskResult$a(0);
        return;
    }

    public TaskResult(android.os.Parcel p8)
    {
        String v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "parcel");
        if (p8.readByte() == 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        int v2 = v0_3;
        String v0_1 = p8.readString();
        if (v0_1 == null) {
            v0_1 = "";
        }
        this(v2, v0_1, p8.readString(), p8.readInt(), p8.readString());
        return;
    }

    public TaskResult(boolean p2, String p3, String p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskDescription");
        this.success = p2;
        this.taskDescription = p3;
        this.message = p4;
        this.totalRounds = p5;
        this.errorMessage = p6;
        return;
    }

    public static synthetic com.yunke.guitask.service.TaskResult copy$default(com.yunke.guitask.service.TaskResult p0, boolean p1, String p2, String p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.success;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.taskDescription;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.totalRounds;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.errorMessage;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final boolean component1()
    {
        return this.success;
    }

    public final String component2()
    {
        return this.taskDescription;
    }

    public final String component3()
    {
        return this.message;
    }

    public final int component4()
    {
        return this.totalRounds;
    }

    public final String component5()
    {
        return this.errorMessage;
    }

    public final com.yunke.guitask.service.TaskResult copy(boolean p7, String p8, String p9, int p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskDescription");
        return new com.yunke.guitask.service.TaskResult(p7, p8, p9, p10, p11);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.service.TaskResult)) {
                if (this.success == ((com.yunke.guitask.service.TaskResult) p5).success) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskDescription, ((com.yunke.guitask.service.TaskResult) p5).taskDescription)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.guitask.service.TaskResult) p5).message)) {
                            if (this.totalRounds == ((com.yunke.guitask.service.TaskResult) p5).totalRounds) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.errorMessage, ((com.yunke.guitask.service.TaskResult) p5).errorMessage)) {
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
            return 1;
        }
    }

    public final String getErrorMessage()
    {
        return this.errorMessage;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public final String getTaskDescription()
    {
        return this.taskDescription;
    }

    public final int getTotalRounds()
    {
        return this.totalRounds;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_9 = (((Boolean.hashCode(this.success) * 31) + this.taskDescription.hashCode()) * 31);
        int v1_5 = this.message;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_5 = ((((v0_9 + v1_0) * 31) + Integer.hashCode(this.totalRounds)) * 31);
        String v3_1 = this.errorMessage;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_5 + v2);
    }

    public String toString()
    {
        String v0_0 = this.success;
        String v1 = this.taskDescription;
        String v2 = this.message;
        int v3 = this.totalRounds;
        String v6_3 = this.errorMessage;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TaskResult(success=");
        v4_1.append(v0_0);
        v4_1.append(", taskDescription=");
        v4_1.append(v1);
        v4_1.append(", message=");
        v4_1.append(v2);
        v4_1.append(", totalRounds=");
        v4_1.append(v3);
        v4_1.append(", errorMessage=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parcel");
        p1.writeByte(this.success);
        p1.writeString(this.taskDescription);
        p1.writeString(this.message);
        p1.writeInt(this.totalRounds);
        p1.writeString(this.errorMessage);
        return;
    }
}
