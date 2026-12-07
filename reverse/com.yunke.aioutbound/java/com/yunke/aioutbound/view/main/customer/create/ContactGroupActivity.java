package com.yunke.aioutbound.view.main.customer.create;
public final class ContactGroupActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    public static final synthetic int d;
    public final java.util.ArrayList a;
    public boolean b;
    public final em0 c;

    public ContactGroupActivity()
    {
        this.a = new java.util.ArrayList();
        this.c = new em0(new zl0(this, 0), new zl0(this, 1));
        return;
    }

    public final void h()
    {
        String v1_0 = this.a;
        this.c.e(v1_0);
        Class vtmp1 = v1_0.getClass();
        this.getSharedPreferences("create_customer_groups", 0).edit().putString("groups", kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.distinct(v1_0)), ",", 0, 0, 0, 62)).apply();
        return;
    }

    public final void initData()
    {
        java.util.List v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("请选择群组");
        }
        java.util.List v0_5 = this.getToolBarView();
        if (v0_5 != null) {
            v0_5.setAddResource(0);
        }
        em0 v2_0 = this.getToolBarView();
        if (v2_0 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_0, "编辑", 0, 0, 6, 0);
        }
        java.util.List v0_2 = ((com.yunke.aioutbound.databinding.ActivityContactGroupBinding) this.viewBinding());
        em0 v2_1 = this.c;
        if (v0_2 != null) {
            java.util.List v0_3 = v0_2.recyclerView;
            if (v0_3 != null) {
                v0_3.setAdapter(v2_1);
            }
        }
        java.util.List v0_4 = gm0.a;
        boolean v1_1 = this.getSharedPreferences("create_customer_groups", 0).getString("groups", 0);
        if ((v1_1) && (!kotlin.text.StringsKt.isBlank(v1_1))) {
            java.util.LinkedHashSet v3_5 = new java.util.LinkedHashSet();
            boolean v1_7 = ((Iterable) kotlin.text.StringsKt.S(kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(v1_1, "[", ""), "]", ""), "未分配", "客户"), new String[] {","}), 0, 6)).iterator();
            while (v1_7.hasNext()) {
                String v5_11 = kotlin.text.StringsKt.trim(((String) v1_7.next())).toString();
                if ((v5_11.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_11, "创建群组"))) {
                    if ((!v0_4.contains(v5_11)) && (!kotlin.text.StringsKt.Y(v5_11, "+"))) {
                        v3_5.add("+".concat(v5_11));
                    } else {
                        v3_5.add(v5_11);
                    }
                }
            }
            v0_4 = kotlin.collections.CollectionsKt.toMutableList(v3_5);
            if (!v0_4.contains("客户")) {
                v0_4.add(0, "客户");
            }
        }
        java.util.ArrayList v9_1 = this.a;
        v9_1.addAll(((java.util.Collection) v0_4));
        v2_1.e(v9_1);
        return;
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 2));
        }
        int v1_1;
        int v1_0 = ((com.yunke.aioutbound.databinding.ActivityContactGroupBinding) this.viewBinding());
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.layoutBottomAdd;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_1, new com.yunke.aioutbound.view.main.customer.create.a(this));
        return;
    }
}
