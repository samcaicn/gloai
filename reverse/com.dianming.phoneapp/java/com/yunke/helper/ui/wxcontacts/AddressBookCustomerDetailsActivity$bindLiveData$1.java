package com.yunke.helper.ui.wxcontacts;
final class AddressBookCustomerDetailsActivity$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity a;

    AddressBookCustomerDetailsActivity$bindLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.repository.db.table.WechatFriendInformationModel p9)
    {
        String v1_3 = com.yunke.util.GsonUtils.a.d(p9);
        com.yunke.helper.ui.databinding.ActivityAddressBookCustomerDetailsBinding v2_2 = new StringBuilder();
        v2_2.append("-------查询数据 ");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if (p9 != null) {
            com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.M(this.a, p9);
            com.yunke.helper.ui.databinding.ActivityAddressBookCustomerDetailsBinding v2_0 = 0;
            if ((p9.getAvatarLocalPath() == null) || (android.text.TextUtils.isEmpty(p9.getAvatarLocalPath()))) {
                if ((p9.getFriendHeaderUrl() == null) || (android.text.TextUtils.isEmpty(p9.getFriendHeaderUrl()))) {
                    android.widget.TextView v0_57 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                    if (v0_57 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_57 = 0;
                    }
                    v0_57.ivAvatar.setImageResource(2131232545);
                } else {
                    android.widget.TextView v0_62 = com.bumptech.glide.b.I(this.a).X(((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().x(2131232545))).O(p9.getFriendHeaderUrl());
                    int v3_34 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                    if (v3_34 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_34 = 0;
                    }
                    v0_62.p1(v3_34.ivAvatar);
                }
            } else {
                android.widget.TextView v0_64 = new java.io.File(p9.getAvatarLocalPath());
                if (v0_64.exists()) {
                    android.widget.TextView v0_65 = com.bumptech.glide.b.I(this.a).L(v0_64);
                    int v3_42 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                    if (v3_42 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_42 = 0;
                    }
                    v0_65.p1(v3_42.ivAvatar);
                }
            }
            android.widget.TextView v0_67 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_67 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_67 = 0;
            }
            int v3_3;
            android.widget.TextView v0_68 = v0_67.tvName;
            if ((!android.text.TextUtils.isEmpty(p9.getFriendRemark())) || (!android.text.TextUtils.isEmpty(p9.getFriendNickName()))) {
                if ((p9.getFriendRemark() == null) || (android.text.TextUtils.isEmpty(p9.getFriendRemark()))) {
                    v3_3 = p9.getFriendNickName();
                } else {
                    v3_3 = p9.getFriendRemark();
                }
            } else {
                v3_3 = "昵称不存在";
            }
            v0_68.setText(v3_3);
            android.widget.TextView v0_2 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            int v3_7;
            android.widget.TextView v0_3 = v0_2.ivGender;
            if (p9.getFriendSex() == null) {
                v3_7 = 8;
            } else {
                int v3_5 = p9.getFriendSex();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_5);
                if (v3_5.intValue() <= 0) {
                } else {
                    v3_7 = 0;
                }
            }
            v0_3.setVisibility(v3_7);
            android.widget.TextView v0_6 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            int v3_10;
            android.widget.TextView v0_7 = v0_6.ivGender;
            int v3_8 = p9.getFriendSex();
            if ((v3_8 == 0) || (v3_8.intValue() != 1)) {
                v3_10 = 2131231443;
            } else {
                v3_10 = 2131231442;
            }
            v0_7.setImageResource(v3_10);
            android.widget.TextView v0_9 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            v0_9.ivWechat.setImageResource(2131231406);
            android.widget.TextView v0_13 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.L(this.a);
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                v0_13 = 0;
            }
            int v3_14;
            android.widget.TextView v0_15 = v0_13.i();
            int v3_12 = p9.getStar();
            if ((v3_12 == 0) || (v3_12.intValue() != 1)) {
                v3_14 = 0;
            } else {
                v3_14 = 1;
            }
            v0_15.setValue(Boolean.valueOf(v3_14));
            android.widget.TextView v0_17 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_17 = 0;
            }
            int v3_18;
            if (android.text.TextUtils.isEmpty(p9.getFriendPhone())) {
                v3_18 = 2131231403;
            } else {
                v3_18 = 2131231395;
            }
            v0_17.ivCall.setImageResource(v3_18);
            android.widget.TextView v0_20 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_20 = 0;
            }
            int v3_21;
            if (android.text.TextUtils.isEmpty(p9.getFriendPhone())) {
                v3_21 = 2131231404;
            } else {
                v3_21 = 2131231401;
            }
            v0_20.ivMassage.setImageResource(v3_21);
            if ((p9.getFriendPhone() == null) || (android.text.TextUtils.isEmpty(p9.getFriendPhone()))) {
                android.widget.TextView v0_27 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                if (v0_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_27 = 0;
                }
                v0_27.ivWework.setImageResource(2131231200);
            } else {
                android.widget.TextView v0_30 = p9.getCompanyWechat();
                if ((v0_30 == null) || (v0_30.intValue() != 1)) {
                    if ((v0_30 == null) || (v0_30.intValue() != 2)) {
                        android.widget.TextView v0_39 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                        if (v0_39 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_39 = 0;
                        }
                        v0_39.ivWework.setImageResource(2131231199);
                    } else {
                        android.widget.TextView v0_36 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                        if (v0_36 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_36 = 0;
                        }
                        v0_36.ivWework.setImageResource(2131231200);
                    }
                } else {
                    android.widget.TextView v0_32 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                    if (v0_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_32 = 0;
                    }
                    v0_32.ivWework.setImageResource(2131231198);
                }
            }
            android.widget.TextView v0_43 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
            if (v0_43 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_43 = 0;
            }
            int v3_29;
            android.widget.TextView v0_44 = v0_43.tvNickname;
            if ((p9.getFriendNickName() == null) || (android.text.TextUtils.isEmpty(p9.getFriendNickName()))) {
                v3_29 = p9.getFriendRemark();
            } else {
                v3_29 = p9.getFriendNickName();
            }
            v0_44.setText(v3_29);
            if ((p9.getFriendArea() != null) && (!android.text.TextUtils.isEmpty(p9.getFriendArea()))) {
                android.widget.TextView v0_49 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                if (v0_49 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_49 = 0;
                }
                v0_49.groupRegion.setVisibility(0);
                android.widget.TextView v0_53 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                if (v0_53 != null) {
                    v2_0 = v0_53;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.tvArea.setText(p9.getFriendArea());
                return;
            } else {
                String v9_3 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
                if (v9_3 != null) {
                    v2_0 = v9_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.groupRegion.setVisibility(8);
            }
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.repository.db.table.WechatFriendInformationModel) p1));
        return;
    }
}
