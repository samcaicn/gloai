package com.yunke.aioutbound.view.setting;
public final class SettingQYWechatActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    private int intervalTimePosition;
    private final kotlin.Lazy mAdapter$delegate;
    private ch mAssistantCard;
    private com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter mCateAdapter;
    private final java.util.List mIntervalTimeList;
    private final h44 mMetricListener;
    private final i44 mMoreListener;
    private final java.util.List mReportList;
    private final j44 mSwitchListener;
    private final k44 mTagListener;
    private final java.util.List mWechatList;
    private int reportPosition;
    private int wechatPosition;

    public SettingQYWechatActivity()
    {
        this.mAdapter$delegate = kotlin.LazyKt.lazy(new ef2(this, 15));
        this.mIntervalTimeList = new java.util.ArrayList();
        this.mReportList = new java.util.ArrayList();
        this.mWechatList = new java.util.ArrayList();
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.mTagListener = new k44(this);
        this.mSwitchListener = new j44(this);
        this.mMetricListener = new h44(this);
        this.mMoreListener = new i44();
        return;
    }

    public static final synthetic void access$dismissLoading(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        p0.dismissLoading();
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic com.yunke.aioutbound.view.setting.adapter.SettingAdapter access$getMAdapter(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter access$getMCateAdapter$p(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        return p0.mCateAdapter;
    }

    public static final synthetic void access$showLoading(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, String p1)
    {
        p0.showLoading(p1);
        return;
    }

    public static final synthetic void access$updateItemData(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, int p1, u34 p2, String p3)
    {
        p0.updateItemData(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.setting.SettingQYWechatViewModel access$viewModel(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        return ((com.yunke.aioutbound.view.setting.SettingQYWechatViewModel) p0.viewModel());
    }

    private final com.yunke.aioutbound.view.setting.adapter.SettingAdapter getMAdapter()
    {
        return ((com.yunke.aioutbound.view.setting.adapter.SettingAdapter) this.mAdapter$delegate.getValue());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, int p1, u34 p2, int p3)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.onItemClick$lambda$2(p0, p1, p2, p3);
    }

    private static final com.yunke.aioutbound.view.setting.adapter.SettingAdapter mAdapter_delegate$lambda$0(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p1)
    {
        return new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, int p1, u34 p2, int p3)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.onItemClick$lambda$3(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit onItemClick$lambda$0(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p1, int p2, u34 p3, int p4)
    {
        p1.wechatPosition = p4;
        p1.updateItemData(p2, p3, ((String) p1.mWechatList.get(p4)));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onItemClick$lambda$2(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p1, int p2, u34 p3, int p4)
    {
        p1.intervalTimePosition = p4;
        String v4_2 = p1.mIntervalTimeList.get(p4);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(v4_2);
        v0_2.append("s");
        p1.updateItemData(p2, p3, v0_2.toString());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onItemClick$lambda$3(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p1, int p2, u34 p3, int p4)
    {
        p1.reportPosition = p4;
        p1.updateItemData(p2, p3, String.valueOf(((Number) p1.mReportList.get(p4)).intValue()));
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0, int p1, u34 p2, int p3)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.onItemClick$lambda$0(p0, p1, p2, p3);
    }

    public static synthetic com.yunke.aioutbound.view.setting.adapter.SettingAdapter q(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p0)
    {
        return com.yunke.aioutbound.view.setting.SettingQYWechatActivity.mAdapter_delegate$lambda$0(p0);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p2, java.util.List p3)
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) p2.viewBinding());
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

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.setting.SettingQYWechatActivity p2, java.util.List p3)
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) p2.viewBinding());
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

    private final void showEditDialog(int p3, u34 p4, String p5)
    {
        new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow().setTitle(p4.h()).setHide(p5).setOnClickListener(new n44(this, p3, p4));
        return;
    }

    private final void updateItemData(int p1, u34 p2, String p3)
    {
        p2.p(p3);
        this.getMAdapter().setData(p1, p2);
        return;
    }

    public void initData()
    {
        java.util.List v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            String v1_18 = this.getString(com.yunke.lib_common.R$string.set_up_automatic_qy_wechat_addition_title);
            v1_18.getClass();
            v0_0.setTitleText(v1_18);
        }
        android.content.Context v3_9 = this.getToolBarView();
        if (v3_9 != null) {
            Integer v4_1 = this.getString(com.yunke.lib_common.R$string.save);
            v4_1.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v3_9, v4_1, 0, 0, 6, 0);
        }
        this.mCateAdapter = new com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter(this.mTagListener, this.mMoreListener, this.mSwitchListener, this.mMetricListener);
        java.util.List v0_13 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) this.viewBinding());
        if (v0_13 != null) {
            java.util.List v0_14 = v0_13.cateRecyclerView;
            if (v0_14 != null) {
                v0_14.setAdapter(this.mCateAdapter);
            }
        }
        java.util.List v0_16 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) this.viewBinding());
        if (v0_16 != null) {
            java.util.List v0_17 = v0_16.cateRecyclerView;
            if (v0_17 != null) {
                v0_17.setItemAnimator(0);
            }
        }
        java.util.List v0_19 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) this.viewBinding());
        if (v0_19 != null) {
            java.util.List v0_20 = v0_19.recyclerView;
            if (v0_20 != null) {
                v0_20.setAdapter(this.getMAdapter());
            }
        }
        java.util.List v0_22 = ((com.yunke.aioutbound.databinding.ActivitySettingWechatBinding) this.viewBinding());
        if (v0_22 != null) {
            kotlinx.coroutines.CoroutineScope v9_0 = v0_22.assistantCheckCard;
            if (v9_0 != null) {
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
                    v9_0.getRoot().setVisibility(8);
                } else {
                    this.mAssistantCard = new ch(this, v9_0, new d70(1, this, com.yunke.aioutbound.view.setting.SettingQYWechatActivity, "showLoading", "showLoading(Ljava/lang/String;)V", 0, 4), new f44(0, this, com.yunke.aioutbound.view.setting.SettingQYWechatActivity, "dismissLoading", "dismissLoading()V", 0, 0));
                }
            }
        }
        java.util.List v0_31 = ((com.yunke.aioutbound.view.setting.SettingQYWechatViewModel) this.viewModel());
        if (v0_31 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_31), kotlinx.coroutines.Dispatchers.getIO(), 0, new o44(v0_31, this.callType, this, 0), 2, 0);
        }
        java.util.List v0_1 = 0;
        while (v0_1 < 61) {
            this.mIntervalTimeList.add(Integer.valueOf(v0_1));
            v0_1++;
        }
        this.intervalTimePosition = 3;
        String v1_1 = 1;
        while(true) {
            android.content.Context v3_0 = this.mReportList;
            if (v1_1 >= 31) {
                break;
            }
            v3_0.add(Integer.valueOf(v1_1));
            v1_1++;
        }
        this.reportPosition = (v3_0.size() - 1);
        this.mWechatList.add(an3.a.a(this.getContext()));
        this.mWechatList.add(an3.b.a(this.getContext()));
        this.mWechatList.add(an3.c.a(this.getContext()));
        this.mWechatList.add(an3.d.a(this.getContext()));
        this.mWechatList.add(an3.e.a(this.getContext()));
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

    public void onItemClick(android.view.View p7, int p8, u34 p9)
    {
        p7.getClass();
        p9.getClass();
        com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_7 = p9.h();
        int v1_3 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.choose_to_add_a_qy_wechat_account))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.Interval_time_for_adding_people))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.set_verification_message))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.add_friend_comment_prefix))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.set_tags))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.one_qy_wechat_daily_limit))) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.getString(com.yunke.lib_common.R$string.set_add_qy_wx_strategy))) {
                                    com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_9 = p9.i();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_9, this.getString(com.yunke.lib_common.R$string.add_wx_strategy_rotate))) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v7_9, this.getString(com.yunke.lib_common.R$string.add_wx_strategy_alternate))) {
                                            v1_3 = 2;
                                        }
                                    } else {
                                        v1_3 = 1;
                                    }
                                    com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_12 = new com.yunke.aioutbound.dialog.AddWxStrategyDialog(this.getContext(), 1);
                                    v7_12.show();
                                    v7_12.b = v1_3;
                                    v7_12.e();
                                    v7_12.c = new l44(this, p8, p9);
                                }
                                return;
                            } else {
                                com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_14 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new d44(this, p8, p9, 2));
                                v7_14.d();
                                v7_14.f(p9.h());
                                v7_14.e(this.mReportList, this.reportPosition);
                                return;
                            }
                        } else {
                            com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_16 = this.getString(com.yunke.lib_common.R$string.set_tags_hide);
                            v7_16.getClass();
                            this.showEditDialog(p8, p9, v7_16);
                            return;
                        }
                    } else {
                        com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_18 = this.getString(com.yunke.lib_common.R$string.add_friend_comment_prefix_hide);
                        v7_18.getClass();
                        this.showEditDialog(p8, p9, v7_18);
                        return;
                    }
                } else {
                    com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_2 = this.getString(com.yunke.lib_common.R$string.set_verification_message_hide);
                    v7_2.getClass();
                    this.showEditDialog(p8, p9, v7_2);
                    return;
                }
            } else {
                com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_4 = new java.util.ArrayList();
                l44 v0_2 = ((Iterable) this.mIntervalTimeList);
                int v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_2));
                l44 v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    v1_1.add(Boolean.valueOf(v7_4.add(this.getContext().getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(((Number) v0_3.next()).intValue())})))));
                }
                l44 v0_5 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new d44(this, p8, p9, 1));
                v0_5.d();
                v0_5.f(p9.h());
                v0_5.e(v7_4, this.intervalTimePosition);
                return;
            }
        } else {
            com.yunke.aioutbound.dialog.AddWxStrategyDialog v7_6 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new d44(this, p8, p9, 0));
            v7_6.d();
            v7_6.f(p9.h());
            v7_6.e(this.mWechatList, this.wechatPosition);
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        ch v0_1 = this.mAssistantCard;
        if (v0_1 != null) {
            v0_1.b();
        }
        return;
    }

    public void setListener()
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setMenuListener(new m44(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.setting.SettingQYWechatViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(5, new e44(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.setting.SettingQYWechatViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(5, new e44(this, 1)));
            }
        }
        return;
    }
}
