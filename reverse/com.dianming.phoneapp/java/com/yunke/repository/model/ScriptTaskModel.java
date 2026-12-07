package com.yunke.repository.model;
public final class ScriptTaskModel implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String message;
    private final String taskConfig;
    private String taskResult;
    private boolean taskState;

    static ScriptTaskModel()
    {
        com.yunke.repository.model.ScriptTaskModel.CREATOR = new com.yunke.repository.model.ScriptTaskModel$Creator();
        return;
    }

    public ScriptTaskModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public ScriptTaskModel(boolean p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskResult");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        this.taskState = p2;
        this.taskConfig = p3;
        this.taskResult = p4;
        this.message = p5;
        return;
    }

    public synthetic ScriptTaskModel(boolean p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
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

    public static synthetic com.yunke.repository.model.ScriptTaskModel copy$default(com.yunke.repository.model.ScriptTaskModel p0, boolean p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.taskState;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.taskConfig;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.taskResult;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.taskState;
    }

    public final String component2()
    {
        return this.taskConfig;
    }

    public final String component3()
    {
        return this.taskResult;
    }

    public final String component4()
    {
        return this.message;
    }

    public final com.yunke.repository.model.ScriptTaskModel copy(boolean p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskResult");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        return new com.yunke.repository.model.ScriptTaskModel(p2, p3, p4, p5);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ScriptTaskModel)) {
                if (this.taskState == ((com.yunke.repository.model.ScriptTaskModel) p5).taskState) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskConfig, ((com.yunke.repository.model.ScriptTaskModel) p5).taskConfig)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskResult, ((com.yunke.repository.model.ScriptTaskModel) p5).taskResult)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.model.ScriptTaskModel) p5).message)) {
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

    public final String getMessage()
    {
        return this.message;
    }

    public final String getTaskConfig()
    {
        return this.taskConfig;
    }

    public final String getTaskResult()
    {
        return this.taskResult;
    }

    public final boolean getTaskState()
    {
        return this.taskState;
    }

    public int hashCode()
    {
        int v0_0 = this.taskState;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((((v0_0 * 31) + this.taskConfig.hashCode()) * 31) + this.taskResult.hashCode()) * 31) + this.message.hashCode());
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setTaskResult(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskResult = p2;
        return;
    }

    public final void setTaskState(boolean p1)
    {
        this.taskState = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.taskState;
        String v1 = this.taskConfig;
        String v2 = this.taskResult;
        String v3 = this.message;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ScriptTaskModel(taskState=");
        v4_1.append(v0_0);
        v4_1.append(", taskConfig=");
        v4_1.append(v1);
        v4_1.append(", taskResult=");
        v4_1.append(v2);
        v4_1.append(", message=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.taskState);
        p1.writeString(this.taskConfig);
        p1.writeString(this.taskResult);
        p1.writeString(this.message);
        return;
    }
}
