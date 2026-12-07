package com.yunke.aioutbound.view.main.intention;
public final class IntentionActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public String callDateEnd;
    public String callDateStart;
    public int callSource;
    public java.util.ArrayList callStatusList;
    public int isAiAnswer;
    public String pageTitle;

    public IntentionActivity()
    {
        this.pageTitle = "";
        this.callDateStart = "";
        this.callDateEnd = "";
        this.isAiAnswer = -1;
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.main.intention.IntentionActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$runBleHealthCheckThenDial(com.yunke.aioutbound.view.main.intention.IntentionActivity p0, String p1, String p2)
    {
        p0.runBleHealthCheckThenDial(p1, p2);
        return;
    }

    public static final synthetic void access$showBleUnhealthyDialog(com.yunke.aioutbound.view.main.intention.IntentionActivity p0, com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p1, String p2)
    {
        p0.showBleUnhealthyDialog(p1, p2);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.intention.IntentionViewModel access$viewModel(com.yunke.aioutbound.view.main.intention.IntentionActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) p0.viewModel());
    }

    private final void getData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setMenuLayoutVisibility(8);
        }
        int v0_5 = this.pageTitle;
        int v2_1 = "";
        if (v0_5.length() == 0) {
            v0_5 = this.getIntent().getStringExtra("title");
            if (v0_5 == 0) {
                v0_5 = "";
            }
            if (v0_5.length() == 0) {
                v0_5 = this.getString(com.yunke.lib_common.R$string.intention_customer);
                v0_5.getClass();
            }
        }
        int v1_3 = this.getToolBarView();
        if (v1_3 != 0) {
            v1_3.setTitleText(v0_5);
        }
        int v0_10 = this.callStatusList;
        if (v0_10 == 0) {
            v0_10 = this.getIntent().getIntegerArrayListExtra("callStatusList");
        }
        int v1_0 = this.callDateStart;
        if (v1_0.length() == 0) {
            v1_0 = this.getIntent().getStringExtra("callDateStart");
            if (v1_0 == 0) {
                v1_0 = "";
            }
        }
        int v3_0 = this.callDateEnd;
        if (v3_0.length() == 0) {
            int v3_4 = this.getIntent().getStringExtra("callDateEnd");
            if (v3_4 != 0) {
                v2_1 = v3_4;
            }
            v3_0 = v2_1;
        }
        int v2_0;
        int v2_2 = this.callSource;
        int v4_0 = 0;
        if (v2_2 <= 0) {
            if (this.getIntent().hasExtra("callSource")) {
                int v2_6 = this.getIntent().getIntExtra("callSource", 0);
                int v5_3 = Integer.valueOf(v2_6);
                if (v2_6 > 0) {
                    v2_0 = v5_3;
                    int v7_0;
                    int v5_4 = this.isAiAnswer;
                    if ((v5_4 != 0) && (v5_4 != 1)) {
                        if (this.getIntent().hasExtra("isAiAnswer")) {
                            int v5_8 = this.getIntent().getIntExtra("isAiAnswer", -1);
                            v7_0 = Integer.valueOf(v5_8);
                            if ((v5_8 == 0) || (v5_8 == 1)) {
                                int v5_1 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
                                if (v5_1 != 0) {
                                    if (v1_0.length() == 0) {
                                        v1_0 = 0;
                                    }
                                    if (v3_0.length() == 0) {
                                        v3_0 = 0;
                                    }
                                    if (v2_0 == 0) {
                                        v2_0 = 0;
                                    } else {
                                        boolean v8_2 = v2_0.intValue();
                                        if ((v8_2 != 1) && (!com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(Integer.valueOf(v8_2)))) {
                                        }
                                    }
                                    v5_1.b = v0_10;
                                    if ((v1_0 == 0) || (kotlin.text.StringsKt.isBlank(v1_0))) {
                                        v1_0 = 0;
                                    }
                                    v5_1.c = v1_0;
                                    if ((v3_0 == 0) || (kotlin.text.StringsKt.isBlank(v3_0))) {
                                        v3_0 = 0;
                                    }
                                    v5_1.d = v3_0;
                                    if ((v2_0 == 0) || (v2_0.intValue() <= 0)) {
                                        v2_0 = 0;
                                    }
                                    v5_1.e = v2_0;
                                    if (v7_0 != 0) {
                                        int v0_6 = v7_0.intValue();
                                        if ((v0_6 == 0) || (v0_6 == 1)) {
                                            v4_0 = v7_0;
                                        }
                                    }
                                    v5_1.f = v4_0;
                                }
                                int v0_8 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
                                if (v0_8 != 0) {
                                    v0_8.loadData(this.getContext());
                                }
                                return;
                            }
                        }
                        v7_0 = 0;
                    } else {
                        v7_0 = Integer.valueOf(v5_4);
                    }
                }
            }
            v2_0 = 0;
        } else {
            v2_0 = Integer.valueOf(v2_2);
        }
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.intention.IntentionActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.intention.IntentionActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final int resolveCallSource()
    {
        boolean v0_0 = this.callSource;
        if (v0_0) {
            if (!this.getIntent().hasExtra("callSource")) {
                return 0;
            } else {
                return this.getIntent().getIntExtra("callSource", 0);
            }
        } else {
            return v0_0;
        }
    }

    private final void runBleHealthCheckThenDial(String p7, String p8)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ou1(this, p7, p8, 0), 3, 0);
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.intention.IntentionActivity p2, java.util.List p3)
    {
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) p2.viewModel());
        if ((v0_5 == null) || (v0_5.isRefresh() != 1)) {
            if ((p3 != 0) && ((((java.util.Collection) p3).isEmpty() ^ int v1_0) == 1)) {
                p2.getMAdapter().addData(p3);
            }
        } else {
            if ((p3 == 0) || ((((java.util.Collection) p3).isEmpty() ^ v1_0) != 1)) {
                p2.getMAdapter().clearAllData();
                com.yunke.module_base.view.adapter.BaseAdapter v2_3 = ((com.yunke.aioutbound.databinding.ActivityIntentionBinding) p2.viewBinding());
                if (v2_3 != null) {
                    com.yunke.module_base.view.adapter.BaseAdapter v2_4 = v2_3.tvNull;
                    if (v2_4 != null) {
                        v2_4.setVisibility(0);
                    }
                }
            } else {
                android.widget.TextView v0_10 = ((com.yunke.aioutbound.databinding.ActivityIntentionBinding) p2.viewBinding());
                if (v0_10 != null) {
                    android.widget.TextView v0_11 = v0_10.tvNull;
                    if (v0_11 != null) {
                        v0_11.setVisibility(8);
                    }
                }
                p2.getMAdapter().setList(p3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showBleUnhealthyDialog(com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p4, String p5)
    {
        pu1 v0_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.a, "外呼宝未连接")) {
            v0_1 = a65.a(p4.a, "，无法进行AI外呼，是否继续拨号？");
        } else {
            v0_1 = this.getString(com.yunke.lib_common.R$string.dial_ble_not_connected_message);
        }
        v0_1.getClass();
        int v1_3 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        String v2_2 = this.getString(com.yunke.lib_common.R$string.dial_hint);
        v2_2.getClass();
        v1_3.setTitle(v2_2).setContent(v0_1).setCancel(this.getString(com.yunke.lib_common.R$string.ble_cancel)).setConfirm(this.getString(com.yunke.lib_common.R$string.dial_continue)).setOnClickListener(new pu1(p4, p5));
        return;
    }

    private final void showOutbotUnmanagedDialDialog(String p3, String p4)
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        qu1 v1_10 = this.getString(com.yunke.lib_common.R$string.dial_hint);
        v1_10.getClass();
        v0_6.setTitle(v1_10).setContent(this.getString(com.yunke.lib_common.R$string.dial_unmanaged_message)).setCancel(this.getString(com.yunke.lib_common.R$string.dial_continue_dial)).setConfirm(this.getString(com.yunke.lib_common.R$string.dial_use_local_phone)).setOnClickListener(new qu1(this, p3, p4));
        return;
    }

    private final void startCallFromDialOrList(String p3, String p4)
    {
        boolean v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (v0_0.isNormalAppMode()) {
            if (!v0_0.isTutuMode()) {
                if (!tm2.g0()) {
                    if ((!s63.r()) || (tm2.Y(0))) {
                        this.runBleHealthCheckThenDial(p3, p4);
                        return;
                    } else {
                        this.showOutbotUnmanagedDialDialog(p3, p4);
                        return;
                    }
                } else {
                    boolean v0_5 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
                    if (v0_5) {
                        v0_5.c(this, p3, p4);
                    }
                }
            } else {
                boolean v0_7 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
                if (v0_7) {
                    v0_7.c(this, p3, p4);
                    return;
                }
            }
        } else {
            boolean v0_9 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
            if (v0_9) {
                v0_9.c(this, p3, p4);
                return;
            }
        }
        return;
    }

    private final void syncAdapterCallSource()
    {
        int v0_1;
        int v0_0 = this.getMAdapter();
        if (!(v0_0 instanceof com.yunke.aioutbound.view.main.intention.IntentionAdapter)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.intention.IntentionAdapter) v0_0);
        }
        if (v0_1 != 0) {
            v0_1.b = this.resolveCallSource();
            return;
        } else {
            return;
        }
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.intention.IntentionAdapter(this, this.resolveCallSource());
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityIntentionBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityIntentionBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        this.syncAdapterCallSource();
        this.getData();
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

    public void onItemClick(android.view.View p3, int p4, com.yunke.module_api.bean.PotentialCustomerBean p5)
    {
        p3.getClass();
        p5.getClass();
        int v0_0 = "";
        if (p3.getId() != jo3.ibCall) {
            com.alibaba.android.arouter.facade.Postcard v3_7 = p5.getCallStatus();
            com.alibaba.android.arouter.facade.Postcard v4_1 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus();
            if ((v3_7 == null) || (v3_7.intValue() != v4_1)) {
                com.alibaba.android.arouter.facade.Postcard v3_4 = new android.os.Bundle();
                com.alibaba.android.arouter.facade.Postcard v4_2 = p5.getTaskId();
                if (v4_2 == null) {
                    v4_2 = "";
                }
                v3_4.putString("taskId", v4_2);
                com.alibaba.android.arouter.facade.Postcard v4_3 = p5.getCellphone();
                if (v4_3 != null) {
                    v0_0 = v4_3;
                }
                v3_4.putString("phoneNumber", v0_0);
                com.alibaba.android.arouter.facade.Postcard v4_5 = p5.getCallId();
                int v0_1 = 0;
                if (v4_5 == null) {
                    v4_5 = p5.getId();
                    boolean v1_2 = p5.getTaskId();
                    if (((!v1_2) || (kotlin.text.StringsKt.isBlank(v1_2))) && (!kotlin.text.StringsKt.isBlank(v4_5))) {
                        v0_1 = v4_5;
                    }
                } else {
                    if (kotlin.text.StringsKt.isBlank(v4_5)) {
                        v4_5 = 0;
                    }
                    if (v4_5 != null) {
                    }
                }
                if ((v0_1 != 0) && (!kotlin.text.StringsKt.isBlank(v0_1))) {
                    v3_4.putString("callActionId", v0_1);
                }
                com.alibaba.android.arouter.facade.Postcard v4_11;
                com.alibaba.android.arouter.facade.Postcard v4_9 = p5.getCustomerName();
                if ((v4_9 == null) || (v4_9.length() <= 0)) {
                    v4_11 = p5.getCellphone();
                } else {
                    v4_11 = p5.getCustomerName();
                }
                v3_4.putString("title", tm2.L(v4_11));
                com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CallRecordActivity").with(v3_4).navigation(this);
                return;
            }
        } else {
            com.alibaba.android.arouter.facade.Postcard v3_1;
            com.alibaba.android.arouter.facade.Postcard v3_8 = p5.getCustomerName();
            if ((v3_8 == null) || (v3_8.length() <= 0)) {
                v3_1 = p5.getCellphone();
            } else {
                v3_1 = p5.getCustomerName();
            }
            com.yunke.lib_common.util.LogUtil.w("CallTaskQueue", "addTask  0000000  ");
            com.alibaba.android.arouter.facade.Postcard v4_17 = p5.getCellphone();
            if (v4_17 == null) {
                v4_17 = "";
            }
            com.alibaba.android.arouter.facade.Postcard v4_0 = kotlin.text.StringsKt.P(v4_17, " ", "");
            if (v4_0.length() != 0) {
                if (v3_1 == null) {
                    v3_1 = v4_0;
                }
                this.startCallFromDialOrList(v4_0, v3_1);
                return;
            }
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.PotentialCustomerBean) p3));
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        p3.getClass();
        super.onNewIntent(p3);
        this.setIntent(p3);
        this.pageTitle = "";
        this.callStatusList = 0;
        this.callDateStart = "";
        this.callDateEnd = "";
        this.callSource = 0;
        this.isAiAnswer = -1;
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        this.syncAdapterCallSource();
        this.getMAdapter().clearAllData();
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityIntentionBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.tvNull;
            if (v0_5 != null) {
                v0_5.setVisibility(8);
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = this.getRecyclerView();
        if (v0_6 != null) {
            v0_6.scrollToPosition(0);
        }
        this.getData();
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
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.intention.IntentionViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(11, new bv0(this, 18)));
            }
        }
        return;
    }
}
