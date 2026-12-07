package com.yunke.helper.appwidget.glance.action;
public final class AiHostingToggleAction implements androidx.glance.appwidget.action.ActionCallback {
    public static final int $stable;

    static AiHostingToggleAction()
    {
        return;
    }

    public AiHostingToggleAction()
    {
        return;
    }

    public Object onAction(android.content.Context p1, androidx.glance.GlanceId p2, androidx.glance.action.ActionParameters p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.INSTANCE.submit(p1);
        return kotlin.Unit.INSTANCE;
    }
}
