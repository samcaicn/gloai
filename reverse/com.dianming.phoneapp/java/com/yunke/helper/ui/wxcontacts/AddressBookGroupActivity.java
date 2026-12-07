package com.yunke.helper.ui.wxcontacts;
public final class AddressBookGroupActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int n = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter c;
    private android.view.View d;
    private String e;
    private int f;
    private int g;
    private String h;
    private boolean i;
    private java.util.ArrayList j;
    private java.util.ArrayList k;
    private com.chad.library.adapter.base.listener.OnItemClickListener l;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener m;

    static AddressBookGroupActivity()
    {
        return;
    }

    public AddressBookGroupActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel), new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$special$$inlined$viewModels$default$3(0, this));
        this.e = "";
        this.h = "";
        this.j = new java.util.ArrayList();
        this.k = new java.util.ArrayList();
        this.l = new com.yunke.helper.ui.wxcontacts.d(this);
        this.m = new com.yunke.helper.ui.wxcontacts.e(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.n0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.m0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.o0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding M(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.a;
    }

    public static final synthetic android.view.View N(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String O(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, String p1, java.util.List p2, String p3)
    {
        return p0.c0(p1, p2, p3);
    }

    public static final synthetic String P(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter Q(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.ArrayList R(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.k;
    }

    public static final synthetic java.util.List S(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, String p1, java.util.List p2)
    {
        return p0.d0(p1, p2);
    }

    public static final synthetic java.util.ArrayList T(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel U(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        return p0.i0();
    }

    public static final synthetic void V(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        p0.t0();
        return;
    }

    private final void W()
    {
        this.i0().k().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$1(this)));
        this.i0().h().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$2(this)));
        this.i0().f().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$3(this)));
        return;
    }

    private final void X()
    {
        java.util.Iterator v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData().iterator();
        while (v0_3.hasNext()) {
            ((com.yunke.repository.db.table.WechatFriendInformationModel) v0_3.next()).setSelect(0);
        }
        return;
    }

    private final boolean Y(com.yunke.repository.db.table.WechatFriendInformationModel p2)
    {
        if ((p2.getFriendPhone() == null) || (android.text.TextUtils.isEmpty(p2.getFriendPhone()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean Z(com.yunke.repository.db.table.WechatFriendInformationModel p4)
    {
        if ((p4.getFriendPhone() == null) || (android.text.TextUtils.isEmpty(p4.getFriendPhone()))) {
            return 0;
        } else {
            int v4_1 = p4.getCompanyWechat();
            if ((v4_1 == 0) || (v4_1.intValue() != 1)) {
                if ((v4_1 == 0) || (v4_1.intValue() != 2)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        }
    }

    private final String c0(String p9, java.util.List p10, String p11)
    {
        String v0_1 = new java.util.ArrayList();
        v0_1.addAll(kotlin.text.StringsKt.split$default(p9, new String[] {"，"}), 0, 0, 6, 0));
        v0_1.remove(p11);
        String v11_2 = new StringBuilder();
        v11_2.append("arrayList    ");
        v11_2.append(v0_1);
        com.yunke.util.LogUtils.a.c(v11_2.toString());
        String v9_3 = p10.iterator();
        while (v9_3.hasNext()) {
            com.yunke.util.LogUtils v10_6 = ((String) v9_3.next());
            if (!v0_1.contains(v10_6)) {
                v0_1.add(v10_6);
            }
        }
        String v9_4 = v0_1.iterator();
        com.yunke.util.LogUtils v10_2 = "";
        while (v9_4.hasNext()) {
            String v11_10 = ((String) v9_4.next());
            String v0_4 = new StringBuilder();
            v0_4.append(v10_2);
            v0_4.append(v11_10);
            v0_4.append("，");
            v10_2 = v0_4.toString();
        }
        String v9_7 = v10_2.substring(0, (v10_2.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "this as java.lang.String…ing(startIndex, endIndex)");
        String v11_7 = new StringBuilder();
        v11_7.append("newLabel");
        v11_7.append(v9_7);
        com.yunke.util.LogUtils.a.c(v11_7.toString());
        return v9_7;
    }

    private final java.util.List d0(String p8, java.util.List p9)
    {
        java.util.List v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {"，"}), 0, 0, 6, 0);
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v9_1 = p9.iterator();
        while (v9_1.hasNext()) {
            String v1_2 = ((String) v9_1.next());
            if (!v8_1.contains(v1_2)) {
                v0_2.add(v1_2);
            }
        }
        return v0_2;
    }

    private final boolean h0(boolean p2, boolean p3)
    {
        int v2_6;
        if (p2 == 0) {
            v2_6 = "0";
        } else {
            v2_6 = "1";
        }
        if (p3 == null) {
            this.j.add(v2_6);
        } else {
            this.j.remove(v2_6);
        }
        this.j.toString();
        if ((this.j.size() != 0) && (!this.j.contains("0"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel i0()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel) this.b.getValue());
    }

    private final void initLiveData()
    {
        androidx.lifecycle.LiveData v0_1 = this.i0().c();
        if (v0_1 != null) {
            v0_1.observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$initLiveData$1(this)));
        }
        return;
    }

    private final void initView()
    {
        this.f = this.getIntent().getIntExtra("type", 0);
        this.e = String.valueOf(this.getIntent().getStringExtra("labelName"));
        this.l0();
        com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding v2_0 = 0;
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = android.view.LayoutInflater.from(this).inflate(2131559515, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "from(this@AddressBookGro…dress_group_header, null)");
        this.d = v0_4;
        this.k0();
        this.i0().extras(this.getIntent().getExtras());
        this.initLiveData();
        this.j.clear();
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvEnsure.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvCheckAll.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_12 = this.a;
        if (v0_12 != null) {
            v2_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.clMultiSelect.setVisibility(8);
        this.j0();
        return;
    }

    private final void j0()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clLabels.setOnClickListener(this);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clTop.setOnClickListener(this);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clEdit.setOnClickListener(this);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvCheckAll.setOnClickListener(this);
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 != null) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.ivShareWindow.setOnClickListener(this);
        return;
    }

    private final void k0()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemClickListener(this.l);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemChildClickListener(this.m);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.c;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.addChildClickViewIds(new int[] {2131363831, 2131363839, 2131365941, 2131363470, 2131363627}));
        new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.rvContacts.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.rvContacts;
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v3 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_10.setAdapter(v3);
        return;
    }

    private final void l0()
    {
        android.widget.ImageView v0_0 = this.f;
        com.yunke.helper.ui.wxcontacts.c v1_0 = 0;
        String v3 = "客户列表";
        if (v0_0 != null) {
            if (v0_0 == 1) {
                v3 = "7日内沟通";
            } else {
                if (v0_0 == 2) {
                    v3 = "标星客户";
                } else {
                    if (v0_0 == 3) {
                        android.widget.ImageView v0_3;
                        if (!android.text.TextUtils.isEmpty(this.e)) {
                            v0_3 = this.e;
                        } else {
                            v0_3 = "好友列表";
                        }
                        v3 = v0_3;
                        android.widget.ImageView v0_4 = this.a;
                        if (v0_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_4 = 0;
                        }
                        v0_4.ivShareWindow.setVisibility(0);
                    }
                }
            }
        }
        android.widget.ImageView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.titleBar.a(this, v3);
        android.widget.ImageView v0_8 = this.a;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clSearch.setOnClickListener(new com.yunke.helper.ui.wxcontacts.c(this));
        return;
    }

    private static final void m0(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2, com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity);
        v3_2.putExtra("type", p2.f);
        v3_2.putExtra("labelName", p2.e);
        String v0_0 = p2.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v3_2.putExtra("titleLabelName", v0_0.titleBar.getTitleText());
        p2.startActivity(v3_2);
        return;
    }

    private static final void n0(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        if (!p5.i) {
            String v6_7 = p5.c;
            if (v6_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v6_7 = 0;
            }
            String v6_11 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v6_7.getData().get(p8));
            int v1 = 2;
            switch (p7.getId()) {
                case 2131363470:
                    if (!p5.Y(v6_11)) {
                        com.yunke.helper.util.f.a("该手机号为空");
                        return;
                    } else {
                        String v6_5 = v6_11.getFriendPhone();
                        int v8_4 = new StringBuilder();
                        v8_4.append("tel:");
                        v8_4.append(v6_5);
                        p5.startActivity(new android.content.Intent("android.intent.action.DIAL", android.net.Uri.parse(v8_4.toString())));
                        return;
                    }
                case 2131363627:
                    if (!p5.Y(v6_11)) {
                        com.yunke.helper.util.f.a("该手机号为空");
                        return;
                    } else {
                        String v6_16 = v6_11.getFriendPhone();
                        boolean v7_1 = new StringBuilder();
                        v7_1.append("smsto:");
                        v7_1.append(v6_16);
                        boolean v7_3 = new android.content.Intent("android.intent.action.SENDTO", android.net.Uri.parse(v7_1.toString()));
                        v7_3.putExtra("sms_body", "");
                        p5.startActivity(v7_3);
                        return;
                    }
                case 2131363831:
                    String v6_15;
                    if (kotlin.text.StringsKt.startsWith$default(v6_11.getFriendWxId(), "wxid", 0, 2, 0)) {
                        if (v6_11.getFriendRemark() != null) {
                            boolean v7_16 = v6_11.getFriendRemark();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_16);
                            if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_16).toString())) {
                                v6_15 = v6_11.getFriendRemark();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_15);
                                com.yunke.helper.task.m4.p4(p5, v6_15);
                                return;
                            }
                        }
                        v6_15 = v6_11.getFriendNickName();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_15);
                    } else {
                        v6_15 = v6_11.getFriendWxId();
                    }
                    com.yunke.helper.task.m4.p4(p5, v6_15);
                    return;
                case 2131363839:
                    if (!p5.Z(v6_11)) {
                        com.yunke.helper.util.f.a("该手机号为空");
                        return;
                    } else {
                        boolean v7_12 = v6_11.getFriendPhone();
                        if (v6_11.getCompanyWechat() == null) {
                            v1 = 1;
                        } else {
                            int v8_7 = v6_11.getCompanyWechat();
                            if ((v8_7 != 0) && (v8_7.intValue() == 0)) {
                            }
                        }
                        com.yunke.helper.task.m4.d5(p5, v7_12, v1, v6_11, p5.i0().d());
                        return;
                    }
                case 2131365941:
                    new com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment().r(0, v6_11.getSalesProgressStr()).u(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$onItemChildClickListener$1$1(p5, v6_11, p8)).show(p5.getSupportFragmentManager(), "");
                    return;
            }
        }
        return;
    }

    private static final void o0(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v1 = 0;
        if (p4.i) {
            com.yunke.repository.db.table.WechatFriendInformationModel v5_1 = p4.c;
            if (v5_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v5_1 = 0;
            }
            com.yunke.repository.db.table.WechatFriendInformationModel v5_4 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v5_1.getData().get(p7));
            String v7_1 = p4.a;
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_1 = 0;
            }
            String v7_4;
            if (!p4.h0(v5_4.getTop(), v5_4.getSelect())) {
                v7_4 = "取消批量置顶";
            } else {
                v7_4 = "批量置顶";
            }
            v7_1.tvTop.setText(v7_4);
            v5_4.setSelect((v5_4.getSelect() ^ 1));
            if (!v5_4.getSelect()) {
                p4.k.remove(v5_4);
            } else {
                p4.k.add(v5_4);
            }
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v4_1 = p4.c;
            if (v4_1 != null) {
                v1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.notifyDataSetChanged();
            return;
        } else {
            com.yunke.repository.db.table.WechatFriendInformationModel v5_7 = new android.content.Intent();
            int v2_1 = p4.c;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_1 = 0;
            }
            v5_7.putExtra("userId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v2_1.getData().get(p7)).getUserId());
            int v2_6 = p4.c;
            if (v2_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_6 = 0;
            }
            v5_7.putExtra("userWxId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v2_6.getData().get(p7)).getUserWxId());
            int v2_11 = p4.c;
            if (v2_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_11 = 0;
            }
            v5_7.putExtra("friendWxId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v2_11.getData().get(p7)).getFriendWxId());
            String v7_8 = p4.a;
            if (v7_8 != null) {
                v1 = v7_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_7.putExtra("labelName", v1.titleBar.getTitleText());
            v5_7.setClass(p4, com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity);
            p4.startActivityForResult(v5_7, 1003);
            return;
        }
    }

    private final void r0()
    {
        android.widget.ImageView v0_1 = new java.util.ArrayList();
        int v1_1 = this.k.iterator();
        while (v1_1.hasNext()) {
            Class v2_4 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v1_1.next());
            v0_1.add(new com.yunke.common.net.entity.AddressBookChattingGroupEntity().setFriendWxid(v2_4.getFriendWxId()).setFriendNickName(v2_4.getFriendRemark()));
        }
        if (com.yunke.common.utils.b0.b("key_chatting_group_remind", 0)) {
            android.widget.ImageView v0_4 = new android.content.Intent();
            v0_4.putExtra("type", 1);
            v0_4.putExtra("labelName", this.e);
            v0_4.setClass(this, com.yunke.helper.ui.ChattingGroupSendFriendActivity);
            this.startActivity(v0_4);
        } else {
            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.N(this, "操作指引", 1, this.e);
        }
        android.widget.ImageView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.ivShareWindow.setVisibility(0);
        return;
    }

    private final void s0()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clSearch.setVisibility(8);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvEnsure.setVisibility(0);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvCheckAll.setVisibility(0);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 != null) {
            v1 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.ivEdit.setVisibility(8);
        return;
    }

    private final void t0()
    {
        boolean v0_0 = this.a;
        String v2 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvEnsure.setVisibility(8);
        boolean v0_1 = this.a;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvCheckAll.setVisibility(8);
        boolean v0_3 = this.a;
        if (!v0_3) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivEdit.setVisibility(0);
        boolean v0_5 = this.a;
        if (!v0_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clSearch.setVisibility(0);
        boolean v0_7 = this.a;
        if (!v0_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clMultiSelect.setVisibility(8);
        this.i = 0;
        boolean v0_9 = this.c;
        if (v0_9) {
            v2 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setSelect(this.i);
        return;
    }

    public final int a0()
    {
        return this.g;
    }

    public final boolean b0(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "labelList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "label");
        if (!android.text.TextUtils.isEmpty(p8)) {
            return kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0).contains(p9);
        } else {
            return 0;
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener e0()
    {
        return this.m;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener f0()
    {
        return this.l;
    }

    public final String g0()
    {
        return this.h;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p2 == -1) && (kotlin.jvm.internal.Intrinsics.areEqual(this.e, "标星客户"))) {
            com.yunke.util.LogUtils.a.c("------3333333onActivityResult");
            this.i0().extras(this.getIntent().getExtras());
        }
        return;
    }

    public void onClick(android.view.View p9)
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_20;
        java.util.ArrayList v0_0 = 0;
        if (p9 == null) {
            v9_20 = 0;
        } else {
            v9_20 = Integer.valueOf(p9.getId());
        }
        com.yunke.repository.db.table.WechatFriendInformationModel v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.repository.db.table.WechatFriendInformationModel v1_8 = v1_1.clEdit.getId();
        int v5 = 0;
        if ((v9_20 == null) || (v9_20.intValue() != v1_8)) {
            com.yunke.repository.db.table.WechatFriendInformationModel v1_22 = this.a;
            if (v1_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_22 = 0;
            }
            com.yunke.repository.db.table.WechatFriendInformationModel v1_24 = v1_22.tvCheckAll.getId();
            if ((v9_20 == null) || (v9_20.intValue() != v1_24)) {
                com.yunke.repository.db.table.WechatFriendInformationModel v1_10 = this.a;
                if (v1_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_10 = 0;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v1_12 = v1_10.clLabels.getId();
                if ((v9_20 == null) || (v9_20.intValue() != v1_12)) {
                    com.yunke.repository.db.table.WechatFriendInformationModel v1_14 = this.a;
                    if (v1_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_14 = 0;
                    }
                    com.yunke.repository.db.table.WechatFriendInformationModel v1_16 = v1_14.clTop.getId();
                    if ((v9_20 == null) || (v9_20.intValue() != v1_16)) {
                        com.yunke.repository.db.table.WechatFriendInformationModel v1_20 = this.a;
                        if (v1_20 != null) {
                            v0_0 = v1_20;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        java.util.ArrayList v0_9 = v0_0.ivShareWindow.getId();
                        if ((v9_20 != null) && (v9_20.intValue() == v0_9)) {
                            this.r0();
                        }
                        return;
                    } else {
                        this.t0();
                        if (this.j.size() > 0) {
                            com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_19 = this.j.contains("0");
                            java.util.ArrayList v0_6 = this.k.iterator();
                            while (v0_6.hasNext()) {
                                com.yunke.repository.db.table.WechatFriendInformationModel v1_19 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v0_6.next());
                                v1_19.setUpdateTime(new java.util.Date());
                                v1_19.setTop(v9_19);
                                v1_19.setSelect(0);
                            }
                            this.i0().x(this.k);
                        }
                        this.j.clear();
                        this.k.clear();
                        return;
                    }
                } else {
                    if (this.k.size() <= 0) {
                        com.yunke.helper.util.f.a("请选择");
                        return;
                    } else {
                        new com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment().o().r(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$onClick$1(this)).show(this.getSupportFragmentManager(), "");
                        return;
                    }
                }
            } else {
                this.j.clear();
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_1 = this.c;
                if (v9_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v9_1 = 0;
                }
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_3 = v9_1.getData().iterator();
                while (v9_3.hasNext()) {
                    com.yunke.repository.db.table.WechatFriendInformationModel v1_7 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v9_3.next());
                    this.h0(v1_7.getTop(), v1_7.getSelect());
                    v1_7.setSelect(1);
                    if (v5 == 0) {
                        v5 = (v1_7.getTop() ^ 1);
                    }
                }
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_4 = this.a;
                if (v9_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_4 = 0;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v1_2;
                if (v5 == 0) {
                    v1_2 = "取消批量置顶";
                } else {
                    v1_2 = "批量置顶";
                }
                v9_4.tvTop.setText(v1_2);
                this.k.clear();
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_7 = this.k;
                com.yunke.repository.db.table.WechatFriendInformationModel v1_4 = this.c;
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_4 = 0;
                }
                v9_7.addAll(v1_4.getData());
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_8 = this.c;
                if (v9_8 != null) {
                    v0_0 = v9_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v0_0.notifyDataSetChanged();
                return;
            }
        } else {
            if (!this.i) {
                this.s0();
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_26 = this.a;
                if (v9_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_26 = 0;
                }
                v9_26.clMultiSelect.setVisibility(0);
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_28 = this.a;
                if (v9_28 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_28 = 0;
                }
                v9_28.ivShareWindow.setVisibility(8);
            } else {
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_30 = this.a;
                if (v9_30 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_30 = 0;
                }
                v9_30.tvEnsure.setVisibility(8);
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_33 = this.a;
                if (v9_33 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_33 = 0;
                }
                v9_33.tvCheckAll.setVisibility(8);
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_35 = this.a;
                if (v9_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_35 = 0;
                }
                v9_35.clSearch.setVisibility(0);
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_37 = this.a;
                if (v9_37 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_37 = 0;
                }
                v9_37.ivEdit.setVisibility(0);
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_39 = this.a;
                if (v9_39 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_39 = 0;
                }
                v9_39.clMultiSelect.setVisibility(8);
                this.X();
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_41 = this.a;
                if (v9_41 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_41 = 0;
                }
                v9_41.ivShareWindow.setVisibility(0);
            }
            this.i = (this.i ^ 1);
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v9_45 = this.c;
            if (v9_45 != null) {
                v0_0 = v9_45;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_0.setSelect(this.i);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_2 = com.yunke.helper.ui.databinding.ActivityAddressBookGroupBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(LayoutInflater.f…ddressBookGroupActivity))");
        this.a = v2_2;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        this.setContentView(v2_2.getRoot());
        this.initView();
        this.W();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void p0(int p1)
    {
        this.g = p1;
        return;
    }

    public final void q0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void refreshData(com.yunke.helper.event.AddressBookGroupEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        com.yunke.util.LogUtils.a.c("刷剧刷新--------");
        this.i0().extras(this.getIntent().getExtras());
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.m = p2;
        return;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.l = p2;
        return;
    }
}
