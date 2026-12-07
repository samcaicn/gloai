package com.yunke.repository.model;
public final class WeWorkSendChooseModel {
    private String content;
    private String sendGrow;
    private String sendName;

    public WeWorkSendChooseModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WeWorkSendChooseModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendGrow");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.sendName = p2;
        this.sendGrow = p3;
        this.content = p4;
        return;
    }

    public synthetic WeWorkSendChooseModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static synthetic com.yunke.repository.model.WeWorkSendChooseModel copy$default(com.yunke.repository.model.WeWorkSendChooseModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.sendName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.sendGrow;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.content;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.sendName;
    }

    public final String component2()
    {
        return this.sendGrow;
    }

    public final String component3()
    {
        return this.content;
    }

    public final com.yunke.repository.model.WeWorkSendChooseModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendGrow");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        return new com.yunke.repository.model.WeWorkSendChooseModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WeWorkSendChooseModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendName, ((com.yunke.repository.model.WeWorkSendChooseModel) p5).sendName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendGrow, ((com.yunke.repository.model.WeWorkSendChooseModel) p5).sendGrow)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.WeWorkSendChooseModel) p5).content)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getSendGrow()
    {
        return this.sendGrow;
    }

    public final String getSendName()
    {
        return this.sendName;
    }

    public int hashCode()
    {
        return ((((this.sendName.hashCode() * 31) + this.sendGrow.hashCode()) * 31) + this.content.hashCode());
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setSendGrow(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendGrow = p2;
        return;
    }

    public final void setSendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendName = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.sendName;
        String v1 = this.sendGrow;
        String v2 = this.content;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("WeWorkSendChooseModel(sendName=");
        v3_1.append(v0_0);
        v3_1.append(", sendGrow=");
        v3_1.append(v1);
        v3_1.append(", content=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
