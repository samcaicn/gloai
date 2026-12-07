package com.yunke.aioutbound.view.main.model;
public final class ManagePersonalScriptActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int mCallType;

    public ManagePersonalScriptActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic void access$setEditStatus(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0)
    {
        p0.setEditStatus();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel access$viewModel(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0)
    {
        return com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.setListener$lambda$0(p0);
    }

    private final void onDeleteClick()
    {
        androidx.lifecycle.MutableLiveData v0_10 = ((Iterable) this.getMAdapter().getList());
        int v1_2 = new java.util.ArrayList();
        androidx.lifecycle.MutableLiveData v0_12 = v0_10.iterator();
        while (v0_12.hasNext()) {
            ci2 v2_8 = v0_12.next();
            if (((com.yunke.module_api.bean.ScriptListApiBean) v2_8).isCheck()) {
                v1_2.add(v2_8);
            }
        }
        if (!v1_2.isEmpty()) {
            androidx.lifecycle.MutableLiveData v0_4 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
            ci2 v2_3 = this.getString(com.yunke.lib_common.R$string.disable_script_title);
            v2_3.getClass();
            v0_4.setTitle(v2_3).setContent(this.getString(com.yunke.lib_common.R$string.disable_script_content)).setOnClickListener(new ci2(this, v1_2));
            return;
        } else {
            androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) this.viewModel());
            if (v0_9 != null) {
                androidx.lifecycle.MutableLiveData v0_11 = v0_9.getToastLd();
                if (v0_11 != null) {
                    v0_11.postValue(this.getString(com.yunke.lib_common.R$string.disable_script_empty_tips));
                }
            }
            return;
        }
    }

    private final void onDeleteResult(java.util.List p7)
    {
        if (!p7.isEmpty()) {
            int v0_2 = this.getMAdapter();
            int v1_4 = ((Iterable) this.getMAdapter().getList());
            java.util.ArrayList v2_1 = new java.util.ArrayList();
            int v1_0 = v1_4.iterator();
            while (v1_0.hasNext()) {
                Object v3_1 = v1_0.next();
                if (!p7.contains(Long.valueOf(((com.yunke.module_api.bean.ScriptListApiBean) v3_1).getId()))) {
                    v2_1.add(v3_1);
                }
            }
            v0_2.setList(v2_1);
            com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.resetSelectStatus$default(this, 0, 1, 0);
            this.updateNullView();
            return;
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void resetSelectStatus(boolean p3)
    {
        com.yunke.module_api.bean.ScriptListApiBean v0_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.module_api.bean.ScriptListApiBean v0_5 = v0_2.cbSelect;
            if (v0_5 != null) {
                v0_5.setChecked(0);
            }
        }
        if (p3 == null) {
            java.util.Iterator v3_4 = ((Iterable) this.getMAdapter().getList()).iterator();
            while (v3_4.hasNext()) {
                ((com.yunke.module_api.bean.ScriptListApiBean) v3_4.next()).setCheck(0);
            }
            this.setCount(0);
        }
        return;
    }

    public static synthetic void resetSelectStatus$default(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.resetSelectStatus(p1);
        return;
    }

    private final void setCount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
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
        com.yunke.lib_common.animation.AnimationUtil v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.cancel);
            v1_3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v0_0, v1_3, 0, 0, 6, 0);
        }
        com.yunke.lib_common.animation.AnimationUtil v0_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_3 = v0_2.bottomLayout;
            if (v0_3 != null) {
                v0_3.setVisibility(0);
            }
        }
        int v6_3;
        com.yunke.lib_common.animation.AnimationUtil v0_5 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_1 = this.getContext();
        int v6_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v6_2 == 0) {
            v6_3 = 0;
        } else {
            v6_3 = v6_2.bottomLayout;
        }
        v0_5.startAnimation(v1_1, v6_3, com.yunke.module_base.R$anim.view_in_from_down, 0);
        return;
    }

    private final void setItemCheck(int p2, com.yunke.module_api.bean.ScriptListApiBean p3)
    {
        int v0_3 = ((com.yunke.module_api.bean.ScriptListApiBean) this.getMAdapter().getItem(p2));
        if (v0_3 != 0) {
            v0_3.setCheck((p3.isCheck() ^ 1));
        }
        this.getMAdapter().notifyItemChanged(p2);
        java.util.Iterator v2_3 = ((Iterable) this.getMAdapter().getList());
        int v0_1 = 0;
        if ((!(v2_3 instanceof java.util.Collection)) || (!((java.util.Collection) v2_3).isEmpty())) {
            java.util.Iterator v2_4 = v2_3.iterator();
            while (v2_4.hasNext()) {
                if (((com.yunke.module_api.bean.ScriptListApiBean) v2_4.next()).isCheck()) {
                    v0_1++;
                    if (v0_1 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        this.setCount(v0_1);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0)
    {
        p0.onDeleteClick();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p2, java.util.List p3)
    {
        int v0_0 = p2.getMAdapter();
        p3.getClass();
        v0_0.setList(p3);
        com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity.resetSelectStatus$default(p2, 0, 1, 0);
        p2.updateNullView();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().addData(p2);
            p1.resetSelectStatus(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.onDeleteResult(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void updateNullView()
    {
        boolean v0_2 = this.getMAdapter().getList().isEmpty();
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        int v2 = 8;
        if (v1_2 != null) {
            android.widget.TextView v1_0 = v1_2.tvNull;
            if (v1_0 != null) {
                int v4;
                if (!v0_2) {
                    v4 = 8;
                } else {
                    v4 = 0;
                }
                v1_0.setVisibility(v4);
            }
        }
        com.scwang.smart.refresh.layout.SmartRefreshLayout v5_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v5_2 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_3 = v5_2.refreshLayout;
            if (v5_3 != null) {
                if (!v0_2) {
                    v2 = 0;
                }
                v5_3.setVisibility(v2);
            }
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.model.ManagePersonalScriptAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel v0_5 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v1_5 = this.getRecyclerView();
        if (v1_5 != null) {
            ee.x(v0_5, 0, v0_5, 0, v1_5);
        }
        com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            android.content.Context v1_1 = this.getString(com.yunke.lib_common.R$string.managing_personal_script);
            v1_1.getClass();
            v0_0.setTitleText(v1_1);
        }
        com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        this.setCount(0);
        com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel v0_4 = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) this.viewModel());
        if (v0_4 != null) {
            android.content.Context v1_4 = this.getContext();
            int v3_1 = this.mCallType;
            v1_4.getClass();
            v0_4.setContext(v1_4);
            v0_4.d = v3_1;
            v0_4.b();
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

    public void onItemClick(android.view.View p2, int p3, com.yunke.module_api.bean.ScriptListApiBean p4)
    {
        p2.getClass();
        p4.getClass();
        int v2_1 = p2.getId();
        if (v2_1 != jo3.cbSelect) {
            if (v2_1 == jo3.rootView) {
                this.setItemCheck(p3, p4);
            }
            return;
        } else {
            this.setItemCheck(p3, p4);
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.ScriptListApiBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 14));
        }
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.btDelete;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_2, new ef2(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new l32(5, new bi2(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(5, new bi2(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(5, new bi2(this, 2)));
            }
        }
        return;
    }
}
