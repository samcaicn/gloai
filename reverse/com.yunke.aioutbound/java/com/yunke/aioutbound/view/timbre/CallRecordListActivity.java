package com.yunke.aioutbound.view.timbre;
public final class CallRecordListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final u7 audioClipLauncher;
    private kotlinx.coroutines.Job searchJob;

    public CallRecordListActivity()
    {
        u7 v0_2 = this.registerForActivityResult(new t7(2), new de(this, 2));
        v0_2.getClass();
        this.audioClipLauncher = v0_2;
        return;
    }

    public static final synthetic kotlinx.coroutines.Job access$getSearchJob$p(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0)
    {
        return p0.searchJob;
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$openAudioClipPage(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0, java.io.File p1, java.io.File p2)
    {
        p0.openAudioClipPage(p1, p2);
        return;
    }

    public static final synthetic void access$setSearchJob$p(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0, kotlinx.coroutines.Job p1)
    {
        p0.searchJob = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.timbre.CallRecordListViewModel access$viewModel(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0)
    {
        return ((com.yunke.aioutbound.view.timbre.CallRecordListViewModel) p0.viewModel());
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.CallRecordListActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.content.Intent v7_1 = p7.b;
            if (v7_1 != null) {
                String v2 = v7_1.getStringExtra("audioFilePath");
                if ((v2 != null) && (v2.length() != 0)) {
                    String v3_1 = p6.getTAG();
                    v3_1.getClass();
                    String v4_1 = new StringBuilder("裁剪后的音频: path=");
                    v4_1.append(v2);
                    com.yunke.lib_common.util.LogUtil.i(v3_1, v4_1.toString());
                    v7_1.putExtra("audioFilePath", v2);
                    p6.setResult(-1, v7_1);
                    p6.finish();
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.CallRecordListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void openAudioClipPage(java.io.File p4, java.io.File p5)
    {
        u7 v0 = this.audioClipLauncher;
        android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.aioutbound.view.timbre.AudioClipActivity);
        v1_1.putExtra("audioFilePathLeft", p4.getAbsolutePath());
        v1_1.putExtra("audioFilePathRight", p5.getAbsolutePath());
        v0.a(v1_1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.timbre.CallRecordListActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.CallRecordListActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    private final void setData(java.util.List p4)
    {
        if ((((java.util.Collection) p4) != null) && (!((java.util.Collection) p4).isEmpty())) {
            androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
            if (v0_2 != null) {
                androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.tvNull;
                if (v0_3 != null) {
                    v0_3.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v0_5 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
            if (v0_5 != null) {
                androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.recyclerView;
                if (v0_6 != null) {
                    v0_6.setVisibility(0);
                }
            }
            this.getMAdapter().setList(p4);
            return;
        } else {
            androidx.recyclerview.widget.RecyclerView v4_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
            if (v4_2 != null) {
                androidx.recyclerview.widget.RecyclerView v4_3 = v4_2.recyclerView;
                if (v4_3 != null) {
                    v4_3.setVisibility(8);
                }
            }
            com.yunke.module_base.view.adapter.BaseAdapter v3_3 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
            if (v3_3 != null) {
                com.yunke.module_base.view.adapter.BaseAdapter v3_4 = v3_3.tvNull;
                if (v3_4 != null) {
                    v3_4.setVisibility(0);
                }
            }
            return;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.CallRecordListActivity p2, java.util.List p3)
    {
        boolean v0_1 = ((com.yunke.aioutbound.view.timbre.CallRecordListViewModel) p2.viewModel());
        if ((!v0_1) || (v0_1.isRefresh() != 1)) {
            kotlin.Unit v2_2 = p2.getMAdapter();
            p3.getClass();
            v2_2.addData(p3);
        } else {
            p2.setData(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setupSearchListener()
    {
        android.widget.EditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.etSearch;
            if (v0_2 != null) {
                v0_2.addTextChangedListener(new g50(this));
            }
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.timbre.CallRecordListAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.timbre.CallRecordListViewModel v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.call_record_list);
            v1_2.getClass();
            v0_3.setTitleText(v1_2);
        }
        com.yunke.aioutbound.view.timbre.CallRecordListViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        this.getMAdapter().setOnItemClickListener(this);
        this.setupSearchListener();
        com.yunke.aioutbound.view.timbre.CallRecordListViewModel v0_4 = ((com.yunke.aioutbound.view.timbre.CallRecordListViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onItemClick(android.view.View p7, int p8, com.yunke.module_api.bean.CallRecord p9)
    {
        p7.getClass();
        p9.getClass();
        if (p9.getCallSeconds() >= 15) {
            int v7_6 = ((com.yunke.aioutbound.view.timbre.CallRecordListViewModel) this.viewModel());
            if (v7_6 != 0) {
                int v7_1 = v7_6.getShowLoading();
                if (v7_1 != 0) {
                    v7_1.postValue(this.getString(com.yunke.lib_common.R$string.downloading_audio));
                }
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new d50(this, p9, 0), 2, 0);
            return;
        } else {
            com.yunke.module_base.util.ToastUtils.INSTANCE.show(this, this.getString(com.yunke.lib_common.R$string.call_duration_min_tips));
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.CallRecord) p3));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.CallRecordListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(0, new j0(this, 15)));
            }
        }
        return;
    }
}
