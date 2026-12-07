package com.yunke.dispatcher.api.assist.api;
public abstract class AbstractAccessibilityWindowInfo implements com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo {
    private volatile android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo;
    private volatile com.yunke.dispatcher.api.assist.api.IAssistManager iAssistManager;
    private volatile String key;

    public AbstractAccessibilityWindowInfo(android.view.accessibility.AccessibilityWindowInfo p1)
    {
        this.accessibilityWindowInfo = p1;
        return;
    }

    public AbstractAccessibilityWindowInfo(android.view.accessibility.AccessibilityWindowInfo p1, String p2)
    {
        this.accessibilityWindowInfo = p1;
        this.key = p2;
        return;
    }

    public android.view.accessibility.AccessibilityWindowInfo getAccessibilityWindowInfo()
    {
        return this.accessibilityWindowInfo;
    }

    public com.yunke.dispatcher.api.assist.api.IAssistManager getAssistManagerService()
    {
        return this.iAssistManager;
    }

    public void getBoundsInScreen(android.graphics.Rect p2)
    {
        android.view.accessibility.AccessibilityWindowInfo v0 = this.getAccessibilityWindowInfo();
        if (v0 != null) {
            v0.getBoundsInScreen(p2);
        }
        return;
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getChild(int p2)
    {
        android.view.accessibility.AccessibilityWindowInfo v0 = this.getAccessibilityWindowInfo();
        if (v0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo v2_1 = v0.getChild(p2);
            if (v2_1 != null) {
                return this.wrap(v2_1);
            }
        }
        return 0;
    }

    public int getChildCount()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getChildCount();
        }
    }

    public int getId()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return -1;
        } else {
            return v0_0.getId();
        }
    }

    public String getKey()
    {
        return this.key;
    }

    public int getLayer()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getLayer();
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getParent()
    {
        com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo v0_1 = v0_0.getParent();
            if (v0_1 != null) {
                return this.wrap(v0_1);
            }
        }
        return 0;
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getRoot()
    {
        com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 != null) {
            com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo v0_1 = v0_0.getRoot();
            if (v0_1 != null) {
                return this.wrapNode(v0_1);
            }
        }
        return 0;
    }

    public CharSequence getTitle()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getTitle();
        }
    }

    public int getType()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getType();
        }
    }

    public boolean isAccessibilityFocused()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isAccessibilityFocused();
        }
    }

    public boolean isActive()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isActive();
        }
    }

    public boolean isFocused()
    {
        int v0_0 = this.getAccessibilityWindowInfo();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isFocused();
        }
    }

    public boolean isSupport()
    {
        return 0;
    }

    public void recycle()
    {
        android.view.accessibility.AccessibilityWindowInfo v0 = this.getAccessibilityWindowInfo();
        if (v0 != null) {
            v0.recycle();
        }
        return;
    }

    public declared_synchronized void setAccessibilityWindowInfo(android.view.accessibility.AccessibilityWindowInfo p1)
    {
        this.accessibilityWindowInfo = p1;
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

    protected abstract com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo wrap(android.view.accessibility.AccessibilityWindowInfo p0);

    protected java.util.List wrapList(java.util.List p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.ArrayList v0_2 = new java.util.ArrayList(p3.size());
            java.util.Iterator v3_2 = p3.iterator();
            while (v3_2.hasNext()) {
                v0_2.add(this.wrap(((android.view.accessibility.AccessibilityWindowInfo) v3_2.next())));
            }
            return v0_2;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    protected abstract com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo wrapNode(android.view.accessibility.AccessibilityNodeInfo p0);
}
