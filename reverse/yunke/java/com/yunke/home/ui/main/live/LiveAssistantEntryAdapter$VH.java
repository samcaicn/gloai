package com.yunke.home.ui.main.live;
public final class LiveAssistantEntryAdapter$VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemLiveAssistantEntryBinding a;
    public final synthetic com.yunke.home.ui.main.live.LiveAssistantEntryAdapter b;

    public LiveAssistantEntryAdapter$VH(com.yunke.home.ui.main.live.LiveAssistantEntryAdapter p2, com.yunke.home.databinding.ItemLiveAssistantEntryBinding p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "binding");
        this.b = p2;
        super(p3.getRoot());
        super.a = p3;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.main.live.LiveAssistantEntryAdapter p0, com.yunke.home.ui.main.live.LiveAssistantEntry p1, android.view.View p2)
    {
        com.yunke.home.ui.main.live.LiveAssistantEntryAdapter$VH.c(p0, p1, p2);
        return;
    }

    public static final void c(com.yunke.home.ui.main.live.LiveAssistantEntryAdapter p0, com.yunke.home.ui.main.live.LiveAssistantEntry p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$entry");
        com.yunke.home.ui.main.live.LiveAssistantEntryAdapter.e(p0).invoke(p1);
        return;
    }

    public final void b(com.yunke.home.ui.main.live.LiveAssistantEntry p4)
    {
        com.yunke.home.ui.main.live.a v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entry");
        this.a.ivIcon.setImageResource(p4.getIconRes());
        androidx.appcompat.widget.LinearLayoutCompat v0_6 = this.a.tvTitle;
        com.yunke.home.ui.main.live.a v1_0 = p4.getTitleRes();
        if (v1_0 == null) {
            v1_2 = p4.getTitleText();
            if (v1_2 == null) {
                v1_2 = "";
            }
        } else {
            v1_2 = this.a.getRoot().getContext().getString(v1_0.intValue());
            if (v1_2 == null) {
            }
        }
        v0_6.setText(v1_2);
        this.a.getRoot().setOnClickListener(new com.yunke.home.ui.main.live.a(this.b, p4));
        return;
    }
}
