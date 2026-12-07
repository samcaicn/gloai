package com.yunke.aioutbound.view.main.model;
public final class SelectScriptListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int mCallType;

    public SelectScriptListActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0)
    {
        return p0.getContext();
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void onCreateScript()
    {
        android.content.Context v0 = this.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("type", this.mCallType);
        ee.z(v0, "/App/NewAiScriptActivity", v1_1, v0);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, com.yunke.module_api.bean.ScriptListApiBean p1)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0)
    {
        p0.onCreateScript();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().addData(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, com.yunke.module_api.bean.ScriptListApiBean p1)
    {
        p1.getClass();
        p0.updateStatus(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, Boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, boolean p1)
    {
        Boolean v1_2 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) p0.viewModel());
        if (v1_2 != null) {
            v1_2.loadData(p0.getContext());
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_model_list").postLiveData(Boolean.TRUE);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.model.SelectScriptListActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.SelectScriptListActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    private final void updateStatus(com.yunke.module_api.bean.ScriptListApiBean p13)
    {
        java.util.Iterator v0_3 = ((Iterable) this.getMAdapter().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        int v3 = 0;
        int v4 = 0;
        int v5_0 = 0;
        while (v0_1.hasNext()) {
            long v6_1 = v0_1.next();
            int v7 = (v5_0 + 1);
            if (v5_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            long v6_2 = ((com.yunke.module_api.bean.ScriptListApiBean) v6_1);
            if ((v6_2.isSelect()) && (v6_2.getId() != p13.getId())) {
                v6_2.setSelect(0);
                v3 = v5_0;
            }
            if (v6_2.getId() == p13.getId()) {
                v4 = v5_0;
            }
            v1_1.add(kotlin.Unit.INSTANCE);
            v5_0 = v7;
        }
        this.getMAdapter().notifyItemChanged(v3);
        this.getMAdapter().notifyItemChanged(v4);
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.model.SelectScriptListAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_3;
        super.initData();
        if (this.mCallType != com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()) {
            com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_16 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
            if (v0_16 != null) {
                com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_1 = v0_16.btCreateScript;
                if (v0_1 != null) {
                    v0_1.setText(this.getString(com.yunke.lib_common.R$string.create_ai_in_script));
                }
            }
            v0_3 = this.getString(com.yunke.lib_common.R$string.select_script_title_in);
        } else {
            com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_5 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
            if (v0_5 != null) {
                com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_6 = v0_5.btCreateScript;
                if (v0_6 != null) {
                    v0_6.setText(this.getString(com.yunke.lib_common.R$string.create_ai_out_script));
                }
            }
            v0_3 = this.getString(com.yunke.lib_common.R$string.select_script_title_out);
        }
        v0_3.getClass();
        android.content.Context v1_6 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        boolean v2_1 = this.getRecyclerView();
        android.content.Context v3 = 0;
        if (v2_1) {
            ee.x(v1_6, 0, v1_6, 0, v2_1);
        }
        android.content.Context v1_8 = this.getToolBarView();
        if (v1_8 != null) {
            v1_8.setTitleText(v0_3);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v4 = this.getToolBarView();
        if (v4 != null) {
            String v5 = this.getString(com.yunke.lib_common.R$string.managing_personal_script);
            v5.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v4, v5, 0, 0, 6, 0);
        }
        com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_10 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
        if (v0_10 != null) {
            com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_11 = v0_10.tvTitle;
            if (v0_11 != null) {
                boolean v2_3;
                if (!tm2.g) {
                    v2_3 = 8;
                } else {
                    v2_3 = 0;
                }
                v0_11.setVisibility(v2_3);
            }
        }
        com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_14 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
        if (v0_14 != null) {
            com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_15 = v0_14.btCreateScript;
            if (v0_15 != null) {
                if (tm2.g) {
                    v3 = 8;
                }
                v0_15.setVisibility(v3);
            }
        }
        com.yunke.aioutbound.view.main.model.SelectScriptListViewModel v0_18 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
        if (v0_18 != null) {
            android.content.Context v1_10 = this.getContext();
            int v10_1 = this.mCallType;
            v1_10.getClass();
            v0_18.setContext(v1_10);
            v0_18.e = v10_1;
            v0_18.b();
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

    public void onDestroy()
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_model_list").postLiveData(Boolean.FALSE);
        super.onDestroy();
        return;
    }

    public void onItemClick(android.view.View p7, int p8, com.yunke.module_api.bean.ScriptListApiBean p9)
    {
        p7.getClass();
        p9.getClass();
        android.os.Bundle v7_6 = p7.getId();
        if (v7_6 != jo3.tvSetting) {
            if (v7_6 == jo3.tvCheck) {
                android.os.Bundle v7_13 = p9.getSourceType();
                if ((v7_13 == null) || (v7_13.intValue() != 3)) {
                    String v8_7;
                    android.content.Context v6_2 = this.getContext();
                    android.os.Bundle v7_5 = new android.os.Bundle();
                    v7_5.putLong("id", p9.getId());
                    String v8_4 = p9.getOwnerType();
                    String v9_2 = com.yunke.module_api.bean.OwnerTypeEnum.PERSION.getType();
                    if ((v8_4 != null) && (v8_4.intValue() == v9_2)) {
                        v8_7 = 0;
                    } else {
                        v8_7 = 1;
                    }
                    v7_5.putBoolean("hideCopy", v8_7);
                    ee.z(v6_2, "/App/NewScriptDetailActivity", v7_5, v6_2);
                } else {
                    android.content.Context v6_1 = this.getContext();
                    android.os.Bundle v7_3 = new android.os.Bundle();
                    v7_3.putSerializable("script_bean", p9);
                    ee.z(v6_1, "/App/NewAiScriptActivity", v7_3, v6_1);
                    return;
                }
            }
        } else {
            if (!tm2.Q(this.mCallType)) {
                android.content.Context v6_4 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
                if (v6_4 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new h24(v6_4, p9, 0), 2, 0);
                    return;
                }
            } else {
                android.os.Bundle v7_11 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
                if (v7_11 != null) {
                    android.os.Bundle v7_12 = v7_11.getToastLd();
                    if (v7_12 != null) {
                        v7_12.postValue(tm2.s(this.mCallType, this.getContext()));
                        return;
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.ScriptListApiBean) p3));
        return;
    }

    public void setListener()
    {
        b0 v1_4;
        super.setListener();
        b0 v1_3 = ((com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding) this.viewBinding());
        if (v1_3 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.btCreateScript;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_4, new ef2(this, 13));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new b0(this, 23));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_6.a;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(3, new e24(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(3, new e24(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(3, new e24(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.main.model.SelectScriptListViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(3, new e24(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_script_list").observe(this, new k04(3, new e24(this, 4)));
        return;
    }
}
