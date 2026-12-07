package com.yunke.helper;
public class HandleAccessibilityEventService extends android.app.IntentService {
    private static final String a = "extra_event";

    public HandleAccessibilityEventService()
    {
        super("HandleAccessibilityEventService");
        return;
    }

    public static void a(android.content.Context p2, android.view.accessibility.AccessibilityEvent p3)
    {
        if (64 != p3.getEventType()) {
            android.content.Intent v0_4 = new android.content.Intent(p2, com.yunke.helper.HandleAccessibilityEventService);
            v0_4.putExtra("extra_event", p3);
            p2.startService(v0_4);
            return;
        } else {
            com.yunke.helper.action.H.getInstance().excuteServiceMethods(com.yunke.helper.task.TaskId.get().mCurrentId, p3);
            return;
        }
    }

    protected void onHandleIntent(android.content.Intent p3)
    {
        if (p3 != null) {
            android.view.accessibility.AccessibilityEvent v3_2 = ((android.view.accessibility.AccessibilityEvent) p3.getParcelableExtra("extra_event"));
            if (v3_2 != null) {
                com.yunke.helper.action.H.getInstance().excuteServiceMethods(com.yunke.helper.task.TaskId.get().mCurrentId, v3_2);
            }
        }
        return;
    }
}
