package com.yunke.aioutbound.dialog;
public final class ModelTemplateSelectDialog extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int n;
    public final com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter a;
    public final kotlinx.coroutines.CoroutineScope b;
    public kotlinx.coroutines.Job c;
    public String d;
    public int e;
    public long f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public tn2 k;
    public ik4 l;
    public java.util.List m;

    public ModelTemplateSelectDialog(android.content.Context p3)
    {
        p3.getClass();
        super(p3, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = new com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter(new qh(super, 17));
        super.b = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        super.e = 1;
        super.g = -1;
        super.h = 1;
        super.i = 1;
        return;
    }

    public static final void c(com.yunke.aioutbound.dialog.ModelTemplateSelectDialog p10, boolean p11)
    {
        if (!p10.j) {
            if ((p11 != null) || (p10.i)) {
                int v1_0;
                p10.j = 1;
                if (p11 == null) {
                    v1_0 = (p10.h + 1);
                } else {
                    v1_0 = 1;
                }
                kotlinx.coroutines.Job v2 = p10.c;
                if (v2 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2, 0, 1, 0);
                }
                p10.c = kotlinx.coroutines.BuildersKt.launch$default(p10.b, 0, 0, new com.yunke.aioutbound.dialog.b(p10, v1_0, p11, 0), 3, 0);
                return;
            } else {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v10_2 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) p10.getMViewBinding());
                if (v10_2 != null) {
                    com.scwang.smart.refresh.layout.SmartRefreshLayout v10_3 = v10_2.refreshLayout;
                    if (v10_3 != null) {
                        v10_3.finishLoadMoreWithNoMoreData();
                    }
                }
            }
        }
        return;
    }

    public final void d(int p12, java.util.List p13, boolean p14)
    {
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter v0_2 = new java.util.ArrayList();
        boolean v13_7 = ((Iterable) p13).iterator();
        while (v13_7.hasNext()) {
            int v1_3 = v13_7.next();
            int v2_3 = ((com.yunke.module_api.bean.TagTemplateBean) v1_3).getName();
            if ((v2_3 != 0) && (v2_3.length() != 0)) {
                v0_2.add(v1_3);
            }
        }
        boolean v13_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_2));
        int v1_1 = v0_2.size();
        int v2_0 = 0;
        int v3 = 0;
        while(true) {
            int v4 = 1;
            if (v3 >= v1_1) {
                break;
            }
            String v5_0 = v0_2.get(v3);
            v3++;
            String v5_1 = ((com.yunke.module_api.bean.TagTemplateBean) v5_0);
            java.util.List v6_0 = v5_1.getId();
            if ((v6_0 == null) || (v6_0.longValue() != this.f)) {
                v4 = 0;
            }
            java.util.List v6_2 = v5_1.getTags();
            if (v6_2 == null) {
                v6_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            v13_2.add(new uo2(v5_1.getId(), v5_1.getName(), v4, kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.sortedWith(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(((Iterable) v6_2)), new q81(26)), new wr(18)), new q81(27)))));
        }
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter v0_1 = this.a;
        if (!p14) {
            v0_1.addData(v13_2);
            this.h = p12;
        } else {
            v0_1.setList(v13_2);
            this.h = 1;
        }
        java.util.Iterator v12_2 = v0_1.getList().iterator();
        while (v12_2.hasNext()) {
            if (!((uo2) v12_2.next()).c) {
                v2_0++;
            }
            this.g = v2_0;
            return;
        }
        v2_0 = -1;
        this.g = v2_0;
        return;
    }

    public final void e(boolean p1, boolean p2, boolean p3)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_2 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v0_2 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v0_3 = v0_2.refreshLayout;
            if (v0_3 != null) {
                if (p1 == 0) {
                    if (!p3) {
                        v0_3.finishLoadMore(p2);
                    } else {
                        v0_3.finishLoadMoreWithNoMoreData();
                        return;
                    }
                } else {
                    int v1_1;
                    v0_3.finishRefresh(p2);
                    if (!p3) {
                        v1_1 = 0;
                    } else {
                        v1_1 = 1;
                    }
                    v0_3.setNoMoreData(v1_1);
                    return;
                }
            }
        }
        return;
    }

    public final void f()
    {
        com.yunke.lib_common.animation.AnimationUtil v0_0 = this.l;
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        com.yunke.lib_common.animation.AnimationUtil v0_3 = this.c;
        androidx.constraintlayout.widget.ConstraintLayout v2 = 0;
        if (v0_3 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_3, 0, 1, 0);
        }
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.b, 0, 1, 0);
        com.yunke.lib_common.animation.AnimationUtil v0_2 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1_0 = this.getContext();
        v1_0.getClass();
        int v3_1 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v3_1 != 0) {
            v2 = v3_1.contentLayout;
        }
        v0_2.startAnimation(v1_0, v2, com.yunke.module_base.R$anim.view_out_from_down, new wo2(this));
        return;
    }

    public final void initData()
    {
        so2 v2_0;
        java.util.List v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        u2 v1_4 = this.getContext();
        v1_4.getClass();
        so2 v2_7 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v2_7 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_7.contentLayout;
        }
        v0_1.startAnimation(v1_4, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        java.util.List v0_2 = this.d;
        if (v0_2 != null) {
            u2 v1_1 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
            if (v1_1 != null) {
                u2 v1_2 = v1_1.tvTitle;
                if (v1_2 != null) {
                    v1_2.setText(v0_2);
                }
            }
        }
        java.util.List v0_4 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        u2 v1_3 = this.a;
        if (v0_4 != null) {
            java.util.List v0_5 = v0_4.recyclerView;
            if (v0_5 != null) {
                v0_5.setAdapter(v1_3);
            }
        }
        v1_3.setOnItemClickListener(this);
        java.util.List v0_7 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v0_7 != null) {
            java.util.List v0_8 = v0_7.refreshLayout;
            if (v0_8 != null) {
                v0_8.setOnRefreshLoadMoreListener(new xs3(this, 26));
            }
        }
        java.util.List v0_10 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v0_10 != null) {
            java.util.List v0_11 = v0_10.contentLayout;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new u2(19));
            }
        }
        java.util.List v0_13 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v0_13 != null) {
            java.util.List v0_14 = v0_13.getRoot();
            if (v0_14 != null) {
                v0_14.setOnClickListener(new so2(this, 0));
            }
        }
        java.util.List v0_16 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
        if (v0_16 != null) {
            java.util.List v0_17 = v0_16.btConfirm;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new so2(this, 1));
            }
        }
        java.util.List v0_18 = this.m;
        boolean v3_3 = ((java.util.Collection) v0_18);
        if ((v3_3) && (!v3_3.isEmpty())) {
            this.d(1, v0_18, 1);
            this.i = 0;
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_2 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
            if (v5_2 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v5_3 = v5_2.refreshLayout;
                if (v5_3 != null) {
                    v5_3.setNoMoreData(1);
                    return;
                }
            }
        } else {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v5_5 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) this.getMViewBinding());
            if (v5_5 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v5_6 = v5_5.refreshLayout;
                if (v5_6 != null) {
                    v5_6.autoRefresh();
                }
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p4, int p5, Object p6)
    {
        p4.getClass();
        ((uo2) p6).getClass();
        int v4_7 = this.g;
        if (v4_7 != p5) {
            com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter v0 = this.a;
            if ((v4_7 >= 0) && (v4_7 < v0.getItemCount())) {
                ((uo2) v0.getList().get(this.g)).c = 0;
                v0.notifyItemChanged(this.g);
            }
            long v1_2;
            ((uo2) p6).c = 1;
            int v4_6 = ((uo2) p6).a;
            if (v4_6 == 0) {
                v1_2 = 0;
            } else {
                v1_2 = v4_6.longValue();
            }
            this.f = v1_2;
            this.g = p5;
            v0.notifyItemChanged(p5);
            return;
        } else {
            return;
        }
    }
}
