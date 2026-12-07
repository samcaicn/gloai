package com.yunke.home.ui.main.room;
final class RoomFragment$stopLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $position;
    final synthetic com.yunke.home.model.request.RoomInfo $roomInfo;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$stopLive$1(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.home.model.request.RoomInfo p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomInfo = p2;
        this.$position = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$stopLive$1(this.this$0, this.$roomInfo, this.$position, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$stopLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.home.ui.main.room.RoomFragment v13_3;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p13);
                this.this$0.showLoadingDialog("关播中...", 1);
                com.yunke.home.ui.main.room.RoomFragment v13_2 = com.yunke.home.ui.main.room.RoomFragment.Q(this.this$0);
                String v1_0 = this.$roomInfo;
                this.label = 1;
                v13_3 = v13_2.k(v1_0, 1, this);
                if (v13_3 != v0_0) {
                    this.this$0.dismissLoadingDialog();
                    if (!kotlin.Result.isSuccess-impl(v13_3)) {
                        android.content.Context v0_3 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_3, "关播失败");
                    } else {
                        com.yunke.home.ui.main.room.RoomFragment.O(this.this$0).k(this.$position, com.yunke.home.model.request.RoomInfo.copy$default(this.$roomInfo, 0, 0, 0, 0, 1, 15, 0));
                        android.content.Context v0_7 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_7, "关播成功");
                    }
                    com.yunke.home.ui.main.room.RoomFragment.f0(this.this$0);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                    v13_3 = ((kotlin.Result) p13).unbox-impl();
                }
            }
        } catch (android.content.Context v0_8) {
            com.yunke.home.ui.main.room.RoomFragment v13_10 = v0_8;
            this.this$0.dismissLoadingDialog();
            String v1_5 = new Object[0];
            timber.log.Timber.a.t(v13_10, "关播失败", v1_5);
            kotlin.l v12_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "requireContext(...)");
            com.yunke.home.ui.main.room.RoomFragment v13_11 = v13_10.getMessage();
            String v1_7 = new StringBuilder();
            v1_7.append("关播失败：");
            v1_7.append(v13_11);
            com.android.lib.base.utils.l.a.d(v12_3, v1_7.toString());
        }
        return kotlin.l.a;
    }
}
