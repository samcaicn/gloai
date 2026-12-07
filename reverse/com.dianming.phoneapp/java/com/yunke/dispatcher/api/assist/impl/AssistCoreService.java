package com.yunke.dispatcher.api.assist.impl;
public class AssistCoreService extends com.yunke.dispatcher.api.assist.api.DefaultAssistManager {
    private static final String TAG = "AssistCoreService";
    private static volatile com.yunke.dispatcher.api.assist.impl.AssistCoreService mManager;
    private final java.util.concurrent.atomic.AtomicBoolean isRegister;
    private ref.WeakReference serviceWeakReference;

    private AssistCoreService()
    {
        this.isRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.serviceWeakReference = new ref.WeakReference(0);
        return;
    }

    public static com.yunke.dispatcher.api.assist.impl.AssistCoreService get()
    {
        if (com.yunke.dispatcher.api.assist.impl.AssistCoreService.mManager == null) {
            if (com.yunke.dispatcher.api.assist.impl.AssistCoreService.mManager == null) {
                com.yunke.dispatcher.api.assist.impl.AssistCoreService.mManager = new com.yunke.dispatcher.api.assist.impl.AssistCoreService();
            }
        }
        return com.yunke.dispatcher.api.assist.impl.AssistCoreService.mManager;
    }

    private android.accessibilityservice.AccessibilityService getAccessibilityService()
    {
        try {
            android.accessibilityservice.AccessibilityService v0_2;
            android.accessibilityservice.AccessibilityService v0_0 = this.serviceWeakReference;
        } catch (android.accessibilityservice.AccessibilityService v0_3) {
            throw v0_3;
        }
        if (v0_0 != null) {
            v0_2 = ((android.accessibilityservice.AccessibilityService) v0_0.get());
        } else {
            v0_2 = 0;
        }
        return v0_2;
    }

    public boolean dispatchGesture(int p2, int p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.dispatchGesture(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public boolean dispatchGesture(android.accessibilityservice.GestureDescription p2, android.accessibilityservice.AccessibilityService$GestureResultCallback p3, android.os.Handler p4)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.dispatchGesture(this.getAccessibilityService(), p2, p3, p4);
        } else {
            return 0;
        }
    }

    public java.util.List findAccessibilityNodeInfosByText(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findAccessibilityNodeInfosByText(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public java.util.List findAccessibilityNodeInfosByViewId(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findAccessibilityNodeInfosByViewId(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getChild(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getChild(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public java.util.Map getMatchAllDescListByCurRootView(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchAllDescListByCurRootView(this.getAccessibilityService(), p1);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllDescListByEachInfo(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchAllDescListByEachInfo(this.getAccessibilityService(), p1);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllTextListByCurRootView(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchAllTextListByCurRootView(this.getAccessibilityService(), p1);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllTextListByEachInfo(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchAllTextListByEachInfo(this.getAccessibilityService(), p1);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.List getMatchDescListByCurRootView(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchDescListByCurRootView(this.getAccessibilityService(), p1);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List getMatchDescListByEachInfo(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchDescListByEachInfo(this.getAccessibilityService(), p1);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.Map getMatchListByEachInfo(java.util.List p1, boolean p2, long p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchListByEachInfo(this.getAccessibilityService(), p1, p2);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.List getMatchTextListByCurRootView(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchTextListByCurRootView(this.getAccessibilityService(), p1);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List getMatchTextListByEachInfo(java.util.List p1, long p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchTextListByEachInfo(this.getAccessibilityService(), p1);
        } else {
            return new java.util.ArrayList();
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getParent(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getParent(this.getAccessibilityService(), p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow()
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(this.getAccessibilityService());
        } else {
            return 0;
        }
    }

    public int getVersionCode()
    {
        if (this.isSupport()) {
            return 103;
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindow(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getWindow(this.getAccessibilityService(), p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.view.accessibility.AccessibilityWindowInfo p2, int p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getWindowChild(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getWindowParent(this.getAccessibilityService(), p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getWindowRoot(this.getAccessibilityService(), p2);
        } else {
            return 0;
        }
    }

    public java.util.List getWindows()
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getWindows(this.getAccessibilityService());
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p1)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.wx.WechatChatNodeReader.read(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(this.getAccessibilityService()));
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p1, String p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.wx.WechatChatNodeReader.read(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(this.getAccessibilityService()), p3);
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public boolean isAccessibilityService()
    {
        return this.isSupport();
    }

    public boolean isRegister()
    {
        try {
            return this.isRegister.get();
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public boolean isSupport()
    {
        if ((!this.isRegister()) || (this.getAccessibilityService() == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.performAction(this.getAccessibilityService(), p2, p3);
        } else {
            return 0;
        }
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p2, int p3, android.os.Bundle p4)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.performAction(this.getAccessibilityService(), p2, p3, p4);
        } else {
            return 0;
        }
    }

    public boolean performGlobalAction(int p2)
    {
        if (this.isSupport()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.performGlobalAction(this.getAccessibilityService(), p2);
        } else {
            return 0;
        }
    }

    public boolean register(android.accessibilityservice.AccessibilityService p5)
    {
        if (p5 != null) {
            if ((!this.isRegister.get()) || (this.getAccessibilityService() != p5)) {
                this.serviceWeakReference = new ref.WeakReference(p5);
                this.isRegister.set(1);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("register success service: ");
                v2_1.append(p5);
                com.yunke.dispatcher.api.AssistLog.info("AssistCoreService", v2_1.toString());
                return 1;
            } else {
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append("register ignored, same service: ");
                v2_3.append(p5);
                com.yunke.dispatcher.api.AssistLog.info("AssistCoreService", v2_3.toString());
                return 1;
            }
        } else {
            return 0;
        }
    }

    public void unregister(com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p3)
    {
        if (this.isRegister.get()) {
            this.isRegister.set(0);
            this.serviceWeakReference = new ref.WeakReference(0);
            if (p3 != null) {
                p3.onRelease(1);
            }
            return;
        } else {
            return;
        }
    }

    public void unregisterService(android.accessibilityservice.AccessibilityService p2)
    {
        if ((p2 == null) || (this.getAccessibilityService() == p2)) {
            this.isRegister.set(0);
            this.serviceWeakReference = new ref.WeakReference(0);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCoreService", "unregisterService ignored, not current service");
            return;
        }
    }
}
