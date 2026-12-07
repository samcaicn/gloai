package com.yunke.rpa.model;
public final class UploadDanmuReplyRequest {
    private final String replyContent;
    private final String replyType;
    private final String uuid;

    public UploadDanmuReplyRequest(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "replyContent");
        this.uuid = p2;
        this.replyType = p3;
        this.replyContent = p4;
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadDanmuReplyRequest copy$default(com.yunke.rpa.model.UploadDanmuReplyRequest p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.uuid;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.replyType;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.replyContent;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.uuid;
    }

    public final String component2()
    {
        return this.replyType;
    }

    public final String component3()
    {
        return this.replyContent;
    }

    public final com.yunke.rpa.model.UploadDanmuReplyRequest copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "replyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replyContent");
        com.yunke.rpa.model.UploadDanmuReplyRequest v0_3 = new com.yunke.rpa.model.UploadDanmuReplyRequest;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadDanmuReplyRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.uuid, ((com.yunke.rpa.model.UploadDanmuReplyRequest) p5).uuid)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.rpa.model.UploadDanmuReplyRequest) p5).replyType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyContent, ((com.yunke.rpa.model.UploadDanmuReplyRequest) p5).replyContent)) {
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

    public final String getReplyContent()
    {
        return this.replyContent;
    }

    public final String getReplyType()
    {
        return this.replyType;
    }

    public final String getUuid()
    {
        return this.uuid;
    }

    public int hashCode()
    {
        return (this.replyContent.hashCode() + b.a.a((this.uuid.hashCode() * 31), this.replyType, 31));
    }

    public String toString()
    {
        String v0_0 = this.uuid;
        String v1 = this.replyType;
        String v4_3 = this.replyContent;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("UploadDanmuReplyRequest(uuid=");
        v2_1.append(v0_0);
        v2_1.append(", replyType=");
        v2_1.append(v1);
        v2_1.append(", replyContent=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
