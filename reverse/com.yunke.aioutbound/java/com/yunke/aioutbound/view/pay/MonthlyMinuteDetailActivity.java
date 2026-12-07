package com.yunke.aioutbound.view.pay;
public final class MonthlyMinuteDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final ep2 Companion = None;
    private static final int STATUS_AVAILABLE = 0;
    private static final int STATUS_EXPIRED = 2;
    private static final int STATUS_PENDING = 1;
    private com.yunke.aioutbound.view.pay.MonthlySubscriptionAdapter adapter;
    private java.util.List availableList;
    private int currentStatus;
    private java.util.List expiredList;
    private java.util.List pendingList;

    static MonthlyMinuteDetailActivity()
    {
        com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.Companion = new ep2();
        return;
    }

    public MonthlyMinuteDetailActivity()
    {
        this.availableList = kotlin.collections.CollectionsKt.emptyList();
        this.pendingList = kotlin.collections.CollectionsKt.emptyList();
        this.expiredList = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    private final java.util.List buildExpiredItems(java.util.List p10)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.util.ArrayList v1_1 = new java.util.ArrayList((p10.size() + 4));
        java.util.Iterator v10_3 = ((Iterable) kotlin.collections.CollectionsKt.sortedWith(((Iterable) p10), new wr(19))).iterator();
        String v2_1 = 0;
        while (v10_3.hasNext()) {
            jp2 v4_3;
            pp2 v3_2 = ((pp2) v10_3.next());
            jp2 v4_0 = v3_2.h;
            if ((v4_0 == null) || (v4_0.longValue() <= 0)) {
                v4_3 = kotlin.TuplesKt.to("", this.getString(com.yunke.lib_common.R$string.monthly_expire_month_unknown));
            } else {
                v0.setTimeInMillis(v4_0.longValue());
                String v5_3 = v0.get(1);
                boolean v6_2 = (v0.get(2) + 1);
                jp2 v4_7 = new StringBuilder();
                v4_7.append(v5_3);
                v4_7.append("-");
                v4_7.append(v6_2);
                v4_3 = kotlin.TuplesKt.to(v4_7.toString(), this.getString(com.yunke.lib_common.R$string.monthly_expire_month_format, new Object[] {Integer.valueOf(v5_3), Integer.valueOf(v6_2)})));
            }
            String v5_8 = ((String) v4_3.component1());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_8, v2_1)) {
                v1_1.add(new kp2(((String) v4_3.component2())));
                v2_1 = v5_8;
            }
            v1_1.add(new jp2(v3_2));
        }
        return v1_1;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void renderSections()
    {
        com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            int v2_10;
            v0_1.tvAvailableCount.setText(String.valueOf(this.availableList.size()));
            v0_1.tvPendingCount.setText(String.valueOf(this.pendingList.size()));
            v0_1.tvExpiredCount.setText(String.valueOf(this.expiredList.size()));
            int v3 = 1;
            int v4 = 0;
            if (this.currentStatus != 0) {
                v2_10 = 0;
            } else {
                v2_10 = 1;
            }
            int v2_12;
            v0_1.tabAvailable.setSelected(v2_10);
            if (this.currentStatus != 1) {
                v2_12 = 0;
            } else {
                v2_12 = 1;
            }
            int v2_14;
            v0_1.tabPending.setSelected(v2_12);
            if (this.currentStatus != 2) {
                v2_14 = 0;
            } else {
                v2_14 = 1;
            }
            v0_1.tabExpired.setSelected(v2_14);
            int v1_13 = this.adapter;
            if (v1_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v1_13 = 0;
            }
            int v2_24;
            java.util.ArrayList v6_1;
            int v2_16 = this.currentStatus;
            if (v2_16 == 0) {
                int v2_18 = ((Iterable) this.availableList);
                v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_18));
                int v2_19 = v2_18.iterator();
                while (v2_19.hasNext()) {
                    v6_1.add(new jp2(((pp2) v2_19.next())));
                }
                v2_24 = v6_1;
            } else {
                if (v2_16 == 1) {
                    int v2_22 = ((Iterable) this.pendingList);
                    v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_22));
                    int v2_23 = v2_22.iterator();
                    while (v2_23.hasNext()) {
                        v6_1.add(new jp2(((pp2) v2_23.next())));
                    }
                } else {
                    v2_24 = this.buildExpiredItems(this.expiredList);
                }
            }
            int v2_28;
            v1_13.setList(v2_24);
            int v2_27 = this.currentStatus;
            if (v2_27 == 1) {
                v2_28 = com.yunke.lib_common.R$string.monthly_sort_hint_pending;
            } else {
                if (v2_27 == 2) {
                    v2_28 = com.yunke.lib_common.R$string.monthly_sort_hint_expired;
                } else {
                    v2_28 = com.yunke.lib_common.R$string.monthly_sort_hint_asc;
                }
            }
            v0_1.tvSortHint.setText(v2_28);
            if ((((java.util.Collection) this.availableList).isEmpty()) && ((((java.util.Collection) this.pendingList).isEmpty()) && (((java.util.Collection) this.expiredList).isEmpty()))) {
                v3 = 0;
            }
            int v2_1;
            android.widget.LinearLayout v9_4 = v0_1.tabStatusBar;
            v9_4.getClass();
            if (v3 == 0) {
                v2_1 = 8;
            } else {
                v2_1 = 0;
            }
            int v2_2;
            v9_4.setVisibility(v2_1);
            android.widget.LinearLayout v9_5 = v0_1.tvSortHint;
            v9_5.getClass();
            if (v3 == 0) {
                v2_2 = 8;
            } else {
                v2_2 = 0;
            }
            int v2_3;
            v9_5.setVisibility(v2_2);
            android.widget.LinearLayout v9_6 = v0_1.rvSubscriptions;
            v9_6.getClass();
            if (v3 == 0) {
                v2_3 = 8;
            } else {
                v2_3 = 0;
            }
            v9_6.setVisibility(v2_3);
            android.widget.LinearLayout v9_7 = v0_1.emptyState;
            v9_7.getClass();
            if (v3 != 0) {
                v4 = 8;
            }
            v9_7.setVisibility(v4);
            return;
        } else {
            return;
        }
    }

    private final void selectStatus(int p2)
    {
        if (this.currentStatus != p2) {
            this.currentStatus = p2;
            this.renderSections();
            return;
        } else {
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p1)
    {
        p1.selectStatus(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p1)
    {
        p1.selectStatus(1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p1)
    {
        p1.selectStatus(2);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.availableList = p1;
        p0.renderSections();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.pendingList = p1;
        p0.renderSections();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, java.util.List p1)
    {
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        p0.expiredList = p1;
        p0.renderSections();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.pay.MonthlyMinuteDetailActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.tvHint1;
            if (v0_4 != null) {
                int v1_1;
                if (!p1.booleanValue()) {
                    v1_1 = com.yunke.lib_common.R$string.monthly_header_tip_company;
                } else {
                    v1_1 = com.yunke.lib_common.R$string.monthly_header_tip_personal;
                }
                v0_4.setText(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        this.adapter = new com.yunke.aioutbound.view.pay.MonthlySubscriptionAdapter();
        com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel v0_5 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) this.viewBinding());
        if (v0_5 != null) {
            com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel v0_6 = v0_5.rvSubscriptions;
            if (v0_6 != null) {
                v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_6.getContext()));
                int v1_1 = this.adapter;
                if (v1_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v1_1 = 0;
                }
                v0_6.setAdapter(v1_1);
                v0_6.setNestedScrollingEnabled(0);
            }
        }
        com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel v0_3 = ((com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel) this.viewModel());
        if (v0_3 != null) {
            v0_3.loadData(this.getContext());
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_2 = this.getToolBarView();
        if (v2_2 != 0) {
            String v0_1 = this.getString(com.yunke.lib_common.R$string.minute_detail_monthly);
            v0_1.getClass();
            v2_2.setTitleText(v0_1);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v1_1 = this.getToolBarView();
        if (v1_1 != null) {
            v1_1.setMenuLayoutVisibility(8);
        }
        return;
    }

    public void setListener()
    {
        cp2 v1_9;
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        cp2 v1_8 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) this.viewBinding());
        android.widget.LinearLayout v2 = 0;
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.tabAvailable;
        }
        cp2 v1_2;
        v0.setOnClickListener(v1_9, new cp2(this, 0));
        cp2 v1_1 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tabPending;
        }
        v0.setOnClickListener(v1_2, new cp2(this, 1));
        cp2 v1_5 = ((com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding) this.viewBinding());
        if (v1_5 != null) {
            v2 = v1_5.tabExpired;
        }
        v0.setOnClickListener(v2, new cp2(this, 2));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.a;
            if (v0_11 != null) {
                v0_11.observe(this, new l32(10, new dp2(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(10, new dp2(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(10, new dp2(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(10, new dp2(this, 3)));
            }
        }
        return;
    }
}
