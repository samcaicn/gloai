package com.yunke.helper.ui.inputAdd;
public final class InputAddMainActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityInputAddMainBinding a;
    private final kotlin.Lazy b;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator c;
    private com.yunke.helper.ui.inputAdd.InputAddMainActivity$OnClickActivityListener d;
    private com.yunke.helper.ui.inputAdd.InputAddMainActivity$OnClickActivityListener e;

    static InputAddMainActivity()
    {
        return;
    }

    public InputAddMainActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel), new com.yunke.helper.ui.inputAdd.InputAddMainActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.inputAdd.InputAddMainActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.inputAdd.InputAddMainActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(java.util.ArrayList p0, com.yunke.helper.ui.inputAdd.InputAddMainActivity p1)
    {
        com.yunke.helper.ui.inputAdd.InputAddMainActivity.N(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityInputAddMainBinding K(com.yunke.helper.ui.inputAdd.InputAddMainActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel L(com.yunke.helper.ui.inputAdd.InputAddMainActivity p0)
    {
        return p0.P();
    }

    private static final void N(java.util.ArrayList p5, com.yunke.helper.ui.inputAdd.InputAddMainActivity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        com.yunke.repository.db.AppDB$Companion v0_3 = new java.util.ArrayList();
        v0_3.addAll(p5);
        java.util.ArrayList v5_1 = com.yunke.repository.db.AppDB.Companion.get(p6).getInputAddDao();
        int v1_1 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNotNullAPPUser().userId");
        java.util.ArrayList v5_2 = v5_1.inputAddPersonQueryFriendAll(v1_1);
        if (v5_2 != null) {
            java.util.ArrayList v5_6 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(v5_2), new com.yunke.helper.ui.inputAdd.InputAddMainActivity$addData$1$1$delList$1(kotlin.collections.CollectionsKt.toSet(v0_3))), com.yunke.helper.ui.inputAdd.InputAddMainActivity$addData$1$1$delList$2.a));
            if (!v5_6.isEmpty()) {
                v0_3.removeAll(v5_6);
                java.util.ArrayList v5_7 = com.yunke.util.GsonUtils.a.d(v5_6);
                com.yunke.repository.db.table.InputAddPersonModel v3_5 = new StringBuilder();
                v3_5.append(v5_7);
                v3_5.append("已经存在");
                com.yunke.util.j.a("号码内容", v3_5.toString());
            }
        }
        if (!v0_3.isEmpty()) {
            java.util.ArrayList v5_12 = com.yunke.util.GsonUtils.a.d(v0_3);
            com.yunke.repository.db.table.InputAddPersonModel v3_7 = new StringBuilder();
            v3_7.append("保存到数据库的内容1：");
            v3_7.append(v5_12);
            com.yunke.util.j.a("号码内容", v3_7.toString());
            java.util.ArrayList v5_15 = new java.util.ArrayList();
            com.yunke.repository.db.AppDB$Companion v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                int v1_5 = ((String) v0_4.next());
                if (!android.text.TextUtils.isEmpty(v1_5)) {
                    com.yunke.repository.db.table.InputAddPersonModel v3_10 = new com.yunke.repository.db.table.InputAddPersonModel();
                    java.util.Date v4_4 = com.yunke.login.m1.a().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getNotNullAPPUser().userId");
                    v3_10.setUserId(v4_4);
                    v3_10.setCreateTime(new java.util.Date());
                    v3_10.setFriendKey(v1_5);
                    v3_10.setState(0);
                    v5_15.add(v3_10);
                }
            }
            com.yunke.repository.db.AppDB.Companion.get(p6).getInputAddDao().inputAddPersonInsertAll(v5_15);
            com.yunke.common.utils.f.a();
            return;
        } else {
            com.yunke.common.utils.f.a();
            return;
        }
    }

    private final com.yunke.helper.ui.inputAdd.InputAddMainActivity$OnClickActivityListener O()
    {
        com.yunke.helper.ui.inputAdd.InputAddMainActivity$OnClickActivityListener v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (v0_0.viewPager.getCurrentItem() != 0) {
            return this.e;
        } else {
            return this.d;
        }
    }

    private final com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel P()
    {
        return ((com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel) this.b.getValue());
    }

    private final void Q(java.util.List p5)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.c = v0_1;
        v0_1.setFollowTouch(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_2 = this.c;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdjustMode(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setSkimOver(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.setScrollPivotX(1050253722);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_5 = this.c;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_5 = 0;
        }
        v0_5.setAdapter(new com.yunke.helper.ui.inputAdd.InputAddMainActivity$initIndicator$1(p5, this));
        net.lucode.hackware.magicindicator.MagicIndicator v5_1 = this.c;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v5_1 = 0;
        }
        v5_1.o();
        net.lucode.hackware.magicindicator.MagicIndicator v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v5_4 = v5_2.magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_6 = this.c;
        if (v0_6 != null) {
            v3 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v5_4.setNavigator(v3);
        return;
    }

    private final void R(java.util.List p5)
    {
        com.yunke.helper.ui.inputAdd.InputAddMainActivity$initViewPager$2 v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityInputAddMainBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.viewPager.setAdapter(new com.yunke.helper.ui.inputAdd.InputAddMainActivity$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v5_1 = this.a;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.viewPager.registerOnPageChangeCallback(new com.yunke.helper.ui.inputAdd.InputAddMainActivity$initViewPager$2(this));
        return;
    }

    private final void initLiveData()
    {
        this.P().f().observe(this, new com.yunke.helper.ui.inputAdd.InputAddMainActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.inputAdd.InputAddMainActivity$initLiveData$1(this)));
        return;
    }

    public final void M(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        if (!p3.isEmpty()) {
            com.yunke.common.utils.f.b();
            com.yunke.repository.db.AppDB.Companion.get(this).runInTransaction(new com.yunke.helper.ui.inputAdd.a(p3, this));
            return;
        } else {
            return;
        }
    }

    public final void S(com.yunke.helper.ui.inputAdd.frag.InputAddedFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wallpaperFragment");
        this.e = p2;
        return;
    }

    public final void T(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wallpaperFragment");
        this.d = p2;
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "手动输入加人");
        com.yunke.common.net.entity.OperationCacheEntity v4_0 = com.yunke.common.utils.b0.h("key_input_add_setting", "");
        if (!android.text.TextUtils.isEmpty(v4_0)) {
            com.yunke.util.GsonUtils v5_1 = com.yunke.util.GsonUtils.a;
            com.yunke.common.net.entity.OperationCacheEntity v4_1 = v5_1.a(v4_0, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            com.yunke.common.net.entity.OperationCacheEntity v4_2 = ((com.yunke.common.net.entity.OperationCacheEntity) v4_1);
            if (!android.text.TextUtils.isEmpty(v4_2.getListPhone())) {
                java.util.ArrayList v7_0 = v4_2.getListPhone();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "operationCacheEntity.listPhone");
                java.util.List v6_6 = kotlin.text.StringsKt.split$default(v7_0, new String[] {"\n"}), 0, 0, 6, 0);
                java.util.ArrayList v7_2 = new java.util.ArrayList();
                v7_2.addAll(v6_6);
                this.M(v7_2);
                v4_2.setListPhone("");
                com.yunke.common.utils.b0.s("key_input_add_setting", v5_1.d(v4_2));
            }
        }
        android.widget.TextView v0_3 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {"未添加", "已添加"}));
        this.Q(v0_3);
        this.R(v0_3);
        this.initLiveData();
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clAll.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvInput.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvDelete.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvNext.setOnClickListener(this);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvClear.setOnClickListener(this);
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        android.widget.TextView v0_17 = v0_15.tvAllText;
        com.yunke.helper.ui.databinding.ActivityInputAddMainBinding v3_4 = this.a;
        if (v3_4 != null) {
            v1_0 = v3_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_1;
        if (!v1_0.checkbox.isChecked()) {
            v1_1 = "全选";
        } else {
            v1_1 = "取消全选";
        }
        v0_17.setText(v1_1);
        return;
    }

    public void onClick(android.view.View p9)
    {
        android.widget.CheckBox v9_20;
        int v0_0 = this.O();
        com.yunke.helper.ui.databinding.ActivityInputAddMainBinding v1_0 = 0;
        if (p9 == null) {
            v9_20 = 0;
        } else {
            v9_20 = Integer.valueOf(p9.getId());
        }
        int v2_3 = this.a;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        int v2_5 = v2_3.clAll.getId();
        String v5 = "全选";
        if ((v9_20 == null) || (v9_20.intValue() != v2_5)) {
            int v2_13 = this.a;
            if (v2_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_13 = 0;
            }
            int v2_15 = v2_13.tvInput.getId();
            if ((v9_20 == null) || (v9_20.intValue() != v2_15)) {
                int v2_16 = this.a;
                if (v2_16 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_16 = 0;
                }
                int v2_18 = v2_16.tvDelete.getId();
                if ((v9_20 == null) || (v9_20.intValue() != v2_18)) {
                    int v2_0 = this.a;
                    if (v2_0 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_0 = 0;
                    }
                    int v2_2 = v2_0.tvNext.getId();
                    if ((v9_20 == null) || (v9_20.intValue() != v2_2)) {
                        int v0_1 = this.a;
                        if (v0_1 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_1 = 0;
                        }
                        int v0_3 = v0_1.tvClear.getId();
                        if ((v9_20 != null) && (v9_20.intValue() == v0_3)) {
                            android.widget.CheckBox v9_9 = this.O();
                            if (v9_9 != null) {
                                v9_9.l(1);
                            }
                            android.widget.CheckBox v9_10 = this.a;
                            if (v9_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v9_10 = 0;
                            }
                            if (v9_10.checkbox.isChecked()) {
                                android.widget.CheckBox v9_13 = this.a;
                                if (v9_13 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v9_13 = 0;
                                }
                                v9_13.tvAllText.setText("全选");
                                android.widget.CheckBox v9_15 = this.a;
                                if (v9_15 != null) {
                                    v1_0 = v9_15;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v1_0.checkbox.setChecked(0);
                            }
                        }
                    } else {
                        if (v0_0 != 0) {
                            v0_0.b();
                            return;
                        }
                    }
                } else {
                    if (v0_0 != 0) {
                        v0_0.l(0);
                    }
                    android.widget.CheckBox v9_1 = this.a;
                    if (v9_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v9_1 = 0;
                    }
                    if (v9_1.checkbox.isChecked()) {
                        android.widget.CheckBox v9_4 = this.a;
                        if (v9_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v9_4 = 0;
                        }
                        v9_4.tvAllText.setText("全选");
                        android.widget.CheckBox v9_6 = this.a;
                        if (v9_6 != null) {
                            v1_0 = v9_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.checkbox.setChecked(0);
                        return;
                    }
                }
            } else {
                android.widget.CheckBox v9_27 = new android.content.Intent(this, com.yunke.helper.ui.inputAdd.InputNumberActivity);
                int v0_5 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                if (v0_5 != 0) {
                    v0_5.c(v9_27, 0, new com.yunke.helper.ui.inputAdd.InputAddMainActivity$onClick$$inlined$forActivityResult$default$1(this));
                    return;
                }
            }
        } else {
            android.widget.CheckBox v9_17 = this.a;
            if (v9_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_17 = 0;
            }
            android.widget.CheckBox v9_18 = v9_17.checkbox;
            int v2_6 = this.a;
            if (v2_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_6 = 0;
            }
            v9_18.setChecked((v2_6.checkbox.isChecked() ^ 1));
            android.widget.CheckBox v9_19 = this.a;
            if (v9_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_19 = 0;
            }
            android.widget.CheckBox v9_21 = v9_19.tvAllText;
            int v2_10 = this.a;
            if (v2_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_10 = 0;
            }
            if (v2_10.checkbox.isChecked()) {
                v5 = "取消全选";
            }
            v9_21.setText(v5);
            if (v0_0 != 0) {
                android.widget.CheckBox v9_22 = this.a;
                if (v9_22 != null) {
                    v1_0 = v9_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.c(v1_0.checkbox.isChecked());
                return;
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityInputAddMainBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@InputAddMainActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
