package com.yunke.dispatcher.api.assist.api;
public class DefaultAssistManager implements com.yunke.dispatcher.api.assist.api.IAssistManager {

    public DefaultAssistManager()
    {
        return;
    }

    public void disableAutoRetry()
    {
        return;
    }

    public boolean dispatchGesture(int p1, int p2)
    {
        return 0;
    }

    public boolean dispatchGesture(android.accessibilityservice.GestureDescription p1, android.accessibilityservice.AccessibilityService$GestureResultCallback p2, android.os.Handler p3)
    {
        return 0;
    }

    public void enableAutoRetry(long p1)
    {
        return;
    }

    public java.util.List findAccessibilityNodeInfosByText(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        return new java.util.ArrayList();
    }

    public java.util.List findAccessibilityNodeInfosByViewId(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        return new java.util.ArrayList();
    }

    public android.view.accessibility.AccessibilityNodeInfo getChild(android.view.accessibility.AccessibilityNodeInfo p1, int p2)
    {
        return 0;
    }

    public java.util.Map getMatchAllDescListByCurRootView(java.util.List p1, long p2)
    {
        return new java.util.LinkedHashMap();
    }

    public java.util.Map getMatchAllDescListByEachInfo(java.util.List p1, long p2)
    {
        return new java.util.LinkedHashMap();
    }

    public java.util.Map getMatchAllTextListByCurRootView(java.util.List p1, long p2)
    {
        return new java.util.LinkedHashMap();
    }

    public java.util.Map getMatchAllTextListByEachInfo(java.util.List p1, long p2)
    {
        return new java.util.LinkedHashMap();
    }

    public java.util.List getMatchDescListByCurRootView(java.util.List p1, long p2)
    {
        return new java.util.ArrayList();
    }

    public java.util.List getMatchDescListByEachInfo(java.util.List p1, long p2)
    {
        return new java.util.ArrayList();
    }

    public java.util.Map getMatchListByEachInfo(java.util.List p1, boolean p2, long p3)
    {
        return new java.util.LinkedHashMap();
    }

    public java.util.List getMatchTextListByCurRootView(java.util.List p1, long p2)
    {
        return new java.util.ArrayList();
    }

    public java.util.List getMatchTextListByEachInfo(java.util.List p1, long p2)
    {
        return new java.util.ArrayList();
    }

    public android.view.accessibility.AccessibilityNodeInfo getParent(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return 0;
    }

    public android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow()
    {
        return 0;
    }

    public int getVersionCode()
    {
        return 0;
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindow(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return 0;
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.view.accessibility.AccessibilityWindowInfo p1, int p2)
    {
        return 0;
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.view.accessibility.AccessibilityWindowInfo p1)
    {
        return 0;
    }

    public android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.view.accessibility.AccessibilityWindowInfo p1)
    {
        return 0;
    }

    public java.util.List getWindows()
    {
        return new java.util.ArrayList();
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p1)
    {
        return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p1, String p3)
    {
        return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
    }

    public boolean isAccessibilityService()
    {
        return 0;
    }

    public boolean isRegister()
    {
        return 0;
    }

    public boolean isSupport()
    {
        return 0;
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p1, int p2)
    {
        return 0;
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p1, int p2, android.os.Bundle p3)
    {
        return 0;
    }

    public boolean performGlobalAction(int p1)
    {
        return 0;
    }

    public boolean register(android.accessibilityservice.AccessibilityService p1)
    {
        return 0;
    }

    public boolean register(android.content.Context p1, com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener p2)
    {
        return 0;
    }

    public void unregister(com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p1)
    {
        return;
    }
}
