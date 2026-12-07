package com.yunke.dispatcher.api.assist.api;
public class YAccessibilityWindowInfo extends com.yunke.dispatcher.api.assist.api.AbstractAccessibilityWindowInfo {
    private static final String TAG = "YAccessibilityWindowInfo";

    public YAccessibilityWindowInfo(android.view.accessibility.AccessibilityWindowInfo p1)
    {
        super(p1);
        return;
    }

    public YAccessibilityWindowInfo(android.view.accessibility.AccessibilityWindowInfo p1, String p2)
    {
        super(p1, p2);
        return;
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getChild(int p4)
    {
        if (this.isSupport()) {
            try {
                return this.wrap(this.getAssistManagerService().getWindowChild(this.getAccessibilityWindowInfo(), p4));
            } catch (String v4_2) {
                String v0_2 = new StringBuilder();
                v0_2.append("getChild e: ");
                v0_2.append(v4_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityWindowInfo", v0_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo getParent()
    {
        if (this.isSupport()) {
            try {
                return this.wrap(this.getAssistManagerService().getWindowParent(this.getAccessibilityWindowInfo()));
            } catch (String v0_2) {
                String v2_1 = new StringBuilder();
                v2_1.append("getParent e: ");
                v2_1.append(v0_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityWindowInfo", v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo getRoot()
    {
        if (this.isSupport()) {
            try {
                return this.wrapNode(this.getAssistManagerService().getWindowRoot(this.getAccessibilityWindowInfo()));
            } catch (String v0_2) {
                String v2_1 = new StringBuilder();
                v2_1.append("getRoot e: ");
                v2_1.append(v0_2);
                com.yunke.dispatcher.api.AssistLog.info("YAccessibilityWindowInfo", v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean isSupport()
    {
        try {
            if ((this.getAccessibilityWindowInfo() == null) || (!this.getAssistManagerService().isSupport())) {
                return 0;
            } else {
                return 1;
            }
        } catch (String v1_4) {
            String v2_2 = new StringBuilder();
            v2_2.append("isSupport e: ");
            v2_2.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("YAccessibilityWindowInfo", v2_2.toString());
            return 0;
        }
    }

    protected com.yunke.dispatcher.api.assist.api.IAccessibilityWindowInfo wrap(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (p2 != null) {
            com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo v0_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityWindowInfo(p2);
            v0_1.setAssistManagerService(this.getAssistManagerService());
            return v0_1;
        } else {
            return 0;
        }
    }

    protected com.yunke.dispatcher.api.assist.api.IAccessibilityNodeInfo wrapNode(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo v0_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo(p2);
            v0_1.setAssistManagerService(this.getAssistManagerService());
            return v0_1;
        } else {
            return 0;
        }
    }
}
