package com.yunke.home.ui.liveStream.video.sequence.local;
public final class LocalVideoKeywordView extends android.widget.LinearLayout {
    public final com.yunke.home.databinding.ViewVideoKeywordBinding a;
    public com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView$a b;
    public final kotlin.c c;

    public LocalVideoKeywordView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public LocalVideoKeywordView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public LocalVideoKeywordView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        com.yunke.home.databinding.ViewVideoKeywordBinding v3_2 = com.yunke.home.databinding.ViewVideoKeywordBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(...)");
        super.a = v3_2;
        super.c = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView$adapter$2(super));
        v3_2.rvList.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p2));
        v3_2.rvList.setAdapter(super.getAdapter());
        return;
    }

    public synthetic LocalVideoKeywordView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter a(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView p0)
    {
        return p0.getAdapter();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView$a b(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView p0)
    {
        return p0.b;
    }

    private final com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter getAdapter()
    {
        return ((com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter) this.c.getValue());
    }

    public final void c(int p1)
    {
        this.getAdapter().notifyItemChanged(p1);
        return;
    }

    public final java.util.List getList()
    {
        return this.getAdapter().g();
    }

    public final void setAddKeywordListener(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public final void setData(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.getAdapter().b(p2);
        return;
    }
}
