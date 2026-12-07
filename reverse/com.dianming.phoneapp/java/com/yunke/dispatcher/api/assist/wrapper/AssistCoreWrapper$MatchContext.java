package com.yunke.dispatcher.api.assist.wrapper;
final class AssistCoreWrapper$MatchContext {
    private final boolean matchDesc;
    private final java.util.Set targets;
    private int visitedCount;

    AssistCoreWrapper$MatchContext(java.util.Set p1, boolean p2)
    {
        this.targets = p1;
        this.matchDesc = p2;
        return;
    }

    String getMatchContent(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        String v2_2;
        if (!this.matchDesc) {
            v2_2 = p2.getText();
        } else {
            v2_2 = p2.getContentDescription();
        }
        if (v2_2 != null) {
            return v2_2.toString();
        } else {
            return "";
        }
    }

    boolean isReachedLimit()
    {
        if (this.visitedCount < 2000) {
            return 0;
        } else {
            return 1;
        }
    }

    boolean matches(String p3)
    {
        java.util.Iterator v0_1 = this.targets.iterator();
        while (v0_1.hasNext()) {
            if (p3.contains(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    void visit()
    {
        this.visitedCount = (this.visitedCount + 1);
        return;
    }
}
