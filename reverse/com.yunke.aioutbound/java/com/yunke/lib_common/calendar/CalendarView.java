package com.yunke.lib_common.calendar;
public final class CalendarView extends androidx.constraintlayout.widget.ConstraintLayout implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final com.yunke.lib_common.calendar.CalendarView$Companion Companion = None;
    private static final String TAG = "CalendarView";
    private final String PATTERN;
    private java.time.LocalDate currLocalDate;
    private com.yunke.lib_common.calendar.CalendarAdapter mAdapter;
    private android.content.Context mContext;
    private com.yunke.lib_common.listener.OnCallbackListener mListener;
    private com.yunke.lib_common.databinding.ViewCalendarBinding mViewBinding;
    private long selectedTime;

    static CalendarView()
    {
        com.yunke.lib_common.calendar.CalendarView.Companion = new com.yunke.lib_common.calendar.CalendarView$Companion(0);
        return;
    }

    public CalendarView(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public CalendarView(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public CalendarView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        p2.getClass();
        super(p2, p3, p4);
        super.currLocalDate = java.time.LocalDate.now();
        super.PATTERN = "yyyy年MM月";
        super.mContext = p2;
        super.init(p2, p3, p4);
        return;
    }

    public static synthetic void c(com.yunke.lib_common.calendar.CalendarView p0, android.view.View p1)
    {
        com.yunke.lib_common.calendar.CalendarView.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.lib_common.calendar.CalendarView p0, android.view.View p1)
    {
        com.yunke.lib_common.calendar.CalendarView.setListener$lambda$1(p0, p1);
        return;
    }

    private final void init(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        this.mViewBinding = com.yunke.lib_common.databinding.ViewCalendarBinding.bind(android.view.LayoutInflater.from(p2).inflate(com.yunke.lib_common.R$layout.view_calendar, this));
        this.mAdapter = new com.yunke.lib_common.calendar.CalendarAdapter(this);
        com.yunke.lib_common.calendar.CalendarAdapter v3_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(p2, 1089470464);
        int vtmp5 = com.yunke.lib_common.util.DisplayUtil.dip2px(p2, 1075838976);
        int v0_0 = this.mViewBinding;
        if (v0_0 != 0) {
            int v0_1 = v0_0.recyclerView;
            if (v0_1 != 0) {
                ee.x(vtmp5, v3_2, vtmp5, v3_2, v0_1);
            }
        }
        com.yunke.lib_common.calendar.CalendarAdapter v3_3 = this.mViewBinding;
        if (v3_3 != null) {
            com.yunke.lib_common.calendar.CalendarAdapter v3_4 = v3_3.recyclerView;
            if (v3_4 != null) {
                v3_4.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(p2, 7));
            }
        }
        androidx.recyclerview.widget.RecyclerView v2_1 = this.mViewBinding;
        if (v2_1 != null) {
            androidx.recyclerview.widget.RecyclerView v2_2 = v2_1.recyclerView;
            if (v2_2 != null) {
                v2_2.setAdapter(this.mAdapter);
            }
        }
        this.setMonthData();
        this.setListener();
        return;
    }

    private final void setListener()
    {
        android.widget.ImageButton v0_0 = this.mViewBinding;
        if (v0_0 != null) {
            android.widget.ImageButton v0_2 = v0_0.ibLeft;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new o20(this, 0));
            }
        }
        android.widget.ImageButton v0_3 = this.mViewBinding;
        if (v0_3 != null) {
            android.widget.ImageButton v0_1 = v0_3.ibRight;
            if (v0_1 != null) {
                v0_1.setOnClickListener(new o20(this, 1));
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_common.calendar.CalendarView p2, android.view.View p3)
    {
        p2.currLocalDate = p2.currLocalDate.minusMonths(1);
        p2.setMonthData();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_common.calendar.CalendarView p2, android.view.View p3)
    {
        p2.currLocalDate = p2.currLocalDate.plusMonths(1);
        p2.setMonthData();
        return;
    }

    private final void setMonthData()
    {
        com.yunke.lib_common.util.LogUtil.i("CalendarView", "setMonthData()");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1_8 = this.mViewBinding;
        if (v1_8 != 0) {
            int v1_9 = v1_8.tvTitle;
            if (v1_9 != 0) {
                int v3_0 = this.currLocalDate;
                v3_0.getClass();
                v1_9.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.getMonth(v3_0, this.PATTERN));
            }
        }
        int v1_4 = this.currLocalDate.withDayOfMonth(1).getDayOfWeek().getValue();
        if (v1_4 != 7) {
            int v3_2 = 0;
            while (v3_2 < v1_4) {
                v0_2.add(new com.yunke.lib_common.calendar.CalendarBean("", "", 0, 0));
                v3_2++;
            }
        }
        this.currLocalDate.getDayOfMonth();
        v0_2.size();
        int v1_7 = this.currLocalDate.lengthOfMonth();
        if (1 <= v1_7) {
            int v3_3 = 1;
            while(true) {
                String v7_0 = com.yunke.lib_common.util.DateUtil.getDayToString(String.valueOf(v3_3));
                long v5_1 = com.yunke.lib_common.util.DateUtil.INSTANCE;
                long v9 = v5_1.getTimestampForDate(this.currLocalDate.getYear(), this.currLocalDate.getMonthValue(), v3_3);
                if ((v9 == v5_1.getTimestampForDate(java.time.LocalDate.now().getYear(), java.time.LocalDate.now().getMonthValue(), java.time.LocalDate.now().getDayOfMonth())) && (this.selectedTime == 0)) {
                    this.selectedTime = v9;
                }
                String v11_5;
                String v8_4 = v5_1.getChineseCalendar(v9);
                if (v9 != this.selectedTime) {
                    v11_5 = 0;
                } else {
                    v11_5 = 1;
                }
                v0_2.add(new com.yunke.lib_common.calendar.CalendarBean(v7_0, v8_4, v9, v11_5));
                if (v3_3 == v1_7) {
                    break;
                }
                v3_3++;
            }
        }
        com.yunke.lib_common.calendar.CalendarAdapter v15_1 = this.mAdapter;
        if (v15_1 != null) {
            v15_1.setList(v0_2);
        }
        return;
    }

    public void onItemClick(android.view.View p6, int p7, com.yunke.lib_common.calendar.CalendarBean p8)
    {
        p6.getClass();
        p8.getClass();
        if (p8.getDate().length() != 0) {
            this.selectedTime = p8.getTimeStamp();
            Long v6_1 = this.mAdapter;
            if (v6_1 != null) {
                Long v6_2 = v6_1.getList();
                if (v6_2 != null) {
                    Long v6_3 = ((Iterable) v6_2);
                    java.util.ArrayList v7_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_3));
                    Long v6_4 = v6_3.iterator();
                    while (v6_4.hasNext()) {
                        int v1_2;
                        kotlin.Unit v0_3 = ((com.yunke.lib_common.calendar.CalendarBean) v6_4.next());
                        if (v0_3.getTimeStamp() != this.selectedTime) {
                            v1_2 = 0;
                        } else {
                            v1_2 = 1;
                        }
                        v0_3.setSelect(v1_2);
                        v0_3.setInterval(0);
                        v7_1.add(kotlin.Unit.INSTANCE);
                    }
                }
            }
            Long v6_5 = this.mAdapter;
            if (v6_5 != null) {
                v6_5.notifyDataSetChanged();
            }
            com.yunke.lib_common.listener.OnCallbackListener v5_1 = this.mListener;
            if (v5_1 != null) {
                v5_1.onCallback(Long.valueOf(p8.getTimeStamp()));
            }
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.lib_common.calendar.CalendarBean) p3));
        return;
    }

    public final void setListener(com.yunke.lib_common.listener.OnCallbackListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return;
    }
}
