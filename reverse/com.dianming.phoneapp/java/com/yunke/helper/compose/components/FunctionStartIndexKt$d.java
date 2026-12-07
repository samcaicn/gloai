package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic androidx.compose.runtime.MutableState b;

    FunctionStartIndexKt$d(kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.text.input.TextFieldValue) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.text.input.TextFieldValue p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "newValue");
        androidx.compose.runtime.MutableState v0_4 = p12.getText();
        int v1_2 = new StringBuilder();
        int v2 = v0_4.length();
        int v3 = 0;
        while (v3 < v2) {
            androidx.compose.ui.text.input.TextFieldValue v4_1 = v0_4.charAt(v3);
            if (Character.isDigit(v4_1)) {
                v1_2.append(v4_1);
            }
            v3++;
        }
        String v5_0 = v1_2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "filterTo(StringBuilder(), predicate).toString()");
        if (v5_0.length() <= 5) {
            com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$6(this.b, androidx.compose.ui.text.input.TextFieldValue.copy-3r_uNRQ$default(p12, v5_0, 0, 0, 6, 0));
            this.a.invoke(v5_0);
        }
        return;
    }
}
