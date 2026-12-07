package com.yunke.module_auxiliary.util;
public final class WindowManage {
    private static final String TAG = "WindowManage";
    private static java.util.List cachedFiledBeans;
    private static java.util.List cachedLabels;
    private static String cachedLeadsId;
    private static String cachedPhone;
    private static volatile com.yunke.module_auxiliary.window.DragFloatingWindow mDragAuxiliaryWindow;
    private static com.yunke.module_auxiliary.window.MessageWindow messageWindow;

    private WindowManage()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.module_auxiliary.util.WindowManage.lambda$showMessageWindow$0();
        return;
    }

    public static declared_synchronized void addChatData(com.yunke.module_auxiliary.bean.ChatBean p2)
    {
        try {
            if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
                com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.addChat(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }

    public static void dismissAll()
    {
        com.yunke.module_auxiliary.util.WindowManage.hideAuxiliaryWindow();
        String v0_0 = com.yunke.module_auxiliary.util.WindowManage.messageWindow;
        if (v0_0 != null) {
            v0_0.dismiss();
            com.yunke.module_auxiliary.util.WindowManage.messageWindow = 0;
        }
        com.yunke.module_auxiliary.util.WindowManage.cachedLabels = 0;
        com.yunke.module_auxiliary.util.WindowManage.cachedFiledBeans = 0;
        com.yunke.module_auxiliary.util.WindowManage.cachedPhone = 0;
        com.yunke.module_auxiliary.util.WindowManage.cachedLeadsId = 0;
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.util.WindowManage.TAG, "通话结束  dismissAll");
        return;
    }

    public static android.view.WindowManager$LayoutParams dragFloating(android.content.Context p8)
    {
        int v0_2 = com.yunke.module_auxiliary.util.DisplayUtil.dip2px(p8, 1135312896);
        android.view.WindowManager$LayoutParams v7 = new android.view.WindowManager$LayoutParams;
        v7(v0_2, -2, com.yunke.module_auxiliary.util.WindowManage.getWindowType(), 264, -3);
        v7.gravity = 51;
        int v1_3 = ((com.yunke.module_auxiliary.util.DisplayUtil.getWidth(p8) - v0_2) / 2);
        int v8_1 = com.yunke.module_auxiliary.util.DisplayUtil.dip2px(p8, 1110441984);
        v7.x = v1_3;
        v7.y = v8_1;
        return v7;
    }

    public static android.view.WindowManager$LayoutParams fullScreen()
    {
        android.view.WindowManager$LayoutParams v6 = new android.view.WindowManager$LayoutParams;
        v6(-1, -1, com.yunke.module_auxiliary.util.WindowManage.getWindowType(), 525576, 4);
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            com.baidu.location.c.h.C(v6);
            v6.systemUiVisibility = 512;
        }
        return v6;
    }

    public static java.util.List getChatList()
    {
        int v0_1;
        int v0_0 = com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getChatList();
        }
        return v0_1;
    }

    private static int getWindowType()
    {
        return 2038;
    }

    public static void hideAuxiliaryWindow()
    {
        try {
            if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
                com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.dismiss();
                com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow = 0;
            }
        } catch (int v0_1) {
            v0_1.printStackTrace();
        }
        return;
    }

    private static synthetic void lambda$showMessageWindow$0()
    {
        return;
    }

    public static void sendEnd()
    {
        if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
            com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.sendEnd();
        }
        return;
    }

    public static void setConnectTime(long p1)
    {
        if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
            com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setTime(p1);
        }
        return;
    }

    public static void setLabel(java.util.List p1)
    {
        com.yunke.module_auxiliary.util.WindowManage.cachedLabels = p1;
        if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
            com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setLabel(p1);
        }
        return;
    }

    public static void setLeadsId(String p3)
    {
        String v1_1 = new StringBuilder("setLeadsId  leadsId=");
        v1_1.append(p3);
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.util.WindowManage.TAG, v1_1.toString());
        com.yunke.module_auxiliary.util.WindowManage.cachedLeadsId = p3;
        if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
            com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setLeadsId(p3);
        }
        return;
    }

    public static void setNumber(String p1, java.util.List p2)
    {
        com.yunke.module_auxiliary.util.WindowManage.cachedPhone = p1;
        com.yunke.module_auxiliary.util.WindowManage.cachedFiledBeans = p2;
        if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
            com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setNumber(p1, p2);
        }
        return;
    }

    public static void showAuxiliaryWindow(android.content.Context p3)
    {
        java.util.List v1_2 = new StringBuilder("showAuxiliaryWindow 是否开启AI辅助isOpenAI=");
        v1_2.append(com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI());
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.util.WindowManage.TAG, v1_2.toString());
        try {
            if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
                if (com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow != null) {
                    if ((com.yunke.module_auxiliary.util.WindowManage.cachedPhone != null) && (com.yunke.module_auxiliary.util.WindowManage.cachedFiledBeans != null)) {
                        com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setNumber(com.yunke.module_auxiliary.util.WindowManage.cachedPhone, com.yunke.module_auxiliary.util.WindowManage.cachedFiledBeans);
                    }
                    if (com.yunke.module_auxiliary.util.WindowManage.cachedLabels != null) {
                        com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setLabel(com.yunke.module_auxiliary.util.WindowManage.cachedLabels);
                    }
                    if (com.yunke.module_auxiliary.util.WindowManage.cachedLeadsId != null) {
                        com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.setLeadsId(com.yunke.module_auxiliary.util.WindowManage.cachedLeadsId);
                    }
                    com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow.show();
                }
            } else {
                com.yunke.module_auxiliary.util.WindowManage.mDragAuxiliaryWindow = new com.yunke.module_auxiliary.window.DragFloatingWindow(p3);
            }
        } catch (com.yunke.module_auxiliary.window.DragFloatingWindow v3_9) {
            v3_9.printStackTrace();
        }
        return;
    }

    public static void showMessageWindow(android.content.Context p2, String p3)
    {
        com.yunke.module_auxiliary.util.WindowManage.showMessageWindow(p2, p3, new i.a(8), 0, 0);
        return;
    }

    public static void showMessageWindow(android.content.Context p1, String p2, Runnable p3)
    {
        com.yunke.module_auxiliary.util.WindowManage.showMessageWindow(p1, p2, p3, 0, 0);
        return;
    }

    public static void showMessageWindow(android.content.Context p2, String p3, Runnable p4, String p5, Runnable p6)
    {
        if (com.yunke.module_auxiliary.util.WindowManage.messageWindow == null) {
            com.yunke.module_auxiliary.util.WindowManage.messageWindow = new com.yunke.module_auxiliary.window.MessageWindow(p2, new com.yunke.module_auxiliary.util.WindowManage$1(p4, p6));
        }
        com.yunke.module_auxiliary.window.MessageWindow v2_4 = com.yunke.module_auxiliary.util.WindowManage.messageWindow;
        if (v2_4 != null) {
            v2_4.show();
            com.yunke.module_auxiliary.util.WindowManage.messageWindow.setContent(p3);
            if ((p5 != null) && (!p5.isEmpty())) {
                com.yunke.module_auxiliary.util.WindowManage.messageWindow.setResetText(p5);
            }
        }
        return;
    }

    public static android.view.WindowManager$LayoutParams translucent()
    {
        android.view.WindowManager$LayoutParams v6 = new android.view.WindowManager$LayoutParams;
        v6(-1, -1, com.yunke.module_auxiliary.util.WindowManage.getWindowType(), 8, -3);
        return v6;
    }
}
