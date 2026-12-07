package com.yunke.aioutbound.view.main.customer.create;
public final class CreateCustomerActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final ko0 Companion = None;
    private static final int REQUEST_ASSIST = 4102;
    private static final int REQUEST_CONTACT_GROUP = 4105;
    private static final int REQUEST_CUSTOMER_GROUP = 4104;
    private static final int REQUEST_FILE = 4103;
    private final kotlin.Lazy companyAdapter$delegate;
    private final mo0 fieldCallback;
    private String pendingCode;
    private final kotlin.Lazy personalAdapter$delegate;
    public String phoneNumber;
    private String uploadCode;
    private boolean waitingFollower;

    static CreateCustomerActivity()
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.Companion = new ko0();
        return;
    }

    public CreateCustomerActivity()
    {
        this.personalAdapter$delegate = kotlin.LazyKt.lazy(new jo0(this, 0));
        this.companyAdapter$delegate = kotlin.LazyKt.lazy(new jo0(this, 1));
        this.fieldCallback = new mo0(this);
        return;
    }

    public static final synthetic void access$applyOption(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, String p2)
    {
        p0.applyOption(p1, p2);
        return;
    }

    public static final synthetic com.yunke.module_base.view.activity.view.AppToolBarView access$getToolBarView(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        return p0.getToolBarView();
    }

    public static final synthetic void access$notifyField(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.notifyField(p1, p2);
        return;
    }

    public static final synthetic void access$openAssist(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, String p1, String p2, String p3)
    {
        p0.openAssist(p1, p2, p3);
        return;
    }

    public static final synthetic void access$openContactGroup(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        p0.openContactGroup();
        return;
    }

    public static final synthetic void access$openCustomerGroup(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        p0.openCustomerGroup();
        return;
    }

    public static final synthetic void access$openFile(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, String p1)
    {
        p0.openFile(p1);
        return;
    }

    public static final synthetic void access$openPersonnel(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        p0.openPersonnel();
        return;
    }

    public static final synthetic void access$showAdPlatform(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showAdPlatform(p1, p2);
        return;
    }

    public static final synthetic void access$showCascade(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showCascade(p1, p2);
        return;
    }

    public static final synthetic void access$showDate(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showDate(p1, p2);
        return;
    }

    public static final synthetic void access$showExtraContact(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showExtraContact(p1, p2);
        return;
    }

    public static final synthetic void access$showMulti(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showMulti(p1, p2);
        return;
    }

    public static final synthetic void access$showRegion(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2)
    {
        p0.showRegion(p1, p2);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) p0.viewModel());
    }

    private final void applyOption(wo0 p2, String p3)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p3, "无")) {
            p3 = "";
        }
        p2.f(p3);
        java.util.List v1_2 = p2.m;
        if (p2.g == 1) {
            v1_2.clear();
            if (p3.length() > 0) {
                v1_2.add(p3);
            }
        }
        return;
    }

    private final void bindLists()
    {
        boolean v0_1;
        boolean v0_2 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        java.util.List v1_1 = 0;
        if (!v0_2) {
            v0_1 = 0;
        } else {
            v0_1 = v0_2.B(v0_2.f);
        }
        if (!v0_1) {
            v0_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        android.widget.LinearLayout v2_1 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v2_1 != null) {
            v1_1 = v2_1.B(v2_1.g);
        }
        if (v1_1 == null) {
            v1_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this.getPersonalAdapter().setList(v0_1);
        this.getCompanyAdapter().setList(v1_1);
        android.widget.LinearLayout v2_5 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        int v3 = 0;
        if (v2_5 != null) {
            android.widget.LinearLayout v2_6 = v2_5.layoutPersonalSection;
            if (v2_6 != null) {
                boolean v0_4;
                if (!v0_1.isEmpty()) {
                    v0_4 = 0;
                } else {
                    v0_4 = 8;
                }
                v2_6.setVisibility(v0_4);
            }
        }
        android.widget.LinearLayout v5_2 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v5_2 != null) {
            android.widget.LinearLayout v5_3 = v5_2.layoutCompanySection;
            if (v5_3 != null) {
                if (v1_1.isEmpty()) {
                    v3 = 8;
                }
                v5_3.setVisibility(v3);
            }
        }
        return;
    }

    private static final com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter companyAdapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p1)
    {
        return new com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter(p1.fieldCallback);
    }

    private final void confirmRemoveContact(wo0 p4, int p5, String p6)
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this).onShow().setTitle("提示");
        lo0 v1_9 = new StringBuilder("删除「");
        v1_9.append(p6);
        v1_9.append("」？");
        v0_6.setContent(v1_9.toString()).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setOnClickListener(new lo0(this, p4, p5, p6));
        return;
    }

    private final java.io.File copyPickedFile(android.net.Uri p9)
    {
        java.io.File v1_0 = 0;
        Throwable v0_9 = new java.io.File(this.getCacheDir(), "customer_upload");
        v0_9.mkdirs();
        com.yunke.lib_common.util.ToastUtils v2_6 = v0_9.listFiles();
        if (v2_6 != null) {
            String v4_0 = v2_6.length;
            int v5_0 = 0;
            while (v5_0 < v4_0) {
                v2_6[v5_0].delete();
                v5_0++;
            }
        }
        Throwable v0_2;
        com.yunke.lib_common.util.ToastUtils v2_1 = new java.io.File(v0_9, this.pickedFileName(p9));
        Object v9_1 = this.getContentResolver().openInputStream(p9);
        if (v9_1 == null) {
            v0_2 = 0;
        } else {
            try {
                String v4_3 = new java.io.FileOutputStream(v2_1);
                try {
                    int v5_1 = kotlin.io.ByteStreamsKt.copyTo$default(v9_1, v4_3, 0, 2, 0);
                } catch (Throwable v0_4) {
                    com.yunke.lib_common.util.ToastUtils v2_2 = v0_4;
                    try {
                        throw v2_2;
                    } catch (Throwable v0_5) {
                        kotlin.io.CloseableKt.closeFinally(v4_3, v2_2);
                        throw v0_5;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v4_3, 0);
                v0_2 = Long.valueOf(v5_1);
                kotlin.io.CloseableKt.closeFinally(v9_1, 0);
            } catch (Throwable v0_6) {
                com.yunke.lib_common.util.ToastUtils v2_4 = v0_6;
                try {
                    throw v2_4;
                } catch (Throwable v0_7) {
                    kotlin.io.CloseableKt.closeFinally(v9_1, v2_4);
                    throw v0_7;
                }
            }
        }
        if (v0_2 == null) {
            v2_1 = 0;
        }
        Object v9_2 = kotlin.Result.constructor-impl(v2_1);
        if (!kotlin.Result.isFailure-impl(v9_2)) {
            v1_0 = v9_2;
        }
        java.io.File v1_1 = ((java.io.File) v1_0);
        if (v1_1 == null) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "读取文件失败", 0, 4, 0);
        }
        return v1_1;
    }

    private final com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter getCompanyAdapter()
    {
        return ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter) this.companyAdapter$delegate.getValue());
    }

    private final com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter getPersonalAdapter()
    {
        return ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter) this.personalAdapter$delegate.getValue());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void n(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setListener$lambda$0(p0, p1, p2);
        return;
    }

    private final void notifyField(wo0 p2, int p3)
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter v1_1;
        if (p2.k != 1) {
            v1_1 = this.getPersonalAdapter();
        } else {
            v1_1 = this.getCompanyAdapter();
        }
        if ((p3 >= 0) && (p3 < v1_1.getItemCount())) {
            v1_1.notifyItemChanged(p3);
        }
        return;
    }

    public static synthetic com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter o(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.companyAdapter_delegate$lambda$0(p0);
    }

    private final void openAssist(String p2, String p3, String p4)
    {
        this.pendingCode = p3;
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CustomerAssistActivity").withString("type", p2).withString("phoneNumber", p4).navigation(this, 4102);
        return;
    }

    public static synthetic void openAssist$default(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        p0.openAssist(p1, p2, p3);
        return;
    }

    private final void openContactGroup()
    {
        this.closeKeyBord(this.getCurrentFocus());
        this.startActivityForResult(new android.content.Intent(this, com.yunke.aioutbound.view.main.customer.create.ContactGroupActivity), 4105);
        return;
    }

    private final void openCustomerGroup()
    {
        this.closeKeyBord(this.getCurrentFocus());
        this.startActivityForResult(new android.content.Intent(this, com.yunke.aioutbound.view.main.customer.create.CustomerGroupActivity), 4104);
        return;
    }

    private final void openFile(String p2)
    {
        this.uploadCode = p2;
        this.pendingCode = p2;
        android.content.Intent v2_2 = new android.content.Intent("android.intent.action.GET_CONTENT");
        v2_2.setType("*/*");
        v2_2.addCategory("android.intent.category.OPENABLE");
        this.startActivityForResult(v2_2, 4103);
        return;
    }

    private final void openPersonnel()
    {
        this.waitingFollower = 1;
        com.alibaba.android.arouter.facade.Postcard v0_3 = new android.os.Bundle();
        v0_3.putString("type", "pick");
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/PersonnelActivity").with(v0_3).navigation(this);
        return;
    }

    public static synthetic void p(boolean[] p0, android.content.DialogInterface p1, int p2, boolean p3)
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showMulti$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter personalAdapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p1)
    {
        return new com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter(p1.fieldCallback);
    }

    private final String pickedFileName(android.net.Uri p9)
    {
        String v1_0 = 0;
        try {
            android.net.Uri v3 = p9;
            try {
                int v0_1;
                String v9_1 = this.getContentResolver().query(p9, new String[] {"_display_name"}), 0, 0, 0);
            } catch (int v0_0) {
                String v9_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
                if (!kotlin.Result.isFailure-impl(v9_4)) {
                    v1_0 = v9_4;
                }
                String v1_1 = ((String) v1_0);
                if (v1_1 == null) {
                    v1_1 = v3.getLastPathSegment();
                }
                if (v1_1 == null) {
                    v1_1 = "";
                }
                String v9_9 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("[\\\\:*?\"<>|]").replace(kotlin.text.StringsKt.e0(v1_1, 47), "_")).toString();
                if (v9_9.length() <= 0) {
                    String v8_4;
                    String v8_3 = android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(this.getContentResolver().getType(v3));
                    if ((v8_3 != null) && (v8_3.length() != 0)) {
                        v8_4 = "customer_file.".concat(v8_3);
                    } else {
                        v8_4 = "customer_file";
                    }
                    return v8_4;
                } else {
                    return v9_9;
                }
            }
            if (v9_1 == null) {
                v0_1 = 0;
            } else {
                try {
                    if (!v9_1.moveToFirst()) {
                        v0_1 = 0;
                    } else {
                        v0_1 = v9_1.getString(0);
                    }
                } catch (int v0_3) {
                    Throwable v2_0 = v0_3;
                    try {
                        throw v2_0;
                    } catch (int v0_4) {
                        kotlin.io.CloseableKt.closeFinally(v9_1, v2_0);
                        throw v0_4;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v9_1, 0);
            }
            v9_4 = kotlin.Result.constructor-impl(v0_1);
        } catch (int v0_0) {
            v3 = p9;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2, java.util.List p3)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showRegion$lambda$0(p0, p1, p2, p3);
    }

    public static synthetic void r(wo0 p0, java.util.List p1, com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p2, int p3, boolean[] p4, android.content.DialogInterface p5, int p6)
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showMulti$lambda$1(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, ap0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        androidx.lifecycle.MutableLiveData v0_2 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) p0.viewModel());
        if ((v0_2 != null) && (v0_2.v != p2)) {
            v0_2.v = p2;
            v0_2.b.postValue(Boolean.TRUE);
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p2, Boolean p3)
    {
        androidx.lifecycle.MutableLiveData v2_1 = p2.bindLists();
        Boolean v3_0 = v2_1.phoneNumber;
        if ((v3_0 != null) && (v3_0.length() != 0)) {
            androidx.lifecycle.MutableLiveData v2_5 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) v2_1.viewModel());
            if (v2_5 != null) {
                Boolean v3_1 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.q(v3_0);
                if ((v3_1.length() != 0) && (!v2_5.h)) {
                    v2_5.h = 1;
                    v2_5.y(v3_1, 0);
                    v2_5.u(v3_1, 1);
                    v2_5.b.postValue(Boolean.TRUE);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, Boolean p1)
    {
        p0.bindLists();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p3, java.util.List p4)
    {
        Object v3_1 = p3.getCompanyAdapter();
        if (p4 == null) {
            p4 = kotlin.collections.CollectionsKt.emptyList();
        }
        v3_1.getClass();
        p4.getClass();
        Object v3_6 = v3_1.b;
        if ((v3_6 != null) && (v3_6.isAttachedToWindow())) {
            if (!p4.isEmpty()) {
                v3_6.setAdapter(new android.widget.ArrayAdapter(v3_6.getContext(), 17367050, p4));
                if (v3_6.hasFocus()) {
                    try {
                        v3_6.showDropDown();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (Object v3_3) {
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
                    }
                }
            } else {
                v3_6.dismissDropDown();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, ap0 p1)
    {
        p1.getClass();
        p0.showTip(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p2, String p3)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_broadcast_add_customer").postLiveData(Boolean.TRUE);
        int v0_4 = new android.content.Intent();
        if (p3 == null) {
            p3 = "";
        }
        p2.setResult(-1, v0_4.putExtra("phoneNumber", p3));
        p2.finish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p1, com.yunke.module_api.bean.PersonnelBean p2)
    {
        p2.getClass();
        if ((p1.waitingFollower) && (!p2.isDept())) {
            p1.waitingFollower = 0;
            kotlin.Unit v1_1 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) p1.viewModel());
            if (v1_1 != null) {
                String v0_1 = p2.getId();
                Boolean v2_1 = p2.getName();
                v0_1.getClass();
                v2_1.getClass();
                v1_1.r = v0_1;
                v1_1.v("userName", v2_1);
                v1_1.b.postValue(Boolean.TRUE);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void showAdPlatform(wo0 p9, int p10)
    {
        this.closeKeyBord(this.getCurrentFocus());
        new com.yunke.aioutbound.view.main.customer.create.CascadePickPopup(this, "广告平台", "请选择平台", 2, new no0(this, 0), new io0(this, p9, p10, 0)).q();
        return;
    }

    private static final kotlin.Unit showAdPlatform$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p7, wo0 p8, int p9, java.util.List p10)
    {
        p10.getClass();
        if (((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) p7.viewModel()) != null) {
            p8.getClass();
            p8.f(kotlin.collections.CollectionsKt.o(((Iterable) p10), "-", 0, 0, new t70(7), 30));
            String v10_3 = kotlin.collections.CollectionsKt.o(((Iterable) p10), "##", 0, 0, new t70(8), 30);
            v10_3.getClass();
            p8.q = v10_3;
        }
        p7.notifyField(p8, p9);
        return kotlin.Unit.INSTANCE;
    }

    private final void showCascade(wo0 p11, int p12)
    {
        java.util.List v2 = p11.j;
        if (!v2.isEmpty()) {
            com.yunke.aioutbound.dialog.DataListAdapter v10_5 = ((Iterable) v2);
            java.util.ArrayList v11_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_5));
            com.yunke.aioutbound.dialog.DataListAdapter v10_1 = v10_5.iterator();
            while (v10_1.hasNext()) {
                String v12_5 = ((com.yunke.module_api.bean.ShowFieldOption) v10_1.next()).getN();
                if (v12_5 == null) {
                    v12_5 = "";
                }
                v11_1.add(new jz0(v12_5, 0, 0));
            }
            com.yunke.aioutbound.dialog.DataListAdapter v10_2 = kotlin.collections.CollectionsKt.toMutableList(v11_1);
            int v1_1 = new com.yunke.aioutbound.dialog.DataListDialog(this);
            v1_1.g(v10_2);
            v1_1.c().setOnItemClickListener(new oo0(v1_1, v2, this, p11, p12, 1));
            v1_1.f();
            return;
        } else {
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showSingle$default(this, p11, p12, p11.i, 0, 8, 0);
            return;
        }
    }

    private final void showDate(wo0 p15, int p16)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        int v1_0 = kotlin.text.StringsKt.S(p15.b(), new String[] {"-"}), 0, 6);
        if (v1_0.size() >= 3) {
            int v2_3 = kotlin.text.StringsKt.toIntOrNull(((String) v1_0.get(0)));
            if (v2_3 != 0) {
                v0.set(1, v2_3.intValue());
            }
            int v2_7 = kotlin.text.StringsKt.toIntOrNull(((String) v1_0.get(1)));
            if (v2_7 != 0) {
                v0.set(2, (v2_7.intValue() - 1));
            }
            int v1_5 = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.take(((String) v1_0.get(2)), 2));
            if (v1_5 != 0) {
                v0.set(5, v1_5.intValue());
            }
        }
        new android.app.DatePickerDialog(this, new eh0(p15, this, p16, 1), v0.get(1), v0.get(2), v0.get(5)).show();
        return;
    }

    private static final void showDate$lambda$3(wo0 p1, com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p2, int p3, android.widget.DatePicker p4, int p5, int p6, int p7)
    {
        String v4_1 = String.format(java.util.Locale.CHINA, "%04d-%02d-%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p5), Integer.valueOf((p6 + 1)), Integer.valueOf(p7)}), 3));
        p1.getClass();
        java.util.List v5_3 = p1.m;
        p1.l = v4_1;
        if (p1.g == 1) {
            v5_3.clear();
            v5_3.add(v4_1);
        }
        p2.notifyField(p1, p3);
        return;
    }

    private final void showExtraContact(wo0 p11, int p12)
    {
        if (p11.h()) {
            java.util.List v0_5 = ((Iterable) p11.j);
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            java.util.List v0_6 = v0_5.iterator();
            while (v0_6.hasNext()) {
                qo0 v1_5 = v0_6.next();
                com.yunke.aioutbound.dialog.DataListDialog v2_5 = ((com.yunke.module_api.bean.ShowFieldOption) v1_5).getN();
                if ((v2_5 != null) && (!kotlin.text.StringsKt.isBlank(v2_5))) {
                    v3_1.add(v1_5);
                }
            }
            java.util.List v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_1));
            qo0 v1_2 = v3_1.size();
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity v4_0 = 0;
            while (v4_0 < v1_2) {
                com.yunke.aioutbound.dialog.DataListDialog v5_1 = v3_1.get(v4_0);
                v4_0++;
                com.yunke.aioutbound.dialog.DataListDialog v5_2 = ((com.yunke.module_api.bean.ShowFieldOption) v5_1);
                String v6_3 = ((String) p11.o.get(Integer.valueOf(v5_2.getId())));
                String v7_2 = "";
                if (v6_3 == null) {
                    v6_3 = "";
                }
                int v9 = v6_3.length();
                com.yunke.aioutbound.dialog.DataListDialog v5_3 = v5_2.getN();
                if (v9 != 0) {
                    v7_2 = ec4.c(v5_3, "：", v6_3);
                } else {
                    if (v5_3 != null) {
                        v7_2 = v5_3;
                    }
                }
                com.yunke.aioutbound.dialog.DataListDialog v5_5;
                if (v6_3.length() <= 0) {
                    v5_5 = 0;
                } else {
                    v5_5 = 1;
                }
                v0_2.add(new jz0(v7_2, 0, v5_5));
            }
            java.util.List v0_3 = kotlin.collections.CollectionsKt.toMutableList(v0_2);
            com.yunke.aioutbound.dialog.DataListDialog v2_2 = new com.yunke.aioutbound.dialog.DataListDialog(this);
            v2_2.g(v0_3);
            v2_2.c().setOnItemClickListener(new qo0(v2_2, v3_1, this, p11, p12));
            v2_2.f();
            return;
        } else {
            this.showFreeContact(p11, p12);
            return;
        }
    }

    private final void showFreeContact(wo0 p5, int p6)
    {
        java.util.List v0_1 = ((Iterable) p5.m);
        io0 v1_4 = new java.util.ArrayList();
        java.util.List v0_3 = v0_1.iterator();
        while (v0_3.hasNext()) {
            int v2_1 = v0_3.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v2_1))) {
                v1_4.add(v2_1);
            }
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.toMutableList(v1_4);
        v0_2.add("添加");
        this.showSingle(p5, p6, v0_2, new io0(this, p5, p6, 1));
        return;
    }

    private static final kotlin.Unit showFreeContact$lambda$1(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p3, wo0 p4, int p5, String p6)
    {
        p6.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, "添加")) {
            p3.confirmRemoveContact(p4, p5, p6);
        } else {
            com.yunke.module_base.view.dialog.EditDialog v6_1 = new com.yunke.module_base.view.dialog.EditDialog(p3).onShow().setTitle(p4.d);
            ro0 v0_2 = p4.d;
            StringBuilder v1_1 = new StringBuilder("请输入");
            v1_1.append(v0_2);
            v6_1.setHide(v1_1.toString()).setOnClickListener(new ro0(p3, p4, p5));
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showMulti(wo0 p10, int p11)
    {
        java.util.List v2 = p10.i;
        if (!v2.isEmpty()) {
            na v9_2 = v2.size();
            boolean[] v5_1 = new boolean[v9_2];
            wo0 v1_7 = 0;
            while (v1_7 < v9_2) {
                v5_1[v1_7] = p10.m.contains(v2.get(v1_7));
                v1_7++;
            }
            na v9_1 = new na;
            v9_1(this);
            v9_1.setTitle(p10.d);
            ho0 v0_0 = new String[0];
            v9_1.setMultiChoiceItems(((CharSequence[]) ((java.util.Collection) v2).toArray(v0_0)), v5_1, new fo0(v5_1));
            v9_1.setNegativeButton(this.getString(com.yunke.lib_common.R$string.cancel), 0);
            v9_1.setPositiveButton(this.getString(com.yunke.lib_common.R$string.confirm), new ho0(p10, v2, this, p11, v5_1));
            v9_1.show();
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "暂无可选项", 0, 4, 0);
            return;
        }
    }

    private static final void showMulti$lambda$0(boolean[] p0, android.content.DialogInterface p1, int p2, boolean p3)
    {
        p0[p2] = p3;
        return;
    }

    private static final void showMulti$lambda$1(wo0 p8, java.util.List p9, com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p10, int p11, boolean[] p12, android.content.DialogInterface p13, int p14)
    {
        p13 = p8.m;
        p13.clear();
        String v9_3 = ((Iterable) p9).iterator();
        int v14_3 = 0;
        while (v9_3.hasNext()) {
            String v0_0 = v9_3.next();
            int v1 = (v14_3 + 1);
            if (v14_3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v0_1 = ((String) v0_0);
            if ((p12[v14_3]) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "无"))) {
                p13.add(v0_1);
            }
            v14_3 = v1;
        }
        p8.f(kotlin.collections.CollectionsKt.o(((Iterable) p13), ",", 0, 0, 0, 62));
        p10.notifyField(p8, p11);
        return;
    }

    private final void showRegion(wo0 p9, int p10)
    {
        this.closeKeyBord(this.getCurrentFocus());
        new com.yunke.aioutbound.view.main.customer.create.CascadePickPopup(this, "请选择地区", "请选择省份/地区", 2147483647, new so0(this, 0), new io0(this, p9, p10, 2)).q();
        return;
    }

    private static final kotlin.Unit showRegion$lambda$0(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p9, wo0 p10, int p11, java.util.List p12)
    {
        p12.getClass();
        if (((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) p9.viewModel()) != null) {
            p10.getClass();
            String v12_1 = kotlin.collections.CollectionsKt.o(((Iterable) p12), "-", 0, 0, new t70(10), 30);
            java.util.List v2_1 = p10.m;
            if (!p10.g()) {
                p10.f(v12_1);
                v2_1.clear();
                if (v12_1.length() > 0) {
                    v2_1.add(v12_1);
                }
            } else {
                p10.f(v12_1);
                java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p12)));
                String v12_3 = ((Iterable) p12).iterator();
                while (v12_3.hasNext()) {
                    v3_2.add(((md0) v12_3.next()).a);
                }
                String v12_4 = v3_2.size();
                String v0_5 = "--";
                if (v12_4 != null) {
                    if ((v12_4 == 1) || (v12_4 == 2)) {
                        v0_5 = a65.a(kotlin.collections.CollectionsKt.o(v3_2, "-", 0, 0, 0, 62), "--");
                    } else {
                        if (v12_4 == 3) {
                            v0_5 = kotlin.collections.CollectionsKt.o(v3_2, "-", 0, 0, 0, 62);
                        } else {
                            v0_5 = a65.a(kotlin.collections.CollectionsKt.o(v3_2, "-", 0, 0, 0, 62), "-");
                        }
                    }
                }
                v0_5.getClass();
                p10.q = v0_5;
            }
        }
        p9.notifyField(p10, p11);
        return kotlin.Unit.INSTANCE;
    }

    private final void showSingle(wo0 p15, int p16, java.util.List p17, kotlin.jvm.functions.Function1 p18)
    {
        if (!p17.isEmpty()) {
            java.util.List v0_2 = p15.b();
            java.util.ArrayList v3_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p17)));
            java.util.Iterator v1_0 = ((Iterable) p17).iterator();
            while (v1_0.hasNext()) {
                String v4_2 = ((String) v1_0.next());
                v3_0.add(new jz0(v4_2, 0, kotlin.jvm.internal.Intrinsics.areEqual(v4_2, v0_2)));
            }
            java.util.List v0_1 = kotlin.collections.CollectionsKt.toMutableList(v3_0);
            com.yunke.aioutbound.dialog.DataListDialog v8_1 = new com.yunke.aioutbound.dialog.DataListDialog(this);
            v8_1.g(v0_1);
            v8_1.c().setOnItemClickListener(new oo0(v8_1, p18, this, p15, p16, 2));
            v8_1.f();
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "暂无可选项", 0, 4, 0);
            return;
        }
    }

    public static synthetic void showSingle$default(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2, java.util.List p3, kotlin.jvm.functions.Function1 p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.showSingle(p1, p2, p3, p4);
        return;
    }

    private final void showTip(ap0 p6)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.module_base.view.dialog.MessageDialog v2_2;
            com.yunke.module_base.view.dialog.MessageDialog v0_3 = new com.yunke.module_base.view.dialog.MessageDialog(this);
            boolean v1 = (p6 instanceof yo0);
            if (!v1) {
                if (!(p6 instanceof xo0)) {
                    if (!(p6 instanceof zo0)) {
                        wq1.q();
                        return;
                    } else {
                        v2_2 = "该手机号在公司内已有相同号码的客户";
                    }
                } else {
                    v2_2 = "此客户已有跟进人";
                }
            } else {
                v2_2 = "您已有此客户,是否继续编辑";
            }
            to0 v3_4;
            com.yunke.module_base.view.dialog.MessageDialog v2_4 = v0_3.onShow().setTitle("提醒").setContent(v2_2).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm));
            if (!v1) {
                v3_4 = 0;
            } else {
                v3_4 = this.getString(com.yunke.lib_common.R$string.cancel);
            }
            v2_4.setCancel(v3_4).setOnClickListener(new to0(p6, this, v1));
            if (!v1) {
                v0_3.setCancelable(0);
            }
            return;
        }
        return;
    }

    public static synthetic com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter t(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.personalAdapter_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, com.yunke.module_api.bean.PersonnelBean p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2, String p3)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showFreeContact$lambda$1(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, wo0 p1, int p2, java.util.List p3)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showAdPlatform$lambda$0(p0, p1, p2, p3);
    }

    public static synthetic void x(wo0 p0, com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p1, int p2, android.widget.DatePicker p3, int p4, int p5, int p6)
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.showDate$lambda$3(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public void initData()
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            int v1_0;
            int v1_5 = this.phoneNumber;
            if ((v1_5 != 0) && (v1_5.length() != 0)) {
                v1_0 = "编辑客户";
            } else {
                v1_0 = "新建客户";
            }
            v0_6.setTitleText(v1_0);
        }
        int v2_0 = this.getToolBarView();
        if (v2_0 != 0) {
            String v3 = this.getString(com.yunke.lib_common.R$string.save);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_0, v3, 0, 0, 6, 0);
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setAddResource(0);
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_4 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v0_4 != null) {
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_5 = v0_4.recyclerPersonal;
            if (v0_5 != null) {
                v0_5.setAdapter(this.getPersonalAdapter());
            }
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_8 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v0_8 != null) {
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_9 = v0_8.recyclerCompany;
            if (v0_9 != null) {
                v0_9.setAdapter(this.getCompanyAdapter());
            }
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_11 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v0_11 != null) {
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_12 = v0_11.layoutPersonalSection;
            if (v0_12 != null) {
                v0_12.setClipToOutline(1);
            }
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_14 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v0_14 != null) {
            com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_15 = v0_14.layoutCompanySection;
            if (v0_15 != null) {
                v0_15.setClipToOutline(1);
            }
        }
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel v0_17 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_17 != null) {
            int v2_3;
            int v2_1 = this.phoneNumber;
            if ((v2_1 != 0) && (v2_1.length() != 0)) {
                v2_3 = 0;
            } else {
                v2_3 = 1;
            }
            v0_17.u = (1 ^ v2_3);
            v0_17.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        if ((p8 == -1) && (p9 != 0)) {
            kotlinx.coroutines.CoroutineDispatcher v1_0 = "";
            if (p7 == 4104) {
                androidx.lifecycle.MutableLiveData v6_1 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
                if (v6_1 != null) {
                    Boolean v7_2 = p9.getStringExtra("group_id");
                    if (v7_2 == null) {
                        v7_2 = "";
                    }
                    wo0 v8_1 = p9.getStringExtra("group_name");
                    if (v8_1 != null) {
                        v1_0 = v8_1;
                    }
                    if (!kotlin.text.StringsKt.isBlank(v7_2)) {
                        wo0 v8_4 = v6_1.j("groupId");
                        if (v8_4 != null) {
                            v8_4.q = v7_2;
                            if (!kotlin.text.StringsKt.isBlank(v1_0)) {
                                v7_2 = v1_0;
                            }
                            v8_4.l = v7_2;
                            v6_1.b.postValue(Boolean.TRUE);
                        }
                    }
                }
            } else {
                if (p7 == 4105) {
                    androidx.lifecycle.MutableLiveData v6_4 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
                    if (v6_4 != null) {
                        Boolean v7_4 = p9.getStringExtra("group_name");
                        if (v7_4 != null) {
                            v1_0 = v7_4;
                        }
                        v6_4.v("groups", v1_0);
                        v6_4.b.postValue(Boolean.TRUE);
                        return;
                    }
                } else {
                    wo0 v8_7 = this.pendingCode;
                    if (v8_7 != null) {
                        if (p7 == 4102) {
                            Boolean v7_8 = p9.getStringExtra("assistText");
                            if (v7_8 != null) {
                                v1_0 = v7_8;
                            }
                            if (!kotlin.text.StringsKt.isBlank(v1_0)) {
                                androidx.lifecycle.MutableLiveData v6_7 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
                                if (v6_7 != null) {
                                    v6_7.w(v8_7, v1_0);
                                    return;
                                }
                            }
                        } else {
                            if (p7 == 4103) {
                                Boolean v7_10 = p9.getData();
                                if (v7_10 != null) {
                                    Boolean v7_11 = this.copyPickedFile(v7_10);
                                    if (v7_11 != null) {
                                        androidx.lifecycle.MutableLiveData v6_9 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
                                        if (v6_9 != null) {
                                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_9), kotlinx.coroutines.Dispatchers.getIO(), 0, new lp0(v6_9, v8_7, v7_11, 0), 2, 0);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void setListener()
    {
        androidx.appcompat.widget.SwitchCompat v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 3));
        }
        androidx.appcompat.widget.SwitchCompat v0_3 = ((com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding) this.viewBinding());
        if (v0_3 != null) {
            androidx.appcompat.widget.SwitchCompat v0_1 = v0_3.switchRequired;
            if (v0_1 != null) {
                v0_1.setOnCheckedChangeListener(new xj(this, 2));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(11, new go0(this, 5)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(11, new go0(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(11, new go0(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(11, new go0(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = ((com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel) this.viewModel());
        if (v0_12 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new z(11, new go0(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_select_personnel").observe(this, new z(11, new go0(this, 4)));
        return;
    }
}
