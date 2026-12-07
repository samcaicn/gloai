package com.yunke.helper.ui.window.frag;
public final class WxCustomerInformationFragment extends com.yunke.view.YunkeBaseFragment {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding e;
    private com.yunke.common.net.request.WxCustomerBody f;
    private android.view.View$OnClickListener g;
    private androidx.viewpager.widget.PagerAdapter h;

    static WxCustomerInformationFragment()
    {
        return;
    }

    public WxCustomerInformationFragment()
    {
        this.g = new com.yunke.helper.ui.window.frag.a(this);
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.window.frag.WxCustomerInformationFragment.v(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding q(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.viewpager.widget.PagerAdapter r(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p0)
    {
        return p0.h;
    }

    private final void s()
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.requireContext());
        v0_1.setAdjustMode(1);
        v0_1.setAdapter(new com.yunke.helper.ui.window.frag.WxCustomerInformationFragment$initIndicator$1(this));
        net.lucode.hackware.magicindicator.MagicIndicator v1_1 = this.e;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.tabLayout.setNavigator(v0_1);
        return;
    }

    private final void t()
    {
        androidx.viewpager.widget.ViewPager v1_0 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "childFragmentManager");
        this.h = new com.yunke.helper.ui.window.frag.WxCustomerInformationFragment$MoneyTestAdapter(v1_0);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = this.e;
        com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = v0_1.viewPager;
        com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding v3_0 = this.h;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_0 = 0;
        }
        v0_2.setAdapter(v3_0);
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = v0_3.tabLayout;
        com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding v3_2 = this.e;
        if (v3_2 != null) {
            v2_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        net.lucode.hackware.magicindicator.e.a(v0_4, v2_0.viewPager);
        return;
    }

    private final void u()
    {
        android.widget.TextView v0_17;
        android.widget.TextView v0_0 = this.f;
        String v1_0 = 0;
        if (v0_0 == null) {
            v0_17 = 0;
        } else {
            v0_17 = v0_0.getCustomerWechatRemark();
        }
        if ((v0_17 != null) && (!kotlin.text.StringsKt.isBlank(v0_17))) {
            android.widget.TextView v0_8 = this.e;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            String v5_4;
            android.widget.TextView v0_14 = v0_8.tvRemark;
            String v5_3 = this.f;
            if (v5_3 == null) {
                v5_4 = 0;
            } else {
                v5_4 = v5_3.getCustomerWechatNickname();
            }
            android.widget.TextView v0_16;
            v0_14.setText(v5_4);
            android.widget.TextView v0_15 = this.f;
            if (v0_15 == null) {
                v0_16 = 0;
            } else {
                v0_16 = v0_15.getCustomerWechatRemark();
            }
            if ((v0_16 != null) && (!kotlin.text.StringsKt.isBlank(v0_16))) {
                android.widget.TextView v0_19 = this.e;
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                v0_19.tvWxNickName.setVisibility(0);
                android.widget.TextView v0_21 = this.e;
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_21 = 0;
                }
                String v5_6;
                android.widget.TextView v0_22 = v0_21.tvWxNickName;
                String v5_5 = this.f;
                if (v5_5 == null) {
                    v5_6 = 0;
                } else {
                    v5_6 = v5_5.getCustomerWechatNickname();
                }
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("昵称: ");
                v6_3.append(v5_6);
                v0_22.setText(v6_3.toString());
            } else {
                android.widget.TextView v0_23 = this.e;
                if (v0_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_23 = 0;
                }
                v0_23.tvWxNickName.setVisibility(8);
            }
        } else {
            android.widget.TextView v0_25 = this.e;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            v0_25.tvWxNickName.setVisibility(8);
            android.widget.TextView v0_27 = this.e;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            String v5_9;
            android.widget.TextView v0_28 = v0_27.tvRemark;
            String v5_8 = this.f;
            if (v5_8 == null) {
                v5_9 = 0;
            } else {
                v5_9 = v5_8.getCustomerWechatNickname();
            }
            v0_28.setText(v5_9);
        }
        android.widget.TextView v0_30;
        android.widget.TextView v0_29 = this.f;
        if (v0_29 == null) {
            v0_30 = 0;
        } else {
            v0_30 = v0_29.getCustomerWechatAlias();
        }
        if ((v0_30 != null) && (!kotlin.text.StringsKt.isBlank(v0_30))) {
            android.widget.TextView v0_32 = this.e;
            if (v0_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_32 = 0;
            }
            v0_32.tvWechatId.setVisibility(0);
            android.widget.TextView v0_34 = this.e;
            if (v0_34 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_34 = 0;
            }
            String v5_1;
            android.widget.TextView v0_35 = v0_34.tvWechatId;
            String v5_0 = this.f;
            if (v5_0 == null) {
                v5_1 = 0;
            } else {
                v5_1 = v5_0.getCustomerWechatAlias();
            }
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("微信号: ");
            v6_1.append(v5_1);
            v0_35.setText(v6_1.toString());
        } else {
            android.widget.TextView v0_2 = this.e;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvWechatId.setVisibility(8);
        }
        android.widget.TextView v0_5;
        android.widget.TextView v0_4 = this.f;
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getCustomerWechatArea();
        }
        if ((v0_5 != null) && (!kotlin.text.StringsKt.isBlank(v0_5))) {
            android.widget.TextView v0_7 = this.e;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.tvArea.setVisibility(0);
            android.widget.TextView v0_10 = this.e;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            android.widget.TextView v0_11 = v0_10.tvArea;
            StringBuilder v2_0 = this.f;
            if (v2_0 != null) {
                v1_0 = v2_0.getCustomerWechatArea();
            }
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("地区: ");
            v2_2.append(v1_0);
            v0_11.setText(v2_2.toString());
            return;
        } else {
            android.widget.TextView v0_12 = this.e;
            if (v0_12 != null) {
                v1_0 = v0_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvArea.setVisibility(8);
            return;
        }
    }

    private static final void v(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p2.getId();
        android.widget.ImageView v1_1 = p1.e;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.rlDismiss.getId();
        return;
    }

    private final void w()
    {
        android.widget.ImageView v0_0 = this.e;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.rlDismiss.setOnClickListener(this.g);
        return;
    }

    public void n()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.t();
        this.s();
        this.w();
        return;
    }

    public android.view.View o()
    {
        android.widget.FrameLayout v0_2 = com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        android.widget.FrameLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }

    public void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void weChatInfo(com.yunke.common.net.request.WxCustomerBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        com.yunke.util.GsonUtils.a.d(p2);
        this.f = p2;
        this.u();
        return;
    }
}
