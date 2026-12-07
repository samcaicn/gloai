package com.yunke.aioutbound.view.main.customer;
public final class CustomerListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean isEdit;
    private boolean isSelectAll;
    public long seaId;
    public String title;

    public CustomerListActivity()
    {
        this.title = "";
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic void access$setEditStatus(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        p0.setEditStatus();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityCustomerListBinding access$viewBinding(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.CustomerListViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.CustomerListActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.CustomerListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.CustomerListActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.CustomerListActivity.setListener$lambda$0(p0);
    }

    private final void setCount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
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

    private final void setEditStatus()
    {
        this.isEdit = (this.isEdit ^ 1);
        com.yunke.lib_common.animation.AnimationUtil v0_6 = this.getMAdapter();
        v0_6.getClass();
        com.yunke.lib_common.animation.AnimationUtil v0_12 = ((com.yunke.aioutbound.view.main.customer.CustomerListAdapter) v0_6);
        v0_12.b = this.isEdit;
        v0_12.notifyDataSetChanged();
        androidx.constraintlayout.widget.ConstraintLayout v1_0 = 0;
        if (!this.isEdit) {
            kw0 v4_0 = this.getToolBarView();
            if (v4_0 != null) {
                String v5_0 = this.getString(com.yunke.lib_common.R$string.select);
                v5_0.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v4_0, v5_0, 0, 0, 6, 0);
            }
            com.yunke.lib_common.animation.AnimationUtil v0_5 = new com.yunke.lib_common.animation.AnimationUtil();
            int v2_0 = this.getContext();
            int v3_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
            if (v3_1 != 0) {
                v1_0 = v3_1.bottomLayout;
            }
            v0_5.startAnimation(v2_0, v1_0, com.yunke.module_base.R$anim.view_out_from_down, new kw0(this));
            return;
        } else {
            int v2_1 = this.getToolBarView();
            if (v2_1 != 0) {
                int v3_3 = this.getString(com.yunke.lib_common.R$string.cancel);
                v3_3.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, v3_3, 0, 0, 6, 0);
            }
            com.yunke.lib_common.animation.AnimationUtil v0_9 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
            if (v0_9 != null) {
                com.yunke.lib_common.animation.AnimationUtil v0_10 = v0_9.bottomLayout;
                if (v0_10 != null) {
                    v0_10.setVisibility(0);
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v10_3;
            com.yunke.lib_common.animation.AnimationUtil v0_13 = new com.yunke.lib_common.animation.AnimationUtil();
            int v2_3 = this.getContext();
            androidx.constraintlayout.widget.ConstraintLayout v10_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
            if (v10_2 == null) {
                v10_3 = 0;
            } else {
                v10_3 = v10_2.bottomLayout;
            }
            v0_13.startAnimation(v2_3, v10_3, com.yunke.module_base.R$anim.view_in_from_down, 0);
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.customer.CustomerListActivity p3)
    {
        p3.isSelectAll = (p3.isSelectAll ^ 1);
        java.util.Iterator v0_11 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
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
            ((com.yunke.module_api.bean.CustomerListBean) v0_9.next()).setCheck(v3_1.isSelectAll);
        }
        v3_1.getMAdapter().notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.customer.CustomerListActivity p5)
    {
        String v0_6 = ((Iterable) p5.getMAdapter().getList());
        android.os.Bundle v1_3 = new java.util.ArrayList();
        String v0_7 = v0_6.iterator();
        while (v0_7.hasNext()) {
            String v2_4 = v0_7.next();
            if (((com.yunke.module_api.bean.CustomerListBean) v2_4).isCheck()) {
                v1_3.add(v2_4);
            }
        }
        if (!v1_3.isEmpty()) {
            String v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_3));
            String v2_2 = v1_3.size();
            int v3_0 = 0;
            while (v3_0 < v2_2) {
                String v4_0 = v1_3.get(v3_0);
                v3_0++;
                v0_3.add(((com.yunke.module_api.bean.CustomerListBean) v4_0).getId());
            }
            android.content.Context v5_1 = p5.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putStringArrayList("customerIds", v0_3);
            ee.z(v5_1, "/App/CreateTaskActivity", v1_1, v5_1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.CustomerListActivity p3, java.util.List p4)
    {
        if (p4 != null) {
            int v1_0;
            int v0_1 = p3.getMAdapter();
            int v1_9 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) p3.viewModel());
            if (v1_9 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = Boolean.valueOf(v1_9.isRefresh());
            }
            v0_1.setList(v1_0, p4);
            p3.isSelectAll = 0;
            int v1_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
            if (v1_2 != 0) {
                int v1_3 = v1_2.cbSelect;
                if (v1_3 != 0) {
                    v1_3.setChecked(p3.isSelectAll);
                }
            }
            int v1_5 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) p3.viewModel());
            if ((v1_5 != 0) && (v1_5.isRefresh() == 1)) {
                if ((((java.util.Collection) p4).isEmpty() ^ 1) != 1) {
                    android.widget.TextView v4_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
                    if (v4_5 != null) {
                        android.widget.TextView v4_6 = v4_5.tvNull;
                        if (v4_6 != null) {
                            v4_6.setVisibility(0);
                        }
                    }
                    androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
                    if (v3_2 != null) {
                        androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.recyclerView;
                        if (v3_3 != null) {
                            v3_3.setVisibility(8);
                        }
                    }
                } else {
                    android.widget.TextView v4_8 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
                    if (v4_8 != null) {
                        android.widget.TextView v4_9 = v4_8.tvNull;
                        if (v4_9 != null) {
                            v4_9.setVisibility(8);
                        }
                    }
                    androidx.recyclerview.widget.RecyclerView v3_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) p3.viewBinding());
                    if (v3_5 != null) {
                        androidx.recyclerview.widget.RecyclerView v3_6 = v3_5.recyclerView;
                        if (v3_6 != null) {
                            v3_6.setVisibility(0);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.customer.CustomerListAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        int v0_1 = this.getToolBarView();
        if (v0_1 != 0) {
            v0_1.setTitleText(this.title);
        }
        String v2_1 = this.getToolBarView();
        if (v2_1 != null) {
            long v3_0 = this.getString(com.yunke.lib_common.R$string.select);
            v3_0.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, v3_0, 0, 0, 6, 0);
        }
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.new_customers_added_in_seven_days))) || (kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.reservation_customer)))) {
            int v0_6 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
            if (v0_6 != 0) {
                int v0_7 = v0_6.searchView;
                if (v0_7 != 0) {
                    int v0_8 = v0_7.rootView;
                    if (v0_8 != 0) {
                        v0_8.setVisibility(8);
                    }
                }
            }
        }
        int v0_9 = this.getMAdapter();
        v0_9.getClass();
        int v0_10 = ((com.yunke.aioutbound.view.main.customer.CustomerListAdapter) v0_9);
        int v1_6 = this.title;
        v1_6.getClass();
        v0_10.c = v1_6;
        int v0_12 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) this.viewModel());
        if (v0_12 != 0) {
            int v1_7 = this.getContext();
            String v2_0 = this.title;
            long v3_1 = this.seaId;
            v1_7.getClass();
            v2_0.getClass();
            v0_12.setContext(v1_7);
            v0_12.b = v2_0;
            v0_12.c = v3_1;
        }
        int v0_14 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) this.viewModel());
        if (v0_14 != 0) {
            v0_14.d = "";
            v0_14.setPageNum(1);
            v0_14.c();
        }
        this.setCount(0);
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

    public void onItemClick(android.view.View p7, int p8, com.yunke.module_api.bean.CustomerListBean p9)
    {
        p7.getClass();
        p9.getClass();
        boolean v7_3 = p7.getId();
        if (v7_3 != jo3.ibCall) {
            if (v7_3 != jo3.rootView) {
                if (v7_3 == jo3.cbSelect) {
                    android.widget.CheckBox v6_4 = ((com.yunke.module_api.bean.CustomerListBean) this.getMAdapter().getItem(p8));
                    boolean v7_2 = 1;
                    if (v6_4 != null) {
                        v6_4.setCheck((p9.isCheck() ^ 1));
                    }
                    int v8_6;
                    this.getMAdapter().notifyItemChanged(p8);
                    android.widget.CheckBox v6_8 = ((Iterable) this.getMAdapter().getList());
                    if ((!(v6_8 instanceof java.util.Collection)) || (!((java.util.Collection) v6_8).isEmpty())) {
                        android.widget.CheckBox v6_9 = v6_8.iterator();
                        v8_6 = 0;
                        while (v6_9.hasNext()) {
                            if (((com.yunke.module_api.bean.CustomerListBean) v6_9.next()).isCheck()) {
                                v8_6++;
                                if (v8_6 < 0) {
                                    kotlin.collections.CollectionsKt.throwCountOverflow();
                                }
                            }
                            return;
                        }
                    } else {
                        v8_6 = 0;
                    }
                    if (v8_6 != this.getMAdapter().getList().size()) {
                        v7_2 = 0;
                    }
                    this.isSelectAll = v7_2;
                    android.widget.CheckBox v6_14 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
                    if (v6_14 != null) {
                        android.widget.CheckBox v6_15 = v6_14.cbSelect;
                        if (v6_15 != null) {
                            v6_15.setChecked(this.isSelectAll);
                        }
                    }
                    this.setCount(v8_6);
                }
            } else {
                android.widget.CheckBox v6_17 = p9.getCellPhone();
                if ((v6_17 != null) && (v6_17.length() > 0)) {
                    a75.n(this.getContext(), p9.getCellPhone());
                    return;
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallTaskQueue", "addTask  666666 ");
            boolean v7_8 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) this.viewModel());
            if (v7_8) {
                boolean v1_4 = p9.getCellPhone();
                if (v1_4) {
                    String v2 = p9.getCustomerName();
                    if (!kotlin.text.StringsKt.isBlank(v1_4)) {
                        q40.x(this, v1_4, v2, 0, new qh(v7_8, 7), 24);
                        return;
                    } else {
                        v7_8.getToastLd().postValue("号码为空，无法拨号");
                        return;
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.CustomerListBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        android.widget.EditText v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 9));
        }
        a9 v1_2;
        android.widget.EditText v0_5 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        a9 v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.cbSelect;
        }
        v0_5.setOnTouchListener(v1_2, new jw0(this, 0));
        a9 v1_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
        if (v1_4 != null) {
            v2_0 = v1_4.btAddTask;
        }
        v0_5.setOnTouchListener(v2_0, new jw0(this, 1));
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerListBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.searchView;
            if (v0_3 != null) {
                android.widget.EditText v0_4 = v0_3.etSearch;
                if (v0_4 != null) {
                    v0_4.addTextChangedListener(new a9(this, 7));
                }
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.CustomerListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(7, new bv0(this, 3)));
            }
        }
        return;
    }
}
