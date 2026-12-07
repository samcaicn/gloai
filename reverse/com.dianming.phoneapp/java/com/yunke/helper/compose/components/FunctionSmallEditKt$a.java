package com.yunke.helper.compose.components;
final class FunctionSmallEditKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic String b;

    FunctionSmallEditKt$a(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(androidx.appcompat.widget.AppCompatEditText p4)
    {
        String v0_9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "editText");
        String v0_6 = p4.getText();
        String v1 = 0;
        if (v0_6 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_6.toString();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_9, this.a)) {
            String v0_2 = p4.getSelectionStart();
            p4.setText(this.a);
            p4.setSelection(kotlin.ranges.RangesKt.coerceAtMost(this.a.length(), v0_2));
        }
        String v0_4 = p4.getHint();
        if (v0_4 != null) {
            v1 = v0_4.toString();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1, this.b)) {
            p4.setHint(this.b);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((androidx.appcompat.widget.AppCompatEditText) p1));
        return kotlin.Unit.INSTANCE;
    }
}
