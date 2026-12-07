package com.yunke.home.model.vo;
public final class ChoosePlatformVO {
    private boolean isChoose;
    private final com.yunke.api.live.model.LivePlatform livePlatform;
    private final String name;

    public ChoosePlatformVO(String p2, com.yunke.api.live.model.LivePlatform p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        this.name = p2;
        this.livePlatform = p3;
        this.isChoose = p4;
        return;
    }

    public synthetic ChoosePlatformVO(String p1, com.yunke.api.live.model.LivePlatform p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChoosePlatformVO copy$default(com.yunke.home.model.vo.ChoosePlatformVO p0, String p1, com.yunke.api.live.model.LivePlatform p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.livePlatform;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.isChoose;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final com.yunke.api.live.model.LivePlatform component2()
    {
        return this.livePlatform;
    }

    public final boolean component3()
    {
        return this.isChoose;
    }

    public final com.yunke.home.model.vo.ChoosePlatformVO copy(String p1, com.yunke.api.live.model.LivePlatform p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        com.yunke.home.model.vo.ChoosePlatformVO v0_2 = new com.yunke.home.model.vo.ChoosePlatformVO;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            String v1_1;
            if (p4 == null) {
                v1_1 = 0;
            } else {
                v1_1 = p4.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.ChoosePlatformVO, v1_1)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p4, "null cannot be cast to non-null type com.yunke.home.model.vo.ChoosePlatformVO");
                if (this.livePlatform != ((com.yunke.home.model.vo.ChoosePlatformVO) p4).livePlatform) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return this.livePlatform.hashCode();
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        com.yunke.api.live.model.LivePlatform v1 = this.livePlatform;
        String v4_3 = this.isChoose;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ChoosePlatformVO(name=");
        v2_1.append(v0_0);
        v2_1.append(", livePlatform=");
        v2_1.append(v1);
        v2_1.append(", isChoose=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
