package com.yunke.dispatcher.api.assist.api;
public class YAccessibilityNodeInfo extends com.yunke.dispatcher.api.assist.api.AbstractAccessibilityNodeInfo {
    private static final String TAG = "YAccessibilityNodeInfo";

    public YAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        super(p1);
        return;
    }

    public YAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        super(p1, p2);
        return;
    }

    public java.util.List findAccessibilityNodeInfosByText(String p3)
    {
        if (this.isSupport()) {
            try {
                return this.wrapList(this.getAssistManagerService().findAccessibilityNodeInfosByText(this.getAccessibilityNodeInfo(), p3));
            } catch (java.util.ArrayList v3_2) {
                String v0_2 = new StringBuilder();
                v0_2.append("findAccessibilityNodeInfosByText e: ");
                v0_2.append(v3_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v0_2.toString());
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List findAccessibilityNodeInfosByViewId(String p3)
    {
        if (this.isSupport()) {
            try {
                return this.wrapList(this.getAssistManagerService().findAccessibilityNodeInfosByViewId(this.getAccessibilityNodeInfo(), p3));
            } catch (java.util.ArrayList v3_2) {
                String v0_2 = new StringBuilder();
                v0_2.append("findAccessibilityNodeInfosByViewId e: ");
                v0_2.append(v3_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v0_2.toString());
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getChild(int p4)
    {
        if (this.isSupport()) {
            try {
                return this.wrap(this.getAssistManagerService().getChild(this.getAccessibilityNodeInfo(), p4));
            } catch (String v4_2) {
                String v0_2 = new StringBuilder();
                v0_2.append("getChild e: ");
                v0_2.append(v4_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v0_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getParent()
    {
        if (this.isSupport()) {
            try {
                return this.wrap(this.getAssistManagerService().getParent(this.getAccessibilityNodeInfo()));
            } catch (String v0_2) {
                String v2_1 = new StringBuilder();
                v2_1.append("getParent e: ");
                v2_1.append(v0_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getWindow()
    {
        if (this.isSupport()) {
            try {
                return this.wrapWindow(this.getAssistManagerService().getWindow(this.getAccessibilityNodeInfo()));
            } catch (String v0_2) {
                String v2_1 = new StringBuilder();
                v2_1.append("getWindow e: ");
                v2_1.append(v0_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean isSupport()
    {
        try {
            if ((this.getAccessibilityNodeInfo() == null) || (!this.getAssistManagerService().isSupport())) {
                return 0;
            } else {
                return 1;
            }
        } catch (String v1_4) {
            String v2_2 = new StringBuilder();
            v2_2.append("isSupport e: ");
            v2_2.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v2_2.toString());
            return 0;
        }
    }

    public boolean performAction(int p4)
    {
        if (this.isSupport()) {
            try {
                return this.getAssistManagerService().performAction(this.getAccessibilityNodeInfo(), p4);
            } catch (String v4_1) {
                String v0_2 = new StringBuilder();
                v0_2.append("performAction e: ");
                v0_2.append(v4_1);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v0_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean performAction(int p4, android.os.Bundle p5)
    {
        if (this.isSupport()) {
            try {
                return this.getAssistManagerService().performAction(this.getAccessibilityNodeInfo(), p4, p5);
            } catch (String v4_1) {
                String v5_2 = new StringBuilder();
                v5_2.append("performAction e: ");
                v5_2.append(v4_1);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityNodeInfo", v5_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    protected com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo wrap(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo v0_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo(p2);
            v0_1.setAssistManagerService(this.getAssistManagerService());
            return v0_1;
        } else {
            return 0;
        }
    }

    protected com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo wrapWindow(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (p2 != null) {
            com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo v0_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo(p2);
            v0_1.setAssistManagerService(this.getAssistManagerService());
            return v0_1;
        } else {
            return 0;
        }
    }
}
