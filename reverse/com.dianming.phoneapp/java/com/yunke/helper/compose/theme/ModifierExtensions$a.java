package com.yunke.helper.compose.theme;
final class ModifierExtensions$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic long a;
    final synthetic float b;
    final synthetic float c;
    final synthetic float d;
    final synthetic float e;
    final synthetic float f;

    ModifierExtensions$a(long p1, float p3, float p4, float p5, float p6, float p7)
    {
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$drawBehind");
        long v0_2 = androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(this.a, this.b, 0, 0, 0, 14, 0));
        android.graphics.Paint v9 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint().asFrameworkPaint();
        float v1_1 = this.d;
        android.graphics.Canvas v2_0 = this.e;
        float v3_0 = this.f;
        v9.setAntiAlias(1);
        v9.setColor(0);
        v9.setShadowLayer(p11.toPx-0680j_4(v1_1), p11.toPx-0680j_4(v2_0), p11.toPx-0680j_4(v3_0), v0_2);
        float v7_0 = p11.toPx-0680j_4(this.c);
        float v3_3 = p11.toPx-0680j_4(this.d);
        androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(p11.getDrawContext().getCanvas()).drawRoundRect(v3_3, v3_3, (androidx.compose.ui.geometry.Size.getWidth-impl(p11.getSize-NH-jbRc()) - v3_3), (androidx.compose.ui.geometry.Size.getHeight-impl(p11.getSize-NH-jbRc()) - v3_3), v7_0, v7_0, v9);
        return;
    }
}
