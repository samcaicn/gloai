package com.yunke.auxiliary.util;
public class DialogHelper {

    public DialogHelper()
    {
        return;
    }

    static synthetic void lambda$showExitPointsDialog$0(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    static synthetic void lambda$showExitPointsDialog$1(android.widget.TextView p0, android.widget.TextView p1, android.widget.ImageView p2, android.view.View p3, com.yunke.auxiliary.util.DialogHelper$OnOptionSelectedListener p4, com.google.android.material.bottomsheet.BottomSheetDialog p5, android.view.View p6)
    {
        com.yunke.auxiliary.util.DialogHelper.updateOptionUI(p0, p1, p2, p3, 1);
        if (p4 != null) {
            p4.onSelected(1);
        }
        p5.dismiss();
        return;
    }

    static synthetic void lambda$showExitPointsDialog$2(android.widget.TextView p0, android.widget.TextView p1, android.widget.ImageView p2, android.view.View p3, com.yunke.auxiliary.util.DialogHelper$OnOptionSelectedListener p4, com.google.android.material.bottomsheet.BottomSheetDialog p5, android.view.View p6)
    {
        com.yunke.auxiliary.util.DialogHelper.updateOptionUI(p0, p1, p2, p3, 0);
        if (p4 != null) {
            p4.onSelected(0);
        }
        p5.dismiss();
        return;
    }

    static synthetic void lambda$showReplyRefineDialog$3(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    static synthetic void lambda$showReplyRefineDialog$4(android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.ImageView p10, android.view.View p11, android.view.View p12, com.yunke.auxiliary.util.DialogHelper$OnReplyRefineSelectedListener p13, com.google.android.material.bottomsheet.BottomSheetDialog p14, android.view.View p15)
    {
        com.yunke.auxiliary.util.DialogHelper.updateReplyRefineUI(p7, p8, p9, p10, p11, p12, 0);
        if (p13 != null) {
            p13.onSelected(0);
        }
        p14.dismiss();
        return;
    }

    static synthetic void lambda$showReplyRefineDialog$5(android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.ImageView p10, android.view.View p11, android.view.View p12, com.yunke.auxiliary.util.DialogHelper$OnReplyRefineSelectedListener p13, com.google.android.material.bottomsheet.BottomSheetDialog p14, android.view.View p15)
    {
        com.yunke.auxiliary.util.DialogHelper.updateReplyRefineUI(p7, p8, p9, p10, p11, p12, 1);
        if (p13 != null) {
            p13.onSelected(1);
        }
        p14.dismiss();
        return;
    }

    static synthetic void lambda$showReplyRefineDialog$6(android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.ImageView p10, android.view.View p11, android.view.View p12, com.yunke.auxiliary.util.DialogHelper$OnReplyRefineSelectedListener p13, com.google.android.material.bottomsheet.BottomSheetDialog p14, android.view.View p15)
    {
        com.yunke.auxiliary.util.DialogHelper.updateReplyRefineUI(p7, p8, p9, p10, p11, p12, 2);
        if (p13 != null) {
            p13.onSelected(2);
        }
        p14.dismiss();
        return;
    }

    public static void showExitPointsDialog(android.content.Context p9, boolean p10, com.yunke.auxiliary.util.DialogHelper$OnOptionSelectedListener p11)
    {
        com.google.android.material.bottomsheet.BottomSheetDialog v6_1 = new com.google.android.material.bottomsheet.BottomSheetDialog(p9);
        android.view.Window v9_3 = android.view.View.inflate(p9, com.yunke.auxiliary.R$layout.dialog_exit_points, 0);
        v6_1.setContentView(v9_3);
        if (v6_1.getWindow() != null) {
            v6_1.getWindow().findViewById(com.google.android.material.R$id.design_bottom_sheet).setBackgroundResource(17170445);
        }
        com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda2 v0_5 = ((android.widget.ImageView) v9_3.findViewById(com.yunke.auxiliary.R$id.ibDialogClose));
        android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) v9_3.findViewById(com.yunke.auxiliary.R$id.layoutOptionConsume));
        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) v9_3.findViewById(com.yunke.auxiliary.R$id.layoutOptionNoConsume));
        android.widget.TextView v1_9 = ((android.widget.TextView) v9_3.findViewById(com.yunke.auxiliary.R$id.tvOptionConsume));
        android.widget.TextView v2_2 = ((android.widget.TextView) v9_3.findViewById(com.yunke.auxiliary.R$id.tvOptionNoConsume));
        android.widget.ImageView v3_2 = ((android.widget.ImageView) v9_3.findViewById(com.yunke.auxiliary.R$id.ivOptionConsumeCheck));
        android.view.View v4_1 = v9_3.findViewById(com.yunke.auxiliary.R$id.ivOptionNoConsumeCheck);
        com.yunke.auxiliary.util.DialogHelper.updateOptionUI(v1_9, v2_2, v3_2, v4_1, p10);
        v0_5.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda0(v6_1));
        v7_1.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda1(v1_9, v2_2, v3_2, v4_1, p11, v6_1));
        v8_1.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda2(v1_9, v2_2, v3_2, v4_1, p11, v6_1));
        v6_1.show();
        if (v6_1.getWindow() != null) {
            v6_1.getWindow().setLayout(-1, -2);
        }
        return;
    }

    public static void showReplyRefineDialog(android.content.Context p19, int p20, com.yunke.auxiliary.util.DialogHelper$OnReplyRefineSelectedListener p21)
    {
        com.google.android.material.bottomsheet.BottomSheetDialog v8_1 = new com.google.android.material.bottomsheet.BottomSheetDialog(p19);
        android.view.Window v0_1 = android.view.View.inflate(p19, com.yunke.auxiliary.R$layout.dialog_reply_refine, 0);
        v8_1.setContentView(v0_1);
        if (v8_1.getWindow() != null) {
            v8_1.getWindow().findViewById(com.google.android.material.R$id.design_bottom_sheet).setBackgroundResource(17170445);
        }
        int v1_4 = ((android.widget.ImageView) v0_1.findViewById(com.yunke.auxiliary.R$id.ibDialogClose));
        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) v0_1.findViewById(com.yunke.auxiliary.R$id.layoutOptionSimple));
        android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) v0_1.findViewById(com.yunke.auxiliary.R$id.layoutOptionStandard));
        android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) v0_1.findViewById(com.yunke.auxiliary.R$id.layoutOptionRich));
        android.widget.TextView v12_1 = ((android.widget.TextView) v0_1.findViewById(com.yunke.auxiliary.R$id.tvOptionSimple));
        int v2_13 = ((android.widget.TextView) v0_1.findViewById(com.yunke.auxiliary.R$id.tvOptionStandard));
        android.widget.TextView v3_2 = ((android.widget.TextView) v0_1.findViewById(com.yunke.auxiliary.R$id.tvOptionRich));
        android.widget.ImageView v4_2 = ((android.widget.ImageView) v0_1.findViewById(com.yunke.auxiliary.R$id.ivOptionSimpleCheck));
        android.view.View v5_1 = v0_1.findViewById(com.yunke.auxiliary.R$id.ivOptionStandardCheck);
        android.view.View v6_1 = v0_1.findViewById(com.yunke.auxiliary.R$id.ivOptionRichCheck);
        com.yunke.auxiliary.util.DialogHelper.updateReplyRefineUI(v12_1, v2_13, v3_2, v4_2, v5_1, v6_1, p20);
        v1_4.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda3(v8_1));
        int v1_6 = v12_1;
        v9_1.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda4(v1_6, v2_13, v3_2, v4_2, v5_1, v6_1, p21, v8_1));
        v10_1.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda5(v1_6, v2_13, v3_2, v4_2, v5_1, v6_1, p21, v8_1));
        v11_1.setOnClickListener(new com.yunke.auxiliary.util.DialogHelper$$ExternalSyntheticLambda6(v1_6, v2_13, v3_2, v4_2, v5_1, v6_1, p21, v8_1));
        v8_1.show();
        if (v8_1.getWindow() != null) {
            v8_1.getWindow().setLayout(-1, -2);
        }
        return;
    }

    private static void updateOptionUI(android.widget.TextView p4, android.widget.TextView p5, android.view.View p6, android.view.View p7, boolean p8)
    {
        if (!p8) {
            p4.setTextColor(-13421773);
            p5.setTextColor(-15304705);
            p6.setVisibility(4);
            p7.setVisibility(0);
            return;
        } else {
            p4.setTextColor(-15304705);
            p5.setTextColor(-13421773);
            p6.setVisibility(0);
            p7.setVisibility(4);
            return;
        }
    }

    private static void updateReplyRefineUI(android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.view.View p6, android.view.View p7, android.view.View p8, int p9)
    {
        int v2_0;
        int v0_0 = -15304705;
        if (p9 != 0) {
            v2_0 = -13421773;
        } else {
            v2_0 = -15304705;
        }
        int v2_1;
        p3.setTextColor(v2_0);
        if (p9 != 1) {
            v2_1 = -13421773;
        } else {
            v2_1 = -15304705;
        }
        p4.setTextColor(v2_1);
        if (p9 != 2) {
            v0_0 = -13421773;
        }
        int v1_1;
        p5.setTextColor(v0_0);
        int v5_1 = 0;
        if (p9 != 0) {
            v1_1 = 4;
        } else {
            v1_1 = 0;
        }
        int v3_1;
        p6.setVisibility(v1_1);
        if (p9 != 1) {
            v3_1 = 4;
        } else {
            v3_1 = 0;
        }
        p7.setVisibility(v3_1);
        if (p9 != 2) {
            v5_1 = 4;
        }
        p8.setVisibility(v5_1);
        return;
    }
}
