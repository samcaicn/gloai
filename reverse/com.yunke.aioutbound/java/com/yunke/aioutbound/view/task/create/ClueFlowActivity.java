package com.yunke.aioutbound.view.task.create;
public final class ClueFlowActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public boolean type;

    public ClueFlowActivity()
    {
        return;
    }

    public static final synthetic void access$addSelect(com.yunke.aioutbound.view.task.create.ClueFlowActivity p0, java.util.ArrayList p1, java.util.List p2)
    {
        p0.addSelect(p1, p2);
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.task.create.ClueFlowActivity p0)
    {
        return p0.getMAdapter();
    }

    private final void addSelect(java.util.ArrayList p5, java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p6)));
        java.util.Iterator v6_2 = ((Iterable) p6).iterator();
        while (v6_2.hasNext()) {
            java.util.List v1_1 = ((com.yunke.module_api.bean.PersonnelBean) v6_2.next());
            if (!v1_1.isDept()) {
                if (v1_1.isSelect()) {
                    p5.add(v1_1);
                }
            } else {
                int v2_2 = v1_1.getMList();
                if ((v2_2 != 0) && ((((java.util.Collection) v2_2).isEmpty() ^ 1) == 1)) {
                    java.util.List v1_3 = v1_1.getMList();
                    v1_3.getClass();
                    this.addSelect(p5, v1_3);
                }
            }
            v0_1.add(kotlin.Unit.INSTANCE);
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.create.ClueFlowActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.ClueFlowActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.create.ClueFlowActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setSelectStatus(java.util.List p5, com.yunke.module_api.bean.PersonnelBean p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p5)));
        java.util.Iterator v5_2 = ((Iterable) p5).iterator();
        while (v5_2.hasNext()) {
            java.util.List v1_1 = ((com.yunke.module_api.bean.PersonnelBean) v5_2.next());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getId(), p6.getId())) {
                int v2_2 = v1_1.getMList();
                if ((v2_2 != 0) && ((((java.util.Collection) v2_2).isEmpty() ^ 1) == 1)) {
                    java.util.List v1_3 = v1_1.getMList();
                    v1_3.getClass();
                    this.setSelectStatus(v1_3, p6);
                }
            } else {
                v1_1.setSelect((v1_1.isSelect() ^ 1));
            }
            v0_1.add(kotlin.Unit.INSTANCE);
        }
        return;
    }

    private final void setUnfoldStatus(java.util.List p5, com.yunke.module_api.bean.PersonnelBean p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p5)));
        java.util.Iterator v5_2 = ((Iterable) p5).iterator();
        while (v5_2.hasNext()) {
            java.util.List v1_1 = ((com.yunke.module_api.bean.PersonnelBean) v5_2.next());
            if (v1_1.isDept()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getId(), p6.getId())) {
                    int v2_3 = v1_1.getMList();
                    if ((v2_3 != 0) && ((((java.util.Collection) v2_3).isEmpty() ^ 1) == 1)) {
                        java.util.List v1_3 = v1_1.getMList();
                        v1_3.getClass();
                        this.setUnfoldStatus(v1_3, p6);
                    }
                } else {
                    v1_1.setUnfold(0);
                }
            }
            v0_1.add(kotlin.Unit.INSTANCE);
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.task.create.ClueFlowAdapter(this, this.type);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityClueFlowBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.task.create.ClueFlowViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.organizational_structure);
            v1_3.getClass();
            v0_2.setTitleText(v1_3);
        }
        if (!this.type) {
            com.yunke.aioutbound.view.task.create.ClueFlowViewModel v0_0 = this.getToolBarView();
            if (v0_0 != null) {
                v0_0.setMenuLayoutVisibility(8);
            }
        } else {
            int v1_1 = this.getToolBarView();
            if (v1_1 != 0) {
                String v2 = this.getString(com.yunke.lib_common.R$string.save);
                v2.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v1_1, v2, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
            }
        }
        com.yunke.aioutbound.view.task.create.ClueFlowViewModel v0_5 = ((com.yunke.aioutbound.view.task.create.ClueFlowViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this);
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

    public void onItemClick(android.view.View p11, int p12, com.yunke.module_api.bean.PersonnelBean p13)
    {
        p11.getClass();
        p13.getClass();
        if (!p13.isDept()) {
            if (!this.type) {
                com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_clue_flow_user").postLiveData(p13);
                this.onBackPressed();
                return;
            } else {
                this.setSelectStatus(this.getMAdapter().getList(), p13);
                this.getMAdapter().notifyDataSetChanged();
                return;
            }
        } else {
            java.util.List v11_4 = p13.getMList();
            if ((v11_4 == null) || (((((java.util.Collection) v11_4).isEmpty() ^ 1) != 1) || (!p13.isUnfold()))) {
                com.yunke.aioutbound.view.task.create.ClueFlowViewModel v0_1 = ((com.yunke.aioutbound.view.task.create.ClueFlowViewModel) this.viewModel());
                if (v0_1 != null) {
                    com.yunke.module_base.view.adapter.BaseAdapter v10_3 = p13.getId();
                    v10_3.getClass();
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new oh0(v10_3, 0), new u(7, v0_1, v10_3), 0, 1, 0, 0, 0, 116, 0);
                }
                return;
            } else {
                this.setUnfoldStatus(this.getMAdapter().getList(), p13);
                this.getMAdapter().notifyDataSetChanged();
                return;
            }
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.PersonnelBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setMenuListener(new mh0(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.ClueFlowViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(1, new j0(this, 21)));
            }
        }
        return;
    }
}
