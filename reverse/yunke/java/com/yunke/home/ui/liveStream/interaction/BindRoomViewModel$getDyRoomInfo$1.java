package com.yunke.home.ui.liveStream.interaction;
final class BindRoomViewModel$getDyRoomInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $link;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomViewModel this$0;

    public BindRoomViewModel$getDyRoomInfo$1(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel p1, String p2, com.yunke.api.live.model.LivePlatform p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$link = p2;
        this.$livePlatform = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$getDyRoomInfo$1(this.this$0, this.$link, this.$livePlatform, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$getDyRoomInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_7 = com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_5 = this.$link;
                this.label = 1;
                p5 = v5_7.u(v1_5, this);
                if (p5 != v0_0) {
                    com.android.lib.base.data.Resource$Companion v0_5 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                    com.android.lib.base.data.Resource$Companion v1_2 = this.$livePlatform.getNameStr();
                    String v2_2 = new StringBuilder();
                    v2_2.append("home_live_platform_link_");
                    v2_2.append(v1_2);
                    v0_5.putString(v2_2.toString(), this.$link);
                    com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.DYRoomInfo) p5)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_2) {
            com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_2));
        }
        return kotlin.l.a;
    }
}
