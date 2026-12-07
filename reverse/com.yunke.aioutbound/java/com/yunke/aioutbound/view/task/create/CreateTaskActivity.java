package com.yunke.aioutbound.view.task.create;
public final class CreateTaskActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final int MAX_PREVIEW_COUNT;
    private final String TIME_PATTERN;
    private final java.util.ArrayList callNumList;
    private final java.util.List createPhoneList;
    private com.yunke.aioutbound.bean.ClueSwitchBean currClueSwitchBean;
    private int currPosition;
    private java.util.List customTemplateList;
    public java.util.ArrayList customerIds;
    private final java.util.List customerList;
    private int customerSourceType;
    private final java.util.List execlDataList;
    private boolean ignoreCommonPrompt;
    private java.util.List intentionTemplateList;
    private boolean isCallSettingEnabled;
    private boolean isClueFlowEnabled;
    private boolean isForceClueTransfer;
    private boolean isPersonalizedEnabled;
    public java.util.List jingClueCustomerList;
    public java.util.List jingCluePhoneList;
    private final aq0 mClueListener;
    private com.yunke.aioutbound.view.task.create.ClueSwitchAdapter mClueSwitchAdapter;
    private com.yunke.aioutbound.dialog.CreatePhoneDialog mCreateDialog;
    private com.yunke.aioutbound.view.task.create.CreatePhoneAdapter mCreatePhoneAdapter;
    private com.yunke.aioutbound.bean.CustomerSourceEnum mCustomerSourceEnum;
    private com.yunke.aioutbound.dialog.DataListDialog mDialog;
    private int mRedialCount;
    private com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter mScheduledTimePeriodAdapter;
    private final bq0 mScheduledTimePeriodListener;
    private com.yunke.module_api.bean.SeaAuthBean mSeaAuthBean;
    private final java.util.List mTimePeriodList;
    private final java.util.List phoneList;
    private com.yunke.module_api.bean.PreciseClueTaskBean preciseClueTaskBeans;
    private int preciseSourceIndex;
    private long scheduledEndDate;
    private long scheduledStartDate;
    private String selectTypeText;
    private com.yunke.module_api.bean.TagTemplateBean selectedCustomTemplate;
    private com.yunke.module_api.bean.TagTemplateBean selectedIntentionTemplate;
    public java.util.List skbClueIdList;
    private final java.util.List sourceList;
    private java.util.ArrayList taskCustomerList;
    public String taskCustomerListJson;
    public String taskName;

    public CreateTaskActivity()
    {
        this.sourceList = new java.util.ArrayList();
        this.createPhoneList = new java.util.ArrayList();
        this.customerList = new java.util.ArrayList();
        this.phoneList = new java.util.ArrayList();
        this.execlDataList = new java.util.ArrayList();
        this.MAX_PREVIEW_COUNT = 300;
        this.intentionTemplateList = kotlin.collections.CollectionsKt.emptyList();
        this.customTemplateList = kotlin.collections.CollectionsKt.emptyList();
        this.mTimePeriodList = new java.util.ArrayList();
        this.TIME_PATTERN = "HH:mm";
        this.customerIds = new java.util.ArrayList();
        this.taskName = "";
        this.taskCustomerListJson = "";
        this.taskCustomerList = new java.util.ArrayList();
        this.mCustomerSourceEnum = com.yunke.aioutbound.bean.CustomerSourceEnum.UNKNOWN;
        this.customerSourceType = com.yunke.aioutbound.bean.CustomerSourceEnum.SKB_CLUE.getType();
        this.preciseSourceIndex = 2;
        this.mClueListener = new aq0(this);
        this.selectTypeText = "";
        this.mScheduledTimePeriodListener = new bq0(this);
        this.callNumList = new java.util.ArrayList();
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$11(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$4(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void D(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$12(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$12(p0, p1);
    }

    public static synthetic void F(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$7(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$1(p0);
    }

    public static synthetic void I(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.ArrayList p1, int p2, gk4 p3)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.showCustomTemplateDialog$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit J(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$13(p0, p1);
    }

    public static synthetic void K(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$3(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit L(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, zs1 p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic void M(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$8(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit N(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit O(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void P(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$5(p0, p1, p2);
        return;
    }

    public static final synthetic void access$addScheduledTimePeriod(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.addScheduledTimePeriod();
        return;
    }

    public static final synthetic void access$clueResult(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.ArrayList p1, String p2, com.yunke.aioutbound.bean.SeasTypeEnum p3)
    {
        p0.clueResult(p1, p2, p3);
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic java.util.List access$getExeclDataList$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.execlDataList;
    }

    public static final synthetic com.yunke.aioutbound.dialog.CreatePhoneDialog access$getMCreateDialog$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.mCreateDialog;
    }

    public static final synthetic com.yunke.aioutbound.dialog.DataListDialog access$getMDialog$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.mDialog;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter access$getMScheduledTimePeriodAdapter$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.mScheduledTimePeriodAdapter;
    }

    public static final synthetic com.yunke.module_api.bean.SeaAuthBean access$getMSeaAuthBean$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.mSeaAuthBean;
    }

    public static final synthetic java.util.List access$getMTimePeriodList$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.mTimePeriodList;
    }

    public static final synthetic long access$getScheduledEndDate$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p2)
    {
        return p2.scheduledEndDate;
    }

    public static final synthetic long access$getScheduledStartDate$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p2)
    {
        return p2.scheduledStartDate;
    }

    public static final synthetic String access$getTIME_PATTERN$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return p0.TIME_PATTERN;
    }

    public static final synthetic void access$importCustomers(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.importCustomers();
        return;
    }

    public static final synthetic void access$onFinish(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.onFinish();
        return;
    }

    public static final synthetic void access$preciseClue(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.preciseClue();
        return;
    }

    public static final synthetic void access$saveTask(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.saveTask();
        return;
    }

    public static final synthetic void access$seaCustomers(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.seaCustomers();
        return;
    }

    public static final synthetic void access$selectTimePeriod(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, String p1, vl4 p2, int p3)
    {
        p0.selectTimePeriod(p1, p2, p3);
        return;
    }

    public static final synthetic void access$setClueFlowEnabled(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, boolean p1)
    {
        p0.setClueFlowEnabled(p1);
        return;
    }

    public static final synthetic void access$setClueText(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, String p1, com.yunke.aioutbound.bean.ClueSwitchBean p2, com.yunke.aioutbound.bean.SeasTypeEnum p3)
    {
        p0.setClueText(p1, p2, p3);
        return;
    }

    public static final synthetic void access$setCurrClueSwitchBean$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.aioutbound.bean.ClueSwitchBean p1)
    {
        p0.currClueSwitchBean = p1;
        return;
    }

    public static final synthetic void access$setCurrPosition$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, int p1)
    {
        p0.currPosition = p1;
        return;
    }

    public static final synthetic void access$setIgnoreCommonPrompt$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, boolean p1)
    {
        p0.ignoreCommonPrompt = p1;
        return;
    }

    public static final synthetic void access$setMCustomerSourceEnum$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.aioutbound.bean.CustomerSourceEnum p1)
    {
        p0.mCustomerSourceEnum = p1;
        return;
    }

    public static final synthetic void access$setMRedialCount$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, int p1)
    {
        p0.mRedialCount = p1;
        return;
    }

    public static final synthetic void access$setNumber(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.setNumber();
        return;
    }

    public static final synthetic void access$setScheduledEndDate$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, long p1)
    {
        p0.scheduledEndDate = p1;
        return;
    }

    public static final synthetic void access$setScheduledStartDate$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, long p1)
    {
        p0.scheduledStartDate = p1;
        return;
    }

    public static final synthetic void access$setSelectTypeText$p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, String p1)
    {
        p0.selectTypeText = p1;
        return;
    }

    public static final synthetic void access$setTextStyle(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.TextView p1, android.widget.EditText p2, String p3, int p4)
    {
        p0.setTextStyle(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$showCrateType(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.showCrateType();
        return;
    }

    public static final synthetic void access$showHighSeasTips(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.showHighSeasTips();
        return;
    }

    public static final synthetic void access$switchClue(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, int p1)
    {
        p0.switchClue(p1);
        return;
    }

    public static final synthetic void access$switchType(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, jz0 p1)
    {
        p0.switchType(p1);
        return;
    }

    public static final synthetic long access$toEndOfDay(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, long p1)
    {
        return p0.toEndOfDay(p1);
    }

    public static final synthetic long access$toStartOfDay(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, long p1)
    {
        return p0.toStartOfDay(p1);
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityCreateTaskBinding access$viewBinding(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.CreateTaskViewModel access$viewModel(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p0.viewModel());
    }

    private final void addScheduledTimePeriod()
    {
        com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter v2_1 = this.mScheduledTimePeriodAdapter;
        if (v2_1 != null) {
            v2_1.getMList().add(new vl4(new java.util.ArrayList()));
            v2_1.notifyDataSetChanged();
        }
        return;
    }

    private final boolean applyScheduledConfig()
    {
        androidx.lifecycle.MutableLiveData v0_38;
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        int v1_1 = 0;
        if (v0_19 == null) {
            v0_38 = 0;
        } else {
            v0_38 = v0_19.scheduledLayout;
        }
        long v4_4;
        if (v0_38 == null) {
            v4_4 = 0;
        } else {
            long v4_0 = v0_38.switchScheduled;
            if ((v4_0 == 0) || (v4_0.isChecked() != 1)) {
            } else {
                v4_4 = 1;
            }
        }
        long v5_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v5_1 != 0) {
            v5_1.q = v4_4;
        }
        if (v4_4 == 0) {
            androidx.lifecycle.MutableLiveData v0_27 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v0_27 != null) {
                int v1_2 = kotlin.collections.CollectionsKt.emptyList();
                v1_2.getClass();
                v0_27.y = v1_2;
            }
            androidx.lifecycle.MutableLiveData v0_35 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v0_35 != null) {
                int v1_4 = kotlin.collections.CollectionsKt.emptyList();
                v1_4.getClass();
                v0_35.z = v1_4;
            }
            androidx.lifecycle.MutableLiveData v0_37 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v0_37 != null) {
                v0_37.A = 0;
            }
            String v11_6 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v11_6 != null) {
                v11_6.B = 0;
            }
        } else {
            long v4_14 = new java.util.ArrayList();
            if (v0_38 != null) {
                long v7_15 = v0_38.cbMonday;
                if ((v7_15 != 0) && (v7_15.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(1));
                }
            }
            if (v0_38 != null) {
                long v7_18 = v0_38.cbTuesday;
                if ((v7_18 != 0) && (v7_18.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(2));
                }
            }
            if (v0_38 != null) {
                long v7_22 = v0_38.cbWednesday;
                if ((v7_22 != 0) && (v7_22.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(3));
                }
            }
            if (v0_38 != null) {
                long v7_26 = v0_38.cbThursday;
                if ((v7_26 != 0) && (v7_26.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(4));
                }
            }
            if (v0_38 != null) {
                long v7_30 = v0_38.cbFriday;
                if ((v7_30 != 0) && (v7_30.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(5));
                }
            }
            if (v0_38 != null) {
                long v7_0 = v0_38.cbSaturday;
                if ((v7_0 != 0) && (v7_0.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(6));
                }
            }
            if (v0_38 != null) {
                androidx.lifecycle.MutableLiveData v0_1 = v0_38.cbSunday;
                if ((v0_1 != null) && (v0_1.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(7));
                }
            }
            androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v0_6 != null) {
                v0_6.y = v4_14;
            }
            androidx.lifecycle.MutableLiveData v0_8;
            androidx.lifecycle.MutableLiveData v0_7 = this.mScheduledTimePeriodAdapter;
            if (v0_7 == null) {
                v0_8 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v0_8 = v0_7.getList();
                if (v0_8 == null) {
                }
            }
            androidx.lifecycle.MutableLiveData v0_9 = ((Iterable) v0_8);
            long v4_3 = new java.util.ArrayList();
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.iterator();
            while (v0_10.hasNext()) {
                long v7_14 = v0_10.next();
                int v8_14 = ((vl4) v7_14);
                long v9_6 = v8_14.b();
                if ((v9_6 != 0) && (!kotlin.text.StringsKt.isBlank(v9_6))) {
                    int v8_15 = v8_14.a();
                    if ((v8_15 != 0) && (!kotlin.text.StringsKt.isBlank(v8_15))) {
                        v4_3.add(v7_14);
                    }
                }
            }
            if (!v4_3.isEmpty()) {
                androidx.lifecycle.MutableLiveData v0_12 = v4_3.size();
                long v7_5 = 0;
                while (v7_5 < v0_12) {
                    int v8_0 = v4_3.get(v7_5);
                    v7_5++;
                    int v8_1 = ((vl4) v8_0);
                    if (!this.isValidTimePeriod(v8_1.b(), v8_1.a())) {
                        androidx.lifecycle.MutableLiveData v0_14 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                        if (v0_14 != null) {
                            androidx.lifecycle.MutableLiveData v0_15 = v0_14.getToastLd();
                            if (v0_15 != null) {
                                v0_15.postValue(this.getString(com.yunke.lib_common.R$string.start_time_less_than_end));
                                return 0;
                            }
                        }
                    }
                }
                androidx.lifecycle.MutableLiveData v0_17 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                if (v0_17 != null) {
                    v0_17.z = v4_3;
                }
                long v7_7;
                androidx.lifecycle.MutableLiveData v0_18 = v4_3.iterator();
                if (v0_18.hasNext()) {
                    v7_7 = v0_18.next();
                    if (v0_18.hasNext()) {
                        int v8_8 = this.parseMinutesOfDay(((vl4) v7_7).b());
                        do {
                            long v9_1 = v0_18.next();
                            java.util.Iterator v10_3 = this.parseMinutesOfDay(((vl4) v9_1).b());
                            if (v8_8 > v10_3) {
                                v7_7 = v9_1;
                                v8_8 = v10_3;
                            }
                        } while(v0_18.hasNext());
                    }
                } else {
                    v7_7 = 0;
                }
                long v9_3;
                long v7_8 = ((vl4) v7_7);
                if (v7_8 == 0) {
                    v9_3 = 0;
                } else {
                    v9_3 = v7_8.b();
                }
                androidx.lifecycle.MutableLiveData v0_22;
                java.util.Iterator v10_4 = v4_3.iterator();
                if (v10_4.hasNext()) {
                    v0_22 = v10_4.next();
                    if (v10_4.hasNext()) {
                        long v4_9 = this.parseMinutesOfDay(((vl4) v0_22).a());
                        do {
                            long v7_9 = v10_4.next();
                            int v8_12 = this.parseMinutesOfDay(((vl4) v7_9).a());
                            if (v4_9 < v8_12) {
                                v0_22 = v7_9;
                                v4_9 = v8_12;
                            }
                        } while(v10_4.hasNext());
                    }
                } else {
                    v0_22 = 0;
                }
                androidx.lifecycle.MutableLiveData v0_23 = ((vl4) v0_22);
                if (v0_23 != null) {
                    v1_1 = v0_23.a();
                }
                if ((this.scheduledStartDate > 0) && ((v9_3 != 0) && (v9_3.length() != 0))) {
                    long v7_13 = this.toTimeOfDay(this.scheduledStartDate, v9_3);
                } else {
                    v7_13 = this.scheduledStartDate;
                }
                if ((this.scheduledEndDate > 0) && ((v1_1 != 0) && (v1_1.length() != 0))) {
                    androidx.lifecycle.MutableLiveData v0_30 = this.toTimeOfDay(this.scheduledEndDate, v1_1);
                } else {
                    v0_30 = this.scheduledEndDate;
                }
                if ((v7_13 <= 0) || ((v0_30 <= 0) || (v0_30 > v7_13))) {
                    com.yunke.aioutbound.view.task.create.CreateTaskViewModel v2_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                    if (v2_1 != null) {
                        v2_1.A = v7_13;
                    }
                    String v11_3 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                    if (v11_3 != null) {
                        v11_3.B = v0_30;
                        return 1;
                    }
                    return 1;
                } else {
                    androidx.lifecycle.MutableLiveData v0_32 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                    if (v0_32 != null) {
                        androidx.lifecycle.MutableLiveData v0_33 = v0_32.getToastLd();
                        if (v0_33 != null) {
                            v0_33.postValue(this.getString(com.yunke.lib_common.R$string.start_time_less_than_end));
                        }
                    }
                }
            }
            return 0;
        }
        return 1;
    }

    private final void clearList()
    {
        this.customerList.clear();
        this.phoneList.clear();
        this.execlDataList.clear();
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v1_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v1_2 != null) {
            v1_2.h = "";
        }
        return;
    }

    private final void clueResult(java.util.ArrayList p3, String p4, com.yunke.aioutbound.bean.SeasTypeEnum p5)
    {
        int v0_0 = this.currClueSwitchBean;
        if (v0_0 != 0) {
            int v0_1 = v0_0.getClueType();
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v1_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_1 != null) {
                v1_1.f(v0_1, p3, p5);
            }
            this.setClueText(p4, this.currClueSwitchBean, p5);
        }
        return;
    }

    private final String getCurrentMinuteTime()
    {
        String v2_0 = java.util.Calendar.getInstance();
        return String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_0.get(11)), Integer.valueOf(v2_0.get(12))}), 2));
    }

    private final int getDefaultTimePickerPosition(String p3, vl4 p4)
    {
        String v3_4;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, this.getString(com.yunke.lib_common.R$string.start_time))) {
            if (p4.a().length() <= 0) {
                String v3_3;
                if (p4.b().length() <= 0) {
                    v3_3 = this.getCurrentMinuteTime();
                } else {
                    v3_3 = p4.b();
                }
                v3_4 = com.yunke.lib_common.util.DateUtil.INSTANCE.getNextTimeInterval(this.TIME_PATTERN, v3_3, 5);
            } else {
                v3_4 = p4.a();
            }
        } else {
            if (p4.b().length() <= 0) {
                v3_4 = this.getCurrentMinuteTime();
            } else {
                v3_4 = p4.b();
            }
        }
        int v2_3 = Integer.valueOf(this.mTimePeriodList.indexOf(v3_4));
        if (v2_3.intValue() < 0) {
            v2_3 = 0;
        }
        if (v2_3 == 0) {
            return 0;
        } else {
            return v2_3.intValue();
        }
    }

    private final void importCustomers()
    {
        android.content.Context v0_0 = this.customerIds;
        if ((v0_0 == null) || ((v0_0.isEmpty() ^ 1) != 1)) {
            android.content.Context v0_3 = this.getContext();
            android.os.Bundle v1_0 = new android.os.Bundle();
            v1_0.putString("title", ((jz0) this.sourceList.get(this.currPosition)).c());
            ee.z(v0_3, "/App/SelectCustomerActivity", v1_0, v0_3);
            return;
        } else {
            return;
        }
    }

    private final void initScheduledTimePeriod()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = "00:00";
        androidx.recyclerview.widget.RecyclerView v2_4 = 0;
        while (v2_4 < 1440) {
            this.mTimePeriodList.add(v0_0);
            v0_0 = com.yunke.lib_common.util.DateUtil.INSTANCE.getNextTimeInterval(this.TIME_PATTERN, v0_0, 1);
            v2_4++;
        }
        this.mScheduledTimePeriodAdapter = new com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter(this.mScheduledTimePeriodListener);
        androidx.recyclerview.widget.RecyclerView v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v2_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v2_2 != null) {
            androidx.recyclerview.widget.RecyclerView v2_3 = v2_2.scheduledLayout;
            if (v2_3 != null) {
                androidx.recyclerview.widget.RecyclerView v2_5 = v2_3.timePeriodRv;
                if (v2_5 != null) {
                    ee.x(v0_2, 0, v0_2, 0, v2_5);
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.scheduledLayout;
            if (v0_5 != null) {
                androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.timePeriodRv;
                if (v0_6 != null) {
                    v0_6.setAdapter(this.mScheduledTimePeriodAdapter);
                }
            }
        }
        this.addScheduledTimePeriod();
        return;
    }

    private final boolean isValidTimePeriod(String p3, String p4)
    {
        if ((p3 == 0) || ((kotlin.text.StringsKt.isBlank(p3)) || ((p4 == null) || ((kotlin.text.StringsKt.isBlank(p4)) || (this.parseMinutesOfDay(p3) >= this.parseMinutesOfDay(p4)))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$1$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void numberSource()
    {
        if (this.mDialog == null) {
            com.yunke.aioutbound.dialog.DataListDialog v0_2 = new com.yunke.aioutbound.dialog.DataListDialog(this.getContext());
            v0_2.g(this.sourceList);
            v0_2.c().setOnItemClickListener(new cq0(this));
            this.mDialog = v0_2;
        }
        com.yunke.aioutbound.dialog.DataListDialog v3_1 = this.mDialog;
        if (v3_1 != null) {
            v3_1.f();
        }
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$9(p0, p1);
        return;
    }

    private final void onFinish()
    {
        oz4.h();
        this.finish();
        this.exitFromRight();
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    private final int parseMinutesOfDay(String p3)
    {
        int v3_4;
        int v1 = 0;
        Integer v2_1 = kotlin.text.StringsKt.S(kotlin.text.StringsKt.trim(p3).toString(), new String[] {":"}), 0, 6);
        int v3_2 = ((String) kotlin.collections.CollectionsKt.getOrNull(v2_1, 0));
        if (v3_2 == 0) {
            v3_4 = 0;
        } else {
            int v3_3 = kotlin.text.StringsKt.toIntOrNull(v3_2);
            if (v3_3 == 0) {
            } else {
                v3_4 = v3_3.intValue();
            }
        }
        Integer v2_3 = ((String) kotlin.collections.CollectionsKt.getOrNull(v2_1, 1));
        if (v2_3 != null) {
            Integer v2_4 = kotlin.text.StringsKt.toIntOrNull(v2_3);
            if (v2_4 != null) {
                v1 = v2_4.intValue();
            }
        }
        return ((v3_4 * 60) + v1);
    }

    private final void preciseClue()
    {
        ee.z(this.getContext(), "/App/PreciseClueActivity", 0, this.getContext());
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$11(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$13(p0);
    }

    private final void saveTask()
    {
        if (this.applyScheduledConfig()) {
            String v1_102 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_102 != null) {
                v1_102.r = this.isClueFlowEnabled;
            }
            String v1_7 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_7 != null) {
                v1_7.s = this.isForceClueTransfer;
            }
            String v1_27 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_27 != null) {
                v1_27.t = this.isPersonalizedEnabled;
            }
            String v1_37 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_37 != null) {
                int v4_4;
                int v4_1 = this.selectedIntentionTemplate;
                if (v4_1 == 0) {
                    v4_4 = 0;
                } else {
                    int v4_3 = v4_1.getId();
                    if (v4_3 == 0) {
                    } else {
                        v4_4 = v4_3.longValue();
                    }
                }
                v1_37.u = v4_4;
            }
            String v1_68 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
            if (v1_68 != null) {
                int v4_7;
                int v4_5 = this.selectedCustomTemplate;
                if (v4_5 == 0) {
                    v4_7 = 0;
                } else {
                    int v4_6 = v4_5.getId();
                    if (v4_6 == 0) {
                    } else {
                        v4_7 = v4_6.longValue();
                    }
                }
                v1_68.v = v4_7;
            }
            if (this.taskCustomerList.isEmpty()) {
                String v1_100 = this.jingClueCustomerList;
                java.util.List v5_0 = 0;
                int v6_18 = 1;
                if ((v1_100 == null) || ((((java.util.Collection) v1_100).isEmpty() ^ 1) != 1)) {
                    String v1_105 = this.jingCluePhoneList;
                    if ((v1_105 == null) || ((((java.util.Collection) v1_105).isEmpty() ^ 1) != 1)) {
                        String v1_109 = this.skbClueIdList;
                        if ((v1_109 == null) || ((((java.util.Collection) v1_109).isEmpty() ^ 1) != 1)) {
                            String v1_113 = this.customerIds;
                            if ((v1_113 == null) || ((v1_113.isEmpty() ^ v6_18) != v6_18)) {
                                if ((this.mCustomerSourceEnum != com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE) || (this.preciseClueTaskBeans == null)) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.selectTypeText, this.getString(com.yunke.lib_common.R$string.manually_create))) {
                                        java.util.List v5_15 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                                        if (v5_15 != null) {
                                            String v7_0;
                                            int v6_0 = this.getContext();
                                            String v1_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                                            if (v1_1 == null) {
                                                v7_0 = "";
                                            } else {
                                                String v1_2 = v1_1.nameLayout;
                                                if (v1_2 == null) {
                                                } else {
                                                    String v1_3 = v1_2.etName;
                                                    if (v1_3 == null) {
                                                    } else {
                                                        String v1_5 = v1_3.getText();
                                                        if (v1_5 == null) {
                                                        } else {
                                                            String v1_6 = v1_5.toString();
                                                            if (v1_6 != null) {
                                                                v7_0 = v1_6;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v5_15.e(v6_0, v7_0, this.customerList, 0, this.mCustomerSourceEnum, 0, this.mRedialCount);
                                        }
                                    } else {
                                        if (!((java.util.Collection) this.phoneList).isEmpty()) {
                                            this.execlDataList.clear();
                                            String v1_13 = ((Iterable) this.phoneList);
                                            kotlinx.coroutines.CoroutineScope v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_13));
                                            String v1_14 = v1_13.iterator();
                                            while (v1_14.hasNext()) {
                                                v2_1.add(Boolean.valueOf(this.execlDataList.add(new com.yunke.module_api.bean.PhoneCustomersBean("", ((String) v1_14.next()), ""))));
                                            }
                                        }
                                        String v7_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                                        if (v7_2 != null) {
                                            String v9_1;
                                            android.text.Editable v8_1 = this.getContext();
                                            String v1_17 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                                            if (v1_17 == null) {
                                                v9_1 = "";
                                            } else {
                                                String v1_18 = v1_17.nameLayout;
                                                if (v1_18 == null) {
                                                } else {
                                                    String v1_19 = v1_18.etName;
                                                    if (v1_19 == null) {
                                                    } else {
                                                        String v1_20 = v1_19.getText();
                                                        if (v1_20 == null) {
                                                        } else {
                                                            String v1_21 = v1_20.toString();
                                                            if (v1_21 != null) {
                                                                v9_1 = v1_21;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            String v1_22 = this.skbClueIdList;
                                            if ((v1_22 != null) && ((((java.util.Collection) v1_22).isEmpty() ^ 1) == 1)) {
                                                v5_0 = this.skbClueIdList;
                                            }
                                            v7_2.d(v8_1, v9_1, this.execlDataList, this.mCustomerSourceEnum, v5_0, this.mRedialCount);
                                            return;
                                        }
                                    }
                                } else {
                                    int v6_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                                    if (v6_2 != 0) {
                                        String v7_4;
                                        String v9_2 = this.getContext();
                                        String v1_30 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                                        if (v1_30 == null) {
                                            v7_4 = "";
                                        } else {
                                            String v1_32 = v1_30.nameLayout;
                                            if (v1_32 == null) {
                                            } else {
                                                String v1_33 = v1_32.etName;
                                                if (v1_33 == null) {
                                                } else {
                                                    String v1_34 = v1_33.getText();
                                                    if (v1_34 == null) {
                                                    } else {
                                                        String v1_35 = v1_34.toString();
                                                        if (v1_35 != null) {
                                                            v7_4 = v1_35;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        android.text.Editable v8_4 = this.preciseClueTaskBeans;
                                        v8_4.getClass();
                                        v9_2.getClass();
                                        if (v7_4.length() != 0) {
                                            if ((!v6_2.q) || ((v6_2.A != 0) && (v6_2.B != 0))) {
                                                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new br0(v6_2, v7_4, v8_4, v9_2, 0), 2, 0);
                                                return;
                                            } else {
                                                v6_2.getToastLd().postValue(v9_2.getString(com.yunke.lib_common.R$string.please_select_scheduled_task_date));
                                                return;
                                            }
                                        } else {
                                            v6_2.getToastLd().postValue(v9_2.getString(com.yunke.lib_common.R$string.please_enter_the_task_name));
                                            return;
                                        }
                                    }
                                }
                            } else {
                                int v6_5 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                                if (v6_5 != 0) {
                                    android.text.Editable v8_5;
                                    String v7_6 = this.getContext();
                                    String v1_44 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                                    if (v1_44 == null) {
                                        v8_5 = "";
                                    } else {
                                        String v1_45 = v1_44.nameLayout;
                                        if (v1_45 == null) {
                                        } else {
                                            String v1_46 = v1_45.etName;
                                            if (v1_46 == null) {
                                            } else {
                                                String v1_47 = v1_46.getText();
                                                if (v1_47 == null) {
                                                } else {
                                                    String v1_48 = v1_47.toString();
                                                    if (v1_48 != null) {
                                                        v8_5 = v1_48;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    String v9_3 = this.customerIds;
                                    br0 v12_2 = this.mCustomerSourceEnum;
                                    int v13_1 = this.mRedialCount;
                                    v7_6.getClass();
                                    v12_2.getClass();
                                    if (v8_5.length() != 0) {
                                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_5), kotlinx.coroutines.Dispatchers.getIO(), 0, new cr0(v6_5, v7_6, v8_5, v9_3, 0, 0, v12_2, v13_1, 0, 0, 0), 2, 0);
                                        return;
                                    } else {
                                        v6_5.getToastLd().postValue(v7_6.getString(com.yunke.lib_common.R$string.please_enter_the_task_name));
                                        return;
                                    }
                                }
                            }
                        } else {
                            this.execlDataList.clear();
                            String v1_52 = this.skbClueIdList;
                            if (v1_52 != null) {
                                String v1_53 = ((Iterable) v1_52);
                                kotlinx.coroutines.CoroutineScope v2_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_53));
                                String v1_54 = v1_53.iterator();
                                while (v1_54.hasNext()) {
                                    v2_8.add(Boolean.valueOf(this.execlDataList.add(new com.yunke.module_api.bean.PhoneCustomersBean("", ((String) v1_54.next()), ""))));
                                }
                            }
                            java.util.List v5_6 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                            if (v5_6 != null) {
                                String v7_8;
                                int v6_7 = this.getContext();
                                String v1_57 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                                if (v1_57 == null) {
                                    v7_8 = "";
                                } else {
                                    String v1_58 = v1_57.nameLayout;
                                    if (v1_58 == null) {
                                    } else {
                                        String v1_59 = v1_58.etName;
                                        if (v1_59 == null) {
                                        } else {
                                            String v1_60 = v1_59.getText();
                                            if (v1_60 == null) {
                                            } else {
                                                String v1_61 = v1_60.toString();
                                                if (v1_61 != null) {
                                                    v7_8 = v1_61;
                                                }
                                            }
                                        }
                                    }
                                }
                                android.text.Editable v8_6 = this.execlDataList;
                                int v10_4 = this.skbClueIdList;
                                v10_4.getClass();
                                v5_6.d(v6_7, v7_8, v8_6, com.yunke.aioutbound.bean.CustomerSourceEnum.SKB_CLUE, v10_4, this.mRedialCount);
                                return;
                            }
                        }
                    } else {
                        this.execlDataList.clear();
                        String v1_63 = this.jingCluePhoneList;
                        if (v1_63 != null) {
                            String v1_64 = ((Iterable) v1_63);
                            kotlinx.coroutines.CoroutineScope v2_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_64));
                            String v1_66 = v1_64.iterator();
                            while (v1_66.hasNext()) {
                                v2_10.add(Boolean.valueOf(this.execlDataList.add(new com.yunke.module_api.bean.PhoneCustomersBean("", ((String) v1_66.next()), ""))));
                            }
                        }
                        java.util.List v5_9 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                        if (v5_9 != null) {
                            String v7_9;
                            int v6_10 = this.getContext();
                            String v1_70 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                            if (v1_70 == null) {
                                v7_9 = "";
                            } else {
                                String v1_71 = v1_70.nameLayout;
                                if (v1_71 == null) {
                                } else {
                                    String v1_72 = v1_71.etName;
                                    if (v1_72 == null) {
                                    } else {
                                        String v1_73 = v1_72.getText();
                                        if (v1_73 == null) {
                                        } else {
                                            String v1_74 = v1_73.toString();
                                            if (v1_74 != null) {
                                                v7_9 = v1_74;
                                            }
                                        }
                                    }
                                }
                            }
                            v5_9.d(v6_10, v7_9, this.execlDataList, com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE, 0, this.mRedialCount);
                            return;
                        }
                    }
                } else {
                    this.execlDataList.clear();
                    String v1_76 = this.execlDataList;
                    kotlinx.coroutines.CoroutineScope v2_11 = this.jingClueCustomerList;
                    v2_11.getClass();
                    v1_76.addAll(((java.util.Collection) v2_11));
                    String v7_11 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                    if (v7_11 != null) {
                        String v9_6;
                        android.text.Editable v8_8 = this.getContext();
                        String v1_79 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                        if (v1_79 == null) {
                            v9_6 = "";
                        } else {
                            String v1_80 = v1_79.nameLayout;
                            if (v1_80 == null) {
                            } else {
                                String v1_81 = v1_80.etName;
                                if (v1_81 == null) {
                                } else {
                                    String v1_82 = v1_81.getText();
                                    if (v1_82 == null) {
                                    } else {
                                        String v1_83 = v1_82.toString();
                                        if (v1_83 != null) {
                                            v9_6 = v1_83;
                                        }
                                    }
                                }
                            }
                        }
                        String v1_84 = this.skbClueIdList;
                        if ((v1_84 != null) && ((((java.util.Collection) v1_84).isEmpty() ^ 1) == 1)) {
                            v5_0 = this.skbClueIdList;
                        }
                        v7_11.d(v8_8, v9_6, this.execlDataList, this.mCustomerSourceEnum, v5_0, this.mRedialCount);
                        return;
                    }
                }
            } else {
                this.execlDataList.clear();
                String v1_89 = this.taskCustomerList;
                kotlinx.coroutines.CoroutineScope v2_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_89));
                kotlinx.coroutines.CoroutineDispatcher v3_21 = v1_89.size();
                java.util.List v5_11 = 0;
                while (v5_11 < v3_21) {
                    int v6_14 = v1_89.get(v5_11);
                    v5_11++;
                    int v6_15 = ((com.yunke.module_api.bean.TaskDetailBean) v6_14);
                    v2_14.add(Boolean.valueOf(this.execlDataList.add(new com.yunke.module_api.bean.PhoneCustomersBean(v6_15.getCustomerName(), v6_15.getCellphone(), v6_15.getCustomerCompany(), "", v6_15.getOtherInfo(), v6_15.getAdditionalNotes()))));
                }
                java.util.List v5_13 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
                if (v5_13 != null) {
                    String v7_12;
                    int v6_13 = this.getContext();
                    String v1_92 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v1_92 == null) {
                        v7_12 = "";
                    } else {
                        String v1_93 = v1_92.nameLayout;
                        if (v1_93 == null) {
                        } else {
                            String v1_94 = v1_93.etName;
                            if (v1_94 == null) {
                            } else {
                                String v1_95 = v1_94.getText();
                                if (v1_95 == null) {
                                } else {
                                    String v1_97 = v1_95.toString();
                                    if (v1_97 != null) {
                                        v7_12 = v1_97;
                                    }
                                }
                            }
                        }
                    }
                    v5_13.d(v6_13, v7_12, this.execlDataList, this.mCustomerSourceEnum, 0, this.mRedialCount);
                    return;
                }
            }
        }
        return;
    }

    private final void seaCustomers()
    {
        ee.z(this.getContext(), "/App/SeaCustomerActivity", 0, this.getContext());
        return;
    }

    private final void selectTimePeriod(String p4, vl4 p5, int p6)
    {
        dq0 v0_0 = this.getDefaultTimePickerPosition(p4, p5);
        com.yunke.aioutbound.dialog.TimePeriodWheelDialog v1_1 = new com.yunke.aioutbound.dialog.TimePeriodWheelDialog(this.getContext());
        v1_1.c();
        v1_1.e(p4);
        v1_1.d(this.mTimePeriodList, v0_0);
        v1_1.b = new dq0(this, p4, p5, p6);
        return;
    }

    private final void setCallSetting()
    {
        this.callNumList.clear();
        com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_5 = 1;
        while(true) {
            com.yunke.aioutbound.databinding.ActivityCreateTaskBinding v3 = 0;
            if (v1_5 >= 4) {
                break;
            }
            eq0 v2_5 = this.callNumList;
            int v5_1 = this.getContext().getString(com.yunke.lib_common.R$string.number_s, new Object[] {String.valueOf(v1_5)}));
            v5_1.getClass();
            int v4_2 = new com.yunke.module_api.bean.SystemTagBean(v1_5, v5_1, "");
            if (v1_5 == 2) {
                v3 = 1;
            }
            v4_2.setSelected(v3);
            v2_5.add(v4_2);
            v1_5++;
        }
        androidx.recyclerview.widget.RecyclerView v0_11 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_11 != null) {
            androidx.recyclerview.widget.RecyclerView v0_1 = v0_11.callSettingLayout;
            if (v0_1 != null) {
                androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.numberRv;
                if (v0_2 != null) {
                    v0_2.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_4 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_6 = v1_4.callSettingLayout;
            if (v1_6 != null) {
                com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_7 = v1_6.numberRv;
                if (v1_7 != null) {
                    ee.x(0, v0_5, 0, v0_5, v1_7);
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.callSettingLayout;
            if (v0_8 != null) {
                androidx.recyclerview.widget.RecyclerView v0_9 = v0_8.numberRv;
                if (v0_9 != null) {
                    com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_9 = new com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter();
                    v1_9.setList(this.callNumList);
                    v1_9.setOnItemClickListener(new eq0(this, v1_9));
                    v0_9.setAdapter(v1_9);
                }
            }
        }
        return;
    }

    private final void setClueFlowEnabled(boolean p5)
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_4 = v0_1.rgLayout;
            if (v0_4 != 0) {
                int v1_1;
                if (p5 == null) {
                    v1_1 = 1056964608;
                } else {
                    v1_1 = 1065353216;
                }
                v0_4.setAlpha(v1_1);
                int v1_0 = v0_4.getChildCount();
                int v2 = 0;
                while (v2 < v1_0) {
                    v0_4.getChildAt(v2).setEnabled(p5);
                    v2++;
                }
                if (p5 == null) {
                    android.widget.TextView v5_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v5_2 != null) {
                        android.widget.TextView v5_3 = v5_2.rbClueType;
                        if (v5_3 != null) {
                            v5_3.setChecked(1);
                        }
                    }
                    android.widget.TextView v5_5 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v5_5 != null) {
                        android.widget.TextView v5_6 = v5_5.tvSelectHigh;
                        if (v5_6 != null) {
                            v5_6.setVisibility(8);
                        }
                    }
                    android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v4_2 != null) {
                        android.widget.TextView v4_3 = v4_2.tvSelectEmployee;
                        if (v4_3 != null) {
                            v4_3.setVisibility(8);
                        }
                    }
                }
            }
        }
        return;
    }

    private final void setClueText(String p9, com.yunke.aioutbound.bean.ClueSwitchBean p10, com.yunke.aioutbound.bean.SeasTypeEnum p11)
    {
        java.util.Iterator v0_0 = this.mClueSwitchAdapter;
        int v1_0 = 0;
        if (v0_0 != null) {
            java.util.Iterator v0_2 = v0_0.getList();
            if (v0_2 != null) {
                java.util.Iterator v0_3 = ((Iterable) v0_2);
                java.util.ArrayList v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
                java.util.Iterator v0_1 = v0_3.iterator();
                int v3_0 = 0;
                while (v0_1.hasNext()) {
                    com.yunke.aioutbound.bean.ClueSwitchBean v4_1 = v0_1.next();
                    int v5 = (v3_0 + 1);
                    if (v3_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.aioutbound.bean.ClueSwitchBean v4_2 = ((com.yunke.aioutbound.bean.ClueSwitchBean) v4_1);
                    if ((p10 != null) && (v4_2.getClueType() == p10.getClueType())) {
                        v4_2.setText(p9);
                        v4_2.setSeasType(p11.getType());
                        v1_0 = v3_0;
                    }
                    v2_0.add(kotlin.Unit.INSTANCE);
                    v3_0 = v5;
                }
            }
        }
        com.yunke.aioutbound.view.task.create.ClueSwitchAdapter v8_1 = this.mClueSwitchAdapter;
        if (v8_1 != null) {
            v8_1.notifyItemChanged(v1_0);
        }
        return;
    }

    private final void setData()
    {
        android.widget.TextView v0_15;
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        String v1_0 = 0;
        if (v0_1 == null) {
            v0_15 = 0;
        } else {
            android.widget.TextView v0_11 = v0_1.nameLayout;
            if (v0_11 == null) {
            } else {
                v0_15 = v0_11.tvCount;
            }
        }
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v2_1 != 0) {
            int v2_2 = v2_1.nameLayout;
            if (v2_2 != 0) {
                v1_0 = v2_2.etName;
            }
        }
        this.setTextStyle(v0_15, v1_0, "0", 50);
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.numberLayout;
            if (v0_4 != null) {
                android.widget.TextView v0_5 = v0_4.tvTitle;
                if (v0_5 != null) {
                    v0_5.setText(this.getString(com.yunke.lib_common.R$string.number_source));
                }
            }
        }
        android.widget.TextView v0_7 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_7 != null) {
            android.widget.TextView v0_8 = v0_7.numberLayout;
            if (v0_8 != null) {
                android.widget.TextView v0_9 = v0_8.tvName;
                if (v0_9 != null) {
                    v0_9.setText(this.getString(com.yunke.lib_common.R$string.please_select_the_source_of_the_number));
                }
            }
        }
        android.widget.TextView v0_10 = this.sourceList;
        int v2_5 = this.getString(com.yunke.lib_common.R$string.high_seas_customers);
        v2_5.getClass();
        v0_10.add(new jz0(v2_5, 0, 0));
        android.widget.TextView v0_12 = this.sourceList;
        int v2_7 = this.getString(com.yunke.lib_common.R$string.select_customer);
        v2_7.getClass();
        v0_12.add(new jz0(v2_7, 0, 0));
        this.preciseSourceIndex = 2;
        android.widget.TextView v0_14 = this.sourceList;
        int v2_9 = this.getString(com.yunke.lib_common.R$string.manually_create);
        v2_9.getClass();
        v0_14.add(new jz0(v2_9, 0, 0));
        android.widget.TextView v0_16 = this.createPhoneList;
        int v2_11 = this.getString(com.yunke.lib_common.R$string.manually_create_the_number);
        v2_11.getClass();
        v0_16.add(new jz0(v2_11, ep3.ic_manually_create_the_number, 0));
        android.widget.TextView v0_17 = this.createPhoneList;
        int v2_13 = this.getString(com.yunke.lib_common.R$string.photo_identification_number);
        v2_13.getClass();
        v0_17.add(new jz0(v2_13, ep3.ic_photo_identification_number, 0));
        android.widget.TextView v0_18 = this.createPhoneList;
        String v5_1 = this.getString(com.yunke.lib_common.R$string.import_data_files);
        v5_1.getClass();
        v0_18.add(new jz0(v5_1, ep3.ic_import_data_files, 0));
        return;
    }

    private final void setDataSource()
    {
        if (this.jingCluePhoneList == null) {
            this.jingCluePhoneList = this.getIntent().getStringArrayListExtra("jingCluePhoneList");
        }
        StringBuilder v1_5 = 0;
        if (this.jingClueCustomerList == null) {
            android.widget.EditText v0_25;
            android.widget.EditText v0_16 = this.getIntent().getSerializableExtra("jingClueCustomerList");
            if (!(v0_16 instanceof java.util.ArrayList)) {
                v0_25 = 0;
            } else {
                v0_25 = ((java.util.ArrayList) v0_16);
            }
            this.jingClueCustomerList = v0_25;
        }
        if (this.skbClueIdList == null) {
            this.skbClueIdList = this.getIntent().getStringArrayListExtra("skbClueIdList");
        }
        Object[] v2_12 = com.yunke.aioutbound.bean.CustomerSourceEnum.SKB_CLUE;
        this.customerSourceType = this.getIntent().getIntExtra("customerSourceType", v2_12.getType());
        android.widget.EditText v0_84 = this.jingClueCustomerList;
        if ((v0_84 == null) || ((((java.util.Collection) v0_84).isEmpty() ^ 1) != 1)) {
            android.widget.EditText v0_99 = this.jingCluePhoneList;
            if ((v0_99 == null) || ((((java.util.Collection) v0_99).isEmpty() ^ 1) != 1)) {
                android.widget.EditText v0_103 = this.skbClueIdList;
                if ((v0_103 == null) || ((((java.util.Collection) v0_103).isEmpty() ^ 1) != 1)) {
                    android.widget.EditText v0_108 = this.customerIds;
                    if ((v0_108 == null) || ((v0_108.isEmpty() ^ Long v4_10) != 1)) {
                        android.widget.EditText v0_111 = this.taskCustomerListJson;
                        if ((v0_111 != null) && (v0_111.length() > 0)) {
                            this.taskCustomerList.clear();
                            android.widget.EditText v0_114 = this.taskCustomerListJson;
                            StringBuilder v1_38 = new com.yunke.aioutbound.view.task.create.CreateTaskActivity$setDataSource$1().getType();
                            v1_38.getClass();
                            android.widget.EditText v0_117 = ((java.util.List) com.yunke.lib_common.util.GSonUtil.fromJson(v0_114, v1_38));
                            if (v0_117 != null) {
                                this.taskCustomerList.addAll(((java.util.Collection) v0_117));
                            }
                            android.widget.EditText v0_120 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                            if (v0_120 != null) {
                                android.widget.EditText v0_121 = v0_120.numberLayout;
                                if (v0_121 != null) {
                                    android.widget.EditText v0_122 = v0_121.inputLayout;
                                    if (v0_122 != null) {
                                        v0_122.setVisibility(8);
                                    }
                                }
                            }
                            android.widget.EditText v0_124 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                            if (v0_124 != null) {
                                android.widget.EditText v0_1 = v0_124.numberLayout;
                                if (v0_1 != null) {
                                    android.widget.EditText v0_2 = v0_1.rootView;
                                    if (v0_2 != null) {
                                        v0_2.setVisibility(8);
                                    }
                                }
                            }
                            android.widget.EditText v0_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                            if (v0_4 != null) {
                                android.widget.EditText v0_5 = v0_4.numberLayout;
                                if (v0_5 != null) {
                                    android.widget.EditText v0_6 = v0_5.tvName;
                                    if (v0_6 != null) {
                                        v0_6.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(this.taskCustomerList.size())})));
                                    }
                                }
                            }
                            android.widget.EditText v0_9 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                            if (v0_9 != null) {
                                android.widget.EditText v0_10 = v0_9.nameLayout;
                                if (v0_10 != null) {
                                    android.widget.EditText v0_11 = v0_10.etName;
                                    if (v0_11 != null) {
                                        String v7_1 = this.taskName;
                                        StringBuilder v1_3 = new StringBuilder();
                                        v1_3.append(v7_1);
                                        v1_3.append("_2");
                                        v0_11.setText(v1_3.toString());
                                    }
                                }
                            }
                        }
                    } else {
                        android.widget.EditText v0_13 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                        if (v0_13 != null) {
                            android.widget.EditText v0_14 = v0_13.numberLayout;
                            if (v0_14 != null) {
                                android.widget.EditText v0_15 = v0_14.inputLayout;
                                if (v0_15 != null) {
                                    v0_15.setVisibility(8);
                                }
                            }
                        }
                        android.widget.EditText v0_18 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                        if (v0_18 != null) {
                            android.widget.EditText v0_19 = v0_18.numberLayout;
                            if (v0_19 != null) {
                                android.widget.EditText v0_20 = v0_19.rootView;
                                if (v0_20 != null) {
                                    v0_20.setVisibility(8);
                                }
                            }
                        }
                        android.widget.EditText v0_22 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                        if (v0_22 != null) {
                            android.widget.EditText v0_23 = v0_22.numberLayout;
                            if (v0_23 != null) {
                                android.widget.EditText v0_24 = v0_23.tvName;
                                if (v0_24 != null) {
                                    Long v4_0 = this.customerIds;
                                    if (v4_0 != null) {
                                        v1_5 = Integer.valueOf(v4_0.size());
                                    }
                                    v0_24.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(v1_5)})));
                                }
                            }
                        }
                        android.widget.EditText v0_27 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                        if (v0_27 != null) {
                            android.widget.EditText v0_28 = v0_27.nameLayout;
                            if (v0_28 != null) {
                                android.widget.EditText v0_29 = v0_28.etName;
                                if (v0_29 != null) {
                                    v0_29.setText(this.getString(com.yunke.lib_common.R$string.task_default_name_with_time, new Object[] {com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyyMMddHHmmss"}))})));
                                    return;
                                }
                            }
                        }
                    }
                    return;
                } else {
                    android.widget.EditText v0_31 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v0_31 != null) {
                        android.widget.EditText v0_33 = v0_31.numberLayout;
                        if (v0_33 != null) {
                            android.widget.EditText v0_34 = v0_33.inputLayout;
                            if (v0_34 != null) {
                                v0_34.setVisibility(8);
                            }
                        }
                    }
                    android.widget.EditText v0_36 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v0_36 != null) {
                        android.widget.EditText v0_37 = v0_36.numberLayout;
                        if (v0_37 != null) {
                            android.widget.EditText v0_38 = v0_37.rootView;
                            if (v0_38 != null) {
                                v0_38.setVisibility(8);
                            }
                        }
                    }
                    android.widget.EditText v0_40 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v0_40 != null) {
                        android.widget.EditText v0_41 = v0_40.numberLayout;
                        if (v0_41 != null) {
                            android.widget.EditText v0_42 = v0_41.tvName;
                            if (v0_42 != null) {
                                Long v5_0 = this.skbClueIdList;
                                if (v5_0 != null) {
                                    v1_5 = Integer.valueOf(v5_0.size());
                                }
                                v0_42.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(v1_5)})));
                            }
                        }
                    }
                    android.widget.EditText v0_45 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                    if (v0_45 != null) {
                        android.widget.EditText v0_46 = v0_45.nameLayout;
                        if (v0_46 != null) {
                            android.widget.EditText v0_47 = v0_46.etName;
                            if (v0_47 != null) {
                                v0_47.setText(this.getString(com.yunke.lib_common.R$string.task_default_name_with_time, new Object[] {com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyyMMddHHmmss"}))})));
                            }
                        }
                    }
                    this.mCustomerSourceEnum = v2_12;
                    android.widget.EditText v0_50 = this.getString(com.yunke.lib_common.R$string.manually_create);
                    v0_50.getClass();
                    this.selectTypeText = v0_50;
                    android.widget.EditText v0_51 = this.phoneList;
                    StringBuilder v1_16 = this.skbClueIdList;
                    v1_16.getClass();
                    v0_51.addAll(((java.util.Collection) v1_16));
                    this.setNumber();
                    return;
                }
            } else {
                android.widget.EditText v0_53 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                if (v0_53 != null) {
                    android.widget.EditText v0_54 = v0_53.numberLayout;
                    if (v0_54 != null) {
                        android.widget.EditText v0_55 = v0_54.inputLayout;
                        if (v0_55 != null) {
                            v0_55.setVisibility(8);
                        }
                    }
                }
                android.widget.EditText v0_57 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                if (v0_57 != null) {
                    android.widget.EditText v0_58 = v0_57.numberLayout;
                    if (v0_58 != null) {
                        android.widget.EditText v0_59 = v0_58.rootView;
                        if (v0_59 != null) {
                            v0_59.setVisibility(8);
                        }
                    }
                }
                android.widget.EditText v0_63 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                if (v0_63 != null) {
                    android.widget.EditText v0_64 = v0_63.numberLayout;
                    if (v0_64 != null) {
                        android.widget.EditText v0_65 = v0_64.tvName;
                        if (v0_65 != null) {
                            Long v4_5 = this.jingCluePhoneList;
                            if (v4_5 != null) {
                                v1_5 = Integer.valueOf(v4_5.size());
                            }
                            v0_65.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(v1_5)})));
                        }
                    }
                }
                android.widget.EditText v0_67 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                if (v0_67 != null) {
                    android.widget.EditText v0_68 = v0_67.nameLayout;
                    if (v0_68 != null) {
                        android.widget.EditText v0_69 = v0_68.etName;
                        if (v0_69 != null) {
                            v0_69.setText(this.getString(com.yunke.lib_common.R$string.task_default_name_with_time, new Object[] {com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyyMMddHHmmss"}))})));
                        }
                    }
                }
                this.mCustomerSourceEnum = com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE;
                android.widget.EditText v0_72 = this.getString(com.yunke.lib_common.R$string.manually_create);
                v0_72.getClass();
                this.selectTypeText = v0_72;
                android.widget.EditText v0_73 = this.phoneList;
                StringBuilder v1_24 = this.jingCluePhoneList;
                v1_24.getClass();
                v0_73.addAll(((java.util.Collection) v1_24));
                this.setNumber();
                return;
            }
        } else {
            android.widget.EditText v0_76 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v0_76 != null) {
                android.widget.EditText v0_77 = v0_76.numberLayout;
                if (v0_77 != null) {
                    android.widget.EditText v0_78 = v0_77.inputLayout;
                    if (v0_78 != null) {
                        v0_78.setVisibility(8);
                    }
                }
            }
            android.widget.EditText v0_80 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v0_80 != null) {
                android.widget.EditText v0_81 = v0_80.numberLayout;
                if (v0_81 != null) {
                    android.widget.EditText v0_82 = v0_81.rootView;
                    if (v0_82 != null) {
                        v0_82.setVisibility(8);
                    }
                }
            }
            android.widget.EditText v0_85 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v0_85 != null) {
                android.widget.EditText v0_86 = v0_85.numberLayout;
                if (v0_86 != null) {
                    android.widget.EditText v0_87 = v0_86.tvName;
                    if (v0_87 != null) {
                        Long v5_3 = this.jingClueCustomerList;
                        if (v5_3 != null) {
                            v1_5 = Integer.valueOf(v5_3.size());
                        }
                        v0_87.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(v1_5)})));
                    }
                }
            }
            android.widget.EditText v0_89 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v0_89 != null) {
                android.widget.EditText v0_90 = v0_89.nameLayout;
                if (v0_90 != null) {
                    android.widget.EditText v0_91 = v0_90.etName;
                    if (v0_91 != null) {
                        v0_91.setText(this.getString(com.yunke.lib_common.R$string.task_default_name_with_time, new Object[] {com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyyMMddHHmmss"}))})));
                    }
                }
            }
            StringBuilder v1_33 = com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE;
            if (this.customerSourceType == v1_33.getType()) {
                v2_12 = v1_33;
            }
            this.mCustomerSourceEnum = v2_12;
            android.widget.EditText v0_95 = this.getString(com.yunke.lib_common.R$string.manually_create);
            v0_95.getClass();
            this.selectTypeText = v0_95;
            android.widget.EditText v0_96 = this.execlDataList;
            StringBuilder v1_34 = this.jingClueCustomerList;
            v1_34.getClass();
            v0_96.addAll(((java.util.Collection) v1_34));
            this.setNumber();
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        p0.numberSource();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3)
    {
        kotlin.Unit v3_1 = p3.getContext();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("type", 1);
        ee.z(v3_1, "/App/SeaActivity", v0_1, v3_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$10(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        p0.showStartDatePicker();
        return;
    }

    private static final void setListener$lambda$11(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        p0.showEndDatePicker();
        return;
    }

    private static final void setListener$lambda$12(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == null) {
            p0.ignoreCommonPrompt = 0;
            return;
        } else {
            int v1_5 = new com.yunke.module_base.view.dialog.MessageDialog(p0.getContext()).onShow();
            fq0 v2_2 = p0.getString(com.yunke.lib_common.R$string.ignore_common_prompt_confirm_title);
            v2_2.getClass();
            v1_5.setTitle(v2_2).setContent(p0.getString(com.yunke.lib_common.R$string.ignore_common_prompt_confirm_content)).setOnClickListener(new fq0(p0));
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$13(com.yunke.aioutbound.view.task.create.CreateTaskActivity p1)
    {
        new com.yunke.aioutbound.dialog.ReplayRulesWindow(p1.getContext()).d();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3)
    {
        kotlin.Unit v3_1 = p3.getContext();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("type", 1);
        ee.z(v3_1, "/App/ClueFlowActivity", v0_1, v3_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p0.viewBinding());
        if (v0_2 != null) {
            android.widget.LinearLayout v0_3 = v0_2.scheduledLayout;
            if (v0_3 != null) {
                android.widget.LinearLayout v0_4 = v0_3.scheduledContentLayout;
                if (v0_4 != null) {
                    if (!p2) {
                        p1 = 8;
                    } else {
                        p1 = 0;
                    }
                    v0_4.setVisibility(p1);
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        p3.isClueFlowEnabled = p5;
        int v4_9 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p3.viewBinding());
        String v0_0 = 8;
        if (v4_9 != 0) {
            int v4_18 = v4_9.clueRv;
            if (v4_18 != 0) {
                int v2;
                if (p5 == null) {
                    v2 = 8;
                } else {
                    v2 = 0;
                }
                v4_18.setVisibility(v2);
            }
        }
        int v4_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p3.viewBinding());
        if (v4_4 != 0) {
            int v4_5 = v4_4.forceTransferLayout;
            if (v4_5 != 0) {
                if (p5 != null) {
                    v0_0 = 0;
                }
                v4_5.setVisibility(v0_0);
            }
        }
        if (p5 == null) {
            int v4_8 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p3.viewModel());
            if (v4_8 != 0) {
                v4_8.i.clear();
                v4_8.j.clear();
                v4_8.k.clear();
                v4_8.l.clear();
                v4_8.m.clear();
                v4_8.n.clear();
            }
            int v4_12 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p3.viewBinding());
            if (v4_12 != 0) {
                int v4_13 = v4_12.switchForceTransfer;
                if (v4_13 != 0) {
                    v4_13.setChecked(0);
                }
            }
            p3.isForceClueTransfer = 0;
            return;
        } else {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v3_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p3.viewModel());
            if (v3_2 != null) {
                java.util.ArrayList v5_19;
                String v0_1 = com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES;
                v3_2.f(com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {v3_2.o})), v0_1);
                v3_2.f(com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {v3_2.o})), v0_1);
                int v4_20 = com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION.getType();
                if (v3_2.p.length() <= 0) {
                    v5_19 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {""}));
                } else {
                    v5_19 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {v3_2.p}));
                }
                v3_2.f(v4_20, v5_19, com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS);
                com.yunke.aioutbound.bean.SeasTypeEnum v1_2 = com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE;
                v3_2.f(com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v1_2);
                v3_2.f(com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v1_2);
                v3_2.f(com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v1_2);
            }
            return;
        }
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        p0.isForceClueTransfer = p2;
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.task.create.CreateTaskActivity p6, android.widget.CompoundButton p7, boolean p8)
    {
        p6.isPersonalizedEnabled = p8;
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v7_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p6.viewBinding());
        if (v7_3 != null) {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v7_4 = v7_3.personalizedLayout;
            if (v7_4 != null) {
                com.yunke.aioutbound.view.task.create.CreateTaskViewModel v7_5 = v7_4.personalizedContentLayout;
                if (v7_5 != null) {
                    kotlinx.coroutines.CoroutineScope v0_0;
                    if (p8 == 0) {
                        v0_0 = 8;
                    } else {
                        v0_0 = 0;
                    }
                    v7_5.setVisibility(v0_0);
                }
            }
        }
        if (p8 != 0) {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v7_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p6.viewModel());
            if (v7_1 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new vq0(v7_1, 0), 2, 0);
            }
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v6_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p6.viewModel());
            if (v6_2 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new uq0(v6_2, 0), 2, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$7(com.yunke.aioutbound.view.task.create.CreateTaskActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        p1.isCallSettingEnabled = p3;
        int v2_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p1.viewBinding());
        int v0 = 0;
        if (v2_3 != 0) {
            int v2_4 = v2_3.callSettingLayout;
            if (v2_4 != 0) {
                int v2_5 = v2_4.callNumLayout;
                if (v2_5 != 0) {
                    int v3_1;
                    if (p3 == 0) {
                        v3_1 = 8;
                    } else {
                        v3_1 = 0;
                    }
                    v2_5.setVisibility(v3_1);
                }
            }
        }
        if ((p1.isCallSettingEnabled) && (p1.mRedialCount == 0)) {
            v0 = 2;
        }
        p1.mRedialCount = v0;
        return;
    }

    private static final void setListener$lambda$8(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        p0.showIntentionTemplateDialog();
        return;
    }

    private static final void setListener$lambda$9(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        p0.showCustomTemplateDialog();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mClueSwitchAdapter;
        if (v0_1 != null) {
            p1.getClass();
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.create.CreateTaskActivity p4, String p5)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("创建任务");
        if (p5 != 0) {
            if (p4.ignoreCommonPrompt) {
                com.yunke.lib_common.util.SharedManage.INSTANCE.setTaskIgnoreCommonPrompt(p5, 1);
            }
            int v2_0;
            l2 v0_2 = new l2(9, p4, p5);
            int v5_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) p4.viewModel());
            if (v5_2 == 0) {
                v2_0 = 0;
            } else {
                v2_0 = v5_2.g;
                v5_2.g = 0;
            }
            if ((v2_0 != 0) && (v2_0.length() != 0)) {
                int v5_6 = new com.yunke.module_base.view.dialog.MessageDialog(p4.getContext()).onShow();
                String v3_2 = p4.getString(com.yunke.lib_common.R$string.ai_insufficient_computing_power);
                v3_2.getClass();
                v5_6.setTitle(v3_2).setContent(v2_0).setConfirm(p4.getString(com.yunke.lib_common.R$string.i_know)).setCancel(0).setOnClickListener(new iq0(v0_2)).setCanceledOnTouchOutside(0);
            } else {
                v0_2.invoke();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1$0(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3, String p4)
    {
        String v4_4;
        android.content.Context v0 = p3.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("taskId", p4);
        String v4_7 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p3.viewBinding());
        if (v4_7 == null) {
            v4_4 = 0;
        } else {
            String v4_1 = v4_7.nameLayout;
            if (v4_1 == null) {
            } else {
                String v4_2 = v4_1.etName;
                if (v4_2 == null) {
                } else {
                    String v4_3 = v4_2.getText();
                    if (v4_3 == null) {
                    } else {
                        v4_4 = v4_3.toString();
                    }
                }
            }
        }
        v1_1.putString("title", v4_4);
        ee.z(v0, "/App/AITaskDetailActivity", v1_1, v0);
        p3.onFinish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$10(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3, Boolean p4)
    {
        if (p4.booleanValue()) {
            java.util.List v4_2 = p3.sourceList;
            int v0 = p3.preciseSourceIndex;
            kotlin.Unit v3_2 = p3.getString(com.yunke.lib_common.R$string.precise_clue);
            v3_2.getClass();
            v4_2.add(v0, new jz0(v3_2, 0, 0));
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$11(com.yunke.aioutbound.view.task.create.CreateTaskActivity p1, Boolean p2)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, Boolean.TRUE)) {
            android.widget.LinearLayout v1_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p1.viewBinding());
            if (v1_4 != null) {
                android.widget.LinearLayout v1_5 = v1_4.scheduledLayout;
                if (v1_5 != null) {
                    android.widget.LinearLayout v1_1 = v1_5.getRoot();
                    if (v1_1 != null) {
                        v1_1.setVisibility(8);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$12(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.intentionTemplateList = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$13(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.customTemplateList = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.task.create.CreateTaskActivity p3, java.util.List p4)
    {
        p4.getClass();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p3.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.numberLayout;
            if (v0_3 != null) {
                android.widget.TextView v0_4 = v0_3.tvName;
                if (v0_4 != null) {
                    v0_4.setText(p3.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(p4.size())})));
                }
            }
        }
        kotlin.Unit v3_1 = p3.clearList();
        v3_1.customerList.addAll(((java.util.Collection) p4));
        v3_1.setNumber();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.task.create.CreateTaskActivity p1, java.util.List p2)
    {
        p2.getClass();
        kotlin.Unit v1_1 = p1.clearList();
        if (!((java.util.Collection) p2).isEmpty()) {
            v1_1.phoneList.addAll(((java.util.Collection) p2));
        }
        v1_1.setNumber();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.task.create.CreateTaskActivity p6, zs1 p7)
    {
        p7.getClass();
        kotlin.Unit v6_1 = p6.clearList();
        androidx.lifecycle.LifecycleCoroutineScope v0_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) v6_1.viewModel());
        if (v0_2 != null) {
            v0_2.h = p7.b;
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v6_1), kotlinx.coroutines.Dispatchers.getDefault(), 0, new kq0(p7.a, v6_1, 0), 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.task.create.CreateTaskActivity p1, com.yunke.module_api.bean.PreciseClueTaskBean p2)
    {
        p2.getClass();
        p1.preciseClueTaskBeans = p2;
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p1.viewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.numberLayout;
            if (v2_3 != null) {
                android.widget.TextView v2_4 = v2_3.tvName;
                if (v2_4 != null) {
                    v2_4.setText(p1.getString(com.yunke.lib_common.R$string.precise_clue));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.task.create.CreateTaskActivity p6, com.yunke.module_api.bean.PhotoListBean p7)
    {
        if (p7 != null) {
            kotlin.Unit v6_1 = p6.clearList();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v6_1), kotlinx.coroutines.Dispatchers.getDefault(), 0, new mq0(p7, v6_1, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.task.create.CreateTaskActivity p5, java.util.List p6)
    {
        p6.getClass();
        com.yunke.aioutbound.bean.SeasTypeEnum v0_2 = new StringBuilder();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p6)));
        String v6_1 = ((Iterable) p6).iterator();
        while (v6_1.hasNext()) {
            Boolean v3_2 = ((com.yunke.module_api.bean.PersonnelBean) v6_1.next());
            v0_2.append(v3_2.getName());
            v0_2.append(",");
            v2_1.add(Boolean.valueOf(v1_1.add(v3_2.getId())));
        }
        p5.clueResult(v1_1, v0_2.toString(), com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.task.create.CreateTaskActivity p2, com.yunke.module_api.bean.SeaAuthBean p3)
    {
        p3.getClass();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(String.valueOf(p3.getId()));
        p2.clueResult(v0_1, String.valueOf(p3.getSeaName()), com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        p0.mSeaAuthBean = p1;
        return kotlin.Unit.INSTANCE;
    }

    private final void setNumber()
    {
        String v1_1;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (((java.util.Collection) this.phoneList).isEmpty()) {
            if (((java.util.Collection) this.execlDataList).isEmpty()) {
                if (((java.util.Collection) this.customerList).isEmpty()) {
                    v1_1 = 0;
                } else {
                    v1_1 = this.customerList.size();
                    int v3_8 = ((Iterable) kotlin.collections.CollectionsKt.take(((Iterable) this.customerList), this.MAX_PREVIEW_COUNT)).iterator();
                    while (v3_8.hasNext()) {
                        String v4_3 = ((com.yunke.module_api.bean.CustomersBean) v3_8.next());
                        v0_1.add(qq0.i(v4_3.getCellPhone(), "   ", v4_3.getCustomerName(), "   ", v4_3.getCompany()));
                    }
                }
            } else {
                v1_1 = this.execlDataList.size();
                int v3_13 = ((Iterable) kotlin.collections.CollectionsKt.take(((Iterable) this.execlDataList), this.MAX_PREVIEW_COUNT)).iterator();
                while (v3_13.hasNext()) {
                    String v4_9 = ((com.yunke.module_api.bean.PhoneCustomersBean) v3_13.next());
                    String v5_1 = v4_9.getCellphone();
                    String v6_1 = v4_9.getCustomerName();
                    String v7 = "";
                    if (v6_1 == null) {
                        v6_1 = "";
                    }
                    String v8 = v4_9.getPosition();
                    if (v8 == null) {
                        v8 = "";
                    }
                    String v4_10 = v4_9.getCustomerCompany();
                    if (v4_10 != null) {
                        v7 = v4_10;
                    }
                    String v4_12 = new StringBuilder();
                    v4_12.append(v5_1);
                    v4_12.append("    ");
                    v4_12.append(v6_1);
                    v4_12.append("   ");
                    v4_12.append(v8);
                    v4_12.append("   ");
                    v4_12.append(v7);
                    v0_1.add(v4_12.toString());
                }
            }
        } else {
            v1_1 = this.phoneList.size();
            android.widget.TextView v2_0 = ((Iterable) kotlin.collections.CollectionsKt.take(((Iterable) this.phoneList), this.MAX_PREVIEW_COUNT)).iterator();
            while (v2_0.hasNext()) {
                v0_1.add(((String) v2_0.next()));
            }
        }
        if (v1_1 == null) {
            v1_1 = v0_1.size();
        }
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_4 = v2_2.numberLayout;
            if (v2_4 != null) {
                android.widget.TextView v2_5 = v2_4.tvName;
                if (v2_5 != null) {
                    v2_5.setText(this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(v1_1)})));
                }
            }
        }
        String v1_5 = this.mCreatePhoneAdapter;
        if (v1_5 != null) {
            v1_5.setList(v0_1);
        }
        this.showPhoneList();
        return;
    }

    private final void setTextStyle(android.widget.TextView p10, android.widget.EditText p11, String p12, int p13)
    {
        if (p11 != 0) {
            p11.setMaxLines(1);
        }
        String v0_2 = new android.text.InputFilter[1];
        v0_2[0] = new android.text.InputFilter$LengthFilter(p13);
        if (p11 != 0) {
            p11.setFilters(v0_2);
        }
        int v11_2 = new StringBuilder();
        v11_2.append(p12);
        v11_2.append("/");
        v11_2.append(p13);
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(p10, v11_2.toString(), String.valueOf(p12), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_95A3B8), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    private final void showCrateType()
    {
        if (this.mCreateDialog == null) {
            com.yunke.lib_common.animation.AnimationUtil v0_4 = new com.yunke.aioutbound.dialog.CreatePhoneDialog(this.getContext());
            android.content.Context v1_4 = this.createPhoneList;
            v1_4.getClass();
            int v2_3 = v0_4.a;
            ((com.yunke.aioutbound.dialog.CreateTaskSelectAdapter) v2_3.getValue()).setList(v1_4);
            ((com.yunke.aioutbound.dialog.CreateTaskSelectAdapter) v2_3.getValue()).setOnItemClickListener(new cs1(this, 11));
            this.mCreateDialog = v0_4;
        }
        int v4_1 = this.mCreateDialog;
        if (v4_1 != 0) {
            int v4_4;
            v4_1.show();
            com.yunke.lib_common.animation.AnimationUtil v0_3 = new com.yunke.lib_common.animation.AnimationUtil();
            android.content.Context v1_2 = v4_1.getContext();
            v1_2.getClass();
            int v4_3 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) v4_1.getMViewBinding());
            if (v4_3 == 0) {
                v4_4 = 0;
            } else {
                v4_4 = v4_3.contentLayout;
            }
            v0_3.startAnimation(v1_2, v4_4, com.yunke.module_base.R$anim.view_in_from_down, 0);
        }
        return;
    }

    private final void showCustomTemplateDialog()
    {
        vp0 v0_1 = ((Iterable) this.customTemplateList);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        vp0 v0_7 = v0_1.iterator();
        while (v0_7.hasNext()) {
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_4 = v0_7.next();
            int v3_3 = ((com.yunke.module_api.bean.TagTemplateBean) v2_4).getName();
            if ((v3_3 != 0) && (v3_3.length() != 0)) {
                v1_1.add(v2_4);
            }
        }
        if (!v1_1.isEmpty()) {
            vp0 v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_1 = v1_1.size();
            String v4_0 = 0;
            while (v4_0 < v2_1) {
                int v9_1;
                boolean v5_0 = v1_1.get(v4_0);
                v4_0++;
                boolean v5_1 = ((com.yunke.module_api.bean.TagTemplateBean) v5_0);
                Long v7 = v5_1.getId();
                String v8 = v5_1.getName();
                int v9_0 = this.selectedCustomTemplate;
                if (v9_0 == 0) {
                    v9_1 = 0;
                } else {
                    v9_1 = v9_0.getId();
                }
                v0_4.add(new gk4(v7, v8, kotlin.jvm.internal.Intrinsics.areEqual(v9_1, v5_1.getId())));
            }
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_3 = new com.yunke.aioutbound.dialog.TemplateSelectDialog(this.getContext());
            String v4_3 = this.getString(com.yunke.lib_common.R$string.business_field_config);
            v4_3.getClass();
            v2_3.e(v4_3);
            v2_3.d(v0_4);
            v2_3.c = new vp0(this, v1_1, 0);
            v2_3.show();
            return;
        } else {
            return;
        }
    }

    private static final void showCustomTemplateDialog$lambda$2(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1, int p2, gk4 p3)
    {
        p3.getClass();
        p0.selectedCustomTemplate = ((com.yunke.module_api.bean.TagTemplateBean) p1.get(p2));
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p0.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.personalizedLayout;
            if (v0_4 != null) {
                android.widget.TextView v0_1 = v0_4.tvFieldTemplate;
                if (v0_1 != null) {
                    String v1_1 = p3.b;
                    if (v1_1 == null) {
                        v1_1 = "";
                    }
                    v0_1.setText(v1_1);
                }
            }
        }
        return;
    }

    private final void showEndDatePicker()
    {
        com.yunke.aioutbound.dialog.CalendarDialog v0_1 = new com.yunke.aioutbound.dialog.CalendarDialog(this.getContext());
        nq0 v1_3 = this.getString(com.yunke.lib_common.R$string.please_select_end_date);
        v1_3.getClass();
        v0_1.d(v1_3);
        v0_1.a = new nq0(this);
        v0_1.show();
        return;
    }

    private final void showHighSeasTips()
    {
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.getTipMsgLd();
            if (v0_2 != null) {
                v0_2.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, this.getString(com.yunke.lib_common.R$string.no_indication_of_the_high_seas), 0, 0, 13, 0));
            }
        }
        return;
    }

    private final void showIntentionTemplateDialog()
    {
        vp0 v0_1 = ((Iterable) this.intentionTemplateList);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        vp0 v0_7 = v0_1.iterator();
        while (v0_7.hasNext()) {
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_4 = v0_7.next();
            int v3_7 = ((com.yunke.module_api.bean.TagTemplateBean) v2_4).getName();
            if ((v3_7 != 0) && (v3_7.length() != 0)) {
                v1_1.add(v2_4);
            }
        }
        if (!v1_1.isEmpty()) {
            vp0 v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_1 = v1_1.size();
            int v3_0 = 0;
            while (v3_0 < v2_1) {
                int v8_1;
                boolean v4_0 = v1_1.get(v3_0);
                v3_0++;
                boolean v4_1 = ((com.yunke.module_api.bean.TagTemplateBean) v4_0);
                Long v6 = v4_1.getId();
                String v7 = v4_1.getName();
                int v8_0 = this.selectedIntentionTemplate;
                if (v8_0 == 0) {
                    v8_1 = 0;
                } else {
                    v8_1 = v8_0.getId();
                }
                v0_4.add(new gk4(v6, v7, kotlin.jvm.internal.Intrinsics.areEqual(v8_1, v4_1.getId())));
            }
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_3 = new com.yunke.aioutbound.dialog.TemplateSelectDialog(this.getContext());
            int v3_3 = this.getString(com.yunke.lib_common.R$string.personalized_intention_config);
            v3_3.getClass();
            v2_3.e(v3_3);
            v2_3.d(v0_4);
            v2_3.c = new vp0(this, v1_1, 1);
            v2_3.show();
            return;
        } else {
            return;
        }
    }

    private static final void showIntentionTemplateDialog$lambda$2(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.List p1, int p2, gk4 p3)
    {
        p3.getClass();
        p0.selectedIntentionTemplate = ((com.yunke.module_api.bean.TagTemplateBean) p1.get(p2));
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) p0.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.personalizedLayout;
            if (v0_4 != null) {
                android.widget.TextView v0_1 = v0_4.tvIntentionTemplate;
                if (v0_1 != null) {
                    String v1_1 = p3.b;
                    if (v1_1 == null) {
                        v1_1 = "";
                    }
                    v0_1.setText(v1_1);
                }
            }
        }
        return;
    }

    private final void showPhoneList()
    {
        int v0_0 = this.mCreatePhoneAdapter;
        if (v0_0 == 0) {
            androidx.recyclerview.widget.RecyclerView v2_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v2_2 != null) {
                androidx.recyclerview.widget.RecyclerView v2_3 = v2_2.phoneRecycler;
                if (v2_3 != null) {
                    v2_3.setVisibility(8);
                }
            }
        } else {
            int v0_3 = v0_0.getList();
            if ((v0_3 == 0) || ((((java.util.Collection) v0_3).isEmpty() ^ 1) != 1)) {
            } else {
                androidx.recyclerview.widget.RecyclerView v2_5 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
                if (v2_5 != null) {
                    androidx.recyclerview.widget.RecyclerView v2_6 = v2_5.phoneRecycler;
                    if (v2_6 != null) {
                        v2_6.setVisibility(0);
                        return;
                    }
                }
            }
        }
        return;
    }

    private final void showStartDatePicker()
    {
        com.yunke.aioutbound.dialog.CalendarDialog v0_1 = new com.yunke.aioutbound.dialog.CalendarDialog(this.getContext());
        oq0 v1_3 = this.getString(com.yunke.lib_common.R$string.please_select_start_date);
        v1_3.getClass();
        v0_1.d(v1_3);
        v0_1.a = new oq0(this);
        v0_1.show();
        return;
    }

    private final void showTips()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_4 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        pq0 v1_6 = this.getString(com.yunke.lib_common.R$string.delete_edit_title);
        v1_6.getClass();
        v0_4.setTitle(v1_6).setContent(this.getString(com.yunke.lib_common.R$string.delete_edit_tips)).setOnClickListener(new pq0(this));
        return;
    }

    private final void switchClue(int p4)
    {
        if (p4 != com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES.getType()) {
            android.content.Context v3_2 = this.getContext();
            android.os.Bundle v4_4 = new android.os.Bundle();
            v4_4.putBoolean("type", 1);
            ee.z(v3_2, "/App/SeaActivity", v4_4, v3_2);
            return;
        } else {
            android.content.Context v3_1 = this.getContext();
            android.os.Bundle v4_2 = new android.os.Bundle();
            v4_2.putBoolean("type", 1);
            ee.z(v3_1, "/App/ClueFlowActivity", v4_2, v3_1);
            return;
        }
    }

    private final void switchType(jz0 p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.c(), this.getString(com.yunke.lib_common.R$string.import_data_files))) {
            android.content.Context v2_2 = this.getContext();
            android.os.Bundle v0_2 = new android.os.Bundle();
            v0_2.putString("title", p3.c());
            ee.z(v2_2, "/App/CreatePhoneActivity", v0_2, v2_2);
            return;
        } else {
            ee.z(this.getContext(), "/App/ImportDataFileActivity", 0, this.getContext());
            return;
        }
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$2(p0);
    }

    private final long toEndOfDay(long p1)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTimeInMillis(p1);
        v0_0.set(11, 23);
        v0_0.set(12, 59);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return v0_0.getTimeInMillis();
    }

    private final long toStartOfDay(long p1)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTimeInMillis(p1);
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return v0_0.getTimeInMillis();
    }

    private final long toTimeOfDay(long p3, String p5)
    {
        int v5_4;
        long v2_1 = kotlin.text.StringsKt.S(kotlin.text.StringsKt.trim(p5).toString(), new String[] {":"}), 0, 6);
        int v5_2 = ((String) kotlin.collections.CollectionsKt.getOrNull(v2_1, 0));
        if (v5_2 == 0) {
            v5_4 = 0;
        } else {
            int v5_3 = kotlin.text.StringsKt.toIntOrNull(v5_2);
            if (v5_3 == 0) {
            } else {
                v5_4 = v5_3.intValue();
            }
        }
        long v2_5;
        long v2_3 = ((String) kotlin.collections.CollectionsKt.getOrNull(v2_1, 1));
        if (v2_3 == 0) {
            v2_5 = 0;
        } else {
            long v2_4 = kotlin.text.StringsKt.toIntOrNull(v2_3);
            if (v2_4 == 0) {
            } else {
                v2_5 = v2_4.intValue();
            }
        }
        java.util.Calendar v0_1 = java.util.Calendar.getInstance();
        v0_1.setTimeInMillis(p3);
        v0_1.set(11, v5_4);
        v0_1.set(12, v2_5);
        v0_1.set(13, 0);
        v0_1.set(14, 0);
        return v0_1.getTimeInMillis();
    }

    public static synthetic void u(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, java.util.ArrayList p1, int p2, gk4 p3)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.showIntentionTemplateDialog$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$10(p0, p1);
    }

    public static synthetic void w(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$10(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.module_api.bean.PhotoListBean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic void y(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.create.CreateTaskActivity.setListener$lambda$6(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.task.create.CreateTaskActivity p0, com.yunke.module_api.bean.PreciseClueTaskBean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreateTaskActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public final java.util.ArrayList getCallNumList()
    {
        return this.callNumList;
    }

    public final java.util.ArrayList getTaskCustomerList()
    {
        return this.taskCustomerList;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.create_ai_task);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        android.content.Context v2_12 = this.getToolBarView();
        if (v2_12 != null) {
            kotlinx.coroutines.CoroutineScope v3_1 = this.getString(com.yunke.lib_common.R$string.save);
            v3_1.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_12, v3_1, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
        }
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_12;
        this.setData();
        this.setDataSource();
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_10 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_10 == null) {
            v0_12 = 0;
        } else {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_11 = v0_10.nameLayout;
            if (v0_11 == null) {
            } else {
                v0_12 = v0_11.tvCount;
            }
        }
        android.content.Context v2_5;
        android.content.Context v2_3 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v2_3 == null) {
            v2_5 = 0;
        } else {
            android.content.Context v2_4 = v2_3.nameLayout;
            if (v2_4 == null) {
            } else {
                v2_5 = v2_4.etName;
            }
        }
        kotlinx.coroutines.CoroutineScope v3_7;
        kotlinx.coroutines.CoroutineScope v3_4 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v3_4 == null) {
            v3_7 = 0;
        } else {
            kotlinx.coroutines.CoroutineScope v3_5 = v3_4.nameLayout;
            if (v3_5 == null) {
            } else {
                kotlinx.coroutines.CoroutineScope v3_6 = v3_5.etName;
                if (v3_6 == null) {
                } else {
                    v3_7 = v3_6.length();
                }
            }
        }
        this.setTextStyle(v0_12, v2_5, String.valueOf(v3_7), 50);
        this.mClueSwitchAdapter = new com.yunke.aioutbound.view.task.create.ClueSwitchAdapter(this.mClueListener);
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_16 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_16 != null) {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_17 = v0_16.clueRv;
            if (v0_17 != null) {
                v0_17.setAdapter(this.mClueSwitchAdapter);
            }
        }
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_19 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v2_10 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v2_10 != null) {
            android.content.Context v2_11 = v2_10.clueRv;
            if (v2_11 != null) {
                ee.x(v0_19, 0, v0_19, 0, v2_11);
            }
        }
        this.mCreatePhoneAdapter = new com.yunke.aioutbound.view.task.create.CreatePhoneAdapter();
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_23 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_23 != null) {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_24 = v0_23.phoneRecycler;
            if (v0_24 != null) {
                v0_24.setAdapter(this.mCreatePhoneAdapter);
            }
        }
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_26 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_26 != null) {
            com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_27 = v0_26.rbClueType;
            if (v0_27 != null) {
                v0_27.setChecked(1);
            }
        }
        this.initScheduledTimePeriod();
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_2 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this);
        }
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_4 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_4 != null) {
            android.content.Context v2_0 = this.getContext();
            v2_0.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new rq0(v2_0, v0_4, 0), 2, 0);
        }
        com.yunke.aioutbound.view.task.create.CreateTaskViewModel v0_7 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_7 != null) {
            android.content.Context v2_1 = this.getContext();
            v2_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_7), kotlinx.coroutines.Dispatchers.getIO(), 0, new sq0(v2_1, v0_7, 0), 2, 0);
        }
        this.setCallSetting();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        int v1_2;
        int v0_0 = this.getTAG();
        v0_0.getClass();
        int v1_1 = this.customerIds;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = Integer.valueOf(v1_1.size());
        }
        StringBuilder v2_1 = new StringBuilder("选择客户 ");
        v2_1.append(v1_2);
        com.yunke.lib_common.util.LogUtil.i(v0_0, v2_1.toString());
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_2 == 0) {
            int v0_9 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
            if (v0_9 != 0) {
                int v0_10 = v0_9.numberLayout;
                if (v0_10 != 0) {
                    int v0_11 = v0_10.etPhone;
                    if (v0_11 != 0) {
                        int v0_12 = v0_11.getText();
                        if (v0_12 != 0) {
                            int v0_13 = v0_12.toString();
                            if ((v0_13 != 0) && (v0_13.length() > 0)) {
                                this.showTips();
                                return;
                            }
                        }
                    }
                }
            }
            int v0_15 = this.customerList;
            int v1_3 = 1;
            if ((v0_15 == 0) || ((((java.util.Collection) v0_15).isEmpty() ^ 1) != 1)) {
                int v0_19 = this.customerIds;
                if ((v0_19 == 0) || ((v0_19.isEmpty() ^ v1_3) != v1_3)) {
                    this.onFinish();
                    return;
                }
            }
        } else {
            int v0_3 = v0_2.nameLayout;
            if (v0_3 == 0) {
            } else {
                int v0_4 = v0_3.etName;
                if (v0_4 == 0) {
                } else {
                    int v0_5 = v0_4.getText();
                    if (v0_5 == 0) {
                    } else {
                        int v0_6 = v0_5.toString();
                        if ((v0_6 == 0) || (v0_6.length() <= 0)) {
                        }
                    }
                }
            }
        }
        this.showTips();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        android.widget.EditText v0_0 = this.getOnBackPressedDispatcher();
        xp0 v1_25 = new gq0(this, 0);
        v0_0.getClass();
        v0_0.b(v1_25);
        android.widget.EditText v0_10 = this.getToolBarView();
        if (v0_10 != null) {
            v0_10.setMenuListener(new b0(this, 5));
        }
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.nameLayout;
            if (v0_3 != null) {
                android.widget.EditText v0_4 = v0_3.etName;
                if (v0_4 != null) {
                    v0_4.addTextChangedListener(new hq0(this, 0));
                }
            }
        }
        android.widget.EditText v0_6 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.EditText v0_7 = v0_6.numberLayout;
            if (v0_7 != null) {
                android.widget.EditText v0_8 = v0_7.etPhone;
                if (v0_8 != null) {
                    v0_8.addTextChangedListener(new hq0(this, 1));
                }
            }
        }
        zp0 v4_23;
        android.widget.EditText v0_9 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        zp0 v4_21 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        android.widget.TextView v5 = 0;
        if (v4_21 == null) {
            v4_23 = 0;
        } else {
            zp0 v4_22 = v4_21.numberLayout;
            if (v4_22 == null) {
            } else {
                v4_23 = v4_22.tvLayout;
            }
        }
        zp0 v4_26;
        v0_9.setOnTouchListener(v4_23, new xp0(this, 0));
        zp0 v4_25 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_25 == null) {
            v4_26 = 0;
        } else {
            v4_26 = v4_25.tvSelectHigh;
        }
        zp0 v4_29;
        v0_9.setOnTouchListener(v4_26, new xp0(this, 2));
        zp0 v4_28 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_28 == null) {
            v4_29 = 0;
        } else {
            v4_29 = v4_28.tvSelectEmployee;
        }
        v0_9.setOnTouchListener(v4_29, new xp0(this, 3));
        zp0 v4_31 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_31 != null) {
            zp0 v4_32 = v4_31.scheduledLayout;
            if (v4_32 != null) {
                zp0 v4_33 = v4_32.switchScheduled;
                if (v4_33 != null) {
                    v4_33.setOnCheckedChangeListener(new zp0(this, 1));
                }
            }
        }
        zp0 v4_35 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_35 != null) {
            zp0 v4_36 = v4_35.switchClueFlow;
            if (v4_36 != null) {
                v4_36.setOnCheckedChangeListener(new zp0(this, 2));
            }
        }
        zp0 v4_38 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_38 != null) {
            zp0 v4_39 = v4_38.switchForceTransfer;
            if (v4_39 != null) {
                v4_39.setOnCheckedChangeListener(new zp0(this, 3));
            }
        }
        zp0 v4_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_1 != null) {
            zp0 v4_2 = v4_1.personalizedLayout;
            if (v4_2 != null) {
                zp0 v4_3 = v4_2.switchPersonalized;
                if (v4_3 != null) {
                    v4_3.setOnCheckedChangeListener(new zp0(this, 4));
                }
            }
        }
        zp0 v4_5 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v4_5 != null) {
            zp0 v4_6 = v4_5.callSettingLayout;
            if (v4_6 != null) {
                zp0 v4_7 = v4_6.switchCallSetting;
                if (v4_7 != null) {
                    v4_7.setOnCheckedChangeListener(new zp0(this, 5));
                }
            }
        }
        xp0 v1_1 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_1 != null) {
            xp0 v1_2 = v1_1.personalizedLayout;
            if (v1_2 != null) {
                xp0 v1_3 = v1_2.tvIntentionTemplate;
                if (v1_3 != null) {
                    v1_3.setOnClickListener(new yp0(this, 2));
                }
            }
        }
        xp0 v1_5 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_5 != null) {
            xp0 v1_6 = v1_5.personalizedLayout;
            if (v1_6 != null) {
                xp0 v1_7 = v1_6.tvFieldTemplate;
                if (v1_7 != null) {
                    v1_7.setOnClickListener(new yp0(this, 3));
                }
            }
        }
        xp0 v1_9 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_9 != null) {
            xp0 v1_10 = v1_9.scheduledLayout;
            if (v1_10 != null) {
                xp0 v1_11 = v1_10.tvStartDate;
                if (v1_11 != null) {
                    v1_11.setOnClickListener(new yp0(this, 0));
                }
            }
        }
        xp0 v1_13 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_13 != null) {
            xp0 v1_14 = v1_13.scheduledLayout;
            if (v1_14 != null) {
                xp0 v1_15 = v1_14.tvEndDate;
                if (v1_15 != null) {
                    v1_15.setOnClickListener(new yp0(this, 1));
                }
            }
        }
        xp0 v1_17 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_17 != null) {
            xp0 v1_18 = v1_17.switchIgnorePrompt;
            if (v1_18 != null) {
                v1_18.setOnCheckedChangeListener(new zp0(this, 0));
            }
        }
        xp0 v1_20 = ((com.yunke.aioutbound.databinding.ActivityCreateTaskBinding) this.viewBinding());
        if (v1_20 != null) {
            xp0 v1_21 = v1_20.callSettingLayout;
            if (v1_21 != null) {
                v5 = v1_21.tvReplayRules;
            }
        }
        v0_9.setOnTouchListener(v5, new xp0(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_17 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_17 != null) {
            androidx.lifecycle.MutableLiveData v0_18 = v0_17.d;
            if (v0_18 != null) {
                v0_18.observe(this, new z(13, new wp0(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_13 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_13 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_13.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(13, new wp0(this, 11)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_16.with("event_costomer_list").observe(this, new z(13, new wp0(this, 12)));
        v0_16.with("event_phone_list").observe(this, new z(13, new wp0(this, 13)));
        v0_16.with("event_import_file_result").observe(this, new z(13, new wp0(this, 0)));
        v0_16.with("event_precise_clue_task").observe(this, new z(13, new wp0(this, 1)));
        wp0 v2_21 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v2_21 != null) {
            wp0 v2_22 = v2_21.b;
            if (v2_22 != null) {
                v2_22.observe(this, new z(13, new wp0(this, 2)));
            }
        }
        v0_16.with("event_clue_flow_user_ids").observe(this, new z(13, new wp0(this, 3)));
        v0_16.with("event_clue_flow_sea").observe(this, new z(13, new wp0(this, 4)));
        androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_21 != null) {
            androidx.lifecycle.MutableLiveData v0_22 = v0_21.e;
            if (v0_22 != null) {
                v0_22.observe(this, new z(13, new wp0(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new z(13, new wp0(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.f;
            if (v0_5 != null) {
                v0_5.observe(this, new z(13, new wp0(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.w;
            if (v0_8 != null) {
                v0_8.observe(this, new z(13, new wp0(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_10 = ((com.yunke.aioutbound.view.task.create.CreateTaskViewModel) this.viewModel());
        if (v0_10 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_10.x;
            if (v0_11 != null) {
                v0_11.observe(this, new z(13, new wp0(this, 10)));
            }
        }
        return;
    }

    public final void setTaskCustomerList(java.util.ArrayList p1)
    {
        p1.getClass();
        this.taskCustomerList = p1;
        return;
    }
}
