package com.yunke.dispatcher.api.assist.api;
public interface IAssistManager {

    public abstract void disableAutoRetry();

    public abstract boolean dispatchGesture(int p0, int p1);

    public abstract boolean dispatchGesture(android.accessibilityservice.GestureDescription p0, android.accessibilityservice.AccessibilityService$GestureResultCallback p1, android.os.Handler p2);

    public abstract void enableAutoRetry(long p0);

    public abstract java.util.List findAccessibilityNodeInfosByText(android.view.accessibility.AccessibilityNodeInfo p0, String p1);

    public abstract java.util.List findAccessibilityNodeInfosByViewId(android.view.accessibility.AccessibilityNodeInfo p0, String p1);

    public abstract android.view.accessibility.AccessibilityNodeInfo getChild(android.view.accessibility.AccessibilityNodeInfo p0, int p1);

    public abstract java.util.Map getMatchAllDescListByCurRootView(java.util.List p0, long p1);

    public abstract java.util.Map getMatchAllDescListByEachInfo(java.util.List p0, long p1);

    public abstract java.util.Map getMatchAllTextListByCurRootView(java.util.List p0, long p1);

    public abstract java.util.Map getMatchAllTextListByEachInfo(java.util.List p0, long p1);

    public abstract java.util.List getMatchDescListByCurRootView(java.util.List p0, long p1);

    public abstract java.util.List getMatchDescListByEachInfo(java.util.List p0, long p1);

    public abstract java.util.Map getMatchListByEachInfo(java.util.List p0, boolean p1, long p2);

    public abstract java.util.List getMatchTextListByCurRootView(java.util.List p0, long p1);

    public abstract java.util.List getMatchTextListByEachInfo(java.util.List p0, long p1);

    public abstract android.view.accessibility.AccessibilityNodeInfo getParent(android.view.accessibility.AccessibilityNodeInfo p0);

    public abstract android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow();

    public abstract int getVersionCode();

    public abstract android.view.accessibility.AccessibilityWindowInfo getWindow(android.view.accessibility.AccessibilityNodeInfo p0);

    public abstract android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.view.accessibility.AccessibilityWindowInfo p0, int p1);

    public abstract android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.view.accessibility.AccessibilityWindowInfo p0);

    public abstract android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.view.accessibility.AccessibilityWindowInfo p0);

    public abstract java.util.List getWindows();

    public abstract com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p0);

    public abstract com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p0, String p1);

    public abstract boolean isAccessibilityService();

    public abstract boolean isRegister();

    public abstract boolean isSupport();

    public abstract boolean performAction(android.view.accessibility.AccessibilityNodeInfo p0, int p1);

    public abstract boolean performAction(android.view.accessibility.AccessibilityNodeInfo p0, int p1, android.os.Bundle p2);

    public abstract boolean performGlobalAction(int p0);

    public abstract boolean register(android.accessibilityservice.AccessibilityService p0);

    public abstract boolean register(android.content.Context p0, com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener p1);

    public void registerInitListener(com.yunke.dispatcher.api.assist.api.IAssistManager$InitListener p1)
    {
        return;
    }

    public abstract void unregister(com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p0);

    public void unregisterInitListener()
    {
        return;
    }
}
