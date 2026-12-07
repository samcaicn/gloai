package com.yunke.helper.ui;
public final class AddNearPeopleActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding a;
    private int b;
    private String c;
    private java.util.ArrayList d;
    private int e;

    static AddNearPeopleActivity()
    {
        return;
    }

    public AddNearPeopleActivity()
    {
        this.c = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AddNearPeopleActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.AddNearPeopleActivity.a0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.AddNearPeopleActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.AddNearPeopleActivity.b0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.AddNearPeopleActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.AddNearPeopleActivity.Z(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.AddNearPeopleActivity p0, android.app.Activity p1, com.google.android.material.appbar.AppBarLayout p2, int p3)
    {
        com.yunke.helper.ui.AddNearPeopleActivity.W(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding N(com.yunke.helper.ui.AddNearPeopleActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.AddNearPeopleActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int P(com.yunke.helper.ui.AddNearPeopleActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void Q(com.yunke.helper.ui.AddNearPeopleActivity p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.AddNearPeopleActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.AddNearPeopleActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final String T()
    {
        String v0_0 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_1 = ((android.widget.TextView) v0_3.next());
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void U(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(50)).enqueue(new com.yunke.helper.ui.AddNearPeopleActivity$initCount$1(this, p4, p5));
        return;
    }

    private final void V(android.app.Activity p3)
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.q(this, p3));
        return;
    }

    private static final void W(com.yunke.helper.ui.AddNearPeopleActivity p4, android.app.Activity p5, com.google.android.material.appbar.AppBarLayout p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$activity");
        int v0_3 = p4.getWindow();
        v0_3.addFlags(-2147483648);
        v0_3.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding v3 = 0;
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

    private final void X()
    {
        com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding v2 = 0;
        android.widget.TextView v0_3 = ((java.util.Map) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_add_near_start_count", 0), new com.yunke.helper.ui.AddNearPeopleActivity$initStart$map$1().getType()));
        if ((v0_3 == null) || (v0_3.isEmpty())) {
            android.widget.TextView v0_4 = this.a;
            if (v0_4 != null) {
                v2 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvGenderNone.setSelected(1);
            return;
        } else {
            java.util.Iterator v4_2 = v0_3.keySet().iterator();
            while (v4_2.hasNext()) {
                android.widget.TextView v5_2 = ((String) v4_2.next());
                switch (v5_2.hashCode()) {
                    case 48:
                        if (v5_2.equals("0")) {
                            String v6_12 = this.a;
                            if (v6_12 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_12 = 0;
                            }
                            v6_12.tvGenderNone.setSelected(1);
                        } else {
                        }
                    case 49:
                        if (v5_2.equals("1")) {
                            String v6_8 = this.a;
                            if (v6_8 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_8 = 0;
                            }
                            v6_8.tvGenderMale.setSelected(1);
                        } else {
                        }
                        break;
                    case 50:
                        if (v5_2.equals("2")) {
                            String v6_4 = this.a;
                            if (v6_4 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_4 = 0;
                            }
                            v6_4.tvGenderFemale.setSelected(1);
                        } else {
                        }
                        break;
                    default:
                }
                android.widget.TextView v5_3 = v0_3.get(v5_2);
                java.util.Objects.requireNonNull(v5_3);
                android.widget.TextView v5_5 = Integer.valueOf(((String) v5_3));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "start");
                if (v5_5.intValue() > 0) {
                    this.b = (v5_5.intValue() + 1);
                    android.widget.TextView v5_8 = this.a;
                    if (v5_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_8 = 0;
                    }
                    android.widget.TextView v5_9 = v5_8.textView26;
                    String v6_0 = String.format("从第%s个附近人开始添加", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.b)}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "format(format, *args)");
                    v5_9.setText(v6_0);
                }
            }
            return;
        }
    }

    private final void Y()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.AddNearPeopleActivity$initTitleBar$1 v1_0 = 0;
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
        v0_1.titlebar.a(this, "附近好友");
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
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.AddNearPeopleActivity$initTitleBar$1(this));
        return;
    }

    private static final void Z(com.yunke.helper.ui.AddNearPeopleActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.widget.LinearLayout v0_1 = p0.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v1_1;
        if (!p2) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        v0_1.llEditNote.setVisibility(v1_1);
        return;
    }

    private static final void a0(com.yunke.helper.ui.AddNearPeopleActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "附近好友", "50");
        return;
    }

    private static final void b0(com.yunke.helper.ui.AddNearPeopleActivity p2, int p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.yunke.helper.ui.SelectAddCountDialog(p2, "数量设置", 0).f(new com.yunke.helper.ui.AddNearPeopleActivity$initView$4$1(p3, p2)).show();
        return;
    }

    private final void c0()
    {
        if (this.e > 0) {
            String v1_10 = this.a;
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            String v1_4 = v1_10.etVerify.getText().toString();
            int v4_4 = (v1_4.length() - 1);
            int v5_5 = 0;
            int v6_1 = 0;
            while (v5_5 <= v4_4) {
                int v7_1;
                if (v6_1 != 0) {
                    v7_1 = v4_4;
                } else {
                    v7_1 = v5_5;
                }
                int v7_4;
                if (kotlin.jvm.internal.Intrinsics.compare(v1_4.charAt(v7_1), 32) > 0) {
                    v7_4 = 0;
                } else {
                    v7_4 = 1;
                }
                if (v6_1 != 0) {
                    if (v7_4 == 0) {
                        break;
                    }
                    v4_4--;
                } else {
                    if (v7_4 != 0) {
                        v5_5++;
                    } else {
                        v6_1 = 1;
                    }
                }
            }
            int v5_7;
            String v1_12 = v1_4.subSequence(v5_5, (v4_4 + 1)).toString();
            int v4_6 = 0;
            int v2_5 = this.T();
            int v5_6 = this.b;
            if (v5_6 <= 0) {
                v5_7 = 0;
            } else {
                v5_7 = (v5_6 - 1);
            }
            int v6_2 = this.a;
            if (v6_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            int v6_5;
            if (!v6_2.switch3.isChecked()) {
                v6_5 = "";
            } else {
                int v6_6 = this.a;
                if (v6_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_6 = 0;
                }
                int v6_9 = v6_6.etNote.getText().toString();
                int v7_6 = (v6_9.length() - 1);
                int v11_0 = 0;
                int v12 = 0;
                while (v11_0 <= v7_6) {
                    int v13_0;
                    if (v12 != 0) {
                        v13_0 = v7_6;
                    } else {
                        v13_0 = v11_0;
                    }
                    int v13_3;
                    if (kotlin.jvm.internal.Intrinsics.compare(v6_9.charAt(v13_0), 32) > 0) {
                        v13_3 = 0;
                    } else {
                        v13_3 = 1;
                    }
                    if (v12 != 0) {
                        if (v13_3 == 0) {
                            break;
                        }
                        v7_6--;
                    } else {
                        if (v13_3 != 0) {
                            v11_0++;
                        } else {
                            v12 = 1;
                        }
                        int v7_10 = kotlin.text.StringsKt.trim(this.c).toString();
                        int v11_1 = this.a;
                        if (v11_1 != 0) {
                            v4_6 = v11_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        int v3_2 = Integer.valueOf(v4_6.editText.getText().toString());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "valueOf(binding.editText.text.toString())");
                        if (com.yunke.helper.task.m4.p2(this, v1_12, v2_5, v5_7, v6_5, v7_10, v3_2.intValue(), this.e)) {
                            String v1_3 = this.c;
                            int v2_1 = (v1_3.length() - 1);
                            int v3_5 = 0;
                            int v4_2 = 0;
                            while (v3_5 <= v2_1) {
                                int v5_1;
                                if (v4_2 != 0) {
                                    v5_1 = v2_1;
                                } else {
                                    v5_1 = v3_5;
                                }
                                int v5_4;
                                if (kotlin.jvm.internal.Intrinsics.compare(v1_3.charAt(v5_1), 32) > 0) {
                                    v5_4 = 0;
                                } else {
                                    v5_4 = 1;
                                }
                                if (v4_2 != 0) {
                                    if (v5_4 == 0) {
                                        break;
                                    }
                                    v2_1--;
                                } else {
                                    if (v5_4 != 0) {
                                        v3_5++;
                                    } else {
                                        v4_2 = 1;
                                    }
                                }
                            }
                            if (!android.text.TextUtils.isEmpty(v1_3.subSequence(v3_5, (v2_1 + 1)).toString())) {
                                com.yunke.common.utils.b0.s("key_near_add_label_setting", this.c);
                            }
                            this.finish();
                        }
                        return;
                    }
                }
                v6_5 = v6_9.subSequence(v11_0, (v7_6 + 1)).toString();
            }
        } else {
            com.yunke.helper.util.f.a("请设置添加数量");
            return;
        }
    }

    protected void initView()
    {
        this.findViewById(2131361952).setOnClickListener(this);
        android.view.View v0_51 = new java.util.ArrayList();
        this.d = v0_51;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_51);
        int v1_0 = this.a;
        com.yunke.helper.ui.p v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v0_51.add(v1_0.tvGenderNone);
        android.view.View v0_21 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_21);
        int v1_3 = this.a;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v0_21.add(v1_3.tvGenderMale);
        android.view.View v0_40 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_40);
        int v1_15 = this.a;
        if (v1_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        v0_40.add(v1_15.tvGenderFemale);
        android.view.View v0_44 = this.a;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.textView26.setOnClickListener(this);
        android.view.View v0_46 = this.a;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.editText.setOnClickListener(this);
        android.view.View v0_49 = this.a;
        if (v0_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_49 = 0;
        }
        v0_49.image.setOnClickListener(this);
        android.view.View v0_52 = this.a;
        if (v0_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_52 = 0;
        }
        v0_52.image2.setOnClickListener(this);
        android.view.View v0_54 = this.a;
        if (v0_54 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_54 = 0;
        }
        v0_54.llAddCount.setOnClickListener(this);
        android.view.View v0_56 = this.a;
        if (v0_56 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_56 = 0;
        }
        v0_56.llAddTime.setOnClickListener(this);
        android.view.View v0_58 = this.a;
        if (v0_58 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_58 = 0;
        }
        v0_58.textView.setOnClickListener(this);
        android.view.View v0_60 = this.a;
        if (v0_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_60 = 0;
        }
        v0_60.textView2.setOnClickListener(this);
        android.view.View v0_62 = this.a;
        if (v0_62 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_62 = 0;
        }
        v0_62.textView3.setOnClickListener(this);
        android.view.View v0_64 = this.a;
        if (v0_64 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_64 = 0;
        }
        v0_64.textView4.setOnClickListener(this);
        android.view.View v0_66 = this.a;
        if (v0_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_66 = 0;
        }
        v0_66.tv1.setOnClickListener(this);
        android.view.View v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tv2.setOnClickListener(this);
        android.view.View v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tv3.setOnClickListener(this);
        android.view.View v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tv4.setOnClickListener(this);
        android.view.View v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvGenderNone.setOnClickListener(this);
        android.view.View v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvGenderMale.setOnClickListener(this);
        android.view.View v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvGenderFemale.setOnClickListener(this);
        android.view.View v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvLabel.setOnClickListener(this);
        android.view.View v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.switch3.setChecked(0);
        this.X();
        android.view.View v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.llEditNote.setVisibility(8);
        android.view.View v0_20 = com.yunke.common.utils.b0.h("key_near_add_label_setting", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "getString(SP.KEY_NEAR_ADD_LABEL_SETTING, \"\")");
        this.c = v0_20;
        int v5_2 = (v0_20.length() - 1);
        int v7 = 0;
        int v8 = 0;
        while (v7 <= v5_2) {
            com.yunke.helper.ui.n v9_0;
            if (v8 != 0) {
                v9_0 = v5_2;
            } else {
                v9_0 = v7;
            }
            com.yunke.helper.ui.n v9_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v0_20.charAt(v9_0), 32) > 0) {
                v9_3 = 0;
            } else {
                v9_3 = 1;
            }
            if (v8 != 0) {
                if (v9_3 == null) {
                    break;
                }
                v5_2--;
            } else {
                if (v9_3 != null) {
                    v7++;
                } else {
                    v8 = 1;
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(v0_20.subSequence(v7, (v5_2 + 1)).toString())) {
            android.view.View v0_25 = this.a;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            v0_25.tvLabel.setText(this.c);
            android.view.View v0_27 = this.a;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            v0_27.tvLabel.setSelected(1);
        }
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.Y();
        this.V(this);
        android.view.View v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.switch3.setOnCheckedChangeListener(new com.yunke.helper.ui.n(this));
        android.view.View v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        android.view.View v0_39;
        v0_34.tvVideo.setOnClickListener(new com.yunke.helper.ui.o(this));
        if (!com.yunke.helper.o0.e()) {
            int v1_11 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "getCurrentWechatId()");
            v0_39 = Integer.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.h(this, v1_11));
        } else {
            v0_39 = "无限制";
        }
        int v1_14;
        if (!com.yunke.helper.o0.e()) {
            v1_14 = com.yunke.util.FunctionalFrequencyUtil.a.i(this, "");
        } else {
            v1_14 = 2147483647;
        }
        if (!com.yunke.helper.o0.e()) {
            String v4_3 = this.a;
            if (v4_3 != null) {
                v2_0 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.helper.ui.p v2_1 = v2_0.tvCount;
            String v3_4 = String.format("1-%s个", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v1_14)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "format(format, *args)");
            v2_1.setText(v3_4);
        }
        com.yunke.helper.ui.p v2_3;
        if (!com.yunke.helper.o0.e()) {
            v2_3 = v1_14;
        } else {
            v2_3 = 100;
        }
        this.e = v2_3;
        this.U(this, v0_39.toString());
        this.findViewById(2131363929).setOnClickListener(new com.yunke.helper.ui.p(this, v1_14));
        return;
    }

    public void onClick(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "v");
        android.widget.TextView v1_3 = 0;
        switch (p4.getId()) {
            case 2131361952:
                this.c0();
                return;
            case 2131362947:
            case 2131363351:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "加人间隔时间", "设置加人间隔时间").f(new com.yunke.helper.ui.AddNearPeopleActivity$onClick$1(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "设置加人起点", "加人起点设置").f(new com.yunke.helper.ui.AddNearPeopleActivity$onClick$2(this)).show();
                return;
            case 2131364822:
            case 2131364828:
            case 2131364835:
            case 2131364839:
                android.widget.EditText v0_8 = this.a;
                if (v0_8 != null) {
                    v1_3 = v0_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_3.etVerify.setText(((android.widget.TextView) p4).getText().toString());
                return;
            case 2131364948:
            case 2131364950:
            case 2131364951:
            case 2131364953:
                android.widget.EditText v0_6 = this.a;
                if (v0_6 != null) {
                    v1_3 = v0_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_3.etNote.setText(((android.widget.TextView) p4).getText().toString());
                return;
            case 2131365366:
            case 2131365367:
            case 2131365368:
                android.widget.EditText v0_3 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                android.widget.EditText v0_4 = v0_3.iterator();
                while (v0_4.hasNext()) {
                    int v2_0;
                    android.widget.TextView v1_2 = ((android.widget.TextView) v0_4.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                    if (v1_2 != p4) {
                        v2_0 = 0;
                    } else {
                        v2_0 = 1;
                    }
                    v1_2.setSelected(v2_0);
                }
                break;
            case 2131365446:
                new com.yunke.helper.ui.SelectStringEditDialog(this, "添加标签", "标签设置").f(new com.yunke.helper.ui.AddNearPeopleActivity$onClick$3(this)).show();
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@AddNearPeopleActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
