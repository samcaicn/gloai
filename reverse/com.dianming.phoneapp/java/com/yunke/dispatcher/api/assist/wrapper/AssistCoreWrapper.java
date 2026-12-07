package com.yunke.dispatcher.api.assist.wrapper;
public class AssistCoreWrapper {
    private static final int MAX_MATCH_COUNT_PER_TARGET = 200;
    private static final int MAX_MATCH_DEPTH = 50;
    private static final int MAX_MATCH_VISIT_COUNT = 2000;
    private static final String TAG = "AssistCoreWrapper";

    static AssistCoreWrapper()
    {
        return;
    }

    public AssistCoreWrapper()
    {
        return;
    }

    static bridge synthetic String a()
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG;
    }

    private static void addMatchNode(String p3, android.view.accessibility.AccessibilityNodeInfo p4, java.util.List p5, java.util.Map p6)
    {
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            java.util.List v0_4 = ((String) v5_1.next());
            if ((!android.text.TextUtils.isEmpty(v0_4)) && (p3.contains(v0_4))) {
                java.util.List v0_1 = ((java.util.List) p6.get(v0_4));
                if ((v0_1 != null) && (v0_1.size() < 200)) {
                    v0_1.add(p4);
                }
            }
        }
        return;
    }

    private static void collectMatchList(android.view.accessibility.AccessibilityNodeInfo p9, java.util.List p10, boolean p11, java.util.Map p12, int p13, int[] p14)
    {
        if ((p9 != null) && (p13 <= 50)) {
            int v1_3 = p14[0];
            if (v1_3 < 2000) {
                int v1_0;
                p14[0] = (v1_3 + 1);
                if (!p11) {
                    v1_0 = p9.getText();
                } else {
                    v1_0 = p9.getContentDescription();
                }
                int v1_1;
                if (v1_0 != 0) {
                    v1_1 = v1_0.toString();
                } else {
                    v1_1 = "";
                }
                if (!v1_1.isEmpty()) {
                    com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.addMatchNode(v1_1, p9, p10, p12);
                }
                int v1_2 = p9.getChildCount();
                int v2_1 = 0;
                while (v2_1 < v1_2) {
                    try {
                        int v0_1 = p9.getChild(v2_1);
                    } catch (int v0_2) {
                        java.util.List v4_1 = new StringBuilder();
                        v4_1.append("collectMatchList e: ");
                        v4_1.append(v0_2);
                        com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_1.toString());
                        v0_1 = 0;
                    }
                    int v3_1 = v0_1;
                    int[] v8;
                    boolean v5_1;
                    java.util.List v4_2;
                    java.util.Map v6;
                    if (v3_1 == 0) {
                        v4_2 = p10;
                        v5_1 = p11;
                        v6 = p12;
                        v8 = p14;
                    } else {
                        v4_2 = p10;
                        v5_1 = p11;
                        v6 = p12;
                        v8 = p14;
                        com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.collectMatchList(v3_1, p10, p11, p12, (p13 + 1), p14);
                    }
                    v2_1++;
                    p10 = v4_2;
                    p11 = v5_1;
                    p12 = v6;
                    p14 = v8;
                }
            }
        }
        return;
    }

    public static boolean dispatchGesture(android.accessibilityservice.AccessibilityService p10, int p11, int p12)
    {
        if (p10) {
            String v1_6 = new java.util.Random();
            java.util.concurrent.atomic.AtomicBoolean v3_5 = ((v1_6.nextInt(16) + p11) - 8);
            java.util.concurrent.CountDownLatch v2_2 = ((v1_6.nextInt(16) + p12) - 8);
            long v8 = ((long) (v1_6.nextInt(150) + 100));
            String v5_1 = new android.graphics.Path();
            v5_1.moveTo(((float) v3_5), ((float) v2_2));
            String v1_5 = new android.accessibilityservice.GestureDescription$Builder();
            v1_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v5_1, 0, v8));
            String v1_7 = v1_5.build();
            java.util.concurrent.CountDownLatch v2_5 = new java.util.concurrent.CountDownLatch(1);
            java.util.concurrent.atomic.AtomicBoolean v3_2 = new java.util.concurrent.atomic.AtomicBoolean();
            boolean v10_1 = p10.dispatchGesture(v1_7, new com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper$1(p11, p12, v3_2, v2_5), 0);
            StringBuilder v4_6 = new StringBuilder();
            v4_6.append("gesture performClickAction start : centerX: ");
            v4_6.append(p11);
            v4_6.append(" centerY: ");
            v4_6.append(p12);
            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_6.toString());
            if (v10_1) {
                try {
                    v2_5.await(1, java.util.concurrent.TimeUnit.SECONDS);
                } catch (InterruptedException) {
                }
                return v3_2.get();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean dispatchGesture(android.accessibilityservice.AccessibilityService p1, android.accessibilityservice.GestureDescription p2, android.accessibilityservice.AccessibilityService$GestureResultCallback p3, android.os.Handler p4)
    {
        if (p1 != null) {
            if (p2 != null) {
                try {
                    String v1_4 = p1.dispatchGesture(p2, p3, p4);
                    StringBuilder v3_5 = new StringBuilder();
                    v3_5.append("dispatchGesture result: ");
                    v3_5.append(v1_4);
                    com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v3_5.toString());
                    return v1_4;
                } catch (String v1_1) {
                    StringBuilder v3_3 = new StringBuilder();
                    v3_3.append("dispatchGesture e: ");
                    v3_3.append(v1_1);
                    com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v3_3.toString());
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, "dispatchGesture service is null");
            return 0;
        }
    }

    private static android.view.accessibility.AccessibilityNodeInfo eachTextNodeInfoDesc(android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if (p3 != null) {
            int v1_1 = p3.getContentDescription();
            if ((v1_1 == 0) || (!v1_1.toString().contains(p4))) {
                int v1_0 = 0;
                while (v1_0 < p3.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.eachTextNodeInfoDesc(p3.getChild(v1_0), p4);
                    if (v2_2 == null) {
                        v1_0++;
                    } else {
                        return v2_2;
                    }
                }
                return 0;
            } else {
                return p3;
            }
        } else {
            return 0;
        }
    }

    public static java.util.List findAccessibilityNodeInfosByText(android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if ((p2 != null) && ((p3 != null) && (!android.text.TextUtils.isEmpty(p4)))) {
            try {
                return p3.findAccessibilityNodeInfosByText(p4);
            } catch (String v2_4) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("findAccessibilityNodeInfosByText e:");
                v4_2.append(v2_4);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_2.toString());
            }
        }
        return 0;
    }

    public static java.util.List findAccessibilityNodeInfosByViewId(android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if ((p2 != null) && ((p3 != null) && (!android.text.TextUtils.isEmpty(p4)))) {
            try {
                return p3.findAccessibilityNodeInfosByViewId(p4);
            } catch (String v2_4) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("findAccessibilityNodeInfosByViewId e:");
                v4_2.append(v2_4);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_2.toString());
            }
        }
        return 0;
    }

    private static java.util.List findFirstMatchListByEachInfo(android.accessibilityservice.AccessibilityService p3, java.util.List p4, boolean p5)
    {
        if ((p3 != null) && (com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.hasValidTarget(p4))) {
            java.util.ArrayList v3_8 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(p3);
            if (v3_8 != null) {
                java.util.LinkedHashSet v0_0 = new java.util.LinkedHashSet(p4.size());
                java.util.ArrayList v4_1 = p4.iterator();
                while (v4_1.hasNext()) {
                    String v1_2 = ((String) v4_1.next());
                    if (!android.text.TextUtils.isEmpty(v1_2)) {
                        v0_0.add(v1_2);
                    }
                }
                java.util.ArrayList v3_1 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findFirstMatchNode(v3_8, new com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper$MatchContext(v0_0, p5), 0);
                if (v3_1 != null) {
                    java.util.ArrayList v4_5 = new java.util.ArrayList(1);
                    v4_5.add(v3_1);
                    return v4_5;
                } else {
                    return new java.util.ArrayList();
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    private static android.view.accessibility.AccessibilityNodeInfo findFirstMatchNode(android.view.accessibility.AccessibilityNodeInfo p7, com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper$MatchContext p8, int p9)
    {
        if ((p7 != null) && ((p9 <= 50) && (!p8.isReachedLimit()))) {
            p8.visit();
            int v1_4 = p8.getMatchContent(p7);
            if ((v1_4.isEmpty()) || (!p8.matches(v1_4))) {
                int v1_1 = p7.getChildCount();
                int v2_1 = 0;
                while (v2_1 < v1_1) {
                    if (!p8.isReachedLimit()) {
                        try {
                            android.view.accessibility.AccessibilityNodeInfo v3_1 = p7.getChild(v2_1);
                        } catch (android.view.accessibility.AccessibilityNodeInfo v3_2) {
                            StringBuilder v5_1 = new StringBuilder();
                            v5_1.append("findFirstMatchNode e: ");
                            v5_1.append(v3_2);
                            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v5_1.toString());
                            v3_1 = 0;
                        }
                        android.view.accessibility.AccessibilityNodeInfo v3_4 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findFirstMatchNode(v3_1, p8, (p9 + 1));
                        if (v3_4 == null) {
                            v2_1++;
                        } else {
                            return v3_4;
                        }
                    } else {
                        return 0;
                    }
                }
            } else {
                return p7;
            }
        }
        return 0;
    }

    private static java.util.List findMatchListByCurRootView(android.accessibilityservice.AccessibilityService p2, java.util.List p3, boolean p4)
    {
        if ((p2 != null) && (com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.hasValidTarget(p3))) {
            java.util.ArrayList v2_7 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(p2);
            if (v2_7 != null) {
                java.util.Iterator v3_1 = p3.iterator();
                while (v3_1.hasNext()) {
                    java.util.List v0_2 = ((String) v3_1.next());
                    if (!android.text.TextUtils.isEmpty(v0_2)) {
                        java.util.List v0_4 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findNodesByText(v2_7, v0_2, p4);
                        if ((v0_4 != null) && (!v0_4.isEmpty())) {
                            return v0_4;
                        }
                    }
                }
                return new java.util.ArrayList();
            } else {
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    private static java.util.Map findMatchMapByCurRootView(android.accessibilityservice.AccessibilityService p4, java.util.List p5, boolean p6)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        if ((p4 != null) && (com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.hasValidTarget(p5))) {
            android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(p4);
            if (v4_1 != null) {
                java.util.Iterator v5_1 = p5.iterator();
                while (v5_1.hasNext()) {
                    String v1_2 = ((String) v5_1.next());
                    if ((!android.text.TextUtils.isEmpty(v1_2)) && (!v0_1.containsKey(v1_2))) {
                        java.util.List v2_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findNodesByText(v4_1, v1_2, p6);
                        if ((v2_2 != null) && (!v2_2.isEmpty())) {
                            v0_1.put(v1_2, v2_2);
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public static android.view.accessibility.AccessibilityNodeInfo findNodeInfoByEachDesc(android.accessibilityservice.AccessibilityService p3, String p4)
    {
        if (p3 != null) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.eachTextNodeInfoDesc(p3.getRootInActiveWindow(), p4);
        } else {
            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, "findNodeInfoByEachDesc mService is null");
            return 0;
        }
    }

    private static java.util.List findNodesByText(android.view.accessibility.AccessibilityNodeInfo p3, String p4, boolean p5)
    {
        try {
            java.util.Iterator v3_1 = p3.findAccessibilityNodeInfosByText(p4);
        } catch (java.util.Iterator v3_3) {
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("findNodesByText e: ");
            v5_2.append(v3_3);
            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v5_2.toString());
            return new java.util.ArrayList();
        }
        if (v3_1 != null) {
            if (!v3_1.isEmpty()) {
                java.util.ArrayList v0_3 = new java.util.ArrayList(v3_1.size());
                java.util.Iterator v3_2 = v3_1.iterator();
                while (v3_2.hasNext()) {
                    android.view.accessibility.AccessibilityNodeInfo v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v3_2.next());
                    if (v1_2 != null) {
                        boolean v2_0;
                        if (p5 == null) {
                            v2_0 = v1_2.getText();
                        } else {
                            v2_0 = v1_2.getContentDescription();
                        }
                        if ((v2_0) && (v2_0.toString().contains(p4))) {
                            v0_3.add(v1_2);
                        }
                    } else {
                    }
                }
                return v0_3;
            } else {
            }
        }
        return new java.util.ArrayList();
    }

    public static android.view.accessibility.AccessibilityNodeInfo getChild(android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, int p4)
    {
        if ((p2 != null) && (p3 != null)) {
            try {
                return p3.getChild(p4);
            } catch (String v2_3) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("getChild e:");
                v4_2.append(v2_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_2.toString());
            }
        }
        return 0;
    }

    public static java.util.Map getMatchAllDescListByCurRootView(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findMatchMapByCurRootView(p1, p2, 1);
    }

    public static java.util.Map getMatchAllDescListByEachInfo(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchListByEachInfo(p1, p2, 1);
    }

    public static java.util.Map getMatchAllTextListByCurRootView(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findMatchMapByCurRootView(p1, p2, 0);
    }

    public static java.util.Map getMatchAllTextListByEachInfo(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getMatchListByEachInfo(p1, p2, 0);
    }

    public static java.util.List getMatchDescListByCurRootView(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findMatchListByCurRootView(p1, p2, 1);
    }

    public static java.util.List getMatchDescListByEachInfo(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findFirstMatchListByEachInfo(p1, p2, 1);
    }

    public static java.util.Map getMatchListByEachInfo(android.accessibilityservice.AccessibilityService p6, java.util.List p7, boolean p8)
    {
        java.util.LinkedHashMap v3_1 = new java.util.LinkedHashMap();
        if ((p6 != 0) && ((p7 != null) && (!p7.isEmpty()))) {
            android.view.accessibility.AccessibilityNodeInfo v0_3 = p7.iterator();
            while (v0_3.hasNext()) {
                java.util.List v1_3 = ((String) v0_3.next());
                if ((!android.text.TextUtils.isEmpty(v1_3)) && (!v3_1.containsKey(v1_3))) {
                    v3_1.put(v1_3, new java.util.ArrayList());
                }
            }
            if (!v3_1.isEmpty()) {
                android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.getRootInActiveWindow(p6);
                if (v0_1 != null) {
                    int[] v5 = new int[1];
                    com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.collectMatchList(v0_1, p7, p8, v3_1, 0, v5);
                }
            }
        }
        return v3_1;
    }

    public static java.util.List getMatchTextListByCurRootView(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findMatchListByCurRootView(p1, p2, 0);
    }

    public static java.util.List getMatchTextListByEachInfo(android.accessibilityservice.AccessibilityService p1, java.util.List p2)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.findFirstMatchListByEachInfo(p1, p2, 0);
    }

    public static android.view.accessibility.AccessibilityNodeInfo getParent(android.accessibilityservice.AccessibilityService p3, android.view.accessibility.AccessibilityNodeInfo p4)
    {
        if ((p3 != null) && (p4 != null)) {
            try {
                return p4.getParent();
            } catch (String v3_3) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("getParent e:");
                v1_1.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v1_1.toString());
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow(android.accessibilityservice.AccessibilityService p4)
    {
        if (p4 != null) {
            try {
                return p4.getRootInActiveWindow();
            } catch (String v4_3) {
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("getRootInActiveWindow e:");
                v2_1.append(v4_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindow(android.accessibilityservice.AccessibilityService p3, android.view.accessibility.AccessibilityNodeInfo p4)
    {
        if ((p3 != null) && (p4 != null)) {
            try {
                return p4.getWindow();
            } catch (String v3_3) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("getWindow e:");
                v1_1.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v1_1.toString());
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityWindowInfo p3, int p4)
    {
        if ((p2 != null) && (p3 != null)) {
            try {
                return p3.getChild(p4);
            } catch (String v2_3) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("getWindowChild e:");
                v4_2.append(v2_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_2.toString());
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.accessibilityservice.AccessibilityService p3, android.view.accessibility.AccessibilityWindowInfo p4)
    {
        if ((p3 != null) && (p4 != null)) {
            try {
                return p4.getParent();
            } catch (String v3_3) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("getWindowParent e:");
                v1_1.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v1_1.toString());
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.accessibilityservice.AccessibilityService p3, android.view.accessibility.AccessibilityWindowInfo p4)
    {
        if ((p3 != null) && (p4 != null)) {
            try {
                return p4.getRoot();
            } catch (String v3_3) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("getWindowRoot e:");
                v1_1.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v1_1.toString());
            }
        }
        return 0;
    }

    public static java.util.List getWindows(android.accessibilityservice.AccessibilityService p4)
    {
        if (p4 != null) {
            try {
                return p4.getWindows();
            } catch (String v4_3) {
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("getWindows e:");
                v2_1.append(v4_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static boolean hasValidTarget(java.util.List p2)
    {
        if ((p2 != 0) && (!p2.isEmpty())) {
            int v2_2 = p2.iterator();
            while (v2_2.hasNext()) {
                if (!android.text.TextUtils.isEmpty(((String) v2_2.next()))) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public static boolean performAction(android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, int p4)
    {
        if ((p2 != null) && (p3 != null)) {
            try {
                return p3.performAction(p4);
            } catch (String v2_3) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("performAction e:");
                v4_2.append(v2_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v4_2.toString());
            }
        }
        return 0;
    }

    public static boolean performAction(android.accessibilityservice.AccessibilityService p1, android.view.accessibility.AccessibilityNodeInfo p2, int p3, android.os.Bundle p4)
    {
        if ((p1 != null) && (p2 != null)) {
            try {
                return p2.performAction(p3, p4);
            } catch (String v1_3) {
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("performAction e:");
                v3_2.append(v1_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v3_2.toString());
            }
        }
        return 0;
    }

    public static boolean performGlobalAction(android.accessibilityservice.AccessibilityService p3, int p4)
    {
        if (p3 != null) {
            try {
                return p3.performGlobalAction(p4);
            } catch (String v3_3) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("performGlobalAction e:");
                v1_1.append(v3_3);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.TAG, v1_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }
}
