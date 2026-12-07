package com.yunke.helper.task.data;
public class ObtainWindowStateChangeEvent {

    public ObtainWindowStateChangeEvent()
    {
        return;
    }

    public static android.view.accessibility.AccessibilityEvent obtainEvent(String p4)
    {
        try {
            int v3_0 = new Class[0];
            android.view.accessibility.AccessibilityEvent v1_5 = android.view.accessibility.AccessibilityEvent.getDeclaredConstructor(v3_0);
            v1_5.setAccessible(1);
            Object[] v2_1 = new Object[0];
            android.view.accessibility.AccessibilityEvent v1_2 = ((android.view.accessibility.AccessibilityEvent) v1_5.newInstance(v2_1));
            v1_2.setEventType(32);
            v1_2.setClassName(p4);
            return v1_2;
        } catch (android.view.accessibility.AccessibilityEvent v1_3) {
            v1_3.getMessage();
            android.view.accessibility.AccessibilityEvent v1_4 = android.view.accessibility.AccessibilityEvent.obtain();
            v1_4.setEventType(32);
            v1_4.setClassName(p4);
            return v1_4;
        }
    }

    public static android.view.accessibility.AccessibilityEvent obtainLuancherEvent()
    {
        return com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.ui.LauncherUI");
    }
}
