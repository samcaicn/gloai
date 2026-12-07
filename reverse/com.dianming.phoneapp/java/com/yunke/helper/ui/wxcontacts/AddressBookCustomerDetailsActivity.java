package com.yunke.helper.ui.wxcontacts;
public final class AddressBookCustomerDetailsActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookCustomerDetailsBinding a;
    private com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel b;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator c;
    private com.yunke.repository.db.table.WechatFriendInformationModel d;
    private boolean e;
    private final java.util.ArrayList f;
    private android.view.View$OnClickListener g;

    static AddressBookCustomerDetailsActivity()
    {
        return;
    }

    public AddressBookCustomerDetailsActivity()
    {
        this.f = kotlin.collections.CollectionsKt.arrayListOf(new String[] {"跟进信息", "个人信息", "客户标签"}));
        this.g = new com.yunke.helper.ui.wxcontacts.a(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookCustomerDetailsBinding K(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel L(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void M(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0, com.yunke.repository.db.table.WechatFriendInformationModel p1)
    {
        p0.d = p1;
        return;
    }

    private final void N()
    {
        android.widget.ImageView v0_0 = this.a;
        android.view.View$OnClickListener v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.rlLeft.setOnClickListener(this.g);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivWechat.setOnClickListener(this.g);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivWework.setOnClickListener(this.g);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ivMassage.setOnClickListener(this.g);
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivCall.setOnClickListener(this.g);
        android.widget.ImageView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.rlLeft.setOnClickListener(this.g);
        android.widget.ImageView v0_11 = this.a;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivStart.setOnClickListener(this.g);
        return;
    }

    private final void O()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.b;
        com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$bindLiveData$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            v0_0 = 0;
        }
        v0_0.l().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$bindLiveData$1(this));
        androidx.lifecycle.MutableLiveData v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        }
        v1_0.i().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$bindLiveData$2(this)));
        return;
    }

    private final boolean P()
    {
        int v0_0 = this.d;
        int v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            v0_0 = 0;
        }
        if (v0_0.getFriendPhone() != null) {
            int v0_6 = this.d;
            if (v0_6 != 0) {
                v1 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            }
            if (!android.text.TextUtils.isEmpty(v1.getFriendPhone())) {
                return 1;
            }
        }
        return 0;
    }

    private final boolean Q()
    {
        int v0_0 = this.d;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            v0_0 = 0;
        }
        if (v0_0.getFriendPhone() != null) {
            int v0_1 = this.d;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                v0_1 = 0;
            }
            if (!android.text.TextUtils.isEmpty(v0_1.getFriendPhone())) {
                int v0_4 = this.d;
                if (v0_4 != 0) {
                    v1_0 = v0_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                }
                int v0_5 = v1_0.getCompanyWechat();
                if ((v0_5 == 0) || (v0_5.intValue() != 1)) {
                    if ((v0_5 == 0) || (v0_5.intValue() != 2)) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    private final void S()
    {
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.c = v0_1;
        v0_1.setAdjustMode(1);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.c;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$initIndicator$1(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_5 = v0_3.magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v3_2 = this.c;
        if (v3_2 != null) {
            v2 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_5.setNavigator(v2);
        return;
    }

    private final void T()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.viewPager.setAdapter(new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.viewPager.registerOnPageChangeCallback(new com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$initViewPager$2(this));
        return;
    }

    private static final void U(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        String v9_35 = p9.getId();
        android.net.Uri v0_24 = p8.a;
        String v2_0 = 0;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        if (v9_35 != v0_24.rlLeft.getId()) {
            android.net.Uri v0_7 = p8.a;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            int v3 = 2;
            if (v9_35 != v0_7.ivWechat.getId()) {
                android.net.Uri v0_19 = p8.a;
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                if (v9_35 != v0_19.ivWework.getId()) {
                    android.net.Uri v0_22 = p8.a;
                    if (v0_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_22 = 0;
                    }
                    if (v9_35 != v0_22.ivMassage.getId()) {
                        android.net.Uri v0_26 = p8.a;
                        if (v0_26 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_26 = 0;
                        }
                        if (v9_35 != v0_26.ivCall.getId()) {
                            android.net.Uri v0_29 = p8.a;
                            if (v0_29 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_29 = 0;
                            }
                            if (v9_35 == v0_29.ivStart.getId()) {
                                p8.e = 1;
                                String v9_36 = p8.b;
                                if (v9_36 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    v9_36 = 0;
                                }
                                boolean v8_1 = p8.b;
                                if (v8_1) {
                                    v2_0 = v8_1;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                }
                                boolean v8_4 = ((Boolean) v2_0.i().getValue());
                                if (!v8_4) {
                                    v8_4 = Boolean.FALSE;
                                }
                                v9_36.o(v8_4.booleanValue());
                            }
                            return;
                        } else {
                            if (!p8.P()) {
                                com.yunke.helper.util.f.a("该手机号为空");
                                return;
                            } else {
                                android.net.Uri v0_32 = p8.d;
                                if (v0_32 != null) {
                                    v2_0 = v0_32;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                                }
                                android.net.Uri v0_33 = v2_0.getFriendPhone();
                                int v1_9 = new StringBuilder();
                                v1_9.append("tel:");
                                v1_9.append(v0_33);
                                p8.startActivity(new android.content.Intent("android.intent.action.DIAL", android.net.Uri.parse(v1_9.toString())));
                                return;
                            }
                        }
                    } else {
                        if (!p8.P()) {
                            com.yunke.helper.util.f.a("该手机号为空");
                            return;
                        } else {
                            String v9_3 = p8.d;
                            if (v9_3 != null) {
                                v2_0 = v9_3;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            }
                            String v9_4 = v2_0.getFriendPhone();
                            android.net.Uri v0_3 = new StringBuilder();
                            v0_3.append("smsto:");
                            v0_3.append(v9_4);
                            android.net.Uri v0_6 = new android.content.Intent("android.intent.action.SENDTO", android.net.Uri.parse(v0_3.toString()));
                            v0_6.putExtra("sms_body", "");
                            p8.startActivity(v0_6);
                            return;
                        }
                    }
                } else {
                    if (!p8.Q()) {
                        com.yunke.helper.util.f.a("该手机号为空");
                        return;
                    } else {
                        String v9_9 = p8.d;
                        if (v9_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            v9_9 = 0;
                        }
                        String v9_10 = v9_9.getFriendPhone();
                        android.net.Uri v0_8 = p8.d;
                        if (v0_8 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            v0_8 = 0;
                        }
                        if (v0_8.getCompanyWechat() == null) {
                            v3 = 1;
                        } else {
                            android.net.Uri v0_10 = p8.d;
                            if (v0_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                                v0_10 = 0;
                            }
                            android.net.Uri v0_11 = v0_10.getCompanyWechat();
                            if ((v0_11 != null) && (v0_11.intValue() == 0)) {
                            }
                        }
                        android.net.Uri v0_13 = p8.d;
                        if (v0_13 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            v0_13 = 0;
                        }
                        int v1_4 = p8.b;
                        if (v1_4 != 0) {
                            v2_0 = v1_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        }
                        com.yunke.helper.task.m4.d5(p8, v9_10, v3, v0_13, v2_0.e());
                        return;
                    }
                }
            } else {
                if (p8.d == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                }
                String v9_12 = p8.d;
                if (v9_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                    v9_12 = 0;
                }
                String v9_13 = v9_12.getChannel();
                if ((v9_13 != null) && (v9_13.intValue() == 2)) {
                    String v9_15 = p8.d;
                    if (v9_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                        v9_15 = 0;
                    }
                    if (v9_15.getFriendWxId() == null) {
                        String v9_17 = p8.d;
                        if (v9_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            v9_17 = 0;
                        }
                        String v9_18 = v9_17.getFriendPhoneRemark();
                        android.net.Uri v0_15 = p8.d;
                        if (v0_15 != null) {
                            v2_0 = v0_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                        }
                        com.yunke.helper.task.m4.z2(p8, v9_18, v2_0.getFriendNickName());
                        return;
                    }
                }
                String v9_19 = p8.d;
                if (v9_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                    v9_19 = 0;
                }
                String v9_30;
                if (kotlin.text.StringsKt.startsWith$default(v9_19.getFriendWxId(), "wxid", 0, 2, 0)) {
                    String v9_22 = p8.d;
                    if (v9_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                        v9_22 = 0;
                    }
                    if (v9_22.getFriendRemark() != null) {
                        String v9_24 = p8.d;
                        if (v9_24 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            v9_24 = 0;
                        }
                        String v9_25 = v9_24.getFriendRemark();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_25);
                        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v9_25).toString())) {
                            String v9_31 = p8.d;
                            if (v9_31 != null) {
                                v2_0 = v9_31;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                            }
                            v9_30 = v2_0.getFriendRemark();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_30);
                            com.yunke.helper.task.m4.p4(p8, v9_30);
                            return;
                        }
                    }
                    String v9_29 = p8.d;
                    if (v9_29 != null) {
                        v2_0 = v9_29;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                    }
                    v9_30 = v2_0.getFriendNickName();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_30);
                } else {
                    String v9_32 = p8.d;
                    if (v9_32 != null) {
                        v2_0 = v9_32;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                    }
                    v9_30 = v2_0.getFriendWxId();
                }
                com.yunke.helper.task.m4.p4(p8, v9_30);
                return;
            }
        } else {
            if (p8.e) {
                p8.setResult(-1);
            }
            p8.finish();
            return;
        }
    }

    public final java.util.ArrayList R()
    {
        return this.f;
    }

    public final void initView()
    {
        this.T();
        this.S();
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            v0_0 = 0;
        }
        v0_0.c();
        return;
    }

    public void onBackPressed()
    {
        if (this.e) {
            this.setResult(-1);
        }
        super.onBackPressed();
        return;
    }

    protected void onCreate(android.os.Bundle p8)
    {
        super.onCreate(p8);
        this.getWindow().clearFlags(67108864);
        this.getWindow().addFlags(-2147483648);
        String v2_0 = 0;
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131099981, 0));
        this.getWindow().getDecorView().setSystemUiVisibility(256);
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel v8_6 = com.yunke.helper.ui.databinding.ActivityAddressBookCustomerDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "inflate(LayoutInflater.f…CustomerDetailsActivity))");
        this.a = v8_6;
        if (v8_6 != null) {
            v2_0 = v8_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.setContentView(v2_0.getRoot());
        if (this.getIntent() == null) {
            this.finish();
        } else {
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel v8_11 = this.getIntent().getStringExtra("userId");
            if (v8_11 == null) {
                v8_11 = "";
            }
            String v1_1 = v8_11;
            String v2_1 = this.getIntent().getStringExtra("userWxId");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type kotlin.String");
            String v3_1 = this.getIntent().getStringExtra("friendWxId");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type kotlin.String");
            String v5 = this.getIntent().getStringExtra("labelName");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5, "null cannot be cast to non-null type kotlin.String");
            android.app.Application v4_1 = this.getApplication();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "application");
            this.b = ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel) new androidx.lifecycle.ViewModelProvider(this, new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModelFactory(v1_1, v2_1, v3_1, v4_1, v5)).get(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel));
        }
        this.initView();
        this.O();
        this.N();
        return;
    }
}
