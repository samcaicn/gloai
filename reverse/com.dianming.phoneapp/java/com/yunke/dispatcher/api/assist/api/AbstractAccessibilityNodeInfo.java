package com.yunke.dispatcher.api.assist.api;
public abstract class AbstractAccessibilityNodeInfo implements com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo {
    private volatile android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo;
    private volatile com.yunke.dispatcher.api.assist.api.IAssistManager iAssistManager;
    private volatile String key;

    public AbstractAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        this.accessibilityNodeInfo = p1;
        return;
    }

    public AbstractAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        this.accessibilityNodeInfo = p1;
        this.key = p2;
        return;
    }

    public java.util.List findAccessibilityNodeInfosByText(String p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 == null) {
            return java.util.Collections.EMPTY_LIST;
        } else {
            return this.wrapList(v0.findAccessibilityNodeInfosByText(p2));
        }
    }

    public java.util.List findAccessibilityNodeInfosByViewId(String p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 == null) {
            return java.util.Collections.EMPTY_LIST;
        } else {
            return this.wrapList(v0.findAccessibilityNodeInfosByViewId(p2));
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getAccessibilityNodeInfo()
    {
        return this.accessibilityNodeInfo;
    }

    public java.util.List getActionList()
    {
        java.util.Iterator v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 != null) {
            java.util.Iterator v0_2 = v0_0.getActionList();
            if ((v0_2 != null) && (!v0_2.isEmpty())) {
                java.util.ArrayList v1_1 = new java.util.ArrayList(v0_2.size());
                java.util.Iterator v0_1 = v0_2.iterator();
                while (v0_1.hasNext()) {
                    v1_1.add(Integer.valueOf(((android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction) v0_1.next()).getId()));
                }
                return v1_1;
            }
        }
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.dispatcher.api.assist.api.IAssistManager getAssistManagerService()
    {
        return this.iAssistManager;
    }

    public void getBoundsInParent(android.graphics.Rect p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 != null) {
            v0.getBoundsInParent(p2);
        }
        return;
    }

    public void getBoundsInScreen(android.graphics.Rect p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 != null) {
            v0.getBoundsInScreen(p2);
        }
        return;
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getChild(int p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo v2_1 = v0.getChild(p2);
            if (v2_1 != null) {
                return this.wrap(v2_1);
            }
        }
        return 0;
    }

    public int getChildCount()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getChildCount();
        }
    }

    public CharSequence getClassName()
    {
        String v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getClassName();
        }
    }

    public CharSequence getContentDescription()
    {
        String v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getContentDescription();
        }
    }

    public int getDrawingOrder()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getDrawingOrder();
        }
    }

    public CharSequence getHintText()
    {
        String v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getHintText();
        }
    }

    public String getKey()
    {
        return this.key;
    }

    public int getMaxTextLength()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getMaxTextLength();
        }
    }

    public CharSequence getPackageName()
    {
        String v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getPackageName();
        }
    }

    public CharSequence getPaneTitle()
    {
        CharSequence v0_0 = this.getAccessibilityNodeInfo();
        if ((v0_0 == null) || (android.os.Build$VERSION.SDK_INT < 28)) {
            return 0;
        } else {
            return androidx.core.view.accessibility.h.a(v0_0);
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getParent()
    {
        com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo v0_1 = v0_0.getParent();
            if (v0_1 != null) {
                return this.wrap(v0_1);
            }
        }
        return 0;
    }

    public CharSequence getText()
    {
        String v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getText();
        }
    }

    public int getTextSelectionEnd()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getTextSelectionEnd();
        }
    }

    public int getTextSelectionStart()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getTextSelectionStart();
        }
    }

    public CharSequence getTooltipText()
    {
        CharSequence v0_0 = this.getAccessibilityNodeInfo();
        if ((v0_0 == null) || (android.os.Build$VERSION.SDK_INT < 28)) {
            return "";
        } else {
            return androidx.core.view.accessibility.p.a(v0_0);
        }
    }

    public String getViewIdResourceName()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getViewIdResourceName();
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getWindow()
    {
        com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo v0_1 = v0_0.getWindow();
            if (v0_1 != null) {
                return this.wrapWindow(v0_1);
            }
        }
        return 0;
    }

    public boolean isAccessibilityFocused()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isAccessibilityFocused();
        }
    }

    public boolean isCheckable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isCheckable();
        }
    }

    public boolean isChecked()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isChecked();
        }
    }

    public boolean isClickable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isClickable();
        }
    }

    public boolean isContentInvalid()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isContentInvalid();
        }
    }

    public boolean isDismissable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isDismissable();
        }
    }

    public boolean isEditable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isEditable();
        }
    }

    public boolean isEnabled()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isEnabled();
        }
    }

    public boolean isFocusable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isFocusable();
        }
    }

    public boolean isFocused()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isFocused();
        }
    }

    public boolean isImportantForAccessibility()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isImportantForAccessibility();
        }
    }

    public boolean isLongClickable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isLongClickable();
        }
    }

    public boolean isMultiLine()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isMultiLine();
        }
    }

    public boolean isPassword()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isPassword();
        }
    }

    public boolean isScrollable()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isScrollable();
        }
    }

    public boolean isSelected()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isSelected();
        }
    }

    public boolean isSupport()
    {
        return 0;
    }

    public boolean isVisibleToUser()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isVisibleToUser();
        }
    }

    public boolean performAction(int p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 == null) {
            return 0;
        } else {
            return v0.performAction(p2);
        }
    }

    public boolean performAction(int p2, android.os.Bundle p3)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 == null) {
            return 0;
        } else {
            return v0.performAction(p2, p3);
        }
    }

    public void recycle()
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = this.getAccessibilityNodeInfo();
        if (v0 != null) {
            v0.recycle();
        }
        return;
    }

    public boolean refresh()
    {
        int v0_0 = this.getAccessibilityNodeInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.refresh();
        }
    }

    public declared_synchronized void setAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        this.accessibilityNodeInfo = p1;
        return;
    }

    public void setAssistManagerService(com.yunke.dispatcher.api.assist.api.IAssistManager p2)
    {
        if (this.iAssistManager == null) {
            this.iAssistManager = p2;
        }
        return;
    }

    public declared_synchronized void setKey(String p1)
    {
        this.key = p1;
        return;
    }

    public String toObjectName()
    {
        return super.toString();
    }

    public String toString()
    {
        if (this.accessibilityNodeInfo == null) {
            return super.toString();
        } else {
            return this.accessibilityNodeInfo.toString();
        }
    }

    protected abstract com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo wrap(android.view.accessibility.AccessibilityNodeInfo p0);

    protected java.util.List wrapList(java.util.List p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.ArrayList v0_2 = new java.util.ArrayList(p3.size());
            java.util.Iterator v3_2 = p3.iterator();
            while (v3_2.hasNext()) {
                v0_2.add(this.wrap(((android.view.accessibility.AccessibilityNodeInfo) v3_2.next())));
            }
            return v0_2;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    protected abstract com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo wrapWindow(android.view.accessibility.AccessibilityWindowInfo p0);
}
