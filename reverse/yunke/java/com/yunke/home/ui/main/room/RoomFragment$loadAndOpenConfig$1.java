package com.yunke.home.ui.main.room;
final class RoomFragment$loadAndOpenConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $roomId;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$loadAndOpenConfig$1(com.yunke.home.ui.main.room.RoomFragment p1, String p2, com.yunke.api.live.model.LivePlatform p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$livePlatform = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.ui.main.room.RoomFragment$loadAndOpenConfig$1 v0_1 = new com.yunke.home.ui.main.room.RoomFragment$loadAndOpenConfig$1(this.this$0, this.$roomId, this.$livePlatform, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$loadAndOpenConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                kotlin.Result$Companion v6_10 = ((kotlinx.coroutines.m0) this.L$0);
                this.this$0.showLoadingDialog("加载配置中...", 1);
                StringBuilder v1_1 = com.yunke.home.ui.main.room.RoomFragment.Q(this.this$0);
                com.yunke.api.live.model.LiveType v4_1 = this.$roomId;
                this.L$0 = v6_10;
                this.label = 1;
                p6 = v1_1.e(v4_1, this);
                if (p6 != v0_0) {
                    this.this$0.dismissLoadingDialog();
                    if (((String) p6) == null) {
                        com.android.lib.base.utils.l v0_4 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_4, "加载配置失败");
                    } else {
                        kotlin.Result$Companion v6_4 = com.yunke.base.utils.JsonUtils.a.d(((String) p6));
                        com.android.lib.base.utils.l v0_7 = new android.content.Intent(this.this$0.requireContext(), com.yunke.home.ui.liveStream.QuickLiveActivity);
                        StringBuilder v1_6 = this.$livePlatform;
                        v0_7.putExtra("live_type", com.yunke.api.live.model.LiveType.LIVE_STUDIO);
                        v0_7.putExtra("live_platform", v1_6);
                        v0_7.putExtra("key_live_config_json", v6_4);
                        this.this$0.startActivity(v0_7);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.Result$Companion v6_6) {
            Object v5_2 = this.this$0;
            try {
                v5_2.dismissLoadingDialog();
                Object v5_3 = v5_2.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
                kotlin.Result$Companion v6_7 = v6_6.getMessage();
                StringBuilder v1_9 = new StringBuilder();
                v1_9.append("加载配置失败：");
                v1_9.append(v6_7);
                com.android.lib.base.utils.l.a.d(v5_3, v1_9.toString());
                kotlin.Result.constructor-impl(kotlin.l.a);
            } catch (Object v5_5) {
                kotlin.Result.constructor-impl(kotlin.e.a(v5_5));
            }
        }
        return kotlin.l.a;
    }
}
