package com.yunke.home.ui.script;
public final class RoomScriptAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public Long b;
    public boolean c;
    public j4.l d;
    public j4.l e;
    public final java.text.SimpleDateFormat f;

    public RoomScriptAdapter()
    {
        super(0, 1, 0);
        super.c = 1;
        super.f = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault());
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.script.RoomScriptAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.RoomScriptAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.script.RoomScriptAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.RoomScriptAdapter.y(p0, p1, p2);
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.script.RoomScriptAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Object v0_2 = p0.getBindingAdapterPosition();
        if (v0_2 != -1) {
            j4.l v2_3 = p1.d;
            if (v2_3 != null) {
                Object v0_1 = p1.getItem(v0_2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_3.invoke(v0_1);
            }
        }
        return;
    }

    public static final void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.script.RoomScriptAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Object v0_2 = p0.getBindingAdapterPosition();
        if (v0_2 != -1) {
            j4.l v2_3 = p1.e;
            if (v2_3 != null) {
                Object v0_1 = p1.getItem(v0_2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_3.invoke(v0_1);
            }
        }
        return;
    }

    public final void A(j4.l p1)
    {
        this.e = p1;
        return;
    }

    public final void B(j4.l p1)
    {
        this.d = p1;
        return;
    }

    public final void C(Long p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, p2)) {
            this.b = p2;
            this.notifyDataSetChanged();
        }
        return;
    }

    public final void D(boolean p2)
    {
        if (this.c != p2) {
            this.c = p2;
            this.notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.api.home.model.LiveScriptEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.api.home.model.LiveScriptEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        com.yunke.home.ui.script.d v0_3 = ((com.yunke.home.databinding.ItemRoomScriptBinding) p9.a());
        v0_3.tvName.setText(p10.getName());
        com.yunke.home.ui.script.c v1_0 = v0_3.tvSpeaker;
        boolean v2_0 = p10.getSpeakerName();
        Long v4_0 = 0;
        if (kotlin.text.StringsKt__StringsKt.W(v2_0)) {
            v2_0 = 0;
        }
        if (!v2_0) {
            boolean v2_1 = p10.getSpeakerId();
            if (!kotlin.text.StringsKt__StringsKt.W(v2_1)) {
                v4_0 = v2_1;
            }
            if (v4_0 != null) {
                v2_0 = v4_0;
            } else {
                v2_0 = "未设置音色";
            }
        }
        boolean v2_8;
        long v3_3 = new StringBuilder();
        v3_3.append("音色：");
        v3_3.append(v2_0);
        v1_0.setText(v3_3.toString());
        com.yunke.home.ui.script.c v1_1 = v0_3.tvDate;
        boolean v2_4 = this.f.format(new java.util.Date(p10.getUpdateTime()));
        long v3_7 = new StringBuilder();
        v3_7.append("编辑时间：");
        v3_7.append(v2_4);
        v1_1.setText(v3_7.toString());
        com.yunke.home.ui.script.c v1_2 = v0_3.ivCheck;
        boolean v2_6 = this.b;
        long v3_8 = p10.getId();
        android.widget.ImageView v10_1 = 8;
        if ((!v2_6) || (v2_6.longValue() != v3_8)) {
            v2_8 = 8;
        } else {
            v2_8 = 0;
        }
        v1_2.setVisibility(v2_8);
        if (this.c) {
            v10_1 = 0;
        }
        v0_3.ivDelete.setVisibility(v10_1);
        v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.script.c(p9, this));
        v0_3.ivDelete.setOnClickListener(new com.yunke.home.ui.script.d(p9, this));
        return;
    }

    public com.yunke.home.databinding.ItemRoomScriptBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemRoomScriptBinding v0_1 = com.yunke.home.databinding.ItemRoomScriptBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
