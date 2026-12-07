package com.yunke.repository.model;
public final class WeWorkSendFriendModel {
    private String sendGrow;
    private String sendName;

    public WeWorkSendFriendModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WeWorkSendFriendModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendGrow");
        this.sendName = p2;
        this.sendGrow = p3;
        return;
    }

    public synthetic WeWorkSendFriendModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.WeWorkSendFriendModel copy$default(com.yunke.repository.model.WeWorkSendFriendModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.sendName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.sendGrow;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.sendName;
    }

    public final String component2()
    {
        return this.sendGrow;
    }

    public final com.yunke.repository.model.WeWorkSendFriendModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendGrow");
        return new com.yunke.repository.model.WeWorkSendFriendModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WeWorkSendFriendModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendName, ((com.yunke.repository.model.WeWorkSendFriendModel) p5).sendName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendGrow, ((com.yunke.repository.model.WeWorkSendFriendModel) p5).sendGrow)) {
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
            return 1;
        }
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
        return ((this.sendName.hashCode() * 31) + this.sendGrow.hashCode());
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
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WeWorkSendFriendModel(sendName=");
        v2_1.append(v0_0);
        v2_1.append(", sendGrow=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
