package com.yunke.helper.ui.wxcontacts;
public final class AddressBookSynchronousFriendsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding a;

    static AddressBookSynchronousFriendsActivity()
    {
        return;
    }

    public AddressBookSynchronousFriendsActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding J(com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void K(com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity p0)
    {
        p0.M();
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity p0)
    {
        p0.N();
        return;
    }

    private final void M()
    {
        int v0_4;
        if (com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendInformationDao().wechatFriendInformationQueryNewFriendCount() != 0) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        com.yunke.helper.task.m4.h4(this, v0_4, 0);
        return;
    }

    private final void N()
    {
        com.yunke.helper.task.m4.L4(this, 0);
        return;
    }

    protected void initView()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "同步好友");
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_1 = 0;
        }
        v0_1.ivAll.setOnClickListener(this);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
        }
        v1.ivQuick.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v1_0;
        String v0_0 = 0;
        if (p6 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p6.getId());
        }
        com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1 v2_0 = this.a;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v2_0 = 0;
        }
        com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1 v2_2 = v2_0.ivQuick.getId();
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1 v2_3 = this.a;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
                v2_3 = 0;
            }
            com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1 v2_5 = v2_3.ivAll.getId();
            if ((v1_0 != null) && (v1_0.intValue() == v2_5)) {
                com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v1_3 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                if (v1_3.j()) {
                    com.yunke.util.LogUtils v6_1 = p6.getId();
                    com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v1_5 = this.a;
                    if (v1_5 != null) {
                        v0_0 = v1_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
                    }
                    if (v6_1 != v0_0.ivQuick.getId()) {
                        com.yunke.util.LogUtils.a.c(" startSyncsAll()");
                        this.N();
                    } else {
                        com.yunke.util.LogUtils.a.c("startQuickSyncs");
                        this.M();
                        return;
                    }
                } else {
                    String v0_6 = new android.content.Intent(this, com.yunke.rpa.capture.ScreenCaptureRequestActivity);
                    com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v1_8 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                    if (v1_8 != null) {
                        v1_8.c(v0_6, 0, new com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1(p6, this));
                        return;
                    } else {
                        return;
                    }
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…chronousFriendsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
