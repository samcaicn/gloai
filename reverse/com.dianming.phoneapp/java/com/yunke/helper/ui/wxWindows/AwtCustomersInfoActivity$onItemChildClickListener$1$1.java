package com.yunke.helper.ui.wxWindows;
public final class AwtCustomersInfoActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.AwtPhoneDialog$OnClickListener {
    final synthetic String a;
    final synthetic com.yunke.common.net.entity.AwtPhoneListEntity b;
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity c;
    final synthetic int d;

    AwtCustomersInfoActivity$onItemChildClickListener$1$1(String p1, com.yunke.common.net.entity.AwtPhoneListEntity p2, com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.c))) {
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_5 = this.c;
            int v1_3 = this.b.getClueDetailUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "entity.clueDetailUrl");
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v0_5, v1_3);
        }
        this.b.setEdit(0);
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(this.c, 0);
        return;
    }

    public void b(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "phone");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9, this.a)) {
            com.yunke.common.net.entity.AwtPhoneListEntity v0_6 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.c);
            com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v2 = 0;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_6 = 0;
            }
            com.yunke.common.net.entity.AwtPhoneListEntity v0_10 = v0_6.getData().iterator();
            while (v0_10.hasNext()) {
                com.yunke.common.net.request.AwtSaveInfoBody v4_3 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v0_10.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v4_3.getCellPhone(), this.a)) {
                    com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(this.c, new com.yunke.common.net.entity.AwtPhoneListEntity());
                    com.yunke.common.net.entity.AwtPhoneListEntity v0_14 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c);
                    if (v0_14 != null) {
                        v0_14.setIndex(this.d);
                    }
                    com.yunke.common.net.entity.AwtPhoneListEntity v0_17 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c);
                    if (v0_17 != null) {
                        v0_17.setEdit(1);
                    }
                    com.yunke.common.net.entity.AwtPhoneListEntity v0_19 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c);
                    if (v0_19 != null) {
                        v0_19.setCellPhone(v4_3.getCellPhone());
                    }
                    com.yunke.common.net.entity.AwtPhoneListEntity v0_21 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c);
                    if (v0_21 != null) {
                        v0_21.setRefType(v4_3.getRefType());
                    }
                    com.yunke.common.net.entity.AwtPhoneListEntity v0_23 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c);
                    if (v0_23 != null) {
                        v0_23.setClueDetailUrl(v4_3.getClueDetailUrl());
                    }
                    v4_3.setCellPhone(p9);
                    break;
                }
            }
            com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v9_9 = com.yunke.util.LogUtils.a;
            com.yunke.common.net.entity.AwtPhoneListEntity v0_25 = com.yunke.util.GsonUtils.a;
            com.yunke.common.net.request.AwtSaveInfoBody v4_6 = v0_25.d(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.c));
            String v5_11 = new StringBuilder();
            v5_11.append("removeData222:  ");
            v5_11.append(v4_6);
            v9_9.c(v5_11.toString());
            com.yunke.common.net.request.AwtSaveInfoBody v4_8 = this.c;
            String v5_12 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(v4_8);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_12);
            String v5_13 = v5_12.getCustomerWechatAlias();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_13, "mWxBody!!.customerWechatAlias");
            String v6_4 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(this.c);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
            String v6_5 = v6_4.getWechatAlias();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "mWxBody!!.wechatAlias");
            java.util.List v7_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.c);
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_1 = 0;
            }
            com.yunke.common.net.request.AwtSaveInfoBody v4_0 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.O(v4_8, v5_13, v6_5, v7_1.getData());
            v9_9.c(v0_25.d(v4_0));
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.Q(this.c).e(this.c, v4_0, 0);
            v9_9.c("-----cl_edit=---000000");
            com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v9_2 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.c);
            if (v9_2 != null) {
                v2 = v9_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.notifyDataSetChanged();
            return;
        } else {
            com.yunke.util.LogUtils.a.c("---当前没改动，");
            this.b.setEdit(0);
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.c))) {
                com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v9_8 = this.c;
                com.yunke.common.net.entity.AwtPhoneListEntity v0_8 = this.b.getClueDetailUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "entity.clueDetailUrl");
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v9_8, v0_8);
            }
            return;
        }
    }
}
