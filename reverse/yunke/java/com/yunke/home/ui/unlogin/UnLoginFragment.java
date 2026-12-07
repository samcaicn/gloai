package com.yunke.home.ui.unlogin;
public final class UnLoginFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.unlogin.UnLoginFragment$Companion i;
    public final kotlin.c a;
    public final kotlin.c b;
    public boolean c;
    public boolean d;
    public com.yunke.base.model.UserInfo e;
    public boolean f;
    public kotlinx.coroutines.u1 g;
    public com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment h;

    static UnLoginFragment()
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.i = new com.yunke.home.ui.unlogin.UnLoginFragment$Companion(0);
        return;
    }

    public UnLoginFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.unlogin.UnLoginFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.unlogin.UnLoginFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.unlogin.UnLoginFragment$special$$inlined$activityViewModels$default$3(this));
        this.b = kotlin.d.a(com.yunke.home.ui.unlogin.UnLoginFragment$repository$2.INSTANCE);
        this.f = 1;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.d0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.b0(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.e0(p0, p1);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.unlogin.UnLoginFragment p0, com.yunke.base.model.account.SmsLoginResponse p1, String p2)
    {
        p0.T(p1, p2);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        p0.U();
        return;
    }

    public static final synthetic com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment F(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.data.HomeRepository G(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        return p0.W();
    }

    public static final synthetic com.yunke.home.ui.MainViewModel H(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        return p0.X();
    }

    public static final synthetic boolean I(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        return p0.c;
    }

    public static final synthetic Object J(com.yunke.home.ui.unlogin.UnLoginFragment p0, String p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.a0(p1, p2, p3);
    }

    public static final synthetic Object K(com.yunke.home.ui.unlogin.UnLoginFragment p0, String p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.f0(p1, p2, p3);
    }

    public static final synthetic void L(com.yunke.home.ui.unlogin.UnLoginFragment p0, com.yunke.home.ui.MainViewModel$a p1, com.yunke.base.model.account.CompanyOption p2)
    {
        p0.g0(p1, p2);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.unlogin.UnLoginFragment p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.unlogin.UnLoginFragment p0, com.yunke.base.model.UserInfo p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.unlogin.UnLoginFragment p0, String p1)
    {
        p0.i0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.unlogin.UnLoginFragment p0, com.yunke.home.ui.MainViewModel$a p1)
    {
        p0.j0(p1);
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        p0.k0();
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.unlogin.UnLoginFragment p0)
    {
        p0.l0();
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.unlogin.UnLoginFragment p0, boolean p1)
    {
        p0.o0(p1);
        return;
    }

    private final com.yunke.home.ui.MainViewModel X()
    {
        return ((com.yunke.home.ui.MainViewModel) this.a.getValue());
    }

    public static final void b0(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.d) {
            p0.o0((p0.c ^ 1));
            return;
        } else {
            p0.o0(0);
            return;
        }
    }

    public static final void c0(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.d) {
            p0.k0();
            return;
        } else {
            p0.o0(0);
            return;
        }
    }

    public static final void d0(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.h0();
        return;
    }

    public static final void e0(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m0();
        return;
    }

    private final void i0(String p14)
    {
        if (this.isAdded()) {
            y1.a$a v0_1 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
            android.content.Context v2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            String v3 = this.getString(com.yunke.home.R$string.login_account_living_title);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "getString(...)");
            if (p14 == 0) {
                p14 = this.getString(com.yunke.home.R$string.login_account_living);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p14, "getString(...)");
            } else {
                if (kotlin.text.StringsKt__StringsKt.W(p14)) {
                    p14 = 0;
                }
                if (p14 == 0) {
                }
            }
            String v7 = this.getString(com.yunke.home.R$string.text_ok);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "getString(...)");
            v0_1.d(new com.yunke.home.ui.dialog.CommonDialog(v2, v3, p14, 0, 0, v7, 0, 0, 0, 464, 0)).J();
            return;
        } else {
            return;
        }
    }

    private final void m0()
    {
        if (!this.d) {
            com.android.lib.base.utils.l v0_3;
            com.android.lib.base.utils.l v0_23 = ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPhone.getText();
            android.content.Context v1_1 = 0;
            if (v0_23 == null) {
                v0_3 = 0;
            } else {
                com.android.lib.base.utils.l v0_2 = v0_23.toString();
                if (v0_2 == null) {
                } else {
                    v0_3 = kotlin.text.StringsKt__StringsKt.T0(v0_2).toString();
                }
            }
            String v5;
            if (v0_3 != null) {
                v5 = v0_3;
            } else {
                v5 = "";
            }
            if (this.Y(v5)) {
                com.android.lib.base.utils.l v0_11;
                com.android.lib.base.utils.l v0_10 = ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPassword.getText();
                if (v0_10 == null) {
                    v0_11 = 0;
                } else {
                    v0_11 = v0_10.toString();
                }
                android.content.Context v7;
                if (v0_11 != null) {
                    v7 = v0_11;
                } else {
                    v7 = "";
                }
                com.android.lib.base.utils.l v0_16 = ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etCode.getText();
                if (v0_16 != null) {
                    com.android.lib.base.utils.l v0_17 = v0_16.toString();
                    if (v0_17 != null) {
                        v1_1 = kotlin.text.StringsKt__StringsKt.T0(v0_17).toString();
                    }
                }
                String v6;
                if (v1_1 != null) {
                    v6 = v1_1;
                } else {
                    v6 = "";
                }
                if (!this.c) {
                    if (v7.length() == 0) {
                        android.content.Context v1_2 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                        String v14_3 = this.getString(com.yunke.home.R$string.login_password_invalid);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "getString(...)");
                        com.android.lib.base.utils.l.a.d(v1_2, v14_3);
                        return;
                    }
                } else {
                    if (v6.length() == 0) {
                        android.content.Context v1_4 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                        String v14_1 = this.getString(com.yunke.home.R$string.login_code_invalid);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "getString(...)");
                        com.android.lib.base.utils.l.a.d(v1_4, v14_1);
                        return;
                    }
                }
                this.showLoadingDialog();
                com.android.lib.base.utils.l v0_25 = this.getViewLifecycleOwner();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_25), 0, 0, new com.yunke.home.ui.unlogin.UnLoginFragment$submit$1(this, v5, v6, v7, 0), 3, 0);
                return;
            } else {
                android.content.Context v1_0 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
                String v14_2 = this.getString(com.yunke.home.R$string.login_phone_invalid);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "getString(...)");
                com.android.lib.base.utils.l.a.d(v1_0, v14_2);
                return;
            }
        } else {
            this.p0();
            return;
        }
    }

    private final void n0()
    {
        this.X().A().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.unlogin.UnLoginFragment$a(new com.yunke.home.ui.unlogin.UnLoginFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.X().z();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.unlogin.UnLoginFragment$a v4_1 = new com.yunke.home.ui.unlogin.UnLoginFragment$a;
        v4_1(new com.yunke.home.ui.unlogin.UnLoginFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.unlogin.UnLoginFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.c0(p0, p1);
        return;
    }

    public final void T(com.yunke.base.model.account.SmsLoginResponse p12, String p13)
    {
        String v0_0 = p12.getTicket();
        String v1_0 = p12.getCompanies();
        if ((p12.getNeedSelectCompany()) && ((v0_0 != null) && ((!kotlin.text.StringsKt__StringsKt.W(v0_0)) && ((v1_0 != null) && (!v1_0.isEmpty()))))) {
            this.dismissLoadingDialog();
            com.yunke.home.ui.MainViewModel v2_1 = this.X();
            String v12_1 = p12.getPhone();
            if (v12_1 != null) {
                p13 = v12_1;
            }
            v2_1.L(new com.yunke.home.ui.MainViewModel$a(v0_0, v1_0, p13, this.c));
            return;
        } else {
            String v5 = p12.getToken();
            if ((v5 != null) && (!kotlin.text.StringsKt__StringsKt.W(v5))) {
                com.yunke.base.data.d v4 = com.yunke.base.data.d.a;
                String v0_2 = p12.getUserId();
                if (v0_2 == null) {
                    v0_2 = "";
                }
                String v8;
                String v6 = v0_2;
                String v7 = p12.getName();
                String v0_3 = p12.getPhone();
                if (v0_3 != null) {
                    v8 = v0_3;
                } else {
                    v8 = p13;
                }
                v4.A(v5, v6, v7, v8, p12.getCompanyCode(), p12.getCompanyName());
                v4.C(p12.getSessionId(), "sms");
                v4.v();
                this.X().J();
                return;
            } else {
                String v0_4 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                String v12_3 = p12.getMessage();
                if (v12_3 == null) {
                    v12_3 = this.getString(com.yunke.home.R$string.login_failed);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "getString(...)");
                }
                com.android.lib.base.utils.l.a.d(v0_4, v12_3);
                return;
            }
        }
    }

    public final void U()
    {
        int v0_0 = this.h;
        if (v0_0 != 0) {
            v0_0.p();
        }
        this.h = 0;
        return;
    }

    public final String V(com.yunke.base.model.UserInfo p3)
    {
        boolean v0_0 = p3.getPhone();
        if (!v0_0) {
            v0_0 = "";
        }
        if (kotlin.text.StringsKt__StringsKt.W(v0_0)) {
            int v3_1 = p3.getUserName();
            if (v3_1 != 0) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_1)) {
                    v3_1 = 0;
                }
                if (v3_1 != 0) {
                    return v3_1;
                }
            }
            String v2_1 = this.getString(com.yunke.home.R$string.login_workbench_account);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
            return v2_1;
        } else {
            return v0_0;
        }
    }

    public final com.yunke.home.data.HomeRepository W()
    {
        return ((com.yunke.home.data.HomeRepository) this.b.getValue());
    }

    public final boolean Y(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^1\\d{10}$");
        return v1_0.matches(p2);
    }

    public final void Z()
    {
        int v0_0 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_0), 0, 0, new com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1(this, 0), 3, 0);
        return;
    }

    public final Object a0(String p5, String p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment$login$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.unlogin.UnLoginFragment$login$1)) {
            v0_2 = new com.yunke.home.ui.unlogin.UnLoginFragment$login$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.unlogin.UnLoginFragment$login$1) p7);
            Object v1_2 = ((com.yunke.home.ui.unlogin.UnLoginFragment$login$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.unlogin.UnLoginFragment$login$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.base.model.account.SmsLoginResponse v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            com.yunke.base.model.account.SmsLoginResponse v7_2 = this.W();
            v0_2.L$0 = p5;
            v0_2.L$1 = this;
            v0_2.label = 1;
            v7_1 = v7_2.r0(p5, p6, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                this = ((com.yunke.home.ui.unlogin.UnLoginFragment) v0_2.L$1);
                p5 = ((String) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        this.T(((com.yunke.base.model.account.SmsLoginResponse) v7_1), p5);
        return kotlin.l.a;
    }

    public final Object f0(String p5, String p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1)) {
            v0_2 = new com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1) p7);
            Object v1_2 = ((com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.unlogin.UnLoginFragment$passwordLogin$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.base.model.account.SmsLoginResponse v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            com.yunke.base.model.account.SmsLoginResponse v7_2 = this.W();
            v0_2.L$0 = p5;
            v0_2.L$1 = this;
            v0_2.label = 1;
            v7_1 = v7_2.i0(p5, p6, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                this = ((com.yunke.home.ui.unlogin.UnLoginFragment) v0_2.L$1);
                p5 = ((String) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        this.T(((com.yunke.base.model.account.SmsLoginResponse) v7_1), p5);
        return kotlin.l.a;
    }

    public final void g0(com.yunke.home.ui.MainViewModel$a p9, com.yunke.base.model.account.CompanyOption p10)
    {
        String v10_1 = p10.getCompanyCode();
        if ((v10_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v10_1))) {
            this.showLoadingDialog();
            int v0_2 = this.getViewLifecycleOwner();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_2), 0, 0, new com.yunke.home.ui.unlogin.UnLoginFragment$selectCompany$1(this, p9, v10_1, 0), 3, 0);
        }
        return;
    }

    public final void h0()
    {
        if (this.f) {
            com.android.lib.base.utils.l v0_2;
            com.android.lib.base.utils.l v0_8 = ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPhone.getText();
            if (v0_8 == null) {
                v0_2 = 0;
            } else {
                com.android.lib.base.utils.l v0_1 = v0_8.toString();
                if (v0_1 == null) {
                } else {
                    v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_1).toString();
                }
            }
            if (v0_2 == null) {
                v0_2 = "";
            }
            if (this.Y(v0_2)) {
                this.f = 0;
                androidx.lifecycle.LifecycleOwner v2_2 = this.getViewLifecycleOwner();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v2_2), 0, 0, new com.yunke.home.ui.unlogin.UnLoginFragment$sendCode$1(this, v0_2, 0), 3, 0);
                return;
            } else {
                android.content.Context v1_0 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
                String v10_1 = this.getString(com.yunke.home.R$string.login_phone_invalid);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "getString(...)");
                com.android.lib.base.utils.l.a.d(v1_0, v10_1);
                return;
            }
        } else {
            return;
        }
    }

    public final void j0(com.yunke.home.ui.MainViewModel$a p4)
    {
        this.dismissLoadingDialog();
        com.yunke.home.ui.unlogin.UnLoginFragment$showCompanyDialog$2 v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment v0_1 = new com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment(v1_3, p4.a());
        v0_1.V(new com.yunke.home.ui.unlogin.UnLoginFragment$showCompanyDialog$1(this, p4));
        v0_1.W(new com.yunke.home.ui.unlogin.UnLoginFragment$showCompanyDialog$2(this, p4));
        this.h = v0_1;
        com.lxj.xpopup.core.BasePopupView v3_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v3_2).j(v3_2).p(v3_2).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void k0()
    {
        android.widget.TextView v0_0 = this.e;
        if (v0_0 != null) {
            this.d = 1;
            this.c = 0;
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvWorkbenchPhone.setText(this.V(v0_0));
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvWorkbenchPhone.setVisibility(0);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPhone.setVisibility(8);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPassword.setVisibility(8);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etCode.setVisibility(8);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSendCode.setVisibility(8);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchType.setVisibility(4);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchWorkbench.setText(this.getString(com.yunke.home.R$string.login_switch_other_account));
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchWorkbench.setVisibility(0);
            ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvBtn.setText(this.getString(com.yunke.home.R$string.login_btn_workbench));
            return;
        } else {
            return;
        }
    }

    public final void l0()
    {
        kotlinx.coroutines.u1 v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v0_2 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getViewLifecycleOwner(...)");
        this.g = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_2), 0, 0, new com.yunke.home.ui.unlogin.UnLoginFragment$startCountdown$1(this, 0), 3, 0);
        return;
    }

    public final void o0(boolean p4)
    {
        boolean v2_3;
        this.d = 0;
        this.c = p4;
        String v1_0 = 8;
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvWorkbenchPhone.setVisibility(8);
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).etPhone.setVisibility(0);
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchWorkbench.setText(this.getString(com.yunke.home.R$string.login_switch_workbench));
        android.widget.TextView v4_7 = this.getVb();
        if (this.e == null) {
            v2_3 = 8;
        } else {
            v2_3 = 0;
        }
        boolean v2_5;
        ((com.yunke.home.databinding.ActivitySplashBinding) v4_7).tvSwitchWorkbench.setVisibility(v2_3);
        android.widget.TextView v4_10 = this.getVb();
        if (!this.c) {
            v2_5 = 0;
        } else {
            v2_5 = 8;
        }
        boolean v2_7;
        ((com.yunke.home.databinding.ActivitySplashBinding) v4_10).etPassword.setVisibility(v2_5);
        android.widget.TextView v4_14 = this.getVb();
        if (!this.c) {
            v2_7 = 8;
        } else {
            v2_7 = 0;
        }
        ((com.yunke.home.databinding.ActivitySplashBinding) v4_14).etCode.setVisibility(v2_7);
        android.widget.TextView v4_18 = this.getVb();
        if (this.c) {
            v1_0 = 0;
        }
        int v0_2;
        ((com.yunke.home.databinding.ActivitySplashBinding) v4_18).tvSendCode.setVisibility(v1_0);
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvBtn.setText(this.getString(com.yunke.home.R$string.login_btn_login));
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchType.setVisibility(0);
        if (!this.c) {
            v0_2 = com.yunke.home.R$string.login_switch_to_code;
        } else {
            v0_2 = com.yunke.home.R$string.login_switch_to_password;
        }
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchType.setText(this.getString(v0_2));
        return;
    }

    public void onDestroyView()
    {
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.g = 0;
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment v0_1 = this.h;
        if (v0_1 != null) {
            v0_1.p();
        }
        this.h = 0;
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.n0();
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchType.setOnClickListener(new com.yunke.home.ui.unlogin.e(this));
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSwitchWorkbench.setOnClickListener(new com.yunke.home.ui.unlogin.f(this));
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).tvSendCode.setOnClickListener(new com.yunke.home.ui.unlogin.g(this));
        ((com.yunke.home.databinding.ActivitySplashBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.unlogin.h(this));
        this.o0(0);
        this.Z();
        return;
    }

    public final void p0()
    {
        if (this.e != null) {
            com.yunke.base.data.d v0_1 = com.yunke.base.data.d.a;
            v0_1.w();
            v0_1.v();
            this.X().J();
            return;
        } else {
            return;
        }
    }
}
