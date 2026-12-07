package com.yunke.helper.ui.wxWindows;
final class AwtCustomersInfoActivity$initLivedata$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;

    AwtCustomersInfoActivity$initLivedata$1(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p17)
    {
        com.yunke.util.LogUtils.a.c("---viewModel.phoneListData---");
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(this.a, 0);
        if ((p17 != null) && (!p17.isEmpty())) {
            java.util.ArrayList v6_2 = new java.util.ArrayList();
            int v7 = p17.size();
            int v8 = 0;
            while (v8 < v7) {
                StringBuilder v9_1 = ((com.yunke.common.net.entity.AwtPhoneListEntity) p17.get(v8));
                if (v9_1.getRefType() != 1) {
                    if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.a))) {
                        int v2_5 = this.a;
                        String v10_1 = v9_1.getClueDetailUrl();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "it.clueDetailUrl");
                        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v2_5, v10_1);
                        String v10_3 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.a);
                        StringBuilder v14_2 = new StringBuilder();
                        v14_2.append("----mUrl111--");
                        v14_2.append(v10_3);
                        com.yunke.util.LogUtils.a.c(v14_2.toString());
                        int v2_8 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                        if (v2_8 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_8 = 0;
                        }
                        int v2_9 = v2_8.btn;
                        String v10_5 = v9_1.getCellPhone();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "it.cellPhone");
                        String v3_6 = v10_5.substring((v9_1.getCellPhone().length() - 4));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "this as java.lang.String).substring(startIndex)");
                        String v10_7 = new StringBuilder();
                        v10_7.append("进入客户详情(尾号");
                        v10_7.append(v3_6);
                        v10_7.append(")");
                        v2_9.setText(v10_7.toString());
                    }
                    v6_2.add(v9_1);
                } else {
                    String v10_8 = this.a;
                    StringBuilder v14_3 = v9_1.getCellPhone();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "it.cellPhone");
                    int v2_11 = v9_1.getClueDetailUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "it.clueDetailUrl");
                    v10_8.i0(v14_3, v2_11, 0);
                    int v2_13 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v2_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_13 = 0;
                    }
                    v2_13.autoGroup.setVisibility(0);
                    int v2_16 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v2_16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_16 = 0;
                    }
                    v2_16.tvAutoPhone.setText(v9_1.getCellPhone());
                    int v2_18 = this.a;
                    String v10_10 = v9_1.getClueDetailUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_10, "it.clueDetailUrl");
                    com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v2_18, v10_10);
                    String v10_12 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.a);
                    StringBuilder v14_5 = new StringBuilder();
                    v14_5.append("----mUrl000--");
                    v14_5.append(v10_12);
                    com.yunke.util.LogUtils.a.c(v14_5.toString());
                    int v2_21 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v2_21 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_21 = 0;
                    }
                    int v2_22 = v2_21.btn;
                    String v10_14 = v9_1.getCellPhone();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_14, "it.cellPhone");
                    String v3_11 = v10_14.substring((v9_1.getCellPhone().length() - 4));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "this as java.lang.String).substring(startIndex)");
                    StringBuilder v9_3 = new StringBuilder();
                    v9_3.append("进入客户详情(尾号");
                    v9_3.append(v3_11);
                    v9_3.append(")");
                    v2_22.setText(v9_3.toString());
                }
                v8++;
            }
            android.widget.TextView v1_20 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v1_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_20 = 0;
            }
            if ((!android.text.TextUtils.isEmpty(v1_20.tvAutoPhone.getText())) || (v6_2.size() != 0)) {
                android.widget.TextView v1_35 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                if (v1_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_35 = 0;
                }
                if ((android.text.TextUtils.isEmpty(v1_35.tvAutoPhone.getText())) || (v6_2.size() != 0)) {
                    android.widget.TextView v1_41 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_41 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_41 = 0;
                    }
                    v1_41.groupAdd.setVisibility(8);
                    android.widget.TextView v1_44 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_44 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_44 = 0;
                    }
                    v1_44.rv.setVisibility(0);
                    android.widget.TextView v1_47 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_47 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_47 = 0;
                    }
                    v1_47.tvPhoneTitle.setVisibility(0);
                    android.widget.TextView v1_50 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_50 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_50 = 0;
                    }
                    String v3_16;
                    v1_50.btn.setVisibility(0);
                    android.widget.TextView v1_53 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
                    if (v1_53 != null) {
                        v3_16 = v1_53;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_16 = 0;
                    }
                    v3_16.setNewInstance(v6_2);
                    return;
                } else {
                    android.widget.TextView v1_56 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_56 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_56 = 0;
                    }
                    v1_56.groupAdd.setVisibility(8);
                    android.widget.TextView v1_2 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_2 = 0;
                    }
                    v1_2.tvPhoneTitle.setVisibility(8);
                    android.widget.TextView v1_5 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    String v3_0;
                    v1_5.rv.setVisibility(8);
                    android.widget.TextView v1_8 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v1_8 != null) {
                        v3_0 = v1_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_0 = 0;
                    }
                    v3_0.btn.setVisibility(0);
                    return;
                }
            } else {
                android.widget.TextView v1_11 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                if (v1_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_11 = 0;
                }
                v1_11.groupAdd.setVisibility(0);
                android.widget.TextView v1_14 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                if (v1_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_14 = 0;
                }
                String v3_1;
                v1_14.btn.setVisibility(8);
                android.widget.TextView v1_17 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                if (v1_17 != null) {
                    v3_1 = v1_17;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_1 = 0;
                }
                v3_1.rv.setVisibility(8);
                return;
            }
        } else {
            android.widget.TextView v1_24 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v1_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_24 = 0;
            }
            v1_24.groupAdd.setVisibility(0);
            android.widget.TextView v1_27 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v1_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_27 = 0;
            }
            String v3_14;
            v1_27.rv.setVisibility(8);
            android.widget.TextView v1_31 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
            if (v1_31 != null) {
                v3_14 = v1_31;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_14 = 0;
            }
            v3_14.btn.setVisibility(8);
            return;
        }
    }
}
