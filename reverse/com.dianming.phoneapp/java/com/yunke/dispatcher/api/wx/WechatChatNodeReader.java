package com.yunke.dispatcher.api.wx;
public class WechatChatNodeReader {
    private static final String AVATAR_SUFFIX = "头像";
    private static final String IMAGE_VIEW = "android.widget.ImageView";
    private static final int MAX_DEPTH = 60;
    private static final String RV_CLASS = "androidx.recyclerview.widget.RecyclerView";
    private static final String TAG = "WechatChatNodeReader";
    private static final java.util.regex.Pattern TIME_PATTERN;
    private static final java.util.regex.Pattern VOICE_PATTERN;

    static WechatChatNodeReader()
    {
        com.yunke.dispatcher.api.wx.WechatChatNodeReader.TIME_PATTERN = java.util.regex.Pattern.compile("^\\d{1,2}月\\d{1,2}日\\s*周.\\s*\\d{1,2}:\\d{2}$");
        com.yunke.dispatcher.api.wx.WechatChatNodeReader.VOICE_PATTERN = java.util.regex.Pattern.compile("^\\d{1,2}:\\d{2}$");
        return;
    }

    private WechatChatNodeReader()
    {
        return;
    }

    private static String className(android.view.accessibility.AccessibilityNodeInfo p0)
    {
        String v0_1 = p0.getClassName();
        if (v0_1 != null) {
            return v0_1.toString();
        } else {
            return "";
        }
    }

    private static void collectText(android.view.accessibility.AccessibilityNodeInfo p3, StringBuilder p4, int p5)
    {
        if ((p3 != null) && (p5 <= 60)) {
            int v0_2 = p3.getText();
            if (v0_2 != 0) {
                int v0_4 = v0_2.toString().trim();
                if ((!android.text.TextUtils.isEmpty(v0_4)) && ((!com.yunke.dispatcher.api.wx.WechatChatNodeReader.TIME_PATTERN.matcher(v0_4).matches()) && (!com.yunke.dispatcher.api.wx.WechatChatNodeReader.VOICE_PATTERN.matcher(v0_4).matches()))) {
                    if (p4.length() > 0) {
                        p4.append(32);
                    }
                    p4.append(v0_4);
                }
            }
            int v0_1 = 0;
            while (v0_1 < p3.getChildCount()) {
                com.yunke.dispatcher.api.wx.WechatChatNodeReader.collectText(p3.getChild(v0_1), p4, (p5 + 1));
                v0_1++;
            }
        }
        return;
    }

    private static String contentDesc(android.view.accessibility.AccessibilityNodeInfo p0)
    {
        String v0_1 = p0.getContentDescription();
        if (v0_1 != null) {
            return v0_1.toString();
        } else {
            return "";
        }
    }

    private static android.view.accessibility.AccessibilityNodeInfo findFirstAvatar(android.view.accessibility.AccessibilityNodeInfo p4, int p5)
    {
        if ((p4 != null) && (p5 <= 60)) {
            if ((!"android.widget.ImageView".equals(com.yunke.dispatcher.api.wx.WechatChatNodeReader.className(p4))) || (!com.yunke.dispatcher.api.wx.WechatChatNodeReader.contentDesc(p4).endsWith("头像"))) {
                int v1_2 = 0;
                while (v1_2 < p4.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v2_3 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.findFirstAvatar(p4.getChild(v1_2), (p5 + 1));
                    if (v2_3 == null) {
                        v1_2++;
                    } else {
                        return v2_3;
                    }
                }
            } else {
                return p4;
            }
        }
        return 0;
    }

    private static android.view.accessibility.AccessibilityNodeInfo findRecyclerView(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        android.view.accessibility.AccessibilityNodeInfo v4_1 = p4.getParent();
        int v0 = 0;
        while ((v4_1 != null) && ((!"androidx.recyclerview.widget.RecyclerView".equals(com.yunke.dispatcher.api.wx.WechatChatNodeReader.className(v4_1))) && (v0 < 60))) {
            v4_1 = v4_1.getParent();
            v0++;
        }
        if ((v4_1 != null) && (v0 < 60)) {
            return v4_1;
        } else {
            return 0;
        }
    }

    private static boolean isPkgMatch(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        if (p4 != 0) {
            int v4_4 = p4.getPackageName();
            if (v4_4 != 0) {
                if (android.text.TextUtils.equals(p5, v4_4)) {
                    return 1;
                } else {
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append("isPkgMatch pkg not match: ");
                    v2_1.append(p5);
                    v2_1.append(" ,rootPkg: ");
                    v2_1.append(v4_4);
                    com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", v2_1.toString());
                    return 0;
                }
            } else {
                com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", "isPkgMatch pkgChar is null");
                return 0;
            }
        } else {
            com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", "isPkgMatch root is null");
            return 0;
        }
    }

    private static String packageName(android.view.accessibility.AccessibilityNodeInfo p0)
    {
        String v0_1 = p0.getPackageName();
        if (v0_1 != null) {
            return v0_1.toString();
        } else {
            return "";
        }
    }

    private static com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage parseRow(android.view.accessibility.AccessibilityNodeInfo p4, int p5)
    {
        String v1_1 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.findFirstAvatar(p4, 0);
        if (v1_1 != null) {
            int v5_1;
            StringBuilder v3_7 = new android.graphics.Rect();
            v1_1.getBoundsInScreen(v3_7);
            if (v3_7.centerX() >= p5) {
                v5_1 = 0;
            } else {
                v5_1 = 1;
            }
            String v1_0 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.contentDesc(v1_1);
            if (v1_0.endsWith("头像")) {
                v1_0 = v1_0.substring(0, (v1_0.length() - 2));
            }
            StringBuilder v3_5 = new StringBuilder();
            com.yunke.dispatcher.api.wx.WechatChatNodeReader.collectText(p4, v3_5, 0);
            String v4_2 = v3_5.toString().trim();
            if (!android.text.TextUtils.isEmpty(v4_2)) {
                return new com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage(v5_1, v1_0, v4_2, 0);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.dispatcher.api.wx.bean.WxChatBox read(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return com.yunke.dispatcher.api.wx.WechatChatNodeReader.readInternal(p1, new com.yunke.dispatcher.api.wx.bean.WxChatBox());
    }

    public static com.yunke.dispatcher.api.wx.bean.WxChatBox read(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        com.yunke.dispatcher.api.wx.bean.WxChatBox v0_1 = new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        if (com.yunke.dispatcher.api.wx.WechatChatNodeReader.isPkgMatch(p1, p2)) {
            return com.yunke.dispatcher.api.wx.WechatChatNodeReader.readInternal(p1, v0_1);
        } else {
            return v0_1;
        }
    }

    private static com.yunke.dispatcher.api.wx.bean.WxChatBox readInternal(android.view.accessibility.AccessibilityNodeInfo p7, com.yunke.dispatcher.api.wx.bean.WxChatBox p8)
    {
        int v7_1 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.readMessages(p7, p8);
        if (!v7_1.isEmpty()) {
            java.util.HashSet v0_2 = new java.util.HashSet();
            int v7_3 = v7_1.iterator();
            int v1 = 0;
            String v2_0 = 0;
            while(true) {
                int v4 = 1;
                if (!v7_3.hasNext()) {
                    break;
                }
                com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage v3_2 = ((com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage) v7_3.next());
                com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage v5_1 = new com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage();
                int v6 = (v2_0 + 1);
                v5_1.setId(v2_0);
                if (!com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.b(v3_2)) {
                    v4 = 2;
                }
                v5_1.setUserType(v4);
                v5_1.setUser(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.c(v3_2));
                v5_1.setMsg(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.a(v3_2));
                p8.addWxChatMessages(v5_1);
                if ((com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.b(v3_2)) && (!android.text.TextUtils.isEmpty(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.c(v3_2)))) {
                    v0_2.add(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage.c(v3_2));
                }
                v2_0 = v6;
            }
            if (v0_2.size() > 1) {
                v1 = 1;
            }
            p8.setChatGroup(v1);
            return p8;
        } else {
            return p8;
        }
    }

    private static java.util.List readMessages(android.view.accessibility.AccessibilityNodeInfo p4, com.yunke.dispatcher.api.wx.bean.WxChatBox p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (p4 != null) {
            int v2 = 0;
            String v4_4 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.findFirstAvatar(p4, 0);
            if (v4_4 != null) {
                String v4_5 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.findRecyclerView(v4_4);
                if (v4_5 != null) {
                    p5.setPackageName(com.yunke.dispatcher.api.wx.WechatChatNodeReader.packageName(v4_5));
                    android.graphics.Rect v5_2 = new android.graphics.Rect();
                    v4_5.getBoundsInScreen(v5_2);
                    while (v2 < v4_5.getChildCount()) {
                        com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage v1_3 = v4_5.getChild(v2);
                        if (v1_3 != null) {
                            com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage v1_4 = com.yunke.dispatcher.api.wx.WechatChatNodeReader.parseRow(v1_3, v5_2.centerX());
                            if (v1_4 != null) {
                                v0_1.add(v1_4);
                            }
                        }
                        v2++;
                    }
                    return v0_1;
                } else {
                    com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", "read recyclerView not found");
                    return v0_1;
                }
            } else {
                com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", "read avatar not found");
                return v0_1;
            }
        } else {
            com.yunke.dispatcher.api.AssistLog.info("WechatChatNodeReader", "read root is null");
            return v0_1;
        }
    }
}
