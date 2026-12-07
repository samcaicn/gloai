package com.yunke.helper.ui;
public final class WeWorkAddWeChatFriendActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding a;
    private int b;

    static WeWorkAddWeChatFriendActivity()
    {
        return;
    }

    public WeWorkAddWeChatFriendActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.P(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding K(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int L(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void M(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final void N(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(112)).enqueue(new com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$initCount$1(this, p4));
        return;
    }

    private static final void P(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding v3 = 0;
        if (Math.abs(p6) != p5.getTotalScrollRange()) {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_2.getDecorView().setSystemUiVisibility(256);
            int v5_5 = p4.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v5_5.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131099981));
            int v5_7 = p4.a;
            if (v5_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_7 = 0;
            }
            v5_7.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_9 = p4.a;
            if (v5_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_9 = 0;
            }
            v5_9.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_2.getDecorView().setSystemUiVisibility(8192);
            int v5_15 = p4.a;
            if (v5_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_15 = 0;
            }
            v5_15.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131099986));
            int v5_17 = p4.a;
            if (v5_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_17 = 0;
            }
            v5_17.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_19 = p4.a;
            if (v5_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_19 = 0;
            }
            v5_19.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            com.yunke.view.TitlebarUI v4_3 = p4.a;
            if (v4_3 != null) {
                v3 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void Q()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.d();
        v0_2.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_2.setLeftIvResId(2131232111);
        return;
    }

    public final void O()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.h8(this));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "添加微信客户");
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.textView.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.textView2.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.textView3.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.textView4.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.llAddTime.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvAddCount.setOnClickListener(this);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.btn.setOnClickListener(this);
        this.Q();
        this.O();
        this.N(this);
        android.widget.TextView v0_16 = com.yunke.common.utils.b0.e("key_wework_add_wechat_friend", 0);
        if (v0_16 > null) {
            this.b = (v0_16 + 1);
            android.widget.TextView v0_19 = this.a;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            android.widget.TextView v0_20 = v0_19.tvAddCount;
            String v4_0 = this.b;
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("从第");
            v5_1.append(v4_0);
            v5_1.append("个通讯录好友开始添加");
            v0_20.setText(v5_1.toString());
            android.widget.TextView v0_21 = this.a;
            if (v0_21 != null) {
                v1 = v0_21;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvAddCount.setSelected(1);
        }
        return;
    }

    public void onClick(android.view.View p5)
    {
        String v1_0;
        com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$onClick$3 v0_0 = 0;
        if (p5 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p5.getId());
        }
        if (((v1_0 == null) || (v1_0.intValue() != 2131364822)) && (((v1_0 == null) || (v1_0.intValue() != 2131364828)) && (((v1_0 == null) || (v1_0.intValue() != 2131364835)) && ((v1_0 == null) || (v1_0.intValue() != 2131364839))))) {
            if ((v1_0 == null) || (v1_0.intValue() != 2131363931)) {
                if ((v1_0 == null) || (v1_0.intValue() != 2131364972)) {
                    if ((v1_0 != null) && ((v1_0.intValue() == 2131361952) && (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 0)))) {
                        com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$onClick$3(this), "添加微信好友");
                    }
                    return;
                } else {
                    new com.yunke.helper.ui.SelectAddCountDialog(this, "设置加人起点", "加人起点设置").f(new com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$onClick$2(this)).show();
                    return;
                }
            } else {
                new com.yunke.helper.ui.SelectAddCountDialog(this, "加人间隔时间", "设置加人间隔时间").f(new com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$onClick$1(this)).show();
                return;
            }
        } else {
            String v1_1 = this.a;
            if (v1_1 != null) {
                v0_0 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.helper.ui.WeWorkAddWeChatFriendActivity$onClick$3 v0_1 = v0_0.etVerify;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5, "null cannot be cast to non-null type android.widget.TextView");
            v0_1.setText(((android.widget.TextView) p5).getText().toString());
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…AddWeChatFriendActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
