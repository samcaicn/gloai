package com.yunke.repository.model;
public final class FriendSendRecordModel {
    private final String cusWxAlias;
    private final String cusWxNickName;
    private final String sendMsgTime;
    private final String taskKey;
    private final String userWxAlias;

    public FriendSendRecordModel(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sendMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "cusWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "cusWxNickName");
        this.taskKey = p2;
        this.sendMsgTime = p3;
        this.userWxAlias = p4;
        this.cusWxAlias = p5;
        this.cusWxNickName = p6;
        return;
    }

    public static synthetic com.yunke.repository.model.FriendSendRecordModel copy$default(com.yunke.repository.model.FriendSendRecordModel p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.taskKey;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.sendMsgTime;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.userWxAlias;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.cusWxAlias;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.cusWxNickName;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.taskKey;
    }

    public final String component2()
    {
        return this.sendMsgTime;
    }

    public final String component3()
    {
        return this.userWxAlias;
    }

    public final String component4()
    {
        return this.cusWxAlias;
    }

    public final String component5()
    {
        return this.cusWxNickName;
    }

    public final com.yunke.repository.model.FriendSendRecordModel copy(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "sendMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "cusWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "cusWxNickName");
        return new com.yunke.repository.model.FriendSendRecordModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.FriendSendRecordModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.FriendSendRecordModel) p5).taskKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendMsgTime, ((com.yunke.repository.model.FriendSendRecordModel) p5).sendMsgTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxAlias, ((com.yunke.repository.model.FriendSendRecordModel) p5).userWxAlias)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxAlias, ((com.yunke.repository.model.FriendSendRecordModel) p5).cusWxAlias)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxNickName, ((com.yunke.repository.model.FriendSendRecordModel) p5).cusWxNickName)) {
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

    public final String getCusWxAlias()
    {
        return this.cusWxAlias;
    }

    public final String getCusWxNickName()
    {
        return this.cusWxNickName;
    }

    public final String getSendMsgTime()
    {
        return this.sendMsgTime;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public int hashCode()
    {
        return ((((((((this.taskKey.hashCode() * 31) + this.sendMsgTime.hashCode()) * 31) + this.userWxAlias.hashCode()) * 31) + this.cusWxAlias.hashCode()) * 31) + this.cusWxNickName.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.taskKey;
        String v1 = this.sendMsgTime;
        String v2 = this.userWxAlias;
        String v3 = this.cusWxAlias;
        String v4 = this.cusWxNickName;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("FriendSendRecordModel(taskKey=");
        v5_1.append(v0_0);
        v5_1.append(", sendMsgTime=");
        v5_1.append(v1);
        v5_1.append(", userWxAlias=");
        v5_1.append(v2);
        v5_1.append(", cusWxAlias=");
        v5_1.append(v3);
        v5_1.append(", cusWxNickName=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
