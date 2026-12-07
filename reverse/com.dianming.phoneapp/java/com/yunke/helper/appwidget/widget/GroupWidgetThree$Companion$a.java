package com.yunke.helper.appwidget.widget;
final class GroupWidgetThree$Companion$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.appwidget.widget.GroupWidgetThree$Companion$a a;

    static GroupWidgetThree$Companion$a()
    {
        com.yunke.helper.appwidget.widget.GroupWidgetThree$Companion$a.a = new com.yunke.helper.appwidget.widget.GroupWidgetThree$Companion$a();
        return;
    }

    GroupWidgetThree$Companion$a()
    {
        super(1);
        return;
    }

    public final CharSequence a(byte p2)
    {
        String v2_4 = String.format("%02x", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(p2)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "format(this, *args)");
        return v2_4;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((Number) p1).byteValue());
    }
}
