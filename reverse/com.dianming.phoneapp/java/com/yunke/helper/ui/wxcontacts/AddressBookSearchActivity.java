package com.yunke.helper.ui.wxcontacts;
public final class AddressBookSearchActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding a;
    private com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter b;
    private final kotlin.Lazy c;
    private String d;
    private int e;
    private String f;
    private String g;
    private android.text.TextWatcher h;
    private com.chad.library.adapter.base.listener.OnItemClickListener i;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener j;

    static AddressBookSearchActivity()
    {
        return;
    }

    public AddressBookSearchActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel), new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$textWatcher$1(this);
        this.i = new com.yunke.helper.ui.wxcontacts.k(this);
        this.j = new com.yunke.helper.ui.wxcontacts.l(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.a0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.R(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.Z(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String M(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter N(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel O(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0)
    {
        return p0.X();
    }

    public static final synthetic void P(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0, String p1)
    {
        p0.d = p1;
        return;
    }

    private final void Q()
    {
        android.widget.EditText v0_0 = this.a;
        android.text.TextWatcher v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvCancel.setOnClickListener(new com.yunke.helper.ui.wxcontacts.m(this));
        android.widget.EditText v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etSearch.addTextChangedListener(this.h);
        return;
    }

    private static final void R(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final void S()
    {
        this.X().a().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$bindLiveData$1(this)));
        this.X().c().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$bindLiveData$2(this)));
        return;
    }

    private final boolean T(com.yunke.repository.db.table.WechatFriendInformationModel p4)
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

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel X()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel) this.c.getValue());
    }

    private final void Y()
    {
        com.yunke.helper.widget.EmptyOperationView v0_1 = new com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        com.yunke.helper.widget.EmptyOperationView v0_2 = this.b;
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemClickListener(this.i);
        com.yunke.helper.widget.EmptyOperationView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.j);
        com.yunke.helper.widget.EmptyOperationView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addChildClickViewIds(new int[] {2131363831, 2131363839, 2131365941}));
        com.yunke.helper.widget.EmptyOperationView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.helper.widget.EmptyOperationView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rvArticleSearch.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.widget.EmptyOperationView v0_9 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v1_2 = androidx.core.content.ContextCompat.getDrawable(this, 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_9.setDrawable(v1_2);
        String v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvArticleSearch.addItemDecoration(v0_9);
        com.yunke.helper.widget.EmptyOperationView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        com.yunke.helper.widget.EmptyOperationView v0_11 = v0_10.rvArticleSearch;
        String v1_5 = this.b;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_11.setAdapter(v1_5);
        com.yunke.helper.widget.EmptyOperationView v0_12 = this.b;
        if (v0_12 != null) {
            v3 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this, "未搜索到相关通讯录好友"));
        return;
    }

    private static final void Z(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        String v5_2 = p4.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_2 = 0;
        }
        String v5_5 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v5_2.getData().get(p7));
        boolean v6_3 = p6.getId();
        int v3 = 2;
        if (v6_3 == 2131363831) {
            boolean v6_4 = v5_5.getChannel();
            if ((!v6_4) || ((v6_4.intValue() != 2) || (v5_5.getFriendWxId() != null))) {
                String v5_8;
                if (kotlin.text.StringsKt.startsWith$default(v5_5.getFriendWxId(), "wxid", 0, 2, 0)) {
                    if (v5_5.getFriendRemark() != null) {
                        boolean v6_11 = v5_5.getFriendRemark();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_11);
                        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v6_11).toString())) {
                            v5_8 = v5_5.getFriendRemark();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                            com.yunke.helper.task.m4.p4(p4, v5_8);
                            return;
                        }
                    }
                    v5_8 = v5_5.getFriendNickName();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                } else {
                    v5_8 = v5_5.getFriendWxId();
                }
                com.yunke.helper.task.m4.p4(p4, v5_8);
                return;
            } else {
                com.yunke.helper.task.m4.z2(p4, v5_5.getFriendPhoneRemark(), v5_5.getFriendNickName());
                return;
            }
        } else {
            if (v6_3 == 2131363839) {
                if (!p4.T(v5_5)) {
                    com.yunke.helper.util.f.a("该手机号为空");
                    return;
                } else {
                    boolean v6_16 = v5_5.getFriendPhone();
                    if (v5_5.getCompanyWechat() == null) {
                        v3 = 1;
                    } else {
                        int v7_3 = v5_5.getCompanyWechat();
                        if ((v7_3 != 0) && (v7_3.intValue() == 0)) {
                        }
                    }
                    com.yunke.helper.task.m4.d5(p4, v6_16, v3, v5_5, p4.X().b());
                    return;
                }
            } else {
                if (v6_3 == 2131365941) {
                    new com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment().r(0, v5_5.getSalesProgressStr()).u(new com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$onItemChildClickListener$1$1(p4, v5_5, p7)).show(p4.getSupportFragmentManager(), "");
                    return;
                } else {
                    return;
                }
            }
        }
    }

    private static final void a0(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 1>");
        android.content.Intent v4_3 = new android.content.Intent(p3, com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity);
        String v5_1 = p3.b;
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v0_1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_1 = 0;
        }
        v4_3.putExtra("userId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v5_1.getData().get(p6)).getUserId());
        String v5_6 = p3.b;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_6 = 0;
        }
        v4_3.putExtra("userWxId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v5_6.getData().get(p6)).getUserWxId());
        String v5_11 = p3.b;
        if (v5_11 != null) {
            v0_1 = v5_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v4_3.putExtra("friendWxId", ((com.yunke.repository.db.table.WechatFriendInformationModel) v0_1.getData().get(p6)).getFriendWxId());
        v4_3.putExtra("labelName", p3.g);
        p3.startActivity(v4_3);
        return;
    }

    public final int U()
    {
        return this.e;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener V()
    {
        return this.j;
    }

    public final String W()
    {
        return this.f;
    }

    public final void b0(int p1)
    {
        this.e = p1;
        return;
    }

    public final void c0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void initView()
    {
        this.Y();
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.overridePendingTransition(2130771982, 2130771983);
        String v2_3 = com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(LayoutInflater.f…dressBookSearchActivity))");
        this.a = v2_3;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        this.setContentView(v2_3.getRoot());
        this.X().extras(this.getIntent().getExtras());
        String v2_7 = this.getIntent().getStringExtra("titleLabelName");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7, "null cannot be cast to non-null type kotlin.String");
        this.g = v2_7;
        this.initView();
        this.S();
        this.Q();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
        return;
    }
}
