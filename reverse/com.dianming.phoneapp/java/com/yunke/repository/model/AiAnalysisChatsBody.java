package com.yunke.repository.model;
public final class AiAnalysisChatsBody {
    private final java.util.List history;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String title;

    public AiAnalysisChatsBody(String p2, String p3, String p4, String p5, String p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "history");
        this.title = p2;
        this.thirdUserId = p3;
        this.thirdUserNickName = p4;
        this.thirdFriendId = p5;
        this.thirdFriendNickName = p6;
        this.history = p7;
        return;
    }

    public synthetic AiAnalysisChatsBody(String p2, String p3, String p4, String p5, String p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        String v8_2;
        String v7_1;
        if ((p8 & 16) == 0) {
            v8_2 = p7;
            v7_1 = p6;
        } else {
            v8_2 = p7;
            v7_1 = "";
        }
        this(p2, p3, p4, p5, v7_1, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.AiAnalysisChatsBody copy$default(com.yunke.repository.model.AiAnalysisChatsBody p0, String p1, String p2, String p3, String p4, String p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.thirdUserId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.thirdUserNickName;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.thirdFriendId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.thirdFriendNickName;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.history;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.thirdUserId;
    }

    public final String component3()
    {
        return this.thirdUserNickName;
    }

    public final String component4()
    {
        return this.thirdFriendId;
    }

    public final String component5()
    {
        return this.thirdFriendNickName;
    }

    public final java.util.List component6()
    {
        return this.history;
    }

    public final com.yunke.repository.model.AiAnalysisChatsBody copy(String p9, String p10, String p11, String p12, String p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "history");
        return new com.yunke.repository.model.AiAnalysisChatsBody(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiAnalysisChatsBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).thirdUserNickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).thirdFriendId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).thirdFriendNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.history, ((com.yunke.repository.model.AiAnalysisChatsBody) p5).history)) {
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

    public final java.util.List getHistory()
    {
        return this.history;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return ((((((((((this.title.hashCode() * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.history.hashCode());
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.title;
        String v1 = this.thirdUserId;
        String v2 = this.thirdUserNickName;
        String v3 = this.thirdFriendId;
        String v4 = this.thirdFriendNickName;
        java.util.List v5 = this.history;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("AiAnalysisChatsBody(title=");
        v6_1.append(v0_0);
        v6_1.append(", thirdUserId=");
        v6_1.append(v1);
        v6_1.append(", thirdUserNickName=");
        v6_1.append(v2);
        v6_1.append(", thirdFriendId=");
        v6_1.append(v3);
        v6_1.append(", thirdFriendNickName=");
        v6_1.append(v4);
        v6_1.append(", history=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
