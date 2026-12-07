package com.yunke.home.model.request;
public final class RoomInfo {
    private final String name;
    private final String platform;
    private final String roomId;
    private final int status;
    private final String thumbnail;

    public RoomInfo(String p2, String p3, String p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        this.roomId = p2;
        this.name = p3;
        this.platform = p4;
        this.thumbnail = p5;
        this.status = p6;
        return;
    }

    public static synthetic com.yunke.home.model.request.RoomInfo copy$default(com.yunke.home.model.request.RoomInfo p0, String p1, String p2, String p3, String p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.roomId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.platform;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.thumbnail;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.status;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.roomId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.platform;
    }

    public final String component4()
    {
        return this.thumbnail;
    }

    public final int component5()
    {
        return this.status;
    }

    public final com.yunke.home.model.request.RoomInfo copy(String p7, String p8, String p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        return new com.yunke.home.model.request.RoomInfo(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.RoomInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.RoomInfo) p5).roomId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.RoomInfo) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.home.model.request.RoomInfo) p5).platform)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thumbnail, ((com.yunke.home.model.request.RoomInfo) p5).thumbnail)) {
                                if (this.status == ((com.yunke.home.model.request.RoomInfo) p5).status) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getThumbnail()
    {
        return this.thumbnail;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.roomId.hashCode() * 31) + this.name.hashCode()) * 31) + this.platform.hashCode()) * 31);
        int v1_1 = this.thumbnail;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (((v0_2 + v1_2) * 31) + Integer.hashCode(this.status));
    }

    public final boolean isLiving()
    {
        if (this.status != 2) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.roomId;
        String v1 = this.name;
        String v2 = this.platform;
        String v3 = this.thumbnail;
        String v6_3 = this.status;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("RoomInfo(roomId=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", platform=");
        v4_1.append(v2);
        v4_1.append(", thumbnail=");
        v4_1.append(v3);
        v4_1.append(", status=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
