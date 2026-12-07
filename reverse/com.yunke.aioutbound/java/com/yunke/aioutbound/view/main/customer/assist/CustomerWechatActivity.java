package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerWechatActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final gy0 Companion = None;
    private static final int REQUEST_SEARCH = 4321;
    private final kotlin.Lazy boundAdapter$delegate;
    private final kotlin.Lazy config$delegate;
    public String customerId;
    private final kotlin.Lazy friendAdapter$delegate;
    private final kotlin.Lazy matchAdapter$delegate;
    private android.animation.ObjectAnimator matchSpin;
    public String mode;
    public String phone;
    private final kotlin.Lazy texts$delegate;
    private l05 unbindTarget;

    static CustomerWechatActivity()
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.Companion = new gy0();
        return;
    }

    public CustomerWechatActivity()
    {
        this.texts$delegate = kotlin.LazyKt.lazy(new fy0(this, 0));
        this.config$delegate = kotlin.LazyKt.lazy(new fy0(this, 1));
        this.boundAdapter$delegate = kotlin.LazyKt.lazy(new fy0(this, 2));
        this.friendAdapter$delegate = kotlin.LazyKt.lazy(new fy0(this, 3));
        this.matchAdapter$delegate = kotlin.LazyKt.lazy(new fy0(this, 4));
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$8(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, n05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.matchAdapter_delegate$lambda$0$0(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, n05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.friendAdapter_delegate$lambda$0$0(p0, p1);
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.pickAccount$lambda$1(p0);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic vs0 F(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.config_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, p05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic q05 H(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.texts_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit I(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, l05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.boundAdapter_delegate$lambda$0$0(p0, p1);
    }

    public static synthetic kotlin.Unit J(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$5(p0);
    }

    public static synthetic kotlin.Unit K(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit L(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    public static synthetic kotlin.Unit M(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit N(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p0, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$7(p0, p1);
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$openSearch(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        p0.openSearch();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p0.viewModel());
    }

    private final void askUnbind(l05 p1)
    {
        this.unbindTarget = p1;
        android.widget.RelativeLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.RelativeLayout v0_3 = v0_2.rlUbind;
            if (v0_3 != null) {
                v0_3.setVisibility(0);
            }
        }
        return;
    }

    private static final m05 boundAdapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p4)
    {
        return new m05(p4.getQy(), new cy0(p4, 10));
    }

    private static final kotlin.Unit boundAdapter_delegate$lambda$0$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, l05 p1)
    {
        p1.getClass();
        p0.askUnbind(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final vs0 config_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1)
    {
        return new vs0(p1);
    }

    private static final o05 friendAdapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p4)
    {
        return new o05(p4.getQy(), new cy0(p4, 1));
    }

    private static final kotlin.Unit friendAdapter_delegate$lambda$0$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p5, n05 p6)
    {
        p6.getClass();
        String v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p5.viewModel());
        if (v0_1 != null) {
            if (!p6.f) {
                p6.h = (p6.h ^ 1);
                androidx.lifecycle.MutableLiveData v1_1 = ((Iterable) v0_1.r);
                q05 v2_1 = new java.util.ArrayList();
                androidx.lifecycle.MutableLiveData v1_2 = v1_1.iterator();
                while (v1_2.hasNext()) {
                    int v3_2 = v1_2.next();
                    if (((n05) v3_2).h) {
                        v2_1.add(v3_2);
                    }
                }
                if (v2_1.size() <= v0_1.e()) {
                    v0_1.e.postValue(v2_1);
                } else {
                    v0_1.getToastLd().postValue(v0_1.m.a(v0_1.e()));
                    p6.h = 0;
                }
                android.widget.RelativeLayout v5_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p5.viewBinding());
                if (v5_2 != null) {
                    android.widget.RelativeLayout v5_3 = v5_2.rlBottom;
                    if (v5_3 != null) {
                        v5_3.setVisibility(0);
                    }
                }
            } else {
                v0_1.getToastLd().postValue(v0_1.m.g);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final m05 getBoundAdapter()
    {
        return ((m05) this.boundAdapter$delegate.getValue());
    }

    private final vs0 getConfig()
    {
        return ((vs0) this.config$delegate.getValue());
    }

    private final o05 getFriendAdapter()
    {
        return ((o05) this.friendAdapter$delegate.getValue());
    }

    private final o05 getMatchAdapter()
    {
        return ((o05) this.matchAdapter$delegate.getValue());
    }

    private final boolean getQy()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.mode, "qywechat");
    }

    private final q05 getTexts()
    {
        return ((q05) this.texts$delegate.getValue());
    }

    public static synthetic o05 l(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.friendAdapter_delegate$lambda$0(p0);
    }

    public static synthetic m05 m(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.boundAdapter_delegate$lambda$0(p0);
    }

    private static final o05 matchAdapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p4)
    {
        return new o05(p4.getQy(), new cy0(p4, 11));
    }

    private static final kotlin.Unit matchAdapter_delegate$lambda$0$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, n05 p1)
    {
        p1.getClass();
        p0.toggleMatch(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$0(p0);
    }

    public static synthetic void o(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$9(p0, p1);
        return;
    }

    private final void onBindDone()
    {
        oy0 v0_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_4 != null) {
            oy0 v0_6 = v0_4.rlShowsuccess;
            if (v0_6 != null) {
                v0_6.setVisibility(8);
            }
        }
        this.setResult(-1);
        oy0 v0_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
        if ((v0_2 == null) || (v0_2.k != 1)) {
            this.finish();
            return;
        } else {
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v7_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
            if (v7_2 != null) {
                oy0 v0_5 = v7_2.l;
                if (v0_5 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new dz0(v7_2, v0_5, 0), 2, 0);
                }
            }
            return;
        }
    }

    private final void openSearch()
    {
        int v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
        if (v0_1 != 0) {
            String v1_4 = v0_1.p;
            if (v1_4 != null) {
                String v1_3;
                com.alibaba.android.arouter.facade.Postcard v9_1 = new android.os.Bundle;
                v9_1();
                v9_1.putString("type", this.mode);
                v9_1.putString("id", this.customerId);
                v9_1.putString("phoneNumber", this.phone);
                v9_1.putString("wechatAccountId", v1_4.a);
                v9_1.putString("wechatCorpId", v1_4.e);
                v9_1.putInt("wechatRemain", v0_1.e());
                String v1_2 = v0_1.l;
                Boolean v3_5 = 0;
                if (v1_2 == null) {
                    v1_3 = 0;
                } else {
                    v1_3 = v1_2.e;
                }
                String v1_6;
                Boolean v4_4 = Boolean.TRUE;
                int v6_0 = -1;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, v4_4)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, Boolean.FALSE)) {
                        v1_6 = -1;
                    } else {
                        v1_6 = 0;
                    }
                } else {
                    v1_6 = 1;
                }
                v9_1.putInt("wechatService", v1_6);
                int v0_2 = v0_1.l;
                if (v0_2 != 0) {
                    v3_5 = v0_2.f;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, v4_4)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_5, Boolean.FALSE)) {
                        v6_0 = 0;
                    }
                } else {
                    v6_0 = 1;
                }
                v9_1.putInt("wechatWeb", v6_0);
                com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CustomerWechatSearchActivity").with(v9_1).navigation(this, 4321);
                return;
            } else {
                if (!this.getQy()) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getTexts().k.concat("！"), 0, 4, 0);
                }
            }
        }
        return;
    }

    public static synthetic o05 p(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.matchAdapter_delegate$lambda$0(p0);
    }

    private final void pickAccount()
    {
        android.widget.RelativeLayout v0_5;
        android.widget.RelativeLayout v0_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.j;
        }
        if (v0_5 == null) {
            v0_5 = kotlin.collections.CollectionsKt.emptyList();
        }
        Boolean v3_1 = v0_5;
        android.widget.RelativeLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.RelativeLayout v0_3 = v0_2.rlWeixinl;
            if ((v0_3 != null) && (!v3_1.isEmpty())) {
                com.yunke.aioutbound.view.main.customer.assist.WechatAccountPopup v1_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
                if (v1_2 != null) {
                    com.yunke.aioutbound.view.main.customer.assist.WechatAccountPopup v1_3 = v1_2.vvXiala;
                    if (v1_3 != null) {
                        v1_3.setSelected(1);
                    }
                }
                com.yunke.aioutbound.view.main.customer.assist.WechatAccountPopup v1_5 = new com.yunke.aioutbound.view.main.customer.assist.WechatAccountPopup(this, v3_1, this.getConfig(), new cy0(this, 0), new fy0(this, 5));
                pd3 v9_1 = new pd3;
                v9_1();
                Boolean v2_2 = Boolean.TRUE;
                v9_1.h = 0;
                v9_1.d = v2_2;
                v9_1.e = 1;
                v9_1.f = 1;
                v9_1.g = 0;
                v9_1.b = v0_3;
                v9_1.c = Boolean.FALSE;
                v9_1.a = v2_2;
                v1_5.a = v9_1;
                v1_5.n();
            }
        }
        return;
    }

    private static final kotlin.Unit pickAccount$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p7, b05 p8)
    {
        p8.getClass();
        kotlin.Unit v7_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p7.viewModel());
        if (v7_2 != null) {
            android.content.SharedPreferences$Editor v0_2 = v7_2.o;
            if (v0_2 != null) {
                android.content.SharedPreferences$Editor v0_3 = v0_2.edit();
                if (v0_3 != null) {
                    String v1_1;
                    if (!v7_2.n) {
                        v1_1 = "selectedWeChat";
                    } else {
                        v1_1 = "selectedQyWeChat";
                    }
                    android.content.SharedPreferences$Editor v0_0 = v0_3.putString(v1_1, p8.a);
                    if (v0_0 != null) {
                        v0_0.apply();
                    }
                }
            }
            v7_2.p = p8;
            v7_2.c.postValue(p8);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new cz0(v7_2, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit pickAccount$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1)
    {
        kotlin.Unit v1_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p1.viewBinding());
        if (v1_2 != null) {
            kotlin.Unit v1_3 = v1_2.vvXiala;
            if (v1_3 != null) {
                v1_3.setSelected(0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, b05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$6(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel p1, java.util.List p2)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$1(p0, p1, p2);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        p0.pickAccount();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p8)
    {
        kotlin.Unit v8_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p8.viewModel());
        if (v8_2 != null) {
            oy0 v0 = v8_2.l;
            if ((v0 != null) && (!v8_2.u)) {
                v8_2.u = 1;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new zy0(v8_2, v0, 0), 2, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p1)
    {
        p1.rlShowsuccess.setVisibility(8);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p1)
    {
        p1.rlFaile.setVisibility(8);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p1)
    {
        p1.rlUbind.setVisibility(8);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$7(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p8, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p9)
    {
        p8.rlUbind.setVisibility(8);
        kotlin.Unit v8_3 = p9.unbindTarget;
        if (v8_3 != null) {
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v9_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p9.viewModel());
            if (v9_2 != null) {
                oy0 v0_1 = v9_2.l;
                if ((v0_1 != null) && (!v9_2.u)) {
                    v9_2.u = 1;
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new fz0(v9_2, v0_1, v8_3, 0), 2, 0);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$8(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p6, com.scwang.smart.refresh.layout.api.RefreshLayout p7)
    {
        p7.getClass();
        androidx.lifecycle.MutableLiveData v6_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p6.viewModel());
        if (v6_3 != null) {
            if (v6_3.p != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new bz0(v6_3, 0), 2, 0);
            } else {
                if (!v6_3.n) {
                    v6_3.getToastLd().postValue(v6_3.m.k.concat("！"));
                }
                v6_3.h.postValue(Boolean.FALSE);
                return;
            }
        }
        return;
    }

    private static final void setListener$lambda$9(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p6, com.scwang.smart.refresh.layout.api.RefreshLayout p7)
    {
        p7.getClass();
        androidx.lifecycle.MutableLiveData v6_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) p6.viewModel());
        if (v6_3 != null) {
            if (v6_3.p != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new yy0(v6_3, 0), 2, 0);
            } else {
                v6_3.h.postValue(Boolean.FALSE);
                return;
            }
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1, Boolean p2)
    {
        p1.showMode(kotlin.jvm.internal.Intrinsics.areEqual(p2, Boolean.TRUE));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p6, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel p7, java.util.List p8)
    {
        if (!p8) {
            p8 = kotlin.collections.CollectionsKt.emptyList();
        }
        Boolean v0_4 = p6.getBoundAdapter();
        v0_4.getClass();
        p8.getClass();
        v0_4.c = p8;
        v0_4.notifyDataSetChanged();
        Boolean v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p6.viewBinding());
        if (v0_1 != null) {
            int v2_2;
            int v4 = 8;
            if ((p6.getQy()) || (p8.size() < 3)) {
                v2_2 = 8;
            } else {
                v2_2 = 0;
            }
            v0_1.rlShangxian.setVisibility(v2_2);
            if (p8.isEmpty()) {
                v4 = 0;
            }
            v0_1.rlEmpty.setVisibility(v4);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.a.getValue(), Boolean.TRUE)) {
                int v7_3;
                if (p7.q.size() >= 3) {
                    v7_3 = 0;
                } else {
                    v7_3 = 1;
                }
                p6.showToolbar(0, v7_3);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, b05 p1)
    {
        p0.showAccount(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p4, java.util.List p5)
    {
        if (!p5) {
            p5 = kotlin.collections.CollectionsKt.emptyList();
        }
        android.widget.LinearLayout v0_3 = p4.getFriendAdapter();
        v0_3.getClass();
        p5.getClass();
        v0_3.c = p5;
        v0_3.notifyDataSetChanged();
        android.widget.LinearLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p4.viewBinding());
        int v1 = 8;
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.shenlanNodatalayout;
            if (v0_2 != null) {
                int v3_1;
                if (!p5.isEmpty()) {
                    v3_1 = 8;
                } else {
                    v3_1 = 0;
                }
                v0_2.setVisibility(v3_1);
            }
        }
        kotlin.Unit v4_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p4.viewBinding());
        if (v4_2 != null) {
            kotlin.Unit v4_3 = v4_2.swipeTarget;
            if (v4_3 != null) {
                if (!p5.isEmpty()) {
                    v1 = 0;
                }
                v4_3.setVisibility(v1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.showPicked(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, String p1)
    {
        p0.showOverlay(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, p05 p1)
    {
        p0.showMatch(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, Boolean p1)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p0.viewBinding());
        if (v1_1 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v1_2 = v1_1.swipeToLoadLayout;
            if (v1_2 != null) {
                v1_2.finishRefresh();
            }
        }
        kotlin.Unit v0_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) p0.viewBinding());
        if (v0_4 != null) {
            kotlin.Unit v0_1 = v0_4.swipeToLoadLayout;
            if (v0_1 != null) {
                v0_1.finishLoadMore();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, Boolean p1)
    {
        p0.onBindDone();
        return kotlin.Unit.INSTANCE;
    }

    private final void setupList(androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$Adapter p4)
    {
        p3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.DividerItemDecoration v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        android.graphics.drawable.Drawable v2_1 = en0.b(this, co3.line_1dp_di);
        if (v2_1 != null) {
            v0_3.setDrawable(v2_1);
        }
        p3.addItemDecoration(v0_3);
        p3.setAdapter(p4);
        return;
    }

    private final void showAccount(b05 p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_1 != null) {
            int v4;
            if (p6 != null) {
                v4 = 0;
            } else {
                v4 = 8;
            }
            v0_1.rlWeixinl.setVisibility(v4);
            if (p6 != null) {
                android.widget.TextView v1_0 = v0_1.ivHead;
                v1_0.getClass();
                iy0.a(v1_0, p6.d);
                String v2_1 = p6.b;
                if (v2_1.length() == 0) {
                    v2_1 = "-";
                }
                v0_1.tvName.setText(v2_1);
                v0_1.tvWechatid.setText("微信号:".concat(this.getConfig().b(p6.c)));
                return;
            } else {
                v0_1.shenlanNodatalayout.setVisibility(0);
                v0_1.swipeTarget.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }

    private final void showMatch(p05 p5)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if ((v0_1 != null) && (p5 != null)) {
            java.util.List v1 = p5.a;
            if (((java.util.Collection) v1).isEmpty()) {
                v0_1.tvTishifile.setText(p5.b);
                v0_1.rlFaile.setVisibility(0);
                return;
            } else {
                android.widget.RelativeLayout v4_3 = this.getMatchAdapter();
                v4_3.getClass();
                v1.getClass();
                v4_3.c = v1;
                v4_3.notifyDataSetChanged();
                v0_1.rlShowsuccess.setVisibility(0);
                return;
            }
        } else {
            return;
        }
    }

    private final void showMode(boolean p6)
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v4_1;
            int v3 = 0;
            if (!p6) {
                v4_1 = 0;
            } else {
                v4_1 = 8;
            }
            int v4_0;
            v0_2.layoutBound.setVisibility(v4_1);
            if (!p6) {
                v4_0 = 8;
            } else {
                v4_0 = 0;
            }
            v0_2.layoutBind.setVisibility(v4_0);
            if (p6) {
                v0_2.rlBottom.setVisibility(8);
                this.showPicked(kotlin.collections.CollectionsKt.emptyList());
            }
            int v0_4 = this.getToolBarView();
            if (v0_4 != 0) {
                int v1_2;
                int v1_1 = this.getTexts();
                if (!p6) {
                    v1_2 = v1_1.c;
                } else {
                    v1_2 = v1_1.b;
                }
                v0_4.setTitleText(v1_2);
            }
            int v0_6 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
            if ((v0_6 != 0) && (v0_6.q.size() < 3)) {
                v3 = 1;
            }
            this.showToolbar(p6, v3);
            return;
        } else {
            return;
        }
    }

    private final void showOverlay(String p4)
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v2;
            if (p4 != null) {
                v2 = 0;
            } else {
                v2 = 8;
            }
            v0_1.rlLoad.setVisibility(v2);
            if (p4 != null) {
                v0_1.tvLoad.setText(p4);
            }
            String v1_1 = this.matchSpin;
            if (v1_1 != null) {
                v1_1.cancel();
            }
            this.matchSpin = 0;
            if ((p4 == null) || (!kotlin.text.StringsKt.q(p4, "匹配"))) {
                v0_1.ivLoad.setRotation(0);
                return;
            } else {
                int v0_3 = new float[2];
                v0_3 = {0, 1135869952};
                android.animation.ObjectAnimator v4_4 = android.animation.ObjectAnimator.ofFloat(v0_1.ivLoad, "rotation", v0_3);
                v4_4.setDuration(2000);
                v4_4.setRepeatCount(-1);
                v4_4.start();
                this.matchSpin = v4_4;
                return;
            }
        } else {
            return;
        }
    }

    private final void showPicked(java.util.List p5)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_1 != null) {
            this.getFriendAdapter().notifyDataSetChanged();
            android.widget.LinearLayout v4_3 = v0_1.tvQuding;
            String v1_2 = p5.size();
            StringBuilder v2_1 = new StringBuilder("确定 (");
            v2_1.append(v1_2);
            v2_1.append(")");
            v4_3.setText(v2_1.toString());
            android.widget.LinearLayout v4_1 = v0_1.llLiner;
            v4_1.getClass();
            iy0.b(v4_1, p5);
            return;
        } else {
            return;
        }
    }

    private final void showToolbar(boolean p4, boolean p5)
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v3_1 = this.getToolBarView();
        if (v3_1 != null) {
            android.view.View v0_1 = v3_1.findViewById(com.yunke.module_base.R$id.tvMenu);
            int v1 = 8;
            if (v0_1 != null) {
                if ((p4) || (p5 == 0)) {
                    int v5_1 = 8;
                } else {
                    v5_1 = 0;
                }
                v0_1.setVisibility(v5_1);
            }
            if (p4) {
                v1 = 0;
            }
            v3_1.setMenuLayoutVisibility(v1);
            return;
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, b05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.pickAccount$lambda$0(p0, p1);
    }

    private static final q05 texts_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1)
    {
        return new q05(p1.getQy());
    }

    private final void toggleMatch(n05 p2)
    {
        if (!p2.g) {
            p2.h = (p2.h ^ 1);
            this.getMatchAdapter().notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity.setListener$lambda$4(p0);
    }

    public void initData()
    {
        oy0 v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_2 != null) {
            android.content.SharedPreferences v1_4 = this.getToolBarView();
            if (v1_4 != null) {
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v1_4, "添加", 0, 0, 6, 0);
            }
            android.content.SharedPreferences v1_1 = this.getToolBarView();
            if (v1_1 != null) {
                v1_1.setAddResource(Integer.valueOf(ep3.bind_search));
            }
            android.content.SharedPreferences v1_2 = this.getToolBarView();
            if (v1_2 != null) {
                v1_2.setSettingResource(0);
            }
            this.showToolbar(0, 0);
            kotlinx.coroutines.CoroutineScope v3_2 = this.getToolBarView();
            if (v3_2 != null) {
                v3_2.setTitleText(this.getTexts().b);
            }
            v0_2.tvYuangong.setText(this.getTexts().d);
            v0_2.tvPipeiLabel.setText(this.getTexts().e);
            v0_2.tvHeaderTitle.setText(this.getTexts().f);
            v0_2.tvHeaderTip.setText(this.getTexts().g);
            v0_2.tvSuu.setText(this.getTexts().h);
            v0_2.tvTiel.setText(this.getTexts().i);
            v0_2.tvEmptyText.setText(this.getTexts().j);
            kotlinx.coroutines.CoroutineScope v3_10 = v0_2.rlList;
            v3_10.getClass();
            this.setupList(v3_10, this.getBoundAdapter());
            kotlinx.coroutines.CoroutineScope v3_11 = v0_2.swipeTarget;
            v3_11.getClass();
            this.setupList(v3_11, this.getFriendAdapter());
            kotlinx.coroutines.CoroutineScope v3_12 = v0_2.rvListSuccess;
            v3_12.getClass();
            this.setupList(v3_12, this.getMatchAdapter());
            v0_2.swipeToLoadLayout.setEnableLoadMore(this.getQy());
            oy0 v0_5 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
            if (v0_5 != null) {
                kotlinx.coroutines.CoroutineScope v3_14 = this.getApplicationContext();
                v3_14.getClass();
                ez0 v6_3 = this.getConfig();
                int v5_2 = this.getQy();
                String v4_0 = this.customerId;
                if (v4_0 == null) {
                    v4_0 = "";
                }
                int v8_0 = this.phone;
                if (v8_0 == 0) {
                    v8_0 = "";
                }
                v6_3.getClass();
                if (v0_5.l == null) {
                    v0_5.n = v5_2;
                    v0_5.m = new q05(v5_2);
                    v0_5.l = new oy0(v5_2, v6_3, v4_0, v8_0, v6_3.a, v6_3.b);
                    v0_5.o = v3_14.getSharedPreferences("customer_wechat", 0);
                }
            }
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v11_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
            if (v11_2 != null) {
                oy0 v0_1 = v11_2.l;
                if (v0_1 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v11_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ez0(v11_2, v0_1, 0), 2, 0);
                }
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p1 == 4321) && (p2 == -1)) {
            this.onBindDone();
        }
        return;
    }

    public void onBackPressed()
    {
        oy0 v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_1 == null) {
            if (v0_1 != null) {
                kotlinx.coroutines.CoroutineDispatcher v2_0 = v0_1.rlUbind;
                if ((v2_0 != null) && (v2_0.getVisibility() == 0)) {
                    com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v7_5 = v0_1.rlUbind;
                    if (v7_5 == null) {
                        return;
                    } else {
                        v7_5.setVisibility(8);
                        return;
                    }
                }
            }
            if (v0_1 != null) {
                kotlinx.coroutines.CoroutineDispatcher v2_2 = v0_1.rlShowsuccess;
                if ((v2_2 != null) && (v2_2.getVisibility() == 0)) {
                    com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v7_4 = v0_1.rlShowsuccess;
                    if (v7_4 == null) {
                        return;
                    } else {
                        v7_4.setVisibility(8);
                        return;
                    }
                }
            }
            if (v0_1 != null) {
                kotlinx.coroutines.CoroutineDispatcher v2_4 = v0_1.rlFaile;
                if ((v2_4 != null) && (v2_4.getVisibility() == 0)) {
                    com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v7_3 = v0_1.rlFaile;
                    if (v7_3 == null) {
                        return;
                    } else {
                        v7_3.setVisibility(8);
                        return;
                    }
                }
            }
            oy0 v0_5;
            oy0 v0_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
            kotlinx.coroutines.CoroutineScope v1_0 = 0;
            if (v0_3 == null) {
                v0_5 = 0;
            } else {
                oy0 v0_4 = v0_3.a;
                if (v0_4 == null) {
                } else {
                    v0_5 = kotlin.jvm.internal.Intrinsics.areEqual(v0_4.getValue(), Boolean.TRUE);
                }
            }
            if (v0_5 != null) {
                oy0 v0_8 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
                if ((v0_8 != null) && (v0_8.k == 1)) {
                    v1_0 = 1;
                }
                if (v1_0 != null) {
                    com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel v7_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
                    if (v7_2 == null) {
                        return;
                    } else {
                        oy0 v0_10 = v7_2.l;
                        if (v0_10 != null) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new dz0(v7_2, v0_10, 0), 2, 0);
                            return;
                        }
                    }
                }
            }
            super.onBackPressed();
            return;
        } else {
            kotlinx.coroutines.CoroutineScope v1_1 = v0_1.rlLoad;
            if ((v1_1 == null) || (v1_1.getVisibility() != 0)) {
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onDestroy()
    {
        int v0_0 = this.matchSpin;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.matchSpin = 0;
        super.onDestroy();
        return;
    }

    public void setListener()
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatBinding) this.viewBinding());
        if (v0_1 != null) {
            ey0 v1_2 = this.getToolBarView();
            if (v1_2 != null) {
                v1_2.setMenuListener(new hy0(this, 0));
            }
            ey0 v1_0 = this.getToolBarView();
            if (v1_0 != null) {
                v1_0.setAddListener(new hy0(this, 1));
            }
            ey0 v1_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
            v1_1.setOnClickListener(v0_1.rlWeixinl, new fy0(this, 6));
            v1_1.setOnClickListener(v0_1.tvPipei, new fy0(this, 7));
            v1_1.setOnClickListener(v0_1.tvQuding, new fy0(this, 8));
            v1_1.setOnClickListener(v0_1.tvSuccess1, new fy0(this, 9));
            v1_1.setOnClickListener(v0_1.tvClose, new dy0(v0_1, 1));
            v1_1.setOnClickListener(v0_1.tvFaile, new dy0(v0_1, 2));
            v1_1.setOnClickListener(v0_1.tvCancel, new dy0(v0_1, 0));
            v1_1.setOnClickListener(v0_1.tvUnbindOk, new l2(13, v0_1, this));
            v0_1.swipeToLoadLayout.setOnRefreshListener(new ey0(this));
            v0_1.swipeToLoadLayout.setOnLoadMoreListener(new ey0(this));
            return;
        } else {
            return;
        }
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.a.observe(this, new z(18, new cy0(this, 2)));
            v0_1.b.observe(this, new z(18, new u(10, this, v0_1)));
            v0_1.c.observe(this, new z(18, new cy0(this, 3)));
            v0_1.d.observe(this, new z(18, new cy0(this, 4)));
            v0_1.e.observe(this, new z(18, new cy0(this, 5)));
            v0_1.f.observe(this, new z(18, new cy0(this, 6)));
            v0_1.g.observe(this, new z(18, new cy0(this, 7)));
            v0_1.h.observe(this, new z(18, new cy0(this, 8)));
            v0_1.i.observe(this, new z(18, new cy0(this, 9)));
            return;
        } else {
            return;
        }
    }
}
