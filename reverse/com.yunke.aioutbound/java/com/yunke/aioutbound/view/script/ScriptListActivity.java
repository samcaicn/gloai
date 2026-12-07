package com.yunke.aioutbound.view.script;
public final class ScriptListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    public com.yunke.module_db.bean.ScriptGroupDbBean groupBean;
    private java.util.List popupList;
    private final j04 recordListener;

    public ScriptListActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.popupList = new java.util.ArrayList();
        this.recordListener = new j04(this);
        return;
    }

    public static final synthetic void access$deleteRecordFile(com.yunke.aioutbound.view.script.ScriptListActivity p0, com.yunke.aioutbound.bean.ScriptListBean p1)
    {
        p0.deleteRecordFile(p1);
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.script.ScriptListActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic void access$onAddTelephoneScript(com.yunke.aioutbound.view.script.ScriptListActivity p0, long p1)
    {
        p0.onAddTelephoneScript(p1);
        return;
    }

    public static final synthetic void access$playRecord(com.yunke.aioutbound.view.script.ScriptListActivity p0, o p1, int p2)
    {
        p0.playRecord(p1, p2);
        return;
    }

    public static final synthetic void access$updateAIScriptName(com.yunke.aioutbound.view.script.ScriptListActivity p0)
    {
        p0.updateAIScriptName();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.script.ScriptListViewModel access$viewModel(com.yunke.aioutbound.view.script.ScriptListActivity p0)
    {
        return ((com.yunke.aioutbound.view.script.ScriptListViewModel) p0.viewModel());
    }

    private final void deleteRecordFile(com.yunke.aioutbound.bean.ScriptListBean p3)
    {
        i04 v3_5 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        int v0_0 = this.getString(com.yunke.lib_common.R$string.delete_file_title, new Object[] {"此对话话术"}));
        v0_0.getClass();
        v3_5.setTitle(v0_0).setContent(this.getString(com.yunke.lib_common.R$string.delete_script_tips)).setOnClickListener(new i04());
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.script.ScriptListActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptListActivity.setListener$lambda$0(p0);
    }

    private final void onAddTelephoneScript(long p5)
    {
        android.content.Context v0 = this.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("group_bean", this.groupBean);
        v1_1.putLong("id", p5);
        v1_1.putInt("callType", this.callType);
        ee.z(v0, "/App/ScriptDetailActivity", v1_1, v0);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.script.ScriptListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.script.ScriptListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void playRecord(o p3, int p4)
    {
        if (!p3.l()) {
            if (oz4.d(p3.f())) {
                qc3.a.b(p3.b());
                qc3.c = new lj0(p3, this, p4, 5);
            }
            return;
        } else {
            oz4.j();
            p3.u(0);
            qc3.a();
            this.getMAdapter().notifyItemChanged(p4);
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.script.ScriptListActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.script.ScriptListActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.script.ScriptListActivity p0, Long p1)
    {
        return com.yunke.aioutbound.view.script.ScriptListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void sendMsgToService()
    {
        q40.H(6, "action_get_script_list", 0, 0);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.script.ScriptListActivity p2)
    {
        p2.onAddTelephoneScript(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.script.ScriptListActivity p2, java.util.List p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) p2.viewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.clNullLayout;
            if (v0_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.clNullRoot;
                if (v0_3 != null) {
                    if ((((java.util.Collection) p3) != null) && (!((java.util.Collection) p3).isEmpty())) {
                        int v2_1 = p2.getMAdapter();
                        if (v2_1 != 0) {
                            v2_1.setList(p3);
                        }
                        int v2_2 = 8;
                    } else {
                        com.yunke.module_base.view.adapter.BaseAdapter v3_1 = p2.getMAdapter();
                        if (v3_1 != null) {
                            v3_1.clearAllData();
                        }
                        p2.setNullStatus();
                        v2_2 = 0;
                    }
                    v0_3.setVisibility(v2_2);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.script.ScriptListActivity p6, Long p7)
    {
        com.yunke.aioutbound.view.script.ScriptListViewModel v7_1 = ((com.yunke.aioutbound.view.script.ScriptListViewModel) p6.viewModel());
        if (v7_1 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new p04(v7_1, p6.groupBean, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.script.ScriptListActivity p1, String p2)
    {
        com.yunke.module_db.bean.ScriptGroupDbBean v0 = p1.groupBean;
        if (v0 != null) {
            p2.getClass();
            v0.setName(p2);
        }
        kotlin.Unit v1_1 = p1.getToolBarView();
        if (v1_1 != null) {
            p2.getClass();
            v1_1.setTitleText(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setNullStatus()
    {
        int v0_3 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
        if (v0_3 != 0) {
            int v0_9 = v0_3.clNullLayout;
            if (v0_9 != 0) {
                int v0_11 = v0_9.tvNullTips;
                if (v0_11 != 0) {
                    v0_11.setText(this.getString(com.yunke.lib_common.R$string.no_script_recording_available));
                }
            }
        }
        int v0_1 = this.groupBean;
        if ((v0_1 == 0) || (v0_1.getDataSource() != com.yunke.module_db.bean.DataSourceEnum.LOCAL.getType())) {
            android.widget.Button v2_2 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.Button v2_3 = v2_2.clNullLayout;
                if (v2_3 != null) {
                    android.widget.Button v2_4 = v2_3.btAdd;
                    if (v2_4 != null) {
                        v2_4.setVisibility(8);
                    }
                }
            }
        } else {
            int v0_6 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
            if (v0_6 != 0) {
                int v0_7 = v0_6.clNullLayout;
                if (v0_7 != 0) {
                    int v0_8 = v0_7.btAdd;
                    if (v0_8 != 0) {
                        v0_8.setText(this.getString(com.yunke.lib_common.R$string.go_add_it));
                    }
                }
            }
            android.widget.Button v2_6 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
            if (v2_6 != null) {
                android.widget.Button v2_7 = v2_6.clNullLayout;
                if (v2_7 != null) {
                    android.widget.Button v2_8 = v2_7.btAdd;
                    if (v2_8 != null) {
                        v2_8.setVisibility(0);
                        return;
                    }
                }
            }
        }
        return;
    }

    private final void showPopupWindow(android.view.View p4, com.yunke.aioutbound.bean.ScriptListBean p5)
    {
        this.popupList.clear();
        int v2_2 = this.popupList;
        if (p5.getStatus() != com.yunke.module_base.bean.SwitchEnum.OPEN.getStatus()) {
            ys3 v0_1 = this.getString(com.yunke.lib_common.R$string.open_default_script);
            v0_1.getClass();
            v2_2.add(v0_1);
        } else {
            ys3 v0_3 = this.getString(com.yunke.lib_common.R$string.disable_default_script);
            v0_3.getClass();
            v2_2.add(v0_3);
        }
        ys3 v0_4 = this.popupList;
        com.yunke.aioutbound.view.window.adapter.RecordPopupAdapter v1_1 = this.getString(com.yunke.lib_common.R$string.delete_default_script);
        v1_1.getClass();
        v0_4.add(v1_1);
        ys3 v0_6 = new ys3(this.getContext());
        v0_6.a(p4, com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1097859072), -50);
        m04 v4_1 = this.popupList;
        v4_1.getClass();
        com.yunke.aioutbound.view.window.adapter.RecordPopupAdapter v1_5 = v0_6.b;
        if (v1_5 != null) {
            v1_5.setList(v4_1);
        }
        m04 v4_3 = new m04(v0_6, this, p5);
        if (v1_5 != null) {
            v1_5.setOnItemAnimListener(v4_3);
        }
        return;
    }

    private final void updateAIScriptName()
    {
        n04 v1_1;
        com.yunke.module_base.view.dialog.EditDialog v0_5 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
        n04 v1_7 = this.getString(com.yunke.lib_common.R$string.update_script_name);
        v1_7.getClass();
        com.yunke.module_base.view.dialog.EditDialog v0_1 = v0_5.setTitle(v1_7);
        n04 v1_0 = this.groupBean;
        if (v1_0 == null) {
            v1_1 = "";
        } else {
            v1_1 = v1_0.getName();
            if (v1_1 == null) {
            }
        }
        v0_1.setCountText(v1_1).setEditCount(12).setOnClickListener(new n04(this));
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.script.ScriptListAdapter(this, this.recordListener);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        int v0_2 = this.getToolBarView();
        if (v0_2 != 0) {
            String v1_2;
            String v1_1 = this.groupBean;
            if (v1_1 == null) {
                v1_2 = "";
            } else {
                v1_2 = v1_1.getName();
                if (v1_2 == null) {
                }
            }
            v0_2.setTitleText(v1_2);
        }
        int v0_0 = this.groupBean;
        if ((v0_0 == 0) || (v0_0.getDataSource() != com.yunke.module_db.bean.DataSourceEnum.LOCAL.getType())) {
            int v0_3 = this.getToolBarView();
            if (v0_3 != 0) {
                v0_3.setAddResource(0);
            }
            int v0_4 = this.getToolBarView();
            if (v0_4 != 0) {
                v0_4.setSettingResource(0);
            }
        } else {
            int v0_5 = this.getToolBarView();
            if (v0_5 != 0) {
                v0_5.setAddResource(Integer.valueOf(ep3.ic_script_edit));
            }
            int v0_6 = this.getToolBarView();
            if (v0_6 != 0) {
                v0_6.setSettingResource(Integer.valueOf(com.yunke.module_base.R$mipmap.ic_title_add));
            }
        }
        int v0_8 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v2_8 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
        if (v2_8 != null) {
            androidx.recyclerview.widget.RecyclerView v2_9 = v2_8.recyclerView;
            if (v2_9 != null) {
                ee.x(v0_8, 0, v0_8, 0, v2_9);
            }
        }
        androidx.recyclerview.widget.RecyclerView v4_2 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
        if (v4_2 != null) {
            androidx.recyclerview.widget.RecyclerView v4_3 = v4_2.recyclerView;
            if (v4_3 != null) {
                v4_3.setItemAnimator(0);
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

    public void onItemClick(android.view.View p2, int p3, com.yunke.aioutbound.bean.ScriptListBean p4)
    {
        p2.getClass();
        p4.getClass();
        p3 = p2.getId();
        if (p3 != jo3.ibMore) {
            if (p3 == jo3.rootView) {
                this.onAddTelephoneScript(p4.getId());
            }
            return;
        } else {
            this.showPopupWindow(p2, p4);
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.aioutbound.bean.ScriptListBean) p3));
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.aioutbound.view.script.ScriptListViewModel v0_1 = ((com.yunke.aioutbound.view.script.ScriptListViewModel) this.viewModel());
        if (v0_1 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new p04(v0_1, this.groupBean, 0), 2, 0);
        }
        this.sendMsgToService();
        return;
    }

    public void onStop()
    {
        super.onStop();
        oz4.j();
        return;
    }

    public void setListener()
    {
        l04 v1_7;
        super.setListener();
        l04 v1_5 = ((com.yunke.aioutbound.databinding.ActivityScriptListBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_7 = 0;
        } else {
            l04 v1_6 = v1_5.clNullLayout;
            if (v1_6 == null) {
            } else {
                v1_7 = v1_6.btAdd;
            }
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_7, new ef2(this, 12));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingListener(new l04(this, 0));
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setAddListener(new l04(this, 1));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.script.ScriptListViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.a;
            if (v0_8 != null) {
                v0_8.observe(this, new k04(0, new h04(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.script.ScriptListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(0, new h04(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.script.ScriptListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.c;
            if (v0_6 != null) {
                v0_6.observe(this, new k04(0, new h04(this, 2)));
            }
        }
        return;
    }
}
