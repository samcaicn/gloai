package com.yunke.home.ui.task;
public final class LiveTaskAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public LiveTaskAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemRemove");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.task.LiveTaskAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.task.LiveTaskAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.task.LiveTaskAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.task.LiveTaskAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.task.LiveTaskAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.c.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public static final void y(com.yunke.home.ui.task.LiveTaskAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public final String A(String p1)
    {
        switch (p1.hashCode()) {
            case -1325936172:
                if (p1.equals("douyin")) {
                    return w.d.d(com.yunke.home.R$string.home_dy);
                } else {
                }
            case -881000146:
                if (p1.equals("taobao")) {
                    return w.d.d(com.yunke.home.R$string.home_tb);
                } else {
                }
            case -873713414:
                if (p1.equals("tiktok")) {
                    return "Tiktok";
                } else {
                }
            case -791770330:
                if (p1.equals("wechat")) {
                    return w.d.d(com.yunke.home.R$string.home_wx);
                } else {
                }
            case -444414699:
                if (p1.equals("pinduoduo")) {
                    return w.d.d(com.yunke.home.R$string.home_pdd);
                } else {
                }
            case 945738687:
                if (p1.equals("meituan")) {
                    return w.d.d(com.yunke.home.R$string.home_mt);
                } else {
                }
            case 1138387213:
                if (p1.equals("kuaishou")) {
                    return w.d.d(com.yunke.home.R$string.home_ks);
                } else {
                }
            case 1997822977:
                if (p1.equals("xiaohongshu")) {
                    return w.d.d(com.yunke.home.R$string.home_xhs);
                } else {
                }
            default:
        }
        return "自定义";
    }

    public com.yunke.home.databinding.ItemLiveTaskBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLiveTaskBinding v0_1 = com.yunke.home.databinding.ItemLiveTaskBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void C(boolean p1, int p2, int p3, android.widget.TextView p4, android.widget.TextView p5, com.yunke.home.view.DownloadProgress p6)
    {
        x.c.e(p5);
        if (p2 == 0) {
            x.c.r(p5);
            x.c.e(p4);
            x.c.e(p6);
            return;
        } else {
            if (p2 == 1) {
                x.c.e(p4);
                x.c.e(p6);
                return;
            } else {
                if (p2 == 2) {
                    x.c.e(p4);
                    x.c.e(p6);
                    return;
                } else {
                    if (p2 == 3) {
                        x.c.e(p4);
                        x.c.e(p6);
                        return;
                    } else {
                        if (p2 == 4) {
                            x.c.e(p4);
                            x.c.e(p6);
                            return;
                        } else {
                            x.c.e(p4);
                            x.c.e(p6);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void D(int p1, android.widget.ImageView p2)
    {
        int v0_0;
        if (p1 == 0) {
            v0_0 = com.yunke.home.R$drawable.icon_live_task_no_start;
        } else {
            if (p1 == 1) {
                v0_0 = com.yunke.home.R$drawable.icon_live_task_ing;
            } else {
                if (p1 == 2) {
                    v0_0 = com.yunke.home.R$drawable.icon_live_task_end;
                } else {
                    if (p1 == 3) {
                        v0_0 = com.yunke.home.R$drawable.icon_live_task_fail;
                    } else {
                        if (p1 == 4) {
                            v0_0 = com.yunke.home.R$drawable.icon_live_task_other;
                        } else {
                            v0_0 = com.yunke.home.R$drawable.icon_live_task_no_start;
                        }
                    }
                }
            }
        }
        p2.setImageResource(v0_0);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.response.LiveTask) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p10, com.yunke.home.model.response.LiveTask p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvName.setText(p11.getName());
        ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvTime.setText(p11.getStart());
        com.yunke.home.ui.task.b v0_9 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvLiveTypeName;
        String v1_2 = this.A(p11.getPlatform());
        com.yunke.home.ui.task.LiveTaskAdapter v2_1 = this.z(p11.getType());
        boolean v3_1 = new StringBuilder();
        v3_1.append(v1_2);
        v3_1.append(v2_1);
        v0_9.setText(v3_1.toString());
        com.yunke.home.ui.task.b v0_10 = p11.getStatus();
        String v1_6 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).ivType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "ivType");
        this.D(v0_10, v1_6);
        com.yunke.home.ui.task.b v0_13 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvLiveTime;
        String v1_8 = w.d.d(com.yunke.home.R$string.live_time);
        com.yunke.home.ui.task.LiveTaskAdapter v2_5 = a3.k.b(((long) p11.getDuration()));
        boolean v3_3 = new StringBuilder();
        v3_3.append(v1_8);
        v3_3.append("：");
        v3_3.append(v2_5);
        v0_13.setText(v3_3.toString());
        boolean v3_4 = p11.getCreateByUser();
        int v4 = p11.getStatus();
        int v5 = p11.getDownloadProgress();
        android.widget.TextView v6 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvStartTask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "tvStartTask");
        android.widget.TextView v7 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvRemoteTask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "tvRemoteTask");
        com.yunke.home.view.DownloadProgress v8 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).downlaodProgress;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "downlaodProgress");
        this.C(v3_4, v4, v5, v6, v7, v8);
        ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).getRoot().setOnClickListener(new com.yunke.home.ui.task.a(this, p10));
        ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvRemoteTask.setOnClickListener(new com.yunke.home.ui.task.b(this, p10));
        android.widget.TextView v9_6 = ((com.yunke.home.databinding.ItemLiveTaskBinding) p10.a()).tvLiveTimeNameFlag;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "tvLiveTimeNameFlag");
        x.c.s(v9_6, p11.getCreateByUser());
        return;
    }

    public final String z(int p1)
    {
        if (p1 == 1) {
            return w.d.d(com.yunke.home.R$string.home_lb);
        } else {
            if (p1 == 2) {
                return w.d.d(com.yunke.home.R$string.home_sj);
            } else {
                if (p1 == 3) {
                    return w.d.d(com.yunke.home.R$string.home_rh);
                } else {
                    if (p1 == 4) {
                        return w.d.d(com.yunke.home.R$string.home_green);
                    } else {
                        return "";
                    }
                }
            }
        }
    }
}
