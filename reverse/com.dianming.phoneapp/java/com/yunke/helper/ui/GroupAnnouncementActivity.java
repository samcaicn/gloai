package com.yunke.helper.ui;
public final class GroupAnnouncementActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private int e;
    private int f;
    private java.util.List g;

    static GroupAnnouncementActivity()
    {
        return;
    }

    public GroupAnnouncementActivity()
    {
        this.f = 10;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupAnnouncementActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.GroupAnnouncementActivity.X(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.GroupAnnouncementActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.GroupAnnouncementActivity.a0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.GroupAnnouncementActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.GroupAnnouncementActivity.b0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.GroupAnnouncementActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.GroupAnnouncementActivity.c0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding N(com.yunke.helper.ui.GroupAnnouncementActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.GroupAnnouncementActivity p0)
    {
        return p0.d0();
    }

    public static final synthetic void P(com.yunke.helper.ui.GroupAnnouncementActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.GroupAnnouncementActivity p0, java.util.List p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.GroupAnnouncementActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.GroupAnnouncementActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.GroupAnnouncementActivity p0)
    {
        p0.h0();
        return;
    }

    private final void U(com.yunke.common.net.entity.OperationCacheEntity p7)
    {
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etVerify.setText(p7.getMessage());
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvCount.setText(p7.getAddCount());
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvIndex.setText(p7.getAddStartIndex());
        android.widget.TextView v0_13 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
        android.widget.TextView v0_14 = v0_13.iterator();
        while (v0_14.hasNext()) {
            int v3_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_14.next());
            v3_1.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7.getLabelType(), v3_1.getContentDescription()));
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getLabelType(), "1")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7.getLabelType(), "2")) {
                android.widget.TextView v0_19 = this.a;
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                v0_19.settingLabel.setVisibility(0);
                android.widget.TextView v0_21 = this.a;
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_21 = 0;
                }
                v0_21.textView32.setVisibility(8);
                android.widget.TextView v0_23 = this.a;
                if (v0_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_23 = 0;
                }
                v0_23.textView31.setVisibility(0);
                android.widget.TextView v0_26 = this.a;
                if (v0_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_26 = 0;
                }
                v0_26.textView33.setVisibility(8);
                android.widget.TextView v0_28 = this.a;
                if (v0_28 != null) {
                    v1_0 = v0_28;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_0.textView31.setText(p7.getSplit());
            }
        } else {
            android.widget.TextView v0_30 = this.a;
            if (v0_30 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_30 = 0;
            }
            v0_30.settingLabel.setVisibility(0);
            android.widget.TextView v0_32 = this.a;
            if (v0_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_32 = 0;
            }
            v0_32.textView32.setVisibility(0);
            android.widget.TextView v0_34 = this.a;
            if (v0_34 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_34 = 0;
            }
            v0_34.textView31.setVisibility(8);
            android.widget.TextView v0_2 = this.a;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.textView32.setText(p7.getSplit());
            android.widget.TextView v0_4 = this.a;
            if (v0_4 != null) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.textView33.setVisibility(8);
        }
        this.g = p7.getmSendList();
        new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.GroupAnnouncementActivity$initCache$1(this))).P();
        return;
    }

    private final void V(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(144)).enqueue(new com.yunke.helper.ui.GroupAnnouncementActivity$initCount$1(this, p4));
        return;
    }

    private static final void X(com.yunke.helper.ui.GroupAnnouncementActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding v3 = 0;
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
            v5_15.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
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

    private final void Y()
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
        v0_2.setRightText("视频教程");
        v0_2.setTitleClickListener(new com.yunke.helper.ui.GroupAnnouncementActivity$initTitleBar$1$1(this));
        return;
    }

    private final void Z()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(144).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.GroupAnnouncementActivity$initType$1(this));
        }
        return;
    }

    private static final void a0(com.yunke.helper.ui.GroupAnnouncementActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvIndex;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvIndex");
        p2.e0(v3_3, "发送起点", "设置发送起点");
        return;
    }

    private static final void b0(com.yunke.helper.ui.GroupAnnouncementActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvCount");
        p2.e0(v3_3, "执行个数", "设置执行个数");
        return;
    }

    private static final void c0(com.yunke.helper.ui.GroupAnnouncementActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "群发公告", "144");
        return;
    }

    private final String d0()
    {
        String v0_0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void e0(android.widget.TextView p2, String p3, String p4)
    {
        new com.yunke.helper.ui.SelectAddCountDialog(this, p3, p4).f(new com.yunke.helper.ui.GroupAnnouncementActivity$setCountView$1(p2)).show();
        return;
    }

    private final void f0()
    {
        String v3_4;
        String v0_0 = this.d0();
        String v1_0 = 0;
        if (v0_0 == null) {
            v3_4 = "";
        } else {
            switch (v0_0.hashCode()) {
                case 48:
                    v0_0.equals("0");
                    break;
                case 49:
                    if (v0_0.equals("1")) {
                        String v3_7 = this.a;
                        if (v3_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_7 = 0;
                        }
                        v3_4 = v3_7.textView32.getText().toString();
                    }
                    break;
                case 50:
                    if (v0_0.equals("2")) {
                        String v3_1 = this.a;
                        if (v3_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_1 = 0;
                        }
                        v3_4 = v3_1.textView31.getText().toString();
                    }
                    break;
                default:
            }
        }
        com.yunke.common.net.entity.OperationCacheEntity v4_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v4_1.setMessage(v5_0.etVerify.getText().toString());
        v4_1.setLabelType(v0_0);
        v4_1.setSplit(v3_4);
        String v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v4_1.setAddCount(v0_1.tvCount.getText().toString());
        String v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.setAddStartIndex(v1_0.tvIndex.getText().toString());
        com.yunke.common.utils.b0.s("key_group_announcement_setting", com.yunke.util.GsonUtils.a.d(v4_1));
        return;
    }

    private final void g0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.GroupAnnouncementActivity$showSelectLabel$2 v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.d0())) {
            com.yunke.helper.ui.SelectLabel2Dialog v0_0 = this.a;
            if (v0_0 != null) {
                v1_0 = v0_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_3 = v1_0.textView31.getText().toString();
        } else {
            com.yunke.helper.ui.SelectLabel2Dialog v0_4 = this.a;
            if (v0_4 != null) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_3 = v1_0.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.helper.ui.GroupAnnouncementActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.GroupAnnouncementActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.GroupAnnouncementActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void h0()
    {
        if (com.yunke.helper.f0.a()) {
            if (!com.yunke.common.utils.b0.n()) {
                int v1_0 = this.c;
                if ((v1_0 != 1) || (this.d == 0)) {
                    if (v1_0 != 2) {
                        if ((v1_0 != 0) && (this.d != 0)) {
                            return;
                        } else {
                            new com.yunke.helper.r0(this).show();
                            return;
                        }
                    } else {
                        new com.yunke.helper.s0(this, 0, 144).show();
                        return;
                    }
                }
            }
            int v1_1 = this.a;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_1.etVerify.getText().toString()).toString())) {
                com.yunke.common.utils.f.c(this);
                int v1_25 = this.a;
                if (v1_25 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_25 = 0;
                }
                int v6;
                int v5_2;
                if (!v1_25.switchButton.isChecked()) {
                    v5_2 = 10;
                    v6 = 1;
                } else {
                    int v1_28 = this.e;
                    if (v1_28 <= 0) {
                        v1_28 = 1;
                    }
                    v5_2 = this.f;
                    v6 = v1_28;
                }
                int v7 = v5_2;
                int v5_4 = new StringBuilder();
                v5_4.append("-----start");
                v5_4.append(v6);
                v5_4.append("--------end");
                v5_4.append(v7);
                com.yunke.util.LogUtils.a.c(v5_4.toString());
                int v1_6 = 0;
                String v2_0 = this.d0();
                int v5_0 = 0;
                java.util.ArrayList v3_4 = new java.util.ArrayList();
                if (v2_0 != null) {
                    switch (v2_0.hashCode()) {
                        case 48:
                            v2_0.equals("0");
                        case 49:
                            if (v2_0.equals("1")) {
                                java.util.List v8_0 = this.a;
                                if (v8_0 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_0 = 0;
                                }
                                v3_4.addAll(kotlin.text.StringsKt.split$default(v8_0.textView32.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                            }
                            break;
                        case 50:
                            if (v2_0.equals("2")) {
                                java.util.List v8_21 = this.a;
                                if (v8_21 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_21 = 0;
                                }
                                v3_4.addAll(kotlin.text.StringsKt.split$default(v8_21.textView31.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                            }
                            break;
                        default:
                    }
                }
                java.util.List v8_5 = this.a;
                if (v8_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_5 = 0;
                }
                java.util.List v8_10;
                if (Integer.parseInt(v8_5.tvIndex.getText().toString()) <= 0) {
                    v8_10 = 0;
                } else {
                    java.util.List v8_11 = this.a;
                    if (v8_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_11 = 0;
                    }
                    v8_10 = Integer.parseInt(v8_11.tvIndex.getText().toString());
                }
                com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding v11_0 = this.a;
                if (v11_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v11_0 = 0;
                }
                if (Integer.parseInt(v11_0.tvCount.getText().toString()) > 0) {
                    int v1_2 = this.a;
                    if (v1_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_2 = 0;
                    }
                    v1_6 = Integer.parseInt(v1_2.tvCount.getText().toString());
                }
                void v0_1 = this.f0();
                com.yunke.common.utils.f.a();
                com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding v11_5 = v0_1.a;
                if (v11_5 != null) {
                    v5_0 = v11_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (com.yunke.helper.task.m4.C3(v0_1, v5_0.etVerify.getText().toString(), v2_0, v3_4, v8_10, v1_6, v6, v7, v0_1.g)) {
                    if ((!com.yunke.common.utils.b0.n()) && (v0_1.c == 1)) {
                        com.yunke.helper.task.data.b0.b(144, v0_1.d);
                    }
                    v0_1.finish();
                }
            } else {
                com.yunke.helper.util.f.a("请设置群发公告");
                return;
            }
        }
        return;
    }

    public final void W()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.y3(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        com.yunke.common.net.entity.OperationCacheEntity v0_7 = this.a;
        Class v2_0 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.titleBar.a(this, "群发公告");
        this.Y();
        this.W();
        this.Z();
        this.V(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.btn.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_14 = new java.util.ArrayList();
        this.b = v0_14;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v0_14.add(v4_1.clAllGroup);
        com.yunke.common.net.entity.OperationCacheEntity v0_15 = this.b;
        if (v0_15 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v0_15.add(v4_3.clFriendGroup);
        }
        com.yunke.common.net.entity.OperationCacheEntity v0_17 = this.b;
        if (v0_17 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v0_17.add(v4_5.clNoFriendLabel);
        }
        com.yunke.common.net.entity.OperationCacheEntity v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.clAllGroup.setSelected(1);
        com.yunke.common.net.entity.OperationCacheEntity v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.clAllGroup.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.clFriendGroup.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.clNoFriendLabel.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.settingLabel.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.clSleep.setOnClickListener(this);
        com.yunke.common.net.entity.OperationCacheEntity v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.switchButton.setChecked(1);
        com.yunke.common.net.entity.OperationCacheEntity v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.clIndex.setOnClickListener(new com.yunke.helper.ui.z3(this));
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clCount.setOnClickListener(new com.yunke.helper.ui.a4(this));
        com.yunke.common.net.entity.OperationCacheEntity v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.settingLabel.setVisibility(8);
        com.yunke.common.net.entity.OperationCacheEntity v0_6 = com.yunke.common.utils.b0.h("key_group_announcement_setting", "");
        String v1_4 = this.a;
        if (v1_4 != null) {
            v2_0 = v1_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.tvVideo.setOnClickListener(new com.yunke.helper.ui.b4(this));
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.yunke.common.net.entity.OperationCacheEntity v0_9 = com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            this.U(((com.yunke.common.net.entity.OperationCacheEntity) v0_9));
        }
        return;
    }

    public void onClick(android.view.View p7)
    {
        com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_0;
        com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding v0_0 = 0;
        if (p7 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p7.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.settingLabel.getId();
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            int v2_7 = this.a;
            if (v2_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_7 = 0;
            }
            int v2_9 = v2_7.clAllGroup.getId();
            if ((v1_0 == null) || (v1_0.intValue() != v2_9)) {
                int v2_10 = this.a;
                if (v2_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_10 = 0;
                }
                int v2_12 = v2_10.clFriendGroup.getId();
                if ((v1_0 == null) || (v1_0.intValue() != v2_12)) {
                    int v2_13 = this.a;
                    if (v2_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_13 = 0;
                    }
                    int v2_15 = v2_13.clNoFriendLabel.getId();
                    if ((v1_0 == null) || (v1_0.intValue() != v2_15)) {
                        android.widget.TextView v7_31 = this.a;
                        if (v7_31 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_31 = 0;
                        }
                        android.widget.TextView v7_33 = v7_31.clSleep.getId();
                        if ((v1_0 == null) || (v1_0.intValue() != v7_33)) {
                            android.widget.TextView v7_37 = this.a;
                            if (v7_37 != null) {
                                v0_0 = v7_37;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            android.widget.TextView v7_39 = v0_0.btn.getId();
                            if ((v1_0 != null) && (v1_0.intValue() == v7_39)) {
                                this.h0();
                            }
                        } else {
                            new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.SelectorTimeDialog(this, this.e, this.f).Y(new com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1(this))).P();
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_5 = this.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                        com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_6 = v1_5.iterator();
                        while (v1_6.hasNext()) {
                            int v2_4 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_6.next());
                            v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4, p7));
                        }
                        com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_7 = p7.getId();
                        int v2_17 = this.a;
                        if (v2_17 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_17 = 0;
                        }
                        if (v1_7 != v2_17.clAllGroup.getId()) {
                            com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_8 = p7.getId();
                            int v2_20 = this.a;
                            if (v2_20 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_20 = 0;
                            }
                            if (v1_8 != v2_20.clFriendGroup.getId()) {
                                android.widget.TextView v7_40 = p7.getId();
                                com.yunke.helper.ui.GroupAnnouncementActivity$onClick$1 v1_9 = this.a;
                                if (v1_9 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_9 = 0;
                                }
                                if (v7_40 == v1_9.clNoFriendLabel.getId()) {
                                    android.widget.TextView v7_41 = this.a;
                                    if (v7_41 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_41 = 0;
                                    }
                                    v7_41.settingLabel.setVisibility(0);
                                    android.widget.TextView v7_1 = this.a;
                                    if (v7_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_1 = 0;
                                    }
                                    v7_1.textView31.setVisibility(0);
                                    android.widget.TextView v7_3 = this.a;
                                    if (v7_3 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_3 = 0;
                                    }
                                    v7_3.textView32.setVisibility(8);
                                    android.widget.TextView v7_5 = this.a;
                                    if (v7_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_5 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_5.textView31.getText().toString()).toString())) {
                                        android.widget.TextView v7_12 = this.a;
                                        if (v7_12 != null) {
                                            v0_0 = v7_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v0_0.textView33.setVisibility(8);
                                        return;
                                    } else {
                                        this.g0();
                                        return;
                                    }
                                }
                            } else {
                                android.widget.TextView v7_14 = this.a;
                                if (v7_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_14 = 0;
                                }
                                v7_14.settingLabel.setVisibility(0);
                                android.widget.TextView v7_16 = this.a;
                                if (v7_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_16 = 0;
                                }
                                v7_16.textView32.setVisibility(0);
                                android.widget.TextView v7_18 = this.a;
                                if (v7_18 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_18 = 0;
                                }
                                v7_18.textView31.setVisibility(8);
                                android.widget.TextView v7_20 = this.a;
                                if (v7_20 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_20 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_20.textView32.getText().toString()).toString())) {
                                    android.widget.TextView v7_27 = this.a;
                                    if (v7_27 != null) {
                                        v0_0 = v7_27;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.g0();
                                    return;
                                }
                            }
                        } else {
                            android.widget.TextView v7_29 = this.a;
                            if (v7_29 != null) {
                                v0_0 = v7_29;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.settingLabel.setVisibility(8);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            this.g0();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGroupAnnouncementBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…oupAnnouncementActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
