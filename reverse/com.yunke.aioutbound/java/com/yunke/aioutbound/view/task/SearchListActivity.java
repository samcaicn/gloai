package com.yunke.aioutbound.view.task;
public final class SearchListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean isSelectAll;
    private String keyword;
    private final android.os.Handler searchHandler;
    private Runnable searchRunnable;
    public String taskId;
    public int taskStatus;
    public String titleStr;

    public SearchListActivity()
    {
        this.taskId = "";
        this.titleStr = "";
        this.taskStatus = com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey();
        this.searchHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic String access$getKeyword$p(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return p0.keyword;
    }

    public static final synthetic android.os.Handler access$getSearchHandler$p(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return p0.searchHandler;
    }

    public static final synthetic Runnable access$getSearchRunnable$p(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return p0.searchRunnable;
    }

    public static final synthetic void access$setKeyword$p(com.yunke.aioutbound.view.task.SearchListActivity p0, String p1)
    {
        p0.keyword = p1;
        return;
    }

    public static final synthetic void access$setSearchRunnable$p(com.yunke.aioutbound.view.task.SearchListActivity p0, Runnable p1)
    {
        p0.searchRunnable = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.task.SearchListViewModel access$viewModel(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return ((com.yunke.aioutbound.view.task.SearchListViewModel) p0.viewModel());
    }

    private final void createNewTask()
    {
        androidx.lifecycle.MutableLiveData v0_5 = ((Iterable) this.getMAdapter().getList());
        int v1_6 = new java.util.ArrayList();
        androidx.lifecycle.MutableLiveData v0_8 = v0_5.iterator();
        while (v0_8.hasNext()) {
            android.os.Bundle v2_3 = v0_8.next();
            if (((com.yunke.module_api.bean.TaskDetailBean) v2_3).isCheck()) {
                v1_6.add(v2_3);
            }
        }
        if (!v1_6.isEmpty()) {
            androidx.lifecycle.MutableLiveData v0_2 = this.getContext();
            android.os.Bundle v2_2 = new android.os.Bundle();
            v2_2.putString("name", this.titleStr);
            v2_2.putString("taskCustomerList", com.yunke.lib_common.util.GSonUtil.toJson(v1_6));
            Class vtmp12 = v0_2.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CreateTaskActivity").with(v2_2).navigation(v0_2);
            this.finish();
            return;
        } else {
            androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
            if (v0_6 != null) {
                androidx.lifecycle.MutableLiveData v0_7 = v0_6.getToastLd();
                if (v0_7 != null) {
                    v0_7.postValue(this.getString(com.yunke.lib_common.R$string.please_select_number));
                }
            }
            return;
        }
    }

    private final boolean isBaiRongTask(com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return p1.isBaiRongTask();
    }

    private final void jumpToCallRecordActivity(com.yunke.module_db.bean.CallRecordDbBean p6)
    {
        if (p6 != null) {
            String v0_1 = p6.getCustomerName();
            if (v0_1.length() == 0) {
                v0_1 = p6.getPhone();
            }
            android.content.Context v5_1 = this.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putLong("id", p6.getId());
            v1_1.putString("title", tm2.L(v0_1));
            ee.z(v5_1, "/App/CallRecordActivity", v1_1, v5_1);
        }
        return;
    }

    private final void jumpToPContactsDetailsActivity(com.yunke.module_api.bean.TaskDetailBean p6)
    {
        if (!p6.isCustomer()) {
            android.os.Bundle v0_3 = this.getTAG();
            v0_3.getClass();
            qq0.s("跳转到通话列表 cellphone=", p6.getCellphone(), "   taskId=", p6.getTaskId(), v0_3);
            android.content.Context v5_1 = this.getContext();
            android.os.Bundle v0_2 = new android.os.Bundle();
            v0_2.putString("phoneNumber", p6.getCellphone());
            v0_2.putString("taskId", p6.getTaskId());
            ee.z(v5_1, "/App/CallDetailActivity", v0_2, v5_1);
            return;
        } else {
            android.content.Context v5_2 = this.getContext();
            String v6_3 = p6.getCellphone();
            v5_2.getClass();
            a75.n(v5_2, v6_3);
            return;
        }
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.SearchListActivity p0, com.yunke.module_db.bean.CallRecordDbBean p1)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private static final kotlin.Unit onItemClick$lambda$0(com.yunke.aioutbound.view.task.SearchListActivity p8, com.yunke.module_api.bean.TaskDetailBean p9)
    {
        p9.getClass();
        if (!p9.isBaiRongTask()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                ul.b();
                g2.j0(p9);
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v8_3 = ((com.yunke.aioutbound.view.task.SearchListViewModel) p8.viewModel());
                if (v8_3 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_3), 0, 0, new t14(v8_3, p9, 0), 3, 0);
                }
                return kotlin.Unit.INSTANCE;
            }
        } else {
            kotlin.Unit v8_6 = ((com.yunke.aioutbound.view.task.SearchListViewModel) p8.viewModel());
            if (v8_6 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_6), 0, 0, new s14(v8_6, p9, 0), 3, 0);
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.SearchListActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.onItemClick$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.module_api.bean.TaskDetailBean p0)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setLiveDataListener$lambda$4(p0);
    }

    private final void resetSelect()
    {
        this.isSelectAll = 0;
        android.widget.CheckBox v1_1 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v1_1 != null) {
            android.widget.CheckBox v1_2 = v1_1.cbSelect;
            if (v1_2 != null) {
                v1_2.setChecked(0);
            }
        }
        this.setCount(0);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.task.SearchListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void setCount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvCount;
            if (v0_2 != null) {
                android.content.Context v2 = this.getContext();
                android.text.SpannableString v5_1 = this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(p6)}));
                v5_1.getClass();
                v0_2.setText(com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextStyle(v2, v5_1, String.valueOf(p6)));
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        p0.createNewTask();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.task.SearchListActivity p3)
    {
        p3.isSelectAll = (p3.isSelectAll ^ 1);
        java.util.Iterator v0_11 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p3.viewBinding());
        if (v0_11 != null) {
            java.util.Iterator v0_12 = v0_11.cbSelect;
            if (v0_12 != null) {
                v0_12.setChecked(p3.isSelectAll);
            }
        }
        java.util.Iterator v0_3;
        if (!p3.isSelectAll) {
            v0_3 = 0;
        } else {
            v0_3 = p3.getMAdapter().getList().size();
        }
        kotlin.Unit v3_1 = p3.setCount(v0_3);
        java.util.Iterator v0_9 = ((Iterable) v3_1.getMAdapter().getList()).iterator();
        while (v0_9.hasNext()) {
            ((com.yunke.module_api.bean.TaskDetailBean) v0_9.next()).setCheck(v3_1.isSelectAll);
        }
        v3_1.getMAdapter().notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.SearchListActivity p4, java.util.List p5)
    {
        if ((p5 == null) || ((((java.util.Collection) p5).isEmpty() ^ 1) != 1)) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p4.viewBinding());
            if (v5_2 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v5_3 = v5_2.bottomLayout;
                if (v5_3 != null) {
                    v5_3.setVisibility(8);
                }
            }
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_5 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p4.viewBinding());
            if (v5_5 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v5_6 = v5_5.tvNull;
                if (v5_6 != null) {
                    v5_6.setVisibility(0);
                }
            }
            p4.getMAdapter().clearAllData();
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_8 = p4.getRefreshLayout();
            if (v5_8 != null) {
                v5_8.setEnableLoadMore(0);
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v2_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p4.viewBinding());
            if (v2_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_3 = v2_2.bottomLayout;
                if (v2_3 != null) {
                    v2_3.setVisibility(0);
                }
            }
            android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p4.viewBinding());
            if (v1_2 != null) {
                android.widget.TextView v1_3 = v1_2.tvNull;
                if (v1_3 != null) {
                    v1_3.setVisibility(8);
                }
            }
            p4.getMAdapter().setList(p5);
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_9 = p4.getRefreshLayout();
            if (v5_9 != null) {
                v5_9.setEnableLoadMore(1);
            }
        }
        p4.resetSelect();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.SearchListActivity p2, java.util.List p3)
    {
        if ((p3 != null) && ((((java.util.Collection) p3).isEmpty() ^ 1) == 1)) {
            p2.isSelectAll = 0;
            android.widget.CheckBox v1_1 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) p2.viewBinding());
            if (v1_1 != null) {
                android.widget.CheckBox v1_2 = v1_1.cbSelect;
                if (v1_2 != null) {
                    v1_2.setChecked(0);
                }
            }
            p2.getMAdapter().addData(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.task.SearchListActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        p1.getClass();
        p0.jumpToPContactsDetailsActivity(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.task.SearchListActivity p0, com.yunke.module_db.bean.CallRecordDbBean p1)
    {
        p0.jumpToCallRecordActivity(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.module_api.bean.TaskDetailBean p1)
    {
        Class vtmp1 = p1.getClass();
        g2.j0(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.task.SearchListActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.task.SearchListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.task.SearchListActivity p0)
    {
        return com.yunke.aioutbound.view.task.SearchListActivity.setListener$lambda$1(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.task.AITaskDetailAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        int v0_2 = this.getToolBarView();
        if (v0_2 != 0) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.search);
            v1_3.getClass();
            v0_2.setTitleText(v1_3);
        }
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setMenuLayoutVisibility(8);
        }
        int v0_1 = this.getRefreshLayout();
        if (v0_1 != 0) {
            v0_1.setEnableRefresh(0);
        }
        int v0_4 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v2_1 = this.getRecyclerView();
        if (v2_1 != null) {
            ee.x(v0_4, 0, v0_4, 0, v2_1);
        }
        com.yunke.aioutbound.view.task.AITaskDetailAdapter v3_1 = this.getMAdapter();
        v3_1.getClass();
        com.yunke.aioutbound.view.task.AITaskDetailAdapter v3_2 = ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v3_1);
        v3_2.b = 1;
        v3_2.notifyDataSetChanged();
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

    public void onDestroy()
    {
        Runnable v0 = this.searchRunnable;
        if (v0 != null) {
            this.searchHandler.removeCallbacks(v0);
        }
        super.onDestroy();
        return;
    }

    public void onItemClick(android.view.View p9, int p10, com.yunke.module_api.bean.TaskDetailBean p11)
    {
        p9.getClass();
        p11.getClass();
        android.widget.CheckBox v9_22 = p9.getId();
        kotlinx.coroutines.CoroutineScope v1_2 = 0;
        if (v9_22 != jo3.ibCall) {
            int v2_1 = "";
            if (v9_22 != jo3.ibAddWx) {
                if (v9_22 != jo3.ibWhatsApp) {
                    if (v9_22 != jo3.ibCopyPhone) {
                        if (v9_22 != jo3.cbSelect) {
                            if (v9_22 == jo3.rootView) {
                                com.yunke.aioutbound.view.task.SearchListViewModel v8_4 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
                                if (v8_4 != null) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new u14(v8_4, p11, 0), 2, 0);
                                }
                            }
                        } else {
                            android.widget.CheckBox v9_25 = ((com.yunke.module_api.bean.TaskDetailBean) this.getMAdapter().getItem(p10));
                            if (v9_25 != null) {
                                v9_25.setCheck((p11.isCheck() ^ 1));
                            }
                            int v10_17;
                            this.getMAdapter().notifyItemChanged(p10);
                            android.widget.CheckBox v9_29 = ((Iterable) this.getMAdapter().getList());
                            if ((!(v9_29 instanceof java.util.Collection)) || (!((java.util.Collection) v9_29).isEmpty())) {
                                android.widget.CheckBox v9_30 = v9_29.iterator();
                                v10_17 = 0;
                                while (v9_30.hasNext()) {
                                    if (((com.yunke.module_api.bean.TaskDetailBean) v9_30.next()).isCheck()) {
                                        v10_17++;
                                        if (v10_17 < 0) {
                                            kotlin.collections.CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                            } else {
                                v10_17 = 0;
                            }
                            if (v10_17 == this.getMAdapter().getList().size()) {
                                v1_2 = 1;
                            }
                            this.isSelectAll = v1_2;
                            android.widget.CheckBox v9_35 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
                            if (v9_35 != null) {
                                android.widget.CheckBox v9_36 = v9_35.cbSelect;
                                if (v9_36 != null) {
                                    v9_36.setChecked(this.isSelectAll);
                                }
                            }
                            this.setCount(v10_17);
                            return;
                        }
                    } else {
                        android.widget.CheckBox v9_37 = p11.getCellphone();
                        if (v9_37 != null) {
                            v2_1 = v9_37;
                        }
                        if (v2_1.length() > 0) {
                            android.widget.CheckBox v9_2 = this.getSystemService("clipboard");
                            v9_2.getClass();
                            ((android.content.ClipboardManager) v9_2).setPrimaryClip(android.content.ClipData.newPlainText("phone", v2_1));
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.phone_copied), 0, 4, 0);
                            return;
                        }
                    }
                } else {
                    android.widget.CheckBox v9_5 = p11.getCellphone();
                    if (v9_5 == null) {
                        v9_5 = "";
                    }
                    android.widget.CheckBox v9_6 = kotlin.text.StringsKt.P(v9_5, " ", "");
                    if (v9_6.length() > 0) {
                        r05.a(this.getContext(), v9_6);
                        return;
                    }
                }
            } else {
                android.widget.CheckBox v9_9;
                android.widget.CheckBox v9_7 = p11.getCustomerName();
                if ((v9_7 == null) || (v9_7.length() <= 0)) {
                    v9_9 = p11.getCellphone();
                } else {
                    v9_9 = p11.getCustomerName();
                }
                int v10_5 = p11.getCellphone();
                if (v10_5 == 0) {
                    v10_5 = "";
                }
                com.yunke.aioutbound.view.task.SearchListViewModel v8_2 = this.getContext();
                if (v9_9 != null) {
                    v2_1 = v9_9;
                }
                v8_2.getClass();
                android.widget.CheckBox v9_12 = tm2.o(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
                if (v9_12 != null) {
                    p35.a(v8_2, v2_1, v10_5, v9_12);
                    return;
                }
            }
            return;
        } else {
            android.widget.CheckBox v9_13 = g2.b;
            if (v9_13.isEmpty()) {
                if ((!this.isBaiRongTask(p11)) || (this.taskStatus <= com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey())) {
                    q40.y(this, p11, new o14(this, 0));
                    return;
                } else {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, com.yunke.lib_call.CallApp.INSTANCE.getContext(), this.getString(com.yunke.lib_common.R$string.task_not_allow_dialing), 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, com.yunke.lib_call.CallApp.INSTANCE.getContext(), this.getString(com.yunke.lib_common.R$string.task_outbound_running), 0, 4, 0);
                com.yunke.aioutbound.view.task.SearchListViewModel v8_5 = this.getTAG();
                v8_5.getClass();
                ax3.z(v9_13.size(), "正在执行外呼任务 size=", v8_5);
                return;
            }
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.TaskDetailBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_2 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.listener.ViewClick v0_3 = v0_2.etSearch;
            if (v0_3 != null) {
                v0_3.addTextChangedListener(new a9(this, 17));
            }
        }
        p14 v1_2;
        com.yunke.lib_common.listener.ViewClick v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        p14 v1_1 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        android.widget.CheckBox v2_0 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.btCancel;
        }
        v0_0.setOnClickListener(v1_2, new p14(this, 0));
        p14 v1_4 = ((com.yunke.aioutbound.databinding.ActivitySearchListBinding) this.viewBinding());
        if (v1_4 != null) {
            v2_0 = v1_4.cbSelect;
        }
        v0_0.setOnClickListener(v2_0, new p14(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_7.c;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(2, new o14(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.d;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(2, new o14(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.e;
            if (v0_6 != null) {
                v0_6.observe(this, new k04(2, new o14(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.f;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(2, new o14(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.task.SearchListViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.g;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(2, new m63(11)));
            }
        }
        return;
    }
}
