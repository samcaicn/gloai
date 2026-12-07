package com.yunke.common.net.entity;
public final class PostAutoTaskLogCustomersModel {
    private int sendMsgCount;
    private String thirdFriendNickName;
    private String thridFriendId;

    public PostAutoTaskLogCustomersModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public PostAutoTaskLogCustomersModel(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "thridFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "thirdFriendNickName");
        this.thridFriendId = p2;
        this.thirdFriendNickName = p3;
        this.sendMsgCount = p4;
        return;
    }

    public synthetic PostAutoTaskLogCustomersModel(String p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PostAutoTaskLogCustomersModel copy$default(com.yunke.common.net.entity.PostAutoTaskLogCustomersModel p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.thridFriendId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.thirdFriendNickName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.sendMsgCount;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.thridFriendId;
    }

    public final String component2()
    {
        return this.thirdFriendNickName;
    }

    public final int component3()
    {
        return this.sendMsgCount;
    }

    public final com.yunke.common.net.entity.PostAutoTaskLogCustomersModel copy(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "thridFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "thirdFriendNickName");
        return new com.yunke.common.net.entity.PostAutoTaskLogCustomersModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PostAutoTaskLogCustomersModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thridFriendId, ((com.yunke.common.net.entity.PostAutoTaskLogCustomersModel) p5).thridFriendId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.PostAutoTaskLogCustomersModel) p5).thirdFriendNickName)) {
                        if (this.sendMsgCount == ((com.yunke.common.net.entity.PostAutoTaskLogCustomersModel) p5).sendMsgCount) {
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

    public final int getSendMsgCount()
    {
        return this.sendMsgCount;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThridFriendId()
    {
        return this.thridFriendId;
    }

    public int hashCode()
    {
        return ((((this.thridFriendId.hashCode() * 31) + this.thirdFriendNickName.hashCode()) * 31) + Integer.hashCode(this.sendMsgCount));
    }

    public final void setSendMsgCount(int p1)
    {
        this.sendMsgCount = p1;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThridFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thridFriendId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PostAutoTaskLogCustomersModel(thridFriendId=");
        v0_1.append(this.thridFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", sendMsgCount=");
        v0_1.append(this.sendMsgCount);
        v0_1.append(41);
        return v0_1.toString();
    }
}
