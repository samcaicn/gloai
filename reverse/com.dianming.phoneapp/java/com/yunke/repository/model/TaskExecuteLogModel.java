package com.yunke.repository.model;
public final class TaskExecuteLogModel implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String msg;
    private int number;
    private final int type;

    static TaskExecuteLogModel()
    {
        com.yunke.repository.model.TaskExecuteLogModel.CREATOR = new com.yunke.repository.model.TaskExecuteLogModel$Creator();
        return;
    }

    public TaskExecuteLogModel(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        this.type = p2;
        this.msg = p3;
        this.number = p4;
        return;
    }

    public synthetic TaskExecuteLogModel(int p1, String p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.TaskExecuteLogModel copy$default(com.yunke.repository.model.TaskExecuteLogModel p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.msg;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.number;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.msg;
    }

    public final int component3()
    {
        return this.number;
    }

    public final com.yunke.repository.model.TaskExecuteLogModel copy(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        return new com.yunke.repository.model.TaskExecuteLogModel(p2, p3, p4);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TaskExecuteLogModel)) {
                if (this.type == ((com.yunke.repository.model.TaskExecuteLogModel) p5).type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.repository.model.TaskExecuteLogModel) p5).msg)) {
                        if (this.number == ((com.yunke.repository.model.TaskExecuteLogModel) p5).number) {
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

    public final String getMsg()
    {
        return this.msg;
    }

    public final int getNumber()
    {
        return this.number;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.type) * 31) + this.msg.hashCode()) * 31) + Integer.hashCode(this.number));
    }

    public final void setMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msg = p2;
        return;
    }

    public final void setNumber(int p1)
    {
        this.number = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.msg;
        int v2 = this.number;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TaskExecuteLogModel(type=");
        v3_1.append(v0_0);
        v3_1.append(", msg=");
        v3_1.append(v1);
        v3_1.append(", number=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.type);
        p1.writeString(this.msg);
        p1.writeInt(this.number);
        return;
    }
}
