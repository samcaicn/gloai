package com.yunke.helper.ui.testDeadPowder;
public final class WechatTestDeadPowderSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding a;
    private int b;
    private final int c;
    private int d;

    static WechatTestDeadPowderSettingActivity()
    {
        return;
    }

    public WechatTestDeadPowderSettingActivity()
    {
        this.c = 100;
        this.d = 5;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.app.Activity p1, com.google.android.material.appbar.AppBarLayout p2, int p3)
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.Y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.c0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.a0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.d0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.b0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding O(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int P(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void Q(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.widget.TextView p1)
    {
        p0.g0(p1);
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, java.util.List p1)
    {
        p0.j0(p1);
        return;
    }

    private final void V()
    {
        com.lxj.xpopup.core.BasePopupView v0_5 = com.yunke.common.utils.b0.h("key_zf_detection_dead_powder_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.OperationCacheEntity));
            android.widget.TextView v1_5 = this.a;
            String v2_0 = 0;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            v1_5.switch1.setChecked(v0_2.isFirstPhoto());
            this.e0();
            android.widget.TextView v1_8 = this.a;
            if (v1_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_8 = 0;
            }
            v1_8.switchLab.setChecked(v0_2.isAddLab());
            android.widget.TextView v1_10 = this.a;
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            v1_10.switchRemark.setChecked(v0_2.isRemark());
            android.widget.TextView v1_12 = v0_2.getEnd();
            this.d = v1_12;
            if (v1_12 > null) {
                android.widget.TextView v1_13 = this.a;
                if (v1_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_13 = 0;
                }
                android.widget.TextView v1_15 = v1_13.tvCount;
                String v6_7 = String.format("%s个", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.d)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "format(format, *args)");
                v1_15.setText(v6_7);
            }
            if (!android.text.TextUtils.isEmpty(v0_2.getLabel())) {
                android.widget.TextView v1_18 = this.a;
                if (v1_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_18 = 0;
                }
                v1_18.textView9.setText(v0_2.getLabel());
                android.widget.TextView v1_21 = this.a;
                if (v1_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_21 = 0;
                }
                v1_21.rlChooseLabel.setVisibility(0);
            }
            android.widget.TextView v1_25 = android.text.TextUtils.isEmpty(v0_2.getLabel());
            String v6_10 = this.a;
            if (v6_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_10 = 0;
            }
            v6_10.switch2.setChecked((v1_25 ^ 1));
            android.widget.TextView v1_27 = v0_2.getAddStartIndex();
            if (!android.text.TextUtils.isEmpty(v1_27)) {
                android.widget.TextView v1_1;
                if (kotlin.jvm.internal.Intrinsics.areEqual("0", v1_27)) {
                    v1_1 = 1;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_27, "addStartIndex");
                    v1_1 = (Integer.parseInt(v1_27) + 1);
                }
                this.b = v1_1;
                android.widget.TextView v1_3 = this.a;
                if (v1_3 != null) {
                    v2_0 = v1_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.TextView v1_4 = v2_0.textView26;
                String v2_5 = String.format("从第%s个微信好友开始检测", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.b)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "format(format, *args)");
                v1_4.setText(v2_5);
            }
            android.widget.TextView v1_6 = v0_2.getmSendList();
            if ((v1_6 != null) && (v1_6.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$initCache$1(v0_2, this, v1_6))).P();
            }
        }
        return;
    }

    private final void W(android.app.Activity p5)
    {
        String v0_2 = com.yunke.common.utils.b0.e("key_zh_dead_powder", 0);
        com.yunke.helper.ui.navigation.AppBarUi v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.appbarUi.a(p5, "无限制", String.valueOf(v0_2), "累计检测");
        return;
    }

    private final void X(android.app.Activity p3)
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.testDeadPowder.a(this, p3));
        return;
    }

    private static final void Y(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p4, android.app.Activity p5, com.google.android.material.appbar.AppBarLayout p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$activity");
        int v0_3 = p4.getWindow();
        v0_3.addFlags(-2147483648);
        v0_3.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v3 = 0;
        if (((int) Math.abs(((double) p7))) != p6.getTotalScrollRange()) {
            v0_3.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_3.getDecorView().setSystemUiVisibility(256);
            com.yunke.view.TitlebarUI v6_5 = p4.a;
            if (v6_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_5 = 0;
            }
            v6_5.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p5, 2131099981));
            com.yunke.view.TitlebarUI v6_7 = p4.a;
            if (v6_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_7 = 0;
            }
            v6_7.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v6_9 = p4.a;
            if (v6_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_9 = 0;
            }
            v6_9.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v4_2 = p4.a;
            if (v4_2 != null) {
                v3 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_3.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_3.getDecorView().setSystemUiVisibility(8192);
            com.yunke.view.TitlebarUI v6_14 = p4.a;
            if (v6_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_14 = 0;
            }
            v6_14.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p5, 2131100671));
            com.yunke.view.TitlebarUI v6_16 = p4.a;
            if (v6_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_16 = 0;
            }
            v6_16.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v6_18 = p4.a;
            if (v6_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_18 = 0;
            }
            v6_18.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p5, 2131100671));
            com.yunke.view.TitlebarUI v4_4 = p4.a;
            if (v4_4 != null) {
                v3 = v4_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void Z()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.d();
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$initTitleBar$1(this));
        return;
    }

    private static final void a0(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "消息检测死粉", "170");
        return;
    }

    private static final void b0(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_1 = 0;
        if (p4 == null) {
            android.widget.RelativeLayout v4_4 = p2.a;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v4_4.rlChooseLabel.setVisibility(8);
            void v2_1 = p2.a;
            if (v2_1 != 0) {
                v3_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_1.textView9.setText("");
            return;
        } else {
            android.widget.RelativeLayout v4_1 = p2.a;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v4_1.rlChooseLabel.setVisibility(0);
            android.widget.RelativeLayout v4_3 = p2.a;
            if (v4_3 != null) {
                v3_1 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (android.text.TextUtils.isEmpty(v3_1.textView9.getText().toString())) {
                p2.h0();
            }
            return;
        }
    }

    private static final void c0(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e0();
        return;
    }

    private static final void d0(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        boolean v1_1 = p0.a;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        if (v1_1.switch2.isChecked()) {
            p0.h0();
        }
        return;
    }

    private final void e0()
    {
        android.widget.RelativeLayout v0_0 = this.a;
        boolean v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.RelativeLayout v0_3 = v0_0.rvRemark;
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v3_3;
        int v4 = 0;
        if (!v3_0.switch1.isChecked()) {
            v3_3 = 0;
        } else {
            v3_3 = 8;
        }
        v0_3.setVisibility(v3_3);
        android.widget.RelativeLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.RelativeLayout v0_2 = v0_1.rvLab;
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v3_4 = this.a;
        if (v3_4 != null) {
            v1_0 = v3_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (v1_0.switch1.isChecked()) {
            v4 = 8;
        }
        v0_2.setVisibility(v4);
        return;
    }

    private final void f0()
    {
        String v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v1_4 = this.a;
        String v2_0 = 0;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v0_1.setFirstPhoto(v1_4.switch1.isChecked());
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v0_1.setAddLab(v1_1.switchLab.isChecked());
        String v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v0_1.setRemark(v1_5.switchRemark.isChecked());
        String v1_8 = this.a;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        String v1_13;
        if (kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始检测", v1_8.textView26.getText().toString())) {
            v1_13 = 0;
        } else {
            v1_13 = (this.b - 1);
        }
        v0_1.setAddStartIndex(String.valueOf(v1_13));
        String v1_16 = this.a;
        if (v1_16 != null) {
            v2_0 = v1_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_1.setLabel(v2_0.textView9.getText().toString());
        v0_1.setEnd(this.d);
        com.yunke.common.utils.b0.s("key_zf_detection_dead_powder_cache", new com.google.gson.Gson().toJson(v0_1));
        String v0_2 = new com.google.gson.Gson().toJson(v0_1);
        String v1_27 = new StringBuilder();
        v1_27.append("检测死粉数据： ");
        v1_27.append(v0_2);
        com.yunke.util.j.c("wxz", v1_27.toString());
        return;
    }

    private final void g0(android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#6FD8CB"));
        android.text.SpannableStringBuilder v1_1 = new android.text.SpannableStringBuilder(p10.getText().toString());
        v1_1.setSpan(v0_1, 2, kotlin.text.StringsKt.indexOf$default(p10.getText().toString(), "个", 0, 0, 6, 0), 34);
        p10.setText(v1_1);
        return;
    }

    private final void h0()
    {
        java.util.LinkedHashSet v4_1 = new java.util.LinkedHashSet();
        java.util.List v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        java.util.List v0_0 = v0_2.textView9.getText();
        if (v0_0 != null) {
            java.util.List v0_1 = v0_0.toString();
            if (v0_1 != null) {
                java.util.ArrayList v5_0;
                if (v0_1.length() <= 0) {
                    v5_0 = 0;
                } else {
                    v5_0 = v0_1;
                }
                if (v5_0 != null) {
                    v4_1.addAll(kotlin.text.StringsKt.split$default(v5_0, new String[] {","}), 0, 0, 6, 0));
                }
            }
        }
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$showSelectLabel$1 v1_1 = "";
        java.util.List v0_6 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        if (v0_6 != null) {
            v1_1 = v0_6;
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        if (v1_1.length() > 0) {
            java.util.List v0_10 = new com.google.gson.Gson().fromJson(v1_1, new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$showSelectLabel$labelList$1$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "Gson().fromJson(\n       … }.type\n                )");
            v5_2.addAll(((java.util.Collection) v0_10));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_2).g(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$showSelectLabel$1(this)).show();
        return;
    }

    private final void j0(java.util.List p14)
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_1 = v0_0.textView9.getText().toString();
        com.yunke.repository.model.WechatTestDeadPowderModel v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        if (!v3_0.switch2.isChecked()) {
            v0_1 = "";
        }
        if (this.d > 0) {
            com.yunke.repository.model.WechatTestDeadPowderModel v3_5 = new com.yunke.repository.model.WechatTestDeadPowderModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v3_5.setLabelStr(v0_1);
            v3_5.setMStartIndex(this.b);
            v3_5.setEndIndex(this.d);
            String v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v3_5.setDel(v0_4.switch1.isChecked());
            String v0_7 = this.a;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v3_5.setAddLab(v0_7.switchLab.isChecked());
            String v0_10 = this.a;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v3_5.setRemark(v0_10.switchRemark.isChecked());
            if ((v3_5.isDel()) || ((v3_5.isAddLab()) || (v3_5.isRemark()))) {
                if ((p14 != null) && (!p14.isEmpty())) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p14, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                    v3_5.setSendList(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p14));
                }
                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$startTask$1(v3_5, 0), "转账检测死粉");
                this.finish();
                return;
            } else {
                com.yunke.helper.util.f.a("打标签或者打备注请选择一个");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("请选择检查数量");
            return;
        }
    }

    public final int U()
    {
        return this.c;
    }

    public final void i0(android.app.Activity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity));
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_0 = this.a;
        com.yunke.helper.ui.testDeadPowder.e v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.llAddCountAll.setOnClickListener(this);
        android.widget.RelativeLayout v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.titlebar.a(this, "转账检测死粉");
        android.widget.RelativeLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.btn.setOnClickListener(this);
        android.widget.RelativeLayout v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.image2.setOnClickListener(this);
        android.widget.RelativeLayout v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.llAddCount.setOnClickListener(this);
        android.widget.RelativeLayout v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.textView26.setOnClickListener(this);
        android.widget.RelativeLayout v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.switch1.setChecked(0);
        this.e0();
        android.widget.RelativeLayout v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.switchLab.setChecked(0);
        android.widget.RelativeLayout v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.switchRemark.setChecked(0);
        android.widget.RelativeLayout v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.rlChooseLabel.setVisibility(8);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.Z();
        this.X(this);
        this.W(this);
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.testDeadPowder.b(this));
        android.widget.RelativeLayout v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.switch2.setOnCheckedChangeListener(new com.yunke.helper.ui.testDeadPowder.c(this));
        android.widget.RelativeLayout v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.switch1.setOnCheckedChangeListener(new com.yunke.helper.ui.testDeadPowder.d(this));
        android.widget.RelativeLayout v0_29 = this.a;
        if (v0_29 != null) {
            v1_0 = v0_29;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rlChooseLabel.setOnClickListener(new com.yunke.helper.ui.testDeadPowder.e(this));
        this.V();
        return;
    }

    public void onClick(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        switch (p3.getId()) {
            case 2131361952:
                this.f0();
                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 1)) {
                    this.j0(0);
                    return;
                } else {
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$onClick$1 v0_2 = String.format("上次检测到第%s个好友", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.b)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(format, *args)");
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", v0_2).f(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$onClick$2(this)).show();
                return;
            case 2131363929:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "数量设置", 0).f(new com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity$onClick$1(this)).show();
                return;
            default:
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…adPowderSettingActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
