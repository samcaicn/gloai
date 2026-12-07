package com.yunke.helper.ui.logsummary.view;
public final class TotalTimeSelectorView extends com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView {
    public static final int l;

    static TotalTimeSelectorView()
    {
        return;
    }

    public TotalTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public TotalTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public TotalTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        return;
    }

    public synthetic TotalTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    protected void M()
    {
        return;
    }

    protected boolean N()
    {
        return 0;
    }

    protected String getCurrentTimeValue()
    {
        return "total";
    }

    protected String getInitialTimeText()
    {
        return "全部数据";
    }

    protected int getTimeType()
    {
        return 4;
    }

    protected void s()
    {
        return;
    }
}
