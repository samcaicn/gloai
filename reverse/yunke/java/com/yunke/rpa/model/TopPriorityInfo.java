package com.yunke.rpa.model;
public final class TopPriorityInfo {
    private final java.util.List contents;
    private final String id;
    private final String keyword;
    private final String nickName;
    private final Integer replyType;
    private final Integer type;
    private final String uploadTime;

    public TopPriorityInfo(String p2, String p3, String p4, Integer p5, Integer p6, String p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.nickName = p3;
        this.keyword = p4;
        this.type = p5;
        this.replyType = p6;
        this.uploadTime = p7;
        this.contents = p8;
        return;
    }

    public synthetic TopPriorityInfo(String p9, String p10, String p11, Integer p12, Integer p13, String p14, java.util.List p15, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 16) != 0) {
            p13 = Integer.valueOf(0);
        }
        this(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public static synthetic com.yunke.rpa.model.TopPriorityInfo copy$default(com.yunke.rpa.model.TopPriorityInfo p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.nickName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.keyword;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.type;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.replyType;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.uploadTime;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.contents;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.nickName;
    }

    public final String component3()
    {
        return this.keyword;
    }

    public final Integer component4()
    {
        return this.type;
    }

    public final Integer component5()
    {
        return this.replyType;
    }

    public final String component6()
    {
        return this.uploadTime;
    }

    public final java.util.List component7()
    {
        return this.contents;
    }

    public final com.yunke.rpa.model.TopPriorityInfo copy(String p9, String p10, String p11, Integer p12, Integer p13, String p14, java.util.List p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        return new com.yunke.rpa.model.TopPriorityInfo(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.TopPriorityInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.rpa.model.TopPriorityInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.rpa.model.TopPriorityInfo) p5).nickName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.rpa.model.TopPriorityInfo) p5).keyword)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.rpa.model.TopPriorityInfo) p5).type)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.rpa.model.TopPriorityInfo) p5).replyType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.uploadTime, ((com.yunke.rpa.model.TopPriorityInfo) p5).uploadTime)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.rpa.model.TopPriorityInfo) p5).contents)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final Integer getReplyType()
    {
        return this.replyType;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public final String getUploadTime()
    {
        return this.uploadTime;
    }

    public int hashCode()
    {
        int v1_9;
        int v0_8 = (this.id.hashCode() * 31);
        int v1_8 = this.nickName;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_9) * 31);
        int v1_0 = this.keyword;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.type;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.replyType;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.uploadTime;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v0_12 = ((v0_10 + v1_7) * 31);
        java.util.List v3_1 = this.contents;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_12 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.nickName;
        String v2 = this.keyword;
        Integer v3 = this.type;
        Integer v4 = this.replyType;
        String v5 = this.uploadTime;
        String v8_3 = this.contents;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TopPriorityInfo(id=");
        v6_1.append(v0_0);
        v6_1.append(", nickName=");
        v6_1.append(v1);
        v6_1.append(", keyword=");
        v6_1.append(v2);
        v6_1.append(", type=");
        v6_1.append(v3);
        v6_1.append(", replyType=");
        v6_1.append(v4);
        v6_1.append(", uploadTime=");
        v6_1.append(v5);
        v6_1.append(", contents=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
