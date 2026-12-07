package com.yunke.helper.ui.contactAddress;
public final class ContactAddressAddActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityContactAddressAddBinding a;
    private java.util.List b;
    private final java.util.ArrayList c;
    private int d;
    private int e;
    private java.util.List f;
    private int g;
    private int h;

    static ContactAddressAddActivity()
    {
        return;
    }

    public ContactAddressAddActivity()
    {
        this.b = new java.util.ArrayList();
        this.c = new java.util.ArrayList();
        this.e = 10;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.a0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.Z(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, android.widget.EditText p1, int p2, int p3, int p4, android.view.View p5)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.c0(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.W(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityContactAddressAddBinding N(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void O(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0)
    {
        p0.U();
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, int p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    private final void T(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(149)).enqueue(new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$initCount$1(this, p4));
        return;
    }

    private final void U()
    {
        java.util.ArrayList v0_3 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(new com.yunke.helper.g().a(this, "province.json"), new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$initJsonData$jsonBean$1().getType()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "jsonBean");
        this.b = v0_3;
        int v2_1 = 0;
        while (v2_1 < v0_3.size()) {
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v4_3 = ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().size();
            int v5 = 0;
            while (v5 < v4_3) {
                v3_2.add(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getName());
                v5++;
            }
            this.c.add(v3_2);
            v2_1++;
        }
        return;
    }

    private static final void W(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityContactAddressAddBinding v3 = 0;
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
            v5_7.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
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
            int v5_13 = p4.a;
            if (v5_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_13 = 0;
            }
            v5_13.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_15 = p4.a;
            if (v5_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_15 = 0;
            }
            v5_15.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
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

    private final void X()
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

    private final void Y()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(149).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$initType$1(this));
        }
        return;
    }

    private static final void Z(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.EditText v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.EditText v2_3 = v2_1.etCity;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.etCity");
        p1.b0(v2_3);
        return;
    }

    private static final void a0(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvLabel");
        p1.d0(v2_3);
        return;
    }

    private final void b0(android.widget.EditText p4)
    {
        java.util.List v0_3 = this.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        java.util.List v0_8 = ((android.view.inputmethod.InputMethodManager) v0_3);
        java.util.ArrayList v1_5 = this.getCurrentFocus();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
        v0_8.hideSoftInputFromWindow(v1_5.getWindowToken(), 0);
        com.bigkoo.pickerview.view.a v4_6 = new m.a(this, new com.yunke.helper.ui.contactAddress.d(this, p4)).G("城市选择").l(-16777216).A(-16777216).i(20).a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "OptionsPickerBuilder(thi…            .build<Any>()");
        v4_6.H(this.b, this.c);
        v4_6.x();
        return;
    }

    private static final void c0(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p1, android.widget.EditText p2, int p3, int p4, int p5, android.view.View p6)
    {
        StringBuilder v5_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$view");
        String v6_1 = "";
        if (p1.b.isEmpty()) {
            v5_4 = "";
        } else {
            v5_4 = ((com.yunke.helper.JsonBean) p1.b.get(p3)).getPickerViewText();
        }
        if ((p1.c.size() > 0) && (((java.util.ArrayList) p1.c.get(p3)).size() > 0)) {
            v6_1 = ((String) ((java.util.ArrayList) p1.c.get(p3)).get(p4));
        }
        String v1_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "if (options2Items.size >…tions1][options2] else \"\"");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "opt1tx");
        String v1_9 = v5_4.substring(0, (v5_4.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "this as java.lang.String…ing(startIndex, endIndex)");
        String v3_2 = v6_1.substring(0, (v6_1.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "this as java.lang.String…ing(startIndex, endIndex)");
        if ((p2.getText() == null) || (android.text.TextUtils.isEmpty(p2.getText().toString()))) {
            String v4_7 = new StringBuilder();
            v4_7.append(v1_9);
            v4_7.append(v3_2);
            v1_10 = v4_7.toString();
        } else {
            String v4_8 = p2.getText();
            StringBuilder v5_11 = new StringBuilder();
            v5_11.append(v4_8);
            v5_11.append("#");
            v5_11.append(v1_9);
            v5_11.append(v3_2);
            v1_10 = v5_11.toString();
        }
        p2.setText(v1_10);
        return;
    }

    private final void d0(android.widget.TextView p12)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v5_2 = p12.getText().toString();
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$showSelectLabel$2 v1_1 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_2 = ((String[]) kotlin.text.StringsKt.split$default(v5_2, new String[] {","}), 0, 0, 6, 0).toArray(v1_1));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_2, v0_2.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$showSelectLabel$2(p12, this)).show();
        return;
    }

    public final void V()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.contactAddress.a(this));
        return;
    }

    protected void initView()
    {
        com.kyleduo.switchbutton.SwitchButton v0_7;
        com.yunke.helper.ui.databinding.ActivityContactAddressAddBinding v6 = 0;
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, 0, 0, new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$initView$1(this, 0), 3, 0);
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.getIntent();
        if (v0_1 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_1.getSerializableExtra("data");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type kotlin.collections.List<com.yunke.repository.db.table.PhoneAddressBookModel>");
        this.f = ((java.util.List) v0_7);
        com.kyleduo.switchbutton.SwitchButton v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.titleBar.a(this, "添加手机联系人");
        com.kyleduo.switchbutton.SwitchButton v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.tvMessage1.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.tvMessage2.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.tvMessage3.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.tvMessage4.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tvMessage5.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.tvMessage6.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.tvNotRegion.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.tvRegion.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_36 = this.a;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        v0_36.tvAdd.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.tvNotAdd.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_40 = this.a;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.btn.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_42 = this.a;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.clSleep.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.cityButton.setOnClickListener(new com.yunke.helper.ui.contactAddress.b(this));
        com.kyleduo.switchbutton.SwitchButton v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvLabel.setOnClickListener(new com.yunke.helper.ui.contactAddress.c(this));
        com.kyleduo.switchbutton.SwitchButton v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.groupCity.setVisibility(8);
        com.kyleduo.switchbutton.SwitchButton v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvNotRegion.setSelected(1);
        com.kyleduo.switchbutton.SwitchButton v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvNotAdd.setSelected(1);
        com.kyleduo.switchbutton.SwitchButton v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.switchRemark.setChecked(1);
        com.kyleduo.switchbutton.SwitchButton v0_15 = this.a;
        if (v0_15 != null) {
            v6 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v6.switchButton.setChecked(1);
        this.X();
        this.V();
        this.T(this);
        this.Y();
        return;
    }

    public void onClick(android.view.View p17)
    {
        String v3_11;
        java.util.List v2_0 = 0;
        if (p17 == null) {
            v3_11 = 0;
        } else {
            v3_11 = Integer.valueOf(p17.getId());
        }
        boolean v4_6 = this.a;
        if (!v4_6) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        boolean v4_14 = v4_6.tvMessage1.getId();
        if ((v3_11 == null) || (v3_11.intValue() != v4_14)) {
            boolean v4_23 = this.a;
            if (!v4_23) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_23 = 0;
            }
            boolean v4_27 = v4_23.tvMessage2.getId();
            if ((v3_11 == null) || (v3_11.intValue() != v4_27)) {
                boolean v4_28 = this.a;
                if (!v4_28) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_28 = 0;
                }
                boolean v4_30 = v4_28.tvMessage3.getId();
                if ((v3_11 == null) || (v3_11.intValue() != v4_30)) {
                    boolean v4_32 = this.a;
                    if (!v4_32) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_32 = 0;
                    }
                    boolean v4_34 = v4_32.tvMessage4.getId();
                    if ((v3_11 == null) || (v3_11.intValue() != v4_34)) {
                        boolean v4_35 = this.a;
                        if (!v4_35) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_35 = 0;
                        }
                        boolean v4_37 = v4_35.tvMessage5.getId();
                        if ((v3_11 == null) || (v3_11.intValue() != v4_37)) {
                            boolean v4_38 = this.a;
                            if (!v4_38) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v4_38 = 0;
                            }
                            boolean v4_40 = v4_38.tvMessage6.getId();
                            if ((v3_11 == null) || (v3_11.intValue() != v4_40)) {
                                boolean v4_41 = this.a;
                                if (!v4_41) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_41 = 0;
                                }
                                boolean v4_43 = v4_41.tvNotRegion.getId();
                                boolean v6_0 = 0;
                                if ((v3_11 == null) || (v3_11.intValue() != v4_43)) {
                                    boolean v4_0 = this.a;
                                    if (!v4_0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v4_0 = 0;
                                    }
                                    boolean v4_2 = v4_0.tvRegion.getId();
                                    if ((v3_11 == null) || (v3_11.intValue() != v4_2)) {
                                        boolean v4_12 = this.a;
                                        if (!v4_12) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v4_12 = 0;
                                        }
                                        boolean v4_15 = v4_12.tvNotAdd.getId();
                                        if ((v3_11 == null) || (v3_11.intValue() != v4_15)) {
                                            boolean v4_16 = this.a;
                                            if (!v4_16) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v4_16 = 0;
                                            }
                                            boolean v4_18 = v4_16.tvAdd.getId();
                                            if ((v3_11 == null) || (v3_11.intValue() != v4_18)) {
                                                int v1_3 = this.a;
                                                if (v1_3 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_3 = 0;
                                                }
                                                int v1_5 = v1_3.btn.getId();
                                                if ((v3_11 == null) || (v3_11.intValue() != v1_5)) {
                                                    java.util.List v2_5;
                                                    int v1_48 = this.a;
                                                    if (v1_48 != 0) {
                                                        v2_5 = v1_48;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v2_5 = 0;
                                                    }
                                                    int v1_50 = v2_5.clSleep.getId();
                                                    if ((v3_11 != null) && (v3_11.intValue() == v1_50)) {
                                                        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.SelectorTimeDialog(this, this.d, this.e).Y(new com.yunke.helper.ui.contactAddress.ContactAddressAddActivity$onClick$1(this))).P();
                                                    }
                                                } else {
                                                    if (com.yunke.helper.f0.a()) {
                                                        if (!com.yunke.common.utils.b0.n()) {
                                                            int v1_8 = this.g;
                                                            if (v1_8 != 1) {
                                                                if (v1_8 != 2) {
                                                                    if ((v1_8 == 0) || (this.h == 0)) {
                                                                        new com.yunke.helper.r0(this).show();
                                                                        return;
                                                                    }
                                                                } else {
                                                                    new com.yunke.helper.s0(this, 0, 149).show();
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        int v1_9 = this.a;
                                                        if (v1_9 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_9 = 0;
                                                        }
                                                        int v1_12;
                                                        if (!v1_9.tvRegion.isSelected()) {
                                                            v1_12 = "";
                                                        } else {
                                                            int v1_13 = this.a;
                                                            if (v1_13 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v1_13 = 0;
                                                            }
                                                            v1_12 = v1_13.etCity.getText().toString();
                                                        }
                                                        String v3_10 = v1_12;
                                                        int v1_16 = this.a;
                                                        if (v1_16 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_16 = 0;
                                                        }
                                                        boolean v4_26 = v1_16.tvAdd.isSelected();
                                                        int v1_18 = this.a;
                                                        if (v1_18 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_18 = 0;
                                                        }
                                                        java.util.List v11_1;
                                                        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_18.tvLabel.getText().toString()).toString())) {
                                                            int v1_25 = this.a;
                                                            if (v1_25 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v1_25 = 0;
                                                            }
                                                            v11_1 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.trim(v1_25.tvLabel.getText().toString()).toString(), new String[] {","}), 0, 0, 6, 0);
                                                        } else {
                                                            v11_1 = 0;
                                                        }
                                                        if ((com.yunke.common.utils.b0.n()) || (this.g != 1)) {
                                                            int v1_34 = this.f;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_34);
                                                            int v1_35 = v1_34.size();
                                                        } else {
                                                            v1_35 = this.h;
                                                        }
                                                        boolean v6_5;
                                                        boolean v6_4 = this.f;
                                                        if (!v6_4) {
                                                            v6_5 = 0;
                                                        } else {
                                                            v6_5 = Integer.valueOf(v6_4.size());
                                                        }
                                                        int v1_37;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                                                        if (v6_5.intValue() <= v1_35) {
                                                            int v1_36 = this.f;
                                                            if (v1_36 == 0) {
                                                                v1_37 = 0;
                                                            } else {
                                                                v1_35 = v1_36.size();
                                                                v1_37 = Integer.valueOf(v1_35);
                                                            }
                                                        }
                                                        boolean v7_6 = new StringBuilder();
                                                        v7_6.append("maxCount");
                                                        v7_6.append(v1_37);
                                                        com.yunke.util.LogUtils.a.c(v7_6.toString());
                                                        boolean v6_9 = this.a;
                                                        if (!v6_9) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v6_9 = 0;
                                                        }
                                                        boolean v6_12 = v6_9.etVerify.getText().toString();
                                                        boolean v7_8 = 0;
                                                        java.util.List v2_3 = this.f;
                                                        boolean v8_2 = this.a;
                                                        if (!v8_2) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v8_2 = 0;
                                                        }
                                                        boolean v8_5 = v8_2.etAdd.getText().toString();
                                                        int v9_1 = this.a;
                                                        if (v9_1 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v9_1 = 0;
                                                        }
                                                        int v9_3 = v9_1.switchRemark.isChecked();
                                                        int v10_1 = this.a;
                                                        if (v10_1 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v10_1 = 0;
                                                        }
                                                        int v10_3 = v10_1.switchPer.isChecked();
                                                        String v12_0 = this.a;
                                                        if (v12_0 != null) {
                                                            v7_8 = v12_0;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        if (com.yunke.helper.task.m4.Z2(this, v6_12, v2_3, v3_10, v4_26, v8_5, v9_3, v10_3, v7_8.switchButton.isChecked(), this.d, this.e, v11_1, String.valueOf(v1_37))) {
                                                            if ((!com.yunke.common.utils.b0.n()) && (this.g == 1)) {
                                                                com.yunke.helper.task.data.b0.b(149, this.h);
                                                            }
                                                            this.finish();
                                                            return;
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        String v3_6 = this.a;
                                        if (v3_6 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_6 = 0;
                                        }
                                        String v3_7 = v3_6.tvNotAdd;
                                        boolean v4_19 = this.a;
                                        if (!v4_19) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v4_19 = 0;
                                        }
                                        v3_7.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p17, v4_19.tvNotAdd));
                                        String v3_8 = this.a;
                                        if (v3_8 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_8 = 0;
                                        }
                                        String v3_9 = v3_8.tvAdd;
                                        boolean v4_22 = this.a;
                                        if (v4_22) {
                                            v2_0 = v4_22;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v3_9.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p17, v2_0.tvAdd));
                                        return;
                                    }
                                }
                                String v3_0 = this.a;
                                if (v3_0 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_0 = 0;
                                }
                                String v3_1 = v3_0.tvNotRegion;
                                boolean v4_3 = this.a;
                                if (!v4_3) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_3 = 0;
                                }
                                v3_1.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p17, v4_3.tvNotRegion));
                                String v3_2 = this.a;
                                if (v3_2 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_2 = 0;
                                }
                                String v3_3 = v3_2.tvRegion;
                                boolean v4_7 = this.a;
                                if (!v4_7) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_7 = 0;
                                }
                                v3_3.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p17, v4_7.tvRegion));
                                String v3_4 = this.a;
                                if (v3_4 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_4 = 0;
                                }
                                String v3_5 = v3_4.groupCity;
                                boolean v4_11 = this.a;
                                if (v4_11) {
                                    v2_0 = v4_11;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(p17, v2_0.tvNotRegion)) {
                                    v6_0 = 8;
                                }
                                v3_5.setVisibility(v6_0);
                                return;
                            }
                        }
                    }
                }
            }
        }
        String v3_16 = this.a;
        if (v3_16 != null) {
            v2_0 = v3_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v2_10 = v2_0.etVerify;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p17, "null cannot be cast to non-null type android.widget.TextView");
        v2_10.setText(((android.widget.TextView) p17).getText().toString());
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityContactAddressAddBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ntactAddressAddActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
