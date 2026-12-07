package com.yunke.rpa.model;
public final class UpdateLiveStatusRequest {
    private final String chatRoomId;
    private final String liveState;
    private final String wechatId;

    public UpdateLiveStatusRequest(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chatRoomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveState");
        this.wechatId = p2;
        this.chatRoomId = p3;
        this.liveState = p4;
        return;
    }

    public static synthetic com.yunke.rpa.model.UpdateLiveStatusRequest copy$default(com.yunke.rpa.model.UpdateLiveStatusRequest p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.wechatId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.chatRoomId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.liveState;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.wechatId;
    }

    public final String component2()
    {
        return this.chatRoomId;
    }

    public final String component3()
    {
        return this.liveState;
    }

    public final com.yunke.rpa.model.UpdateLiveStatusRequest copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "chatRoomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveState");
        com.yunke.rpa.model.UpdateLiveStatusRequest v0_3 = new com.yunke.rpa.model.UpdateLiveStatusRequest;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UpdateLiveStatusRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatId, ((com.yunke.rpa.model.UpdateLiveStatusRequest) p5).wechatId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.chatRoomId, ((com.yunke.rpa.model.UpdateLiveStatusRequest) p5).chatRoomId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveState, ((com.yunke.rpa.model.UpdateLiveStatusRequest) p5).liveState)) {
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

    public final String getChatRoomId()
    {
        return this.chatRoomId;
    }

    public final String getLiveState()
    {
        return this.liveState;
    }

    public final String getWechatId()
    {
        return this.wechatId;
    }

    public int hashCode()
    {
        return (this.liveState.hashCode() + b.a.a((this.wechatId.hashCode() * 31), this.chatRoomId, 31));
    }

    public String toString()
    {
        String v0_0 = this.wechatId;
        String v1 = this.chatRoomId;
        String v4_3 = this.liveState;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("UpdateLiveStatusRequest(wechatId=");
        v2_1.append(v0_0);
        v2_1.append(", chatRoomId=");
        v2_1.append(v1);
        v2_1.append(", liveState=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
