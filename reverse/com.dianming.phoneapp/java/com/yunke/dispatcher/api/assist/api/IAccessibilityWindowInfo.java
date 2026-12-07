package com.yunke.dispatcher.api.assist.api;
public interface IAccessibilityWindowInfo {

    public abstract com.yunke.dispatcher.api.assist.api.IAssistManager getAssistManagerService();

    public abstract void getBoundsInScreen(android.graphics.Rect p0);

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getChild(int p0);

    public abstract int getChildCount();

    public abstract int getId();

    public abstract int getLayer();

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getParent();

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getRoot();

    public abstract CharSequence getTitle();

    public abstract int getType();

    public abstract boolean isAccessibilityFocused();

    public abstract boolean isActive();

    public abstract boolean isFocused();

    public abstract boolean isSupport();

    public abstract void recycle();

    public abstract void setAssistManagerService(com.yunke.dispatcher.api.assist.api.IAssistManager p0);
}
