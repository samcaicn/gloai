package com.yunke.guitask.window;
public final class TaskExecuteLogModel implements java.io.Serializable {
    private String msg;
    private int number;
    private final int type;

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
}
