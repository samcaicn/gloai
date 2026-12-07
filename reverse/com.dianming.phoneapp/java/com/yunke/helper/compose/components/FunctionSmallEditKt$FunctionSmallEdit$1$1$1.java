package com.yunke.helper.compose.components;
final class FunctionSmallEditKt$FunctionSmallEdit$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic String b;
    final synthetic kotlin.jvm.functions.Function1 c;

    FunctionSmallEditKt$FunctionSmallEdit$1$1$1(String p1, String p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public final androidx.appcompat.widget.AppCompatEditText a(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        androidx.appcompat.widget.AppCompatEditText v0_2 = new androidx.appcompat.widget.AppCompatEditText(p8);
        com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$1$2 v8_1 = this.a;
        String v1 = this.b;
        kotlin.jvm.functions.Function1 v2 = this.c;
        v0_2.setBackground(0);
        v0_2.setGravity(8388659);
        v0_2.setVerticalScrollBarEnabled(1);
        v0_2.setOverScrollMode(1);
        v0_2.setMovementMethod(new android.text.method.ScrollingMovementMethod());
        v0_2.setInputType(131073);
        int v3_4 = 0;
        v0_2.setSingleLine(0);
        v0_2.setMaxLines(2147483647);
        v0_2.setHorizontallyScrolling(0);
        int v4_1 = com.yunke.helper.compose.theme.AppColors.a;
        v0_2.setTextColor(androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(v4_1.O3()));
        v0_2.setHintTextColor(androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(v4_1.J3()));
        v0_2.setTextSize(2, androidx.compose.ui.unit.TextUnit.getValue-impl(com.yunke.helper.compose.theme.AppDimensions.a.yg()));
        v0_2.setPadding(24, 20, 24, 20);
        v0_2.setHint(v8_1);
        v0_2.setText(v1);
        com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$1$2 v8_2 = v0_2.getText();
        if (v8_2 != null) {
            v3_4 = v8_2.length();
        }
        v0_2.setSelection(v3_4);
        v0_2.setOnTouchListener(com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a.a);
        v0_2.addTextChangedListener(new com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$1$2(v1, v2));
        return v0_2;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.content.Context) p1));
    }
}
