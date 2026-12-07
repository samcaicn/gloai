package com.yunke.dispatcher.manager;
public class AssistProviderManager implements android.os.Handler$Callback {
    private static final String TAG = "AssistProviderManager";
    private static volatile com.yunke.dispatcher.manager.AssistProviderManager sInstance;
    private final android.os.Handler mEventHandler;
    private final android.os.Handler mMessagerHandler;
    private final java.util.Map mPackageMessengers;
    private final android.os.Messenger mServiceMessenger;
    private final java.util.Set sActionSet;

    private AssistProviderManager()
    {
        this.mPackageMessengers = new android.util.ArrayMap();
        this.sActionSet = new java.util.concurrent.CopyOnWriteArraySet();
        this.mEventHandler = com.yunke.dispatcher.api.manager.Scheduler.getEventHandler();
        android.os.Messenger v0_2 = new android.os.HandlerThread("AssistProviderManager");
        v0_2.start();
        android.os.Handler v1_2 = new android.os.Handler(v0_2.getLooper(), this);
        this.mMessagerHandler = v1_2;
        this.mServiceMessenger = new android.os.Messenger(v1_2);
        return;
    }

    public static synthetic void a(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().dispatchGesture(p1, p2, p3);
        return;
    }

    public static synthetic void b(String p1, String p2, android.os.Bundle p3, String p4)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().handleMatchByCurRootView(p1, p2, p3, p4);
        return;
    }

    public static synthetic void c(String p1, String p2)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getRootInActiveWindow(p1, p2);
        return;
    }

    private static android.os.Bundle createBundle(String p2, int p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("EXTRA_RESULT_STRING_KEY", p2);
        v0_1.putInt("EXTRA_RESULT_INT", p3);
        return v0_1;
    }

    public static synthetic void d(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWxChatBoxNowWithPkg(p1, p2, p3);
        return;
    }

    private void dispatchGesture(String p7, String p8, android.os.Bundle p9)
    {
        try {
            android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p8, 1007);
            String v2_2 = p9.getInt("EXTRA_INT");
            String v9_4 = p9.getInt("EXTRA_INT_2");
            boolean v3_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().dispatchGesture(v2_2, v9_4);
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("dispatchGesture isSuccess: ");
            v4_1.append(v3_2);
            v4_1.append(" centerX: ");
            v4_1.append(v2_2);
            v4_1.append(" centerY: ");
            v4_1.append(v9_4);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v4_1.toString());
            v1_1.putBoolean("EXTRA_RESULT_BOOL", v3_2);
            this.sendMessage(p7, p8, v1_1);
            return;
        } catch (String v7_1) {
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("dispatchGesture e: ");
            v8_2.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v8_2.toString());
            return;
        }
    }

    private void dispatchGestureDescription(String p5, String p6, android.os.Bundle p7)
    {
        long v1_2 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1007);
        p7.setClassLoader(com.yunke.dispatcher.api.assist.model.IGestureDescription.getClassLoader());
        String v7_2 = ((com.yunke.dispatcher.api.assist.model.IGestureDescription) p7.getParcelable("EXTRA_DATA"));
        if (v7_2 != null) {
            com.yunke.dispatcher.api.manager.AssistManager.get().getService().dispatchGesture(v7_2.toAndroid(), new com.yunke.dispatcher.manager.AssistProviderManager$1(this, v1_2, p5, p6), 0);
            this.mMessagerHandler.postDelayed(new com.yunke.dispatcher.manager.o(this, p6), 10000);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "dispatchGestureDescription gd is null");
            v1_2.putBoolean("EXTRA_RESULT_BOOL", 0);
            this.mMessagerHandler.post(new com.yunke.dispatcher.manager.n(this, p5, p6, v1_2));
            return;
        }
    }

    public static synthetic void e(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWindow(p1, p2, p3);
        return;
    }

    public static synthetic void f(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWxChatBoxNow(p1, p2, p3);
        return;
    }

    public static synthetic void g(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().performGlobalAction(p1, p2, p3);
        return;
    }

    public static com.yunke.dispatcher.manager.AssistProviderManager get()
    {
        if (com.yunke.dispatcher.manager.AssistProviderManager.sInstance == null) {
            if (com.yunke.dispatcher.manager.AssistProviderManager.sInstance == null) {
                com.yunke.dispatcher.manager.AssistProviderManager.sInstance = new com.yunke.dispatcher.manager.AssistProviderManager();
            }
        }
        return com.yunke.dispatcher.manager.AssistProviderManager.sInstance;
    }

    private void getAccessibilityNodeInfos(String p6, String p7, android.os.Bundle p8, String p9)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1003);
        String v2_1 = p8.getString("EXTRA_STRING");
        String v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) p8.getParcelable("EXTRA_DATA"));
        if (v8_1 != null) {
            java.util.List v3_1 = new java.util.ArrayList();
            if (!android.text.TextUtils.equals(p9, "findAccessibilityNodeInfosByText")) {
                if (android.text.TextUtils.equals(p9, "findAccessibilityNodeInfosByViewId")) {
                    v3_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().findAccessibilityNodeInfosByViewId(v8_1, v2_1);
                }
            } else {
                v3_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().findAccessibilityNodeInfosByText(v8_1, v2_1);
            }
            String v8_3 = new StringBuilder();
            v8_3.append("getAccessibilityNodeInfos nodeInfos: ");
            v8_3.append(v3_1);
            v8_3.append(" textOrId: ");
            v8_3.append(v2_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v8_3.toString());
            v1_1.putParcelableArrayList("EXTRA_RESULT_DATA_LIST", new java.util.ArrayList(v3_1));
            this.sendMessage(p6, p7, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getAccessibilityNodeInfos nodeInfo is null");
            this.sendMessage(p6, p7, v1_1);
            return;
        }
    }

    private void getChild(String p4, String p5, android.os.Bundle p6)
    {
        android.os.Bundle v0_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p5, 1002);
        String v1_3 = ((android.view.accessibility.AccessibilityNodeInfo) p6.getParcelable("EXTRA_DATA"));
        String v6_3 = p6.getInt("EXTRA_INT");
        if (v1_3 != null) {
            v0_1.putParcelable("EXTRA_RESULT_DATA", com.yunke.dispatcher.api.manager.AssistManager.get().getService().getChild(v1_3, v6_3));
            this.sendMessage(p4, p5, v0_1);
            return;
        } else {
            this.sendMessage(p4, p5, v0_1);
            return;
        }
    }

    private void getMatchListByEachInfo(String p7, String p8, android.os.Bundle p9)
    {
        try {
            String v1_3 = p9.getStringArrayList("EXTRA_STRING_LIST");
            int v2_0 = 0;
            String v3_0 = 1;
        } catch (String v7_1) {
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("getMatchListByEachInfo e: ");
            v8_2.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v8_2.toString());
            return;
        }
        if (p9.getInt("EXTRA_INT") != 1) {
            v3_0 = 0;
        } else {
        }
        java.util.Map v9_3 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getMatchListByEachInfo(v1_3, v3_0, 0);
        String v1_2 = new StringBuilder();
        v1_2.append("getMatchListByEachInfo size: ");
        if (v9_3 != null) {
            v2_0 = v9_3.size();
        } else {
        }
        v1_2.append(v2_0);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_2.toString());
        this.sendMatchMap(p7, p8, v9_3);
        return;
    }

    private void getParent(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1002);
        String v7_5 = ((android.view.accessibility.AccessibilityNodeInfo) p7.getParcelable("EXTRA_DATA"));
        if (v7_5 != null) {
            String v7_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getParent(v7_5);
            String v2_3 = new StringBuilder();
            v2_3.append("getParent result: ");
            v2_3.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_3.toString());
            v1_1.putParcelable("EXTRA_RESULT_DATA", v7_1);
            this.sendMessage(p5, p6, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getParent nodeInfo is null");
            this.sendMessage(p5, p6, v1_1);
            return;
        }
    }

    private void getRootInActiveWindow(String p6, String p7)
    {
        try {
            String v1_2 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1002);
            android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getRootInActiveWindow();
            String v3_1 = new StringBuilder();
            v3_1.append("handleRootInActiveWindow nodeInfo: ");
            v3_1.append(v2_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v3_1.toString());
            v1_2.putParcelable("EXTRA_RESULT_DATA", v2_2);
            this.sendMessage(p6, p7, v1_2);
            return;
        } catch (String v6_1) {
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("handleRootInActiveWindow throwable: ");
            v7_2.append(v6_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v7_2.toString());
            return;
        }
    }

    private void getVersionCode(String p6, String p7)
    {
        try {
            String v1_2 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1010);
            int v2_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getVersionCode();
            String v3_1 = new StringBuilder();
            v3_1.append("getVersionCode: ");
            v3_1.append(v2_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v3_1.toString());
            v1_2.putInt("EXTRA_VERSION_CODE", v2_2);
            this.sendMessage(p6, p7, v1_2);
            return;
        } catch (String v6_1) {
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("getVersionCode e: ");
            v7_2.append(v6_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v7_2.toString());
            return;
        }
    }

    private void getWindow(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1005);
        String v7_5 = ((android.view.accessibility.AccessibilityNodeInfo) p7.getParcelable("EXTRA_DATA"));
        if (v7_5 != null) {
            String v7_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWindow(v7_5);
            String v2_3 = new StringBuilder();
            v2_3.append("getWindow result: ");
            v2_3.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_3.toString());
            v1_1.putParcelable("EXTRA_RESULT_DATA", v7_1);
            this.sendMessage(p5, p6, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getWindow nodeInfo is null");
            this.sendMessage(p5, p6, v1_1);
            return;
        }
    }

    private void getWindowChild(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1005);
        String v2_6 = ((android.view.accessibility.AccessibilityWindowInfo) p7.getParcelable("EXTRA_DATA"));
        String v7_1 = p7.getInt("EXTRA_INT");
        if (v2_6 != null) {
            String v7_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWindowChild(v2_6, v7_1);
            String v2_1 = new StringBuilder();
            v2_1.append("getWindowChild result: ");
            v2_1.append(v7_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_1.toString());
            v1_1.putParcelable("EXTRA_RESULT_DATA", v7_2);
            this.sendMessage(p5, p6, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getWindowChild windowInfo is null");
            this.sendMessage(p5, p6, v1_1);
            return;
        }
    }

    private void getWindowParent(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1005);
        String v7_5 = ((android.view.accessibility.AccessibilityWindowInfo) p7.getParcelable("EXTRA_DATA"));
        if (v7_5 != null) {
            String v7_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWindowParent(v7_5);
            String v2_3 = new StringBuilder();
            v2_3.append("getWindowParent result: ");
            v2_3.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_3.toString());
            v1_1.putParcelable("EXTRA_RESULT_DATA", v7_1);
            this.sendMessage(p5, p6, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getWindowParent windowInfo is null");
            this.sendMessage(p5, p6, v1_1);
            return;
        }
    }

    private void getWindowRoot(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1002);
        String v7_5 = ((android.view.accessibility.AccessibilityWindowInfo) p7.getParcelable("EXTRA_DATA"));
        if (v7_5 != null) {
            String v7_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWindowRoot(v7_5);
            String v2_3 = new StringBuilder();
            v2_3.append("getWindowRoot result: ");
            v2_3.append(v7_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_3.toString());
            v1_1.putParcelable("EXTRA_RESULT_DATA", v7_1);
            this.sendMessage(p5, p6, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "getWindowRoot windowInfo is null");
            this.sendMessage(p5, p6, v1_1);
            return;
        }
    }

    private void getWindows(String p6, String p7)
    {
        java.util.ArrayList v2_0;
        String v1_2 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1006);
        java.util.ArrayList v2_4 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWindows();
        String v3_1 = new StringBuilder();
        v3_1.append("getWindows windowInfos: ");
        v3_1.append(v2_4);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v3_1.toString());
        if (v2_4 != null) {
            v2_0 = new java.util.ArrayList(v2_4);
        } else {
            v2_0 = new java.util.ArrayList();
        }
        v1_2.putParcelableArrayList("EXTRA_RESULT_DATA_LIST", v2_0);
        this.sendMessage(p6, p7, v1_2);
        return;
    }

    private void getWxChatBoxNow(String p5, String p6, android.os.Bundle p7)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1009);
        String v7_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWxChatBoxNow(p7.getLong("EXTRA_LONG"));
        if (v7_2 == null) {
            v7_2 = new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
        String v2_1 = new StringBuilder();
        v2_1.append("getWxChatBoxNow size: ");
        v2_1.append(v7_2.getWxChatMessages().size());
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_1.toString());
        v1_1.putSerializable("EXTRA_RESULT_DATA", v7_2);
        this.sendMessage(p5, p6, v1_1);
        return;
    }

    private void getWxChatBoxNowWithPkg(String p6, String p7, android.os.Bundle p8)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1009);
        String v8_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().getWxChatBoxNow(p8.getLong("EXTRA_LONG"), p8.getString("EXTRA_STRING"));
        if (v8_1 == null) {
            v8_1 = new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
        String v2_1 = new StringBuilder();
        v2_1.append("getWxChatBoxNowWithPkg size: ");
        v2_1.append(v8_1.getWxChatMessages().size());
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_1.toString());
        v1_1.putSerializable("EXTRA_RESULT_DATA", v8_1);
        this.sendMessage(p6, p7, v1_1);
        return;
    }

    public static synthetic void h(com.yunke.dispatcher.manager.AssistProviderManager p0, android.view.accessibility.AccessibilityEvent p1)
    {
        p0.sendNotifyEvent(p1);
        return;
    }

    private void handleMatchByCurRootView(String p9, String p10, android.os.Bundle p11, String p12)
    {
        int v12_2;
        java.util.List v11_1 = p11.getStringArrayList("EXTRA_STRING_LIST");
        com.yunke.dispatcher.api.assist.api.IAssistManager v1_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService();
        String v2_7 = new StringBuilder();
        v2_7.append("handleMatchByCurRootView method: ");
        v2_7.append(p12);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_7.toString());
        switch (p12.hashCode()) {
            case -2111117905:
                if (!p12.equals("getMatchAllDescListByCurRootView")) {
                    v12_2 = -1;
                    if (v12_2 == 0) {
                        this.sendMatchMap(p9, p10, v1_2.getMatchAllDescListByCurRootView(v11_1, 0));
                        return;
                    } else {
                        if (v12_2 == 1) {
                            this.sendMatchMap(p9, p10, v1_2.getMatchAllTextListByCurRootView(v11_1, 0));
                            return;
                        } else {
                            if (v12_2 == 2) {
                                this.sendNodeList(p9, p10, v1_2.getMatchDescListByCurRootView(v11_1, 0));
                                return;
                            } else {
                                if (v12_2 == 3) {
                                    this.sendNodeList(p9, p10, v1_2.getMatchTextListByCurRootView(v11_1, 0));
                                    return;
                                } else {
                                }
                            }
                        }
                    }
                } else {
                    v12_2 = 0;
                }
            case -1306792522:
                if (!p12.equals("getMatchTextListByCurRootView")) {
                } else {
                    v12_2 = 3;
                }
                break;
            case -695686958:
                if (!p12.equals("getMatchDescListByCurRootView")) {
                } else {
                    v12_2 = 2;
                }
                break;
            case 1572743827:
                if (!p12.equals("getMatchAllTextListByCurRootView")) {
                } else {
                    v12_2 = 1;
                }
                break;
            default:
        }
        return;
    }

    private void handleMatchByEachInfo(String p9, String p10, android.os.Bundle p11, String p12)
    {
        int v12_2;
        java.util.List v11_1 = p11.getStringArrayList("EXTRA_STRING_LIST");
        com.yunke.dispatcher.api.assist.api.IAssistManager v1_2 = com.yunke.dispatcher.api.manager.AssistManager.get().getService();
        String v2_7 = new StringBuilder();
        v2_7.append("handleMatchByEachInfo method: ");
        v2_7.append(p12);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_7.toString());
        switch (p12.hashCode()) {
            case -1818537984:
                if (!p12.equals("getMatchTextListByEachInfo")) {
                    v12_2 = -1;
                    if (v12_2 == 0) {
                        this.sendMatchMap(p9, p10, v1_2.getMatchAllDescListByEachInfo(v11_1, 0));
                        return;
                    } else {
                        if (v12_2 == 1) {
                            this.sendMatchMap(p9, p10, v1_2.getMatchAllTextListByEachInfo(v11_1, 0));
                            return;
                        } else {
                            if (v12_2 == 2) {
                                this.sendNodeList(p9, p10, v1_2.getMatchDescListByEachInfo(v11_1, 0));
                                return;
                            } else {
                                if (v12_2 == 3) {
                                    this.sendNodeList(p9, p10, v1_2.getMatchTextListByEachInfo(v11_1, 0));
                                    return;
                                } else {
                                }
                            }
                        }
                    }
                } else {
                    v12_2 = 3;
                }
            case -739473341:
                if (!p12.equals("getMatchAllTextListByEachInfo")) {
                } else {
                    v12_2 = 1;
                }
                break;
            case -351155612:
                if (!p12.equals("getMatchDescListByEachInfo")) {
                } else {
                    v12_2 = 2;
                }
                break;
            case 727909031:
                if (!p12.equals("getMatchAllDescListByEachInfo")) {
                } else {
                    v12_2 = 0;
                }
                break;
            default:
        }
        return;
    }

    public static synthetic void i(String p1, String p2, android.os.Bundle p3, String p4)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().handleMatchByEachInfo(p1, p2, p3, p4);
        return;
    }

    public static synthetic void j(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().performAction(p1, p2, p3);
        return;
    }

    public static synthetic void k(String p1, String p2)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getVersionCode(p1, p2);
        return;
    }

    public static synthetic void l(com.yunke.dispatcher.manager.AssistProviderManager p0, String p1, String p2, android.os.Bundle p3)
    {
        p0.sendMessage(p1, p2, p3);
        return;
    }

    public static synthetic void m(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getMatchListByEachInfo(p1, p2, p3);
        return;
    }

    public static synthetic void n(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getParent(p1, p2, p3);
        return;
    }

    public static synthetic void o(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWindowChild(p1, p2, p3);
        return;
    }

    public static synthetic void p(String p1, String p2)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWindows(p1, p2);
        return;
    }

    private void performAction(String p6, String p7, android.os.Bundle p8)
    {
        android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1007);
        String v2_6 = ((android.view.accessibility.AccessibilityNodeInfo) p8.getParcelable("EXTRA_DATA"));
        int v3_0 = p8.getInt("EXTRA_INT");
        boolean v8_1 = p8.getBundle("EXTRA_BUNDLE");
        if (v2_6 != null) {
            boolean v8_4;
            if (!v8_1) {
                v8_4 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().performAction(v2_6, v3_0);
            } else {
                v8_4 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().performAction(v2_6, v3_0, v8_1);
            }
            String v2_1 = new StringBuilder();
            v2_1.append("performAction isSuccess: ");
            v2_1.append(v8_4);
            v2_1.append(" action: ");
            v2_1.append(v3_0);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_1.toString());
            v1_1.putBoolean("EXTRA_RESULT_BOOL", v8_4);
            this.sendMessage(p6, p7, v1_1);
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "performAction nodeInfo is null");
            this.sendMessage(p6, p7, v1_1);
            return;
        }
    }

    private void performGlobalAction(String p6, String p7, android.os.Bundle p8)
    {
        try {
            android.os.Bundle v1_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p7, 1007);
            String v8_4 = p8.getInt("EXTRA_INT");
            boolean v2_1 = com.yunke.dispatcher.api.manager.AssistManager.get().getService().performGlobalAction(v8_4);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("performGlobalAction isSuccess: ");
            v3_1.append(v2_1);
            v3_1.append(" action: ");
            v3_1.append(v8_4);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v3_1.toString());
            v1_1.putBoolean("EXTRA_RESULT_BOOL", v2_1);
            this.sendMessage(p6, p7, v1_1);
            return;
        } catch (String v6_1) {
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("performGlobalAction e: ");
            v7_2.append(v6_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v7_2.toString());
            return;
        }
    }

    private void printInfo()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("current keySet: ");
        String v1_4 = this.mPackageMessengers.keySet().iterator();
        while (v1_4.hasNext()) {
            v0_1.append(((String) v1_4.next()));
            v0_1.append(" ");
        }
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v0_1.toString());
        return;
    }

    public static synthetic void q(com.yunke.dispatcher.manager.AssistProviderManager p0, String p1)
    {
        p0.sActionSet.remove(p1);
        return;
    }

    public static synthetic void r(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWindowRoot(p1, p2, p3);
        return;
    }

    public static synthetic void s(String p1, String p2, android.os.Bundle p3, String p4)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getAccessibilityNodeInfos(p1, p2, p3, p4);
        return;
    }

    private void sendError(String p5, String p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            android.os.Bundle v1_2 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p6, 1011);
            v1_2.putInt("EXTRA_RESULT_ERROR_CODE", 1);
            v1_2.putString("EXTRA_RESULT_ERROR_METHOD", p7);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("sendError method: ");
            v2_2.append(p7);
            v2_2.append(" key: ");
            v2_2.append(p6);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_2.toString());
            this.sendMessage(p5, p6, v1_2);
            return;
        } else {
            String v5_2 = new StringBuilder();
            v5_2.append("sendError key is empty method: ");
            v5_2.append(p7);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v5_2.toString());
            return;
        }
    }

    private void sendMatchMap(String p8, String p9, java.util.Map p10)
    {
        android.os.Bundle v0_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p9, 1008);
        android.os.Bundle v1_1 = new android.os.Bundle();
        if ((p10 != null) && (!p10.isEmpty())) {
            java.util.ArrayList v2_0 = new java.util.ArrayList(p10.keySet());
            v1_1.putStringArrayList("EXTRA_STRING_LIST", v2_0);
            int v3_2 = 0;
            while (v3_2 < v2_0.size()) {
                java.util.ArrayList v4_3 = ((java.util.List) p10.get(v2_0.get(v3_2)));
                if (v4_3 == null) {
                    v4_3 = new java.util.ArrayList();
                }
                String v5_1 = new StringBuilder();
                v5_1.append("NODE_MAP_ITEM_");
                v5_1.append(v3_2);
                v1_1.putParcelableArrayList(v5_1.toString(), new java.util.ArrayList(v4_3));
                v3_2++;
            }
        }
        v0_1.putBundle("EXTRA_RESULT_BUNDLE", v1_1);
        this.sendMessage(p8, p9, v0_1);
        return;
    }

    private void sendNodeList(String p3, String p4, java.util.List p5)
    {
        android.os.Bundle v0_1 = com.yunke.dispatcher.manager.AssistProviderManager.createBundle(p4, 1003);
        if (p5 == null) {
            p5 = new java.util.ArrayList();
        }
        v0_1.putParcelableArrayList("EXTRA_RESULT_DATA_LIST", new java.util.ArrayList(p5));
        this.sendMessage(p3, p4, v0_1);
        return;
    }

    private void sendNotifyEvent(android.view.accessibility.AccessibilityEvent p9)
    {
        try {
            StringBuilder v1_2 = this.mPackageMessengers.entrySet().iterator();
        } catch (String v9_1) {
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("sendNotifyEvent e: ");
            v1_4.append(v9_1);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_4.toString());
            return;
        }
        while (v1_2.hasNext()) {
            String v2_1 = ((java.util.Map$Entry) v1_2.next());
            String v3_1 = ((String) v2_1.getKey());
            String v2_3 = ((android.os.Messenger) v2_1.getValue());
            if (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(v2_3)) {
                try {
                    StringBuilder v4_2 = new android.os.Message();
                    String v5_1 = new android.os.Bundle();
                    v5_1.putInt("EXTRA_RESULT_INT", 1001);
                    v5_1.putParcelable("EXTRA_RESULT_DATA", p9);
                    v4_2.setData(v5_1);
                    v2_3.send(v4_2);
                    String v2_5 = new StringBuilder();
                    v2_5.append("send ");
                    v2_5.append(v4_2);
                    v2_5.append(" data: ");
                    v2_5.append(v4_2.getData());
                    v2_5.append(" what: ");
                    v2_5.append(v4_2.what);
                    com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_5.toString());
                } catch (String v2_7) {
                    v1_2.remove();
                    StringBuilder v4_5 = new StringBuilder();
                    v4_5.append("notifyEvent messenger e: ");
                    v4_5.append(v2_7);
                    v4_5.append(" pkg: ");
                    v4_5.append(v3_1);
                    com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v4_5.toString());
                }
            } else {
                String v2_13 = new StringBuilder();
                v2_13.append("notifyEvent isBinderAlive false: ");
                v2_13.append(v3_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_13.toString());
                v1_2.remove();
            }
        }
        return;
    }

    public static synthetic void t(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getWindowParent(p1, p2, p3);
        return;
    }

    public static synthetic void u(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().getChild(p1, p2, p3);
        return;
    }

    public static synthetic void v(String p1, String p2, android.os.Bundle p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().dispatchGestureDescription(p1, p2, p3);
        return;
    }

    public static synthetic void w(String p1, String p2, String p3)
    {
        com.yunke.dispatcher.manager.AssistProviderManager.get().sendError(p1, p2, p3);
        return;
    }

    static bridge synthetic android.os.Handler x(com.yunke.dispatcher.manager.AssistProviderManager p0)
    {
        return p0.mMessagerHandler;
    }

    public android.os.Messenger getServiceMessenger()
    {
        return new android.os.Messenger(this.mServiceMessenger.getBinder());
    }

    public void handleCall(android.os.Bundle p7)
    {
        p7.setClassLoader(com.yunke.dispatcher.api.base.AppEnv.getAppContext().getClassLoader());
        java.util.concurrent.ExecutorService v0_28 = p7.getString("EXTRA_METHOD");
        String v1_0 = p7.getString("EXTRA_PACKAGE");
        String v2_1 = p7.getString("EXTRA_KEY");
        this.sActionSet.add(v2_1);
        com.yunke.dispatcher.manager.m v3_3 = new StringBuilder();
        v3_3.append("method: ");
        v3_3.append(v0_28);
        v3_3.append(" pkg: ");
        v3_3.append(v1_0);
        v3_3.append(" key: ");
        v3_3.append(v2_1);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v3_3.toString());
        if ((!android.text.TextUtils.isEmpty(v0_28)) && ((this.sActionSet.contains(v2_1)) && (com.yunke.dispatcher.api.manager.AssistManager.get().isSupport()))) {
            v0_28.getClass();
            com.yunke.dispatcher.manager.m v3_0 = -1;
            switch (v0_28.hashCode()) {
                case -2111117905:
                    if (v0_28.equals("getMatchAllDescListByCurRootView")) {
                        v3_0 = 0;
                    } else {
                    }
                    break;
                case -1945008905:
                    if (v0_28.equals("performAction")) {
                        v3_0 = 1;
                    } else {
                    }
                    break;
                case -1908613555:
                    if (v0_28.equals("getWindows")) {
                        v3_0 = 2;
                    } else {
                    }
                    break;
                case -1881674996:
                    if (v0_28.equals("getWxChatBoxNowWithPkg")) {
                        v3_0 = 3;
                    } else {
                    }
                    break;
                case -1818537984:
                    if (v0_28.equals("getMatchTextListByEachInfo")) {
                        v3_0 = 4;
                    } else {
                    }
                    break;
                case -1306792522:
                    if (v0_28.equals("getMatchTextListByCurRootView")) {
                        v3_0 = 5;
                    } else {
                    }
                    break;
                case -1235709254:
                    if (v0_28.equals("getWxChatBoxNow")) {
                        v3_0 = 6;
                    } else {
                    }
                    break;
                case -798471272:
                    if (v0_28.equals("METHOD_CANCEL")) {
                        v3_0 = 7;
                    } else {
                    }
                    break;
                case -740784174:
                    if (v0_28.equals("findAccessibilityNodeInfosByText")) {
                        v3_0 = 8;
                    } else {
                    }
                    break;
                case -739473341:
                    if (v0_28.equals("getMatchAllTextListByEachInfo")) {
                        v3_0 = 9;
                    } else {
                    }
                    break;
                case -695686958:
                    if (v0_28.equals("getMatchDescListByCurRootView")) {
                        v3_0 = 10;
                    } else {
                    }
                    break;
                case -351155612:
                    if (v0_28.equals("getMatchDescListByEachInfo")) {
                        v3_0 = 11;
                    } else {
                    }
                    break;
                case 48322991:
                    if (v0_28.equals("getVersionCode")) {
                        v3_0 = 12;
                    } else {
                    }
                    break;
                case 408268592:
                    if (v0_28.equals("getWindowParent")) {
                        v3_0 = 13;
                    } else {
                    }
                    break;
                case 700591008:
                    if (v0_28.equals("getParent")) {
                        v3_0 = 14;
                    } else {
                    }
                    break;
                case 727909031:
                    if (v0_28.equals("getMatchAllDescListByEachInfo")) {
                        v3_0 = 15;
                    } else {
                    }
                    break;
                case 794761658:
                    if (v0_28.equals("performGlobalAction")) {
                        v3_0 = 16;
                    } else {
                    }
                    break;
                case 908263142:
                    if (v0_28.equals("getWindow")) {
                        v3_0 = 17;
                    } else {
                    }
                    break;
                case 1131371525:
                    if (v0_28.equals("findAccessibilityNodeInfosByViewId")) {
                        v3_0 = 18;
                    } else {
                    }
                    break;
                case 1136356621:
                    if (v0_28.equals("dispatchGestureDescription")) {
                        v3_0 = 19;
                    } else {
                    }
                    break;
                case 1155568495:
                    if (v0_28.equals("dispatchGesture")) {
                        v3_0 = 20;
                    } else {
                    }
                    break;
                case 1166794995:
                    if (v0_28.equals("getMatchListByEachInfo")) {
                        v3_0 = 21;
                    } else {
                    }
                    break;
                case 1248290262:
                    if (v0_28.equals("getWindowChild")) {
                        v3_0 = 22;
                    } else {
                    }
                    break;
                case 1564741864:
                    if (v0_28.equals("getWindowRoot")) {
                        v3_0 = 23;
                    } else {
                    }
                    break;
                case 1572743827:
                    if (v0_28.equals("getMatchAllTextListByCurRootView")) {
                        v3_0 = 24;
                    } else {
                    }
                    break;
                case 1697036243:
                    if (v0_28.equals("getRootInActiveWindow")) {
                        v3_0 = 25;
                    } else {
                    }
                    break;
                case 1950456678:
                    if (v0_28.equals("getChild")) {
                        v3_0 = 26;
                    } else {
                    }
                    break;
                default:
            }
            switch (v3_0) {
                case 0:
                case 5:
                case 10:
                case 24:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.h(v1_0, v2_1, p7, v0_28));
                    return;
                case 1:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.p(v1_0, v2_1, p7));
                    return;
                case 2:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.u(v1_0, v2_1));
                    return;
                case 3:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.j(v1_0, v2_1, p7));
                    return;
                case 4:
                case 9:
                case 11:
                case 15:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.g(v1_0, v2_1, p7, v0_28));
                    return;
                case 6:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.i(v1_0, v2_1, p7));
                    return;
                case 7:
                    this.sActionSet.remove(v2_1);
                    return;
                case 8:
                case 18:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.e(v1_0, v2_1, p7, v0_28));
                    return;
                case 12:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.d(v1_0, v2_1));
                    return;
                case 13:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.v(v1_0, v2_1, p7));
                    return;
                case 14:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.k(v1_0, v2_1, p7));
                    return;
                case 16:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.q(v1_0, v2_1, p7));
                    return;
                case 17:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.t(v1_0, v2_1, p7));
                    return;
                case 19:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.s(v1_0, v2_1, p7));
                    return;
                case 20:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.r(v1_0, v2_1, p7));
                    return;
                case 21:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.f(v1_0, v2_1, p7));
                    return;
                case 22:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.w(v1_0, v2_1, p7));
                    return;
                case 23:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.b(v1_0, v2_1, p7));
                    return;
                case 25:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.l(v1_0, v2_1));
                    return;
                case 26:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.m(v1_0, v2_1, p7));
                    return;
                default:
                    com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.manager.c(v1_0, v2_1, v0_28));
                    return;
            }
        } else {
            java.util.concurrent.ExecutorService v7_7 = new StringBuilder();
            v7_7.append("method: ");
            v7_7.append(v0_28);
            v7_7.append("contain key: ");
            v7_7.append(this.sActionSet.contains(v2_1));
            v7_7.append(" isSupport: ");
            v7_7.append(com.yunke.dispatcher.api.manager.AssistManager.get().isSupport());
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v7_7.toString());
            return;
        }
    }

    public boolean handleMessage(android.os.Message p2)
    {
        if (p2 != null) {
            android.os.Bundle v2_1 = p2.getData();
            if (v2_1 != null) {
                this.handleCall(v2_1);
                return 1;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public void init(android.accessibilityservice.AccessibilityService p2, com.yunke.dispatcher.api.AssistLog$LogCallback p3)
    {
        try {
            com.yunke.dispatcher.api.manager.AssistManager.get().setLogCallback(p3);
            com.yunke.dispatcher.api.manager.AssistManager.get().register(p2);
            com.yunke.dispatcher.api.base.AppEnv.getAppContext().sendBroadcast(new android.content.Intent("com.yun.access.assist.process.start"));
        } catch (Throwable) {
        }
        return;
    }

    public void notifyEvent(android.view.accessibility.AccessibilityEvent p3)
    {
        try {
            this.mEventHandler.post(new com.yunke.dispatcher.manager.a(this, android.view.accessibility.AccessibilityEvent.obtain(p3)));
            return;
        } catch (String v3_3) {
            String v0_3 = new StringBuilder();
            v0_3.append("notifyEvent e: ");
            v0_3.append(v3_3);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v0_3.toString());
            return;
        }
    }

    public boolean register(String p4, android.os.Messenger p5)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (p5 != null)) {
            try {
                this.mPackageMessengers.put(p4, new android.os.Messenger(p5.getBinder()));
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("register pkg ");
                v1_1.append(p4);
                com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_1.toString());
                this.printInfo();
                return 1;
            } catch (Throwable v4_3) {
                throw v4_3;
            }
        } else {
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("register false pkg: ");
            v1_3.append(p4);
            v1_3.append(" ,messenger: ");
            v1_3.append(p5);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_3.toString());
            return 0;
        }
    }

    public void release()
    {
        com.yunke.dispatcher.api.manager.AssistManager.get().unregister(0);
        return;
    }

    public void release(android.accessibilityservice.AccessibilityService p2)
    {
        com.yunke.dispatcher.api.manager.AssistManager.get().unregisterService(p2);
        return;
    }

    public void sendMessage(String p4, String p5, android.os.Bundle p6)
    {
        java.util.Set v4_7 = ((android.os.Messenger) this.mPackageMessengers.get(p4));
        if ((v4_7 != null) && (com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(v4_7))) {
            String v0_1 = new android.os.Message();
            v0_1.setData(p6);
            try {
                v4_7.send(v0_1);
                String v0_3 = new StringBuilder();
                v0_3.append("sendMessage bundle ");
                v0_3.append(p6);
                com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v0_3.toString());
                this.sActionSet.remove(p5);
                return;
            } catch (java.util.Set v4_3) {
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("sendMessage e: ");
                v1_3.append(v4_3);
                v1_3.append(" bundle: ");
                v1_3.append(p6);
                com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_3.toString());
                this.sActionSet.remove(p5);
            } catch (java.util.Set v4_9) {
                this.sActionSet.remove(p5);
                throw v4_9;
            }
        }
        return;
    }

    public boolean unregister(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            try {
                this.mPackageMessengers.remove(p5);
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("unregister pkg ");
                v2_2.append(p5);
                com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v2_2.toString());
                this.printInfo();
                return 1;
            } catch (Throwable v5_3) {
                throw v5_3;
            }
        } else {
            String v1_1 = new StringBuilder();
            v1_1.append("unregister false pkg: ");
            v1_1.append(p5);
            com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", v1_1.toString());
            return 0;
        }
    }
}
