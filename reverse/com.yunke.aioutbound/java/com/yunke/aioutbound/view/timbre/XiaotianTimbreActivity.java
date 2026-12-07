package com.yunke.aioutbound.view.timbre;
public final class XiaotianTimbreActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int mCallType;

    public XiaotianTimbreActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.XiaotianTimbreActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaotianTimbreActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.XiaotianTimbreActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().setList(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.timbre.TimbreAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            int v2_0 = this.getString(com.yunke.lib_common.R$string.xiaotian_ai_voice);
            v2_0.getClass();
            v0_6.setTitleText(v2_0);
        }
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        int v2_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v2_3 != 0) {
            int v2_4 = v2_3.recyclerView;
            if (v2_4 != 0) {
                ee.x(v0_1, 0, v0_1, 0, v2_4);
            }
        }
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_3 = this.getMAdapter();
        if (v0_3 != null) {
            v0_3.setOnItemClickListener(this);
        }
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_5 = ((com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel) this.viewModel());
        if (v0_5 != null) {
            int v3_1 = this.mCallType;
            this.getContext().getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_5), kotlinx.coroutines.Dispatchers.getIO(), 0, new g65(v3_1, v0_5, 0), 2, 0);
        }
        android.widget.Button v10_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v10_2 != null) {
            android.widget.Button v10_3 = v10_2.btGenerate;
            if (v10_3 != null) {
                v10_3.setVisibility(8);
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

    public void onItemClick(android.view.View p7, int p8, com.yunke.module_api.bean.TimbreBean p9)
    {
        p7.getClass();
        p9.getClass();
        java.util.Iterator v7_4 = ((Iterable) this.getMAdapter().getList());
        java.util.ArrayList v9_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_4));
        java.util.Iterator v7_1 = v7_4.iterator();
        int v1_0 = 0;
        while (v7_1.hasNext()) {
            com.yunke.module_api.bean.TimbreBean v2_1 = v7_1.next();
            int v3 = (v1_0 + 1);
            if (v1_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v1_1;
            com.yunke.module_api.bean.TimbreBean v2_2 = ((com.yunke.module_api.bean.TimbreBean) v2_1);
            if (v1_0 != p8) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
            v2_2.setSelected(v1_1);
            if (v2_2.isSelected()) {
                int v1_3 = v2_2.getVoiceId();
                v1_3.getClass();
                int v4_0 = com.yunke.lib_common.util.SharedManage.INSTANCE;
                v4_0.putString("openai_voice", v1_3);
                v4_0.putString("xiaotian_voice_type", v2_2.getVoiceId());
                int v1_6 = com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_xiaotian_voice");
                v2_2.setCallType(this.mCallType);
                v1_6.postLiveData(v2_2);
            }
            v9_1.add(kotlin.Unit.INSTANCE);
            v1_0 = v3;
        }
        this.getMAdapter().notifyDataSetChanged();
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.TimbreBean) p3));
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel v0_1 = ((com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            int v8_1 = this.mCallType;
            this.getContext().getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new g65(v8_1, v0_1, 0), 2, 0);
        }
        return;
    }

    public void setListener()
    {
        super.setListener();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.XiaotianTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(22, new nt4(this, 3)));
            }
        }
        return;
    }
}
