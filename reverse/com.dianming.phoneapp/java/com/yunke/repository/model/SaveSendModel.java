package com.yunke.repository.model;
public final class SaveSendModel {
    private String msg;
    private String name;
    private String thread;

    public SaveSendModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public SaveSendModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thread");
        this.name = p2;
        this.msg = p3;
        this.thread = p4;
        return;
    }

    public synthetic SaveSendModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.SaveSendModel copy$default(com.yunke.repository.model.SaveSendModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.msg;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.thread;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.msg;
    }

    public final String component3()
    {
        return this.thread;
    }

    public final com.yunke.repository.model.SaveSendModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thread");
        return new com.yunke.repository.model.SaveSendModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.SaveSendModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.SaveSendModel) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.repository.model.SaveSendModel) p5).msg)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thread, ((com.yunke.repository.model.SaveSendModel) p5).thread)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getThread()
    {
        return this.thread;
    }

    public int hashCode()
    {
        return ((((this.name.hashCode() * 31) + this.msg.hashCode()) * 31) + this.thread.hashCode());
    }

    public final void setMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msg = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setThread(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thread = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.msg;
        String v2 = this.thread;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("SaveSendModel(name=");
        v3_1.append(v0_0);
        v3_1.append(", msg=");
        v3_1.append(v1);
        v3_1.append(", thread=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
