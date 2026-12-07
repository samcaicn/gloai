package com.yunke.aioutbound.view.prompt;
public final class PromptListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean isMismatch;
    private boolean isOpenPrompt;
    private com.yunke.aioutbound.bean.PromptBean mPromptBean;
    private com.yunke.aioutbound.bean.PromptBean mSelectedBean;

    public PromptListActivity()
    {
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic com.yunke.aioutbound.view.prompt.PromptListViewModel access$viewModel(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return ((com.yunke.aioutbound.view.prompt.PromptListViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.prompt.PromptListActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.prompt.PromptListActivity p0, com.yunke.aioutbound.bean.PromptBean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.prompt.PromptListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptListActivity p5)
    {
        String v2_3;
        android.content.Context v0 = p5.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        String v2_2 = p5.mPromptBean;
        if (v2_2 == null) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getDbId();
        }
        v1_1.putLong("id", v2_3);
        v1_1.putString("title", p5.getString(com.yunke.lib_common.R$string.curr_prompt));
        ee.z(v0, "/App/PromptWordActivity", v1_1, v0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptListActivity p2)
    {
        ee.z(p2.getContext(), "/App/PromptWizardActivity", 0, p2.getContext());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.prompt.PromptListActivity p7)
    {
        com.yunke.aioutbound.bean.PromptBean v0 = p7.mSelectedBean;
        if (v0 != null) {
            kotlin.Unit v7_3 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) p7.viewModel());
            if (v7_3 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new gg3(v0, v7_3, 0), 2, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.prompt.PromptListActivity p3)
    {
        android.content.Context v0 = p3.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("title", p3.getString(com.yunke.lib_common.R$string.custom_prompt_words));
        ee.z(v0, "/App/PromptWordActivity", v1_1, v0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptListActivity p3, Boolean p4)
    {
        if ((!p4.booleanValue()) || (tm2.r)) {
            com.yunke.module_base.view.activity.view.AppToolBarView v4_14 = 0;
        } else {
            v4_14 = 1;
        }
        p3.isOpenPrompt = v4_14;
        com.yunke.module_base.view.activity.view.AppToolBarView v4_3 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) p3.viewBinding());
        if (v4_3 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView v4_4 = v4_3.tvGuide;
            if (v4_4 != null) {
                v4_4.setEnabled(p3.isOpenPrompt);
            }
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v4_6 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) p3.viewBinding());
        if (v4_6 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView v4_7 = v4_6.tvGuide;
            if (v4_7 != null) {
                v4_7.setClickable(p3.isOpenPrompt);
            }
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v4_9 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) p3.viewBinding());
        if (v4_9 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView v4_10 = v4_9.tvGuide;
            if (v4_10 != null) {
                String v0_3;
                if (!p3.isOpenPrompt) {
                    v0_3 = co3.shape_theme_bt_solid_bg_disable;
                } else {
                    v0_3 = co3.shape_theme_bt_solid_bg;
                }
                v4_10.setBackgroundResource(v0_3);
            }
        }
        if (p3.isOpenPrompt) {
            com.yunke.module_base.view.activity.view.AppToolBarView v4_12 = p3.getToolBarView();
            if (v4_12 != null) {
                String v0_5 = p3.getString(com.yunke.lib_common.R$string.add);
                v0_5.getClass();
                v4_12.setMenuText(v0_5, Integer.valueOf(un3.white), Integer.valueOf(com.yunke.module_base.R$drawable.shape_dialog_bt_confirm_bg));
            }
        }
        p3.updateMismatchView();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptListActivity p0, com.yunke.aioutbound.bean.PromptBean p1)
    {
        p0.mPromptBean = p1;
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) p0.viewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvCurrPrompt;
            if (v1_3 != null) {
                int v0_1;
                int v0_3 = p0.mPromptBean;
                if (v0_3 == 0) {
                    v0_1 = 0;
                } else {
                    v0_1 = v0_3.getName();
                }
                v1_3.setText(v0_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.prompt.PromptListActivity p2, java.util.List p3)
    {
        com.yunke.aioutbound.bean.PromptBean v0_0 = p2.getMAdapter();
        p3.getClass();
        v0_0.setList(p3);
        java.util.Iterator v3_2 = ((Iterable) p3).iterator();
        while (v3_2.hasNext()) {
            com.yunke.aioutbound.bean.PromptBean v0_1 = v3_2.next();
            if (((com.yunke.aioutbound.bean.PromptBean) v0_1).isSelect()) {
            }
            p2.mSelectedBean = ((com.yunke.aioutbound.bean.PromptBean) v0_1);
            return kotlin.Unit.INSTANCE;
        }
        v0_1 = 0;
        p2.mSelectedBean = ((com.yunke.aioutbound.bean.PromptBean) v0_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.prompt.PromptListActivity p0, Boolean p1)
    {
        p1.getClass();
        p0.isMismatch = p1.booleanValue();
        p0.updateMismatchView();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.prompt.PromptListActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setListener$lambda$1(p0);
    }

    private final void updateMismatchView()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvMismatch;
            if (v0_2 != null) {
                if ((!this.isMismatch) || (!this.isOpenPrompt)) {
                    int v2_1 = 8;
                } else {
                    v2_1 = 0;
                }
                v0_2.setVisibility(v2_1);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.prompt.PromptListActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptListActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.prompt.PromptListAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.prompt.PromptListViewModel v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            androidx.recyclerview.widget.RecyclerView v1_5 = this.getString(com.yunke.lib_common.R$string.prompt_list);
            v1_5.getClass();
            v0_3.setTitleText(v1_5);
        }
        com.yunke.aioutbound.view.prompt.PromptListViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.prompt.PromptListViewModel v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1084227584);
        androidx.recyclerview.widget.RecyclerView v1_2 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.recyclerview.widget.RecyclerView v1_3 = v1_2.recyclerView;
            if (v1_3 != null) {
                ee.x(v0_2, 0, v0_2, 0, v1_3);
            }
        }
        com.yunke.aioutbound.view.prompt.PromptListViewModel v0_5 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onItemClick(android.view.View p7, int p8, com.yunke.aioutbound.bean.PromptBean p9)
    {
        p7.getClass();
        p9.getClass();
        if (this.isOpenPrompt) {
            if (p7.getId() != jo3.ibDelete) {
                if (p7.getId() != jo3.tvUse) {
                    android.content.Context v6_1 = this.getContext();
                    int v7_2 = new android.os.Bundle();
                    v7_2.putLong("id", p9.getDbId());
                    v7_2.putString("title", p9.getName());
                    ee.z(v6_1, "/App/PromptWordActivity", v7_2, v6_1);
                    return;
                } else {
                    android.content.Context v6_3 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
                    if (v6_3 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new gg3(p9, v6_3, 0), 2, 0);
                    }
                }
            } else {
                int v7_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
                String v8_8 = this.getString(com.yunke.lib_common.R$string.tip_title);
                v8_8.getClass();
                v7_6.setTitle(v8_8).setContent(this.getString(com.yunke.lib_common.R$string.delete_file_title, new Object[] {"prompt"}))).setOnClickListener(new dg3(this, p9));
                return;
            }
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.aioutbound.bean.PromptBean) p3));
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        com.yunke.aioutbound.view.prompt.PromptListViewModel v0_1 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.loadData(this);
        }
        return;
    }

    public void setListener()
    {
        cg3 v1_13;
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        cg3 v1_8 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_8 == null) {
            v1_13 = 0;
        } else {
            v1_13 = v1_8.tvCurrPrompt;
        }
        cg3 v1_2;
        v0.setOnTouchListener(v1_13, new cg3(this, 0));
        cg3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvGuide;
        }
        cg3 v1_5;
        v0.setOnTouchListener(v1_2, new cg3(this, 1));
        cg3 v1_4 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.tvMismatch;
        }
        v0.setOnTouchListener(v1_5, new cg3(this, 2));
        cg3 v1_7 = this.getToolBarView();
        if (v1_7 != null) {
            v1_7.setMenuListener(new eg3(this));
        }
        cg3 v1_10 = ((com.yunke.aioutbound.databinding.ActivityPromptListBinding) this.viewBinding());
        if (v1_10 != null) {
            v2 = v1_10.tvCustom;
        }
        v0.setOnTouchListener(v2, new cg3(this, 3));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.c;
            if (v0_11 != null) {
                v0_11.observe(this, new l32(20, new bg3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(20, new bg3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.a;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(20, new bg3(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.prompt.PromptListViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(20, new bg3(this, 3)));
            }
        }
        return;
    }
}
