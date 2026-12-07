package com.yunke.auxiliary.util;
public final class WindowManage {
    private static final String TAG = "WindowManage";
    private static com.yunke.auxiliary.bean.CallStatusEnum callStatus = None;
    private static com.yunke.auxiliary.bean.CallTypeEnum callTypeEnum = None;
    private static boolean isShowChatWindow = False;
    private static boolean isShowFloating = False;
    private static boolean isShowPopUp = False;
    private static com.yunke.auxiliary.window.AuxiliaryNotSupportedWindow mAuxiliaryNotSupportedWindow;
    private static com.yunke.auxiliary.window.AuxiliaryWindow mAuxiliaryWindow;
    private static com.yunke.auxiliary.window.AICallFloatingWindow mFloatWing;
    private static com.yunke.auxiliary.window.MessageWindow messageWindow;

    static WindowManage()
    {
        com.yunke.auxiliary.util.WindowManage.callStatus = com.yunke.auxiliary.bean.CallStatusEnum.DISCONNECT;
        com.yunke.auxiliary.util.WindowManage.callTypeEnum = com.yunke.auxiliary.bean.CallTypeEnum.DIAL;
        return;
    }

    private WindowManage()
    {
        return;
    }

    public static declared_synchronized void addChatData(com.yunke.auxiliary.bean.ChatBean p2)
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v1 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v1 != null) {
            v1.addChat(p2);
        }
        return;
    }

    public static android.view.WindowManager$LayoutParams aiFloating(android.content.Context p6)
    {
        android.view.WindowManager$LayoutParams v0_1 = new android.view.WindowManager$LayoutParams(-2, -2, com.yunke.auxiliary.util.WindowManage.getWindowType(), 8, -3);
        v0_1.gravity = 51;
        int v1_0 = com.yunke.auxiliary.util.DisplayUtil.getWidth(p6);
        int v2_1 = (com.yunke.auxiliary.util.DisplayUtil.getHeight(p6) / 3);
        v0_1.x = (v1_0 - com.yunke.auxiliary.util.DisplayUtil.dip2px(p6, 1120403456));
        v0_1.y = v2_1;
        return v0_1;
    }

    public static void dismissAll()
    {
        com.yunke.auxiliary.util.WindowManage.hideAuxiliaryWindow();
        com.yunke.auxiliary.util.WindowManage.hideFloat();
        String v0_0 = com.yunke.auxiliary.util.WindowManage.messageWindow;
        if (v0_0 != null) {
            v0_0.dismiss();
            com.yunke.auxiliary.util.WindowManage.messageWindow = 0;
        }
        com.yunke.auxiliary.util.WindowManage.isShowFloating = 0;
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.util.WindowManage.TAG, new StringBuilder("通话结束  是否显示 悬浮球 isShowFloating=").append(com.yunke.auxiliary.util.WindowManage.isShowFloating).toString());
        com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow = 0;
        com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow = 0;
        return;
    }

    public static android.view.WindowManager$LayoutParams fullScreen()
    {
        android.view.WindowManager$LayoutParams v0_1 = new android.view.WindowManager$LayoutParams(-1, -1, com.yunke.auxiliary.util.WindowManage.getWindowType(), 525576, 4);
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            v0_1.layoutInDisplayCutoutMode = 3;
            v0_1.systemUiVisibility = 512;
        }
        return v0_1;
    }

    public static java.util.List getChatList()
    {
        int v0_0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getChatList();
        }
    }

    private static int getWindowType()
    {
        return 2038;
    }

    public static void hideAuxiliaryWindow()
    {
        try {
            int v0_0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        } catch (int v0_2) {
            v0_2.printStackTrace();
            return;
        }
        if (v0_0 != 0) {
            v0_0.dismiss();
        }
        int v0_1 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow;
        if (v0_1 != 0) {
            v0_1.dismiss();
        }
        com.yunke.auxiliary.util.WindowManage.isShowChatWindow = 0;
        return;
    }

    public static void hideFloat()
    {
        int v0_0 = com.yunke.auxiliary.util.WindowManage.mFloatWing;
        if (v0_0 != 0) {
            v0_0.dismiss();
            com.yunke.auxiliary.util.WindowManage.mFloatWing = 0;
        }
        return;
    }

    public static void hideInsufficientBalanceHint()
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.hideInsufficientBalanceHint();
        }
        return;
    }

    static synthetic void lambda$showMessageWindow$0()
    {
        return;
    }

    public static void sendEnd()
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.sendEnd();
        }
        return;
    }

    public static void setCallStatus(com.yunke.auxiliary.bean.CallStatusEnum p0)
    {
        com.yunke.auxiliary.util.WindowManage.callStatus = p0;
        return;
    }

    public static void setCallType(com.yunke.auxiliary.bean.CallTypeEnum p0)
    {
        com.yunke.auxiliary.util.WindowManage.callTypeEnum = p0;
        return;
    }

    public static void setConnectTime(long p1)
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.setTime(p1);
        }
        return;
    }

    public static void setNumber(String p2)
    {
        com.yunke.auxiliary.util.WindowManage.setNumber(p2, 0);
        return;
    }

    public static void setNumber(String p1, com.yunke.auxiliary.http.bean.CustomerBean p2)
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.setNumber(p1, p2);
        }
        return;
    }

    public static void showAuxiliaryWindow(android.content.Context p3)
    {
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.util.WindowManage.TAG, new StringBuilder("showAuxiliaryWindow 是否开启AI辅助isOpenAI=").append(com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive()).append("  callTypeEnum=").append(com.yunke.auxiliary.util.WindowManage.callTypeEnum).append("  isShowPopUp=").append(com.yunke.auxiliary.util.WindowManage.isShowPopUp).toString());
        try {
            com.yunke.auxiliary.util.WindowManage.hideFloat();
            com.yunke.auxiliary.util.WindowManage.isShowChatWindow = 1;
        } catch (com.yunke.auxiliary.util.YunkeUtil v3_4) {
            v3_4.printStackTrace();
            return;
        }
        if (!com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport()) {
            android.content.Context v0_3 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
            if (v0_3 != null) {
                v0_3.dismiss();
            }
            if (com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow == null) {
                com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow = new com.yunke.auxiliary.window.AuxiliaryNotSupportedWindow(p3);
            }
            com.yunke.auxiliary.util.YunkeUtil v3_1 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow;
            if (v3_1 == null) {
                return;
            } else {
                v3_1.show();
                return;
            }
        } else {
            android.content.Context v0_7 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryNotSupportedWindow;
            if (v0_7 != null) {
                v0_7.dismiss();
            }
            if (com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow == null) {
                com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow = new com.yunke.auxiliary.window.AuxiliaryWindow(p3);
            }
            com.yunke.auxiliary.util.YunkeUtil v3_2 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
            if (v3_2 != null) {
                v3_2.show();
            }
            com.yunke.auxiliary.util.YunkeUtil.INSTANCE.setPopWindowShow(com.yunke.auxiliary.AuxiliaryUtil.getContext(), 0);
            return;
        }
    }

    public static void showFloat(android.content.Context p3)
    {
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.util.WindowManage.TAG, new StringBuilder("showFloat 是否开启AI辅助isOpenAI=").append(com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive()).toString());
        com.yunke.auxiliary.util.WindowManage.hideAuxiliaryWindow();
        if (p3 != null) {
            if (com.yunke.auxiliary.util.WindowManage.mFloatWing == null) {
                com.yunke.auxiliary.util.WindowManage.mFloatWing = new com.yunke.auxiliary.window.AICallFloatingWindow(p3);
            }
            com.yunke.auxiliary.window.AICallFloatingWindow v3_1 = com.yunke.auxiliary.util.WindowManage.mFloatWing;
            if (v3_1 != null) {
                v3_1.show();
            }
        }
        return;
    }

    public static void showInsufficientBalanceHint()
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.showInsufficientBalanceHint();
        }
        return;
    }

    public static void showMessageWindow(android.content.Context p2, String p3)
    {
        com.yunke.auxiliary.util.WindowManage.showMessageWindow(p2, p3, new com.yunke.auxiliary.util.WindowManage$$ExternalSyntheticLambda0(), 0, 0);
        return;
    }

    public static void showMessageWindow(android.content.Context p1, String p2, Runnable p3)
    {
        com.yunke.auxiliary.util.WindowManage.showMessageWindow(p1, p2, p3, 0, 0);
        return;
    }

    public static void showMessageWindow(android.content.Context p2, String p3, Runnable p4, String p5, Runnable p6)
    {
        if (com.yunke.auxiliary.util.WindowManage.messageWindow == null) {
            com.yunke.auxiliary.util.WindowManage.messageWindow = new com.yunke.auxiliary.window.MessageWindow(p2, new com.yunke.auxiliary.util.WindowManage$1(p4, p6));
        }
        com.yunke.auxiliary.window.MessageWindow v2_4 = com.yunke.auxiliary.util.WindowManage.messageWindow;
        if (v2_4 != null) {
            v2_4.show();
            com.yunke.auxiliary.util.WindowManage.messageWindow.setContent(p3);
            if ((p5 != null) && (!p5.isEmpty())) {
                com.yunke.auxiliary.util.WindowManage.messageWindow.setResetText(p5);
            }
        }
        return;
    }

    public static android.view.WindowManager$LayoutParams translucent()
    {
        return new android.view.WindowManager$LayoutParams(-1, -1, com.yunke.auxiliary.util.WindowManage.getWindowType(), 8, -3);
    }

    public static void updateChatKeywords(String p1, java.util.List p2)
    {
        com.yunke.auxiliary.window.AuxiliaryWindow v0 = com.yunke.auxiliary.util.WindowManage.mAuxiliaryWindow;
        if (v0 != null) {
            v0.updateChatKeywords(p1, p2);
        }
        return;
    }
}
