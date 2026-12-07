package com.yunke.helper.script.addwidget;
public final class AddWidgetScript {
    public static final com.yunke.helper.script.addwidget.AddWidgetScript a;
    public static final int b;

    static AddWidgetScript()
    {
        com.yunke.helper.script.addwidget.AddWidgetScript.a = new com.yunke.helper.script.addwidget.AddWidgetScript();
        return;
    }

    private AddWidgetScript()
    {
        return;
    }

    public final int a()
    {
        String v1_0 = 0;
        String v2_0 = 0;
        try {
            while ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                if (!com.yunke.util.TaskAutoManager.a.k()) {
                    v1_0++;
                    com.yunke.rpa.api.By v4_4 = com.yunke.rpa.api.By.a;
                    v4_4.P0(1500);
                    String v8_4 = v4_4.R0("添加").w0(1).w0(1).P(1000);
                    if (v8_4 == null) {
                        String v8_6 = new StringBuilder();
                        v8_6.append("task----");
                        v8_6.append(v1_0);
                        com.yunke.util.j.a("widget-----", v8_6.toString());
                        if (v2_0 == null) {
                            v4_4.P0(1500);
                            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                                com.yunke.util.j.a("widget-----", "task----有权限");
                                v2_0 = 1;
                            } else {
                                com.yunke.util.j.a("widget-----", "init--没权限");
                                return -1;
                            }
                        }
                        if (v1_0 >= 2) {
                            break;
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.s0(v8_4, 0, 0, 2, 0);
                        String v2_6 = new StringBuilder();
                        v2_6.append("添加----");
                        v2_6.append(v1_0);
                        com.yunke.util.j.a("widget-----", v2_6.toString());
                        com.yunke.common.utils.b0.s("KEY_WIDGET_DIALOG_QX_ALL", "no");
                        v4_4.P0(1000);
                        return 0;
                    }
                } else {
                    break;
                }
            }
        } catch (Exception) {
            return -1;
        }
        return 1;
    }
}
