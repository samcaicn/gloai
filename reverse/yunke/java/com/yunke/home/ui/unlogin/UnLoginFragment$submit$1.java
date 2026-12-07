package com.yunke.home.ui.unlogin;
final class UnLoginFragment$submit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $code;
    final synthetic String $password;
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$submit$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$phone = p2;
        this.$code = p3;
        this.$password = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.unlogin.UnLoginFragment$submit$1(this.this$0, this.$phone, this.$code, this.$password, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$submit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                if (!com.yunke.home.ui.unlogin.UnLoginFragment.I(this.this$0)) {
                    String v6_2 = this.this$0;
                    android.content.Context v1_0 = this.$phone;
                    String v4_0 = this.$password;
                    this.label = 2;
                    if (com.yunke.home.ui.unlogin.UnLoginFragment.K(v6_2, v1_0, v4_0, this) != v0_0) {
                    }
                } else {
                    String v6_4 = this.this$0;
                    android.content.Context v1_2 = this.$phone;
                    String v3_0 = this.$code;
                    this.label = 1;
                    if (com.yunke.home.ui.unlogin.UnLoginFragment.J(v6_4, v1_2, v3_0, this) != v0_0) {
                    } else {
                    }
                }
                return v0_0;
            } else {
                if ((v1_1 != 1) && (v1_1 != 2)) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (String v6_11) {
            timber.log.Timber.a.s(v6_11);
            if (!this.this$0.isAdded()) {
            } else {
                if (!j2.a.a.c(v6_11.getCode())) {
                    android.content.Context v1_7 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "requireContext(...)");
                    String v6_12 = v6_11.getMessage();
                    if (v6_12 == null) {
                        v6_12 = this.this$0.getString(com.yunke.home.R$string.login_failed);
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_12);
                    com.android.lib.base.utils.l.a.d(v1_7, v6_12);
                } else {
                    com.yunke.home.ui.unlogin.UnLoginFragment.O(this.this$0, v6_11.getMessage());
                }
            }
            return v0_0;
        } catch (String v6_7) {
            timber.log.Timber.a.s(v6_7);
            if (!this.this$0.isAdded()) {
            } else {
                com.android.lib.base.utils.l v0_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                android.content.Context v1_4 = this.this$0.getString(com.yunke.home.R$string.login_failed);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getString(...)");
                com.android.lib.base.utils.l.a.d(v0_3, v1_4);
            }
            return v0_0;
        } catch (String v6_16) {
            this.this$0.dismissLoadingDialog();
            throw v6_16;
        }
        this.this$0.dismissLoadingDialog();
        return kotlin.l.a;
    }
}
