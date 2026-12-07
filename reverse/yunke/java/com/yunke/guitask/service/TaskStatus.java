package com.yunke.guitask.service;
public final class TaskStatus implements android.os.Parcelable {
    public static final com.yunke.guitask.service.TaskStatus$a CREATOR;
    private final int currentRound;
    private final int maxRounds;
    private final String message;
    private final boolean showFloatingWindow;
    private final String status;
    private final String taskDescription;

    static TaskStatus()
    {
        com.yunke.guitask.service.TaskStatus.CREATOR = new com.yunke.guitask.service.TaskStatus$a(0);
        return;
    }

    public TaskStatus(android.os.Parcel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        int v0_4 = p9.readString();
        if (v0_4 == 0) {
            v0_4 = "IDLE";
        }
        String v2 = v0_4;
        int v3 = p9.readInt();
        int v4 = p9.readInt();
        int v0_1 = p9.readString();
        if (v0_1 == 0) {
            v0_1 = "";
        }
        int v0_3;
        if (p9.readByte() == 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        this(v2, v3, v4, v0_1, v0_3, p9.readString());
        return;
    }

    public TaskStatus(String p2, int p3, int p4, String p5, boolean p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskDescription");
        this.status = p2;
        this.currentRound = p3;
        this.maxRounds = p4;
        this.taskDescription = p5;
        this.showFloatingWindow = p6;
        this.message = p7;
        return;
    }

    public static synthetic com.yunke.guitask.service.TaskStatus copy$default(com.yunke.guitask.service.TaskStatus p0, String p1, int p2, int p3, String p4, boolean p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.status;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.currentRound;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.maxRounds;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.taskDescription;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.showFloatingWindow;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.status;
    }

    public final int component2()
    {
        return this.currentRound;
    }

    public final int component3()
    {
        return this.maxRounds;
    }

    public final String component4()
    {
        return this.taskDescription;
    }

    public final boolean component5()
    {
        return this.showFloatingWindow;
    }

    public final String component6()
    {
        return this.message;
    }

    public final com.yunke.guitask.service.TaskStatus copy(String p8, int p9, int p10, String p11, boolean p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskDescription");
        return new com.yunke.guitask.service.TaskStatus(p8, p9, p10, p11, p12, p13);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.service.TaskStatus)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.guitask.service.TaskStatus) p5).status)) {
                    if (this.currentRound == ((com.yunke.guitask.service.TaskStatus) p5).currentRound) {
                        if (this.maxRounds == ((com.yunke.guitask.service.TaskStatus) p5).maxRounds) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskDescription, ((com.yunke.guitask.service.TaskStatus) p5).taskDescription)) {
                                if (this.showFloatingWindow == ((com.yunke.guitask.service.TaskStatus) p5).showFloatingWindow) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.guitask.service.TaskStatus) p5).message)) {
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

    public final int getCurrentRound()
    {
        return this.currentRound;
    }

    public final int getMaxRounds()
    {
        return this.maxRounds;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final boolean getShowFloatingWindow()
    {
        return this.showFloatingWindow;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getTaskDescription()
    {
        return this.taskDescription;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_7 = (((((((((this.status.hashCode() * 31) + Integer.hashCode(this.currentRound)) * 31) + Integer.hashCode(this.maxRounds)) * 31) + this.taskDescription.hashCode()) * 31) + Boolean.hashCode(this.showFloatingWindow)) * 31);
        int v2_1 = this.message;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_7 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.status;
        int v1 = this.currentRound;
        int v2 = this.maxRounds;
        String v3 = this.taskDescription;
        boolean v4 = this.showFloatingWindow;
        String v7_3 = this.message;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("TaskStatus(status=");
        v5_1.append(v0_0);
        v5_1.append(", currentRound=");
        v5_1.append(v1);
        v5_1.append(", maxRounds=");
        v5_1.append(v2);
        v5_1.append(", taskDescription=");
        v5_1.append(v3);
        v5_1.append(", showFloatingWindow=");
        v5_1.append(v4);
        v5_1.append(", message=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parcel");
        p1.writeString(this.status);
        p1.writeInt(this.currentRound);
        p1.writeInt(this.maxRounds);
        p1.writeString(this.taskDescription);
        p1.writeByte(this.showFloatingWindow);
        p1.writeString(this.message);
        return;
    }
}
