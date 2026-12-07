package com.yunke.home.ui.main.room;
final class RoomFragment$updateRoomName$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $newName;
    final synthetic int $position;
    final synthetic com.yunke.home.model.request.RoomInfo $roomInfo;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$updateRoomName$1(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.home.model.request.RoomInfo p2, String p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$roomInfo = p2;
        this.$newName = p3;
        this.$position = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$updateRoomName$1(this.this$0, this.$roomInfo, this.$newName, this.$position, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$updateRoomName$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        com.android.lib.base.utils.l v12_3;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p12);
                this.this$0.showLoadingDialog("修改中...", 1);
                com.android.lib.base.utils.l v12_2 = com.yunke.home.ui.main.room.RoomFragment.Q(this.this$0);
                String v1_0 = this.$roomInfo;
                int v4_0 = this.$newName;
                this.label = 1;
                v12_3 = v12_2.j(v1_0, v4_0, this);
                if (v12_3 != v0_0) {
                    this.this$0.dismissLoadingDialog();
                    if (!kotlin.Result.isSuccess-impl(v12_3)) {
                        android.content.Context v0_3 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_3, "修改失败");
                    } else {
                        com.yunke.home.ui.main.room.RoomFragment.O(this.this$0).k(this.$position, com.yunke.home.model.request.RoomInfo.copy$default(this.$roomInfo, 0, this.$newName, 0, 0, 0, 29, 0));
                        android.content.Context v0_7 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_7, "修改成功");
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v11_1 = new IllegalStateException;
                    v11_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_1;
                } else {
                    kotlin.e.b(p12);
                    v12_3 = ((kotlin.Result) p12).unbox-impl();
                }
            }
        } catch (android.content.Context v0_8) {
            com.android.lib.base.utils.l v12_10 = v0_8;
            this.this$0.dismissLoadingDialog();
            String v1_6 = new Object[0];
            timber.log.Timber.a.t(v12_10, "修改名称失败", v1_6);
            kotlin.l v11_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "requireContext(...)");
            com.android.lib.base.utils.l v12_12 = v12_10.getMessage();
            String v1_9 = new StringBuilder();
            v1_9.append("修改失败：");
            v1_9.append(v12_12);
            com.android.lib.base.utils.l.a.d(v11_3, v1_9.toString());
        }
        return kotlin.l.a;
    }
}
