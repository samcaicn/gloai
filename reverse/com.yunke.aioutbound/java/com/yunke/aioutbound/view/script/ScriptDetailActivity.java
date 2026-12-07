package com.yunke.aioutbound.view.script;
public final class ScriptDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    private com.yunke.module_db.bean.DataSourceEnum dataSource;
    public com.yunke.module_db.bean.ScriptGroupDbBean groupBean;
    public long id;
    private final kotlin.Lazy mScriptAdapter$delegate;
    private final hz3 tagItemListener;

    public ScriptDetailActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.dataSource = com.yunke.module_db.bean.DataSourceEnum.LOCAL;
        this.mScriptAdapter$delegate = kotlin.LazyKt.lazy(new bz3(this, 1));
        this.tagItemListener = new hz3(this);
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static final synthetic void access$deleteRecordFile(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        p0.deleteRecordFile();
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic com.yunke.aioutbound.view.script.ScriptTagAdapter access$getMScriptAdapter(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return p0.getMScriptAdapter();
    }

    public static final synthetic void access$updateAIScriptName(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, com.yunke.module_db.bean.ScriptTagDbBean p1)
    {
        p0.updateAIScriptName(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.script.ScriptDetailViewModel access$viewModel(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) p0.viewModel());
    }

    private final void addRecord(o p3)
    {
        com.yunke.aioutbound.view.record.dialog.RecordDialog v0_1 = new com.yunke.aioutbound.view.record.dialog.RecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        v0_1.a = new dz3(this, p3);
        return;
    }

    private final void addScript()
    {
        int v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v1_8 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v1_8 != null) {
            androidx.recyclerview.widget.RecyclerView v1_9 = v1_8.scriptRecyclerView;
            if (v1_9 != null) {
                v1_9.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
            }
        }
        androidx.recyclerview.widget.RecyclerView v1_1 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v1_1 != null) {
            androidx.recyclerview.widget.RecyclerView v1_2 = v1_1.scriptRecyclerView;
            if (v1_2 != null) {
                v1_2.setAdapter(this.getMScriptAdapter());
            }
        }
        androidx.recyclerview.widget.RecyclerView v1_5 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v1_5 != null) {
            androidx.recyclerview.widget.RecyclerView v1_6 = v1_5.scriptRecyclerView;
            if (v1_6 != null) {
                v1_6.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_2));
            }
        }
        androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v3_2 != null) {
            androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.scriptRecyclerView;
            if (v3_3 != null) {
                v3_3.setItemAnimator(0);
            }
        }
        return;
    }

    private final void checkPermissions(o p3)
    {
        if (af2.m(this, "android.permission.RECORD_AUDIO") == 0) {
            this.addRecord(p3);
            return;
        } else {
            af2.e0(this, new String[] {"android.permission.RECORD_AUDIO"}), 0);
            return;
        }
    }

    private final void deleteRecordFile()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_4 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        ez3 v1_0 = this.getString(com.yunke.lib_common.R$string.delete_file_title, new Object[] {"此对话话术"}));
        v1_0.getClass();
        v0_4.setTitle(v1_0).setContent(this.getString(com.yunke.lib_common.R$string.delete_script_tips)).setOnClickListener(new ez3(this));
        return;
    }

    private final com.yunke.aioutbound.view.script.ScriptTagAdapter getMScriptAdapter()
    {
        return ((com.yunke.aioutbound.view.script.ScriptTagAdapter) this.mScriptAdapter$delegate.getValue());
    }

    private static final com.yunke.aioutbound.view.script.ScriptTagAdapter mScriptAdapter_delegate$lambda$0(com.yunke.aioutbound.view.script.ScriptDetailActivity p3)
    {
        return new com.yunke.aioutbound.view.script.ScriptTagAdapter(p3.tagItemListener, 1, com.yunke.module_base.bean.SwitchEnum.OPEN.getStatus());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    private final void onFinish()
    {
        Object v0_1 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new lz3(v0_1, 0), 2, 0);
        }
        oz4.h();
        this.finish();
        this.exitFromRight();
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    private final void playRecord(o p8, int p9)
    {
        if (!p8.l()) {
            dz3 v9_10 = ((Iterable) this.getMAdapter().getList());
            int v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v9_10));
            dz3 v9_1 = v9_10.iterator();
            int v2_1 = -1;
            int v3_0 = 0;
            while (v9_1.hasNext()) {
                o v4_1 = v9_1.next();
                int v5 = (v3_0 + 1);
                if (v3_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                o v4_2 = ((o) v4_1);
                if (v4_2.l()) {
                    v4_2.u(0);
                    v2_1 = v3_0;
                }
                v0_1.add(kotlin.Unit.INSTANCE);
                v3_0 = v5;
            }
            if (v2_1 >= 0) {
                this.getMAdapter().notifyItemChanged(v2_1);
            }
            if (oz4.d(p8.f())) {
                qc3.a.b(p8.b());
                qc3.c = new dz3(this, p8);
            }
            return;
        } else {
            oz4.j();
            qc3.a();
            p8.u(0);
            this.getMAdapter().notifyItemChanged(p9);
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setListener$lambda$1(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.script.ScriptDetailActivity p1)
    {
        p1.checkPermissions(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.script.ScriptDetailActivity p1)
    {
        p1.checkPermissions(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.script.ScriptDetailActivity p1, java.util.List p2)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = p1.getMAdapter();
        if (v0 != null) {
            p2.getClass();
            v0.setList(p2);
        }
        p1.updateStatus();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.script.ScriptDetailActivity p6, java.util.List p7)
    {
        com.yunke.module_db.bean.ScriptTagDbBean v0_0 = p6.getMScriptAdapter();
        long v1_0 = p6.dataSource;
        v0_0.getClass();
        v1_0.getClass();
        v0_0.d = v1_0;
        if (p6.dataSource != com.yunke.module_db.bean.DataSourceEnum.LOCAL) {
            kotlin.Unit v6_1 = p6.getMScriptAdapter();
            p7.getClass();
            v6_1.addData(p7);
        } else {
            if (!((java.util.Collection) p6.getMScriptAdapter().getList()).isEmpty()) {
                p6.getMScriptAdapter().getList().remove((p6.getMScriptAdapter().getList().size() - 1));
            }
            com.yunke.module_db.bean.ScriptTagDbBean v0_7 = p6.getMScriptAdapter();
            p7.getClass();
            v0_7.addData(p7);
            com.yunke.aioutbound.view.script.ScriptTagAdapter v7_1 = p6.getMScriptAdapter();
            if (v7_1 != null) {
                String v3 = p6.getString(com.yunke.lib_common.R$string.customer_script);
                v3.getClass();
                v7_1.addData(new com.yunke.module_db.bean.ScriptTagDbBean(-1, v3, System.currentTimeMillis()));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.script.ScriptDetailActivity p6, com.yunke.module_db.bean.ScriptListDbBean p7)
    {
        Integer v0_1 = com.yunke.module_db.bean.DataSourceEnum.LOCAL;
        if (p7.getDataSource() != v0_1.getType()) {
            p6.dataSource = com.yunke.module_db.bean.DataSourceEnum.SERVER;
            int v7_10 = p6.getToolBarView();
            if (v7_10 != 0) {
                v7_10.setSettingResource(0);
            }
            android.widget.Button v6_2 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) p6.viewBinding());
            if (v6_2 != null) {
                android.widget.Button v6_3 = v6_2.recordLayout;
                if (v6_3 != null) {
                    android.widget.Button v6_4 = v6_3.btAdd;
                    if (v6_4 != null) {
                        v6_4.setVisibility(8);
                    }
                }
            }
        } else {
            p6.dataSource = v0_1;
            if (p6.getMScriptAdapter().getList().isEmpty()) {
                int v7_6 = p6.getMScriptAdapter();
                String v3 = p6.getString(com.yunke.lib_common.R$string.customer_script);
                v3.getClass();
                v7_6.addData(new com.yunke.module_db.bean.ScriptTagDbBean(-1, v3, System.currentTimeMillis()));
            }
            int v7_7 = p6.getToolBarView();
            if (v7_7 != 0) {
                v7_7.setSettingResource(Integer.valueOf(com.yunke.module_base.R$mipmap.ic_title_delete));
            }
            android.widget.Button v6_6 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) p6.viewBinding());
            if (v6_6 != null) {
                android.widget.Button v6_7 = v6_6.recordLayout;
                if (v6_7 != null) {
                    android.widget.Button v6_8 = v6_7.btAdd;
                    if (v6_8 != null) {
                        v6_8.setVisibility(0);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.script.ScriptDetailActivity p1, o p2)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = p1.getMAdapter();
        if (v0 != null) {
            p2.getClass();
            v0.addData(p2);
        }
        p1.updateStatus();
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_name").postLiveData(Boolean.TRUE);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.script.ScriptDetailActivity p7, o p8)
    {
        java.util.Iterator v0_3 = ((Iterable) p7.getMAdapter().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        int v2_0 = 0;
        int v3_0 = 0;
        while (v0_1.hasNext()) {
            o v4_1 = v0_1.next();
            int v5 = (v2_0 + 1);
            if (v2_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            o v4_2 = ((o) v4_1);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_2, p8)) {
                v4_2.t(p8.f());
                v4_2.x(p8.h());
                v4_2.q(p8.b());
                v3_0 = v2_0;
            }
            v1_1.add(kotlin.Unit.INSTANCE);
            v2_0 = v5;
        }
        kotlin.Unit v7_1 = p7.getMAdapter();
        if (v7_1 != null) {
            v7_1.notifyItemChanged(v3_0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.script.ScriptDetailActivity p1, Integer p2)
    {
        java.util.List v0_0 = p1.getMAdapter();
        if (v0_0 != null) {
            java.util.List v0_1 = v0_0.getList();
            if (v0_1 != null) {
                p2.getClass();
                v0_1.remove(p2.intValue());
            }
        }
        kotlin.Unit v1_1 = p1.getMAdapter();
        if (v1_1 != null) {
            v1_1.notifyDataSetChanged();
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_name").postLiveData(Boolean.TRUE);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, Boolean p1)
    {
        p0.onFinish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.script.ScriptDetailActivity p8, o p9)
    {
        java.util.Iterator v0_3 = ((Iterable) p8.getMAdapter().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        int v2_0 = 0;
        int v3_0 = 0;
        while (v0_1.hasNext()) {
            o v4_1 = v0_1.next();
            int v5 = (v2_0 + 1);
            if (v2_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            o v4_2 = ((o) v4_1);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_2.f(), p9.f())) {
                v4_2.y(p9.j());
                v3_0 = v2_0;
            }
            v1_1.add(kotlin.Unit.INSTANCE);
            v2_0 = v5;
        }
        kotlin.Unit v8_1 = p8.getMAdapter();
        if (v8_1 != null) {
            v8_1.notifyItemChanged(v3_0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, Boolean p1)
    {
        p0.onFinish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.script.ScriptDetailActivity p7, com.yunke.module_db.bean.ScriptTagDbBean p8)
    {
        java.util.Iterator v0_3 = ((Iterable) p7.getMScriptAdapter().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            kotlin.Unit v2_2 = ((com.yunke.module_db.bean.ScriptTagDbBean) v0_1.next());
            if (p8.getId() == v2_2.getId()) {
                v2_2.setName(p8.getName());
            }
            v1_1.add(kotlin.Unit.INSTANCE);
        }
        p7.getMScriptAdapter().notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private final void showTips(String p3)
    {
        fz3 v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        String v1_3 = this.getString(com.yunke.lib_common.R$string.tip_title);
        v1_3.getClass();
        v0_6.setTitle(v1_3).setConfirm("不保存").setContent(p3).setOnClickListener(new fz3(this));
        return;
    }

    public static synthetic com.yunke.aioutbound.view.script.ScriptTagAdapter t(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.mScriptAdapter_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.script.ScriptDetailActivity p0)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setListener$lambda$0(p0);
    }

    private final void updateAIScriptName(com.yunke.module_db.bean.ScriptTagDbBean p3)
    {
        com.yunke.module_base.view.dialog.EditDialog v0_5 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
        iz3 v1_6 = this.getString(com.yunke.lib_common.R$string.update_script_name);
        v1_6.getClass();
        v0_5.setTitle(v1_6).setCountText(p3.getName()).setEditCount(12).setOnClickListener(new iz3(this, p3));
        return;
    }

    private final void updateStatus()
    {
        android.widget.FrameLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.FrameLayout v0_2 = v0_1.recordLayout;
            if (v0_2 != null) {
                android.widget.FrameLayout v0_3 = v0_2.flRecordLayout;
                if (v0_3 != null) {
                    boolean v1_1 = ((java.util.Collection) this.getMAdapter().getList());
                    int v2 = 0;
                    if ((v1_1) && (!v1_1.isEmpty())) {
                        android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
                        if (v4_2 != null) {
                            android.widget.TextView v4_3 = v4_2.recordLayout;
                            if (v4_3 != null) {
                                android.widget.TextView v4_4 = v4_3.tvTips;
                                if (v4_4 != null) {
                                    v4_4.setVisibility(0);
                                }
                            }
                        }
                        v2 = 8;
                    } else {
                        android.widget.TextView v4_6 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
                        if (v4_6 != null) {
                            android.widget.TextView v4_7 = v4_6.recordLayout;
                            if (v4_7 != null) {
                                android.widget.TextView v4_8 = v4_7.tvTips;
                                if (v4_8 != null) {
                                    v4_8.setVisibility(8);
                                }
                            }
                        }
                    }
                    v0_3.setVisibility(v2);
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, com.yunke.module_db.bean.ScriptTagDbBean p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.script.ScriptDetailActivity p0, com.yunke.module_db.bean.ScriptListDbBean p1)
    {
        return com.yunke.aioutbound.view.script.ScriptDetailActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.script.ScriptRecordAdapter(this, -1);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.recordLayout;
            if (v0_3 != null) {
                return v0_3.recyclerView;
            }
        }
        return 0;
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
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
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setAddResource(0);
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(0);
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_4 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1086324736);
        long v2_2 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v2_2 != 0) {
            long v2_3 = v2_2.recordLayout;
            if (v2_3 != 0) {
                long v2_4 = v2_3.recyclerView;
                if (v2_4 != 0) {
                    ee.x(v0_4, 0, v0_4, 0, v2_4);
                }
            }
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_6 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v0_6 != null) {
            com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_7 = v0_6.recordLayout;
            if (v0_7 != null) {
                com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_8 = v0_7.recyclerView;
                if (v0_8 != null) {
                    v0_8.setItemAnimator(0);
                }
            }
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_14;
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_10 = new yu1(this.getMAdapter());
        v0_10.d = new cs2(this, 28);
        long v2_9 = new androidx.recyclerview.widget.ItemTouchHelper(v0_10);
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_12 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v0_12 == null) {
            v0_14 = 0;
        } else {
            com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_13 = v0_12.recordLayout;
            if (v0_13 == null) {
            } else {
                v0_14 = v0_13.recyclerView;
            }
        }
        v2_9.attachToRecyclerView(v0_14);
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_16 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_16 != null) {
            v0_16.loadData(this.getContext());
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_18 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_18 != null) {
            v0_18.o = this.callType;
        }
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_20 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v0_20 != null) {
            com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_21 = v0_20.tagLayout;
            if (v0_21 != null) {
                v0_21.setVisibility(0);
            }
        }
        this.addScript();
        com.yunke.aioutbound.view.script.ScriptDetailViewModel v0_23 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_23 != null) {
            com.yunke.module_db.bean.ScriptGroupDbBean v10_1 = this.groupBean;
            v0_23.n = this.id;
            v0_23.l = v10_1;
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_23), kotlinx.coroutines.Dispatchers.getIO(), 0, new uz3(v0_23, v10_1, 0), 2, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        String v0_3;
        if (this.dataSource != com.yunke.module_db.bean.DataSourceEnum.LOCAL) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        if ((this.getMScriptAdapter().getList().size() != v0_3) || (this.getMAdapter().getList().size() != 0)) {
            if (this.getMScriptAdapter().getList().size() <= v0_3) {
                String v0_2 = this.getString(com.yunke.lib_common.R$string.please_add_script);
                v0_2.getClass();
                this.showTips(v0_2);
                return;
            } else {
                if (((java.util.Collection) this.getMAdapter().getList()).isEmpty()) {
                    String v0_9 = this.getString(com.yunke.lib_common.R$string.please_add_record);
                    v0_9.getClass();
                    this.showTips(v0_9);
                    return;
                } else {
                    this.onFinish();
                    return;
                }
            }
        } else {
            this.onFinish();
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((o) p3));
        return;
    }

    public void onItemClick(android.view.View p9, int p10, o p11)
    {
        p9.getClass();
        p11.getClass();
        int v9_5 = p9.getId();
        if (v9_5 != jo3.ibPlay) {
            if (v9_5 != jo3.tvDelete) {
                if (v9_5 != jo3.tvRecordingAgain) {
                    if (v9_5 == jo3.tvConvertText) {
                        if (!p11.m()) {
                            androidx.lifecycle.MutableLiveData v8_2 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
                            if (v8_2 != null) {
                                if (p11.j().length() <= 0) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new mz3(p11, v8_2, 0), 2, 0);
                                } else {
                                    p11.w(1);
                                    v8_2.g.postValue(p11);
                                    return;
                                }
                            }
                        } else {
                            p11.w(0);
                            this.getMAdapter().notifyItemChanged(p10);
                            return;
                        }
                    }
                } else {
                    this.checkPermissions(p11);
                    return;
                }
            } else {
                this.getMAdapter().removeData(p11);
                androidx.lifecycle.MutableLiveData v8_6 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
                if (v8_6 != null) {
                    try {
                        kotlin.Result.constructor-impl(kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_6), kotlinx.coroutines.Dispatchers.getIO(), 0, new pz3(p11, v8_6, 0), 2, 0));
                        return;
                    } catch (kotlinx.coroutines.CoroutineScope v0_4) {
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
                        return;
                    }
                }
            }
            return;
        } else {
            this.playRecord(p11, p10);
            return;
        }
    }

    public void onStop()
    {
        super.onStop();
        oz4.j();
        return;
    }

    public void setListener()
    {
        b0 v1_3;
        super.setListener();
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getOnBackPressedDispatcher();
        b0 v1_12 = new gq0(this, 2);
        v0_1.getClass();
        v0_1.b(v1_12);
        this.getMAdapter().setOnItemClickListener(this);
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        b0 v1_1 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        android.widget.TextView v3 = 0;
        if (v1_1 == null) {
            v1_3 = 0;
        } else {
            b0 v1_2 = v1_1.recordLayout;
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.btAdd;
            }
        }
        v0_0.setOnClickListener(v1_3, new bz3(this, 0));
        b0 v1_5 = ((com.yunke.aioutbound.databinding.ActivityScriptDetailBinding) this.viewBinding());
        if (v1_5 != null) {
            b0 v1_6 = v1_5.recordLayout;
            if (v1_6 != null) {
                v3 = v1_6.tvRecord;
            }
        }
        v0_0.setOnTouchListener(v3, new bz3(this, 2));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setSettingListener(new b0(this, 20));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_11 != null) {
            androidx.lifecycle.MutableLiveData v0_19 = v0_11.a;
            if (v0_19 != null) {
                v0_19.observe(this, new l32(28, new cz3(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_6.f;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(28, new cz3(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_10 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_10 != null) {
            androidx.lifecycle.MutableLiveData v0_12 = v0_10.j;
            if (v0_12 != null) {
                v0_12.observe(this, new l32(28, new cz3(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_14 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_14 != null) {
            androidx.lifecycle.MutableLiveData v0_15 = v0_14.b;
            if (v0_15 != null) {
                v0_15.observe(this, new l32(28, new cz3(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_17 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_17 != null) {
            androidx.lifecycle.MutableLiveData v0_18 = v0_17.c;
            if (v0_18 != null) {
                v0_18.observe(this, new l32(28, new cz3(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_21 != null) {
            androidx.lifecycle.MutableLiveData v0_22 = v0_21.d;
            if (v0_22 != null) {
                v0_22.observe(this, new l32(28, new cz3(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_24 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_24 != null) {
            androidx.lifecycle.MutableLiveData v0_25 = v0_24.e;
            if (v0_25 != null) {
                v0_25.observe(this, new l32(28, new cz3(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_27 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_27 != null) {
            androidx.lifecycle.MutableLiveData v0_28 = v0_27.g;
            if (v0_28 != null) {
                v0_28.observe(this, new l32(28, new cz3(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_0 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.h;
            if (v0_1 != null) {
                v0_1.observe(this, new l32(28, new cz3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.script.ScriptDetailViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.i;
            if (v0_4 != null) {
                v0_4.observe(this, new l32(28, new cz3(this, 1)));
            }
        }
        return;
    }
}
