package com.yunke.home.ui.unlogin;
final class UnLoginFragment$selectCompany$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $companyCode;
    final synthetic com.yunke.home.ui.MainViewModel$a $pending;
    int label;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$selectCompany$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, com.yunke.home.ui.MainViewModel$a p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pending = p2;
        this.$companyCode = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.unlogin.UnLoginFragment$selectCompany$1(this.this$0, this.$pending, this.$companyCode, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$selectCompany$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p7);
                String v7_1 = com.yunke.home.ui.unlogin.UnLoginFragment.G(this.this$0);
                android.content.Context v1_3 = this.$pending.d();
                String v5 = this.$companyCode;
                this.label = 1;
                p7 = v7_1.p0(v1_3, v5, this);
                if (p7 != v0_0) {
                    com.yunke.home.ui.unlogin.UnLoginFragment.E(this.this$0);
                    com.yunke.home.ui.unlogin.UnLoginFragment.H(this.this$0).L(0);
                    if (this.this$0.isAdded()) {
                        com.yunke.home.ui.unlogin.UnLoginFragment.D(this.this$0, ((com.yunke.base.model.account.SmsLoginResponse) p7), this.$pending.c());
                        this.this$0.dismissLoadingDialog();
                        return kotlin.l.a;
                    } else {
                        String v7_5 = kotlin.l.a;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_4 != 1) {
                    kotlin.l v6_5 = new IllegalStateException;
                    v6_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_5;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (String v7_13) {
            timber.log.Timber.a.s(v7_13);
            if (this.this$0.isAdded()) {
                if (!j2.a.a.c(v7_13.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_13.getCode(), "40048")) {
                        android.content.Context v1_12 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "requireContext(...)");
                        String v7_15 = v7_13.getMessage();
                        if (v7_15 == null) {
                            v7_15 = this.this$0.getString(com.yunke.home.R$string.login_failed);
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_15);
                        com.android.lib.base.utils.l.a.d(v1_12, v7_15);
                    } else {
                        com.yunke.home.ui.unlogin.UnLoginFragment.E(this.this$0);
                        com.yunke.home.ui.unlogin.UnLoginFragment.H(this.this$0).L(0);
                        android.content.Context v1_1 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                        String v7_2 = v7_13.getMessage();
                        if (v7_2 == null) {
                            v7_2 = this.this$0.getString(com.yunke.home.R$string.login_ticket_expired);
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
                        com.android.lib.base.utils.l.a.d(v1_1, v7_2);
                    }
                } else {
                    com.yunke.home.ui.unlogin.UnLoginFragment.E(this.this$0);
                    com.yunke.home.ui.unlogin.UnLoginFragment.H(this.this$0).L(0);
                    com.yunke.home.ui.unlogin.UnLoginFragment.O(this.this$0, v7_13.getMessage());
                }
            } else {
                v7_5 = kotlin.l.a;
            }
        } catch (String v7_9) {
            timber.log.Timber.a.s(v7_9);
            if (!this.this$0.isAdded()) {
            } else {
                com.android.lib.base.utils.l v0_14 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "requireContext(...)");
                android.content.Context v1_8 = this.this$0.getString(com.yunke.home.R$string.login_failed);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "getString(...)");
                com.android.lib.base.utils.l.a.d(v0_14, v1_8);
            }
        } catch (String v7_6) {
            this.this$0.dismissLoadingDialog();
            throw v7_6;
        }
        this.this$0.dismissLoadingDialog();
        return v7_5;
    }
}
