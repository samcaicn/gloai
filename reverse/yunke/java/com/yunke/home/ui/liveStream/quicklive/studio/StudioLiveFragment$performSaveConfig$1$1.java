package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$performSaveConfig$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $name;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$performSaveConfig$1$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2)
    {
        this.this$0 = p1;
        this.$name = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p23)
    {
        this.this$0.a2().Q(this.this$0.T1().W());
        java.util.List v10 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.Collection) this.this$0.a2().y().getValue()));
        String v1_11 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.a0(this.this$0);
        if (v1_11 != null) {
            String v1_12 = v1_11.k();
            if (v1_12 != null) {
                v10.add(v1_12);
            }
        }
        String v1_15 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Z(this.this$0);
        if (v1_15 != null) {
            String v1_16 = v1_15.m();
            if (v1_16 != null) {
                v10.add(v1_16);
            }
        }
        String v1_18 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p0(this.this$0);
        if (v1_18 != null) {
            String v1_19 = v1_18.q();
            if (v1_19 != null) {
                v10.add(v1_19);
            }
        }
        int v11 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.A0(this.this$0);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.P0(this.this$0, this.$name);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Q0(this.this$0, p23);
        String v3_9 = 1;
        if (com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e0(this.this$0) == null) {
            String v2_5 = this.this$0.a2();
            String v1_27 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.l0(this.this$0);
            com.yunke.api.live.model.LivePlatform v5_2 = this.this$0.V1();
            com.yunke.api.live.model.RoomType v6_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.o0(this.this$0);
            String v7_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.c0(this.this$0);
            String v8_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.h0(this.this$0);
            String v4_10 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.r0(this.this$0);
            if (v4_10 != null) {
                v3_9 = v4_10.booleanValue();
            }
            v2_5.K(v1_27, this.$name, v5_2, v6_2, v7_2, v8_2, v3_9, v10, v11, this.this$0.b2().F(), com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.g0(this.this$0), com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.i0(this.this$0), this.this$0.b2().K(), this.this$0.b2().c(), this.this$0.b2().j(), this.this$0.b2().d(), this.this$0.b2().i(), p23, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.b0(this.this$0));
            return;
        } else {
            String v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e0(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
            v1_4.setUpdateTime(System.currentTimeMillis());
            String v1_6 = this.this$0.a2();
            String v4_3 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e0(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
            com.yunke.api.live.model.LivePlatform v5_1 = this.this$0.V1();
            com.yunke.api.live.model.RoomType v6_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.o0(this.this$0);
            String v7_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.c0(this.this$0);
            String v8_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.h0(this.this$0);
            boolean v9_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.r0(this.this$0);
            if (v9_1) {
                v3_9 = v9_1.booleanValue();
            }
            v1_6.S(v4_3, this.$name, v5_1, v6_1, v7_1, v8_1, v3_9, v10, v11, this.this$0.b2().F(), com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.g0(this.this$0), com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.i0(this.this$0), this.this$0.b2().K(), this.this$0.b2().c(), this.this$0.b2().j(), this.this$0.b2().d(), this.this$0.b2().i(), p23, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.b0(this.this$0));
            return;
        }
    }
}
