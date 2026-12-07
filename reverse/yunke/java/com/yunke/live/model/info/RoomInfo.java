package com.yunke.live.model.info;
public final class RoomInfo {
    private final String name;
    private final String roomCode;
    private final String roomNumber;

    public RoomInfo(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "roomNumber");
        this.name = p2;
        this.roomCode = p3;
        this.roomNumber = p4;
        return;
    }

    public static synthetic com.yunke.live.model.info.RoomInfo copy$default(com.yunke.live.model.info.RoomInfo p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.roomCode;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.roomNumber;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.roomCode;
    }

    public final String component3()
    {
        return this.roomNumber;
    }

    public final com.yunke.live.model.info.RoomInfo copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomNumber");
        com.yunke.live.model.info.RoomInfo v0_3 = new com.yunke.live.model.info.RoomInfo;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.info.RoomInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.live.model.info.RoomInfo) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomCode, ((com.yunke.live.model.info.RoomInfo) p5).roomCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomNumber, ((com.yunke.live.model.info.RoomInfo) p5).roomNumber)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getRoomCode()
    {
        return this.roomCode;
    }

    public final String getRoomNumber()
    {
        return this.roomNumber;
    }

    public int hashCode()
    {
        return (this.roomNumber.hashCode() + b.a.a((this.name.hashCode() * 31), this.roomCode, 31));
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.roomCode;
        String v4_3 = this.roomNumber;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("RoomInfo(name=");
        v2_1.append(v0_0);
        v2_1.append(", roomCode=");
        v2_1.append(v1);
        v2_1.append(", roomNumber=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
