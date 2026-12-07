package com.yunke.helper.ui.wxcontacts;
public final class AddressBookImportActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.wxcontacts.adapter.AddressBookFriendAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    static AddressBookImportActivity()
    {
        return;
    }

    public AddressBookImportActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookImportViewModel), new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.wxcontacts.h(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.S(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.T(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.U(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding M(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookFriendAdapter N(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p0)
    {
        return p0.c;
    }

    private final void O()
    {
        this.Q().a().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$bindLiveData$1(this)));
        return;
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookImportViewModel Q()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookImportViewModel) this.b.getValue());
    }

    private final void R()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookFriendAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookFriendAdapter v3 = 0;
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
        v0_3.setOnItemChildClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addChildClickViewIds(new int[] {2131363831, 2131363470}));
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_5 = 0;
        }
        v0_5.rvContacts.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_7 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.rvContacts;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookFriendAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v3 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_8.setAdapter(v3);
        return;
    }

    private static final void S(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_4 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        if (v3_4.j()) {
            com.yunke.helper.task.m4.q2(p2);
            return;
        } else {
            android.content.Intent v3_2 = new android.content.Intent(p2, com.yunke.rpa.capture.ScreenCaptureRequestActivity);
            com.demon.core.DeMonActivityResult v0_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p2);
            if (v0_1 != null) {
                v0_1.c(v3_2, 0, new com.yunke.helper.ui.wxcontacts.AddressBookImportActivity$initView$lambda$1$$inlined$forActivityResult$default$1(p2));
                return;
            } else {
                return;
            }
        }
    }

    private static final void T(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.wxcontacts.ImportAddressBookWebActivity));
        return;
    }

    private static final void U(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        String v2_1 = p1.c;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        String v2_4 = ((com.yunke.repository.db.table.AddressBookFriendModel) v2_1.getData().get(p4));
        String v3_1 = p3.getId();
        if (v3_1 == 2131363470) {
            p1.startActivity(new android.content.Intent("android.intent.action.DIAL"));
            return;
        } else {
            if (v3_1 == 2131363831) {
                com.yunke.helper.task.m4.z2(p1, v2_4.getFriendPhoneRemark(), v2_4.getFriendNickName());
                return;
            } else {
                return;
            }
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener P()
    {
        return this.d;
    }

    protected void initView()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.wxcontacts.j v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "通讯录好友");
        this.R();
        this.O();
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_1 = 0;
        }
        v0_1.btn.setOnClickListener(new com.yunke.helper.ui.wxcontacts.i(this));
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
        }
        v1_0.image.setOnClickListener(new com.yunke.helper.ui.wxcontacts.j(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…dressBookImportActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
