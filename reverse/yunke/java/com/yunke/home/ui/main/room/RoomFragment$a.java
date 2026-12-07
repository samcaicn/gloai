package com.yunke.home.ui.main.room;
public final class RoomFragment$a {
    public final com.yunke.api.live.model.LivePlatform a;
    public final com.yunke.home.ui.main.room.RoomFragment$CanvasRatio b;

    public RoomFragment$a(com.yunke.api.live.model.LivePlatform p2, com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canvasRatio");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final com.yunke.home.ui.main.room.RoomFragment$CanvasRatio a()
    {
        return this.b;
    }

    public final com.yunke.api.live.model.LivePlatform b()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.main.room.RoomFragment$a)) {
                if (this.a == ((com.yunke.home.ui.main.room.RoomFragment$a) p5).a) {
                    if (this.b == ((com.yunke.home.ui.main.room.RoomFragment$a) p5).b) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PendingSportGameCreateParams(livePlatform=");
        v1_1.append(v0_0);
        v1_1.append(", canvasRatio=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
