package com.yunke.helper.ui;
public final class GroupAddFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private int e;
    private String f;
    private int g;
    private java.util.List h;
    private final java.util.ArrayList i;
    private int j;

    static GroupAddFriendSettingActivity()
    {
        return;
    }

    public GroupAddFriendSettingActivity()
    {
        this.f = "";
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.h0(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.e0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.g0(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.f0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, android.app.Activity p1, com.google.android.material.appbar.AppBarLayout p2, int p3)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.c0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, android.widget.TextView p1, int p2, int p3, int p4, android.view.View p5)
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.k0(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding P(com.yunke.helper.ui.GroupAddFriendSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int Q(com.yunke.helper.ui.GroupAddFriendSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void R(com.yunke.helper.ui.GroupAddFriendSettingActivity p0)
    {
        p0.a0();
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.GroupAddFriendSettingActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final String X()
    {
        String v0_0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_1 = ((android.widget.TextView) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void Y()
    {
        String v1 = "";
        com.yunke.common.net.entity.OperationCacheEntity v0_3 = com.yunke.common.utils.b0.h("key_group_add_friends_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.common.net.entity.OperationCacheEntity v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                android.widget.TextView v2_8 = this.a;
                boolean v3_0 = 0;
                if (v2_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_8 = 0;
                }
                String v5_6;
                android.widget.TextView v2_15 = v2_8.etVerify;
                if (android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                    v5_6 = "";
                } else {
                    v5_6 = v0_2.getMessage();
                }
                v2_15.setText(v5_6);
                android.widget.TextView v2_16 = this.a;
                if (v2_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_16 = 0;
                }
                String v5_9;
                android.widget.TextView v2_17 = v2_16.etGroup;
                if (android.text.TextUtils.isEmpty(v0_2.getGroupName())) {
                    v5_9 = "";
                } else {
                    v5_9 = v0_2.getGroupName();
                }
                v2_17.setText(v5_9);
                android.widget.TextView v2_18 = this.a;
                if (v2_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_18 = 0;
                }
                String v5_12;
                android.widget.TextView v2_19 = v2_18.tvLabel;
                if (android.text.TextUtils.isEmpty(v0_2.getLabel())) {
                    v5_12 = "";
                } else {
                    v5_12 = v0_2.getLabel();
                }
                v2_19.setText(v5_12);
                android.widget.TextView v2_21 = this.a;
                if (v2_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_21 = 0;
                }
                v2_21.switch3.setChecked(v0_2.isFirstPhoto());
                android.widget.TextView v2_23 = this.a;
                if (v2_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_23 = 0;
                }
                String v5_16;
                android.widget.TextView v2_25 = v2_23.etNote;
                if (android.text.TextUtils.isEmpty(v0_2.getRemark())) {
                    v5_16 = "";
                } else {
                    v5_16 = v0_2.getRemark();
                }
                v2_25.setText(v5_16);
                android.widget.TextView v2_27 = this.a;
                if (v2_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_27 = 0;
                }
                v2_27.tvRegion.setSelected(kotlin.jvm.internal.Intrinsics.areEqual("1", v0_2.getLabelType()));
                String v5_0 = 0;
                if (kotlin.jvm.internal.Intrinsics.areEqual("1", v0_2.getLabelType())) {
                    android.widget.TextView v2_0 = this.a;
                    if (v2_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_0 = 0;
                    }
                    v2_0.llCity.setVisibility(0);
                }
                android.widget.TextView v2_2 = this.a;
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_2 = 0;
                }
                v2_2.tvNotRegion.setSelected(kotlin.jvm.internal.Intrinsics.areEqual("0", v0_2.getLabelType()));
                android.widget.TextView v2_4 = this.a;
                if (v2_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_4 = 0;
                }
                int v6_4;
                android.widget.TextView v2_5 = v2_4.etCity;
                if (android.text.TextUtils.isEmpty(v0_2.getCityString())) {
                    v6_4 = "";
                } else {
                    v6_4 = v0_2.getCityString();
                }
                v2_5.setText(v6_4);
                android.widget.TextView v2_6 = this.a;
                if (v2_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_6 = 0;
                }
                int v6_6;
                if (1 != v0_2.getNoteType()) {
                    v6_6 = 0;
                } else {
                    v6_6 = 1;
                }
                v2_6.tvAdd.setSelected(v6_6);
                android.widget.TextView v2_9 = this.a;
                if (v2_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_9 = 0;
                }
                if (v0_2.getNoteType() == 0) {
                    v5_0 = 1;
                }
                v2_9.tvNotAdd.setSelected(v5_0);
                android.widget.TextView v2_11 = this.a;
                if (v2_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_11 = 0;
                }
                String v5_3;
                android.widget.TextView v2_12 = v2_11.etAdd;
                if (android.text.TextUtils.isEmpty(v0_2.getKey())) {
                    v5_3 = "";
                } else {
                    v5_3 = v0_2.getKey();
                }
                v2_12.setText(v5_3);
                android.widget.TextView v2_13 = this.a;
                if (v2_13 != null) {
                    v3_0 = v2_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.TextView v2_14 = v3_0.editText;
                if (!android.text.TextUtils.isEmpty(v0_2.getIntervalTime())) {
                    v1 = v0_2.getIntervalTime();
                }
                v2_14.setText(v1);
            }
        }
        return;
    }

    private final void Z(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(1)).enqueue(new com.yunke.helper.ui.GroupAddFriendSettingActivity$initCount$1(this, p5, p4));
        return;
    }

    private final void a0()
    {
        java.util.ArrayList v0_3 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(new com.yunke.helper.g().a(this, "province.json"), new com.yunke.helper.ui.GroupAddFriendSettingActivity$initJsonData$jsonBean$1().getType()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "jsonBean");
        this.h = v0_3;
        int v2_1 = 0;
        while (v2_1 < v0_3.size()) {
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v4_3 = ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().size();
            int v5 = 0;
            while (v5 < v4_3) {
                v3_2.add(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getName());
                v5++;
            }
            this.i.add(v3_2);
            v2_1++;
        }
        return;
    }

    private final void b0(android.app.Activity p3)
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.s3(this, p3));
        return;
    }

    private static final void c0(com.yunke.helper.ui.GroupAddFriendSettingActivity p4, android.app.Activity p5, com.google.android.material.appbar.AppBarLayout p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$activity");
        int v0_3 = p4.getWindow();
        v0_3.addFlags(-2147483648);
        v0_3.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding v3 = 0;
        if (Math.abs(p7) != p6.getTotalScrollRange()) {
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
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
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
            com.yunke.view.TitlebarUI v4_3 = p4.a;
            if (v4_3 != null) {
                v3 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void d0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.GroupAddFriendSettingActivity$initTitleBar$1 v1_0 = 0;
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
        v0_1.titlebar.a(this, "群内好友");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        com.yunke.view.TitlebarUI v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.titlebar.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.titlebar.setRightText("视频教程");
        com.yunke.view.TitlebarUI v0_9 = this.a;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.GroupAddFriendSettingActivity$initTitleBar$1(this));
        return;
    }

    private static final void e0(com.yunke.helper.ui.GroupAddFriendSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvLabel");
        p1.l0(v2_3);
        return;
    }

    private static final void f0(com.yunke.helper.ui.GroupAddFriendSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "群内好友", "1");
        return;
    }

    private static final void g0(com.yunke.helper.ui.GroupAddFriendSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_2 = 0;
        if (!p3) {
            android.widget.LinearLayout v1_3 = p1.a;
            if (v1_3 != null) {
                v2_2 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_2.llEditNote.setVisibility(8);
            return;
        } else {
            android.widget.LinearLayout v1_1 = p1.a;
            if (v1_1 != null) {
                v2_2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_2.llEditNote.setVisibility(0);
            return;
        }
    }

    private static final void h0(com.yunke.helper.ui.GroupAddFriendSettingActivity p2, int p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.yunke.helper.ui.SelectAddCountDialog(p2, "数量设置", 0).f(new com.yunke.helper.ui.GroupAddFriendSettingActivity$initView$5$1(p3, p2)).show();
        return;
    }

    private final void i0()
    {
        String v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v1_15 = this.a;
        com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding v2 = 0;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        v0_1.setGroupName(v1_15.etGroup.getText().toString());
        String v1_13 = this.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        v0_1.setMessage(v1_13.etVerify.getText().toString());
        String v1_18 = this.a;
        if (v1_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_18 = 0;
        }
        String v1_23;
        String v4_1 = "0";
        if (kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始群发", v1_18.textView26.getText().toString())) {
            v1_23 = "0";
        } else {
            v1_23 = String.valueOf((this.c - 1));
        }
        v0_1.setAddStartIndex(v1_23);
        String v1_26 = this.a;
        if (v1_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_26 = 0;
        }
        v0_1.setLabel(v1_26.tvLabel.getText().toString());
        String v1_30 = this.a;
        if (v1_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_30 = 0;
        }
        v0_1.setFirstPhoto(v1_30.switch3.isChecked());
        String v1_33 = this.a;
        if (v1_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_33 = 0;
        }
        v0_1.setRemark(v1_33.etNote.getText().toString());
        String v1_37 = this.a;
        if (v1_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_37 = 0;
        }
        if (!v1_37.tvNotRegion.isSelected()) {
            v4_1 = "1";
        }
        v0_1.setLabelType(v4_1);
        String v1_41 = this.a;
        if (v1_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_41 = 0;
        }
        v0_1.setCityString(v1_41.etCity.getText().toString());
        String v1_45 = this.a;
        if (v1_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_45 = 0;
        }
        v0_1.setNoteType((v1_45.tvNotAdd.isSelected() ^ 1));
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v0_1.setKey(v1_1.etAdd.getText().toString());
        String v1_5 = this.a;
        if (v1_5 != null) {
            v2 = v1_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_1.setIntervalTime(v2.editText.getText().toString());
        com.yunke.common.utils.b0.s("key_group_add_friends_cache", new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private final void j0(android.widget.TextView p3)
    {
        com.bigkoo.pickerview.view.a v3_3 = new m.a(this, new com.yunke.helper.ui.x3(this, p3)).G("城市选择").l(-16777216).A(-16777216).i(20).a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "OptionsPickerBuilder(thi…            .build<Any>()");
        v3_3.H(this.h, this.i);
        v3_3.x();
        return;
    }

    private static final void k0(com.yunke.helper.ui.GroupAddFriendSettingActivity p1, android.widget.TextView p2, int p3, int p4, int p5, android.view.View p6)
    {
        StringBuilder v5_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$view");
        String v6_1 = "";
        if (p1.h.isEmpty()) {
            v5_4 = "";
        } else {
            v5_4 = ((com.yunke.helper.JsonBean) p1.h.get(p3)).getPickerViewText();
        }
        if ((p1.i.size() > 0) && (((java.util.ArrayList) p1.i.get(p3)).size() > 0)) {
            v6_1 = ((String) ((java.util.ArrayList) p1.i.get(p3)).get(p4));
        }
        String v1_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "if (options2Items.size >… \"\"\n                    }");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "opt1tx");
        String v1_9 = v5_4.substring(0, (v5_4.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "this as java.lang.String…ing(startIndex, endIndex)");
        String v3_2 = v6_1.substring(0, (v6_1.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "this as java.lang.String…ing(startIndex, endIndex)");
        if (android.text.TextUtils.isEmpty(p2.getText().toString())) {
            StringBuilder v4_6 = new StringBuilder();
            v4_6.append(v1_9);
            v4_6.append(v3_2);
            v1_10 = v4_6.toString();
        } else {
            StringBuilder v4_7 = p2.getText();
            StringBuilder v5_11 = new StringBuilder();
            v5_11.append(v4_7);
            v5_11.append("#");
            v5_11.append(v1_9);
            v5_11.append(v3_2);
            v1_10 = v5_11.toString();
        }
        p2.setText(v1_10);
        return;
    }

    private final void l0(android.widget.TextView p12)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v5_2 = p12.getText().toString();
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            com.yunke.helper.ui.GroupAddFriendSettingActivity$showSelectLabel$2 v1_1 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_2 = ((String[]) kotlin.text.StringsKt.split$default(v5_2, new String[] {","}), 0, 0, 6, 0).toArray(v1_1));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_2, v0_2.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.GroupAddFriendSettingActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.GroupAddFriendSettingActivity$showSelectLabel$2(this, p12)).show();
        return;
    }

    private final void m0()
    {
        if (this.e > 0) {
            void v0_1 = this.i0();
            int v1_17 = v0_1.a;
            if (v1_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_17 = 0;
            }
            int v1_3 = v1_17.tvNotRegion.isSelected();
            int v4_0 = v0_1.a;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            int v4_5;
            if (!v4_0.tvAdd.isSelected()) {
                v4_5 = "1";
            } else {
                v4_5 = "0";
            }
            String v9 = v4_5;
            int v4_6 = v0_1.a;
            if (v4_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            int v4_9 = v4_6.etVerify.getText().toString();
            int v5_6 = (v4_9.length() - 1);
            int v6_1 = 0;
            String v7_1 = 0;
            while (v6_1 <= v5_6) {
                String v8_1;
                if (v7_1 != null) {
                    v8_1 = v5_6;
                } else {
                    v8_1 = v6_1;
                }
                String v8_4;
                if (kotlin.jvm.internal.Intrinsics.compare(v4_9.charAt(v8_1), 32) > 0) {
                    v8_4 = 0;
                } else {
                    v8_4 = 1;
                }
                if (v7_1 != null) {
                    if (v8_4 == null) {
                        break;
                    }
                    v5_6--;
                } else {
                    if (v8_4 != null) {
                        v6_1++;
                    } else {
                        v7_1 = 1;
                    }
                }
            }
            int v4_11 = v4_9.subSequence(v6_1, (v5_6 + 1)).toString();
            int v5_8 = v0_1.a;
            if (v5_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_8 = 0;
            }
            int v5_11;
            if (!v5_8.switch3.isChecked()) {
                v5_11 = "";
            } else {
                int v5_12 = v0_1.a;
                if (v5_12 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_12 = 0;
                }
                v5_11 = v5_12.etNote.getText().toString();
            }
            String v8_6;
            int v3_2 = v0_1.X();
            String v8_5 = v0_1.c;
            if (v8_5 <= null) {
                v8_6 = 0;
            } else {
                v8_6 = (v8_5 - 1);
            }
            String v10_1 = v0_1.a;
            if (v10_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_1 = 0;
            }
            int v1_5;
            String v10_5 = Integer.valueOf(v10_1.editText.getText().toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "valueOf(binding.editText.text.toString())");
            String v10_6 = v10_5.intValue();
            String v11_3 = "";
            int v6_0 = v0_1.e;
            String v7_0 = v0_1.f;
            if (v1_3 == 0) {
                int v1_1 = v0_1.a;
                if (v1_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_1 = 0;
                }
                v1_5 = v1_1.etCity.getText().toString();
            } else {
                v1_5 = "";
            }
            int v2_0 = v0_1.a;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            int v2_3 = v2_0.etAdd.getText().toString();
            if (v0_1.j == 0) {
                String v11_0 = v0_1.a;
                if (v11_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v11_0 = 0;
                }
                v11_3 = v11_0.etGroup.getText().toString();
            }
            if (com.yunke.helper.task.m4.o2(v0_1, v4_11, v5_11, v3_2, v8_6, v10_6, v6_0, v7_0, v1_5, v9, v2_3, v11_3, v0_1.j)) {
                int v1_8 = v0_1.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                int v2_6 = (v1_8.length() - 1);
                int v3_0 = 0;
                int v4_2 = 0;
                while (v3_0 <= v2_6) {
                    int v5_1;
                    if (v4_2 != 0) {
                        v5_1 = v2_6;
                    } else {
                        v5_1 = v3_0;
                    }
                    int v5_4;
                    if (kotlin.jvm.internal.Intrinsics.compare(v1_8.charAt(v5_1), 32) > 0) {
                        v5_4 = 0;
                    } else {
                        v5_4 = 1;
                    }
                    if (v4_2 != 0) {
                        if (v5_4 == 0) {
                            break;
                        }
                        v2_6--;
                    } else {
                        if (v5_4 != 0) {
                            v3_0++;
                        } else {
                            v4_2 = 1;
                        }
                    }
                }
                if (!android.text.TextUtils.isEmpty(v1_8.subSequence(v3_0, (v2_6 + 1)).toString())) {
                    com.yunke.common.utils.b0.s("key_group_add_label_setting", v0_1.f);
                }
                if ((!com.yunke.common.utils.b0.n()) && (v0_1.d == 1)) {
                    com.yunke.helper.task.data.b0.b(1, v0_1.g);
                }
                v0_1.finish();
            }
            return;
        } else {
            com.yunke.helper.util.f.a("请设置添加数量");
            return;
        }
    }

    protected void initView()
    {
        this.j = 0;
        if ((this.getIntent() != null) && (this.getIntent().getExtras() != null)) {
            com.yunke.helper.ui.w3 v1_9 = this.getIntent().getExtras();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_9);
            this.j = v1_9.getInt("type", 0);
        }
        com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding v4 = 0;
        if (this.j > 0) {
            com.yunke.helper.ui.w3 v1_47 = this.a;
            if (v1_47 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_47 = 0;
            }
            v1_47.llGroup.setVisibility(8);
        }
        com.yunke.helper.ui.w3 v1_51 = this.a;
        if (v1_51 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_51 = 0;
        }
        v1_51.textView.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_55 = this.a;
        if (v1_55 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_55 = 0;
        }
        v1_55.textView2.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_59 = this.a;
        if (v1_59 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_59 = 0;
        }
        v1_59.textView3.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_61 = this.a;
        if (v1_61 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_61 = 0;
        }
        v1_61.textView4.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_63 = this.a;
        if (v1_63 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_63 = 0;
        }
        v1_63.textView.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_66 = this.a;
        if (v1_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_66 = 0;
        }
        v1_66.tvGenderNone.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_68 = this.a;
        if (v1_68 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_68 = 0;
        }
        v1_68.tvGenderMale.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_70 = this.a;
        if (v1_70 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_70 = 0;
        }
        v1_70.tvGenderFemale.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_73 = new java.util.ArrayList();
        this.b = v1_73;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_73);
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v1_73.add(v5_0.tvGenderNone);
        com.yunke.helper.ui.w3 v1_75 = this.a;
        if (v1_75 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_75 = 0;
        }
        v1_75.tvGenderNone.setSelected(1);
        com.yunke.helper.ui.w3 v1_77 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_77);
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        v1_77.add(v6_0.tvGenderMale);
        com.yunke.helper.ui.w3 v1_0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
        int v6_2 = this.a;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        v1_0.add(v6_2.tvGenderFemale);
        com.yunke.helper.ui.w3 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.tv1.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v1_4.tv2.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_6 = this.a;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        v1_6.tv3.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_8 = this.a;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        v1_8.tv4.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_11 = this.a;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        v1_11.btn.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_13 = this.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        v1_13.tvNotRegion.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_15 = this.a;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        v1_15.tvRegion.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_17 = this.a;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_17 = 0;
        }
        v1_17.textView26.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_19 = this.a;
        if (v1_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_19 = 0;
        }
        v1_19.editText.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_21 = this.a;
        if (v1_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_21 = 0;
        }
        v1_21.tvLabel.setOnClickListener(new com.yunke.helper.ui.t3(this));
        com.yunke.helper.ui.w3 v1_24 = this.a;
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_24 = 0;
        }
        v1_24.image.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_26 = this.a;
        if (v1_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_26 = 0;
        }
        v1_26.image2.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_28 = this.a;
        if (v1_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_28 = 0;
        }
        v1_28.tvVideo.setOnClickListener(new com.yunke.helper.ui.u3(this));
        com.yunke.helper.ui.w3 v1_31 = this.a;
        if (v1_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_31 = 0;
        }
        v1_31.llAddCount.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_33 = this.a;
        if (v1_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_33 = 0;
        }
        v1_33.llAddTime.setOnClickListener(this);
        com.yunke.helper.ui.w3 v1_35 = this.a;
        if (v1_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_35 = 0;
        }
        v1_35.switch3.setChecked(0);
        com.yunke.helper.ui.w3 v1_37 = this.a;
        if (v1_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_37 = 0;
        }
        v1_37.llEditNote.setVisibility(8);
        com.yunke.helper.ui.w3 v1_40 = com.yunke.common.utils.b0.h("key_group_add_label_setting", "");
        this.f = v1_40;
        if (!android.text.TextUtils.isEmpty(v1_40)) {
            com.yunke.helper.ui.w3 v1_42 = this.a;
            if (v1_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_42 = 0;
            }
            v1_42.tvLabel.setText(this.f);
            com.yunke.helper.ui.w3 v1_44 = this.a;
            if (v1_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_44 = 0;
            }
            v1_44.tvLabel.setSelected(1);
        }
        android.widget.TextView v0_1 = com.yunke.common.utils.b0.e("key_group_add_start_count", 0);
        if (v0_1 > null) {
            this.c = (v0_1 + 1);
            android.widget.TextView v0_3 = this.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            android.widget.TextView v0_4 = v0_3.textView26;
            kotlinx.coroutines.GlobalScope v7_5 = String.format("从第%s个微信好友开始添加", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.c)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "format(format, *args)");
            v0_4.setText(v7_5);
            android.widget.TextView v0_5 = this.a;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.textView26.setSelected(1);
        }
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.d0();
        this.b0(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.switch3.setOnCheckedChangeListener(new com.yunke.helper.ui.v3(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(1).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.GroupAddFriendSettingActivity$initView$4(this));
        }
        android.widget.TextView v0_17;
        if (!com.yunke.helper.o0.e()) {
            kotlinx.coroutines.GlobalScope v7_16 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_16, "getCurrentWechatId()");
            v0_17 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.h(this, v7_16));
        } else {
            v0_17 = "无限制";
        }
        int v6_9;
        if (!com.yunke.helper.o0.e()) {
            v6_9 = com.yunke.util.FunctionalFrequencyUtil.a.i(this, "");
        } else {
            v6_9 = 2147483647;
        }
        if (!com.yunke.helper.o0.e()) {
            kotlinx.coroutines.GlobalScope v7_20 = this.a;
            if (v7_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_20 = 0;
            }
            kotlinx.coroutines.GlobalScope v7_21 = v7_20.tvCount;
            int v8_10 = String.format("1-%s个", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v6_9)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_10, "format(format, *args)");
            v7_21.setText(v8_10);
        }
        com.yunke.helper.ui.w3 v1_54;
        if (!com.yunke.helper.o0.e()) {
            v1_54 = v6_9;
        } else {
            v1_54 = 100;
        }
        this.e = v1_54;
        this.Z(this, v0_17);
        this.findViewById(2131363929).setOnClickListener(new com.yunke.helper.ui.w3(this, v6_9));
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, 0, 0, new com.yunke.helper.ui.GroupAddFriendSettingActivity$initView$6(this, 0), 3, 0);
        android.widget.TextView v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.tvNotRegion.setSelected(1);
        android.widget.TextView v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.llCity.setVisibility(8);
        android.widget.TextView v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.cityButton.setOnClickListener(this);
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.tvAdd.setOnClickListener(this);
        android.widget.TextView v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tvNotAdd.setOnClickListener(this);
        android.widget.TextView v0_30 = this.a;
        if (v0_30 != null) {
            v4 = v0_30;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4.tvNotAdd.setSelected(1);
        this.Y();
        return;
    }

    public void onClick(android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "v");
        String v0_22 = p7.getId();
        com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding v2_0 = 0;
        if ((v0_22 != 2131364822) && ((v0_22 != 2131364828) && ((v0_22 != 2131364835) && (v0_22 != 2131364839)))) {
            int v4 = 0;
            if (v0_22 != 2131361952) {
                switch (v0_22) {
                    case 2131365367:
                    case 2131365368:
                        break;
                    case 2131365367:
                    case 2131365368:
                        break;
                    default:
                        if (v0_22 != 2131365366) {
                            switch (v0_22) {
                                case 2131364948:
                                case 2131364950:
                                case 2131364951:
                                    break;
                                case 2131364949:
                                default:
                                    if (v0_22 != 2131364953) {
                                        if ((v0_22 != 2131362947) && ((v0_22 != 2131363931) && (v0_22 != 2131363351))) {
                                            if ((v0_22 != 2131363928) && ((v0_22 != 2131364832) && (v0_22 != 2131363353))) {
                                                android.widget.TextView v1_26 = this.a;
                                                if (v1_26 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_26 = 0;
                                                }
                                                if (v0_22 != v1_26.tvNotRegion.getId()) {
                                                    android.widget.TextView v1_30 = this.a;
                                                    if (v1_30 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_30 = 0;
                                                    }
                                                    if (v0_22 != v1_30.tvRegion.getId()) {
                                                        android.widget.TextView v1_33 = this.a;
                                                        if (v1_33 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_33 = 0;
                                                        }
                                                        if (v0_22 != v1_33.tvNotAdd.getId()) {
                                                            android.widget.TextView v1_36 = this.a;
                                                            if (v1_36 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v1_36 = 0;
                                                            }
                                                            if (v0_22 != v1_36.tvAdd.getId()) {
                                                                android.widget.EditText v7_29 = this.a;
                                                                if (v7_29 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v7_29 = 0;
                                                                }
                                                                if (v0_22 != v7_29.cityButton.getId()) {
                                                                    return;
                                                                } else {
                                                                    android.widget.EditText v7_32 = this.a;
                                                                    if (v7_32 != null) {
                                                                        v2_0 = v7_32;
                                                                    } else {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    }
                                                                    android.widget.EditText v7_33 = v2_0.etCity;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_33, "binding.etCity");
                                                                    this.j0(v7_33);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                        String v0_24 = this.a;
                                                        if (v0_24 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v0_24 = 0;
                                                        }
                                                        String v0_25 = v0_24.tvNotAdd;
                                                        android.widget.TextView v1_40 = this.a;
                                                        if (v1_40 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_40 = 0;
                                                        }
                                                        v0_25.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v1_40.tvNotAdd));
                                                        String v0_1 = this.a;
                                                        if (v0_1 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v0_1 = 0;
                                                        }
                                                        String v0_2 = v0_1.tvAdd;
                                                        android.widget.TextView v1_1 = this.a;
                                                        if (v1_1 != null) {
                                                            v2_0 = v1_1;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        v0_2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v2_0.tvAdd));
                                                        return;
                                                    }
                                                }
                                                String v0_3 = this.a;
                                                if (v0_3 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v0_3 = 0;
                                                }
                                                String v0_4 = v0_3.tvNotRegion;
                                                android.widget.TextView v1_3 = this.a;
                                                if (v1_3 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_3 = 0;
                                                }
                                                v0_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v1_3.tvNotRegion));
                                                String v0_5 = this.a;
                                                if (v0_5 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v0_5 = 0;
                                                }
                                                String v0_6 = v0_5.tvRegion;
                                                android.widget.TextView v1_7 = this.a;
                                                if (v1_7 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_7 = 0;
                                                }
                                                v0_6.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v1_7.tvRegion));
                                                String v0_7 = this.a;
                                                if (v0_7 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v0_7 = 0;
                                                }
                                                String v0_8 = v0_7.llCity;
                                                android.widget.TextView v1_11 = this.a;
                                                if (v1_11 != null) {
                                                    v2_0 = v1_11;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(p7, v2_0.tvNotRegion)) {
                                                    v4 = 8;
                                                }
                                                v0_8.setVisibility(v4);
                                                return;
                                            } else {
                                                new com.yunke.helper.ui.SelectAddCountDialog(this, "设置加人起点", "加人起点设置").f(new com.yunke.helper.ui.GroupAddFriendSettingActivity$onClick$2(this)).show();
                                                return;
                                            }
                                        } else {
                                            new com.yunke.helper.ui.SelectAddCountDialog(this, "加人间隔时间", "设置加人间隔时间").f(new com.yunke.helper.ui.GroupAddFriendSettingActivity$onClick$1(this)).show();
                                            return;
                                        }
                                    } else {
                                    }
                                case 2131364948:
                                case 2131364950:
                                case 2131364951:
                                    break;
                                case 2131364948:
                                case 2131364950:
                                case 2131364951:
                                    break;
                            }
                            String v0_15 = this.a;
                            if (v0_15 != null) {
                                v2_0 = v0_15;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2_0.etNote.setText(((android.widget.TextView) p7).getText().toString());
                            return;
                        } else {
                        }
                }
                String v0_17 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_17);
                String v0_18 = v0_17.iterator();
                while (v0_18.hasNext()) {
                    com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding v2_1;
                    android.widget.TextView v1_18 = ((android.widget.TextView) v0_18.next());
                    if (v1_18 != p7) {
                        v2_1 = 0;
                    } else {
                        v2_1 = 1;
                    }
                    v1_18.setSelected(v2_1);
                }
            } else {
                if (com.yunke.helper.f0.a()) {
                    if (!com.yunke.common.utils.b0.n()) {
                        android.widget.EditText v7_14 = this.d;
                        if (v7_14 != 1) {
                            if (v7_14 != 2) {
                                if (v7_14 != null) {
                                    return;
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 1).show();
                                return;
                            }
                        }
                    }
                    if (this.j == 0) {
                        android.widget.EditText v7_16 = this.a;
                        if (v7_16 != null) {
                            v2_0 = v7_16;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (android.text.TextUtils.isEmpty(v2_0.etGroup.getText().toString())) {
                            com.yunke.helper.util.f.a("请输入群组名称/群组备注！");
                            return;
                        }
                    }
                    this.m0();
                    return;
                }
            }
            return;
        } else {
            String v0_20 = this.a;
            if (v0_20 != null) {
                v2_0 = v0_20;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_0.etVerify.setText(((android.widget.TextView) p7).getText().toString());
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGroupAddFriendSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ddFriendSettingActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
