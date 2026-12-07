package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$BadgeChip$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1 a;

    static HostingMsgReplySheetKt$BadgeChip$1$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1.a = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1();
        return;
    }

    HostingMsgReplySheetKt$BadgeChip$1$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "$this$Canvas");
        int v11_1 = com.yunke.helper.compose.theme.AppDimensions.a;
        long v3_4 = androidx.compose.ui.geometry.OffsetKt.Offset((androidx.compose.ui.geometry.Size.getWidth-impl(p20.getSize-NH-jbRc()) - p20.toPx-0680j_4(v11_1.R2())), (androidx.compose.ui.geometry.Size.getHeight-impl(p20.getSize-NH-jbRc()) - p20.toPx-0680j_4(v11_1.Q2())));
        float v2_4 = p20.toPx-0680j_4(v11_1.T2());
        long v1_5 = com.yunke.helper.compose.theme.AppColors.a;
        androidx.compose.ui.graphics.drawscope.DrawScope.drawCircle-V9BoPsw$default(p20, androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_5.S()), androidx.compose.ui.graphics.Color.box-impl(v1_5.R())})), (androidx.compose.ui.geometry.Offset.getX-impl(v3_4) - v2_4), (androidx.compose.ui.geometry.Offset.getX-impl(v3_4) + v2_4), 0, 8, 0), v2_4, v3_4, 0, 0, 0, 0, 120, 0);
        float v7_1 = p20.toPx-0680j_4(v11_1.S2());
        long v1_18 = androidx.compose.ui.geometry.Offset.plus-MK-Hz9U(v3_4, androidx.compose.ui.geometry.OffsetKt.Offset(p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1059376333)), p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1063046349))));
        long v5_8 = androidx.compose.ui.geometry.Offset.plus-MK-Hz9U(v3_4, androidx.compose.ui.geometry.OffsetKt.Offset(p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1064514355)), p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1069337805))));
        long v15_0 = androidx.compose.ui.geometry.Offset.plus-MK-Hz9U(v3_4, androidx.compose.ui.geometry.OffsetKt.Offset(p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1088002458)), p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(-1058956902))));
        androidx.compose.ui.graphics.Color$Companion v17_0 = androidx.compose.ui.graphics.Color.Companion;
        androidx.compose.ui.graphics.StrokeCap$Companion v18_0 = androidx.compose.ui.graphics.StrokeCap.Companion;
        androidx.compose.ui.graphics.drawscope.DrawScope.drawLine-NGM6Ib0$default(p20, v17_0.getWhite-0d7_KjU(), v1_18, v5_8, v7_1, v18_0.getRound-KaPHkGw(), 0, 0, 0, 0, 480, 0);
        androidx.compose.ui.graphics.drawscope.DrawScope.drawLine-NGM6Ib0$default(p20, v17_0.getWhite-0d7_KjU(), v5_8, v15_0, v7_1, v18_0.getRound-KaPHkGw(), 0, 0, 0, 0, 480, 0);
        return;
    }
}
