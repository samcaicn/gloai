package com.yunke.home.model.response;
public final class DYRoomInfo {
    private final String nickname;
    private final String room_code;
    private final String room_cover;
    private final int room_status;
    private final String room_title;

    public DYRoomInfo(String p2, String p3, String p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "room_code");
        this.nickname = p2;
        this.room_title = p3;
        this.room_cover = p4;
        this.room_status = p5;
        this.room_code = p6;
        return;
    }

    public static synthetic com.yunke.home.model.response.DYRoomInfo copy$default(com.yunke.home.model.response.DYRoomInfo p0, String p1, String p2, String p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.nickname;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.room_title;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.room_cover;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.room_status;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.room_code;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.nickname;
    }

    public final String component2()
    {
        return this.room_title;
    }

    public final String component3()
    {
        return this.room_cover;
    }

    public final int component4()
    {
        return this.room_status;
    }

    public final String component5()
    {
        return this.room_code;
    }

    public final com.yunke.home.model.response.DYRoomInfo copy(String p7, String p8, String p9, int p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "room_code");
        return new com.yunke.home.model.response.DYRoomInfo(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.DYRoomInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.home.model.response.DYRoomInfo) p5).nickname)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_title, ((com.yunke.home.model.response.DYRoomInfo) p5).room_title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_cover, ((com.yunke.home.model.response.DYRoomInfo) p5).room_cover)) {
                            if (this.room_status == ((com.yunke.home.model.response.DYRoomInfo) p5).room_status) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_code, ((com.yunke.home.model.response.DYRoomInfo) p5).room_code)) {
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

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getRoom_code()
    {
        return this.room_code;
    }

    public final String getRoom_cover()
    {
        return this.room_cover;
    }

    public final int getRoom_status()
    {
        return this.room_status;
    }

    public final String getRoom_title()
    {
        return this.room_title;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.nickname;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        String v2_0;
        int v0_9 = (v0_8 * 31);
        String v2_2 = this.room_title;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_9 + v2_0) * 31);
        String v2_1 = this.room_cover;
        if (v2_1 != null) {
            v1_0 = v2_1.hashCode();
        }
        return (((((v0_2 + v1_0) * 31) + Integer.hashCode(this.room_status)) * 31) + this.room_code.hashCode());
    }

    public final boolean isLiving()
    {
        if (this.room_status != 2) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.nickname;
        String v1 = this.room_title;
        String v2 = this.room_cover;
        int v3 = this.room_status;
        String v6_3 = this.room_code;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("DYRoomInfo(nickname=");
        v4_1.append(v0_0);
        v4_1.append(", room_title=");
        v4_1.append(v1);
        v4_1.append(", room_cover=");
        v4_1.append(v2);
        v4_1.append(", room_status=");
        v4_1.append(v3);
        v4_1.append(", room_code=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
