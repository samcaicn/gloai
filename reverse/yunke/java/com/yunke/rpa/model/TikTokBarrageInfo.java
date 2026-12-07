package com.yunke.rpa.model;
public final class TikTokBarrageInfo {
    private String barrage;
    private String msg;
    private String name;

    public TikTokBarrageInfo()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TikTokBarrageInfo(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "barrage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        this.name = p2;
        this.barrage = p3;
        this.msg = p4;
        return;
    }

    public synthetic TikTokBarrageInfo(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.rpa.model.TikTokBarrageInfo copy$default(com.yunke.rpa.model.TikTokBarrageInfo p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.barrage;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.msg;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.barrage;
    }

    public final String component3()
    {
        return this.msg;
    }

    public final com.yunke.rpa.model.TikTokBarrageInfo copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "barrage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.rpa.model.TikTokBarrageInfo v0_3 = new com.yunke.rpa.model.TikTokBarrageInfo;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.TikTokBarrageInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.rpa.model.TikTokBarrageInfo) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.barrage, ((com.yunke.rpa.model.TikTokBarrageInfo) p5).barrage)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.rpa.model.TikTokBarrageInfo) p5).msg)) {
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

    public final String getBarrage()
    {
        return this.barrage;
    }

    public final String getMsg()
    {
        return this.msg;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (this.msg.hashCode() + b.a.a((this.name.hashCode() * 31), this.barrage, 31));
    }

    public final void setBarrage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.barrage = p2;
        return;
    }

    public final void setMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msg = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.barrage;
        String v4_3 = this.msg;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TikTokBarrageInfo(name=");
        v2_1.append(v0_0);
        v2_1.append(", barrage=");
        v2_1.append(v1);
        v2_1.append(", msg=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
