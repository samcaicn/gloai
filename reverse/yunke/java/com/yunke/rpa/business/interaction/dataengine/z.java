package com.yunke.rpa.business.interaction.dataengine;
public abstract class z {

    public static final java.util.ArrayList a(com.yunke.api.live.model.LivePlatform p1, long p2, com.yunke.api.live.model.LiveInfo p4, String p5, j4.l p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onReceiveMsgListCallback");
        java.util.ArrayList v4_3 = new java.util.ArrayList();
        switch (com.yunke.rpa.business.interaction.dataengine.y.a[p1.ordinal()]) {
            case 1:
                if ((p5 != null) && (p5.length() != 0)) {
                    v4_3.add(new com.yunke.rpa.business.interaction.dataengine.d0(p2, p5, p6));
                }
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.g0(p2, p5, p6));
                return v4_3;
            case 2:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.o(p2, p5, p6));
                return v4_3;
            case 3:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.o0(p2, p5, p6));
                return v4_3;
            case 4:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.r(p2, p5, p6));
                return v4_3;
            case 5:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.a(p2, p5, p6));
                return v4_3;
            case 6:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.g(p2, p5, p6));
                return v4_3;
            case 7:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.u0(p2, p5, p6));
                return v4_3;
            case 8:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.w(p2, p5, p6));
                return v4_3;
            case 9:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.d(p2, p5, p6));
                return v4_3;
            case 10:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.r0(p2, p5, p6));
                return v4_3;
            case 11:
                v4_3.add(new com.yunke.rpa.business.interaction.dataengine.h0(p2, p5, p6));
                return v4_3;
            default:
                return v4_3;
        }
    }
}
