package com.yunke.home.ui.main.room;
final class RoomFragment$deleteConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $position;
    final synthetic com.yunke.home.model.request.RoomInfo $roomInfo;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$deleteConfig$1(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.home.model.request.RoomInfo p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomInfo = p2;
        this.$position = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$deleteConfig$1(this.this$0, this.$roomInfo, this.$position, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$deleteConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.home.ui.main.room.RoomFragment v6_2;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                com.yunke.home.ui.main.room.RoomFragment v6_1 = com.yunke.home.ui.main.room.RoomFragment.Q(this.this$0);
                StringBuilder v1_0 = this.$roomInfo;
                this.label = 1;
                v6_2 = v6_1.d(v1_0, this);
                if (v6_2 != v0_0) {
                    if (!kotlin.Result.isSuccess-impl(v6_2)) {
                        android.content.Context v0_2 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_2, "删除失败");
                    } else {
                        com.yunke.home.ui.main.room.RoomFragment.O(this.this$0).removeAt(this.$position);
                        if (this.this$0.isEmpty()) {
                            this.this$0.q();
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                    v6_2 = ((kotlin.Result) p6).unbox-impl();
                }
            }
        } catch (com.yunke.home.ui.main.room.RoomFragment v6_12) {
            StringBuilder v1_3 = new Object[0];
            timber.log.Timber.a.t(v6_12, "删除失败", v1_3);
            kotlin.l v5_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
            com.yunke.home.ui.main.room.RoomFragment v6_13 = v6_12.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("删除失败：");
            v1_5.append(v6_13);
            com.android.lib.base.utils.l.a.d(v5_3, v1_5.toString());
        }
        return kotlin.l.a;
    }
}
