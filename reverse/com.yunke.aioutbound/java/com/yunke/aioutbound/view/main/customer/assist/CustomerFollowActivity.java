package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerFollowActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final aw0 Companion = None;
    private static final int REQUEST_FILE = 4312;
    private static final int REQUEST_IMAGE = 4311;
    private static final int REQUEST_LOCATION = 4313;
    private com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup addressPopup;
    private final kotlin.Lazy config$delegate;
    public String customerId;
    private final com.yunke.aioutbound.view.main.customer.assist.FollowFileAdapter fileAdapter;
    private final com.yunke.aioutbound.view.main.customer.assist.FollowImageAdapter imageAdapter;
    private boolean pickingUser;

    static CustomerFollowActivity()
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.Companion = new aw0();
        return;
    }

    public CustomerFollowActivity()
    {
        this.config$delegate = kotlin.LazyKt.lazy(new yv0(this, 0));
        this.imageAdapter = new com.yunke.aioutbound.view.main.customer.assist.FollowImageAdapter(new zv0(this, 1));
        this.fileAdapter = new com.yunke.aioutbound.view.main.customer.assist.FollowFileAdapter(new zv0(this, 2));
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setListener$lambda$5(p0);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setListener$lambda$3(p0);
    }

    public static final synthetic void access$save(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        p0.save();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding access$viewBinding(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) p0.viewBinding());
    }

    private static final vs0 config_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p1)
    {
        return new vs0(p1);
    }

    private static final kotlin.Unit fileAdapter$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, bl1 p1)
    {
        p1.getClass();
        p0.openFile(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final vs0 getConfig()
    {
        return ((vs0) this.config$delegate.getValue());
    }

    private static final kotlin.Unit imageAdapter$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, bl1 p1)
    {
        p1.getClass();
        p0.openFile(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void l(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, fl1 p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.showAtUsers$lambda$0$1(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, com.yunke.module_api.bean.PersonnelBean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setListener$lambda$4(p0);
    }

    private final void openFile(bl1 p5)
    {
        String v0_0 = p5.a;
        if (!kotlin.text.StringsKt.isBlank(v0_0)) {
            if (!kotlin.text.StringsKt.q(p5.c, "2")) {
                try {
                    this.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_0)));
                    boolean v1_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (boolean v1_3) {
                    v1_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                }
                if (kotlin.Result.isSuccess-impl(v1_2)) {
                    return;
                }
            }
            boolean v1_8 = new android.os.Bundle();
            v1_8.putString("url", v0_0);
            v1_8.putString("title", p5.b);
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AgreementWebActivity").with(v1_8).navigation(this);
            return;
        }
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setListener$lambda$2(p0);
    }

    private final void pickAddress()
    {
        com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup v0_3;
        com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_1 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_1.etInput;
        }
        Boolean v2_3;
        this.closeKeyBord(v0_3);
        Boolean v2_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v2_1 == null) {
            v2_3 = 0;
        } else {
            Boolean v2_2 = v2_1.d;
            if (v2_2 == null) {
            } else {
                v2_3 = ((el1) v2_2.getValue());
            }
        }
        com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup v0_2 = new com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup(this, v2_3, new yv0(this, 5), new zv0(this, 0));
        this.addressPopup = v0_2;
        pd3 v6_1 = new pd3;
        v6_1();
        Boolean v2_5 = Boolean.TRUE;
        v6_1.b = 0;
        v6_1.h = 0;
        v6_1.d = v2_5;
        v6_1.e = 1;
        v6_1.f = 1;
        v6_1.g = 0;
        v6_1.a = v2_5;
        v6_1.c = Boolean.FALSE;
        v0_2.a = v6_1;
        v0_2.n();
        return;
    }

    private static final kotlin.Unit pickAddress$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2)
    {
        p2.requestPermissions(new String[] {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}), 4313);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit pickAddress$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, el1 p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.d.postValue(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void pickAtUser()
    {
        com.alibaba.android.arouter.facade.Postcard v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if ((v0_1 != null) && (v0_1.h.size() >= 20)) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "最多选择20名成员", 0, 4, 0);
            return;
        } else {
            this.pickingUser = 1;
            com.alibaba.android.arouter.facade.Postcard v8_2 = new android.os.Bundle;
            v8_2();
            v8_2.putString("type", "pick");
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/PersonnelActivity").with(v8_2).navigation(this);
            return;
        }
    }

    private final void pickFiles(String p16, int p17)
    {
        if (p17 == 4311) {
            kotlin.Result$Companion v1_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
            if ((v1_4 != null) && (v1_4.f.size() >= 20)) {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "最多上传20张图片", 0, 4, 0);
                return;
            }
        }
        kotlin.Result$Companion v1_2 = new android.content.Intent("android.intent.action.GET_CONTENT");
        v1_2.setType(p16);
        v1_2.addCategory("android.intent.category.OPENABLE");
        v1_2.putExtra("android.intent.extra.ALLOW_MULTIPLE", 1);
        try {
            this.startActivityForResult(v1_2, p17);
            Throwable v0_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (Throwable v0_3) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        if (kotlin.Result.exceptionOrNull-impl(v0_2) != null) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "没有可用的文件选择器", 0, 4, 0);
        }
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, el1 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.pickAddress$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic void s(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.showAtUsers$lambda$1(p0, p1);
        return;
    }

    private final void save()
    {
        String v0_3;
        String v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        String v1 = 0;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.etInput;
        }
        this.closeKeyBord(v0_3);
        com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel v3_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v3_1 != null) {
            String v5;
            vs0 v4 = this.getConfig();
            String v0_1 = this.customerId;
            if (v0_1 != null) {
                v5 = v0_1;
            } else {
                v5 = "";
            }
            androidx.lifecycle.MutableLiveData v14_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
            if (v14_2 != null) {
                androidx.lifecycle.MutableLiveData v14_3 = v14_2.etInput;
                if (v14_3 != null) {
                    androidx.lifecycle.MutableLiveData v14_4 = v14_3.getText();
                    if (v14_4 != null) {
                        v1 = v14_4.toString();
                    }
                }
            }
            int v6;
            if (v1 != null) {
                v6 = v1;
            } else {
                v6 = "";
            }
            v4.getClass();
            if (!v3_1.i) {
                if (!kotlin.text.StringsKt.isBlank(v5)) {
                    el1 v7_1 = ((el1) v3_1.d.getValue());
                    if ((!kotlin.text.StringsKt.isBlank(v6)) || ((!v3_1.f.isEmpty()) || ((!v3_1.g.isEmpty()) || (v7_1 != null)))) {
                        v3_1.i = 1;
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new bw0(v3_1, v4, v5, v6, v7_1, 0), 2, 0);
                    } else {
                        v3_1.getToastLd().postValue("请最少填写一项");
                        return;
                    }
                } else {
                    v3_1.getToastLd().postValue("暂无客户信息");
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        p0.pickAddress();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2)
    {
        p2.pickFiles("image/*", 4311);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2)
    {
        p2.pickFiles("*/*", 4312);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        p0.pickAtUser();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p1)
    {
        kotlin.Unit v1_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) p1.viewModel());
        if (v1_3 != null) {
            v1_3.h.clear();
            v1_3.c.postValue(kotlin.collections.CollectionsKt.emptyList());
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2, java.util.List p3)
    {
        java.util.List v1;
        com.yunke.aioutbound.view.main.customer.assist.FollowImageAdapter v0 = p2.imageAdapter;
        if (p3 != 0) {
            v1 = p3;
        } else {
            v1 = kotlin.collections.CollectionsKt.emptyList();
        }
        v0.setList(v1);
        kotlin.Unit v2_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) p2.viewBinding());
        if (v2_4 != null) {
            kotlin.Unit v2_1 = v2_4.vImgpaper;
            if (v2_1 != null) {
                if ((((java.util.Collection) p3) != null) && (!((java.util.Collection) p3).isEmpty())) {
                    int v3_3 = 0;
                } else {
                    v3_3 = 8;
                }
                v2_1.setVisibility(v3_3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2, java.util.List p3)
    {
        java.util.List v1;
        com.yunke.aioutbound.view.main.customer.assist.FollowFileAdapter v0 = p2.fileAdapter;
        if (p3 != 0) {
            v1 = p3;
        } else {
            v1 = kotlin.collections.CollectionsKt.emptyList();
        }
        v0.setList(v1);
        kotlin.Unit v2_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) p2.viewBinding());
        if (v2_4 != null) {
            kotlin.Unit v2_1 = v2_4.lvFujian;
            if (v2_1 != null) {
                if ((((java.util.Collection) p3) != null) && (!((java.util.Collection) p3).isEmpty())) {
                    int v3_3 = 0;
                } else {
                    v3_3 = 8;
                }
                v2_1.setVisibility(v3_3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.showAtUsers(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2, el1 p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) p2.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAdress;
            if (v0_2 != null) {
                String v1;
                if (p3 == 0) {
                    v1 = 0;
                } else {
                    v1 = p3.a;
                }
                if (v1 == null) {
                    v1 = "";
                }
                v0_2.setText(v1);
            }
        }
        kotlin.Unit v2_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) p2.viewBinding());
        if (v2_2 != null) {
            kotlin.Unit v2_3 = v2_2.tvAdress;
            if (v2_3 != null) {
                int v3_1;
                if (p3 != 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = 8;
                }
                v2_3.setVisibility(v3_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, Boolean p1)
    {
        p0.setResult(-1);
        p0.finish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p5, com.yunke.module_api.bean.PersonnelBean p6)
    {
        p6.getClass();
        if ((p5.pickingUser) && (!p6.isDept())) {
            fl1 v0_1 = 0;
            p5.pickingUser = 0;
            androidx.lifecycle.MutableLiveData v5_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) p5.viewModel());
            if (v5_1 != null) {
                java.util.ArrayList v1 = v5_1.h;
                String v2 = p6.getId();
                String v6_1 = p6.getName();
                v2.getClass();
                v6_1.getClass();
                if (!kotlin.text.StringsKt.isBlank(v2)) {
                    if ((v1 == null) || (!v1.isEmpty())) {
                        int v3_2 = v1.size();
                        while (v0_1 < v3_2) {
                            boolean v4_0 = v1.get(v0_1);
                            v0_1++;
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((fl1) v4_0).a, v2)) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                    if (v1.size() >= 20) {
                        v5_1.getToastLd().postValue("最多选择20名成员");
                    } else {
                        v1.add(new fl1(v2, v6_1));
                        v5_1.c.postValue(kotlin.collections.CollectionsKt.toList(v1));
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void showAtUsers(java.util.List p9)
    {
        i v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_1 != null) {
            android.view.View v3_0;
            com.google.android.material.chip.ChipGroup v1 = v0_1.fbAtUsers;
            v1.getClass();
            v1.removeAllViews();
            android.view.View v4_0 = 8;
            if (!p9.isEmpty()) {
                v3_0 = 8;
            } else {
                v3_0 = 0;
            }
            android.view.View v3_2;
            v0_1.llAtUserEmptyEntry.setVisibility(v3_0);
            if (!p9.isEmpty()) {
                v3_2 = 0;
            } else {
                v3_2 = 8;
            }
            v0_1.llAtUserSelectedActions.setVisibility(v3_2);
            if (!p9.isEmpty()) {
                v4_0 = 0;
            }
            v1.setVisibility(v4_0);
            if (!p9.isEmpty()) {
                i v0_2 = v0_1.tvAtUserCountSummary;
                int v2_3 = p9.size();
                android.view.View v3_4 = new StringBuilder("已选");
                v3_4.append(v2_3);
                v3_4.append("人");
                v0_2.setText(v3_4.toString());
                i v0_5 = ((Iterable) p9).iterator();
                while (v0_5.hasNext()) {
                    int v2_9 = ((fl1) v0_5.next());
                    android.view.View v3_6 = this.getLayoutInflater().inflate(ap3.item_customer_follow_user_chip, v1, 0);
                    m9 v6_0 = v2_9.b;
                    if (kotlin.text.StringsKt.isBlank(v6_0)) {
                        v6_0 = v2_9.a;
                    }
                    ((android.widget.TextView) v3_6.findViewById(jo3.tv_chip_user_name)).setText(v6_0);
                    v3_6.findViewById(jo3.iv_chip_delete).setOnClickListener(new m9(21, this, v2_9));
                    v1.addView(v3_6);
                }
                if (p9.size() < 20) {
                    android.view.View v9_3 = this.getLayoutInflater().inflate(ap3.item_customer_follow_user_add, v1, 0);
                    v9_3.setOnClickListener(new i(this, 26));
                    v1.addView(v9_3);
                }
            }
        }
        return;
    }

    private static final void showAtUsers$lambda$0$1(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p2, fl1 p3, android.view.View p4)
    {
        androidx.lifecycle.MutableLiveData v2_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) p2.viewModel());
        if (v2_3 != null) {
            p4 = v2_3.h;
            kotlin.collections.CollectionsKt.s(p4, new k9(p3.a, 6));
            v2_3.c.postValue(kotlin.collections.CollectionsKt.toList(p4));
        }
        return;
    }

    private static final void showAtUsers$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, android.view.View p1)
    {
        p0.pickAtUser();
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, el1 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic vs0 u(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.config_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.pickAddress$lambda$0(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, bl1 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.fileAdapter$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, bl1 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.imageAdapter$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public void initData()
    {
        java.util.List v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("写跟进");
        }
        int v2_1 = this.getToolBarView();
        if (v2_1 != 0) {
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, "保存", 0, 0, 6, 0);
        }
        java.util.List v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_2 != null) {
            java.util.List v0_3 = v0_2.vImgpaper;
            if (v0_3 != null) {
                v0_3.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 3));
            }
        }
        java.util.List v0_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_5 != null) {
            java.util.List v0_6 = v0_5.vImgpaper;
            if (v0_6 != null) {
                v0_6.setAdapter(this.imageAdapter);
            }
        }
        java.util.List v0_8 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_8 != null) {
            java.util.List v0_9 = v0_8.lvFujian;
            if (v0_9 != null) {
                v0_9.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            }
        }
        java.util.List v0_11 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_11 != null) {
            java.util.List v0_12 = v0_11.lvFujian;
            if (v0_12 != null) {
                v0_12.setAdapter(this.fileAdapter);
            }
        }
        this.showAtUsers(kotlin.collections.CollectionsKt.emptyList());
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p17, int p18, android.content.Intent p19)
    {
        this = super.onActivityResult(p17, p18, p19);
        if ((p18 == -1) && ((p19 != null) && ((p17 == 4311) || (p17 == 4312)))) {
            int v2_1 = new java.util.ArrayList();
            com.yunke.module_base.vm.BaseViewModel v3_0 = p19.getClipData();
            int v4 = 0;
            if (v3_0 == null) {
                com.yunke.module_base.vm.BaseViewModel v3_1 = p19.getData();
                if (v3_1 != null) {
                    v2_1.add(v3_1);
                }
            } else {
                cw0 v5_0 = v3_0.getItemCount();
                int v6_0 = 0;
                while (v6_0 < v5_0) {
                    android.content.Context v7_2 = v3_0.getItemAt(v6_0).getUri();
                    if (v7_2 != null) {
                        v2_1.add(v7_2);
                    }
                    v6_0++;
                }
            }
            if (!v2_1.isEmpty()) {
                int v6_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
                if (v6_2 != 0) {
                    android.content.Context v7_0 = this.getApplicationContext();
                    v7_0.getClass();
                    if (p17 == 4311) {
                        v4 = 1;
                    }
                    int v9 = v4;
                    kotlinx.coroutines.CoroutineScope v0_1 = v6_2.f;
                    kotlin.jvm.internal.Ref$ObjectRef v8_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v8_1.element = v2_1;
                    if ((v9 != 0) && (v2_1.size() > (20 - v0_1.size()))) {
                        v8_1.element = kotlin.collections.CollectionsKt.take(((Iterable) v8_1.element), (20 - v0_1.size()));
                        v6_2.getToastLd().postValue("最多上传20张图片");
                    }
                    if (!((java.util.List) v8_1.element).isEmpty()) {
                        kotlinx.coroutines.CoroutineScope v0_9 = androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2);
                        kotlinx.coroutines.CoroutineDispatcher v11 = kotlinx.coroutines.Dispatchers.getIO();
                        cw0 v13 = new cw0;
                        v13(v6_2, v7_0, v8_1, v9, 0);
                        kotlinx.coroutines.BuildersKt.launch$default(v0_9, v11, 0, v13, 2, 0);
                    }
                }
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onRequestPermissionsResult(int p7, String[] p8, int[] p9)
    {
        p8.getClass();
        p9.getClass();
        super.onRequestPermissionsResult(p7, p8, p9);
        if (p7 == 4313) {
            int v8_1 = 0;
            while (v8_1 < p9.length) {
                if (p9[v8_1] != 0) {
                    v8_1++;
                } else {
                    com.yunke.aioutbound.view.main.customer.assist.FollowAddressPopup v6_1 = this.addressPopup;
                    if (v6_1 != null) {
                        v6_1.q();
                    }
                }
            }
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "没有定位权限，请手动填写地址", 0, 4, 0);
            return;
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.pickingUser = 0;
        return;
    }

    public void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 8));
        }
        com.yunke.lib_common.listener.ViewClick v0_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v0_4 != null) {
            com.yunke.lib_common.listener.ViewClick v0_1 = v0_4.etInput;
            if (v0_1 != null) {
                v0_1.addTextChangedListener(new a9(this, 5));
            }
        }
        yv0 v1_4;
        com.yunke.lib_common.listener.ViewClick v0_2 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        yv0 v1_3 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        android.widget.TextView v2_1 = 0;
        if (v1_3 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.rlDizhi;
        }
        yv0 v1_8;
        v0_2.setOnClickListener(v1_4, new yv0(this, 6));
        yv0 v1_7 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.rlTupian;
        }
        yv0 v1_11;
        v0_2.setOnClickListener(v1_8, new yv0(this, 1));
        yv0 v1_10 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v1_10 == null) {
            v1_11 = 0;
        } else {
            v1_11 = v1_10.rlFujian;
        }
        yv0 v1_15;
        v0_2.setOnClickListener(v1_11, new yv0(this, 2));
        yv0 v1_14 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v1_14 == null) {
            v1_15 = 0;
        } else {
            v1_15 = v1_14.rlAtUserHeader;
        }
        v0_2.setOnClickListener(v1_15, new yv0(this, 3));
        yv0 v1_17 = ((com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding) this.viewBinding());
        if (v1_17 != null) {
            v2_1 = v1_17.tvAtUserClear;
        }
        v0_2.setOnClickListener(v2_1, new yv0(this, 4));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(15, new zv0(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(15, new zv0(this, 4)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(15, new zv0(this, 5)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(15, new zv0(this, 6)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowViewModel) this.viewModel());
        if (v0_12 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new z(15, new zv0(this, 7)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_select_personnel").observe(this, new z(15, new zv0(this, 8)));
        return;
    }
}
