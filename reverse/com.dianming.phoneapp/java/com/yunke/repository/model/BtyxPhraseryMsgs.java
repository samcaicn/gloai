package com.yunke.repository.model;
public final class BtyxPhraseryMsgs {
    private final String content;
    private final String cover;
    private final String desc;
    private final String fileId;
    private final String title;
    private String type;

    public BtyxPhraseryMsgs()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public BtyxPhraseryMsgs(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "cover");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fileId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "content");
        this.type = p2;
        this.title = p3;
        this.cover = p4;
        this.fileId = p5;
        this.content = p6;
        this.desc = p7;
        return;
    }

    public synthetic BtyxPhraseryMsgs(String p2, String p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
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
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        String v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = "";
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.BtyxPhraseryMsgs copy$default(com.yunke.repository.model.BtyxPhraseryMsgs p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.cover;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.fileId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.content;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.desc;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.cover;
    }

    public final String component4()
    {
        return this.fileId;
    }

    public final String component5()
    {
        return this.content;
    }

    public final String component6()
    {
        return this.desc;
    }

    public final com.yunke.repository.model.BtyxPhraseryMsgs copy(String p9, String p10, String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "cover");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "fileId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        return new com.yunke.repository.model.BtyxPhraseryMsgs(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.BtyxPhraseryMsgs)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cover, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).cover)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileId, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).fileId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).content)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.desc, ((com.yunke.repository.model.BtyxPhraseryMsgs) p5).desc)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getCover()
    {
        return this.cover;
    }

    public final String getDesc()
    {
        return this.desc;
    }

    public final String getFileId()
    {
        return this.fileId;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.fileId.hashCode()) * 31) + this.content.hashCode()) * 31);
        int v1_5 = this.desc;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        return (v0_7 + v1_6);
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.title;
        String v2 = this.cover;
        String v3 = this.fileId;
        String v4 = this.content;
        String v5 = this.desc;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("BtyxPhraseryMsgs(type=");
        v6_1.append(v0_0);
        v6_1.append(", title=");
        v6_1.append(v1);
        v6_1.append(", cover=");
        v6_1.append(v2);
        v6_1.append(", fileId=");
        v6_1.append(v3);
        v6_1.append(", content=");
        v6_1.append(v4);
        v6_1.append(", desc=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
