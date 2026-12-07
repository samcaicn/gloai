package com.yunke.home.ui.timbre;
public final class TimbreAdapter extends androidx.recyclerview.widget.ListAdapter {
    public final boolean a;
    public String b;
    public String c;
    public int d;
    public int e;
    public boolean f;
    public j4.p g;
    public j4.p h;
    public j4.l i;

    public TimbreAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public TimbreAdapter(boolean p2)
    {
        super(com.yunke.home.ui.timbre.TimbreAdapter$a.a);
        super.a = p2;
        return;
    }

    public synthetic TimbreAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public static final synthetic com.yunke.api.home.model.SpeakInfo e(com.yunke.home.ui.timbre.TimbreAdapter p0, int p1)
    {
        return ((com.yunke.api.home.model.SpeakInfo) p0.getItem(p1));
    }

    public static final synthetic boolean f(com.yunke.home.ui.timbre.TimbreAdapter p0)
    {
        return p0.a;
    }

    public static final synthetic String g(com.yunke.home.ui.timbre.TimbreAdapter p0, android.content.Context p1, String p2)
    {
        return p0.w(p1, p2);
    }

    public static final synthetic int h(com.yunke.home.ui.timbre.TimbreAdapter p0, android.content.Context p1, String p2)
    {
        return p0.x(p1, p2);
    }

    private final String w(android.content.Context p1, String p2)
    {
        String v0_2;
        switch (p2.hashCode()) {
            case -1867169789:
                if (p2.equals("success")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_success;
                } else {
                    v0_2 = com.yunke.home.R$string.timbre_state_unknown;
                }
                break;
            case -1422950650:
                if (p2.equals("active")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_active;
                } else {
                }
                break;
            case -1309235419:
                if (p2.equals("expired")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_expired;
                } else {
                }
                break;
            case -284840886:
                if (!p2.equals("unknown")) {
                } else {
                    v0_2 = com.yunke.home.R$string.timbre_state_unknown;
                }
                break;
            case 892123208:
                if (p2.equals("reclaimed")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_reclaimed;
                } else {
                }
                break;
            case 1276119258:
                if (p2.equals("training")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_training;
                } else {
                }
                break;
            default:
        }
        String v0_12 = p1.getString(v0_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "getString(...)");
        return v0_12;
    }

    private final int x(android.content.Context p1, String p2)
    {
        int v0_4;
        switch (p2.hashCode()) {
            case -1867169789:
                if (p2.equals("success")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_success;
                } else {
                    v0_4 = com.yunke.home.R$color.timbre_state_unknown;
                }
                break;
            case -1422950650:
                if (p2.equals("active")) {
                } else {
                }
                break;
            case -1309235419:
                if (p2.equals("expired")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_warning;
                } else {
                }
                break;
            case -284840886:
                if (p2.equals("unknown")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_unknown;
                } else {
                }
                break;
            case 892123208:
                if (p2.equals("reclaimed")) {
                } else {
                }
                break;
            case 1276119258:
                if (p2.equals("training")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_training;
                } else {
                }
                break;
            default:
        }
        return androidx.core.content.ContextCompat.getColor(p1, v0_4);
    }

    public final void i()
    {
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.notifyDataSetChanged();
        return;
    }

    public final j4.p j()
    {
        return this.g;
    }

    public final j4.l k()
    {
        return this.i;
    }

    public final j4.p l()
    {
        return this.h;
    }

    public final int m()
    {
        return this.e;
    }

    public final int n()
    {
        return this.d;
    }

    public final String o()
    {
        return this.c;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.r(((com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.s(p1, p2);
    }

    public final String p()
    {
        return this.b;
    }

    public final boolean q()
    {
        return this.f;
    }

    public void r(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        com.yunke.api.home.model.SpeakInfo v1_1 = this.getItem(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getItem(...)");
        p2.g(((com.yunke.api.home.model.SpeakInfo) v1_1), p3);
        return;
    }

    public com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder s(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemTimbreBinding v2_1 = com.yunke.home.databinding.ItemTimbreBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        return new com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder(this, v2_1);
    }

    public final void t(j4.p p1)
    {
        this.g = p1;
        return;
    }

    public final void u(j4.l p1)
    {
        this.i = p1;
        return;
    }

    public final void v(j4.p p1)
    {
        this.h = p1;
        return;
    }

    public final void y(String p1, int p2, int p3, boolean p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        this.notifyDataSetChanged();
        return;
    }

    public final void z(String p1)
    {
        this.b = p1;
        this.notifyDataSetChanged();
        return;
    }
}
