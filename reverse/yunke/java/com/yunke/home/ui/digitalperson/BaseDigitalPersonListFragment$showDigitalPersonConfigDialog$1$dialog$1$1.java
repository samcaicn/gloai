package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.ui.dialog.DigitalPersonConfigDialog $dlg;
    final synthetic String $uk;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1$1(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1, String p2, com.yunke.home.ui.dialog.DigitalPersonConfigDialog p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$uk = p2;
        this.$dlg = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1$1(this.this$0, this.$uk, this.$dlg, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                this.this$0.showLoadingDialog();
                String v5_1 = this.this$0.S();
                android.content.Context v1_0 = this.$uk;
                this.label = 1;
                if (v5_1.l(v1_0, this) != v0_0) {
                    com.android.lib.base.utils.l v0_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_2, "数字人配置绑定成功");
                    this.$dlg.p();
                    com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.O(this.this$0, 0);
                    this.this$0.c();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (String v5_8) {
            android.content.Context v1_4 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
            String v5_9 = com.android.sdk.net.NetContext.Companion.get().createMessage(v5_8);
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("数字人配置绑定失败：");
            v2_4.append(v5_9);
            com.android.lib.base.utils.l.a.d(v1_4, v2_4.toString());
        } catch (String v5_11) {
            this.this$0.dismissLoadingDialog();
            throw v5_11;
        }
        this.this$0.dismissLoadingDialog();
        return kotlin.l.a;
    }
}
