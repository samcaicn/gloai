package com.yunke.helper.assistreply;
final synthetic class ComposableSingletons$AssistReminderPanelKt$a$a extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a$a a;

    static ComposableSingletons$AssistReminderPanelKt$a$a()
    {
        com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a$a.a = new com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a$a();
        return;
    }

    ComposableSingletons$AssistReminderPanelKt$a$a()
    {
        super(1);
        return;
    }

    public final void a(boolean p1)
    {
        com.yunke.helper.assistreply.AssistReminderPanelKt.access$onReminderConfirmed(p1);
        return;
    }

    public final String getName()
    {
        return "onReminderConfirmed";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinPackage(com.yunke.helper.assistreply.AssistReminderPanelKt, "ui_yxz_dRelease");
    }

    public final String getSignature()
    {
        return "onReminderConfirmed(Z)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
