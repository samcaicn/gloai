package com.yunke.aioutbound.view.task;
public final class AITaskDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final long POST_RESUME_FALLBACK_DELAY_MS;
    private java.util.ArrayList callStatusList;
    private final Runnable immediateNextDialWatchdogRunnable;
    private volatile boolean immediateNextDialWatchdogScheduled;
    public boolean isAutoExecuteTask;
    private boolean isBaiRongJoinPreparing;
    private boolean isCheckOk;
    private boolean isEditStatus;
    private boolean isRefresh;
    private boolean isSelectAll;
    private boolean isStartAICall;
    private String keyword;
    private com.yunke.aioutbound.view.window.CheckListDialog mCheckListDialog;
    private com.yunke.aioutbound.view.task.ProgressDataAdapter mProgressAdapter;
    private ri4 mTaskDetailTagWindow;
    private boolean needRefreshListOnReturn;
    private com.yunke.aioutbound.dialog.NotInTakeoverTimeDialog notInTakeoverTimeDialog;
    private boolean notInTakeoverTipSuppressed;
    private boolean notInTakeoverWentToSettings;
    private java.util.ArrayList numberStatusList;
    private com.yunke.module_base.view.dialog.MessageDialog outbotUnhealthyDialog;
    private final Runnable resumeDialingFallbackRunnable;
    private volatile boolean resumeDialingFallbackScheduled;
    private final Runnable scheduleBottomBarTicker;
    private com.yunke.module_base.view.dialog.MessageDialog switchTaskConfirmDialog;
    private java.util.List tagList;
    private com.yunke.module_api.bean.TaskCallStatusEnum taskCallStatusEnum;
    private com.yunke.module_api.bean.TaskBean taskDetailBean;
    public String taskId;
    private java.util.ArrayList tipTypeList;
    public String titleStr;

    public AITaskDetailActivity()
    {
        this.titleStr = "";
        this.taskId = "";
        this.taskCallStatusEnum = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
        this.tagList = new java.util.ArrayList();
        this.tipTypeList = new java.util.ArrayList();
        this.callStatusList = new java.util.ArrayList();
        this.numberStatusList = new java.util.ArrayList();
        this.scheduleBottomBarTicker = new a0(this, 0);
        this.POST_RESUME_FALLBACK_DELAY_MS = 2000;
        this.resumeDialingFallbackRunnable = new s(this, 0);
        this.immediateNextDialWatchdogRunnable = new s(this, 1);
        this.isRefresh = 1;
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void B(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.requestDismissKeyguardIfLocked$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setPageStatus$lambda$0(p0);
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.handleDialBlocked$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$4(p0);
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic void I(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.immediateNextDialWatchdogRunnable$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit J(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$13(p0, p1);
    }

    public static synthetic kotlin.Unit K(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, long p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$18(p0, p1);
    }

    public static synthetic kotlin.Unit L(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit M(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$11(p0, p1);
    }

    public static synthetic kotlin.Unit N(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$25(p0, p1);
    }

    public static synthetic kotlin.Unit O(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$5(p0);
    }

    public static synthetic kotlin.Unit P(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.startAICall$lambda$0(p0);
    }

    public static synthetic kotlin.Unit Q(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, h1 p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$24(p0, p1);
    }

    public static synthetic kotlin.Unit R(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$21(p0, p1);
    }

    public static synthetic kotlin.Unit S(String p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$20(p0);
    }

    public static synthetic kotlin.Unit T(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskBean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit U(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$6(p0);
    }

    public static synthetic kotlin.Unit V(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.showNotInTakeoverTimeTip$lambda$0(p0);
    }

    public static synthetic kotlin.Unit W(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void X(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.resumeDialingFallbackRunnable$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit Y(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit Z(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit a0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$27(p0, p1);
    }

    public static final synthetic void access$doStartTask(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2, qx3 p3)
    {
        p0.doStartTask(p1, p2, p3);
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic com.yunke.module_api.bean.TaskBean access$getTaskDetailBean$p(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return p0.taskDetailBean;
    }

    public static final synthetic void access$handleDialBlocked(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked p1)
    {
        p0.handleDialBlocked(p1);
        return;
    }

    public static final synthetic boolean access$isScheduledTaskInExecutionWindowNow(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return p0.isScheduledTaskInExecutionWindowNow();
    }

    public static final synthetic boolean access$isScheduledTaskNow(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return p0.isScheduledTaskNow();
    }

    public static final synthetic void access$jumpToCallDetail(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        p0.jumpToCallDetail();
        return;
    }

    public static final synthetic void access$pauseRunningOrdinaryTaskBeforeSwitch(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        p0.pauseRunningOrdinaryTaskBeforeSwitch(p1);
        return;
    }

    public static final synthetic void access$setBottomLayout(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        p0.setBottomLayout();
        return;
    }

    public static final synthetic void access$showOutbotUnhealthyDialog(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p1)
    {
        p0.showOutbotUnhealthyDialog(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityTaskDetailBinding access$viewBinding(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.task.AITaskDetailViewModel access$viewModel(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p0.viewModel());
    }

    private final void applyPausedBottomState(String p7)
    {
        if (this.isStartAICall) {
            boolean v0_1;
            boolean v0_2 = this.taskDetailBean;
            int v1 = 1;
            if ((!v0_2) || (v0_2.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if ((!g2.o) || (!kotlin.jvm.internal.Intrinsics.areEqual(g2.i, this.taskId))) {
                v1 = 0;
            }
            if (((v0_1) || (v1 != 0)) && ((g2.o) || ((!g2.K()) && (g2.b.isEmpty())))) {
                int v3_5;
                boolean v0_7 = this.getTAG();
                v0_7.getClass();
                int v3_4 = this.taskDetailBean;
                if (v3_4 == 0) {
                    v3_5 = 0;
                } else {
                    v3_5 = Integer.valueOf(v3_4.isPaused());
                }
                StringBuilder v4_2 = new StringBuilder("任务处于暂停，底部按钮改为继续 source=");
                v4_2.append(p7);
                v4_2.append(" isPaused=");
                v4_2.append(v3_5);
                v4_2.append(" localPaused=");
                ec4.v(v4_2, v1, v0_7);
                this.isStartAICall = 0;
                return;
            }
        }
        return;
    }

    private final void applyTaskDetailInfo(com.yunke.module_api.bean.TaskBean p9)
    {
        kotlinx.coroutines.CoroutineScope v1_0;
        this.taskDetailBean = p9;
        boolean v0_7 = p9.getId();
        kotlinx.coroutines.CoroutineScope v1_6 = p9.getRedialCount();
        int v2_1 = 0;
        if (v1_6 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_6.intValue();
        }
        if ((v0_7) && (v0_7.length() != 0)) {
            int v3_2 = wy3.L;
            v3_2.getClass();
            v3_2.put(v0_7, Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(v1_0, 0)));
        }
        this.applyPausedBottomState("taskDetail");
        boolean v0_5 = p9.getTaskName();
        if ((v0_5) && (v0_5.length() > 0)) {
            boolean v0_8 = p9.getTaskName();
            if (!v0_8) {
                v0_8 = "";
            }
            this.titleStr = v0_8;
            boolean v0_9 = this.getToolBarView();
            if (v0_9) {
                v0_9.setTitleText(this.titleStr);
            }
        }
        kotlinx.coroutines.CoroutineScope v1_5 = com.yunke.module_api.bean.SwitchApiEnum.OPEN;
        if (p9.isScheduled() == v1_5.getType()) {
            this.setupScreenWakeIfScheduled();
            if ((p9.isScheduled() == v1_5.getType()) && (!wy3.F(Integer.valueOf(p9.getTaskStatus())))) {
                boolean v0_16;
                wy3.i0(p9);
                boolean v0_15 = wy3.i;
                if (!v0_15) {
                    v0_16 = 0;
                } else {
                    v0_16 = v0_15.getId();
                }
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_16, p9.getId())) && ((wy3.k) || ((g2.I()) || ((!g2.b.isEmpty()) || (g2.G()))))) {
                    v2_1 = 1;
                }
                boolean v0_23 = p9.getId();
                int v3_5 = p9.isPaused();
                int v9_9 = p9.getTaskStatus();
                ty3 v4_3 = wy3.h.size();
                boolean v0_24 = ec4.h("[定时调度] 详情页同步任务 tag=详情页加载定时任务 taskId=", v3_5, v0_23, " isPaused=", " status=");
                ax3.B(v0_24, v9_9, " cache=", v4_3, " sameTaskRunning=");
                ec4.v(v0_24, v2_1, "ScheduledTaskManage");
                if (v2_1 == 0) {
                    kotlinx.coroutines.BuildersKt.launch$default(wy3.c, 0, 0, new ty3("详情页加载定时任务", 0), 3, 0);
                } else {
                    com.yunke.lib_common.util.LogUtil.w("ScheduledTaskManage", "[定时调度] 详情页同步时任务已在执行/间隔倒计时中，跳过 checkAndExecute 避免重弹 A");
                }
            }
            int v9_4 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v9_4 != 0) {
                int v9_5 = v9_4.getRoot();
                if (v9_5 != 0) {
                    v9_5.removeCallbacks(this.scheduleBottomBarTicker);
                }
            }
            int v9_7 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v9_7 != 0) {
                int v9_8 = v9_7.getRoot();
                if (v9_8 != 0) {
                    v9_8.postDelayed(this.scheduleBottomBarTicker, 10000);
                }
            }
        }
        return;
    }

    private final void applyTurnScreenOnFlags()
    {
        try {
            this.setShowWhenLocked(1);
            this.setTurnScreenOn(1);
            return;
        } catch (String v0_1) {
            String v2_1 = this.getTAG();
            v2_1.getClass();
            ec4.w("applyTurnScreenOnFlags error: ", v0_1.getMessage(), v2_1);
            return;
        }
    }

    private final void autoExecuteTask()
    {
        if (this.isAutoExecuteTask) {
            this.isAutoExecuteTask = 0;
            if ((!this.isStartAICall) && (g2.b.isEmpty())) {
                String v1_1;
                String v0_1 = this.getTAG();
                v0_1.getClass();
                String v1_0 = this.taskDetailBean;
                if (v1_0 == null) {
                    v1_1 = 0;
                } else {
                    v1_1 = Integer.valueOf(v1_0.getTaskStatus());
                }
                String v2_1 = new StringBuilder("自动执行任务，任务列表点击进入 taskStatus=");
                v2_1.append(v1_1);
                com.yunke.lib_common.util.LogUtil.w(v0_1, v2_1.toString());
                com.yunke.aioutbound.view.task.AITaskDetailActivity.startTask$default(this, "任务列表自动执行进入详情页", 0, 0, 6, 0);
                return;
            } else {
                String v8_1 = this.getTAG();
                v8_1.getClass();
                s12.u("自动执行任务：已在拨打中，跳过本次自动开拨 taskId=", this.taskId, " queue=", g2.b.size(), v8_1);
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit b0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$15(p0, p1);
    }

    private final void bindCurrentTaskData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setTitleText(this.titleStr);
        }
        this.taskDetailBean = 0;
        this.taskCallStatusEnum = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
        this.isEditStatus = 0;
        this.isStartAICall = 0;
        this.keyword = 0;
        this.tipTypeList = new java.util.ArrayList();
        this.callStatusList = new java.util.ArrayList();
        this.numberStatusList = new java.util.ArrayList();
        this.getMAdapter().setList(kotlin.collections.CollectionsKt.emptyList());
        this.setCount(0);
        this.setBottomLayout();
        kotlinx.coroutines.CoroutineScope v1_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v1_2 != null) {
            v1_2.c(this.getContext(), this.taskId);
        }
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v7_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v7_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new q0(v7_2, 0), 2, 0);
        }
        return;
    }

    public static synthetic kotlin.Unit c0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$12(p0, p1);
    }

    private final void cancelImmediateNextDialWatchdog(String p3)
    {
        if (this.immediateNextDialWatchdogScheduled) {
            this.immediateNextDialWatchdogScheduled = 0;
            StringBuilder v0_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_5 != null) {
                StringBuilder v0_6 = v0_5.getRoot();
                if (v0_6 != null) {
                    v0_6.removeCallbacks(this.immediateNextDialWatchdogRunnable);
                }
            }
            String v2_1 = this.getTAG();
            v2_1.getClass();
            StringBuilder v0_2 = new StringBuilder("[详情页续拨看门狗] 取消已安排的看门狗 reason=");
            v0_2.append(p3);
            com.yunke.lib_common.util.LogUtil.w(v2_1, v0_2.toString());
            return;
        } else {
            return;
        }
    }

    private final void cancelPendingResumeDialingFallback(String p3)
    {
        if (this.resumeDialingFallbackScheduled) {
            this.resumeDialingFallbackScheduled = 0;
            StringBuilder v0_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_5 != null) {
                StringBuilder v0_6 = v0_5.getRoot();
                if (v0_6 != null) {
                    v0_6.removeCallbacks(this.resumeDialingFallbackRunnable);
                }
            }
            String v2_1 = this.getTAG();
            v2_1.getClass();
            StringBuilder v0_2 = new StringBuilder("[详情页回落接管] 取消已安排的回落兜底 reason=");
            v0_2.append(p3);
            com.yunke.lib_common.util.LogUtil.w(v2_1, v0_2.toString());
            return;
        } else {
            return;
        }
    }

    private final void checkPendingWxQueue()
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        com.yunke.module_api.bean.HangupTaskConfigBean v0_0 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
        kotlinx.coroutines.CoroutineScope v1_3 = v0_0.getType();
        boolean v3_0 = 0;
        if (v1_3 != v0_0.getType()) {
            v1_1 = 0;
        } else {
            kotlinx.coroutines.CoroutineScope v1_0 = tm2.o(v1_3, com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
            if (v1_0 == null) {
            } else {
                v1_1 = v1_0.getAfterTaskEnd();
            }
        }
        if (v1_1 == null) {
            kotlinx.coroutines.CoroutineScope v1_2 = v0_0.getType();
            if (v1_2 == v0_0.getType()) {
                com.yunke.module_api.bean.HangupTaskConfigBean v0_4 = tm2.o(v1_2, com.yunke.module_api.bean.HangupTaskEnum.WECOM.getType());
                if (v0_4 != null) {
                    v3_0 = v0_4.getAfterTaskEnd();
                }
            }
            if (!v3_0) {
                return;
            }
        }
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new w(this, 0), 3, 0);
        return;
    }

    public static synthetic kotlin.Unit d0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    private final String dialResumeBailReason()
    {
        if (this.isStartAICall) {
            if (!g2.b.isEmpty()) {
                if (!g2.K()) {
                    if (!g2.o) {
                        if (!af2.R()) {
                            if (!g2.I()) {
                                if (!wy3.k) {
                                    if (!g2.z) {
                                        return 0;
                                    } else {
                                        return "挂机弹屏已起来";
                                    }
                                } else {
                                    return "定时态由 ScheduledTaskManage 接管";
                                }
                            } else {
                                return "B 倒计时已在跑（其他链路已接管）";
                            }
                        } else {
                            return "分析/加微进行中（结束后由加微链路续拨）";
                        }
                    } else {
                        return "处于手动暂停态";
                    }
                } else {
                    return "已在拨号/通话中";
                }
            } else {
                return "任务队列已空";
            }
        } else {
            return "isStartAICall=false（任务已暂停/加微中/未开始）";
        }
    }

    private final void dismissNotInTakeoverTimeTipIfShowing()
    {
        String v0_0 = this.notInTakeoverTimeDialog;
        if ((v0_0 != null) && (v0_0.isShowing() == 1)) {
            String v0_4 = this.notInTakeoverTimeDialog;
            if (v0_4 != null) {
                v0_4.dismiss();
            }
            this.notInTakeoverTimeDialog = 0;
            this.notInTakeoverTipSuppressed = 0;
            String v0_2 = this.getTAG();
            v0_2.getClass();
            ec4.w("[接管时间提示] 已进入接管时间，自动关闭弹窗 taskId=", this.taskId, v0_2);
        }
        return;
    }

    private final void doStartTask(String p6, boolean p7, qx3 p8)
    {
        int v0_2 = new StringBuilder("手动开始外呼任务 msg=");
        v0_2.append(p6);
        hy.s(v0_2.toString(), 0);
        if ((this.isScheduledTaskNow()) && (wy3.V("detail_start_task"))) {
            com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_4 = this.getTAG();
            v6_4.getClass();
            s12.u("定时任务僵尸态已强制恢复，继续走时段内拨打 taskId=", this.taskId, " queue=", g2.b.size(), v6_4);
            this.isStartAICall = 1;
        }
        if (p7 == null) {
            com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_6 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
            if (v6_6 != null) {
                v6_6.e(this.taskId, new u(1, this, p8));
            }
            return;
        } else {
            this.startTask(p8);
            return;
        }
    }

    public static synthetic void doStartTask$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2, qx3 p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.doStartTask(p1, p2, p3);
        return;
    }

    private static final kotlin.Unit doStartTask$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, qx3 p1, boolean p2)
    {
        p0.startTask(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit e0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.showNotInTakeoverTimeTip$lambda$1(p0);
    }

    public static synthetic kotlin.Unit f0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.onItemClick$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit g0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_db.bean.CallRecordDbBean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$10(p0, p1);
    }

    private final void getDataList()
    {
        this.isRefresh = 1;
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v1_1 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v1_1 != null) {
            int v8_2;
            String v2 = this.keyword;
            java.util.ArrayList v3 = this.callStatusList;
            java.util.ArrayList v4 = this.tipTypeList;
            java.util.ArrayList v5 = this.numberStatusList;
            int v8_1 = this.taskDetailBean;
            if (v8_1 == 0) {
                v8_2 = 0;
            } else {
                v8_2 = v8_1.isScheduled();
            }
            v1_1.d(v2, v3, v4, v5, v8_2, 1);
        }
        return;
    }

    private final void getFilterList(com.yunke.module_api.bean.TaskCallStatusEnum p5, java.util.List p6)
    {
        if (this.isEditStatus) {
            this.setEditStatus(0);
        }
        java.util.ArrayList v0_1;
        this.resetSelect();
        java.util.ArrayList v0_18 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        android.widget.TextView v2_2 = 0;
        if (v0_18 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_18.tvAll;
        }
        java.util.ArrayList v0_9;
        this.setTabColor(v0_1, 0);
        java.util.ArrayList v0_4 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_4 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_4.tvNoDialed;
        }
        java.util.ArrayList v0_12;
        this.setTabColor(v0_9, 0);
        java.util.ArrayList v0_11 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_11 == null) {
            v0_12 = 0;
        } else {
            v0_12 = v0_11.tvCallMade;
        }
        this.setTabColor(v0_12, 0);
        this.callStatusList.clear();
        this.numberStatusList.clear();
        this.tipTypeList.clear();
        java.util.ArrayList v0_16 = 1;
        if ((p6 == null) || ((((java.util.Collection) p6).isEmpty() ^ v0_16) != v0_16)) {
            Integer v6_20 = this.mTaskDetailTagWindow;
            if (v6_20 != null) {
                v6_20.b();
            }
            if (p5 == null) {
                p5 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
            }
            this.taskCallStatusEnum = p5;
            java.util.ArrayList v5_9 = this.getString(com.yunke.lib_common.R$string.more);
            v5_9.getClass();
            this.setMoreText(v5_9);
            java.util.ArrayList v5_12 = v.$EnumSwitchMapping$1[this.taskCallStatusEnum.ordinal()];
            if (v5_12 == 1) {
                java.util.ArrayList v5_14 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v5_14 != null) {
                    v2_2 = v5_14.tvAll;
                }
                this.setTabColor(v2_2, 1);
            } else {
                if (v5_12 == 2) {
                    java.util.ArrayList v5_16 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                    if (v5_16 != null) {
                        v2_2 = v5_16.tvNoDialed;
                    }
                    this.setTabColor(v2_2, 1);
                    this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL.getStatus()));
                } else {
                    if (v5_12 == 3) {
                        java.util.ArrayList v5_19 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                        if (v5_19 != null) {
                            v2_2 = v5_19.tvCallMade;
                        }
                        this.setTabColor(v2_2, 1);
                        this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus()));
                        this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus()));
                        this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.RECEIVED_ALREADY.getStatus()));
                        this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_SUBMITTED.getStatus()));
                        this.callStatusList.add(Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.SUBMITTED.getStatus()));
                    }
                }
            }
        } else {
            this.setMoreText(((com.yunke.module_api.bean.SystemTagBean) p6.get(0)).getTagName());
            java.util.ArrayList v5_7 = ((Iterable) p6).iterator();
            while (v5_7.hasNext()) {
                Integer v6_13 = ((com.yunke.module_api.bean.SystemTagBean) v5_7.next());
                java.util.ArrayList v0_3 = v6_13.getType();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, this.getContext().getString(com.yunke.lib_common.R$string.dialing_status_text))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, this.getContext().getString(com.yunke.lib_common.R$string.number_status_text))) {
                        this.tipTypeList.add(Integer.valueOf(v6_13.getTagCode()));
                    } else {
                        this.numberStatusList.add(Integer.valueOf(v6_13.getTagCode()));
                    }
                } else {
                    this.callStatusList.add(Integer.valueOf(v6_13.getTagCode()));
                }
            }
        }
        this.getDataList();
        return;
    }

    public static synthetic void getFilterList$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskCallStatusEnum p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.getFilterList(p1, p2);
        return;
    }

    private final void getSubTask(String p7)
    {
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v6_2 != null) {
            p7.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new p0(v6_2, p7, 0), 2, 0);
        }
        return;
    }

    private final void giveUpCalling()
    {
        String v0_10 = ((Iterable) this.getMAdapter().getList());
        java.util.ArrayList v1_4 = new java.util.ArrayList();
        String v0_14 = v0_10.iterator();
        while (v0_14.hasNext()) {
            android.os.Bundle v2_4 = v0_14.next();
            if (((com.yunke.module_api.bean.TaskDetailBean) v2_4).isCheck()) {
                v1_4.add(v2_4);
            }
        }
        if (!v1_4.isEmpty()) {
            String v0_6;
            String v0_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_3 == null) {
                v0_6 = 0;
            } else {
                String v0_4 = v0_3.btCancel;
                if (v0_4 == null) {
                } else {
                    String v0_5 = v0_4.getText();
                    if (v0_5 == null) {
                    } else {
                        v0_6 = v0_5.toString();
                    }
                }
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_6, this.getString(com.yunke.lib_common.R$string.give_up_calling))) {
                String v0_9 = this.getContext();
                android.os.Bundle v2_3 = new android.os.Bundle();
                v2_3.putString("name", this.titleStr);
                v2_3.putString("taskCustomerList", com.yunke.lib_common.util.GSonUtil.toJson(v1_4));
                ee.z(v0_9, "/App/CreateTaskActivity", v2_3, v0_9);
                return;
            } else {
                String v0_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_4));
                String v3_7 = v1_4.size();
                com.yunke.aioutbound.view.task.AITaskDetailViewModel v5_0 = 0;
                while (v5_0 < v3_7) {
                    z0 v6_2 = v1_4.get(v5_0);
                    v5_0++;
                    v0_12.add(((com.yunke.module_api.bean.TaskDetailBean) v6_2).getId());
                }
                java.util.ArrayList v1_3 = new java.util.ArrayList(v0_12);
                com.yunke.aioutbound.view.task.AITaskDetailViewModel v5_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                if (v5_2 != null) {
                    com.yunke.module_api.bean.TaskCallStatusEnum v15_5 = com.yunke.module_api.bean.TaskCallStatusEnum.GIVE_UP_CALLING;
                    v15_5.getClass();
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v5_2, new z0("", v15_5, v1_3, 0), new h0(v5_2, 0), 0, 0, 0, 0, 0, 124, 0);
                }
            }
        } else {
            com.yunke.module_api.bean.TaskCallStatusEnum v15_7 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
            if (v15_7 != null) {
                com.yunke.module_api.bean.TaskCallStatusEnum v15_8 = v15_7.getToastLd();
                if (v15_8 != null) {
                    v15_8.postValue("请选择号码");
                    return;
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit h0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.stopTask$lambda$0(p0, p1, p2);
    }

    private final void handleDialBlocked(com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked p38)
    {
        com.yunke.module_base.view.activity.bean.TipMsgBean v2_17 = this.getTAG();
        v2_17.getClass();
        int v3_5 = p38.a;
        String v4_5 = p38.c;
        int v5_0 = p38.b;
        int v6_6 = this.taskId;
        int v7_0 = new StringBuilder("[开始拨打] 门禁拦截 reason=");
        v7_0.append(v3_5);
        v7_0.append(" msg=");
        v7_0.append(v5_0);
        v7_0.append(" taskId=");
        ec4.t(v7_0, v6_6, v2_17);
        switch (p38.a.ordinal()) {
            case 0:
                androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                if (v0_7 == null) {
                } else {
                    androidx.lifecycle.MutableLiveData v0_8 = v0_7.getToastLd();
                    if (v0_8 == null) {
                    } else {
                        if (v5_0 == 0) {
                            v5_0 = "Loading...";
                        }
                        v0_8.postValue(v5_0);
                    }
                }
                break;
            case 1:
                this.showNotInTakeoverTimeTip(0);
                return;
            case 2:
                String v1_12 = this.taskDetailBean;
                if ((v1_12 == null) || (v1_12.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                    String v1_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                    if (v1_2 == null) {
                    } else {
                        String v1_3 = v1_2.getTipMsgLd();
                        if (v1_3 == null) {
                        } else {
                            if (v5_0 == 0) {
                                v5_0 = this.getString(com.yunke.lib_common.R$string.task_scheduled_not_in_time_slot);
                                v5_0.getClass();
                            }
                            v1_3.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v5_0, 0, 0, 13, 0));
                            return;
                        }
                    }
                } else {
                    com.yunke.module_base.view.activity.bean.TipMsgBean v2_3;
                    String v1_5 = wy3.q(this.getContext(), this.taskDetailBean);
                    String v4_0 = this.taskDetailBean;
                    if (v4_0 == null) {
                        v2_3 = 0;
                    } else {
                        v2_3 = com.yunke.module_api.bean.TaskBean.copy$default(v4_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.TaskStatusEnum.START.getType(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073610751, 0);
                    }
                    String v4_1 = v2_3;
                    this.taskDetailBean = v4_1;
                    if (v4_1 != null) {
                        wy3.i0(com.yunke.module_api.bean.TaskBean.copy$default(v4_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.TaskStatusEnum.START.getType(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073610751, 0));
                        wy3.A = 0;
                        com.yunke.module_base.view.activity.bean.TipMsgBean v2_9 = v4_1.getId();
                        if (v2_9 != null) {
                            wy3.G.remove(v2_9);
                        }
                        ec4.w("[定时调度] 时段外继续已暂停任务，等待下一时段自动开始 taskId=", v4_1.getId(), "ScheduledTaskManage");
                    }
                    androidx.lifecycle.MutableLiveData v0_1 = this.setBottomLayout();
                    com.yunke.module_base.view.activity.bean.TipMsgBean v2_12 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) v0_1.viewModel());
                    if (v2_12 != null) {
                        v2_12.e(v0_1.taskId, new r(v0_1, 0));
                    }
                    String v1_7;
                    if (v1_5.length() <= 0) {
                        v1_7 = v0_1.getString(com.yunke.lib_common.R$string.task_scheduled_enabled_auto_run);
                    } else {
                        v1_7 = v0_1.getString(com.yunke.lib_common.R$string.scheduled_task_tips_s, new Object[] {v1_5}));
                    }
                    String v4_4 = v1_7;
                    v4_4.getClass();
                    androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) v0_1.viewModel());
                    if (v0_3 == null) {
                    } else {
                        androidx.lifecycle.MutableLiveData v0_4 = v0_3.getTipMsgLd();
                        if (v0_4 == null) {
                        } else {
                            v0_4.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v4_4, 0, 0, 13, 0));
                            return;
                        }
                    }
                }
            case 3:
                com.yunke.module_base.view.activity.bean.TipMsgBean v2_24 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                if (v2_24 == null) {
                } else {
                    com.yunke.module_base.view.activity.bean.TipMsgBean v2_25 = v2_24.getTipMsgLd();
                    if (v2_25 == null) {
                    } else {
                        if (v4_5 == null) {
                            v4_5 = this.getString(com.yunke.lib_common.R$string.ai_insufficient_computing_power);
                            v4_5.getClass();
                        }
                        v2_25.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(v4_5, p38.b, this.getString(com.yunke.lib_common.R$string.i_know), 0, 8, 0));
                        return;
                    }
                }
            case 4:
                androidx.lifecycle.MutableLiveData v0_11 = this.getContext();
                if (v5_0 == 0) {
                    v5_0 = "";
                }
                com.yunke.lib_common.util.ToastUtils.INSTANCE.show(v0_11, v5_0, 1);
                return;
            case 5:
                com.yunke.module_base.view.activity.bean.TipMsgBean v2_18 = p38.d;
                if (v2_18 == null) {
                    com.yunke.module_base.view.activity.bean.TipMsgBean v2_20 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                    if (v2_20 == null) {
                    } else {
                        com.yunke.module_base.view.activity.bean.TipMsgBean v2_21 = v2_20.getTipMsgLd();
                        if (v2_21 == null) {
                        } else {
                            if (v4_5 == null) {
                                v4_5 = this.getString(com.yunke.lib_common.R$string.dial_hint);
                                v4_5.getClass();
                            }
                            v2_21.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(v4_5, p38.b, this.getString(com.yunke.lib_common.R$string.i_know), 0, 8, 0));
                            return;
                        }
                    }
                } else {
                    this.showOutbotUnhealthyDialog(v2_18);
                    return;
                }
            case 6:
            case 7:
            case 8:
                if (v5_0 == 0) {
                } else {
                    androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                    if (v0_9 == null) {
                    } else {
                        androidx.lifecycle.MutableLiveData v0_10 = v0_9.getToastLd();
                        if (v0_10 == null) {
                        } else {
                            v0_10.postValue(v5_0);
                            return;
                        }
                    }
                }
            default:
                wq1.q();
                return;
        }
        return;
    }

    private static final kotlin.Unit handleDialBlocked$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p4, boolean p5)
    {
        long v0_0 = p4.getTAG();
        v0_0.getClass();
        s12.w("[开始拨打] 时段外继续已暂停的定时任务，复位 isPaused=0 ok=", " taskId=", p4.taskId, v0_0, p5);
        if (p5 != null) {
            wy3.X("详情页时段外继续");
        }
        p4.refreshTaskStatus("不在执行时段内，并且是暂停状态，改变状态", 500);
        return kotlin.Unit.INSTANCE;
    }

    private final void hideBottomView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0 = 0;
        this.setBottomNotification(0);
        this.updateRefreshBottomPadding(0);
        int v1_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_5 != 0) {
            int v1_6 = v1_5.bottomView;
            if ((v1_6 != 0) && (v1_6.getVisibility() == 8)) {
                return;
            }
        }
        int v1_2 = new com.yunke.lib_common.animation.AnimationUtil();
        int v2_1 = this.getContext();
        int v3_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v3_1 != 0) {
            v0 = v3_1.bottomView;
        }
        v1_2.startAnimation(v2_1, v0, com.yunke.module_base.R$anim.view_out_from_down, new x(this));
        return;
    }

    public static synthetic kotlin.Unit i0(com.yunke.module_api.bean.TaskDetailBean p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$22(p0);
    }

    private final long immediateNextDialWatchdogDelayMs()
    {
        return (Math.max(5000, tm2.m(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType())) + 11000);
    }

    private static final void immediateNextDialWatchdogRunnable$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p4)
    {
        p4.immediateNextDialWatchdogScheduled = 0;
        if ((!p4.isFinishing()) && (!p4.isDestroyed())) {
            String v1_0;
            if (g2.s) {
                v1_0 = p4.dialResumeBailReason();
            } else {
                v1_0 = "「立即拨下一通」已被正常消费（续拨链路已生效）";
            }
            if (v1_0 == null) {
                String v4_1 = p4.getTAG();
                v4_1.getClass();
                String v1_2 = g2.b.size();
                StringBuilder v2_1 = new StringBuilder("[详情页续拨看门狗] 「立即拨下一通」超时仍未被消费，判定续拨链路短路 → 详情页强制接管 queueSize=");
                v2_1.append(v1_2);
                com.yunke.lib_common.util.LogUtil.w(v4_1, v2_1.toString());
                g2.f0("AITaskDetailActivity 续拨看门狗接管", 0);
                g2.m("续拨看门狗接管，详情页接管 B 倒计时");
                g2.y("详情页续拨看门狗接管");
                return;
            } else {
                String v4_5 = p4.getTAG();
                v4_5.getClass();
                com.yunke.lib_common.util.LogUtil.w(v4_5, "[详情页续拨看门狗] 复判被拦，原因=".concat(v1_0));
                return;
            }
        } else {
            String v0_3 = p4.getTAG();
            v0_3.getClass();
            ec4.q("[详情页续拨看门狗] 到点但页面已结束，放弃 isFinishing=", p4.isFinishing(), " isDestroyed=", p4.isDestroyed(), v0_3);
            return;
        }
    }

    private final void initProgressAdapter()
    {
        this.mProgressAdapter = new com.yunke.aioutbound.view.task.ProgressDataAdapter(new xs3(this, 1));
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_1 = v0_4.pgRecyclerView;
            if (v0_1 != null) {
                v0_1.setAdapter(this.mProgressAdapter);
            }
        }
        return;
    }

    private final boolean interceptStartIfAnotherOrdinaryTaskRunning()
    {
        if (g2.G()) {
            int v0_3 = g2.E();
            if ((v0_3 != 0) && ((v0_3.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, this.taskId)))) {
                int v2_2 = g2.b;
                if (!v2_2.isEmpty()) {
                    if ((!g2.n) || (g2.K())) {
                        if (!wy3.k) {
                            String v1_1 = this.getTAG();
                            v1_1.getClass();
                            s12.y(qq0.m("[切换任务] 检测到普通任务正在执行 runningTaskId=", v0_3, " 当前taskId=", this.taskId, " name="), this.titleStr, "→ 弹窗确认", v1_1);
                            this.showSwitchTaskConfirmDialog(v0_3);
                            return 1;
                        } else {
                            String v1_3 = this.getTAG();
                            v1_3.getClass();
                            qq0.s("[切换任务] 定时任务执行中，禁止手动启动其他任务 runningTaskId=", v0_3, " 当前taskId=", this.taskId, v1_3);
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, com.yunke.lib_call.CallApp.INSTANCE.getContext(), this.getString(com.yunke.lib_common.R$string.task_scheduled_running_block_other), 0, 4, 0);
                            return 1;
                        }
                    } else {
                        StringBuilder v3_6 = this.getTAG();
                        v3_6.getClass();
                        int v12_1 = this.taskId;
                        int v2_4 = v2_2.size();
                        int v12_2 = qq0.m("[切换任务] 旧任务已停止，清理残留队列后放行 runningTaskId=", v0_3, " 当前taskId=", v12_1, " queue=");
                        v12_2.append(v2_4);
                        com.yunke.lib_common.util.LogUtil.w(v3_6, v12_2.toString());
                        g2.B("detail_stopped_task_stale_clear");
                        p70.u(0);
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    private final boolean isBaiRongTask(com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return p1.isBaiRongTask();
    }

    private final boolean isOutboundTaskRunning()
    {
        if ((!this.isStartAICall) && ((g2.b.isEmpty()) && (!g2.K()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean isScheduledTaskInExecutionWindowNow()
    {
        boolean v2_1 = this.taskDetailBean;
        if ((v2_1) && (v2_1.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
            return wy3.w(v2_1);
        } else {
            return 0;
        }
    }

    private final boolean isScheduledTaskNow()
    {
        int v2_1 = this.taskDetailBean;
        if ((v2_1 == 0) || (v2_1.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic kotlin.Unit j0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    private final void jumpToCallDetail()
    {
        android.content.Context v0 = this.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("taskId", this.taskId);
        ee.z(v0, "/App/TaskCallDetailActivity", v1_1, v0);
        return;
    }

    private final void jumpToCallRecordActivity(com.yunke.module_db.bean.CallRecordDbBean p6)
    {
        if (p6 != null) {
            this.needRefreshListOnReturn = 1;
            String v0_2 = p6.getCustomerName();
            if (v0_2.length() == 0) {
                v0_2 = p6.getPhone();
            }
            android.content.Context v5_1 = this.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putLong("id", p6.getId());
            v1_1.putString("title", tm2.L(v0_2));
            ee.z(v5_1, "/App/CallRecordActivity", v1_1, v5_1);
        }
        return;
    }

    private final void jumpToPContactsDetailsActivity(com.yunke.module_api.bean.TaskDetailBean p6)
    {
        if (!p6.isCustomer()) {
            android.os.Bundle v0_3 = this.getTAG();
            v0_3.getClass();
            qq0.s("跳转到通话列表 cellphone=", p6.getCellphone(), "   taskId=", p6.getTaskId(), v0_3);
            android.content.Context v5_1 = this.getContext();
            android.os.Bundle v0_2 = new android.os.Bundle();
            v0_2.putString("phoneNumber", p6.getCellphone());
            v0_2.putString("taskId", p6.getTaskId());
            ee.z(v5_1, "/App/CallDetailActivity", v0_2, v5_1);
            return;
        } else {
            android.content.Context v5_2 = this.getContext();
            String v6_3 = p6.getCellphone();
            v5_2.getClass();
            a75.n(v5_2, v6_3);
            return;
        }
    }

    public static synthetic kotlin.Unit k0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$14(p0, p1);
    }

    public static synthetic kotlin.Unit l0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$7(p0);
    }

    public static synthetic kotlin.Unit m0(String p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$19(p0);
    }

    private final void markDetailPausedLocally()
    {
        com.yunke.module_api.bean.TaskBean v1_1 = this.taskDetailBean;
        if (v1_1 != null) {
            v1_1.setPaused(com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType());
        }
        return;
    }

    private final void maybeResumeAfterReturningFromTakeoverSettings()
    {
        if (this.notInTakeoverWentToSettings) {
            com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_4 = this.taskDetailBean;
            if ((v0_4 == null) || (v0_4.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                this.notInTakeoverWentToSettings = 0;
                return;
            } else {
                if (tm2.Y(0)) {
                    if (!kotlin.text.StringsKt.isBlank(this.taskId)) {
                        this.notInTakeoverWentToSettings = 0;
                        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_6 = this.getTAG();
                        v0_6.getClass();
                        String v1_0 = this.taskId;
                        r v2_1 = new StringBuilder("[接管时间提示] 「去设置」回来且已开启接管时间 → 复位服务端 isPaused 并恢复 A 弹窗倒计时 taskId=");
                        v2_1.append(v1_0);
                        com.yunke.lib_common.util.LogUtil.w(v0_6, v2_1.toString());
                        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_8 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                        if (v0_8 != null) {
                            v0_8.e(this.taskId, new r(this, 26));
                        }
                    } else {
                        this.notInTakeoverWentToSettings = 0;
                        return;
                    }
                }
            }
        }
        return;
    }

    private static final kotlin.Unit maybeResumeAfterReturningFromTakeoverSettings$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, boolean p3)
    {
        int v0_0 = p2.taskDetailBean;
        if ((v0_0 != 0) && (v0_0.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
            if (p3 == null) {
                String v2_1 = p2.getTAG();
                v2_1.getClass();
                com.yunke.lib_common.util.LogUtil.w(v2_1, "[接管时间提示] 复位 isPaused=0 失败，A 弹窗倒计时无法恢复");
            } else {
                String v2_2 = p2.getTAG();
                v2_2.getClass();
                com.yunke.lib_common.util.LogUtil.w(v2_2, "[接管时间提示] 复位 isPaused=0 成功，刷新 ScheduledTaskManage 重启 A 弹窗倒计时");
                wy3.X("[接管时间提示] 复位");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, qx3 p1, boolean p2)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.doStartTask$lambda$0(p0, p1, p2);
    }

    private static final kotlin.Unit onItemClick$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p8, com.yunke.module_api.bean.TaskDetailBean p9)
    {
        p9.getClass();
        if (!p9.isBaiRongTask()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                ul.b();
                g2.j0(p9);
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v8_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p8.viewModel());
                if (v8_3 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_3), 0, 0, new n0(v8_3, p9, 0), 3, 0);
                }
                return kotlin.Unit.INSTANCE;
            }
        } else {
            kotlin.Unit v8_6 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p8.viewModel());
            if (v8_6 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_6), 0, 0, new m0(v8_6, p9, 0), 3, 0);
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$0(p0);
    }

    private final void pauseRunningOrdinaryTaskBeforeSwitch(String p1)
    {
        g2.o0("detail_switch_task_pause", 1);
        g2.B("detail_switch_task_clear");
        p70.u(0);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$16(p0, p1);
    }

    private final void refreshTaskStatus(String p12, long p13)
    {
        r0 v0_0 = this.getTAG();
        v0_0.getClass();
        qq0.s("刷新任务状态  请求任务详情和统计数据  taskId=", this.taskId, "  tag=", p12, v0_0);
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v3_0 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v3_0 != null) {
            String v4 = this.taskId;
            v4.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_0), kotlinx.coroutines.Dispatchers.getIO(), 0, new r0(p13, v3_0, v4, 0), 2, 0);
        }
        return;
    }

    public static synthetic void refreshTaskStatus$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        p0.refreshTaskStatus(p1, p2);
        return;
    }

    private final java.util.List removeBlack()
    {
        return g2.D(this.getMAdapter().getList());
    }

    private final void requestDismissKeyguardIfLocked()
    {
        android.view.View v0_6;
        android.view.View v0_3 = this.getSystemService("keyguard");
        if (!(v0_3 instanceof android.app.KeyguardManager)) {
            v0_6 = 0;
        } else {
            v0_6 = ((android.app.KeyguardManager) v0_3);
        }
        if ((v0_6 != null) && (v0_6.isKeyguardLocked() == 1)) {
            this.getWindow().getDecorView().post(new s(this, 2));
        }
        return;
    }

    private static final void requestDismissKeyguardIfLocked$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p4)
    {
        if ((!p4.isDestroyed()) && (!p4.isFinishing())) {
            int v0_1;
            int v0_4 = p4.getSystemService("keyguard");
            if (!(v0_4 instanceof android.app.KeyguardManager)) {
                v0_1 = 0;
            } else {
                v0_1 = ((android.app.KeyguardManager) v0_4);
            }
            if ((v0_1 != 0) && (v0_1.isKeyguardLocked() == 1)) {
                v0_1.requestDismissKeyguard(p4, 0);
            }
        }
        return;
    }

    private final void resetSelect()
    {
        this.isSelectAll = 0;
        java.util.Iterator v1_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_5 != null) {
            java.util.Iterator v1_6 = v1_5.cbSelect;
            if (v1_6 != null) {
                v1_6.setChecked(0);
            }
        }
        this.setCount(0);
        java.util.Iterator v1_3 = ((Iterable) this.getMAdapter().getList()).iterator();
        while (v1_3.hasNext()) {
            ((com.yunke.module_api.bean.TaskDetailBean) v1_3.next()).setCheck(0);
        }
        if (this.isEditStatus) {
            this.getMAdapter().notifyDataSetChanged();
        }
        return;
    }

    private final int resolveDisplayTaskStatus(int p1, int p2)
    {
        if ((p2 != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType()) || ((p1 != com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey()) && (p1 != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()))) {
            return p1;
        } else {
            return com.yunke.module_api.bean.TaskEnum.PAUSE.getKey();
        }
    }

    private static final void resumeDialingFallbackRunnable$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p4)
    {
        p4.resumeDialingFallbackScheduled = 0;
        if ((!p4.isFinishing()) && (!p4.isDestroyed())) {
            String v1_1 = p4.dialResumeBailReason();
            if (v1_1 == null) {
                if (!g2.s) {
                    v1_1 = 0;
                } else {
                    v1_1 = "已 arm「立即拨下一通」（挂机弹屏倒计时归零自动续拨链路在飞）";
                }
            }
            if (v1_1 == null) {
                String v4_1 = p4.getTAG();
                v4_1.getClass();
                String v1_3 = g2.b.size();
                StringBuilder v2_1 = new StringBuilder("[详情页回落接管] 延迟复判通过，启动 B 倒计时兜底 queueSize=");
                v2_1.append(v1_3);
                com.yunke.lib_common.util.LogUtil.w(v4_1, v2_1.toString());
                g2.f0("AITaskDetailActivity 回落接管", 0);
                g2.m("回落接管，详情页接管 B 倒计时");
                g2.y("详情页回落接管");
                return;
            } else {
                String v4_5 = p4.getTAG();
                v4_5.getClass();
                com.yunke.lib_common.util.LogUtil.w(v4_5, "[详情页回落接管] 延迟复判被拦，原因=".concat(v1_1));
                return;
            }
        } else {
            String v0_3 = p4.getTAG();
            v0_3.getClass();
            ec4.q("[详情页回落接管] 延迟到点但页面已结束，放弃 isFinishing=", p4.isFinishing(), " isDestroyed=", p4.isDestroyed(), v0_3);
            return;
        }
    }

    private final void runWithOutbotHealthGate(String p8, kotlin.jvm.functions.Function0 p9)
    {
        if ((com.yunke.lib_http.account.AccountManage.INSTANCE.isBluetoothMode()) && (!tm2.g0())) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new y(this, p9, p8, 0), 3, 0);
            return;
        } else {
            p9.invoke();
            return;
        }
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$17(p0, p1);
    }

    private final void scheduleImmediateNextDialWatchdog(String p5)
    {
        StringBuilder v0_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_3 != null) {
            StringBuilder v0_5 = v0_3.getRoot();
            if (v0_5 != null) {
                long v1 = this.immediateNextDialWatchdogDelayMs();
                v0_5.removeCallbacks(this.immediateNextDialWatchdogRunnable);
                v0_5.postDelayed(this.immediateNextDialWatchdogRunnable, v1);
                this.immediateNextDialWatchdogScheduled = 1;
                String v4_1 = this.getTAG();
                v4_1.getClass();
                StringBuilder v0_4 = new StringBuilder("[详情页续拨看门狗] source=");
                v0_4.append(p5);
                v0_4.append(" 安排 ");
                v0_4.append(v1);
                v0_4.append("ms 后复判续拨是否短路");
                com.yunke.lib_common.util.LogUtil.w(v4_1, v0_4.toString());
            }
        }
        return;
    }

    private final void setBottomLayout()
    {
        if (!this.isEditStatus) {
            int v0_2 = 0;
            this.setTopNotification(0);
            int v1_5 = this.taskDetailBean;
            if ((v1_5 == 0) || (v1_5.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                int v1_0 = this.taskDetailBean;
                if (v1_0 != 0) {
                    v0_2 = Integer.valueOf(v1_0.getTaskStatus());
                }
                int v1_2 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey();
                if ((v0_2 == 0) || (v0_2.intValue() != v1_2)) {
                    int v1_4 = com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey();
                    if ((v0_2 == 0) || (v0_2.intValue() != v1_4)) {
                        int v1_7 = com.yunke.module_api.bean.TaskEnum.PAUSE.getKey();
                        if ((v0_2 == 0) || (v0_2.intValue() != v1_7)) {
                            int v1_9 = com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey();
                            if ((v0_2 == 0) || (v0_2.intValue() != v1_9)) {
                                int v1_11 = com.yunke.module_api.bean.TaskEnum.EXPIRED.getKey();
                                if ((v0_2 == 0) || (v0_2.intValue() != v1_11)) {
                                    int v1_14 = com.yunke.module_api.bean.TaskEnum.TERMINATED.getKey();
                                    if ((v0_2 != 0) && (v0_2.intValue() == v1_14)) {
                                        this.hideBottomView();
                                    }
                                } else {
                                    this.hideBottomView();
                                    return;
                                }
                            } else {
                                this.hideBottomView();
                                return;
                            }
                        } else {
                            this.showBottomView();
                            this.setBottomStatus("PAUSE");
                            return;
                        }
                    } else {
                        this.showBottomView();
                        this.setBottomStatus("IN_PROGRESS");
                        return;
                    }
                } else {
                    this.showBottomView();
                    this.setBottomStatus("NOT_STARTED");
                    return;
                }
            } else {
                this.setScheduledBottomLayout();
                return;
            }
        }
        return;
    }

    private final void setBottomNotification(String p4)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvBottomNotification;
            if (v0_2 != null) {
                if ((p4 == 0) || (p4.length() <= 0)) {
                    int v3_1 = 8;
                } else {
                    android.widget.TextView v1_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                    if (v1_1 != null) {
                        android.widget.TextView v1_2 = v1_1.tvBottomNotification;
                        if (v1_2 != null) {
                            v1_2.setText(this.getString(com.yunke.lib_common.R$string.scheduled_task_bottom_tips_s, new Object[] {p4})));
                        }
                    }
                    int v3_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                    if (v3_3 != 0) {
                        int v3_4 = v3_3.tvBottomNotification;
                        if (v3_4 != 0) {
                            v3_4.setSelected(1);
                        }
                    }
                    v3_1 = 0;
                }
                v0_2.setVisibility(v3_1);
            }
        }
        return;
    }

    private final void setBottomStatus(String p4)
    {
        android.widget.TextView v0 = 0;
        if (!this.isScheduledTaskNow()) {
            if (!this.isStartAICall) {
                com.yunke.lib_common.text.TextViewUtil v4_46 = this.taskDetailBean;
                if ((v4_46 != null) && (v4_46.getTaskStatus() == com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey())) {
                    com.yunke.lib_common.text.TextViewUtil v4_11 = this.taskDetailBean;
                    if ((v4_11 == null) || (v4_11.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                        com.yunke.lib_common.text.TextViewUtil v4_36 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                        if (v4_36 != null) {
                            com.yunke.lib_common.text.TextViewUtil v4_37 = v4_36.tvTaskStart;
                            if (v4_37 != null) {
                                v4_37.setText(this.getString(com.yunke.lib_common.R$string.start_task));
                            }
                        }
                        com.yunke.lib_common.text.TextViewUtil v4_39 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                        if (v4_39 != null) {
                            com.yunke.lib_common.text.TextViewUtil v4_40 = v4_39.taskView;
                            if (v4_40 != null) {
                                v4_40.setBackgroundResource(co3.shape_task_bt_start);
                            }
                        }
                        com.yunke.lib_common.text.TextViewUtil v4_43 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                        if (v4_43 != null) {
                            com.yunke.lib_common.text.TextViewUtil v4_44 = v4_43.tvTaskStart;
                            if (v4_44 != null) {
                                v4_44.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.white));
                            }
                        }
                        int v1_29 = this.getContext();
                        int v3_12 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                        if (v3_12 != 0) {
                            v0 = v3_12.tvTaskStart;
                        }
                        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v1_29, v0, ep3.ic_task_start);
                        return;
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_48 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_48 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_49 = v4_48.taskView;
                    if (v4_49 != null) {
                        v4_49.setBackgroundResource(co3.shape_task_bt_resume);
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_51 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_51 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_52 = v4_51.tvTaskStart;
                    if (v4_52 != null) {
                        v4_52.setText(this.getString(com.yunke.lib_common.R$string.resume_task));
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_54 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_54 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_55 = v4_54.tvTaskStart;
                    if (v4_55 != null) {
                        v4_55.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                    }
                }
                int v1_35 = this.getContext();
                int v3_15 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v3_15 != 0) {
                    v0 = v3_15.tvTaskStart;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v1_35, v0, ep3.ic_task_resume);
                return;
            } else {
                com.yunke.lib_common.text.TextViewUtil v4_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_2 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_3 = v4_2.taskView;
                    if (v4_3 != null) {
                        v4_3.setBackgroundResource(co3.shape_task_bt_stop);
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_5 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_6 = v4_5.tvTaskStart;
                    if (v4_6 != null) {
                        v4_6.setText(this.getString(com.yunke.lib_common.R$string.stop_task));
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_8 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_8 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_9 = v4_8.tvTaskStart;
                    if (v4_9 != null) {
                        v4_9.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_FF8D00));
                    }
                }
                int v1_7 = this.getContext();
                int v3_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v3_3 != 0) {
                    v0 = v3_3.tvTaskStart;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v1_7, v0, ep3.ic_task_stop);
                return;
            }
        } else {
            com.yunke.lib_common.text.TextViewUtil v4_12 = this.taskDetailBean;
            if ((v4_12 == null) || (v4_12.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                com.yunke.lib_common.text.TextViewUtil v4_15 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_15 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_16 = v4_15.taskView;
                    if (v4_16 != null) {
                        v4_16.setBackgroundResource(co3.shape_task_bt_stop);
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_18 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_18 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_19 = v4_18.tvTaskStart;
                    if (v4_19 != null) {
                        v4_19.setText(this.getString(com.yunke.lib_common.R$string.stop_task));
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_22 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_22 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_23 = v4_22.tvTaskStart;
                    if (v4_23 != null) {
                        v4_23.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_FF8D00));
                    }
                }
                int v1_16 = this.getContext();
                int v3_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v3_6 != 0) {
                    v0 = v3_6.tvTaskStart;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v1_16, v0, ep3.ic_task_stop);
                return;
            } else {
                com.yunke.lib_common.text.TextViewUtil v4_26 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_26 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_27 = v4_26.taskView;
                    if (v4_27 != null) {
                        v4_27.setBackgroundResource(co3.shape_task_bt_resume);
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_29 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_29 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_30 = v4_29.tvTaskStart;
                    if (v4_30 != null) {
                        v4_30.setText(this.getString(com.yunke.lib_common.R$string.resume_task));
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v4_32 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v4_32 != null) {
                    com.yunke.lib_common.text.TextViewUtil v4_33 = v4_32.tvTaskStart;
                    if (v4_33 != null) {
                        v4_33.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                    }
                }
                int v1_23 = this.getContext();
                int v3_9 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v3_9 != 0) {
                    v0 = v3_9.tvTaskStart;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v1_23, v0, ep3.ic_task_resume);
                return;
            }
        }
    }

    private final void setCount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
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

    private final void setEditStatus(boolean p4)
    {
        this.isEditStatus = p4;
        if (!p4) {
            int v2_15 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v2_15 != 0) {
                int v2_16 = v2_15.tvEdit;
                if (v2_16 != 0) {
                    v2_16.setVisibility(8);
                }
            }
            int v2_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v2_2 != 0) {
                int v2_3 = v2_2.cancelLayout;
                if (v2_3 != 0) {
                    v2_3.setVisibility(8);
                }
            }
            android.widget.Button v0_17 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_17 != null) {
                android.widget.Button v0_18 = v0_17.ibEdit;
                if (v0_18 != null) {
                    v0_18.setVisibility(0);
                }
            }
            android.widget.Button v0_20 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_20 != null) {
                android.widget.Button v0_21 = v0_20.taskView;
                if (v0_21 != null) {
                    v0_21.setVisibility(0);
                }
            }
            this.setBottomLayout();
        } else {
            int v2_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v2_6 != 0) {
                int v2_7 = v2_6.bottomView;
                if (v2_7 != 0) {
                    v2_7.setVisibility(0);
                }
            }
            int v2_9 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v2_9 != 0) {
                int v2_10 = v2_9.tvEdit;
                if (v2_10 != 0) {
                    v2_10.setVisibility(0);
                }
            }
            int v2_12 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v2_12 != 0) {
                int v2_14 = v2_12.cancelLayout;
                if (v2_14 != 0) {
                    v2_14.setVisibility(0);
                }
            }
            int v1_12 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v1_12 != 0) {
                int v1_13 = v1_12.ibEdit;
                if (v1_13 != 0) {
                    v1_13.setVisibility(8);
                }
            }
            int v1_15 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v1_15 != 0) {
                int v1_16 = v1_15.taskView;
                if (v1_16 != 0) {
                    v1_16.setVisibility(8);
                }
            }
            android.widget.Button v0_22 = this.taskDetailBean;
            if ((v0_22 == null) || (v0_22.getTaskStatus() != com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey())) {
                android.widget.Button v0_24 = this.taskDetailBean;
                if ((v0_24 == null) || (v0_24.getTaskStatus() != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey())) {
                    android.widget.Button v0_26 = this.taskDetailBean;
                    if ((v0_26 != null) && (v0_26.getTaskStatus() == com.yunke.module_api.bean.TaskEnum.PAUSE.getKey())) {
                        if (this.taskCallStatusEnum == com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL) {
                            android.widget.Button v0_8 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                            if (v0_8 != null) {
                                android.widget.Button v0_9 = v0_8.btCancel;
                                if (v0_9 != null) {
                                    v0_9.setText(this.getString(com.yunke.lib_common.R$string.give_up_calling));
                                }
                            }
                            android.widget.Button v0_11 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                            if (v0_11 != null) {
                                android.widget.Button v0_12 = v0_11.btCancel;
                                if (v0_12 != null) {
                                    v0_12.setBackgroundResource(co3.shape_task_bt_cancel_bg);
                                }
                            }
                            android.widget.Button v0_14 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                            if (v0_14 == null) {
                                com.yunke.aioutbound.view.task.AITaskDetailAdapter v3_1 = this.getMAdapter();
                                v3_1.getClass();
                                com.yunke.aioutbound.view.task.AITaskDetailAdapter v3_2 = ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v3_1);
                                v3_2.b = p4;
                                v3_2.notifyDataSetChanged();
                                return;
                            } else {
                                android.widget.Button v0_15 = v0_14.btCancel;
                                if (v0_15 == null) {
                                    v3_1 = this.getMAdapter();
                                    v3_1.getClass();
                                    v3_2 = ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v3_1);
                                    v3_2.b = p4;
                                    v3_2.notifyDataSetChanged();
                                    return;
                                } else {
                                    v0_15.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_FF5D3F));
                                    v3_1 = this.getMAdapter();
                                    v3_1.getClass();
                                    v3_2 = ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v3_1);
                                    v3_2.b = p4;
                                    v3_2.notifyDataSetChanged();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            android.widget.Button v0_30 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_30 != null) {
                android.widget.Button v0_31 = v0_30.btCancel;
                if (v0_31 != null) {
                    v0_31.setText(this.getString(com.yunke.lib_common.R$string.create_new_task));
                }
            }
            android.widget.Button v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_2 != null) {
                android.widget.Button v0_3 = v0_2.btCancel;
                if (v0_3 != null) {
                    v0_3.setTextColor(fn0.a(this.getContext(), un3.white));
                }
            }
            android.widget.Button v0_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_5 != null) {
                android.widget.Button v0_6 = v0_5.btCancel;
                if (v0_6 != null) {
                    v0_6.setBackgroundResource(com.yunke.module_base.R$drawable.shape_dialog_bt_confirm_bg);
                }
            }
        }
        v3_1 = this.getMAdapter();
        v3_1.getClass();
        v3_2 = ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v3_1);
        v3_2.b = p4;
        v3_2.notifyDataSetChanged();
        return;
    }

    private final void setListData(java.util.List p3)
    {
        this.isRefresh = 0;
        com.yunke.module_base.view.adapter.BaseAdapter v0_3 = this.taskCallStatusEnum;
        // Both branches of the condition point to the same code.
        // if ((v0_3 != com.yunke.module_api.bean.TaskCallStatusEnum.ALL) && (v0_3 == com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL)) {
            com.yunke.module_base.view.adapter.BaseAdapter v0_4 = this.getMAdapter();
            v0_4.getClass();
            ((com.yunke.aioutbound.view.task.AITaskDetailAdapter) v0_4).getClass();
            this.getMAdapter().setList(p3);
            this.setPageStatus();
            return;
        // }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p1)
    {
        p1.setEditStatus(1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.AITaskDetailActivity p1)
    {
        p1.setEditStatus(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        p0.giveUpCalling();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.task.AITaskDetailActivity p12)
    {
        if (!p12.isScheduledTaskNow()) {
            if (!p12.isStartAICall) {
                com.yunke.aioutbound.view.task.AITaskDetailActivity.startTask$default(p12, "底部按钮手动开始", 0, 0, 6, 0);
            } else {
                com.yunke.aioutbound.view.task.AITaskDetailActivity.stopTask$default(p12, "底部按钮手动暂停", 0, 2, 0);
            }
        } else {
            boolean v0_1 = p12.taskDetailBean;
            if ((!v0_1) || (v0_1.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                com.yunke.aioutbound.view.task.AITaskDetailActivity.stopTask$default(p12, "底部按钮手动暂停", 0, 2, 0);
            } else {
                com.yunke.aioutbound.view.task.AITaskDetailActivity.startTask$default(p12, "底部按钮手动继续", 0, 0, 6, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.task.AITaskDetailActivity p3)
    {
        p3.isSelectAll = (p3.isSelectAll ^ 1);
        java.util.Iterator v0_11 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) p3.viewBinding());
        if (v0_11 != null) {
            java.util.Iterator v0_12 = v0_11.cbSelect;
            if (v0_12 != null) {
                v0_12.setChecked(p3.isSelectAll);
            }
        }
        java.util.Iterator v0_3;
        if (!p3.isSelectAll) {
            v0_3 = 0;
        } else {
            v0_3 = p3.getMAdapter().getList().size();
        }
        kotlin.Unit v3_1 = p3.setCount(v0_3);
        java.util.Iterator v0_9 = ((Iterable) v3_1.getMAdapter().getList()).iterator();
        while (v0_9.hasNext()) {
            ((com.yunke.module_api.bean.TaskDetailBean) v0_9.next()).setCheck(v3_1.isSelectAll);
        }
        v3_1.getMAdapter().notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.view.task.AITaskDetailActivity p6)
    {
        kotlin.Unit v6_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p6.viewModel());
        if (v6_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new o0(v6_3, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.aioutbound.view.task.AITaskDetailActivity p3)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.getFilterList$default(p3, com.yunke.module_api.bean.TaskCallStatusEnum.ALL, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$7(com.yunke.aioutbound.view.task.AITaskDetailActivity p3)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.getFilterList$default(p3, com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8(com.yunke.aioutbound.view.task.AITaskDetailActivity p3)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.getFilterList$default(p3, com.yunke.module_api.bean.TaskCallStatusEnum.CALL_MADE, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$9(com.yunke.aioutbound.view.task.AITaskDetailActivity p1)
    {
        p1.showPopupWindow(p1.getToolBarView());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p4, com.yunke.module_api.bean.TaskBean p5)
    {
        if (p5 != null) {
            p4 = p4.applyTaskDetailInfo(p5);
        }
        com.yunke.module_api.bean.TaskCallStatusEnum v5_5;
        com.yunke.module_api.bean.TaskCallStatusEnum v5_1 = p4.taskDetailBean;
        if (v5_1 == null) {
            v5_5 = 0;
        } else {
            v5_5 = Integer.valueOf(v5_1.getTaskStatus());
        }
        int v1_1;
        int v1_0 = p4.taskDetailBean;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = Integer.valueOf(v1_0.isPaused());
        }
        StringBuilder v2_1 = new StringBuilder("000    taskStatus=");
        v2_1.append(v5_5);
        v2_1.append("===");
        v2_1.append(v1_1);
        com.yunke.lib_common.util.LogUtil.i("taskDetailBeandddtaskStatus", v2_1.toString());
        kotlin.Unit v4_2 = p4.setTaskStatus().setBottomLayout();
        com.yunke.aioutbound.view.task.AITaskDetailActivity.getFilterList$default(v4_2, v4_2.taskCallStatusEnum, 0, 2, 0);
        v4_2.autoExecuteTask();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, java.util.List p3)
    {
        if (!p2.isRefresh) {
            if (p2.isEditStatus) {
                p2.isSelectAll = 0;
                android.widget.CheckBox v0_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) p2.viewBinding());
                if (v0_5 != null) {
                    android.widget.CheckBox v0_1 = v0_5.cbSelect;
                    if (v0_1 != null) {
                        v0_1.setChecked(p2.isSelectAll);
                    }
                }
            }
            com.yunke.module_base.view.adapter.BaseAdapter v2_1 = p2.getMAdapter();
            p3.getClass();
            v2_1.addData(p3);
        } else {
            p3.getClass();
            p2.setListData(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$10(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_db.bean.CallRecordDbBean p1)
    {
        p0.jumpToCallRecordActivity(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$11(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        p1.getClass();
        p0.getSubTask(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$12(com.yunke.aioutbound.view.task.AITaskDetailActivity p4, String p5)
    {
        p5.getClass();
        int v2_1 = 1;
        if (kotlin.text.StringsKt.q(p5, "系统下一通倒计时暂停") != 1) {
            v2_1 = 0;
        }
        boolean vtmp3 = kotlin.jvm.internal.Intrinsics.areEqual(g2.i, p4.taskId);
        if ((v2_1 == 0) || (!vtmp3)) {
            com.yunke.aioutbound.view.task.AITaskDetailActivity.stopAICall$default(p4, "收到广播 EVENT_STOP_TASK_CALL 来源=".concat(p5), 0, 2, 0);
        } else {
            p4.markDetailPausedLocally().stopAICall("收到广播 EVENT_STOP_TASK_CALL 来源=".concat(p5), 0).setTaskStatus().setBottomLayout().refreshTaskStatus("系统下一通倒计时暂停同步", 300);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$13(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, boolean p3)
    {
        if ((p3 != 1) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.taskId, g2.E()))) {
            p2.isBaiRongJoinPreparing = 0;
            p2.dismissLoading();
        } else {
            p2.isBaiRongJoinPreparing = 1;
            p2.showLoading("Loading...");
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$14(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        p0.isStartAICall = 1;
        p0.setBottomLayout();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$15(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, String p3)
    {
        p3.getClass();
        if (kotlin.jvm.internal.Intrinsics.areEqual(p3, p2.taskId)) {
            int v3_5 = p2.taskDetailBean;
            if ((v3_5 == 0) || (v3_5.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                return kotlin.Unit.INSTANCE;
            } else {
                if (!p2.notInTakeoverTipSuppressed) {
                    com.yunke.aioutbound.view.task.AITaskDetailActivity.showNotInTakeoverTimeTip$default(p2, 0, 1, 0);
                    return kotlin.Unit.INSTANCE;
                } else {
                    int v3_3 = p2.getTAG();
                    v3_3.getClass();
                    ec4.w("[接管时间提示] 已弹过且仍不在接管时间，抑制重复弹窗 taskId=", p2.taskId, v3_3);
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$16(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        p0.dismissNotInTakeoverTimeTipIfShowing();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$17(com.yunke.aioutbound.view.task.AITaskDetailActivity p3, String p4)
    {
        p4.getClass();
        if (p4.length() != 0) {
            android.content.Intent v0_4 = p3.getTAG();
            v0_4.getClass();
            String v1_5 = new StringBuilder("收到 EVENT_SHOW_WX_QUEUE taskId=");
            v1_5.append(p4);
            v1_5.append(" → 跳转 WxQueueActivity");
            com.yunke.lib_common.util.LogUtil.w(v0_4, v1_5.toString());
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.clearStickyData("event_show_wx_queue");
            android.content.Intent v0_3 = new android.content.Intent(p3, com.yunke.aioutbound.view.wxqueue.WxQueueActivity);
            v0_3.putExtra("taskId", p4);
            p3.startActivity(v0_3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$18(com.yunke.aioutbound.view.task.AITaskDetailActivity p8, long p9)
    {
        String v0_0 = p8.getTAG();
        v0_0.getClass();
        java.util.concurrent.CopyOnWriteArrayList v1 = g2.b;
        String v2_2 = v1.size();
        String v3_2 = g2.K();
        boolean v5 = p8.isStartAICall;
        String v2_0 = ec4.e(v2_2, p9, "[挂机弹屏退出接管] 收到通知 remainMillis=", " queue=");
        v2_0.append(" dialingOrInCall=");
        v2_0.append(v3_2);
        v2_0.append(" isManualPaused=");
        v2_0.append(g2.o);
        v2_0.append(" isStartAICall=");
        v2_0.append(v5);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v2_0.toString());
        if (!v1.isEmpty()) {
            if (!g2.K()) {
                if (!g2.o) {
                    p8.isStartAICall = 1;
                    g2.m("挂机弹屏退出，详情页接管 B 倒计时");
                    if (p9 >= 0) {
                        g2.x(p9, s12.e(p9, "挂机弹屏退出 → 详情页 B 倒计时（剩余 ", "ms）"));
                    } else {
                        g2.y("挂机弹屏退出 → 详情页 B 倒计时（完整 dialTime）");
                    }
                    com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$18$0();
                    return kotlin.Unit.INSTANCE;
                } else {
                    kotlin.Unit v8_7 = p8.getTAG();
                    v8_7.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v8_7, "[挂机弹屏退出接管] 已手动暂停，忽略事件");
                    com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$18$0();
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                kotlin.Unit v8_9 = p8.getTAG();
                v8_9.getClass();
                com.yunke.lib_common.util.LogUtil.w(v8_9, "[挂机弹屏退出接管] 当前仍在拨号/通话中，由原续拨链路处理，不重复启动");
                com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$18$0();
                return kotlin.Unit.INSTANCE;
            }
        } else {
            kotlin.Unit v8_11 = p8.getTAG();
            v8_11.getClass();
            com.yunke.lib_common.util.LogUtil.w(v8_11, "[挂机弹屏退出接管] 队列已空，无需启动 B 倒计时");
            com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$18$0();
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$18$0()
    {
        g2.f0("AITaskDetailActivity 接管/拦截", 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$19(String p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, java.util.List p3)
    {
        if ((p3 != null) && ((((java.util.Collection) p3).isEmpty() ^ 1) == 1)) {
            p2.tagList.clear();
            p2.tagList.addAll(((java.util.Collection) p3));
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$20(String p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$21(com.yunke.aioutbound.view.task.AITaskDetailActivity p8, com.yunke.module_api.bean.TaskDetailBean p9)
    {
        int v0_7 = ((Iterable) p8.getMAdapter().getList());
        String v1_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_7));
        int v0_1 = v0_7.iterator();
        String v2_0 = -1;
        int v3_0 = 0;
        while (v0_1.hasNext()) {
            com.yunke.module_api.bean.TaskDetailBean v4_1 = v0_1.next();
            int v5 = (v3_0 + 1);
            if (v3_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            com.yunke.module_api.bean.TaskDetailBean v4_2 = ((com.yunke.module_api.bean.TaskDetailBean) v4_1);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_2.getId(), p9.getId())) {
                p9.setCustomerSource(v4_2.getCustomerSource());
                v2_0 = v3_0;
            }
            v1_4.add(kotlin.Unit.INSTANCE);
            v3_0 = v5;
        }
        int v0_2 = p8.getTAG();
        v0_2.getClass();
        String v1_1 = new StringBuilder("更新子任务状态： currPosition=");
        v1_1.append(v2_0);
        v1_1.append("     ");
        v1_1.append(p9);
        com.yunke.lib_common.util.LogUtil.w(v0_2, v1_1.toString());
        if ((v2_0 >= null) && (v2_0 < p8.getMAdapter().getList().size())) {
            p8.getMAdapter().setData(v2_0, p9);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$22(com.yunke.module_api.bean.TaskDetailBean p1)
    {
        Class vtmp1 = p1.getClass();
        g2.j0(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$23(boolean p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$24(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, h1 p3)
    {
        p3.getClass();
        if ((!p2.isFinishing()) && (!p2.isDestroyed())) {
            if (p3.a) {
                String v0_5 = p3.d;
                if ((v0_5 == null) && (!p3.e)) {
                    p2.isStartAICall = 1;
                    p2 = p2.setBottomStatus("startAICall");
                } else {
                    p2.isStartAICall = 0;
                    if ((!p3.c) && (v0_5 != null)) {
                        androidx.lifecycle.MutableLiveData v3_5 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p2.viewModel());
                        if (v3_5 != null) {
                            androidx.lifecycle.MutableLiveData v3_6 = v3_5.getToastLd();
                            if (v3_6 != null) {
                                v3_6.postValue(p2.getString(com.yunke.lib_common.R$string.task_risk_number_cannot_dial));
                            }
                        }
                    }
                    p2 = p2.setBottomStatus("dial_first_empty");
                }
            }
            p2.setBottomLayout();
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$25(com.yunke.aioutbound.view.task.AITaskDetailActivity p1, String p2)
    {
        p2.getClass();
        p1.stopTask(p2, 1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$26(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        p0.setTopNotification(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$27(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        p0.setBottomNotification(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.task.AITaskDetailActivity p1, java.util.List p2)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = p1.getMAdapter();
        p2.getClass();
        v0.setList(p2);
        p1.setPageStatus();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.task.AITaskDetailActivity p2, Integer p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) p2.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTotalCount;
            if (v0_2 != null) {
                v0_2.setText(p2.getContext().getString(com.yunke.lib_common.R$string.task_count_s, new Object[] {String.valueOf(p3)})));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            if (p0.isEditStatus) {
                p0 = p0.setEditStatus(0);
            }
            p0.getDataList();
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("任务详情");
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvUpdateTime;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.setProgressData(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.task.AITaskDetailActivity p11, boolean p12)
    {
        boolean v12_7 = g2.b.size();
        String v0_9 = p11.getTAG();
        v0_9.getClass();
        String v1_7 = new StringBuilder("收到广播 更新列表状态  size=");
        v1_7.append(v12_7);
        com.yunke.lib_common.util.LogUtil.w(v0_9, v1_7.toString());
        String v0_7 = 0;
        String v1_5 = p70.j(0);
        if (v1_5 != null) {
            v0_7 = v1_5.getId();
        }
        boolean v2_0 = 0;
        if ((v0_7 != null) && (v0_7.length() != 0)) {
            long v4_7;
            long v4_5 = ((Iterable) p11.getMAdapter().getList());
            if ((!(v4_5 instanceof java.util.Collection)) || (!((java.util.Collection) v4_5).isEmpty())) {
                long v4_6 = v4_5.iterator();
                while (v4_6.hasNext()) {
                    boolean v5_6 = ((com.yunke.module_api.bean.TaskDetailBean) v4_6.next());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_6.getId(), v0_7)) {
                        String v6_4 = v1_5.getCellphone();
                        if ((v6_4 != null) && (v6_4.length() != 0)) {
                            String v6_6 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.normalizePhone(v5_6.getCellphone()), v6_6.normalizePhone(v1_5.getCellphone()))) {
                            }
                        }
                    }
                    v4_7 = 1;
                }
                v4_7 = 0;
            }
            boolean v5_10 = p11.getTAG();
            v5_10.getClass();
            ec4.v(qq0.m("更新当前状态 phone=", p70.i(), " subTaskId=", v0_7, " inList="), v4_7, v5_10);
            boolean v5_11 = p11.taskDetailBean;
            if ((v5_11) && (v5_11.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                boolean v5_13 = p11.getTAG();
                v5_13.getClass();
                String v6_12 = p11.taskId;
                String v7_3 = v1_5.getCustomerName();
                String v1_8 = v1_5.getCellphone();
                String v6_0 = qq0.m("[定时任务执行] 当前拨打 taskId=", v6_12, " subTaskId=", v0_7, " name=");
                qq0.x(v6_0, v7_3, " phone=", v1_8, " queue=");
                ec4.r(v6_0, v12_7, v5_13);
            }
            if (v4_7 != 0) {
                p11 = p11.getSubTask(v0_7);
            }
        }
        if ((g2.o) && (kotlin.jvm.internal.Intrinsics.areEqual(g2.i, p11.taskId))) {
            void v11_1 = p11.applyPausedBottomState("EVENT_REFRESH_TASK_DETAIL_LIST");
            String v0_4 = v11_1.taskDetailBean;
            if ((v0_4 == null) || (v0_4.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                v11_1 = v11_1.markDetailPausedLocally().setTaskStatus().setBottomLayout();
            }
            p11 = v11_1.refreshTaskStatus("暂停态刷新详情", 200);
        }
        if (!v12_7) {
            if (!g2.F) {
                boolean v12_2 = g2.O;
                if ((!v12_2) || (v12_2.isActive() != 1)) {
                    if (g2.O()) {
                        v2_0 = g2.M;
                    } else {
                        v2_0 = (g2.E ^ 1);
                    }
                }
            }
            if (v2_0) {
                boolean v12_6 = p11.getTAG();
                v12_6.getClass();
                ec4.w("[开始拨打] 队列已空且无更多可拉 → 判定打完，刷新未拨打列表 taskId=", p11.taskId, v12_6);
                com.yunke.aioutbound.view.task.AITaskDetailActivity.refreshTaskStatus$default(p11, "打完了，更新任务信息", 0, 2, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, com.yunke.module_api.bean.TaskDetailBean p1)
    {
        p1.getClass();
        p0.jumpToPContactsDetailsActivity(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setMoreText(String p4)
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvMore;
            if (v0_3 != null) {
                v0_3.setText(p4);
            }
        }
        android.widget.TextView v0_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, this.getString(com.yunke.lib_common.R$string.more))) {
            com.yunke.lib_common.text.TextViewUtil v4_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v4_3 != null) {
                com.yunke.lib_common.text.TextViewUtil v4_4 = v4_3.moreView;
                if (v4_4 != null) {
                    v4_4.setBackgroundResource(co3.shape_task_tab_tv_bg_p);
                }
            }
            com.yunke.lib_common.text.TextViewUtil v4_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v4_6 != null) {
                com.yunke.lib_common.text.TextViewUtil v4_7 = v4_6.tvMore;
                if (v4_7 != null) {
                    v4_7.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                }
            }
            int v1_3 = this.getContext();
            int v3_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v3_2 != 0) {
                v0_1 = v3_2.tvMore;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v1_3, v0_1, ep3.ic_task_list_up);
            return;
        } else {
            com.yunke.lib_common.text.TextViewUtil v4_10 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v4_10 != null) {
                com.yunke.lib_common.text.TextViewUtil v4_11 = v4_10.moreView;
                if (v4_11 != null) {
                    v4_11.setBackgroundResource(co3.shape_task_tab_tv_bg_n);
                }
            }
            com.yunke.lib_common.text.TextViewUtil v4_13 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v4_13 != null) {
                com.yunke.lib_common.text.TextViewUtil v4_14 = v4_13.tvMore;
                if (v4_14 != null) {
                    v4_14.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_687C99));
                }
            }
            int v1_7 = this.getContext();
            int v3_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v3_5 != 0) {
                v0_1 = v3_5.tvMore;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v1_7, v0_1, ep3.ic_task_list_down);
            return;
        }
    }

    private final void setPageStatus()
    {
        if (((java.util.Collection) this.getMAdapter().getList()).isEmpty()) {
            this.hideBottomView();
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.nullLayout;
                if (v0_3 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_4 = v0_3.tvNullTips;
                    if (v0_4 != null) {
                        v0_4.setText(this.getString(com.yunke.lib_common.R$string.no_filtering_data_available_at_the_moment));
                    }
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_6 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.nullLayout;
                if (v0_7 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_8 = v0_7.btAdd;
                    if (v0_8 != null) {
                        v0_8.setText(this.getString(com.yunke.lib_common.R$string.refresh));
                    }
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_11 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_12 = v0_11.nullLayout;
                if (v0_12 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_14 = v0_12.btAdd;
                    if (v0_14 != null) {
                        v0_14.setVisibility(0);
                    }
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_16 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_16 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_17 = v0_16.nullLayout;
                if (v0_17 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_18 = v0_17.clNullRoot;
                    if (v0_18 != null) {
                        v0_18.setVisibility(0);
                    }
                }
            }
            android.widget.Button v1_8;
            android.widget.Button v1_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v1_6 == null) {
                v1_8 = 0;
            } else {
                android.widget.Button v1_7 = v1_6.nullLayout;
                if (v1_7 == null) {
                } else {
                    v1_8 = v1_7.btAdd;
                }
            }
            com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_8, new q(this, 5));
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_22 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v0_22 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_23 = v0_22.nullLayout;
                if (v0_23 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_24 = v0_23.clNullRoot;
                    if (v0_24 != null) {
                        v0_24.setVisibility(8);
                    }
                }
            }
            this.setBottomLayout();
            return;
        }
    }

    private static final kotlin.Unit setPageStatus$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        p0.getDataList();
        return kotlin.Unit.INSTANCE;
    }

    private final void setProgressData(java.util.List p1)
    {
        com.yunke.aioutbound.view.task.ProgressDataAdapter v0_1 = this.mProgressAdapter;
        if (v0_1 != null) {
            v0_1.setList(p1);
        }
        return;
    }

    private final void setScheduledBottomLayout()
    {
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_3;
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_0 = this.taskDetailBean;
        if (v0_0 == null) {
            v0_3 = 0;
        } else {
            v0_3 = Integer.valueOf(v0_0.getTaskStatus());
        }
        android.content.Context v2_7;
        android.content.Context v2_0 = com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey();
        kotlinx.coroutines.CoroutineScope v3_1 = 1;
        if ((v0_3 != null) && (v0_3.intValue() == v2_0)) {
            v2_7 = 1;
        } else {
            android.content.Context v2_4 = com.yunke.module_api.bean.TaskEnum.EXPIRED.getKey();
            if ((v0_3 != null) && (v0_3.intValue() == v2_4)) {
            } else {
                android.content.Context v2_6 = com.yunke.module_api.bean.TaskEnum.TERMINATED.getKey();
                if ((v0_3 == null) || (v0_3.intValue() != v2_6)) {
                    v2_7 = 0;
                }
            }
        }
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_5;
        int v5_6 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey();
        if ((v0_3 == null) || (v0_3.intValue() != v5_6)) {
            v0_5 = 0;
        } else {
            v0_5 = 1;
        }
        int v5_7 = this.taskDetailBean;
        if ((v5_7 == 0) || (v5_7.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
            v3_1 = 0;
        }
        kotlinx.coroutines.CoroutineDispatcher v4_3 = this.isScheduledTaskInExecutionWindowNow();
        if ((v2_7 == null) && ((v0_5 == null) || ((v3_1 != null) || (this.isStartAICall)))) {
            this.showBottomView();
            android.content.Context v2_9 = new StringBuilder("SCHEDULED inSlot=");
            v2_9.append(v4_3);
            v2_9.append(" isPaused=");
            v2_9.append(v3_1);
            this.setBottomStatus(v2_9.toString());
            if ((this.isStartAICall) || (v4_3 != null)) {
                this.setTopNotification(0);
                this.setBottomNotification(0);
                return;
            } else {
                if (v0_5 == null) {
                    this.setTopNotification(0);
                    com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_8 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                    if (v0_8 != null) {
                        android.content.Context v2_13 = this.getContext();
                        com.yunke.module_api.bean.TaskBean v9_3 = this.taskDetailBean;
                        v2_13.getClass();
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_8), kotlinx.coroutines.Dispatchers.getIO(), 0, new u0(v2_13, v0_8, v9_3, 0), 2, 0);
                        return;
                    }
                } else {
                    this.setBottomNotification(0);
                    com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_10 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                    if (v0_10 != null) {
                        android.content.Context v2_1 = this.getContext();
                        com.yunke.module_api.bean.TaskBean v9_1 = this.taskDetailBean;
                        v2_1.getClass();
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_10), kotlinx.coroutines.Dispatchers.getIO(), 0, new v0(v2_1, v0_10, v9_1, 0), 2, 0);
                        return;
                    }
                }
            }
        } else {
            this.hideBottomView();
            if ((v2_7 == null) && (v4_3 == null)) {
                com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                if (v0_2 != null) {
                    android.content.Context v2_2 = this.getContext();
                    com.yunke.module_api.bean.TaskBean v9_2 = this.taskDetailBean;
                    v2_2.getClass();
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new v0(v2_2, v0_2, v9_2, 0), 2, 0);
                }
            }
        }
        return;
    }

    private final void setStatusTag(int p2, int p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTaskStatus;
            if (v0_2 != null) {
                v0_2.setText(this.getString(p2));
            }
        }
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvTaskStatus;
            if (v1_3 != null) {
                v1_3.setBackgroundResource(p3);
            }
        }
        return;
    }

    private final void setTabColor(android.widget.TextView p1, boolean p2)
    {
        if (p2 == 0) {
            if (p1 != null) {
                p1.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_687C99));
            }
            if (p1 != null) {
                p1.setBackgroundResource(co3.shape_task_tab_tv_bg_n);
            }
        } else {
            if (p1 != null) {
                p1.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            }
            if (p1 != null) {
                p1.setBackgroundResource(co3.shape_task_tab_tv_bg_p);
                return;
            }
        }
        return;
    }

    private final void setTaskStatus()
    {
        com.yunke.module_api.bean.TaskCallStatusEnum v0_8 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_8 != null) {
            com.yunke.module_api.bean.TaskCallStatusEnum v0_13 = v0_8.tvTaskStatus;
            if (v0_13 != null) {
                v0_13.setVisibility(0);
            }
        }
        com.yunke.module_api.bean.TaskCallStatusEnum v0_1;
        com.yunke.module_api.bean.TaskCallStatusEnum v0_20 = this.taskDetailBean;
        if (v0_20 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_20.getTaskStatus());
        }
        com.yunke.module_api.bean.TaskCallStatusEnum v0_3;
        int v1_3 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey();
        if ((v0_1 == null) || (v0_1.intValue() != v1_3)) {
            int v1_9 = com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey();
            if ((v0_1 == null) || (v0_1.intValue() != v1_9)) {
                int v1_16 = com.yunke.module_api.bean.TaskEnum.PAUSE.getKey();
                if ((v0_1 == null) || (v0_1.intValue() != v1_16)) {
                    int v1_19 = com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey();
                    if ((v0_1 == null) || (v0_1.intValue() != v1_19)) {
                        int v1_22 = com.yunke.module_api.bean.TaskEnum.EXPIRED.getKey();
                        if ((v0_1 == null) || (v0_1.intValue() != v1_22)) {
                            int v1_25 = com.yunke.module_api.bean.TaskEnum.TERMINATED.getKey();
                            if ((v0_1 == null) || (v0_1.intValue() != v1_25)) {
                                com.yunke.module_api.bean.TaskCallStatusEnum v0_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                                if (v0_5 != null) {
                                    com.yunke.module_api.bean.TaskCallStatusEnum v0_6 = v0_5.tvTaskStatus;
                                    if (v0_6 != null) {
                                        v0_6.setVisibility(8);
                                    }
                                }
                                v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
                            } else {
                                this.setStatusTag(com.yunke.lib_common.R$string.task_status_terminated, co3.shape_task_detail_termination);
                                v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
                            }
                        } else {
                            this.setStatusTag(com.yunke.lib_common.R$string.task_status_expired, co3.shape_task_detail_expired);
                            v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
                        }
                    } else {
                        this.setStatusTag(com.yunke.lib_common.R$string.task_status_complete, co3.shape_task_detail_completed);
                        v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
                    }
                } else {
                    this.setStatusTag(com.yunke.lib_common.R$string.scheduled_countdown_pause, co3.shape_task_detail_pause);
                    v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL;
                }
            } else {
                com.yunke.module_api.bean.TaskCallStatusEnum v0_14 = this.taskDetailBean;
                if ((v0_14 == null) || (v0_14.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                    this.setStatusTag(com.yunke.lib_common.R$string.task_status_in_progress, co3.shape_task_detail_in_progress);
                } else {
                    this.setStatusTag(com.yunke.lib_common.R$string.scheduled_countdown_pause, co3.shape_task_detail_pause);
                }
                v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL;
            }
        } else {
            com.yunke.module_api.bean.TaskCallStatusEnum v0_9 = this.taskDetailBean;
            if ((v0_9 == null) || (v0_9.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType())) {
                this.setStatusTag(com.yunke.lib_common.R$string.task_status_not_started, co3.shape_task_detail_not_started);
                v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.ALL;
            } else {
                this.setStatusTag(com.yunke.lib_common.R$string.scheduled_countdown_pause, co3.shape_task_detail_pause);
                v0_3 = com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL;
            }
        }
        this.taskCallStatusEnum = v0_3;
        return;
    }

    private final void setTopNotification(String p4)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTopNotification;
            if (v0_2 != null) {
                if ((p4 == 0) || (p4.length() <= 0)) {
                    int v3_1 = 8;
                } else {
                    android.widget.TextView v1_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                    if (v1_1 != null) {
                        android.widget.TextView v1_2 = v1_1.tvTopNotification;
                        if (v1_2 != null) {
                            v1_2.setText(this.getString(com.yunke.lib_common.R$string.scheduled_task_tips_s, new Object[] {p4})));
                        }
                    }
                    int v3_3 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                    if (v3_3 != 0) {
                        int v3_4 = v3_3.tvTopNotification;
                        if (v3_4 != 0) {
                            v3_4.setSelected(1);
                        }
                    }
                    v3_1 = 0;
                }
                v0_2.setVisibility(v3_1);
            }
        }
        return;
    }

    private final void setupScreenWakeIfScheduled()
    {
        String v0_0 = this.taskDetailBean;
        if ((v0_0 != null) && (v0_0.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
            this.applyTurnScreenOnFlags();
            this.requestDismissKeyguardIfLocked();
            String v0_1 = this.getTAG();
            v0_1.getClass();
            ec4.w("[定时任务] 息屏/锁屏拉起详情页 → 点亮屏幕并在锁屏上展示 taskId=", this.taskId, v0_1);
        }
        return;
    }

    private final void showBottomView()
    {
        this.updateRefreshBottomPadding(1);
        boolean v0_9 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_9) {
            boolean v0_10 = v0_9.bottomView;
            if ((v0_10) && (v0_10.getVisibility() == 0)) {
                return;
            }
        }
        boolean v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_2) {
            boolean v0_3 = v0_2.bottomView;
            if (v0_3) {
                v0_3.setVisibility(0);
            }
        }
        int v3_2;
        boolean v0_5 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v2 = this.getContext();
        int v3_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = v3_1.bottomView;
        }
        v0_5.startAnimation(v2, v3_2, com.yunke.module_base.R$anim.view_in_from_down, 0);
        if (g2.b.isEmpty()) {
            this.isStartAICall = 0;
        }
        return;
    }

    private final void showNotInTakeoverTimeTip(boolean p10)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            int v0_5 = this.notInTakeoverTimeDialog;
            if ((v0_5 == 0) || (v0_5.isShowing() != 1)) {
                com.yunke.aioutbound.view.task.AITaskDetailActivity v3_1;
                int v0_1 = this.getTAG();
                v0_1.getClass();
                String v1_1 = this.taskId;
                com.yunke.lib_common.util.VibrationUtils v2_1 = new StringBuilder("[接管时间提示] 触发弹窗 taskId=");
                v2_1.append(v1_1);
                v2_1.append(" vibrate=");
                v2_1.append(p10);
                com.yunke.lib_common.util.LogUtil.w(v0_1, v2_1.toString());
                if (p10 == null) {
                    v3_1 = this;
                } else {
                    long[] v4 = new long[4];
                    v4 = {0.0, 1.48e-321, 9.9e-322, 1.48e-321};
                    v3_1 = this;
                    com.yunke.lib_common.util.VibrationUtils.vibratePattern$default(com.yunke.lib_common.util.VibrationUtils.INSTANCE, this, v4, 0, 0, 12, 0);
                }
                com.yunke.aioutbound.dialog.NotInTakeoverTimeDialog v9_1 = new com.yunke.aioutbound.dialog.NotInTakeoverTimeDialog;
                v9_1(v3_1);
                v9_1.a = new q(v3_1, 7);
                v9_1.b = new q(v3_1, 8);
                v9_1.setWindow();
                v3_1.notInTakeoverTimeDialog = v9_1;
            }
        }
        return;
    }

    public static synthetic void showNotInTakeoverTimeTip$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.showNotInTakeoverTimeTip(p1);
        return;
    }

    private static final kotlin.Unit showNotInTakeoverTimeTip$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p2)
    {
        int v0_0 = p2.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "[接管时间提示] 用户选择「稍后执行」");
        p2.notInTakeoverTipSuppressed = 1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showNotInTakeoverTimeTip$lambda$1(com.yunke.aioutbound.view.task.AITaskDetailActivity p3)
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = p3.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "[接管时间提示] 用户选择「去设置」");
        p3.notInTakeoverTipSuppressed = 1;
        p3.notInTakeoverWentToSettings = 1;
        ee.z(p3.getContext(), "/App/MainActivity", 0, p3.getContext());
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_main_tab").postLiveData(Integer.valueOf(3));
        p3.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final void showOutbotUnhealthyDialog(com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            c0 v0_11 = this.outbotUnhealthyDialog;
            if ((v0_11 == null) || (v0_11.isShowing() != 1)) {
                c0 v0_3 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
                StringBuilder v1_3 = this.getString(com.yunke.lib_common.R$string.dial_hint);
                v1_3.getClass();
                c0 v0_4 = v0_3.setTitle(v1_3);
                com.yunke.module_base.view.dialog.MessageDialog v3_1 = p3.a;
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append(v3_1);
                v1_5.append("，请先连接外呼宝后再开始外呼");
                this.outbotUnhealthyDialog = v0_4.setContent(v1_5.toString()).setCancel(0).setConfirm(this.getString(com.yunke.lib_common.R$string.ble_login_i_know)).setOnClickListener(new c0());
            } else {
                return;
            }
        }
        return;
    }

    private final void showPopupWindow(android.view.View p8)
    {
        ri4 v0_0 = this.mTaskDetailTagWindow;
        if ((v0_0 == null) || (v0_0.isShowing() != 1)) {
            if (this.mTaskDetailTagWindow == null) {
                com.yunke.lib_common.listener.ViewClick v3_3;
                com.yunke.lib_common.listener.ViewClick v3_0 = this.getContext();
                v3_0.getClass();
                android.view.View v4 = 0;
                ri4 v0_1 = new ri4(v3_0, 0, 0);
                v0_1.c = v3_0;
                com.yunke.lib_common.listener.ViewClick v3_2 = com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding.inflate(android.view.LayoutInflater.from(v3_0));
                v0_1.a = v3_2;
                if (v3_2 == null) {
                    v3_3 = 0;
                } else {
                    v3_3 = v3_2.getRoot();
                }
                v0_1.setContentView(v3_3);
                v0_1.setWidth(-1);
                v0_1.setHeight(-2);
                v0_1.setOutsideTouchable(0);
                com.yunke.lib_common.listener.ViewClick v3_7 = new com.yunke.aioutbound.view.window.adapter.TaskDetailTagAdapter(new au3(v0_1, 5));
                v0_1.b = v3_7;
                pi4 v5_2 = v0_1.a;
                if (v5_2 != null) {
                    pi4 v5_3 = v5_2.recyclerView;
                    if (v5_3 != null) {
                        v5_3.setAdapter(v3_7);
                    }
                }
                pi4 v5_5;
                com.yunke.lib_common.listener.ViewClick v3_8 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
                pi4 v5_4 = v0_1.a;
                if (v5_4 == null) {
                    v5_5 = 0;
                } else {
                    v5_5 = v5_4.tvReset;
                }
                int v2_2;
                v3_8.setOnClickListener(v5_5, new pi4(v0_1, 0));
                int v2_1 = v0_1.a;
                if (v2_1 == 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = v2_1.tvConfirm;
                }
                v3_8.setOnClickListener(v2_2, new pi4(v0_1, 1));
                cs1 v1_1 = v0_1.a;
                if (v1_1 != null) {
                    v4 = v1_1.bgView;
                }
                v3_8.setOnClickListener(v4, new pi4(v0_1, 2));
                this.mTaskDetailTagWindow = v0_1;
                v0_1.d = new cs1(this, 2);
            }
            ri4 v0_3 = this.mTaskDetailTagWindow;
            if (v0_3 != null) {
                v0_3.showAsDropDown(p8);
            }
            com.yunke.aioutbound.view.window.adapter.TaskDetailTagAdapter v8_1 = this.mTaskDetailTagWindow;
            if (v8_1 != null) {
                java.util.List v7_1 = this.tagList;
                v7_1.getClass();
                com.yunke.aioutbound.view.window.adapter.TaskDetailTagAdapter v8_2 = v8_1.b;
                if (v8_2 != null) {
                    v8_2.setList(v7_1);
                }
            }
        } else {
            java.util.List v7_2 = this.mTaskDetailTagWindow;
            if (v7_2 != null) {
                v7_2.a(0);
                return;
            }
        }
        return;
    }

    private final void showSwitchTaskConfirmDialog(String p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            String v0_12 = this.switchTaskConfirmDialog;
            if ((v0_12 == null) || (v0_12.isShowing() != 1)) {
                String v0_2 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext());
                v0_2.setOnClickListener(new d0(this, p3));
                this.switchTaskConfirmDialog = v0_2;
                com.yunke.module_base.view.dialog.MessageDialog v3_1 = v0_2.onShow();
                if (v3_1 != null) {
                    String v0_4 = this.getString(com.yunke.lib_common.R$string.task_in_progress_title);
                    v0_4.getClass();
                    com.yunke.module_base.view.dialog.MessageDialog v3_2 = v3_1.setTitle(v0_4);
                    if (v3_2 != null) {
                        com.yunke.module_base.view.dialog.MessageDialog v3_3 = v3_2.setContent(this.getString(com.yunke.lib_common.R$string.task_switch_pause_confirm));
                        if (v3_3 != null) {
                            com.yunke.module_base.view.dialog.MessageDialog v3_4 = v3_3.setConfirm(this.getString(com.yunke.lib_common.R$string.confirm));
                            if (v3_4 != null) {
                                v3_4.setCancel(this.getString(com.yunke.lib_common.R$string.cancel));
                            }
                        }
                    }
                }
                if (this.isScheduledTaskNow()) {
                    this.setBottomNotification(0);
                }
            }
        }
        return;
    }

    private final void startAICall(boolean p7)
    {
        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
            com.yunke.aioutbound.view.window.CheckListDialog v6_2 = this.getTAG();
            v6_2.getClass();
            com.yunke.lib_common.util.LogUtil.w(v6_2, "手动开始外呼任务  检查配置");
            com.yunke.aioutbound.view.window.CheckListDialog v6_1 = new com.yunke.aioutbound.view.window.CheckListDialog;
            v6_1(this.getContext(), new q(this, 4));
            v6_1.show();
            this.mCheckListDialog = v6_1;
            return;
        } else {
            com.yunke.aioutbound.view.task.AITaskDetailActivity.startTask$default(this, "加微助手校验通过（普通版）", 0, 0, 6, 0);
            return;
        }
    }

    private static final kotlin.Unit startAICall$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p5)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) p5.viewModel());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = androidx.lifecycle.ViewModelKt.getViewModelScope(v1_1);
        }
        com.yunke.lib_common.manage.DelayManage.INSTANCE.execute(v1_2, 1500, new q(p5, 9));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit startAICall$lambda$0$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p7)
    {
        p7.isCheckOk = 1;
        int v0_1 = p7.mCheckListDialog;
        if (v0_1 != 0) {
            v0_1.dismiss();
        }
        p7.mCheckListDialog = 0;
        com.yunke.aioutbound.view.task.AITaskDetailActivity.startTask$default(p7, "CheckListDialog 检查通过", 0, 0, 6, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final void startAICallAfterPauseApi(qx3 p40)
    {
        this.isStartAICall = 1;
        if (!g2.G()) {
            g2.B("detail_first_start_reset");
        }
        int v3_0 = 0;
        if (p40 == null) {
            String v4_0 = 0;
            if ((this.isScheduledTaskNow()) && (this.isScheduledTaskInExecutionWindowNow())) {
                String v1_5 = this.taskDetailBean;
                if (v1_5 == null) {
                    v1_5 = wy3.n(this.taskId);
                }
                String v5_0 = v1_5;
                if (v5_0 == null) {
                    String v1_8 = this.getTAG();
                    v1_8.getClass();
                    ec4.w("时段内定时任务但无 TaskBean 可用，无法建立定时态 taskId=", this.taskId, v1_8);
                } else {
                    String v1_9 = v5_0.getId();
                    if ((v1_9 != null) && (!kotlin.text.StringsKt.isBlank(v1_9))) {
                        if (v5_0.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType()) {
                            int v2_0;
                            if (v5_0.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType()) {
                                v2_0 = "ScheduledTaskManage";
                            } else {
                                v2_0 = "ScheduledTaskManage";
                                v5_0 = com.yunke.module_api.bean.TaskBean.copy$default(v5_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.TaskStatusEnum.START.getType(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073610751, 0);
                            }
                            if (wy3.w(v5_0)) {
                                qx3 v6_4;
                                wy3.i0(v5_0);
                                long v8_0 = wy3.o(v5_0);
                                if (!wy3.k) {
                                    long v7_1 = v8_0;
                                    String v9_0 = v1_9;
                                    wy3.c(v5_0, "detail_manual_start");
                                    v6_4 = new qx3(v7_1, v9_0, "detail_manual_start", 0);
                                } else {
                                    qx3 v6_2 = wy3.i;
                                    if (v6_2 != null) {
                                        v4_0 = v6_2.getId();
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, v1_9)) {
                                    } else {
                                        wy3.i = v5_0;
                                        wy3.A = 0;
                                        wy3.O(v1_9);
                                        String v4_3 = new StringBuilder("[定时调度] beginManualScheduledDial 已在本任务定时态，复用 session taskId=");
                                        v4_3.append(v1_9);
                                        v4_3.append(" periodStart=");
                                        v4_3.append(v8_0);
                                        v4_3.append(" reason=detail_manual_start");
                                        com.yunke.lib_common.util.LogUtil.w(v2_0, v4_3.toString());
                                        v6_4 = new qx3(v8_0, v1_9, "detail_manual_start", 0);
                                    }
                                }
                                v4_0 = v6_4;
                            } else {
                                ec4.o("[定时调度] beginManualScheduledDial 不在时段内，拒绝 taskId=", v1_9, " reason=detail_manual_start", v2_0);
                            }
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.e("ScheduledTaskManage", "[定时调度] beginManualScheduledDial taskId 为空 reason=detail_manual_start");
                    }
                }
            }
            long v7_5;
            String v1_3 = this.getTAG();
            v1_3.getClass();
            int v2_3 = this.taskCallStatusEnum.getStatus();
            qx3 v6_6 = this.titleStr;
            long v7_3 = this.taskDetailBean;
            if ((v7_3 == 0) || (v7_3.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                v7_5 = 0;
            } else {
                v7_5 = 1;
            }
            int v2_4 = ax3.t("startTask 开始/继续 → 交给 AITaskManage 拉数据 callStatus=", v2_3, " taskId=", this.taskId, " title=");
            v2_4.append(v6_6);
            v2_4.append(" 是否定时任务=");
            v2_4.append(v7_5);
            com.yunke.lib_common.util.LogUtil.w(v1_3, v2_4.toString());
            String v1_6 = this.taskId;
            int v2_8 = this.taskCallStatusEnum.getStatus();
            Integer v0_1 = this.taskDetailBean;
            if (v0_1 != null) {
                Integer v0_2 = v0_1.getRedialCount();
                if (v0_2 != null) {
                    v3_0 = v0_2.intValue();
                }
            }
            g2.m0(v1_6, v2_8, v4_0, v3_0);
            return;
        } else {
            int v2_9 = this.getTAG();
            v2_9.getClass();
            qx3 v6_7 = p40.c;
            long v8_4 = p40.d;
            String v4_6 = ec4.j("startTask 后端下发开拨 → 沿用调度器 request taskId=", this.taskId, " onlyUnCall=", " period=", p40.b);
            v4_6.append(v6_7);
            v4_6.append(" reason=");
            v4_6.append(v8_4);
            com.yunke.lib_common.util.LogUtil.w(v2_9, v4_6.toString());
            int v2_10 = this.taskId;
            String v4_9 = com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL.getStatus();
            Integer v0_3 = this.taskDetailBean;
            if (v0_3 != null) {
                Integer v0_4 = v0_3.getRedialCount();
                if (v0_4 != null) {
                    v3_0 = v0_4.intValue();
                }
            }
            g2.m0(v2_10, v4_9, p40, v3_0);
            return;
        }
    }

    public static synthetic void startAICallAfterPauseApi$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, qx3 p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.startAICallAfterPauseApi(p1);
        return;
    }

    private final void startTask(String p11, boolean p12, qx3 p13)
    {
        com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked v0_0 = this.getTAG();
        v0_0.getClass();
        gx3 v1_3 = new StringBuilder("开始任务  msg=");
        v1_3.append(p11);
        v1_3.append(" fromRemote=");
        v1_3.append(p12);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v1_3.toString());
        if ((!this.isBaiRongJoinPreparing) && (!g2.p)) {
            if (tm2.Y(0)) {
                this.notInTakeoverTipSuppressed = 0;
                if ((p12 != null) || ((!this.isScheduledTaskNow()) || (this.isScheduledTaskInExecutionWindowNow()))) {
                    if (!this.interceptStartIfAnotherOrdinaryTaskRunning()) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new e0(p12, this, p11, p13, 0), 3, 0);
                        return;
                    } else {
                        String v12_1 = this.getTAG();
                        v12_1.getClass();
                        qq0.s("[开始拨打] 另有任务正在执行，先弹确认窗暂停旧任务 taskId=", this.taskId, " msg=", p11, v12_1);
                        return;
                    }
                } else {
                    String v12_2 = this.getTAG();
                    v12_2.getClass();
                    String v13_2 = this.taskId;
                    com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked v0_9 = new StringBuilder("[开始拨打] 定时任务不在执行时段内，直接提示不执行 taskId=");
                    v0_9.append(v13_2);
                    v0_9.append(" msg=");
                    v0_9.append(p11);
                    com.yunke.lib_common.util.LogUtil.w(v12_2, v0_9.toString());
                    this.handleDialBlocked(new com.yunke.lib_call.task.ScheduledDialExecutor$Result$Blocked(gx3.c, this.getString(com.yunke.lib_common.R$string.task_scheduled_not_in_time_slot), 0, 0, 12, 0));
                    return;
                }
            } else {
                String v12_3 = this.getTAG();
                v12_3.getClass();
                qq0.s("[开始拨打] 不在外呼接管时间内，拦截本次开始外呼 taskId=", this.taskId, " msg=", p11, v12_3);
                this.showNotInTakeoverTimeTip(0);
                return;
            }
        } else {
            String v10_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
            if (v10_3 != null) {
                String v10_4 = v10_3.getToastLd();
                if (v10_4 != null) {
                    v10_4.postValue("Loading...");
                }
            }
            return;
        }
    }

    private final void startTask(qx3 p3)
    {
        this.startAICallAfterPauseApi(p3);
        this.updateTaskStatus();
        this.setBottomLayout();
        if (this.taskId.length() > 0) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v3_5 = this.getTAG();
            v3_5.getClass();
            ec4.w("手动开始任务，通知悬浮窗获取任务 taskId=", this.taskId, v3_5);
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_window_get_task").postLiveData(this.taskId);
        }
        return;
    }

    public static synthetic void startTask$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2, qx3 p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.startTask(p1, p2, p3);
        return;
    }

    public static synthetic void startTask$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, qx3 p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.startTask(p1);
        return;
    }

    private final void stopAICall(String p4, boolean p5)
    {
        wy3 v4_2;
        int v0_0 = this.getTAG();
        v0_0.getClass();
        String v1_5 = new StringBuilder("暂停拨打，stopAICall msg=");
        v1_5.append(p4);
        v1_5.append(" isManualPause=");
        v1_5.append(p5);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v1_5.toString());
        this.isStartAICall = 0;
        this.isBaiRongJoinPreparing = 0;
        this.dismissLoading();
        String v1_2 = new StringBuilder("stopAICall msg=");
        v1_2.append(p4);
        this.cancelPendingResumeDialingFallback(v1_2.toString());
        this.cancelImmediateNextDialWatchdog(ee.h("stopAICall msg=", p4));
        if (p5 == null) {
            v4_2 = "detail_broadcast_pause";
        } else {
            v4_2 = "detail_manual_pause";
        }
        g2.o0(v4_2, p5);
        if (p5 != null) {
            g2.u("detail_manual_pause_clear");
            g2.p();
            g2.E = 0;
            g2.M = 1;
            g2.P = 0;
            g2.D = "";
            g2.L = 0;
            wy3 v4_7 = this.taskDetailBean;
            if ((v4_7 != null) && (v4_7.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
                wy3.N();
            }
        }
        if (tm2.N()) {
            this.getMAdapter().setList(this.removeBlack());
        }
        this.setBottomLayout();
        return;
    }

    public static synthetic void stopAICall$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.stopAICall(p1, p2);
        return;
    }

    private final void stopTask(String p12, boolean p13)
    {
        int v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v1_4 = new StringBuilder("暂停任务，stopTask msg=");
        v1_4.append(p12);
        v1_4.append(" fromRemote=");
        v1_4.append(p13);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v1_4.toString());
        this.stopAICall(p12, 1);
        if (p13 == 0) {
            com.yunke.aioutbound.view.task.AITaskDetailViewModel v1_2 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
            if (v1_2 != null) {
                j0 v11_2 = this.taskId;
                int v13_2 = new u(0, this, p12);
                v11_2.getClass();
                j0 v11_3 = new j0(v13_2, 0);
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new w0(com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType(), v11_2, 0), new k0(v1_2, v11_3, 0), new k0(v1_2, v11_3, 1), 0, 0, 0, 0, 48, 0);
            }
            return;
        } else {
            com.yunke.aioutbound.view.task.AITaskDetailActivity.refreshTaskStatus$default(this, ee.h("暂停任务，stopTask msg=", p12), 0, 2, 0);
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_detail_list").postLiveData(Boolean.TRUE);
            return;
        }
    }

    public static synthetic void stopTask$default(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.stopTask(p1, p2);
        return;
    }

    private static final kotlin.Unit stopTask$lambda$0(com.yunke.aioutbound.view.task.AITaskDetailActivity p6, String p7, boolean p8)
    {
        com.yunke.aioutbound.view.task.AITaskDetailActivity.refreshTaskStatus$default(p6, ee.h("暂停任务，stopTask msg=", p7), 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$26(p0, p1);
    }

    private final void tryResumeDialingOnReturn(String p7)
    {
        if (this.dialResumeBailReason() == null) {
            if (!g2.s) {
                Runnable v0_5 = this.getTAG();
                v0_5.getClass();
                long v2_0 = this.POST_RESUME_FALLBACK_DELAY_MS;
                int v4_1 = g2.b.size();
                int v7_1 = ec4.g(v2_0, "[详情页回落接管] source=", p7, " 安排 ");
                v7_1.append("ms 后复判，让位 IdleActivity 启动 queueSize=");
                v7_1.append(v4_1);
                com.yunke.lib_common.util.LogUtil.w(v0_5, v7_1.toString());
                int v7_4 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                if (v7_4 != 0) {
                    int v7_5 = v7_4.getRoot();
                    if (v7_5 != 0) {
                        v7_5.removeCallbacks(this.resumeDialingFallbackRunnable);
                        v7_5.postDelayed(this.resumeDialingFallbackRunnable, this.POST_RESUME_FALLBACK_DELAY_MS);
                        this.resumeDialingFallbackScheduled = 1;
                    }
                }
            } else {
                Runnable v0_3 = this.getTAG();
                v0_3.getClass();
                long v2_2 = new StringBuilder("[详情页回落接管] source=");
                v2_2.append(p7);
                v2_2.append(" 已 arm「立即拨下一通」，让位续拨链路并挂死锁看门狗");
                com.yunke.lib_common.util.LogUtil.w(v0_3, v2_2.toString());
                this.scheduleImmediateNextDialWatchdog(p7);
                return;
            }
        }
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.maybeResumeAfterReturningFromTakeoverSettings$lambda$0(p0, p1);
    }

    private final void updateRefreshBottomPadding(boolean p4)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0 = this.getRefreshLayout();
        if (v0 != null) {
            int v3_1;
            if (p4 == 0) {
                v3_1 = 0;
            } else {
                v3_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1117782016);
            }
            if (v0.getPaddingBottom() != v3_1) {
                v0.setPadding(v0.getPaddingLeft(), v0.getPaddingTop(), v0.getPaddingRight(), v3_1);
                return;
            }
        }
        return;
    }

    private final void updateTaskStatus()
    {
        com.yunke.module_api.bean.TaskBean v0_0 = this.taskDetailBean;
        if ((v0_0 == null) || (v0_0.getTaskStatus() != com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey())) {
            this.refreshTaskStatus("点击继续按钮 延迟2秒刷新", 2000);
            return;
        } else {
            com.yunke.module_api.bean.TaskBean v0_1 = this.taskDetailBean;
            if (v0_1 != null) {
                v0_1.setTaskStatus(com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey());
            }
            this.setTaskStatus();
            return;
        }
    }

    public static synthetic kotlin.Unit v(boolean p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$23(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.task.AITaskDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$8(p0);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.setListener$lambda$9(p0);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.task.AITaskDetailActivity p0)
    {
        return com.yunke.aioutbound.view.task.AITaskDetailActivity.startAICall$lambda$0$0(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.task.AITaskDetailAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setTitleText(this.titleStr);
        }
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setAddResource(Integer.valueOf(ep3.ic_task_detail_search));
        }
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setSettingResource(0);
        }
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_1 = this.getTAG();
        v0_1.getClass();
        qq0.s("进入任务详情--任务名称=", this.titleStr, "  taskId=", this.taskId, v0_1);
        this.getMAdapter().setOnItemClickListener(this);
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_4 = this.getRefreshLayout();
        if (v0_4 != null) {
            v0_4.setEnableRefresh(0);
        }
        this.initProgressAdapter();
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_6 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v2_2 = this.getRecyclerView();
        if (v2_2 != null) {
            ee.x(v0_6, 0, v0_6, 0, v2_2);
        }
        this.setCount(0);
        com.yunke.aioutbound.view.task.AITaskDetailViewModel v0_8 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_8 != null) {
            v0_8.c(this.getContext(), this.taskId);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p5)
    {
        String v0_0 = this.getIntent();
        int v2 = 0;
        if ((v0_0 != null) && (v0_0.getBooleanExtra("scheduled_screen_wake", 0) == 1)) {
            v2 = 1;
        }
        if (v2 != 0) {
            this.applyTurnScreenOnFlags();
        }
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p5);
        if (v2 != 0) {
            this.applyTurnScreenOnFlags();
            String v5_1 = this.getIntent();
            if (v5_1 != null) {
                v5_1.removeExtra("scheduled_screen_wake");
            }
            this.requestDismissKeyguardIfLocked();
            String v5_2 = this.getTAG();
            v5_2.getClass();
            ec4.w("[定时任务] 息屏拉起详情页 → 点亮屏幕 taskId=", this.taskId, v5_2);
        }
        return;
    }

    public void onDestroy()
    {
        this.isBaiRongJoinPreparing = 0;
        this.dismissLoading();
        this.cancelPendingResumeDialingFallback("onDestroy");
        this.cancelImmediateNextDialWatchdog("onDestroy");
        int v0_1 = this.notInTakeoverTimeDialog;
        if (v0_1 != 0) {
            if (!v0_1.isShowing()) {
                v0_1 = 0;
            }
            if (v0_1 != 0) {
                v0_1.dismiss();
            }
        }
        this.notInTakeoverTimeDialog = 0;
        int v0_2 = this.switchTaskConfirmDialog;
        if (v0_2 != 0) {
            if (!v0_2.isShowing()) {
                v0_2 = 0;
            }
            if (v0_2 != 0) {
                v0_2.dismiss();
            }
        }
        this.switchTaskConfirmDialog = 0;
        int v0_3 = this.outbotUnhealthyDialog;
        if (v0_3 != 0) {
            if (!v0_3.isShowing()) {
                v0_3 = 0;
            }
            if (v0_3 != 0) {
                v0_3.dismiss();
            }
        }
        this.outbotUnhealthyDialog = 0;
        super.onDestroy();
        return;
    }

    public void onItemClick(android.view.View p7, int p8, com.yunke.module_api.bean.TaskDetailBean p9)
    {
        p7.getClass();
        p9.getClass();
        android.widget.CheckBox v7_24 = p7.getId();
        if (v7_24 != jo3.ibCall) {
            boolean v1_1 = "";
            if (v7_24 != jo3.ibAddWx) {
                if (v7_24 != jo3.ibWhatsApp) {
                    if (v7_24 != jo3.ibCopyPhone) {
                        if (v7_24 != jo3.cbSelect) {
                            if (v7_24 == jo3.rootView) {
                                com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_4 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
                                if (v6_4 != null) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new s0(v6_4, p9, 0), 2, 0);
                                }
                            }
                        } else {
                            android.widget.CheckBox v7_27 = ((com.yunke.module_api.bean.TaskDetailBean) this.getMAdapter().getItem(p8));
                            String v0_6 = 1;
                            if (v7_27 != null) {
                                v7_27.setCheck((p9.isCheck() ^ 1));
                            }
                            int v8_18;
                            this.getMAdapter().notifyItemChanged(p8);
                            android.widget.CheckBox v7_31 = ((Iterable) this.getMAdapter().getList());
                            if ((!(v7_31 instanceof java.util.Collection)) || (!((java.util.Collection) v7_31).isEmpty())) {
                                android.widget.CheckBox v7_32 = v7_31.iterator();
                                v8_18 = 0;
                                while (v7_32.hasNext()) {
                                    if (((com.yunke.module_api.bean.TaskDetailBean) v7_32.next()).isCheck()) {
                                        v8_18++;
                                        if (v8_18 < 0) {
                                            kotlin.collections.CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                    return;
                                }
                            } else {
                                v8_18 = 0;
                            }
                            if (v8_18 != this.getMAdapter().getList().size()) {
                                v0_6 = 0;
                            }
                            this.isSelectAll = v0_6;
                            android.widget.CheckBox v7_37 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
                            if (v7_37 != null) {
                                android.widget.CheckBox v7_38 = v7_37.cbSelect;
                                if (v7_38 != null) {
                                    v7_38.setChecked(this.isSelectAll);
                                }
                            }
                            this.setCount(v8_18);
                            return;
                        }
                    } else {
                        android.widget.CheckBox v7_39 = p9.getCellphone();
                        if (v7_39 != null) {
                            v1_1 = v7_39;
                        }
                        if (v1_1.length() > 0) {
                            android.widget.CheckBox v7_2 = this.getSystemService("clipboard");
                            v7_2.getClass();
                            ((android.content.ClipboardManager) v7_2).setPrimaryClip(android.content.ClipData.newPlainText("phone", v1_1));
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.phone_copied), 0, 4, 0);
                            return;
                        }
                    }
                } else {
                    android.widget.CheckBox v7_5 = p9.getCellphone();
                    if (v7_5 == null) {
                        v7_5 = "";
                    }
                    android.widget.CheckBox v7_6 = kotlin.text.StringsKt.P(v7_5, " ", "");
                    if (v7_6.length() > 0) {
                        r05.a(this.getContext(), v7_6);
                        return;
                    }
                }
            } else {
                android.widget.CheckBox v7_9;
                android.widget.CheckBox v7_7 = p9.getCustomerName();
                if ((v7_7 == null) || (v7_7.length() <= 0)) {
                    v7_9 = p9.getCellphone();
                } else {
                    v7_9 = p9.getCustomerName();
                }
                int v8_5 = p9.getCellphone();
                if (v8_5 == 0) {
                    v8_5 = "";
                }
                com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_2 = this.getContext();
                if (v7_9 != null) {
                    v1_1 = v7_9;
                }
                v6_2.getClass();
                android.widget.CheckBox v7_12 = tm2.o(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
                if (v7_12 != null) {
                    p35.a(v6_2, v1_1, v8_5, v7_12);
                    return;
                }
            }
            return;
        } else {
            android.widget.CheckBox v7_13 = g2.b;
            if (v7_13.isEmpty()) {
                if (this.isBaiRongTask(p9)) {
                    android.widget.CheckBox v7_17;
                    android.widget.CheckBox v7_15 = this.taskDetailBean;
                    if (v7_15 == null) {
                        v7_17 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey();
                    } else {
                        v7_17 = v7_15.getTaskStatus();
                    }
                    if (v7_17 > com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()) {
                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, com.yunke.lib_call.CallApp.INSTANCE.getContext(), this.getString(com.yunke.lib_common.R$string.task_not_allow_dialing), 0, 4, 0);
                        return;
                    }
                }
                q40.y(this, p9, new r(this, 25));
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, com.yunke.lib_call.CallApp.INSTANCE.getContext(), this.getString(com.yunke.lib_common.R$string.task_outbound_running), 0, 4, 0);
                com.yunke.aioutbound.view.task.AITaskDetailViewModel v6_5 = this.getTAG();
                v6_5.getClass();
                ax3.z(v7_13.size(), "正在执行外呼任务 size=", v6_5);
                return;
            }
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.TaskDetailBean) p3));
        return;
    }

    public void onNewIntent(android.content.Intent p7)
    {
        p7.getClass();
        super.onNewIntent(p7);
        this.setIntent(p7);
        if (p7.getBooleanExtra("scheduled_screen_wake", 0)) {
            this.applyTurnScreenOnFlags();
            this.requestDismissKeyguardIfLocked();
            p7.removeExtra("scheduled_screen_wake");
            String v7_1 = this.getTAG();
            v7_1.getClass();
            ec4.w("[定时任务] 息屏复用详情页 → 点亮屏幕 taskId=", this.taskId, v7_1);
        }
        String v0_5;
        String v7_2 = this.taskId;
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, v7_2)) {
            this.applyPausedBottomState("onNewIntent");
            this.setBottomLayout();
            v0_5 = this;
            com.yunke.aioutbound.view.task.AITaskDetailActivity.refreshTaskStatus$default(this, "onNewIntent", 0, 2, 0);
        } else {
            String v0_6 = this.getTAG();
            v0_6.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_6, s12.k("[详情页复用] onNewIntent 切换任务 ", v7_2, " → ", this.taskId, "，重新加载页面数据"));
            this.bindCurrentTaskData();
            v0_5 = this;
        }
        String v6_1 = v0_5.getTAG();
        v6_1.getClass();
        qq0.s("进入任务详情(复用)--任务名称=", v0_5.titleStr, "  taskId=", v0_5.taskId, v6_1);
        return;
    }

    public void onPause()
    {
        String v0_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            String v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.removeCallbacks(this.scheduleBottomBarTicker);
            }
        }
        this.cancelPendingResumeDialingFallback("onPause（多半是 IdleActivity 顶到前台）");
        this.cancelImmediateNextDialWatchdog("onPause（多半是 IdleActivity 顶到前台）");
        super.onPause();
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        if (!this.isOutboundTaskRunning()) {
            if (this.needRefreshListOnReturn) {
                this.needRefreshListOnReturn = 0;
                this.getDataList();
            }
            return;
        } else {
            if (!g2.b.isEmpty()) {
                String v0_2 = this.taskDetailBean;
                if ((v0_2 != null) && (v0_2.getTaskStatus() == com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getKey())) {
                    this.refreshTaskStatus("未开始的任务返回 延迟1秒刷新 更新任务状态", 1000);
                }
            } else {
                this.refreshTaskStatus("任务完成了 延迟1秒刷新", 1000);
            }
            this.tryResumeDialingOnReturn("onRestart");
            this.checkPendingWxQueue();
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        this.applyPausedBottomState("onResume");
        this.setBottomLayout();
        wy3 v1_8 = this.taskDetailBean;
        if ((v1_8 != null) && (v1_8.isScheduled() == com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType())) {
            wy3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v1_1 != null) {
                wy3 v1_2 = v1_1.getRoot();
                if (v1_2 != null) {
                    v1_2.removeCallbacks(this.scheduleBottomBarTicker);
                }
            }
            wy3 v1_4 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
            if (v1_4 != null) {
                wy3 v1_5 = v1_4.getRoot();
                if (v1_5 != null) {
                    v1_5.postDelayed(this.scheduleBottomBarTicker, 10000);
                }
            }
        }
        if ((this.notInTakeoverTipSuppressed) && (tm2.Y(0))) {
            wy3 v1_9 = this.getTAG();
            v1_9.getClass();
            com.yunke.lib_common.util.LogUtil.w(v1_9, "[接管时间提示] 已回到接管时间内，重置抑制标记");
            this.notInTakeoverTipSuppressed = 0;
        }
        wy3 v1_10 = this.notInTakeoverTimeDialog;
        if ((v1_10 != null) && ((v1_10.isShowing() == 1) && (tm2.Y(0)))) {
            this.dismissNotInTakeoverTimeTipIfShowing();
            wy3.P();
        }
        this.maybeResumeAfterReturningFromTakeoverSettings();
        if (g2.z) {
            wy3 v1_14 = this.getTAG();
            v1_14.getClass();
            com.yunke.lib_common.util.LogUtil.w(v1_14, "[挂机弹屏标志兜底] 详情页 onResume，挂机弹屏不在前台，强制清残留标志");
            g2.f0("AITaskDetailActivity onResume 兜底", 0);
        }
        this.tryResumeDialingOnReturn("onResume");
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setAddListener(new b0(this, 0));
        }
        int v2_3;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v2_2 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        android.widget.TextView v3 = 0;
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.ibEdit;
        }
        int v2_6;
        v0_1.setOnClickListener(v2_3, new q(this, 6));
        int v2_5 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_5 == 0) {
            v2_6 = 0;
        } else {
            v2_6 = v2_5.tvEdit;
        }
        int v2_9;
        v0_1.setOnClickListener(v2_6, new q(this, 10));
        int v2_8 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_8 == 0) {
            v2_9 = 0;
        } else {
            v2_9 = v2_8.btCancel;
        }
        int v2_12;
        v0_1.setOnClickListener(v2_9, new q(this, 11));
        int v2_11 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_11 == 0) {
            v2_12 = 0;
        } else {
            v2_12 = v2_11.taskView;
        }
        int v2_16;
        v0_1.setOnClickListener(v2_12, new q(this, 12));
        int v2_15 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_15 == 0) {
            v2_16 = 0;
        } else {
            v2_16 = v2_15.cbSelect;
        }
        int v2_20;
        v0_1.setOnClickListener(v2_16, new q(this, 13));
        int v2_19 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_19 == 0) {
            v2_20 = 0;
        } else {
            v2_20 = v2_19.tvUpdateTime;
        }
        int v2_23;
        v0_1.setOnClickListener(v2_20, new q(this, 14));
        int v2_22 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v2_22 == 0) {
            v2_23 = 0;
        } else {
            v2_23 = v2_22.tvAll;
        }
        q v1_7;
        v0_1.setOnClickListener(v2_23, new q(this, 0));
        q v1_6 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_6 == null) {
            v1_7 = 0;
        } else {
            v1_7 = v1_6.tvNoDialed;
        }
        q v1_10;
        v0_1.setOnClickListener(v1_7, new q(this, 1));
        q v1_9 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_9 == null) {
            v1_10 = 0;
        } else {
            v1_10 = v1_9.tvCallMade;
        }
        v0_1.setOnClickListener(v1_10, new q(this, 2));
        q v1_1 = ((com.yunke.aioutbound.databinding.ActivityTaskDetailBinding) this.viewBinding());
        if (v1_1 != null) {
            v3 = v1_1.tvMore;
        }
        v0_1.setOnClickListener(v3, new q(this, 3));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_13 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_13 != null) {
            androidx.lifecycle.MutableLiveData v0_24 = v0_13.l;
            if (v0_24 != null) {
                v0_24.observe(this, new z(0, new r(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new z(0, new r(this, 11)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_9.i;
            if (v0_14 != null) {
                v0_14.observe(this, new z(0, new r(this, 17)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.b;
            if (v0_17 != null) {
                v0_17.observe(this, new z(0, new r(this, 18)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_20 = v0_19.j;
            if (v0_20 != null) {
                v0_20.observe(this, new z(0, new r(this, 19)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_22 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_22 != null) {
            androidx.lifecycle.MutableLiveData v0_23 = v0_22.c;
            if (v0_23 != null) {
                v0_23.observe(this, new z(0, new r(this, 20)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_26 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_26 != null) {
            androidx.lifecycle.MutableLiveData v0_27 = v0_26.d;
            if (v0_27 != null) {
                v0_27.observe(this, new z(0, new r(this, 21)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_29 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_29 != null) {
            androidx.lifecycle.MutableLiveData v0_30 = v0_29.f;
            if (v0_30 != null) {
                v0_30.observe(this, new z(0, new r(this, 22)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_31 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_31.with("event_refresh_task_detail_list").observe(this, new z(0, new r(this, 23)));
        z v3_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v3_3 != null) {
            z v3_4 = v3_3.g;
            if (v3_4 != null) {
                v3_4.observe(this, new z(0, new r(this, 24)));
            }
        }
        z v3_6 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v3_6 != null) {
            z v3_7 = v3_6.h;
            if (v3_7 != null) {
                v3_7.observe(this, new z(0, new r(this, 2)));
            }
        }
        v0_31.with("event_get_sub_task_status").observe(this, new z(0, new r(this, 3)));
        v0_31.with("event_stop_task_call").observe(this, new z(0, new r(this, 4)));
        v0_31.with("event_bairong_join_preparing").observe(this, new z(0, new r(this, 5)));
        v0_31.with("event_start_task_call").observe(this, new z(0, new r(this, 6)));
        v0_31.with("event_not_in_takeover_time_tip").observe(this, new z(0, new r(this, 7)));
        v0_31.with("event_enter_takeover_time").observe(this, new z(0, new r(this, 8)));
        v0_31.with("event_show_wx_queue").observerSticky(this, new z(0, new r(this, 9)));
        v0_31.with("event_idle_analyze_incomplete_exit").observe(this, new z(0, new r(this, 10)));
        z v3_26 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v3_26 != null) {
            z v3_27 = v3_26.v;
            if (v3_27 != null) {
                v3_27.observe(this, new z(0, new t(0)));
            }
        }
        z v3_29 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v3_29 != null) {
            z v3_30 = v3_29.w;
            if (v3_30 != null) {
                v3_30.observe(this, new z(0, new t(1)));
            }
        }
        r v1_3 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v1_3 != null) {
            r v1_4 = v1_3.k;
            if (v1_4 != null) {
                v1_4.observe(this, new z(0, new r(this, 12)));
            }
        }
        r v1_6 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v1_6 != null) {
            r v1_7 = v1_6.m;
            if (v1_7 != null) {
                v1_7.observe(this, new z(0, new t(2)));
            }
        }
        v0_31.with("event_get_uncall_list").observe(this, new z(0, new t(3)));
        v0_31.with("event_dial_fetch_result").observe(this, new z(0, new r(this, 13)));
        v0_31.with("event_pause_task").observe(this, new z(0, new r(this, 14)));
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.n;
            if (v0_8 != null) {
                v0_8.observe(this, new z(0, new r(this, 15)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.task.AITaskDetailViewModel) this.viewModel());
        if (v0_11 != null) {
            androidx.lifecycle.MutableLiveData v0_12 = v0_11.o;
            if (v0_12 != null) {
                v0_12.observe(this, new z(0, new r(this, 16)));
            }
        }
        return;
    }
}
