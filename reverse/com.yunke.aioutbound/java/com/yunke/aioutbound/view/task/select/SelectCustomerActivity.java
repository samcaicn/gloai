package com.yunke.aioutbound.view.task.select;
public final class SelectCustomerActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean isEdit;
    private boolean isSelectAll;
    private final int maxSize;
    public String title;

    public SelectCustomerActivity()
    {
        this.title = "";
        this.maxSize = 30;
        return;
    }

    public static final synthetic int access$getMaxSize$p(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0)
    {
        return p0.maxSize;
    }

    public static final synthetic void access$setEditStatus(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0)
    {
        p0.setEditStatus();
        return;
    }

    public static final synthetic void access$toBack(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0, java.util.List p1)
    {
        p0.toBack(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding access$viewBinding(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) p0.viewBinding());
    }

    private final void import(java.util.List p8)
    {
        Class vtmp2 = this.getContext().getClass();
        com.yunke.aioutbound.dialog.ImportTipDialog v0_4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_any_bind", 0);
        String v1_0 = tm2.d0();
        int v2_0 = this.getTAG();
        v2_0.getClass();
        StringBuilder v3_0 = p8.size();
        String v4_1 = s12.o("是否开启双向外呼： isGZT=", v0_4, "  isOpen=", v1_0, "     list=");
        v4_1.append(v3_0);
        com.yunke.lib_common.util.LogUtil.w(v2_0, v4_1.toString());
        if ((p8.size() > this.maxSize) && ((v0_4 == null) || (v1_0 == null))) {
            com.yunke.aioutbound.dialog.ImportTipDialog v0_2 = new com.yunke.aioutbound.dialog.ImportTipDialog(this);
            v0_2.setWindow();
            String v1_1 = p8.size();
            int v2_3 = ((com.yunke.aioutbound.databinding.DialogImportTipBinding) v0_2.getMViewBinding());
            if (v2_3 != 0) {
                int v2_4 = v2_3.rb2;
                if (v2_4 != 0) {
                    StringBuilder v3_4 = new StringBuilder("我就要打");
                    v3_4.append(v1_1);
                    v3_4.append("个，不怕运营商限制");
                    v2_4.setText(v3_4.toString());
                }
            }
            v0_2.a = new fj2(14, this, p8);
            return;
        } else {
            this.toBack(p8);
            return;
        }
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0)
    {
        return com.yunke.aioutbound.view.task.select.SelectCustomerActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0)
    {
        return com.yunke.aioutbound.view.task.select.SelectCustomerActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.select.SelectCustomerActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void setCount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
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
        com.yunke.lib_common.animation.AnimationUtil v0_12 = ((com.yunke.aioutbound.view.task.select.SelectCustomerAdapter) v0_6);
        v0_12.b = this.isEdit;
        v0_12.notifyDataSetChanged();
        androidx.constraintlayout.widget.ConstraintLayout v1_0 = 0;
        if (!this.isEdit) {
            z14 v4_0 = this.getToolBarView();
            if (v4_0 != null) {
                String v5_0 = this.getString(com.yunke.lib_common.R$string.select);
                v5_0.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v4_0, v5_0, 0, 0, 6, 0);
            }
            com.yunke.lib_common.animation.AnimationUtil v0_5 = new com.yunke.lib_common.animation.AnimationUtil();
            int v2_0 = this.getContext();
            int v3_1 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
            if (v3_1 != 0) {
                v1_0 = v3_1.bottomLayout;
            }
            v0_5.startAnimation(v2_0, v1_0, com.yunke.module_base.R$anim.view_out_from_down, new z14(this));
            return;
        } else {
            int v2_1 = this.getToolBarView();
            if (v2_1 != 0) {
                int v3_3 = this.getString(com.yunke.lib_common.R$string.cancel);
                v3_3.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, v3_3, 0, 0, 6, 0);
            }
            com.yunke.lib_common.animation.AnimationUtil v0_9 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
            if (v0_9 != null) {
                com.yunke.lib_common.animation.AnimationUtil v0_10 = v0_9.bottomLayout;
                if (v0_10 != null) {
                    v0_10.setVisibility(0);
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v10_3;
            com.yunke.lib_common.animation.AnimationUtil v0_13 = new com.yunke.lib_common.animation.AnimationUtil();
            int v2_3 = this.getContext();
            androidx.constraintlayout.widget.ConstraintLayout v10_2 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
            if (v10_2 == null) {
                v10_3 = 0;
            } else {
                v10_3 = v10_2.bottomLayout;
            }
            v0_13.startAnimation(v2_3, v10_3, com.yunke.module_base.R$anim.view_in_from_down, 0);
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p3)
    {
        p3.isSelectAll = (p3.isSelectAll ^ 1);
        java.util.Iterator v0_11 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) p3.viewBinding());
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
            ((com.yunke.module_api.bean.CustomersBean) v0_9.next()).setCheck(v3_1.isSelectAll);
        }
        v3_1.getMAdapter().notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p4)
    {
        androidx.lifecycle.MutableLiveData v0_6 = ((Iterable) p4.getMAdapter().getList());
        int v1_2 = new java.util.ArrayList();
        androidx.lifecycle.MutableLiveData v0_7 = v0_6.iterator();
        while (v0_7.hasNext()) {
            Object v2_1 = v0_7.next();
            if (((com.yunke.module_api.bean.CustomersBean) v2_1).isCheck()) {
                v1_2.add(v2_1);
            }
        }
        if (!v1_2.isEmpty()) {
            p4.toBack(v1_2);
            return kotlin.Unit.INSTANCE;
        } else {
            androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.task.select.SelectCustomerViewModel) p4.viewModel());
            if (v0_3 != null) {
                androidx.lifecycle.MutableLiveData v0_4 = v0_3.getToastLd();
                if (v0_4 != null) {
                    v0_4.postValue(p4.getString(com.yunke.lib_common.R$string.please_select_customer));
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.select.SelectCustomerActivity p2, java.util.List p3)
    {
        if (p3) {
            int v1_0;
            int v0_0 = p2.getMAdapter();
            int v1_2 = ((com.yunke.aioutbound.view.task.select.SelectCustomerViewModel) p2.viewModel());
            if (v1_2 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = Boolean.valueOf(v1_2.isRefresh());
            }
            v0_0.setList(v1_0, p3);
            p2.isSelectAll = 0;
            boolean v3_3 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) p2.viewBinding());
            if (v3_3) {
                boolean v3_4 = v3_3.cbSelect;
                if (v3_4) {
                    v3_4.setChecked(p2.isSelectAll);
                }
            }
            boolean v3_6 = ((com.yunke.aioutbound.view.task.select.SelectCustomerViewModel) p2.viewModel());
            if ((v3_6) && (v3_6.isRefresh() == 1)) {
                p2.setEditStatus();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void toBack(java.util.List p3)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_costomer_list").postLiveData(p3);
        this.onBackPressed();
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.task.select.SelectCustomerAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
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
        String v2_2 = this.getToolBarView();
        if (v2_2 != null) {
            String v3 = this.getString(com.yunke.lib_common.R$string.select);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_2, v3, 0, 0, 6, 0);
        }
        int v0_2 = ((com.yunke.aioutbound.view.task.select.SelectCustomerViewModel) this.viewModel());
        if (v0_2 != 0) {
            boolean v1_0 = this.title;
            v1_0.getClass();
            v0_2.b = v1_0;
        }
        int v0_4 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
        if (v0_4 != 0) {
            int v0_5 = v0_4.refreshLayout;
            if (v0_5 != 0) {
                v0_5.autoRefresh();
            }
        }
        this.setCount(0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.select_customer))) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v8_2 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
            if (v8_2 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v8_3 = v8_2.refreshLayout;
                if (v8_3 != null) {
                    v8_3.setEnableLoadMore(0);
                }
            }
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

    public void onItemClick(android.view.View p3, int p4, com.yunke.module_api.bean.CustomersBean p5)
    {
        p3.getClass();
        p5.getClass();
        android.widget.CheckBox v3_14 = ((com.yunke.module_api.bean.CustomersBean) this.getMAdapter().getItem(p4));
        int v0 = 1;
        if (v3_14 != null) {
            v3_14.setCheck((p5.isCheck() ^ 1));
        }
        int v4_5;
        this.getMAdapter().notifyItemChanged(p4);
        android.widget.CheckBox v3_4 = ((Iterable) this.getMAdapter().getList());
        if ((!(v3_4 instanceof java.util.Collection)) || (!((java.util.Collection) v3_4).isEmpty())) {
            android.widget.CheckBox v3_6 = v3_4.iterator();
            v4_5 = 0;
            while (v3_6.hasNext()) {
                if (((com.yunke.module_api.bean.CustomersBean) v3_6.next()).isCheck()) {
                    v4_5++;
                    if (v4_5 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v4_5 = 0;
        }
        if (v4_5 != this.getMAdapter().getList().size()) {
            v0 = 0;
        }
        this.isSelectAll = v0;
        android.widget.CheckBox v3_12 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
        if (v3_12 != null) {
            android.widget.CheckBox v3_13 = v3_12.cbSelect;
            if (v3_13 != null) {
                v3_13.setChecked(this.isSelectAll);
            }
        }
        this.setCount(v4_5);
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.CustomersBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 22));
        }
        y14 v1_2;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        y14 v1_1 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
        android.widget.Button v2_0 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.cbSelect;
        }
        v0_1.setOnTouchListener(v1_2, new y14(this, 0));
        y14 v1_4 = ((com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding) this.viewBinding());
        if (v1_4 != null) {
            v2_0 = v1_4.btImport;
        }
        v0_1.setOnTouchListener(v2_0, new y14(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.select.SelectCustomerViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(17, new eb3(this, 10)));
            }
        }
        return;
    }
}
