package com.yunke.helper.appwidget.widget;
final class GroupWidget$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.appwidget.widget.GroupWidget$a a;

    static GroupWidget$a()
    {
        com.yunke.helper.appwidget.widget.GroupWidget$a.a = new com.yunke.helper.appwidget.widget.GroupWidget$a();
        return;
    }

    GroupWidget$a()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.module.AppConfigItem p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_2 = p3.getGroupId();
        String v3_3 = p3.getWidgets().hashCode();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_2);
        v1_1.append("-");
        v1_1.append(v3_3);
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.module.AppConfigItem) p1));
    }
}
