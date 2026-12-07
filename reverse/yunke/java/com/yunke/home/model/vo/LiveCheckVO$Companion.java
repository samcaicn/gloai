package com.yunke.home.model.vo;
public final class LiveCheckVO$Companion {

    private LiveCheckVO$Companion()
    {
        return;
    }

    public synthetic LiveCheckVO$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.model.vo.LiveCheckVO error$default(com.yunke.home.model.vo.LiveCheckVO$Companion p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.error(p1, p2, p3);
    }

    public final com.yunke.home.model.vo.LiveCheckVO error(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        com.yunke.home.model.vo.LiveCheckVO v1_1 = new com.yunke.home.model.vo.LiveCheckVO;
        v1_1(p2, p3, 2, p4);
        return v1_1;
    }

    public final com.yunke.home.model.vo.LiveCheckVO loading(int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "message");
        return new com.yunke.home.model.vo.LiveCheckVO(p8, p9, 0, 0, 8, 0);
    }

    public final com.yunke.home.model.vo.LiveCheckVO success(int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "message");
        return new com.yunke.home.model.vo.LiveCheckVO(p8, p9, 1, 0, 8, 0);
    }
}
