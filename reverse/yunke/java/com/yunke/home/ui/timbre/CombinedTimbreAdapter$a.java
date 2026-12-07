package com.yunke.home.ui.timbre;
public final class CombinedTimbreAdapter$a extends androidx.recyclerview.widget.DiffUtil$ItemCallback {
    public static final com.yunke.home.ui.timbre.CombinedTimbreAdapter$a a;

    static CombinedTimbreAdapter$a()
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter$a.a = new com.yunke.home.ui.timbre.CombinedTimbreAdapter$a();
        return;
    }

    private CombinedTimbreAdapter$a()
    {
        return;
    }

    public boolean a(com.yunke.home.ui.timbre.l p1, com.yunke.home.ui.timbre.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "newItem");
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, p2);
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.home.ui.timbre.l) p1), ((com.yunke.home.ui.timbre.l) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.home.ui.timbre.l) p1), ((com.yunke.home.ui.timbre.l) p2));
    }

    public boolean b(com.yunke.home.ui.timbre.l p2, com.yunke.home.ui.timbre.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "newItem");
        if ((p2.a() != p3.a()) || ((p2.b().getId() != p3.b().getId()) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.b().getSpeakId(), p3.b().getSpeakId())))) {
            return 0;
        } else {
            return 1;
        }
    }
}
