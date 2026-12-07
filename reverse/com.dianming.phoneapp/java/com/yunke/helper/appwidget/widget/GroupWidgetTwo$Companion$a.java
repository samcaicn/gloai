package com.yunke.helper.appwidget.widget;
final class GroupWidgetTwo$Companion$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.appwidget.widget.GroupWidgetTwo$Companion$a a;

    static GroupWidgetTwo$Companion$a()
    {
        com.yunke.helper.appwidget.widget.GroupWidgetTwo$Companion$a.a = new com.yunke.helper.appwidget.widget.GroupWidgetTwo$Companion$a();
        return;
    }

    GroupWidgetTwo$Companion$a()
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
