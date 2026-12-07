package com.yunke.helper.accessibility.chatdetect;
final class c implements com.yunke.helper.accessibility.chatdetect.MessageExtractor {
    private final kotlin.text.Regex a;

    public c()
    {
        this.a = new kotlin.text.Regex("((\\d{1,2}月\\d{1,2}日)|昨天|前天)?\\s*([星期周][一二三四五六日天])?\\s*([上下]午|中午|晚上|凌晨|清晨)?\\s*\\d{1,2}[:：]\\d{2}");
        return;
    }

    public static final synthetic kotlin.text.Regex b(com.yunke.helper.accessibility.chatdetect.c p0)
    {
        return p0.a;
    }

    private final String c(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        kotlin.jvm.internal.Ref$ObjectRef v1_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        kotlin.jvm.internal.Ref$ObjectRef v4_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        kotlin.jvm.internal.Ref$ObjectRef v5_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        this.e(p7, new com.yunke.helper.accessibility.chatdetect.c$c(v1_1, com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS, this, v4_1, v5_1));
        String v7_2 = ((String) v1_1.element);
        if (v7_2 == null) {
            v7_2 = ((String) v4_1.element);
            if (v7_2 == null) {
                v7_2 = ((String) v5_1.element);
            }
        }
        return v7_2;
    }

    private final android.view.accessibility.AccessibilityNodeInfo d(android.view.accessibility.AccessibilityNodeInfo p5, kotlin.jvm.functions.Function1 p6)
    {
        if (!((Boolean) p6.invoke(p5)).booleanValue()) {
            int v0_3 = p5.getChildCount();
            int v1 = 0;
            while (v1 < v0_3) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = p5.getChild(v1);
                if (v2_0 != null) {
                    if (!((Boolean) p6.invoke(v2_0)).booleanValue()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_1 = this.d(v2_0, p6);
                        if (v2_1 != null) {
                            return v2_1;
                        }
                    } else {
                        return v2_0;
                    }
                }
                v1++;
            }
            return 0;
        } else {
            return p5;
        }
    }

    private final boolean e(android.view.accessibility.AccessibilityNodeInfo p5, kotlin.jvm.functions.Function1 p6)
    {
        if (((Boolean) p6.invoke(p5)).booleanValue()) {
            int v0_3 = p5.getChildCount();
            int v2 = 0;
            while (v2 < v0_3) {
                boolean v3_0 = p5.getChild(v2);
                if ((!v3_0) || (this.e(v3_0, p6))) {
                    v2++;
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final android.view.accessibility.AccessibilityNodeInfo g(android.view.accessibility.AccessibilityNodeInfo p3, android.view.accessibility.AccessibilityNodeInfo p4)
    {
        if (p4 != null) {
            boolean v0_3;
            boolean v0_2 = p4.getClassName();
            if (!v0_2) {
                v0_3 = 0;
            } else {
                v0_3 = v0_2.toString();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "androidx.recyclerview.widget.RecyclerView")) {
                return p4;
            }
        }
        kotlin.jvm.internal.Ref$ObjectRef v4_2 = new kotlin.jvm.internal.Ref$ObjectRef();
        this.e(p3, new com.yunke.helper.accessibility.chatdetect.c$d(v4_2));
        return ((android.view.accessibility.AccessibilityNodeInfo) v4_2.element);
    }

    public java.util.List a(android.view.accessibility.AccessibilityNodeInfo p21, String p22, android.view.accessibility.AccessibilityNodeInfo p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "root");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "conversationTitle");
        int v4_4 = this.g(p21, p23);
        StringBuilder v5_0 = 0;
        if (v4_4 != 0) {
            try {
                if (v4_4.getChildCount() == 0) {
                    v4_4.refresh();
                }
            } catch (Exception) {
            }
            java.util.ArrayList v1_7 = new java.util.ArrayList();
            String v3_2 = v4_4.getChildCount();
            int v7_0 = 0;
            while (v7_0 < v3_2) {
                String v8_5 = v4_4.getChild(v7_0);
                if (v8_5 != null) {
                    String v9_4;
                    String v9_3 = v8_5.getClassName();
                    if (v9_3 == null) {
                        v9_4 = 0;
                    } else {
                        v9_4 = v9_3.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v9_4, "android.widget.RelativeLayout")) {
                        String v9_7 = this.d(v8_5, com.yunke.helper.accessibility.chatdetect.c$a.a);
                        if (v9_7 != null) {
                            String v13_1;
                            StringBuilder v10_5 = v9_7.getContentDescription();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_5);
                            String v15 = v10_5.toString();
                            StringBuilder v10_7 = kotlin.text.StringsKt.substringBefore$default(v15, "头像", 0, 2, 0);
                            if (v10_7.length() != 0) {
                                v13_1 = v10_7;
                            } else {
                                v13_1 = 0;
                            }
                            String v14;
                            String v8_6 = this.c(v8_5);
                            if ((v8_6 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v8_6, v13_1))) {
                                v14 = 0;
                            } else {
                                v14 = v8_6;
                            }
                            String v8_3;
                            String v8_1 = new android.graphics.Rect();
                            v9_7.getBoundsInScreen(v8_1);
                            if (v8_1.left > 100) {
                                v8_3 = 0;
                            } else {
                                v8_3 = 1;
                            }
                            String v9_1;
                            if (v14 != null) {
                                v9_1 = v14;
                            } else {
                                v9_1 = "[无文本]";
                            }
                            StringBuilder v10_2 = new StringBuilder();
                            v10_2.append(p22);
                            v10_2.append("|");
                            v10_2.append(v13_1);
                            v10_2.append("|");
                            v10_2.append(v9_1);
                            v1_7.add(new com.yunke.helper.accessibility.chatdetect.VisibleMessage(v10_2.toString(), v13_1, v14, v15, 0, Boolean.valueOf(v8_3), 16, 0));
                        }
                    }
                }
                v7_0++;
            }
            if (v1_7.isEmpty()) {
                String v2_6 = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.take(kotlin.ranges.RangesKt.until(0, v4_4.getChildCount()), 5), " ", 0, 0, 0, 0, new com.yunke.helper.accessibility.chatdetect.c$b(v4_4), 30, 0);
                String v3_5 = v4_4.getViewIdResourceName();
                int v4_2 = v4_4.getChildCount();
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("AssistReply [Detect] [WARN] 列表在但提取0条 listId=");
                v5_3.append(v3_5);
                v5_3.append(" listChildCount=");
                v5_3.append(v4_2);
                v5_3.append(" children=[");
                v5_3.append(v2_6);
                v5_3.append("]");
                com.yunke.util.j.d(v5_3.toString());
            }
            return v1_7;
        } else {
            String v2_0 = p21.getClassName();
            java.util.ArrayList v1_2 = p21.getChildCount();
            if (p23 != null) {
                v5_0 = p23.getClassName();
            }
            String v3_1 = new StringBuilder();
            v3_1.append("AssistReply [Detect] [WARN] 未找到消息列表 RecyclerView root=");
            v3_1.append(v2_0);
            v3_1.append(" rootChildCount=");
            v3_1.append(v1_2);
            v3_1.append(" sourceClass=");
            v3_1.append(v5_0);
            com.yunke.util.j.d(v3_1.toString());
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final android.view.accessibility.AccessibilityNodeInfo f(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "root");
        return this.g(p2, 0);
    }
}
