package com.yunke.aioutbound.view.setting;
public final class SettingSmsActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    private com.yunke.module_api.bean.HangupTaskConfigBean configBean;
    private final kotlin.Lazy mAdapter$delegate;
    private com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter mCateAdapter;
    private final java.util.ArrayList mChannelTemplateList;
    private final t44 mMetricListener;
    private final u44 mMoreListener;
    private final java.util.List mSimCardList;
    private final java.util.ArrayList mSmsTemplateList;
    private final v44 mSwitchListener;
    private final w44 mTagListener;
    private int simCard;
    private int smsChannel;
    private String templateId;

    public SettingSmsActivity()
    {
        this.mAdapter$delegate = kotlin.LazyKt.lazy(new ef2(this, 16));
        this.mSimCardList = new java.util.ArrayList();
        this.mSmsTemplateList = new java.util.ArrayList();
        this.mChannelTemplateList = new java.util.ArrayList();
        this.simCard = v74.a.b();
        this.smsChannel = r44.a.a();
        this.templateId = "";
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.mTagListener = new w44(this);
        this.mSwitchListener = new v44(this);
        this.mMetricListener = new t44(this);
        this.mMoreListener = new u44();
        return;
    }

    public static final synthetic com.yunke.module_api.bean.HangupTaskConfigBean access$getConfigBean$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.configBean;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic com.yunke.aioutbound.view.setting.adapter.SettingAdapter access$getMAdapter(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter access$getMCateAdapter$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.mCateAdapter;
    }

    public static final synthetic java.util.ArrayList access$getMChannelTemplateList$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.mChannelTemplateList;
    }

    public static final synthetic java.util.List access$getMSimCardList$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.mSimCardList;
    }

    public static final synthetic java.util.ArrayList access$getMSmsTemplateList$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.mSmsTemplateList;
    }

    public static final synthetic int access$getSimCard$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.simCard;
    }

    public static final synthetic int access$getSmsChannel$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.smsChannel;
    }

    public static final synthetic String access$getTemplateId$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return p0.templateId;
    }

    public static final synthetic void access$setSimCard$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, int p1)
    {
        p0.simCard = p1;
        return;
    }

    public static final synthetic void access$setSmsChannel$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, int p1)
    {
        p0.smsChannel = p1;
        return;
    }

    public static final synthetic void access$setTemplateId$p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, String p1)
    {
        p0.templateId = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.setting.SettingSmsViewModel access$viewModel(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) p0.viewModel());
    }

    private final com.yunke.aioutbound.view.setting.adapter.SettingAdapter getMAdapter()
    {
        return ((com.yunke.aioutbound.view.setting.adapter.SettingAdapter) this.mAdapter$delegate.getValue());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, com.yunke.module_api.bean.HangupTaskConfigBean p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final com.yunke.aioutbound.view.setting.adapter.SettingAdapter mAdapter_delegate$lambda$0(com.yunke.aioutbound.view.setting.SettingSmsActivity p1)
    {
        return new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.setting.SettingSmsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic com.yunke.aioutbound.view.setting.adapter.SettingAdapter r(com.yunke.aioutbound.view.setting.SettingSmsActivity p0)
    {
        return com.yunke.aioutbound.view.setting.SettingSmsActivity.mAdapter_delegate$lambda$0(p0);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.setting.SettingSmsActivity p1, com.yunke.module_api.bean.HangupTaskConfigBean p2)
    {
        p1.configBean = p2;
        if (p2 != null) {
            p1.simCard = p2.getSimCard();
            p1.smsChannel = p2.getSmsChannel();
            String v2_1 = p2.getTemplate();
            if (v2_1 == null) {
                v2_1 = "";
            }
            p1.templateId = v2_1;
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.setting.SettingSmsActivity p2, java.util.List p3)
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySettingSmsBinding) p2.viewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.cateRecyclerView;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        kotlin.Unit v2_2 = p2.mCateAdapter;
        if (v2_2 != null) {
            p3.getClass();
            v2_2.setList(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.setting.SettingSmsActivity p2, java.util.List p3)
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySettingSmsBinding) p2.viewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.recyclerView;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        kotlin.Unit v2_2 = p2.getMAdapter();
        p3.getClass();
        v2_2.setList(p3);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.setting.SettingSmsActivity p2, java.util.List p3)
    {
        if ((p3 != null) && ((((java.util.Collection) p3).isEmpty() ^ 1) == 1)) {
            p2.mSimCardList.clear();
            p2.mSimCardList.addAll(((java.util.Collection) p3));
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.setting.SettingSmsActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.mSmsTemplateList.clear();
            p1.mSmsTemplateList.addAll(((java.util.Collection) p2));
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.setting.SettingSmsActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.mChannelTemplateList.clear();
            p1.mChannelTemplateList.addAll(((java.util.Collection) p2));
        }
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.set_up_automatic_sms_sending_title);
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        int v2_4 = this.getToolBarView();
        if (v2_4 != 0) {
            kotlinx.coroutines.CoroutineScope v3_0 = this.getString(com.yunke.lib_common.R$string.save);
            v3_0.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_4, v3_0, 0, 0, 6, 0);
        }
        this.mCateAdapter = new com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter(this.mTagListener, this.mMoreListener, this.mSwitchListener, this.mMetricListener);
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_5 = ((com.yunke.aioutbound.databinding.ActivitySettingSmsBinding) this.viewBinding());
        if (v0_5 != null) {
            com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_6 = v0_5.cateRecyclerView;
            if (v0_6 != null) {
                v0_6.setItemAnimator(0);
            }
        }
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_8 = ((com.yunke.aioutbound.databinding.ActivitySettingSmsBinding) this.viewBinding());
        if (v0_8 != null) {
            com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_9 = v0_8.cateRecyclerView;
            if (v0_9 != null) {
                v0_9.setAdapter(this.mCateAdapter);
            }
        }
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_11 = ((com.yunke.aioutbound.databinding.ActivitySettingSmsBinding) this.viewBinding());
        if (v0_11 != null) {
            com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_12 = v0_11.recyclerView;
            if (v0_12 != null) {
                v0_12.setAdapter(this.getMAdapter());
            }
        }
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_14 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_14 != null) {
            v0_14.loadData(this);
        }
        com.yunke.aioutbound.view.setting.SettingSmsViewModel v0_16 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_16 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_16), kotlinx.coroutines.Dispatchers.getIO(), 0, new z44(v0_16, this.callType, this, 0), 2, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p17, int p18, u34 p19)
    {
        p17.getClass();
        p19.getClass();
        if (kotlin.jvm.internal.Intrinsics.areEqual(p19.h(), this.getString(com.yunke.lib_common.R$string.select_sms_template))) {
            com.yunke.aioutbound.dialog.SmsWheelDialog v1_1 = new com.yunke.aioutbound.dialog.SmsWheelDialog(this.getContext());
            v1_1.show();
            x44 v2_7 = this.smsChannel;
            int v3_3 = this.simCard;
            u34 v4_1 = this.templateId;
            int v5_2 = this.mSimCardList;
            int v6_1 = this.mSmsTemplateList;
            int v7_0 = this.mChannelTemplateList;
            v5_2.getClass();
            v6_1.getClass();
            v7_0.getClass();
            boolean v8_4 = v1_1.c;
            v8_4.clear();
            v8_4.addAll(((java.util.Collection) v5_2));
            int v9_4 = new java.util.ArrayList();
            long v10_2 = new java.util.ArrayList();
            java.util.ArrayList v11_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_1));
            kotlin.Unit v12_4 = v6_1.size();
            boolean v14_4 = 0;
            while (v14_4 < v12_4) {
                java.util.LinkedHashMap v15_7 = v6_1.get(v14_4);
                v14_4++;
                v11_1.add(Boolean.valueOf(v9_4.add(((com.yunke.module_api.bean.SmsTemplateItemBean) v15_7).getTitle())));
            }
            java.util.ArrayList v11_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_0));
            kotlin.Unit v12_6 = v7_0.size();
            boolean v14_3 = 0;
            while (v14_3 < v12_6) {
                java.util.LinkedHashMap v15_2 = v7_0.get(v14_3);
                v14_3++;
                v11_3.add(Boolean.valueOf(v10_2.add(((com.yunke.module_api.bean.SmsTemplateItemBean) v15_2).getTitle())));
            }
            int v5_3 = ((Iterable) v5_2);
            java.util.ArrayList v11_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v5_3));
            int v5_4 = v5_3.iterator();
            while (v5_4.hasNext()) {
                kotlin.Unit v12_1 = ((String) v5_4.next());
                java.util.LinkedHashMap v15_1 = v1_1.d;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_1, v1_1.getContext().getString(com.yunke.lib_common.R$string.official_channels))) {
                    v15_1.put(v12_1, v9_4);
                } else {
                    v15_1.put(v12_1, v10_2);
                }
                v11_5.add(kotlin.Unit.INSTANCE);
            }
            if (v2_7 != 1) {
                if (v3_3 != 1) {
                    v1_1.a = 1;
                } else {
                    v1_1.a = 0;
                }
                x44 v2_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_1));
                int v3_5 = v6_1.size();
                int v5_6 = 0;
                int v7_1 = 0;
                while (v7_1 < v3_5) {
                    boolean v8_5 = v6_1.get(v7_1);
                    v7_1++;
                    int v9_5 = (v5_6 + 1);
                    if (v5_6 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v4_1, String.valueOf(((com.yunke.module_api.bean.SmsTemplateItemBean) v8_5).getId()))) {
                        v1_1.b = v5_6;
                    }
                    v2_10.add(kotlin.Unit.INSTANCE);
                    v5_6 = v9_5;
                }
            } else {
                v1_1.a = (v8_4.size() - 1);
                x44 v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_0));
                int v3_0 = v7_0.size();
                int v5_0 = 0;
                int v6_0 = 0;
                while (v6_0 < v3_0) {
                    boolean v8_0 = v7_0.get(v6_0);
                    v6_0++;
                    int v9_0 = (v5_0 + 1);
                    if (v5_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v4_1, String.valueOf(((com.yunke.module_api.bean.SmsTemplateItemBean) v8_0).getId()))) {
                        v1_1.b = v5_0;
                    }
                    v2_0.add(kotlin.Unit.INSTANCE);
                    v5_0 = v9_0;
                }
            }
            x44 v2_2 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) v1_1.getMViewBinding());
            if (v2_2 != null) {
                x44 v2_3 = v2_2.firstWheelView;
                if (v2_3 != null) {
                    v2_3.setDefaultPosition(v1_1.a);
                }
            }
            v1_1.c(0);
            v1_1.e = new x44(p19, this, p18);
        }
        return;
    }

    public void setListener()
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setMenuListener(new y44(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.h;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(6, new s44(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(6, new s44(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(6, new s44(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.c;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(6, new s44(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.d;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(6, new s44(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.setting.SettingSmsViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.e;
            if (v0_17 != null) {
                v0_17.observe(this, new k04(6, new s44(this, 5)));
            }
        }
        return;
    }
}
