package com.yunke.aioutbound.view.script;
public final class ScriptGroupActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;

    public ScriptGroupActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic void access$addAIScript(com.yunke.aioutbound.view.script.ScriptGroupActivity p0)
    {
        p0.addAIScript();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.script.ScriptGroupViewModel access$viewModel(com.yunke.aioutbound.view.script.ScriptGroupActivity p0)
    {
        return ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) p0.viewModel());
    }

    private final void addAIScript()
    {
        new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow().setTitle("添加问题库分组").setHide("设置问题库分组名称").setEditCount(12).setOnClickListener(new c04(this));
        return;
    }

    private final void jumpScripList(com.yunke.module_db.bean.ScriptGroupDbBean p4)
    {
        if (v2.a()) {
            int v0_2 = this.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putSerializable("group_bean", p4);
            v1_1.putInt("callType", this.callType);
            ee.z(v0_2, "/App/ScriptListActivity", v1_1, v0_2);
            return;
        } else {
            androidx.lifecycle.MutableLiveData v4_2 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) this.viewModel());
            if (v4_2 != null) {
                androidx.lifecycle.MutableLiveData v4_3 = v4_2.getToastLd();
                if (v4_3 != null) {
                    v4_3.postValue(this.getString(com.yunke.lib_common.R$string.upgrade_product_package));
                }
            }
            return;
        }
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.script.ScriptGroupActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptGroupActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.script.ScriptGroupActivity p0, com.yunke.module_db.bean.ScriptGroupDbBean p1)
    {
        return com.yunke.aioutbound.view.script.ScriptGroupActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.script.ScriptGroupActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptGroupActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.script.ScriptGroupActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.script.ScriptGroupActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.script.ScriptGroupActivity p0)
    {
        p0.addAIScript();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.script.ScriptGroupActivity p6)
    {
        kotlin.Unit v6_3 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) p6.viewModel());
        if (v6_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new e04(v6_3, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.script.ScriptGroupActivity p2, java.util.List p3)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = 1;
        if ((p3 != 0) && ((((java.util.Collection) p3).isEmpty() ^ v0) == v0)) {
            p2.getMAdapter().setList(p3);
        }
        if ((p3 == 0) || ((((java.util.Collection) p3).isEmpty() ^ 1) != 1)) {
            v0 = 0;
        }
        p2.setNullStatus(v0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.script.ScriptGroupActivity p0, com.yunke.module_db.bean.ScriptGroupDbBean p1)
    {
        p1.getClass();
        p0.jumpScripList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setNullStatus(boolean p3)
    {
        if (p3 == null) {
            android.widget.Button v3_19 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_19 != null) {
                android.widget.Button v3_26 = v3_19.recyclerView;
                if (v3_26 != null) {
                    v3_26.setVisibility(8);
                }
            }
            android.widget.Button v3_2 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_2 != null) {
                android.widget.Button v3_3 = v3_2.clNullLayout;
                if (v3_3 != null) {
                    android.widget.Button v3_4 = v3_3.clNullRoot;
                    if (v3_4 != null) {
                        v3_4.setVisibility(0);
                    }
                }
            }
            android.widget.Button v3_6 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_6 != null) {
                android.widget.Button v3_7 = v3_6.clNullLayout;
                if (v3_7 != null) {
                    android.widget.Button v3_8 = v3_7.btAdd;
                    if (v3_8 != null) {
                        v3_8.setText(this.getString(com.yunke.lib_common.R$string.go_add_it));
                    }
                }
            }
            android.widget.Button v3_10 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_10 != null) {
                android.widget.Button v3_11 = v3_10.clNullLayout;
                if (v3_11 != null) {
                    android.widget.Button v3_12 = v3_11.btAdd;
                    if (v3_12 != null) {
                        v3_12.setVisibility(0);
                    }
                }
            }
        } else {
            android.widget.Button v3_15 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_15 != null) {
                android.widget.Button v3_16 = v3_15.recyclerView;
                if (v3_16 != null) {
                    v3_16.setVisibility(0);
                }
            }
            android.widget.Button v3_18 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
            if (v3_18 != null) {
                android.widget.Button v3_20 = v3_18.clNullLayout;
                if (v3_20 != null) {
                    android.widget.Button v3_21 = v3_20.clNullRoot;
                    if (v3_21 != null) {
                        v3_21.setVisibility(8);
                    }
                }
            }
        }
        android.widget.Button v3_23 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        if (v3_23 != null) {
            android.widget.Button v3_24 = v3_23.clNullLayout;
            if (v3_24 != null) {
                android.widget.Button v3_25 = v3_24.tvNullTips;
                if (v3_25 != null) {
                    v3_25.setText(this.getString(com.yunke.lib_common.R$string.no_script_group));
                }
            }
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.script.ScriptGroupAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.module_base.view.adapter.BaseAdapter v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.ai_call_script_text);
            v1_2.getClass();
            v0_2.setTitleText(v1_2);
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setAddResource(0);
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(Integer.valueOf(com.yunke.module_base.R$mipmap.ic_title_add));
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_4 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1089470464);
        kotlinx.coroutines.CoroutineScope v2_4 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        if (v2_4 != null) {
            kotlinx.coroutines.CoroutineScope v2_5 = v2_4.recyclerView;
            if (v2_5 != null) {
                ee.x(v0_4, 0, v0_4, 0, v2_5);
            }
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_6 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) this.viewModel());
        if (v0_6 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_6), kotlinx.coroutines.Dispatchers.getIO(), 0, new f04(v0_6, 0), 2, 0);
        }
        this.getMAdapter().setOnItemClickListener(this);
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

    public void onItemClick(android.view.View p2, int p3, com.yunke.module_db.bean.ScriptGroupDbBean p4)
    {
        p2.getClass();
        p4.getClass();
        android.content.Context v2_1 = this.getContext();
        android.os.Bundle v3_1 = new android.os.Bundle();
        v3_1.putSerializable("group_bean", p4);
        v3_1.putInt("callType", this.callType);
        ee.z(v2_1, "/App/ScriptListActivity", v3_1, v2_1);
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_db.bean.ScriptGroupDbBean) p3));
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        com.yunke.aioutbound.view.script.ScriptGroupViewModel v6_2 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) this.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new f04(v6_2, 0), 2, 0);
        }
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setSettingListener(new b0(this, 21));
        }
        b04 v1_3;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        b04 v1_1 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        android.widget.Button v2_0 = 0;
        if (v1_1 == null) {
            v1_3 = 0;
        } else {
            b04 v1_2 = v1_1.clNullLayout;
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.btAdd;
            }
        }
        v0_1.setOnTouchListener(v1_3, new b04(this, 0));
        b04 v1_5 = ((com.yunke.aioutbound.databinding.ActivityScriptGroupBinding) this.viewBinding());
        if (v1_5 != null) {
            v2_0 = v1_5.btClear;
        }
        v0_1.setOnTouchListener(v2_0, new b04(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new l32(29, new a04(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.script.ScriptGroupViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(29, new a04(this, 1)));
            }
        }
        return;
    }
}
