package com.yunke.dispatcher.api.assist.wrapper;
public class AssistCallWrapper {
    public static final long GESTURE_TIME_OUT = 2000;
    public static final long MATCH_TIME_OUT = 3000;
    private static final String TAG = "AssistCallWrapper";
    public static final long TIME_OUT = 500;
    public static final long WX_CHAT_BOX_TIME_OUT = 3000;
    private static final java.util.Map sAccessibilityNodeMap;
    private static final java.util.Map sAccessibilityNodesMap;
    private static final java.util.Map sAccessibilityWindowMap;
    private static final java.util.Map sAccessibilityWindowsMap;
    private static final java.util.Map sActionResultMap;
    private static final java.util.Map sNodeMapMap;
    private static final java.util.Map sVersionMap;
    private static final java.util.Map sWxChatBoxMap;

    static AssistCallWrapper()
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowsMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sNodeMapMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sWxChatBoxMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sVersionMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public AssistCallWrapper()
    {
        return;
    }

    public static synthetic void a(android.accessibilityservice.AccessibilityService$GestureResultCallback p0, android.accessibilityservice.GestureDescription p1, Boolean p2)
    {
        if ((p2) && (p2.booleanValue())) {
            p0.onCompleted(p1);
            return;
        } else {
            p0.onCancelled(p1);
            return;
        }
    }

    public static void actionCancel(android.os.Messenger p5, String p6)
    {
        if ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p5)) && (!android.text.TextUtils.isEmpty(p6))) {
            try {
                String v1_3 = android.os.Message.obtain();
                android.os.Bundle v2_0 = new android.os.Bundle();
                v2_0.putString("EXTRA_PACKAGE", com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageName());
                v2_0.putString("EXTRA_KEY", p6);
                v2_0.putString("EXTRA_METHOD", "METHOD_CANCEL");
                v1_3.setData(v2_0);
                p5.send(v1_3);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", "actionCancel end");
                return;
            } catch (String v5_2) {
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("actionCancel e: ");
                v6_3.append(v5_2);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v6_3.toString());
            }
        }
        return;
    }

    private static boolean completeTask(java.util.Map p0, String p1, Object p2)
    {
        int v0_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) p0.get(p1));
        if (v0_2 != 0) {
            int v0_3 = v0_2.getListener();
            if (v0_3 != 0) {
                v0_3.onGetData(p2);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean dispatchGesture(android.os.Messenger p8, int p9, int p10)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p8)) {
            android.os.Bundle v5 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("dispatchGesture");
            v5.putInt("EXTRA_INT", p9);
            v5.putInt("EXTRA_INT_2", p10);
            int v8_2 = ((Boolean) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p8, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, v5, 2000).getData());
            if ((v8_2 == 0) || (!v8_2.booleanValue())) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean dispatchGesture(android.os.Messenger p3, android.accessibilityservice.GestureDescription p4, android.accessibilityservice.AccessibilityService$GestureResultCallback p5)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("dispatchGestureDescription");
            v0_2.putParcelable("EXTRA_DATA", com.yunke.dispatcher.api.assist.model.IGestureDescription.fromAndroid(p4));
            return new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, v0_2).aSync(new com.yunke.dispatcher.api.assist.wrapper.b(p5, p4));
        } else {
            return 0;
        }
    }

    public static java.util.ArrayList findAccessibilityNodeInfosByText(android.os.Messenger p2, android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p2)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("findAccessibilityNodeInfosByText");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p3));
            v0_2.putString("EXTRA_STRING", p4);
            return ((java.util.ArrayList) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p2, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static java.util.ArrayList findAccessibilityNodeInfosByViewId(android.os.Messenger p2, android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p2)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("findAccessibilityNodeInfosByViewId");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p3));
            v0_2.putString("EXTRA_STRING", p4);
            return ((java.util.ArrayList) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p2, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    private static android.os.Bundle getBundleMethod(String p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("EXTRA_PACKAGE", com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageName());
        v0_1.putString("EXTRA_METHOD", p3);
        return v0_1;
    }

    public static android.view.accessibility.AccessibilityNodeInfo getChild(android.os.Messenger p2, android.view.accessibility.AccessibilityNodeInfo p3, int p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p2)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getChild");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p3));
            v0_2.putInt("EXTRA_INT", p4);
            return ((android.view.accessibility.AccessibilityNodeInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p2, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static java.util.Map getMatchAllDescListByCurRootView(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchMap(p1, "getMatchAllDescListByCurRootView", p2, p3);
    }

    public static java.util.Map getMatchAllDescListByCurRootView(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapMap(p1.getMatchAllDescListByCurRootView(p2, p3), p1);
            } catch (java.util.LinkedHashMap v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchAllDescListByCurRootView e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return new java.util.LinkedHashMap();
            }
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.Map getMatchAllDescListByEachInfo(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchMap(p1, "getMatchAllDescListByEachInfo", p2, p3);
    }

    public static java.util.Map getMatchAllDescListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapMap(p1.getMatchAllDescListByEachInfo(p2, p3), p1);
            } catch (java.util.LinkedHashMap v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchAllDescListByEachInfo e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return new java.util.LinkedHashMap();
            }
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.Map getMatchAllTextListByCurRootView(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchMap(p1, "getMatchAllTextListByCurRootView", p2, p3);
    }

    public static java.util.Map getMatchAllTextListByCurRootView(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapMap(p1.getMatchAllTextListByCurRootView(p2, p3), p1);
            } catch (java.util.LinkedHashMap v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchAllTextListByCurRootView e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return new java.util.LinkedHashMap();
            }
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.Map getMatchAllTextListByEachInfo(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchMap(p1, "getMatchAllTextListByEachInfo", p2, p3);
    }

    public static java.util.Map getMatchAllTextListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapMap(p1.getMatchAllTextListByEachInfo(p2, p3), p1);
            } catch (java.util.LinkedHashMap v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchAllTextListByEachInfo e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return new java.util.LinkedHashMap();
            }
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.ArrayList getMatchDescListByCurRootView(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getNodeList(p1, "getMatchDescListByCurRootView", p2, p3);
    }

    public static java.util.List getMatchDescListByCurRootView(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(p1.getMatchDescListByCurRootView(p2, p3), p1);
            } catch (java.util.List v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchDescListByCurRootView e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return java.util.Collections.EMPTY_LIST;
            }
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static java.util.ArrayList getMatchDescListByEachInfo(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getNodeList(p1, "getMatchDescListByEachInfo", p2, p3);
    }

    public static java.util.List getMatchDescListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(p1.getMatchDescListByEachInfo(p2, p3), p1);
            } catch (java.util.List v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchDescListByEachInfo e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return java.util.Collections.EMPTY_LIST;
            }
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static java.util.Map getMatchListByEachInfo(android.os.Messenger p2, java.util.List p3, boolean p4)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchListByEachInfo(p2, p3, p4, 3000);
    }

    public static java.util.Map getMatchListByEachInfo(android.os.Messenger p7, java.util.List p8, boolean p9, long p10)
    {
        if ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p7)) && ((p8 != 0) && (!p8.isEmpty()))) {
            android.os.Bundle v4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getMatchListByEachInfo");
            v4.putStringArrayList("EXTRA_STRING_LIST", new java.util.ArrayList(p8));
            v4.putInt("EXTRA_INT", p9);
            if (p10 <= 0) {
                p10 = 3000;
            }
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.parseMatchList(((android.os.Bundle) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p7, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sNodeMapMap, v4, p10).getData()));
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.Map getMatchListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p2, java.util.List p3, boolean p4)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchListByEachInfo(p2, p3, p4, 3000);
    }

    public static java.util.Map getMatchListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p2, java.util.List p3, boolean p4, long p5)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        if ((p2 != null) && ((p3 != null) && (!p3.isEmpty()))) {
            try {
                java.util.Iterator v3_6 = p2.getMatchListByEachInfo(p3, p4, p5);
            } catch (String v2_1) {
                java.util.Iterator v3_4 = new StringBuilder();
                v3_4.append("getMatchListByEachInfo e: ");
                v3_4.append(v2_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v3_4.toString());
            }
            if (v3_6 != null) {
                if (!v3_6.isEmpty()) {
                    java.util.Iterator v3_2 = v3_6.entrySet().iterator();
                    while (v3_2.hasNext()) {
                        java.util.List v4_4 = ((java.util.Map$Entry) v3_2.next());
                        v0_1.put(((String) v4_4.getKey()), com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(((java.util.List) v4_4.getValue()), p2));
                    }
                } else {
                }
            }
        }
        return v0_1;
    }

    private static java.util.Map getMatchMap(android.os.Messenger p7, String p8, java.util.List p9, long p10)
    {
        if ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p7)) && ((p9 != null) && (!p9.isEmpty()))) {
            android.os.Bundle v4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod(p8);
            v4.putStringArrayList("EXTRA_STRING_LIST", new java.util.ArrayList(p9));
            if (p10 <= 0) {
                p10 = 3000;
            }
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.parseMatchList(((android.os.Bundle) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p7, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sNodeMapMap, v4, p10).getData()));
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public static java.util.ArrayList getMatchTextListByCurRootView(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getNodeList(p1, "getMatchTextListByCurRootView", p2, p3);
    }

    public static java.util.List getMatchTextListByCurRootView(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(p1.getMatchTextListByCurRootView(p2, p3), p1);
            } catch (java.util.List v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchTextListByCurRootView e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return java.util.Collections.EMPTY_LIST;
            }
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static java.util.ArrayList getMatchTextListByEachInfo(android.os.Messenger p1, java.util.List p2, long p3)
    {
        return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getNodeList(p1, "getMatchTextListByEachInfo", p2, p3);
    }

    public static java.util.List getMatchTextListByEachInfo(com.yunke.dispatcher.api.assist.api.IAssistManager p1, java.util.List p2, long p3)
    {
        if ((p1 != null) && ((p2 != null) && (!p2.isEmpty()))) {
            try {
                return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(p1.getMatchTextListByEachInfo(p2, p3), p1);
            } catch (java.util.List v1_1) {
                String v2_2 = new StringBuilder();
                v2_2.append("getMatchTextListByEachInfo e: ");
                v2_2.append(v1_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
                return java.util.Collections.EMPTY_LIST;
            }
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    private static java.util.ArrayList getNodeList(android.os.Messenger p7, String p8, java.util.List p9, long p10)
    {
        if ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p7)) && ((p9 != null) && (!p9.isEmpty()))) {
            android.os.Bundle v4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod(p8);
            v4.putStringArrayList("EXTRA_STRING_LIST", new java.util.ArrayList(p9));
            if (p10 <= 0) {
                p10 = 3000;
            }
            java.util.ArrayList v7_2 = ((java.util.ArrayList) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p7, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap, v4, p10).getData());
            if (v7_2 == null) {
                v7_2 = new java.util.ArrayList();
            }
            return v7_2;
        } else {
            return new java.util.ArrayList();
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo getParent(android.os.Messenger p2, android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p2)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getParent");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p3));
            return ((android.view.accessibility.AccessibilityNodeInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p2, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow(android.os.Messenger p3)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            return ((android.view.accessibility.AccessibilityNodeInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getRootInActiveWindow")).getData());
        } else {
            return 0;
        }
    }

    public static int getVersionCode(android.os.Messenger p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p4)) {
            int v4_2 = ((Integer) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p4, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sVersionMap, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getVersionCode")).getData());
            if (v4_2 != 0) {
                return v4_2.intValue();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindow(android.os.Messenger p2, android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p2)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWindow");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p3));
            return ((android.view.accessibility.AccessibilityWindowInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p2, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.os.Messenger p3, android.view.accessibility.AccessibilityWindowInfo p4, int p5)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWindowChild");
            if (android.os.Build$VERSION.SDK_INT >= 30) {
                v0_2.putParcelable("EXTRA_DATA", com.yunke.dispatcher.api.assist.wrapper.a.a(p4));
            }
            v0_2.putInt("EXTRA_INT", p5);
            return ((android.view.accessibility.AccessibilityWindowInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.os.Messenger p3, android.view.accessibility.AccessibilityWindowInfo p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWindowParent");
            if (android.os.Build$VERSION.SDK_INT >= 30) {
                v0_2.putParcelable("EXTRA_DATA", com.yunke.dispatcher.api.assist.wrapper.a.a(p4));
            }
            return ((android.view.accessibility.AccessibilityWindowInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.os.Messenger p3, android.view.accessibility.AccessibilityWindowInfo p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWindowRoot");
            if (android.os.Build$VERSION.SDK_INT >= 30) {
                v0_2.putParcelable("EXTRA_DATA", com.yunke.dispatcher.api.assist.wrapper.a.a(p4));
            }
            return ((android.view.accessibility.AccessibilityNodeInfo) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap, v0_2).getData());
        } else {
            return 0;
        }
    }

    public static java.util.ArrayList getWindows(android.os.Messenger p3)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            return ((java.util.ArrayList) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowsMap, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWindows")).getData());
        } else {
            return 0;
        }
    }

    public static com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(android.os.Messenger p7, long p8)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p7)) {
            android.os.Bundle v4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWxChatBoxNow");
            v4.putLong("EXTRA_LONG", p8);
            if (p8 <= 0) {
                p8 = 3000;
            }
            com.yunke.dispatcher.api.wx.bean.WxChatBox v7_2 = ((com.yunke.dispatcher.api.wx.bean.WxChatBox) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p7, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sWxChatBoxMap, v4, p8).getData());
            if (v7_2 == null) {
                v7_2 = new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
            return v7_2;
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public static com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(android.os.Messenger p7, long p8, String p10)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p7)) {
            android.os.Bundle v4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("getWxChatBoxNowWithPkg");
            v4.putLong("EXTRA_LONG", p8);
            v4.putString("EXTRA_STRING", p10);
            if (p8 <= 0) {
                p8 = 3000;
            }
            com.yunke.dispatcher.api.wx.bean.WxChatBox v7_2 = ((com.yunke.dispatcher.api.wx.bean.WxChatBox) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p7, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sWxChatBoxMap, v4, p8).getData());
            if (v7_2 == null) {
                v7_2 = new com.yunke.dispatcher.api.wx.bean.WxChatBox();
            }
            return v7_2;
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public static void handleError(String p4, android.os.Bundle p5)
    {
        com.yunke.dispatcher.api.wx.bean.WxChatBox v0_5 = p5.getInt("EXTRA_RESULT_ERROR_CODE", 0);
        java.util.Map v5_17 = p5.getString("EXTRA_RESULT_ERROR_METHOD");
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("handleError code: ");
        v2_2.append(v0_5);
        v2_2.append(" method: ");
        v2_2.append(v5_17);
        com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v2_2.toString());
        if ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, p4, Boolean.FALSE)) && ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sVersionMap, p4, Integer.valueOf(0))) && ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sNodeMapMap, p4, new android.os.Bundle())) && ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap, p4, new java.util.ArrayList())) && ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap, p4, 0)) && ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap, p4, 0)) && (!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowsMap, p4, new java.util.ArrayList())))))))) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.completeTask(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sWxChatBoxMap, p4, new com.yunke.dispatcher.api.wx.bean.WxChatBox());
            return;
        } else {
            return;
        }
    }

    public static void handleFindNodeInfo(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodeMap.get(p1));
        if (v1_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = v1_2.getListener();
            if (v1_3 != null) {
                v1_3.onGetData(((android.view.accessibility.AccessibilityNodeInfo) p2.getParcelable("EXTRA_RESULT_DATA")));
                return;
            }
        }
        return;
    }

    public static void handleFindNodeInfos(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityNodesMap.get(p1));
        if (v1_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = v1_2.getListener();
            if (v1_3 != null) {
                java.util.ArrayList v2_2;
                java.util.ArrayList v2_1 = p2.getParcelableArrayList("EXTRA_RESULT_DATA_LIST");
                if (v2_1 != null) {
                    v2_2 = new java.util.ArrayList(v2_1);
                } else {
                    v2_2 = new java.util.ArrayList();
                }
                v1_3.onGetData(v2_2);
                return;
            }
        }
        return;
    }

    public static void handleFindNodeMap(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sNodeMapMap.get(p1));
        if ((v1_3 != null) && (p2 != null)) {
            v1_3.getListener().onGetData(p2.getBundle("EXTRA_RESULT_BUNDLE"));
        }
        return;
    }

    public static void handleFindWindowInfo(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowMap.get(p1));
        if (v1_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = v1_2.getListener();
            if (v1_3 != null) {
                v1_3.onGetData(((android.view.accessibility.AccessibilityWindowInfo) p2.getParcelable("EXTRA_RESULT_DATA")));
                return;
            }
        }
        return;
    }

    public static void handleFindWindowInfos(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sAccessibilityWindowsMap.get(p1));
        if (v1_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = v1_2.getListener();
            if (v1_3 != null) {
                java.util.ArrayList v2_2;
                java.util.ArrayList v2_1 = p2.getParcelableArrayList("EXTRA_RESULT_DATA_LIST");
                if (v2_1 != null) {
                    v2_2 = new java.util.ArrayList(v2_1);
                } else {
                    v2_2 = new java.util.ArrayList();
                }
                v1_3.onGetData(v2_2);
                return;
            }
        }
        return;
    }

    public static void handlePerformActionResult(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap.get(p1));
        if (v1_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = v1_2.getListener();
            if (v1_3 != null) {
                v1_3.onGetData(Boolean.valueOf(p2.getBoolean("EXTRA_RESULT_BOOL")));
                return;
            }
        }
        return;
    }

    public static void handleVersionCode(String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v2_2 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sVersionMap.get(p2));
        if (v2_2 != null) {
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v2_3 = v2_2.getListener();
            if (v2_3 != null) {
                v2_3.onGetData(Integer.valueOf(p3.getInt("EXTRA_VERSION_CODE", 0)));
                return;
            }
        }
        return;
    }

    public static void handleWxChatBox(String p1, android.os.Bundle p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_3 = ((com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync) com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sWxChatBoxMap.get(p1));
        if ((v1_3 != null) && (p2 != 0)) {
            int v2_2;
            p2.setClassLoader(com.yunke.dispatcher.api.wx.bean.WxChatBox.getClassLoader());
            int v2_1 = p2.getSerializable("EXTRA_RESULT_DATA");
            com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener v1_1 = v1_3.getListener();
            if (!(v2_1 instanceof com.yunke.dispatcher.api.wx.bean.WxChatBox)) {
                v2_2 = 0;
            } else {
                v2_2 = ((com.yunke.dispatcher.api.wx.bean.WxChatBox) v2_1);
            }
            v1_1.onGetData(v2_2);
        }
        return;
    }

    public static boolean isMessengerValid(android.os.Messenger p3)
    {
        try {
            if ((p3 != 0) && (p3.getBinder().pingBinder())) {
                return 1;
            }
        } catch (int v3_5) {
            String v1_2 = new StringBuilder();
            v1_2.append("isBinderAlive e: ");
            v1_2.append(v3_5);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v1_2.toString());
        }
        return 0;
    }

    private static java.util.Map parseMatchList(android.os.Bundle p5)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        if (p5 != null) {
            java.util.ArrayList v1_1 = p5.getStringArrayList("EXTRA_STRING_LIST");
            if (v1_1 != null) {
                int v2 = 0;
                while (v2 < v1_1.size()) {
                    java.util.ArrayList v3_1 = new StringBuilder();
                    v3_1.append("NODE_MAP_ITEM_");
                    v3_1.append(v2);
                    java.util.ArrayList v3_3 = p5.getParcelableArrayList(v3_1.toString());
                    String v4_2 = ((String) v1_1.get(v2));
                    if (v3_3 == null) {
                        v3_3 = new java.util.ArrayList();
                    }
                    v0_1.put(v4_2, v3_3);
                    v2++;
                }
            }
        }
        return v0_1;
    }

    public static boolean performAction(android.os.Messenger p3, android.view.accessibility.AccessibilityNodeInfo p4, int p5)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("performAction");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p4));
            v0_2.putInt("EXTRA_INT", p5);
            int v3_2 = ((Boolean) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, v0_2).getData());
            if ((v3_2 == 0) || (!v3_2.booleanValue())) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean performAction(android.os.Messenger p3, android.view.accessibility.AccessibilityNodeInfo p4, int p5, android.os.Bundle p6)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("performAction");
            v0_2.putParcelable("EXTRA_DATA", android.view.accessibility.AccessibilityNodeInfo.obtain(p4));
            v0_2.putInt("EXTRA_INT", p5);
            v0_2.putBundle("EXTRA_BUNDLE", p6);
            int v3_2 = ((Boolean) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, v0_2).getData());
            if ((v3_2 == 0) || (!v3_2.booleanValue())) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean performGlobalAction(android.os.Messenger p3, int p4)
    {
        if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(p3)) {
            android.os.Bundle v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getBundleMethod("performGlobalAction");
            v0_2.putInt("EXTRA_INT", p4);
            int v3_2 = ((Boolean) new com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync(p3, com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.sActionResultMap, v0_2).getData());
            if ((v3_2 == 0) || (!v3_2.booleanValue())) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static android.os.Bundle register(android.os.Messenger p7)
    {
        try {
            String v0_0 = com.yunke.dispatcher.api.base.AppEnv.getAppContext();
            android.os.Bundle v6_1 = new android.os.Bundle();
            v6_1.putString("EXTRA_PACKAGE", v0_0.getPackageName());
            v6_1.putParcelable("EXTRA_MESSENGER", p7);
            return com.yunke.dispatcher.api.manager.ProviderCallManager.getInstance().callUnstableProvider(v0_0.getContentResolver(), "com.yun.access.assist.provider", "register_observer", 0, v6_1);
        } catch (String v0_1) {
            int v7_2 = v0_1;
            String v0_3 = new StringBuilder();
            v0_3.append("register error: ");
            v0_3.append(v7_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v0_3.toString());
            return 0;
        }
    }

    public static boolean unregister()
    {
        android.os.Bundle v8_1 = new android.os.Bundle();
        v8_1.putString("EXTRA_PACKAGE", com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageName());
        String v0_1 = com.yunke.dispatcher.api.manager.ProviderCallManager.getInstance().callUnstableProvider(com.yunke.dispatcher.api.base.AppEnv.getAppContext().getContentResolver(), "com.yun.access.assist.provider", "unregister_observer", 0, v8_1);
        if (v0_1 != null) {
            String v0_2 = v0_1.getBoolean("EXTRA_RESULT_BOOL", 0);
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("unregister isSuccess: ");
            v3_3.append(v0_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v3_3.toString());
            return v0_2;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", "unregister result is null");
            return 0;
        }
    }

    private static java.util.Map wrapMap(java.util.Map p3, com.yunke.dispatcher.api.assist.api.IAssistManager p4)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.Iterator v3_2 = p3.entrySet().iterator();
            while (v3_2.hasNext()) {
                java.util.List v1_2 = ((java.util.Map$Entry) v3_2.next());
                v0_1.put(((String) v1_2.getKey()), com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.wrapNodes(((java.util.List) v1_2.getValue()), p4));
            }
        }
        return v0_1;
    }

    private static java.util.List wrapNodes(java.util.List p3, com.yunke.dispatcher.api.assist.api.IAssistManager p4)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.ArrayList v0_2 = new java.util.ArrayList(p3.size());
            java.util.Iterator v3_2 = p3.iterator();
            while (v3_2.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v3_2.next());
                if (v1_2 != null) {
                    com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo v2_1 = new com.yunke.dispatcher.api.assist.api.YAccessibilityNodeInfo(v1_2);
                    v2_1.setAssistManagerService(p4);
                    v0_2.add(v2_1);
                }
            }
            return v0_2;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }
}
