package com.yunke.home.model.request;
public final class AddScriptRequest {
    private final String content;
    private final Long goodsId;
    private final String roomId;
    private final String speakerId;

    public AddScriptRequest(String p2, String p3, Long p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        this.content = p3;
        this.goodsId = p4;
        this.speakerId = p5;
        return;
    }

    public synthetic AddScriptRequest(String p2, String p3, Long p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = "S_81Y6aheW1";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.request.AddScriptRequest copy$default(com.yunke.home.model.request.AddScriptRequest p0, String p1, String p2, Long p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.roomId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.goodsId;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.speakerId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.roomId;
    }

    public final String component2()
    {
        return this.content;
    }

    public final Long component3()
    {
        return this.goodsId;
    }

    public final String component4()
    {
        return this.speakerId;
    }

    public final com.yunke.home.model.request.AddScriptRequest copy(String p1, String p2, Long p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roomId");
        com.yunke.home.model.request.AddScriptRequest v0_1 = new com.yunke.home.model.request.AddScriptRequest;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.AddScriptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.AddScriptRequest) p5).roomId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.request.AddScriptRequest) p5).content)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsId, ((com.yunke.home.model.request.AddScriptRequest) p5).goodsId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.home.model.request.AddScriptRequest) p5).speakerId)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final Long getGoodsId()
    {
        return this.goodsId;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_7 = (this.roomId.hashCode() * 31);
        int v1_2 = this.content;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_7 + v1_3) * 31);
        int v1_0 = this.goodsId;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        String v3_1 = this.speakerId;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_4 + v2);
    }

    public String toString()
    {
        String v0_0 = this.roomId;
        String v1 = this.content;
        Long v2 = this.goodsId;
        String v5_3 = this.speakerId;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AddScriptRequest(roomId=");
        v3_1.append(v0_0);
        v3_1.append(", content=");
        v3_1.append(v1);
        v3_1.append(", goodsId=");
        v3_1.append(v2);
        v3_1.append(", speakerId=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
