package com.yunke.dispatcher.api.assist.api;
public interface IAccessibilityNodeInfo {

    public abstract java.util.List findAccessibilityNodeInfosByText(String p0);

    public abstract java.util.List findAccessibilityNodeInfosByViewId(String p0);

    public abstract java.util.List getActionList();

    public abstract com.yunke.dispatcher.api.assist.api.IAssistManager getAssistManagerService();

    public abstract void getBoundsInParent(android.graphics.Rect p0);

    public abstract void getBoundsInScreen(android.graphics.Rect p0);

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getChild(int p0);

    public abstract int getChildCount();

    public abstract CharSequence getClassName();

    public abstract CharSequence getContentDescription();

    public abstract int getDrawingOrder();

    public abstract CharSequence getHintText();

    public abstract int getMaxTextLength();

    public abstract CharSequence getPackageName();

    public abstract CharSequence getPaneTitle();

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getParent();

    public abstract CharSequence getText();

    public abstract int getTextSelectionEnd();

    public abstract int getTextSelectionStart();

    public abstract CharSequence getTooltipText();

    public abstract String getViewIdResourceName();

    public abstract com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getWindow();

    public abstract boolean isAccessibilityFocused();

    public abstract boolean isCheckable();

    public abstract boolean isChecked();

    public abstract boolean isClickable();

    public abstract boolean isContentInvalid();

    public abstract boolean isDismissable();

    public abstract boolean isEditable();

    public abstract boolean isEnabled();

    public abstract boolean isFocusable();

    public abstract boolean isFocused();

    public abstract boolean isImportantForAccessibility();

    public abstract boolean isLongClickable();

    public abstract boolean isMultiLine();

    public abstract boolean isPassword();

    public abstract boolean isScrollable();

    public abstract boolean isSelected();

    public abstract boolean isSupport();

    public abstract boolean isVisibleToUser();

    public abstract boolean performAction(int p0);

    public abstract boolean performAction(int p0, android.os.Bundle p1);

    public abstract void recycle();

    public abstract boolean refresh();

    public abstract void setAssistManagerService(com.yunke.dispatcher.api.assist.api.IAssistManager p0);

    public abstract String toObjectName();
}
