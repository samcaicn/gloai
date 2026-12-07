package com.yunke.aioutbound.view.clue;
public final class ClueChannelDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public final java.util.List a;
    public dw0 b;

    public ClueChannelDialog(android.content.Context p2, java.util.List p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new vg0(this));
        return;
    }

    public final void initData()
    {
        String v0_10 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
        if (v0_10 != null) {
            String v0_13 = v0_10.contentLayout;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new u2(8));
            }
        }
        String v0_5 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
        if (v0_5 != null) {
            String v0_9 = v0_5.getRoot();
            if (v0_9 != null) {
                v0_9.setOnClickListener(new i(this, 15));
            }
        }
        android.widget.TextView v6_4;
        String v0_12 = ((Iterable) this.a);
        com.yunke.module_api.bean.SkbClueChannelBean v2_7 = (v0_12 instanceof java.util.Collection);
        if ((v2_7 == null) || (!((java.util.Collection) v0_12).isEmpty())) {
            android.widget.TextView v6_3 = v0_12.iterator();
            while (v6_3.hasNext()) {
                if (((com.yunke.module_api.bean.SkbClueChannelBean) v6_3.next()).getClueType() == 3) {
                    v6_4 = 1;
                }
            }
            v6_4 = 0;
        }
        if ((v2_7 == null) || (!((java.util.Collection) v0_12).isEmpty())) {
            com.yunke.module_api.bean.SkbClueChannelBean v2_11 = v0_12.iterator();
            while (v2_11.hasNext()) {
                if (((com.yunke.module_api.bean.SkbClueChannelBean) v2_11.next()).getClueType() == 4) {
                    com.yunke.module_api.bean.SkbClueChannelBean v2_12 = 1;
                }
            }
            v2_12 = 0;
        }
        android.widget.TextView v8_0 = 0;
        if (v6_4 == null) {
            int v4_6 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v4_6 != 0) {
                int v4_7 = v4_6.tvJingClue;
                if (v4_7 != 0) {
                    v4_7.setVisibility(8);
                }
            }
        } else {
            android.widget.TextView v6_6 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v6_6 != null) {
                android.widget.TextView v6_7 = v6_6.tvJingClue;
                if (v6_7 != null) {
                    v6_7.setVisibility(0);
                }
            }
            android.widget.TextView v6_9 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v6_9 != null) {
                android.widget.TextView v6_10 = v6_9.tvJingClue;
                if (v6_10 != null) {
                    java.util.Iterator v9 = v0_12.iterator();
                    while (v9.hasNext()) {
                        com.yunke.module_api.bean.SkbClueChannelBean v10_2 = v9.next();
                        if (((com.yunke.module_api.bean.SkbClueChannelBean) v10_2).getClueType() == 3) {
                        }
                        int v4_0;
                        com.yunke.module_api.bean.SkbClueChannelBean v10_0 = ((com.yunke.module_api.bean.SkbClueChannelBean) v10_2);
                        if (v10_0 == null) {
                            v4_0 = "外呼线索池-精线索";
                        } else {
                            v4_0 = v10_0.getName();
                            if (v4_0 == 0) {
                            }
                        }
                        v6_10.setText(v4_0);
                    }
                    v10_2 = 0;
                }
            }
        }
        if (v2_12 == null) {
            String v0_3 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v0_3 != null) {
                String v0_4 = v0_3.tvSkbClue;
                if (v0_4 != null) {
                    v0_4.setVisibility(8);
                }
            }
        } else {
            ug0 v1_1 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v1_1 != null) {
                ug0 v1_2 = v1_1.tvSkbClue;
                if (v1_2 != null) {
                    v1_2.setVisibility(0);
                }
            }
            ug0 v1_4 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
            if (v1_4 != null) {
                ug0 v1_5 = v1_4.tvSkbClue;
                if (v1_5 != null) {
                    String v0_6 = v0_12.iterator();
                    while (v0_6.hasNext()) {
                        com.yunke.module_api.bean.SkbClueChannelBean v2_1 = v0_6.next();
                        if (((com.yunke.module_api.bean.SkbClueChannelBean) v2_1).getClueType() == 4) {
                        }
                        String v0_7;
                        com.yunke.module_api.bean.SkbClueChannelBean v2_2 = ((com.yunke.module_api.bean.SkbClueChannelBean) v2_1);
                        if (v2_2 == null) {
                            v0_7 = "外呼线索池-搜客宝";
                        } else {
                            v0_7 = v2_2.getName();
                            if (v0_7 == null) {
                            }
                        }
                        v1_5.setText(v0_7);
                    }
                    v2_1 = 0;
                }
            }
        }
        ug0 v1_8;
        String v0_8 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        ug0 v1_7 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.tvJingClue;
        }
        v0_8.setOnClickListener(v1_8, new ug0(this, 0));
        ug0 v1_10 = ((com.yunke.aioutbound.databinding.DialogClueChannelBinding) this.getMViewBinding());
        if (v1_10 != null) {
            v8_0 = v1_10.tvSkbClue;
        }
        v0_8.setOnClickListener(v8_0, new ug0(this, 1));
        return;
    }
}
