package com.yunke.aioutbound.view.record.list;
public final class RecordListActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    private com.yunke.lib_call.window.CloneWindow mCloneWindow;
    private v04 scriptTypeEnum;
    public String type;

    public RecordListActivity()
    {
        this.type = "";
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic com.yunke.lib_call.window.CloneWindow access$getMCloneWindow$p(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return p0.mCloneWindow;
    }

    public static final synthetic v04 access$getScriptTypeEnum$p(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return p0.scriptTypeEnum;
    }

    public static final synthetic com.yunke.aioutbound.view.record.list.RecordListViewModel access$viewModel(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return ((com.yunke.aioutbound.view.record.list.RecordListViewModel) p0.viewModel());
    }

    private final void addRecord(o p3)
    {
        com.yunke.aioutbound.view.record.dialog.RecordDialog v0_1 = new com.yunke.aioutbound.view.record.dialog.RecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        v0_1.a = new is3(this, p3);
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

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.record.list.RecordListActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void playRecord(o p8, int p9)
    {
        if (!p8.l()) {
            is3 v9_10 = ((Iterable) this.getMAdapter().getList());
            int v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v9_10));
            is3 v9_1 = v9_10.iterator();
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
                qc3.c = new is3(this, p8);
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

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Float p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.record.list.RecordListActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.record.list.RecordListActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.record.list.RecordListActivity p1)
    {
        p1.checkPermissions(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.record.list.RecordListActivity p1)
    {
        p1.checkPermissions(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.record.list.RecordListActivity p1, java.util.List p2)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = p1.getMAdapter();
        if (v0 != null) {
            p2.getClass();
            v0.setList(p2);
        }
        p1.updateStatus();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.record.list.RecordListActivity p1, o p2)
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

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.record.list.RecordListActivity p7, o p8)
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

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.record.list.RecordListActivity p1, Integer p2)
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
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.record.list.RecordListActivity p8, o p9)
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

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.record.list.RecordListActivity p6, Float p7)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = p6.mCloneWindow;
        if ((v0_0 != null) && (!v0_0.isShowing())) {
            kotlinx.coroutines.CoroutineScope v0_6 = p6.mCloneWindow;
            if (v0_6 != null) {
                v0_6.show();
            }
        }
        kotlinx.coroutines.CoroutineScope v0_1 = (p7.floatValue() * 1120403456);
        int v1_1 = p6.mCloneWindow;
        if (v1_1 != 0) {
            v1_1.setProgress(((int) v0_1), 100);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7, 1065353216)) {
            int v7_3 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) p6.viewModel());
            if (v7_3 != 0) {
                kotlinx.coroutines.CoroutineScope v0_4 = androidx.lifecycle.ViewModelKt.getViewModelScope(v7_3);
                if (v0_4 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(v0_4, 0, 0, new js3(p6, 0), 3, 0);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setListener$lambda$1(p0);
    }

    private final void updateStatus()
    {
        android.widget.FrameLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.FrameLayout v0_2 = v0_1.flRecordLayout;
            if (v0_2 != null) {
                boolean v1_0 = ((java.util.Collection) this.getMAdapter().getList());
                int v2 = 0;
                if ((v1_0) && (!v1_0.isEmpty())) {
                    android.widget.Button v4_2 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
                    if (v4_2 != null) {
                        android.widget.Button v4_3 = v4_2.btAdd;
                        if (v4_3 != null) {
                            v4_3.setVisibility(0);
                        }
                    }
                    v2 = 8;
                } else {
                    android.widget.Button v4_5 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
                    if (v4_5 != null) {
                        android.widget.Button v4_6 = v4_5.btAdd;
                        if (v4_6 != null) {
                            v4_6.setVisibility(8);
                        }
                    }
                }
                v0_2.setVisibility(v2);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.record.list.RecordListActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.record.list.RecordListActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.record.list.RecordListActivity p0)
    {
        return com.yunke.aioutbound.view.record.list.RecordListActivity.setListener$lambda$0(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.record.list.RecordListAdapter(this, -1);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_0 = this.type;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.opening_vernacular_technique))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.default_reply_script))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.listen_friendly_script))) {
                    com.yunke.aioutbound.view.record.list.RecordListViewModel v0_9 = this.getToolBarView();
                    if (v0_9 != null) {
                        v0_9.setTitleText(this.type);
                    }
                } else {
                    this.scriptTypeEnum = v04.c;
                    com.yunke.aioutbound.view.record.list.RecordListViewModel v0_11 = this.getToolBarView();
                    if (v0_11 != null) {
                        String v1_7 = this.getString(com.yunke.lib_common.R$string.listen_friendly_script_title);
                        v1_7.getClass();
                        v0_11.setTitleText(v1_7);
                    }
                    androidx.lifecycle.MutableLiveData v2_6 = this.getToolBarView();
                    if (v2_6 != null) {
                        kotlinx.coroutines.CoroutineScope v3_2 = this.getString(com.yunke.lib_common.R$string.reset);
                        v3_2.getClass();
                        com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_6, v3_2, 0, 0, 6, 0);
                    }
                }
            } else {
                this.scriptTypeEnum = v04.b;
                com.yunke.aioutbound.view.record.list.RecordListViewModel v0_14 = this.getToolBarView();
                if (v0_14 != null) {
                    String v1_10 = this.getString(com.yunke.lib_common.R$string.record_default_reply);
                    v1_10.getClass();
                    v0_14.setTitleText(v1_10);
                }
            }
        } else {
            this.scriptTypeEnum = v04.a;
            com.yunke.aioutbound.view.record.list.RecordListViewModel v0_16 = this.getToolBarView();
            if (v0_16 != null) {
                String v1_13 = this.getString(com.yunke.lib_common.R$string.record_opening_remarks);
                v1_13.getClass();
                v0_16.setTitleText(v1_13);
            }
        }
        this.mCloneWindow = new com.yunke.lib_call.window.CloneWindow(this.getContext());
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_19 = this.getToolBarView();
        if (v0_19 != null) {
            v0_19.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_21 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1086324736);
        String v1_19 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        if (v1_19 != null) {
            String v1_20 = v1_19.recyclerView;
            if (v1_20 != null) {
                ee.x(v0_21, 0, v0_21, 0, v1_20);
            }
        }
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_23 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        if (v0_23 != null) {
            com.yunke.aioutbound.view.record.list.RecordListViewModel v0_24 = v0_23.recyclerView;
            if (v0_24 != null) {
                v0_24.setItemAnimator(0);
            }
        }
        new yu1(this.getMAdapter()).d = new cs1(this, 29);
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_3 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_3 != null) {
            v0_3.loadData(this.getContext());
        }
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_5 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.i = this.callType;
        }
        com.yunke.aioutbound.view.record.list.RecordListViewModel v0_7 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_7 != null) {
            v04 v9_1 = this.scriptTypeEnum;
            if (v9_1 != null) {
                v0_7.getShowLoading().postValue(0);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_7), kotlinx.coroutines.Dispatchers.getIO(), 0, new us3(v9_1, v0_7, 0), 2, 0);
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

    public void onDestroy()
    {
        oz4.h();
        super.onDestroy();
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
                            androidx.lifecycle.MutableLiveData v8_2 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
                            if (v8_2 != null) {
                                if (p11.j().length() <= 0) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ms3(v8_2, p11, 0), 2, 0);
                                } else {
                                    p11.w(1);
                                    v8_2.f.postValue(p11);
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
                androidx.lifecycle.MutableLiveData v8_6 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
                if (v8_6 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_6), kotlinx.coroutines.Dispatchers.getIO(), 0, new os3(v8_6, p11, 0), 2, 0);
                    return;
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
        b0 v1_0;
        super.setListener();
        this.getMAdapter().setOnItemClickListener(this);
        com.yunke.module_base.view.activity.view.AppToolBarView v0_2 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        b0 v1_8 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_8 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_8.btAdd;
        }
        v0_2.setOnClickListener(v1_0, new gs3(this, 0));
        b0 v1_2 = ((com.yunke.aioutbound.databinding.ActivityRecordListBinding) this.viewBinding());
        if (v1_2 != null) {
            v2_0 = v1_2.tvRecord;
        }
        v0_2.setOnTouchListener(v2_0, new gs3(this, 1));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new b0(this, 19));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new l32(25, new hs3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(25, new hs3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(25, new hs3(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(25, new hs3(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new l32(25, new hs3(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.f;
            if (v0_17 != null) {
                v0_17.observe(this, new l32(25, new hs3(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_20 = v0_19.g;
            if (v0_20 != null) {
                v0_20.observe(this, new l32(25, new hs3(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_22 = ((com.yunke.aioutbound.view.record.list.RecordListViewModel) this.viewModel());
        if (v0_22 != null) {
            androidx.lifecycle.MutableLiveData v0_23 = v0_22.h;
            if (v0_23 != null) {
                v0_23.observe(this, new l32(25, new hs3(this, 7)));
            }
        }
        return;
    }
}
