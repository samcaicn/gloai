package com.yunke.home.ui.main.mine;
final class MineFragment$unbindHBXConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$unbindHBXConfig$1(com.yunke.home.ui.main.mine.MineFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineFragment$unbindHBXConfig$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$unbindHBXConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                this.this$0.showLoadingDialog();
                String v5_1 = com.yunke.home.ui.main.mine.MineFragment.H(this.this$0);
                this.label = 1;
                if (v5_1.p(this) != v0_0) {
                    com.android.lib.base.utils.l v0_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_2, "解绑成功");
                    com.yunke.home.ui.main.mine.MineFragment.H(this.this$0).h();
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
        } catch (String v5_7) {
            android.content.Context v1_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            String v5_8 = com.android.sdk.net.NetContext.Companion.get().createMessage(v5_7);
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("解绑失败：");
            v2_4.append(v5_8);
            com.android.lib.base.utils.l.a.d(v1_3, v2_4.toString());
        } catch (String v5_10) {
            this.this$0.dismissLoadingDialog();
            throw v5_10;
        }
        this.this$0.dismissLoadingDialog();
        return kotlin.l.a;
    }
}
