package com.yunke.helper.ui.wxWindows;
public final class AwtCustomersInfoActivity$onItemChildClickListener$1$2 implements com.yunke.helper.dialog.AwtDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;
    final synthetic com.yunke.common.net.entity.AwtPhoneListEntity b;

    AwtCustomersInfoActivity$onItemChildClickListener$1$2(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1, com.yunke.common.net.entity.AwtPhoneListEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.a))) {
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_4 = this.a;
            int v1_2 = this.b.getClueDetailUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "awtPhoneListEntity.clueDetailUrl");
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v0_4, v1_2);
        }
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(this.a, 0);
        return;
    }

    public void b()
    {
        android.widget.TextView v0_8 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
        com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding v2_1 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.getData().remove(this.b);
        android.widget.TextView v0_6 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.notifyDataSetChanged();
        android.widget.TextView v0_7 = this.a;
        int v3_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(v0_7);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        int v3_2 = v3_1.getCustomerWechatAlias();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "mWxBody!!.customerWechatAlias");
        String v4_4 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
        String v4_5 = v4_4.getWechatAlias();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "mWxBody!!.wechatAlias");
        int v5_3 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
        if (v5_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_3 = 0;
        }
        android.widget.TextView v0_9 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.O(v0_7, v3_2, v4_5, v5_3.getData());
        com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(v0_9));
        int v5_0 = 1;
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.Q(this.a).e(this.a, v0_9, 1);
        android.widget.TextView v0_11 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_11 = 0;
        }
        if (v0_11.getData().size() <= 0) {
            android.widget.TextView v0_15 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            v0_15.groupAdd.setVisibility(0);
            android.widget.TextView v0_18 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            v0_18.rv.setVisibility(8);
            android.widget.TextView v0_21 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v0_21 != null) {
                v2_1 = v0_21;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_1.btn.setVisibility(8);
            return;
        } else {
            android.widget.TextView v0_25 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
            if (v0_25 != null) {
                v2_1 = v0_25;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            android.widget.TextView v0_3 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v2_1.getData().get(0));
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_0 = this.a;
            com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding v2_0 = v0_3.getCellPhone();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "get.cellPhone");
            String v4_1 = v0_3.getClueDetailUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "get.clueDetailUrl");
            if (v0_3.getRefType() != 3) {
                v5_0 = 0;
            }
            v1_0.i0(v2_0, v4_1, v5_0);
            return;
        }
    }
}
