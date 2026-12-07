package com.yunke.aioutbound.view.task.edit;
public final class TaskEditActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final String DATE_PATTERN;
    private final String TIME_PATTERN;
    private final java.util.ArrayList callNumList;
    private com.yunke.aioutbound.bean.ClueSwitchBean currClueSwitchBean;
    private java.util.List customTemplateList;
    private java.util.List intentionTemplateList;
    private boolean isCallSettingEnabled;
    private boolean isFillingData;
    private final wi4 mClueListener;
    private com.yunke.aioutbound.view.task.create.ClueSwitchAdapter mClueSwitchAdapter;
    private long mCustomTemplateId;
    private final int mDefRedialCount;
    private long mIntentionTemplateId;
    private int mRedialCount;
    private com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter mScheduledTimePeriodAdapter;
    private final xi4 mScheduledTimePeriodListener;
    private com.yunke.module_api.bean.SeaAuthBean mSeaAuthBean;
    private final java.util.List mTimePeriodList;
    private long scheduledEndDate;
    private long scheduledStartDate;
    public String taskId;

    public TaskEditActivity()
    {
        this.taskId = "";
        this.TIME_PATTERN = "HH:mm";
        this.DATE_PATTERN = "yyyy-MM-dd";
        this.mTimePeriodList = new java.util.ArrayList();
        this.intentionTemplateList = kotlin.collections.CollectionsKt.emptyList();
        this.customTemplateList = kotlin.collections.CollectionsKt.emptyList();
        this.mDefRedialCount = 2;
        this.mClueListener = new wi4(this);
        this.mScheduledTimePeriodListener = new xi4(this);
        this.callNumList = new java.util.ArrayList();
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void D(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.ArrayList p1, int p2, gk4 p3)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.showIntentionTemplateDialog$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$addScheduledTimePeriod(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        p0.addScheduledTimePeriod();
        return;
    }

    public static final synthetic void access$clueResult(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.ArrayList p1, String p2, com.yunke.aioutbound.bean.SeasTypeEnum p3)
    {
        p0.clueResult(p1, p2, p3);
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic String access$getDATE_PATTERN$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return p0.DATE_PATTERN;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter access$getMScheduledTimePeriodAdapter$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return p0.mScheduledTimePeriodAdapter;
    }

    public static final synthetic com.yunke.module_api.bean.SeaAuthBean access$getMSeaAuthBean$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return p0.mSeaAuthBean;
    }

    public static final synthetic java.util.List access$getMTimePeriodList$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return p0.mTimePeriodList;
    }

    public static final synthetic long access$getScheduledEndDate$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p2)
    {
        return p2.scheduledEndDate;
    }

    public static final synthetic long access$getScheduledStartDate$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p2)
    {
        return p2.scheduledStartDate;
    }

    public static final synthetic boolean access$isValidTimePeriod(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, String p1, String p2)
    {
        return p0.isValidTimePeriod(p1, p2);
    }

    public static final synthetic void access$saveTask(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        p0.saveTask();
        return;
    }

    public static final synthetic void access$selectTimePeriod(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, String p1, vl4 p2, int p3)
    {
        p0.selectTimePeriod(p1, p2, p3);
        return;
    }

    public static final synthetic void access$setClueText(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, String p1, com.yunke.aioutbound.bean.ClueSwitchBean p2, com.yunke.aioutbound.bean.SeasTypeEnum p3)
    {
        p0.setClueText(p1, p2, p3);
        return;
    }

    public static final synthetic void access$setCurrClueSwitchBean$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.aioutbound.bean.ClueSwitchBean p1)
    {
        p0.currClueSwitchBean = p1;
        return;
    }

    public static final synthetic void access$setMRedialCount$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, int p1)
    {
        p0.mRedialCount = p1;
        return;
    }

    public static final synthetic void access$setScheduledEndDate$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, long p1)
    {
        p0.scheduledEndDate = p1;
        return;
    }

    public static final synthetic void access$setScheduledStartDate$p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, long p1)
    {
        p0.scheduledStartDate = p1;
        return;
    }

    public static final synthetic void access$switchClue(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, int p1)
    {
        p0.switchClue(p1);
        return;
    }

    public static final synthetic long access$toEndOfDay(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, long p1)
    {
        return p0.toEndOfDay(p1);
    }

    public static final synthetic long access$toStartOfDay(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, long p1)
    {
        return p0.toStartOfDay(p1);
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityTaskEditBinding access$viewBinding(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.task.edit.TaskEditViewModel access$viewModel(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) p0.viewModel());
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
        int v0_28;
        int v0_14 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        String v1_0 = 0;
        if (v0_14 == 0) {
            v0_28 = 0;
        } else {
            v0_28 = v0_14.scheduledLayout;
        }
        long v4_4;
        if (v0_28 == 0) {
            v4_4 = 0;
        } else {
            long v4_0 = v0_28.switchScheduled;
            if ((v4_0 == 0) || (v4_0.isChecked() != 1)) {
            } else {
                v4_4 = 1;
            }
        }
        long v5_1 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v5_1 != 0) {
            v5_1.g = v4_4;
        }
        if (v4_4 != 0) {
            long v4_14 = new java.util.ArrayList();
            if (v0_28 != 0) {
                long v7_10 = v0_28.cbMonday;
                if ((v7_10 != 0) && (v7_10.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(1));
                }
            }
            if (v0_28 != 0) {
                long v7_14 = v0_28.cbTuesday;
                if ((v7_14 != 0) && (v7_14.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(2));
                }
            }
            if (v0_28 != 0) {
                long v7_18 = v0_28.cbWednesday;
                if ((v7_18 != 0) && (v7_18.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(3));
                }
            }
            if (v0_28 != 0) {
                long v7_22 = v0_28.cbThursday;
                if ((v7_22 != 0) && (v7_22.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(4));
                }
            }
            if (v0_28 != 0) {
                long v7_26 = v0_28.cbFriday;
                if ((v7_26 != 0) && (v7_26.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(5));
                }
            }
            if (v0_28 != 0) {
                long v7_30 = v0_28.cbSaturday;
                if ((v7_30 != 0) && (v7_30.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(6));
                }
            }
            if (v0_28 != 0) {
                int v0_29 = v0_28.cbSunday;
                if ((v0_29 != 0) && (v0_29.isChecked() == 1)) {
                    v4_14.add(Integer.valueOf(7));
                }
            }
            int v0_34 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_34 != 0) {
                v0_34.h = v4_14;
            }
            int v0_2;
            int v0_1 = this.mScheduledTimePeriodAdapter;
            if (v0_1 == 0) {
                v0_2 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v0_2 = v0_1.getList();
                if (v0_2 == 0) {
                }
            }
            int v0_3 = ((Iterable) v0_2);
            long v4_2 = new java.util.ArrayList();
            int v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                long v7_11 = v0_4.next();
                int v8_14 = ((vl4) v7_11);
                if ((!kotlin.text.StringsKt.isBlank(v8_14.b())) && (!kotlin.text.StringsKt.isBlank(v8_14.a()))) {
                    v4_2.add(v7_11);
                }
            }
            if (!v4_2.isEmpty()) {
                int v0_6 = v4_2.size();
                long v7_1 = 0;
                while (v7_1 < v0_6) {
                    int v8_0 = v4_2.get(v7_1);
                    v7_1++;
                    int v8_1 = ((vl4) v8_0);
                    if (!this.isValidTimePeriod(v8_1.b(), v8_1.a())) {
                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.start_time_less_than_end), 0, 4, 0);
                        return 0;
                    }
                }
            }
            int v0_9 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_9 != 0) {
                v0_9.i = v4_2;
            }
            long v7_3;
            int v0_10 = v4_2.iterator();
            if (v0_10.hasNext()) {
                v7_3 = v0_10.next();
                if (v0_10.hasNext()) {
                    int v8_8 = this.parseMinutesOfDay(((vl4) v7_3).b());
                    do {
                        com.yunke.lib_common.util.ToastUtils v9_2 = v0_10.next();
                        android.content.Context v10_4 = this.parseMinutesOfDay(((vl4) v9_2).b());
                        if (v8_8 > v10_4) {
                            v7_3 = v9_2;
                            v8_8 = v10_4;
                        }
                    } while(v0_10.hasNext());
                }
            } else {
                v7_3 = 0;
            }
            com.yunke.lib_common.util.ToastUtils v9_4;
            long v7_4 = ((vl4) v7_3);
            if (v7_4 == 0) {
                v9_4 = 0;
            } else {
                v9_4 = v7_4.b();
            }
            int v0_13;
            android.content.Context v10_5 = v4_2.iterator();
            if (v10_5.hasNext()) {
                v0_13 = v10_5.next();
                if (v10_5.hasNext()) {
                    long v4_9 = this.parseMinutesOfDay(((vl4) v0_13).a());
                    do {
                        long v7_5 = v10_5.next();
                        int v8_12 = this.parseMinutesOfDay(((vl4) v7_5).a());
                        if (v4_9 < v8_12) {
                            v0_13 = v7_5;
                            v4_9 = v8_12;
                        }
                    } while(v10_5.hasNext());
                }
            } else {
                v0_13 = 0;
            }
            int v0_15 = ((vl4) v0_13);
            if (v0_15 != 0) {
                v1_0 = v0_15.a();
            }
            if ((this.scheduledStartDate > 0) && ((v9_4 != null) && (v9_4.length() != 0))) {
                long v7_9 = this.toTimeOfDay(this.scheduledStartDate, v9_4);
            } else {
                v7_9 = this.scheduledStartDate;
            }
            if ((this.scheduledEndDate > 0) && ((v1_0 != null) && (v1_0.length() != 0))) {
                int v0_20 = this.toTimeOfDay(this.scheduledEndDate, v1_0);
            } else {
                v0_20 = this.scheduledEndDate;
            }
            if ((v7_9 <= 0) || ((v0_20 <= 0) || (v0_20 > v7_9))) {
                com.yunke.aioutbound.view.task.edit.TaskEditViewModel v2_1 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
                if (v2_1 != null) {
                    v2_1.j = v7_9;
                }
                com.yunke.aioutbound.view.task.edit.TaskEditViewModel v15_2 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
                if (v15_2 != null) {
                    v15_2.k = v0_20;
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.start_time_less_than_end), 0, 4, 0);
                return 0;
            }
        } else {
            int v0_23 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_23 != 0) {
                String v1_1 = kotlin.collections.CollectionsKt.emptyList();
                v1_1.getClass();
                v0_23.h = v1_1;
            }
            int v0_25 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_25 != 0) {
                String v1_2 = kotlin.collections.CollectionsKt.emptyList();
                v1_2.getClass();
                v0_25.i = v1_2;
            }
            int v0_27 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_27 != 0) {
                v0_27.j = 0;
            }
            com.yunke.aioutbound.view.task.edit.TaskEditViewModel v15_4 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v15_4 != null) {
                v15_4.k = 0;
                return 1;
            }
        }
        return 1;
    }

    private final void clueResult(java.util.ArrayList p4, String p5, com.yunke.aioutbound.bean.SeasTypeEnum p6)
    {
        com.yunke.aioutbound.bean.ClueSwitchBean v0 = this.currClueSwitchBean;
        if (v0 != null) {
            com.yunke.aioutbound.view.task.edit.TaskEditViewModel v1_1 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v1_1 != null) {
                v1_1.g(v0.getClueType(), p4, p6);
            }
            this.setClueText(p5, v0, p6);
            return;
        } else {
            return;
        }
    }

    private final String getCurrentMinuteTime()
    {
        String v2_0 = java.util.Calendar.getInstance();
        return String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_0.get(11)), Integer.valueOf(v2_0.get(12))}), 2));
    }

    private final String getCustomerSource(Integer p5)
    {
        java.util.Iterator v0_1 = com.yunke.aioutbound.bean.CustomerSourceEnum.getEntries().iterator();
        while (v0_1.hasNext()) {
            com.yunke.aioutbound.bean.CustomerSourceEnum v1_2 = v0_1.next();
            int v2_2 = ((com.yunke.aioutbound.bean.CustomerSourceEnum) v1_2).getType();
            if ((p5 != null) && (v2_2 == p5.intValue())) {
            }
            com.yunke.aioutbound.bean.CustomerSourceEnum v1_0 = ((com.yunke.aioutbound.bean.CustomerSourceEnum) v1_2);
            if (v1_0 == null) {
                v1_0 = com.yunke.aioutbound.bean.CustomerSourceEnum.UNKNOWN;
            }
            return v1_0.getMsg(this.getContext());
        }
        v1_2 = 0;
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

    private final void initClueRecycler()
    {
        this.mClueSwitchAdapter = new com.yunke.aioutbound.view.task.create.ClueSwitchAdapter(this.mClueListener);
        androidx.recyclerview.widget.RecyclerView v0_6 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        androidx.recyclerview.widget.RecyclerView v1_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.recyclerview.widget.RecyclerView v1_3 = v1_2.clueRv;
            if (v1_3 != null) {
                ee.x(v0_6, 0, v0_6, 0, v1_3);
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_4 = v0_2.clueRv;
            if (v0_4 != null) {
                v0_4.setAdapter(this.mClueSwitchAdapter);
            }
        }
        return;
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
        androidx.recyclerview.widget.RecyclerView v2_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v2_2 != null) {
            androidx.recyclerview.widget.RecyclerView v2_3 = v2_2.scheduledLayout;
            if (v2_3 != null) {
                androidx.recyclerview.widget.RecyclerView v2_5 = v2_3.timePeriodRv;
                if (v2_5 != null) {
                    ee.x(v0_2, 0, v0_2, 0, v2_5);
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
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

    public static synthetic void l(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic void o(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$7(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$8(p0);
    }

    private final long parseDateMillis(String p7)
    {
        if ((p7 != null) && (p7.length() != 0)) {
            int v2_2 = kotlin.text.StringsKt.toLongOrNull(p7);
            if (v2_2 == 0) {
                long v6_1 = new String[] {"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", this.DATE_PATTERN});
                int v2_0 = 0;
                while (v2_0 < 3) {
                    Object v3_3 = new java.text.SimpleDateFormat(v6_1[v2_0], java.util.Locale.getDefault()).parse(p7);
                    if (v3_3 == null) {
                        kotlin.Result.constructor-impl(0);
                        v2_0++;
                    } else {
                        v6_1 = v3_3.getTime();
                        return v6_1;
                    }
                }
            } else {
                long v6_2 = v2_2.longValue();
                if (v6_2 < 1000000000000) {
                    v6_2 *= 1000;
                }
                return v6_2;
            }
        }
        return 0;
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

    private final java.util.List parseTimePeriods(String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            try {
                java.util.Iterator v3_9 = new com.yunke.aioutbound.view.task.edit.TaskEditActivity$parseTimePeriods$periods$1$1;
                v3_9();
                java.util.Iterator v3_11 = v3_9.getType();
                v3_11.getClass();
                java.util.Iterator v3_2 = kotlin.Result.constructor-impl(((java.util.List) com.yunke.lib_common.util.GSonUtil.fromJson(p4, v3_11)));
            } catch (java.util.Iterator v3_3) {
                v3_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            }
            if (kotlin.Result.isFailure-impl(v3_2)) {
                v3_2 = 0;
            }
            java.util.List v4_2;
            java.util.Iterator v3_6 = ((java.util.List) v3_2);
            if (v3_6 == null) {
                v4_2 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                java.util.Iterator v3_7 = ((Iterable) v3_6);
                v4_2 = new java.util.ArrayList();
                java.util.Iterator v3_8 = v3_7.iterator();
                while (v3_8.hasNext()) {
                    Object v0_1 = v3_8.next();
                    boolean v1_1 = ((vl4) v0_1);
                    if ((!kotlin.text.StringsKt.isBlank(v1_1.b())) && (!kotlin.text.StringsKt.isBlank(v1_1.a()))) {
                        v4_2.add(v0_1);
                    }
                }
            }
            return v4_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static synthetic void q(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void s(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$0(p0, p1, p2);
        return;
    }

    private final void saveTask()
    {
        if (this.applyScheduledConfig()) {
            String v0_8 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            int v1_5 = 0;
            if (v0_8 != null) {
                yq0 v3_9;
                yq0 v3_1 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
                if (v3_1 == null) {
                    v3_9 = 0;
                } else {
                    yq0 v3_2 = v3_1.switchClueFlow;
                    if ((v3_2 == null) || (v3_2.isChecked() != 1)) {
                    } else {
                        v3_9 = 1;
                    }
                }
                v0_8.o = v3_9;
            }
            String v0_4 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_4 != null) {
                yq0 v3_14;
                yq0 v3_11 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
                if (v3_11 == null) {
                    v3_14 = 0;
                } else {
                    yq0 v3_12 = v3_11.switchForceTransfer;
                    if ((v3_12 == null) || (v3_12.isChecked() != 1)) {
                    } else {
                        v3_14 = 1;
                    }
                }
                v0_4.p = v3_14;
            }
            String v0_6 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_6 != null) {
                yq0 v3_16 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
                if (v3_16 != null) {
                    yq0 v3_17 = v3_16.personalizedLayout;
                    if (v3_17 != null) {
                        yq0 v3_18 = v3_17.switchPersonalized;
                        if ((v3_18 != null) && (v3_18.isChecked() == 1)) {
                            v1_5 = 1;
                        }
                    }
                }
                v0_6.l = v1_5;
            }
            String v0_10 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_10 != null) {
                v0_10.m = this.mIntentionTemplateId;
            }
            String v0_12 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v0_12 != null) {
                v0_12.n = this.mCustomTemplateId;
            }
            int v1_9 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
            if (v1_9 != 0) {
                String v0_14 = this.getContext();
                dj4 v2_3 = this.taskId;
                int v7_1 = this.mRedialCount;
                v0_14.getClass();
                v2_3.getClass();
                if (v2_3.length() != 0) {
                    if ((!v1_9.g) || ((v1_9.j != 0) && (v1_9.k != 0))) {
                        if ((v1_9.o) && ((v1_9.q.isEmpty()) || ((v1_9.r.isEmpty()) || ((v1_9.s.isEmpty()) || ((v1_9.t.isEmpty()) || ((v1_9.u.isEmpty()) || (v1_9.v.isEmpty()))))))) {
                            v1_9.getToastLd().postValue(v0_14.getString(com.yunke.lib_common.R$string.please_select_clue_allocation));
                            return;
                        } else {
                            yq0 v14_10;
                            if (!v1_9.g) {
                                v14_10 = com.yunke.module_api.bean.SwitchApiEnum.CLOSE;
                            } else {
                                v14_10 = com.yunke.module_api.bean.SwitchApiEnum.OPEN;
                            }
                            int v4_0 = v14_10.getType();
                            int v5_0 = kotlin.collections.CollectionsKt.o(((Iterable) v1_9.h), ",", 0, 0, 0, 62);
                            yq0 v14_13 = new com.google.gson.Gson;
                            v14_13();
                            yq0 v3_4 = ((Iterable) v1_9.i);
                            int v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_4));
                            yq0 v3_5 = v3_4.iterator();
                            while (v3_5.hasNext()) {
                                int v8_7 = ((vl4) v3_5.next());
                                v6_1.add(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("startTime", v8_7.b()), kotlin.TuplesKt.to("endTime", v8_7.a())})));
                            }
                            yq0 v3_6 = v1_9;
                            int v1_2 = new dj4(v2_3, v3_6, v4_0, v5_0, v14_13.toJson(v6_1), v7_1, 0);
                            yq0 v14_14 = new yq0;
                            v14_14(v3_6, v4_0, 8, v0_14);
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v3_6, v1_2, v14_14, 0, 1, 0, 0, 0, 116, 0);
                        }
                    } else {
                        v1_9.getToastLd().postValue(v0_14.getString(com.yunke.lib_common.R$string.please_select_scheduled_task_date));
                        return;
                    }
                }
            }
        }
        return;
    }

    private final void selectTimePeriod(String p4, vl4 p5, int p6)
    {
        yi4 v0_0 = this.getDefaultTimePickerPosition(p4, p5);
        com.yunke.aioutbound.dialog.TimePeriodWheelDialog v1_1 = new com.yunke.aioutbound.dialog.TimePeriodWheelDialog(this.getContext());
        v1_1.c();
        v1_1.e(p4);
        v1_1.d(this.mTimePeriodList, v0_0);
        v1_1.b = new yi4(this, p4, p5, p6);
        return;
    }

    private final void setCallSetting()
    {
        this.callNumList.clear();
        com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_5 = 1;
        while(true) {
            int v3 = 0;
            if (v1_5 >= 4) {
                break;
            }
            zi4 v2_5 = this.callNumList;
            int v5_1 = this.getContext().getString(com.yunke.lib_common.R$string.number_s, new Object[] {String.valueOf(v1_5)}));
            v5_1.getClass();
            int v4_2 = new com.yunke.module_api.bean.SystemTagBean(v1_5, v5_1, "");
            int v5_2 = this.mRedialCount;
            if (v5_2 != 0) {
                if (v1_5 == v5_2) {
                    v3 = 1;
                }
                v4_2.setSelected(v3);
            } else {
                if (v1_5 == this.mDefRedialCount) {
                    v3 = 1;
                }
                v4_2.setSelected(v3);
            }
            v2_5.add(v4_2);
            v1_5++;
        }
        androidx.recyclerview.widget.RecyclerView v0_11 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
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
        com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v1_4 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_6 = v1_4.callSettingLayout;
            if (v1_6 != null) {
                com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_7 = v1_6.numberRv;
                if (v1_7 != null) {
                    ee.x(0, v0_5, 0, v0_5, v1_7);
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.callSettingLayout;
            if (v0_8 != null) {
                androidx.recyclerview.widget.RecyclerView v0_9 = v0_8.numberRv;
                if (v0_9 != null) {
                    com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v1_9 = new com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter();
                    v1_9.setList(this.callNumList);
                    v1_9.setOnItemClickListener(new zi4(this, v1_9));
                    v0_9.setAdapter(v1_9);
                }
            }
        }
        return;
    }

    private final void setClueFlowData(com.yunke.module_api.bean.TaskBean p7)
    {
        int v0_1;
        int v0_0 = p7.getAiCallTaskClueAllocates();
        int v1 = 1;
        if ((v0_0 == 0) || ((((java.util.Collection) v0_0).isEmpty() ^ 1) != 1)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        this.isFillingData = 1;
        android.widget.LinearLayout v3_1 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v3_1 != null) {
            android.widget.LinearLayout v3_2 = v3_1.switchClueFlow;
            if (v3_2 != null) {
                v3_2.setChecked(v0_1);
            }
        }
        this.isFillingData = 0;
        android.widget.LinearLayout v3_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        int v4 = 8;
        if (v3_4 != null) {
            android.widget.LinearLayout v3_5 = v3_4.clueRv;
            if (v3_5 != null) {
                int v5;
                if (v0_1 == 0) {
                    v5 = 8;
                } else {
                    v5 = 0;
                }
                v3_5.setVisibility(v5);
            }
        }
        android.widget.LinearLayout v3_7 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v3_7 != null) {
            android.widget.LinearLayout v3_8 = v3_7.forceTransferLayout;
            if (v3_8 != null) {
                if (v0_1 != 0) {
                    v4 = 0;
                }
                v3_8.setVisibility(v4);
            }
        }
        android.widget.Switch v6_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v6_2 != null) {
            android.widget.Switch v6_3 = v6_2.switchForceTransfer;
            if (v6_3 != null) {
                int v7_1 = p7.getForceClueTransfer();
                int v0_4 = com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType();
                if ((v7_1 == 0) || (v7_1.intValue() != v0_4)) {
                    v1 = 0;
                }
                v6_3.setChecked(v1);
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

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p0.viewBinding());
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

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        p0.showStartDatePicker();
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        p0.showEndDatePicker();
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.task.edit.TaskEditActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p3.viewBinding());
        int v0 = 8;
        if (v4_4 != null) {
            com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_9 = v4_4.clueRv;
            if (v4_9 != null) {
                int v2;
                if (p5 == null) {
                    v2 = 8;
                } else {
                    v2 = 0;
                }
                v4_9.setVisibility(v2);
            }
        }
        com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p3.viewBinding());
        if (v4_2 != null) {
            com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_3 = v4_2.forceTransferLayout;
            if (v4_3 != null) {
                if (p5 != null) {
                    v0 = 0;
                }
                v4_3.setVisibility(v0);
            }
        }
        if (!p3.isFillingData) {
            if (p5 == null) {
                com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_7 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) p3.viewModel());
                if (v4_7 != null) {
                    v4_7.f();
                }
                android.widget.Switch v3_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p3.viewBinding());
                if (v3_2 != null) {
                    android.widget.Switch v3_3 = v3_2.switchForceTransfer;
                    if (v3_3 != null) {
                        v3_3.setChecked(0);
                    }
                }
            } else {
                com.yunke.aioutbound.view.task.edit.TaskEditViewModel v4_8 = p3.mClueSwitchAdapter;
                if (v4_8 != null) {
                    android.widget.Switch v3_4;
                    com.yunke.aioutbound.view.task.edit.TaskEditViewModel v5_2 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) p3.viewModel());
                    if (v5_2 == null) {
                        v3_4 = kotlin.collections.CollectionsKt.emptyList();
                    } else {
                        v3_4 = v5_2.e(p3.getContext());
                    }
                    v4_8.setList(v3_4);
                    return;
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p0.viewBinding());
        if (v0_2 != null) {
            android.widget.LinearLayout v0_3 = v0_2.personalizedLayout;
            if (v0_3 != null) {
                android.widget.LinearLayout v0_4 = v0_3.personalizedContentLayout;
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

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        p0.showIntentionTemplateDialog();
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        p0.showCustomTemplateDialog();
        return;
    }

    private static final void setListener$lambda$7(com.yunke.aioutbound.view.task.edit.TaskEditActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        p1.isCallSettingEnabled = p3;
        int v2_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p1.viewBinding());
        if (v2_4 != 0) {
            int v2_5 = v2_4.callSettingLayout;
            if (v2_5 != 0) {
                int v2_6 = v2_5.callNumLayout;
                if (v2_6 != 0) {
                    int v3_1;
                    if (p3 == 0) {
                        v3_1 = 8;
                    } else {
                        v3_1 = 0;
                    }
                    v2_6.setVisibility(v3_1);
                }
            }
        }
        if (!p1.isCallSettingEnabled) {
            p1.mRedialCount = 0;
            return;
        } else {
            if (p1.mRedialCount == 0) {
                p1.mRedialCount = p1.mDefRedialCount;
            }
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$8(com.yunke.aioutbound.view.task.edit.TaskEditActivity p1)
    {
        new com.yunke.aioutbound.dialog.ReplayRulesWindow(p1.getContext()).d();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.module_api.bean.TaskBean p1)
    {
        if (p1 != null) {
            p0.setTaskDetail(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.edit.TaskEditActivity p1, Boolean p2)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, Boolean.TRUE)) {
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("编辑任务");
            p1.finish();
            p1.exitFromRight();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mClueSwitchAdapter;
        if (v0_1 != null) {
            if (p1 == null) {
                p1 = kotlin.collections.CollectionsKt.emptyList();
            }
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.module_api.bean.SeaAuthBean p1)
    {
        p0.mSeaAuthBean = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.intentionTemplateList = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.customTemplateList = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.task.edit.TaskEditActivity p5, java.util.List p6)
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

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.task.edit.TaskEditActivity p2, com.yunke.module_api.bean.SeaAuthBean p3)
    {
        p3.getClass();
        p2.clueResult(kotlin.collections.CollectionsKt.arrayListOf(new String[] {String.valueOf(p3.getId())})), String.valueOf(p3.getSeaName()), com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS);
        return kotlin.Unit.INSTANCE;
    }

    private final void setPersonalizedData(com.yunke.module_api.bean.TaskBean p7)
    {
        long v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_2 != 0) {
            long v0_5 = v0_2.personalizedLayout;
            if (v0_5 != 0) {
                long v4_0;
                v0_5.tvIntentionTemplate.setText(p7.getIntentionTemplateText());
                v0_5.tvFieldTemplate.setText(p7.getCustomTemplateText());
                long v0_1 = v0_5.switchPersonalized;
                int v1_1 = p7.getIntentionTemplateId();
                if (v1_1 == 0) {
                    v4_0 = 0;
                } else {
                    v4_0 = v1_1.longValue();
                }
                int v1_5;
                if (v4_0 > 0) {
                    v1_5 = 1;
                } else {
                    long v4_1;
                    int v1_3 = p7.getCustomTemplateId();
                    if (v1_3 == 0) {
                        v4_1 = 0;
                    } else {
                        v4_1 = v1_3.longValue();
                    }
                    if (v4_1 <= 0) {
                        v1_5 = 0;
                    }
                }
                long v0_4;
                v0_1.setChecked(v1_5);
                long v0_3 = p7.getCustomTemplateId();
                if (v0_3 == 0) {
                    v0_4 = this.mCustomTemplateId;
                } else {
                    v0_4 = v0_3.longValue();
                }
                long v0_6;
                this.mCustomTemplateId = v0_4;
                Long v7_1 = p7.getIntentionTemplateId();
                if (v7_1 == null) {
                    v0_6 = this.mIntentionTemplateId;
                } else {
                    v0_6 = v7_1.longValue();
                }
                this.mIntentionTemplateId = v0_6;
            }
        }
        return;
    }

    private final void setScheduledData(com.yunke.module_api.bean.TaskBean p7)
    {
        com.yunke.lib_common.util.DateUtil v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.util.DateUtil v0_3 = v0_2.scheduledLayout;
            if (v0_3 != null) {
                String[] v2_3;
                if (p7.isScheduled() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType()) {
                    v2_3 = 0;
                } else {
                    v2_3 = 1;
                }
                v0_3.switchScheduled.setChecked(v2_3);
                if (v0_3.switchScheduled.isChecked()) {
                    Long v1_12 = ((Iterable) kotlin.text.StringsKt.S(p7.getScheduledDays(), new String[] {","}), 0, 6));
                    String[] v2_7 = new java.util.ArrayList();
                    Long v1_13 = v1_12.iterator();
                    while (v1_13.hasNext()) {
                        boolean v4_5 = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.trim(((String) v1_13.next())).toString());
                        if (v4_5) {
                            v2_7.add(v4_5);
                        }
                    }
                    v0_3.cbMonday.setChecked(v2_7.contains(Integer.valueOf(1)));
                    v0_3.cbTuesday.setChecked(v2_7.contains(Integer.valueOf(2)));
                    v0_3.cbWednesday.setChecked(v2_7.contains(Integer.valueOf(3)));
                    v0_3.cbThursday.setChecked(v2_7.contains(Integer.valueOf(4)));
                    v0_3.cbFriday.setChecked(v2_7.contains(Integer.valueOf(5)));
                    v0_3.cbSaturday.setChecked(v2_7.contains(Integer.valueOf(6)));
                    v0_3.cbSunday.setChecked(v2_7.contains(Integer.valueOf(7)));
                    Long v1_23 = this.parseTimePeriods(p7.getScheduledTimePeriods());
                    if (!((java.util.Collection) v1_23).isEmpty()) {
                        String[] v2_13 = this.mScheduledTimePeriodAdapter;
                        if (v2_13 != null) {
                            v2_13.setList(v1_23);
                        }
                    }
                    Long v1_0 = p7.getStartDate();
                    String[] v2_0 = 0;
                    if (v1_0 == null) {
                        v1_0 = p7.getStartTime();
                    } else {
                        if (v1_0.length() <= 0) {
                            v1_0 = 0;
                        }
                        if (v1_0 == null) {
                        }
                    }
                    this.scheduledStartDate = this.parseDateMillis(v1_0);
                    Long v1_1 = p7.getEndDate();
                    if (v1_1 == null) {
                        v2_0 = p7.getEndTime();
                    } else {
                        if (v1_1.length() > 0) {
                            v2_0 = v1_1;
                        }
                        if (v2_0 == null) {
                        }
                    }
                    this.scheduledEndDate = this.parseDateMillis(v2_0);
                    Long v1_3 = this.scheduledStartDate;
                    if (v1_3 > 0) {
                        v0_3.tvStartDate.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(v1_3), new String[] {this.DATE_PATTERN})));
                    }
                    Long v1_6 = this.scheduledEndDate;
                    if (v1_6 > 0) {
                        v0_3.tvEndDate.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(v1_6), new String[] {this.DATE_PATTERN})));
                    }
                }
            }
        }
        return;
    }

    private final void setTaskDetail(com.yunke.module_api.bean.TaskBean p5)
    {
        android.widget.Switch v0_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.Switch v0_5 = v0_4.tvNameValue;
            if (v0_5 != null) {
                int v1_6 = p5.getTaskName();
                if (v1_6 == 0) {
                    v1_6 = "";
                }
                v0_5.setText(v1_6);
            }
        }
        android.widget.Switch v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.Switch v0_3 = v0_2.tvSourceValue;
            if (v0_3 != null) {
                int v1_1 = this.getCustomerSource(p5.getCustomerSource());
                int v2_1 = this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(p5.getPhoneCount())}));
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append(v1_1);
                v3_4.append(" (");
                v3_4.append(v2_1);
                v3_4.append(")");
                v0_3.setText(v3_4.toString());
            }
        }
        android.widget.Switch v0_7;
        android.widget.Switch v0_6 = p5.getRedialCount();
        int v1_5 = 0;
        if (v0_6 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_6.intValue();
        }
        this.mRedialCount = v0_7;
        android.widget.Switch v0_9 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_9 != null) {
            android.widget.Switch v0_10 = v0_9.callSettingLayout;
            if (v0_10 != null) {
                android.widget.Switch v0_11 = v0_10.switchCallSetting;
                if (v0_11 != null) {
                    if (this.mRedialCount > 0) {
                        v1_5 = 1;
                    }
                    v0_11.setChecked(v1_5);
                }
            }
        }
        this.setScheduledData(p5);
        this.setClueFlowData(p5);
        this.setPersonalizedData(p5);
        this.setCallSetting();
        return;
    }

    private final void showCustomTemplateDialog()
    {
        si4 v0_1 = ((Iterable) this.customTemplateList);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        si4 v0_7 = v0_1.iterator();
        while (v0_7.hasNext()) {
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_4 = v0_7.next();
            int v3_3 = ((com.yunke.module_api.bean.TagTemplateBean) v2_4).getName();
            if ((v3_3 != 0) && (v3_3.length() != 0)) {
                v1_1.add(v2_4);
            }
        }
        if (!v1_1.isEmpty()) {
            si4 v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_1 = v1_1.size();
            String v4_0 = 0;
            while (v4_0 < v2_1) {
                boolean v5_0 = v1_1.get(v4_0);
                v4_0++;
                boolean v5_1 = ((com.yunke.module_api.bean.TagTemplateBean) v5_0);
                v0_4.add(new gk4(v5_1.getId(), v5_1.getName(), v5_1.isSelect()));
            }
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_3 = new com.yunke.aioutbound.dialog.TemplateSelectDialog(this.getContext());
            String v4_3 = this.getString(com.yunke.lib_common.R$string.business_field_config);
            v4_3.getClass();
            v2_3.e(v4_3);
            v2_3.d(v0_4);
            v2_3.c = new si4(this, v1_1, 0);
            v2_3.show();
            return;
        } else {
            return;
        }
    }

    private static final void showCustomTemplateDialog$lambda$2(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1, int p2, gk4 p3)
    {
        String v1_5;
        p3.getClass();
        String v1_4 = ((com.yunke.module_api.bean.TagTemplateBean) p1.get(p2)).getId();
        if (v1_4 == null) {
            v1_5 = p0.mCustomTemplateId;
        } else {
            v1_5 = v1_4.longValue();
        }
        p0.mCustomTemplateId = v1_5;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p0.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.personalizedLayout;
            if (v0_3 != null) {
                android.widget.TextView v0_4 = v0_3.tvFieldTemplate;
                if (v0_4 != null) {
                    String v1_1 = p3.b;
                    if (v1_1 == null) {
                        v1_1 = "";
                    }
                    v0_4.setText(v1_1);
                }
            }
        }
        return;
    }

    private final void showEndDatePicker()
    {
        com.yunke.aioutbound.dialog.CalendarDialog v0_1 = new com.yunke.aioutbound.dialog.CalendarDialog(this.getContext());
        aj4 v1_3 = this.getString(com.yunke.lib_common.R$string.please_select_end_date);
        v1_3.getClass();
        v0_1.d(v1_3);
        v0_1.a = new aj4(this);
        v0_1.show();
        return;
    }

    private final void showIntentionTemplateDialog()
    {
        si4 v0_1 = ((Iterable) this.intentionTemplateList);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        si4 v0_7 = v0_1.iterator();
        while (v0_7.hasNext()) {
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_4 = v0_7.next();
            int v3_7 = ((com.yunke.module_api.bean.TagTemplateBean) v2_4).getName();
            if ((v3_7 != 0) && (v3_7.length() != 0)) {
                v1_1.add(v2_4);
            }
        }
        if (!v1_1.isEmpty()) {
            si4 v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_1 = v1_1.size();
            int v3_0 = 0;
            while (v3_0 < v2_1) {
                boolean v4_0 = v1_1.get(v3_0);
                v3_0++;
                boolean v4_1 = ((com.yunke.module_api.bean.TagTemplateBean) v4_0);
                v0_4.add(new gk4(v4_1.getId(), v4_1.getName(), v4_1.isSelect()));
            }
            com.yunke.aioutbound.dialog.TemplateSelectDialog v2_3 = new com.yunke.aioutbound.dialog.TemplateSelectDialog(this.getContext());
            int v3_3 = this.getString(com.yunke.lib_common.R$string.personalized_intention_config);
            v3_3.getClass();
            v2_3.e(v3_3);
            v2_3.d(v0_4);
            v2_3.c = new si4(this, v1_1, 1);
            v2_3.show();
            return;
        } else {
            return;
        }
    }

    private static final void showIntentionTemplateDialog$lambda$2(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1, int p2, gk4 p3)
    {
        String v1_5;
        p3.getClass();
        String v1_4 = ((com.yunke.module_api.bean.TagTemplateBean) p1.get(p2)).getId();
        if (v1_4 == null) {
            v1_5 = p0.mIntentionTemplateId;
        } else {
            v1_5 = v1_4.longValue();
        }
        p0.mIntentionTemplateId = v1_5;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) p0.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.personalizedLayout;
            if (v0_3 != null) {
                android.widget.TextView v0_4 = v0_3.tvIntentionTemplate;
                if (v0_4 != null) {
                    String v1_1 = p3.b;
                    if (v1_1 == null) {
                        v1_1 = "";
                    }
                    v0_4.setText(v1_1);
                }
            }
        }
        return;
    }

    private final void showStartDatePicker()
    {
        com.yunke.aioutbound.dialog.CalendarDialog v0_1 = new com.yunke.aioutbound.dialog.CalendarDialog(this.getContext());
        bj4 v1_3 = this.getString(com.yunke.lib_common.R$string.please_select_start_date);
        v1_3.getClass();
        v0_1.d(v1_3);
        v0_1.a = new bj4(this);
        v0_1.show();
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

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$4(p0, p1);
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

    public static synthetic void u(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$6(p0, p1);
        return;
    }

    public static synthetic void v(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, java.util.ArrayList p1, int p2, gk4 p3)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.showCustomTemplateDialog$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void x(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$4(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.task.edit.TaskEditActivity.setListener$lambda$3(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.task.edit.TaskEditActivity p0, com.yunke.module_api.bean.TaskBean p1)
    {
        return com.yunke.aioutbound.view.task.edit.TaskEditActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public final java.util.ArrayList getCallNumList()
    {
        return this.callNumList;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.task.edit.TaskEditViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            android.content.Context v1_2 = this.getContext().getString(com.yunke.lib_common.R$string.edit_task);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        kotlinx.coroutines.CoroutineScope v2_0 = this.getToolBarView();
        if (v2_0 != null) {
            kotlinx.coroutines.CoroutineDispatcher v3_0 = this.getString(com.yunke.lib_common.R$string.save);
            v3_0.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_0, v3_0, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
        }
        this.initClueRecycler();
        this.initScheduledTimePeriod();
        com.yunke.aioutbound.view.task.edit.TaskEditViewModel v0_4 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_4 != null) {
            android.content.Context v1_0 = this.getContext();
            String v8_1 = this.taskId;
            v1_0.getClass();
            v8_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new cj4(v0_4, v8_1, v1_0, 0), 2, 0);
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

    public void setListener()
    {
        android.widget.Switch v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 25));
        }
        android.widget.Switch v0_29 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_29 != null) {
            android.widget.Switch v0_1 = v0_29.scheduledLayout;
            if (v0_1 != null) {
                android.widget.Switch v0_2 = v0_1.switchScheduled;
                if (v0_2 != null) {
                    v0_2.setOnCheckedChangeListener(new ui4(this, 0));
                }
            }
        }
        android.widget.Switch v0_4 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.Switch v0_5 = v0_4.scheduledLayout;
            if (v0_5 != null) {
                android.widget.Switch v0_6 = v0_5.tvStartDate;
                if (v0_6 != null) {
                    v0_6.setOnClickListener(new vi4(this, 0));
                }
            }
        }
        android.widget.Switch v0_8 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_8 != null) {
            android.widget.Switch v0_9 = v0_8.scheduledLayout;
            if (v0_9 != null) {
                android.widget.Switch v0_10 = v0_9.tvEndDate;
                if (v0_10 != null) {
                    v0_10.setOnClickListener(new vi4(this, 1));
                }
            }
        }
        android.widget.Switch v0_12 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_12 != null) {
            android.widget.Switch v0_13 = v0_12.switchClueFlow;
            if (v0_13 != null) {
                v0_13.setOnCheckedChangeListener(new ui4(this, 1));
            }
        }
        android.widget.Switch v0_15 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_15 != null) {
            android.widget.Switch v0_16 = v0_15.personalizedLayout;
            if (v0_16 != null) {
                android.widget.Switch v0_17 = v0_16.switchPersonalized;
                if (v0_17 != null) {
                    v0_17.setOnCheckedChangeListener(new ui4(this, 2));
                }
            }
        }
        android.widget.Switch v0_19 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_19 != null) {
            android.widget.Switch v0_20 = v0_19.personalizedLayout;
            if (v0_20 != null) {
                android.widget.Switch v0_21 = v0_20.tvIntentionTemplate;
                if (v0_21 != null) {
                    v0_21.setOnClickListener(new vi4(this, 2));
                }
            }
        }
        android.widget.Switch v0_23 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_23 != null) {
            android.widget.Switch v0_24 = v0_23.personalizedLayout;
            if (v0_24 != null) {
                android.widget.Switch v0_26 = v0_24.tvFieldTemplate;
                if (v0_26 != null) {
                    v0_26.setOnClickListener(new vi4(this, 3));
                }
            }
        }
        android.widget.Switch v0_28 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v0_28 != null) {
            android.widget.Switch v0_30 = v0_28.callSettingLayout;
            if (v0_30 != null) {
                android.widget.Switch v0_31 = v0_30.switchCallSetting;
                if (v0_31 != null) {
                    v0_31.setOnCheckedChangeListener(new ui4(this, 3));
                }
            }
        }
        android.widget.TextView v2_2;
        android.widget.TextView v2_0 = ((com.yunke.aioutbound.databinding.ActivityTaskEditBinding) this.viewBinding());
        if (v2_0 == null) {
            v2_2 = 0;
        } else {
            android.widget.TextView v2_1 = v2_0.callSettingLayout;
            if (v2_1 == null) {
            } else {
                v2_2 = v2_1.tvReplayRules;
            }
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v2_2, new me4(this, 3));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(14, new ti4(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(14, new ti4(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(14, new ti4(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(14, new ti4(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_12 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(14, new ti4(this, 4)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_16 = ((com.yunke.aioutbound.view.task.edit.TaskEditViewModel) this.viewModel());
        if (v0_16 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_17 = v0_16.f;
            if (v0_17 != null) {
                v0_17.observe(this, new k04(14, new ti4(this, 5)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_18 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_18.with("event_clue_flow_user_ids").observe(this, new k04(14, new ti4(this, 6)));
        v0_18.with("event_clue_flow_sea").observe(this, new k04(14, new ti4(this, 7)));
        return;
    }
}
