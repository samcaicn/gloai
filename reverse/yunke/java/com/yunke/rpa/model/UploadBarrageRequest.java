package com.yunke.rpa.model;
public final class UploadBarrageRequest {
    private final String groupMemberNickName;
    private final int isSender;
    private final int kind;
    private final String materialId;
    private final int msgType;
    private final String strContent;

    public UploadBarrageRequest(int p1, int p2, String p3, String p4, int p5, String p6)
    {
        this.msgType = p1;
        this.isSender = p2;
        this.strContent = p3;
        this.groupMemberNickName = p4;
        this.kind = p5;
        this.materialId = p6;
        return;
    }

    public synthetic UploadBarrageRequest(int p8, int p9, String p10, String p11, int p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 1;
        }
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadBarrageRequest copy$default(com.yunke.rpa.model.UploadBarrageRequest p0, int p1, int p2, String p3, String p4, int p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.msgType;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.isSender;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.strContent;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.groupMemberNickName;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.kind;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.materialId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.msgType;
    }

    public final int component2()
    {
        return this.isSender;
    }

    public final String component3()
    {
        return this.strContent;
    }

    public final String component4()
    {
        return this.groupMemberNickName;
    }

    public final int component5()
    {
        return this.kind;
    }

    public final String component6()
    {
        return this.materialId;
    }

    public final com.yunke.rpa.model.UploadBarrageRequest copy(int p1, int p2, String p3, String p4, int p5, String p6)
    {
        return new com.yunke.rpa.model.UploadBarrageRequest(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadBarrageRequest)) {
                if (this.msgType == ((com.yunke.rpa.model.UploadBarrageRequest) p5).msgType) {
                    if (this.isSender == ((com.yunke.rpa.model.UploadBarrageRequest) p5).isSender) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.strContent, ((com.yunke.rpa.model.UploadBarrageRequest) p5).strContent)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupMemberNickName, ((com.yunke.rpa.model.UploadBarrageRequest) p5).groupMemberNickName)) {
                                if (this.kind == ((com.yunke.rpa.model.UploadBarrageRequest) p5).kind) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.rpa.model.UploadBarrageRequest) p5).materialId)) {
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

    public final String getGroupMemberNickName()
    {
        return this.groupMemberNickName;
    }

    public final int getKind()
    {
        return this.kind;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final int getMsgType()
    {
        return this.msgType;
    }

    public final String getStrContent()
    {
        return this.strContent;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_9 = com.yunke.live.business.avsync.i.a(this.isSender, (Integer.hashCode(this.msgType) * 31), 31);
        int v2_5 = this.strContent;
        int v3 = 0;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.groupMemberNickName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_6 = com.yunke.live.business.avsync.i.a(this.kind, ((v0_2 + v2_2) * 31), 31);
        String v4_1 = this.materialId;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_6 + v3);
    }

    public final int isSender()
    {
        return this.isSender;
    }

    public String toString()
    {
        String v0_0 = this.msgType;
        int v1 = this.isSender;
        String v2 = this.strContent;
        String v3 = this.groupMemberNickName;
        int v4 = this.kind;
        String v7_3 = this.materialId;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("UploadBarrageRequest(msgType=");
        v5_1.append(v0_0);
        v5_1.append(", isSender=");
        v5_1.append(v1);
        v5_1.append(", strContent=");
        v5_1.append(v2);
        v5_1.append(", groupMemberNickName=");
        v5_1.append(v3);
        v5_1.append(", kind=");
        v5_1.append(v4);
        v5_1.append(", materialId=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
