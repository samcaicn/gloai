package com.yunke.helper.ui.wxcontacts;
public final class AddressBookCustomerLabelsModifyActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding a;
    private final kotlin.Lazy b;
    private String c;

    static AddressBookCustomerLabelsModifyActivity()
    {
        return;
    }

    public AddressBookCustomerLabelsModifyActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelModifyViewModel), new com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = "";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding J(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.List K(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity p0, String p1, String p2, String p3, java.util.List p4)
    {
        return p0.N(p1, p2, p3, p4);
    }

    public static final synthetic String L(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelModifyViewModel M(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity p0)
    {
        return p0.Q();
    }

    private final java.util.List N(String p5, String p6, String p7, java.util.List p8)
    {
        com.yunke.util.LogUtils v5_2 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendLabelDao().wechatFriendLabelQueryFriendsLabels(p5, p6, p7);
        String v6_5 = p8.iterator();
        while (v6_5.hasNext()) {
            StringBuilder v7_5 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v6_5.next());
            String v0_3 = v7_5.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "label.labelName");
            v7_5.d(this.R(v0_3, v5_2));
            String v1_1 = v7_5.b();
            StringBuilder v7_6 = v7_5.a();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("label.setmCheck ");
            v2_1.append(v1_1);
            v2_1.append(" name:  ");
            v2_1.append(v7_6);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
        }
        String v6_2 = com.yunke.util.GsonUtils.a.d(p8);
        StringBuilder v7_3 = new StringBuilder();
        v7_3.append("allLabels ");
        v7_3.append(v6_2);
        v7_3.append("}");
        com.yunke.util.LogUtils.a.c(v7_3.toString());
        return p8;
    }

    private final java.util.ArrayList O()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        java.util.Iterator v1_4 = v1_2.ll;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "binding.ll");
        java.util.Iterator v1_1 = androidx.core.view.ViewGroupKt.getChildren(v1_4).iterator();
        while (v1_1.hasNext()) {
            com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity v2_2 = ((android.view.View) v1_1.next());
            if ((v2_2 instanceof com.yunke.helper.ui.wxcontacts.view.WechatLabelView)) {
                com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity v2_4 = ((com.yunke.helper.ui.wxcontacts.view.WechatLabelView) v2_2).getData();
                String v4_1 = com.yunke.util.GsonUtils.a.d(v2_4);
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("------");
                v5_1.append(v4_1);
                com.yunke.util.LogUtils.a.c(v5_1.toString());
                v0_1.add(v2_4);
            }
        }
        return v0_1;
    }

    private final int P()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (!v0_0.rbCoverToWx.isChecked()) {
            return 2;
        } else {
            return 1;
        }
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelModifyViewModel Q()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelModifyViewModel) this.b.getValue());
    }

    private final boolean R(String p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p2, ((String) v3_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    private final boolean S(java.util.ArrayList p4, java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.addAll(p4);
        int v4_5 = v0_1.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "list.iterator()");
        while (v4_5.hasNext()) {
            String v1_0 = v4_5.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "iterator.next()");
            String v1_1 = ((String) v1_0);
            if (this.R(v1_1, p5)) {
                v4_5.remove();
                p5.remove(v1_1);
            }
        }
        if ((v0_1.size() <= 0) && (p5.size() <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void initLiveData()
    {
        this.Q().d().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity$initLiveData$1(this)));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_1 = this.getIntent().getStringExtra("title");
        this.c = this.getIntent().getStringExtra("friendWxid");
        com.yunke.view.TitlebarUI v1_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        if (android.text.TextUtils.isEmpty(v0_1)) {
            v0_1 = "标签管理";
        }
        v1_0.titleBar.a(this, v0_1);
        this.initLiveData();
        this.Q().a();
        android.widget.TextView v0_3 = this.a;
        if (v0_3 != null) {
            v2_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.tvBtn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p12)
    {
        String v12_2;
        java.util.ArrayList v0_0 = 0;
        if (p12 == null) {
            v12_2 = 0;
        } else {
            v12_2 = Integer.valueOf(p12.getId());
        }
        int v1_6 = this.a;
        if (v1_6 != 0) {
            v0_0 = v1_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.ArrayList v0_2 = v0_0.tvBtn.getId();
        if ((v12_2 != null) && (v12_2.intValue() == v0_2)) {
            com.yunke.common.utils.f.c(this);
            String v12_3 = this.O();
            java.util.ArrayList v0_4 = new java.util.ArrayList();
            String v12_4 = v12_3.iterator();
            int v1_1 = 0;
            while (v12_4.hasNext()) {
                boolean v2_12 = ((com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity) v12_4.next());
                if (!android.text.TextUtils.isEmpty(v2_12.b())) {
                    java.util.ArrayList v3_4 = v2_12.a();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "labelEntity.labelList");
                    if (!v3_4.isEmpty()) {
                        java.util.ArrayList v3_8 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendLabelDao();
                        java.util.ArrayList v4_2 = this.Q().b();
                        com.yunke.repository.db.table.WechatFriendInformationModel v5_7 = v2_12.b();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "labelEntity.wechatId");
                        String v7_10 = this.c;
                        String v8 = "";
                        if (v7_10 == null) {
                            v7_10 = "";
                        }
                        java.util.ArrayList v3_9 = v3_8.wechatFriendLabelQueryFriendsLabels(v4_2, v5_7, v7_10);
                        java.util.ArrayList v4_4 = new java.util.ArrayList();
                        String v7_12 = com.yunke.util.GsonUtils.a.d(v2_12.a());
                        boolean v9_1 = new StringBuilder();
                        v9_1.append("labelEntity.labelList  -----");
                        v9_1.append(v7_12);
                        com.yunke.util.LogUtils.a.c(v9_1.toString());
                        com.yunke.repository.db.table.WechatFriendInformationModel v5_1 = v2_12.a().iterator();
                        while (v5_1.hasNext()) {
                            String v7_8 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v5_1.next());
                            if ((v7_8.b()) && (!android.text.TextUtils.isEmpty(v7_8.a()))) {
                                v4_4.add(v7_8.a());
                            }
                        }
                        String v7_3 = com.yunke.util.GsonUtils.a.d(v4_4);
                        boolean v9_3 = new StringBuilder();
                        v9_3.append("-------");
                        v9_3.append(v7_3);
                        com.yunke.util.LogUtils.a.c(v9_3.toString());
                        com.yunke.repository.db.table.WechatFriendInformationModel v5_5 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendInformationDao();
                        String v7_6 = this.Q().b();
                        boolean v9_4 = v2_12.b();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "labelEntity.wechatId");
                        com.yunke.common.net.entity.AddressBookLabelSyncEntity v6_0 = this.c;
                        if (v6_0 == null) {
                            v6_0 = "";
                        }
                        com.yunke.repository.db.table.WechatFriendInformationModel v5_6 = v5_5.wechatFriendInfoQueryByFriendWxId(v7_6, v9_4, v6_0);
                        boolean v2_2 = new com.yunke.common.net.entity.AddressBookLabelSyncEntity().setUserWxid(v2_12.b()).setLabelList(v4_4);
                        if (v5_6 != null) {
                            v8 = v5_6.getFriendRemark();
                        }
                        v0_4.add(v2_2.setNikeName(v8));
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                        if ((this.S(v4_4, ((java.util.ArrayList) v3_9))) && (v1_1 == 0)) {
                            v1_1 = 1;
                        }
                    }
                }
            }
            com.yunke.common.utils.f.a();
            if (v1_1 == 0) {
                com.yunke.helper.util.f.a("当前没有改动，提示一下");
            } else {
                int v1_3 = com.yunke.util.GsonUtils.a.d(v0_4);
                boolean v2_8 = new StringBuilder();
                v2_8.append("10101010=------");
                v2_8.append(v1_3);
                com.yunke.util.LogUtils.a.c(v2_8.toString());
                if (com.yunke.helper.task.m4.b5(this, v0_4, this.P(), this.c, this.Q().b())) {
                    this.finish();
                    return;
                }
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…merLabelsModifyActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
