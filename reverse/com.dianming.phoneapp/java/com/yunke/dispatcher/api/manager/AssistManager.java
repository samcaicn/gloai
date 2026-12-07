package com.yunke.dispatcher.api.manager;
public class AssistManager {
    private static final String TAG = "AssistManager";
    private static volatile com.yunke.dispatcher.api.manager.AssistManager mManager;
    private volatile com.yunke.dispatcher.api.assist.api.IAssistManager assistManager;

    private AssistManager()
    {
        return;
    }

    public static com.yunke.dispatcher.api.manager.AssistManager get()
    {
        if (com.yunke.dispatcher.api.manager.AssistManager.mManager == null) {
            if (com.yunke.dispatcher.api.manager.AssistManager.mManager == null) {
                com.yunke.dispatcher.api.manager.AssistManager.mManager = new com.yunke.dispatcher.api.manager.AssistManager();
            }
        }
        return com.yunke.dispatcher.api.manager.AssistManager.mManager;
    }

    private boolean init(android.content.Context p3, com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener p4)
    {
        if (p3) {
            com.yunke.dispatcher.api.manager.Scheduler.clearQueue();
            com.yunke.dispatcher.api.manager.Scheduler.getCallHandler().removeCallbacksAndMessages(0);
            com.yunke.dispatcher.api.manager.Scheduler.getEventHandler().removeCallbacksAndMessages(0);
            com.yunke.dispatcher.api.base.AppEnv.setAppContext(p3.getApplicationContext());
            if (!(p3 instanceof android.accessibilityservice.AccessibilityService)) {
                com.yunke.dispatcher.api.assist.impl.AssistCoreService.get().unregister(0);
                this.assistManager = com.yunke.dispatcher.api.assist.impl.AssistCallService.get();
                return this.assistManager.register(p3, p4);
            } else {
                com.yunke.dispatcher.api.assist.impl.AssistCallService.get().unregister(0);
                this.assistManager = com.yunke.dispatcher.api.assist.impl.AssistCoreService.get();
                return this.assistManager.register(((android.accessibilityservice.AccessibilityService) p3));
            }
        } else {
            return 0;
        }
    }

    public void disableAutoRetry()
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            v0.disableAutoRetry();
        }
        return;
    }

    public boolean dispatchGesture(int p3, int p4)
    {
        String v0_0 = this.getService();
        if (v0_0 != null) {
            try {
                return v0_0.dispatchGesture(p3, p4);
            } catch (String v3_3) {
                String v4_3 = new StringBuilder();
                v4_3.append("dispatchGesture e: ");
                v4_3.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v4_3.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean dispatchGesture(android.accessibilityservice.GestureDescription p3, android.accessibilityservice.AccessibilityService$GestureResultCallback p4, android.os.Handler p5)
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            try {
                return v0.dispatchGesture(p3, p4, p5);
            } catch (String v3_3) {
                String v4_3 = new StringBuilder();
                v4_3.append("dispatchGesture e: ");
                v4_3.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v4_3.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void enableAutoRetry(long p2)
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            v0.enableAutoRetry(p2);
        }
        return;
    }

    public java.util.Map getMatchAllDescListByCurRootView(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllDescListByCurRootView(this.getService(), p2, p3);
    }

    public java.util.Map getMatchAllDescListByEachInfo(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllDescListByEachInfo(this.getService(), p2, p3);
    }

    public java.util.Map getMatchAllTextListByCurRootView(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllTextListByCurRootView(this.getService(), p2, p3);
    }

    public java.util.Map getMatchAllTextListByEachInfo(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllTextListByEachInfo(this.getService(), p2, p3);
    }

    public java.util.List getMatchDescListByCurRootView(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchDescListByCurRootView(this.getService(), p2, p3);
    }

    public java.util.List getMatchDescListByEachInfo(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchDescListByEachInfo(this.getService(), p2, p3);
    }

    public java.util.List getMatchTextListByCurRootView(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchTextListByCurRootView(this.getService(), p2, p3);
    }

    public java.util.List getMatchTextListByEachInfo(java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchTextListByEachInfo(this.getService(), p2, p3);
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getRootInActiveWindow()
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0_0 = this.getService();
        if (v0_0 != null) {
            try {
                com.yunke.dispatcher.api.assist.api.IAssistManager v0_4 = v0_0.getRootInActiveWindow();
            } catch (com.yunke.dispatcher.api.assist.api.IAssistManager v0_2) {
                com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo v2_1 = new StringBuilder();
                v2_1.append("getRootInActiveWindow e: ");
                v2_1.append(v0_2);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v2_1.toString());
                return 0;
            }
            if (v0_4 != null) {
                com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo v2_4 = new com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo(v0_4);
                v2_4.setAssistManagerService(this.getService());
                return v2_4;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAssistManager getService()
    {
        if (this.assistManager == null) {
            return new com.yunke.dispatcher.api.assist.api.DefaultAssistManager();
        } else {
            return this.assistManager;
        }
    }

    public java.util.List getWindows()
    {
        java.util.Iterator v0_0 = this.getService();
        if (v0_0 != null) {
            java.util.Iterator v0_5 = v0_0.getWindows();
            if (v0_5 != null) {
                if (!v0_5.isEmpty()) {
                    java.util.ArrayList v1_0 = new java.util.ArrayList(v0_5.size());
                    java.util.Iterator v0_1 = v0_5.iterator();
                    while (v0_1.hasNext()) {
                        com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo v3_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo(((android.view.accessibility.AccessibilityWindowInfo) v0_1.next()));
                        v3_1.setAssistManagerService(this.getService());
                        v1_0.add(v3_1);
                    }
                    return v1_0;
                } else {
                }
            }
            return java.util.Collections.EMPTY_LIST;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p2)
    {
        String v0_0 = this.getService();
        if (v0_0 != null) {
            try {
                com.yunke.dispatcher.api.wx.bean.WxChatBox v2_8 = v0_0.getWxChatBoxNow(p2);
            } catch (com.yunke.dispatcher.api.wx.bean.WxChatBox v2_9) {
                String v3_2 = new StringBuilder();
                v3_2.append("getWxChatBoxNow e: ");
                v3_2.append(v2_9);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v3_2.toString());
                return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
            if (v2_8 != null) {
                return v2_8;
            } else {
                return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p2, String p4)
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            try {
                com.yunke.dispatcher.api.wx.bean.WxChatBox v2_8 = v0.getWxChatBoxNow(p2, p4);
            } catch (com.yunke.dispatcher.api.wx.bean.WxChatBox v2_9) {
                String v3_2 = new StringBuilder();
                v3_2.append("getWxChatBoxNow e: ");
                v3_2.append(v2_9);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v3_2.toString());
                return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
            if (v2_8 != null) {
                return v2_8;
            } else {
                return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public boolean isAccessibilityService()
    {
        try {
            String v1_2 = this.getService();
        } catch (String v1_3) {
            String v2_2 = new StringBuilder();
            v2_2.append("isAccessibilityService e: ");
            v2_2.append(v1_3);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v2_2.toString());
            return 0;
        }
        if ((v1_2 == null) || (!v1_2.isAccessibilityService())) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isRegister()
    {
        try {
            if ((this.getService() == null) || (!this.getService().isRegister())) {
                return 0;
            } else {
                return 1;
            }
        } catch (String v1_4) {
            String v2_2 = new StringBuilder();
            v2_2.append("isRegister e: ");
            v2_2.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v2_2.toString());
            return 0;
        }
    }

    public boolean isSupport()
    {
        try {
            if ((this.getService() == null) || (!this.getService().isSupport())) {
                return 0;
            } else {
                return 1;
            }
        } catch (String v1_4) {
            String v2_2 = new StringBuilder();
            v2_2.append("isSupport e: ");
            v2_2.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v2_2.toString());
            return 0;
        }
    }

    public boolean performGlobalAction(int p4)
    {
        String v0_0 = this.getService();
        if (v0_0 != null) {
            try {
                return v0_0.performGlobalAction(p4);
            } catch (String v4_3) {
                String v0_3 = new StringBuilder();
                v0_3.append("performGlobalAction e: ");
                v0_3.append(v4_3);
                com.yunke.dispatcher.api.AssistLog.info("AssistManager", v0_3.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean register(android.accessibilityservice.AccessibilityService p4)
    {
        try {
        } catch (Throwable v4_5) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("register e: ");
            v1_1.append(v4_5);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v1_1.toString());
            return 0;
        }
        return this.init(p4, 0);
    }

    public boolean register(android.content.Context p3, com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener p4)
    {
        try {
        } catch (Throwable v3_5) {
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("register e: ");
            v0_1.append(v3_5);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v0_1.toString());
            return 0;
        }
        return this.init(p3, p4);
    }

    public void registerInitListener(com.yunke.dispatcher.api.assist.api.IAssistManager$InitListener p2)
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            v0.registerInitListener(p2);
            return;
        } else {
            return;
        }
    }

    public void setLogCallback(com.yunke.dispatcher.api.AssistLog$LogCallback p1)
    {
        com.yunke.dispatcher.api.AssistLog.setLogCallback(p1);
        return;
    }

    public void unregister(com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p4)
    {
        try {
        } catch (Throwable v4_3) {
            StringBuilder v1_0 = new StringBuilder();
            v1_0.append("unregister e: ");
            v1_0.append(v4_3);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v1_0.toString());
            return;
        }
        if (this.assistManager != null) {
            this.assistManager.unregister(p4);
        }
        return;
    }

    public void unregisterInitListener()
    {
        com.yunke.dispatcher.api.assist.api.IAssistManager v0 = this.getService();
        if (v0 != null) {
            v0.unregisterInitListener();
            return;
        } else {
            return;
        }
    }

    public void unregisterService(android.accessibilityservice.AccessibilityService p3)
    {
        try {
            com.yunke.dispatcher.api.assist.impl.AssistCoreService v0_0 = this.getService();
        } catch (String v3_2) {
            com.yunke.dispatcher.api.assist.impl.AssistCoreService v0_4 = new StringBuilder();
            v0_4.append("unregisterService e: ");
            v0_4.append(v3_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistManager", v0_4.toString());
            return;
        }
        if (!(v0_0 instanceof com.yunke.dispatcher.api.assist.impl.AssistCoreService)) {
            return;
        } else {
            ((com.yunke.dispatcher.api.assist.impl.AssistCoreService) v0_0).unregisterService(p3);
            return;
        }
    }
}
