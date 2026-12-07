package com.yunke.rpa.accessibilty;
public final class UiDumpNodeParser {
    public static final com.yunke.rpa.accessibilty.UiDumpNodeParser a = None;
    private static final String b = "UiDumpNodeParser";
    private static final kotlin.text.Regex c;

    static UiDumpNodeParser()
    {
        com.yunke.rpa.accessibilty.UiDumpNodeParser.a = new com.yunke.rpa.accessibilty.UiDumpNodeParser();
        com.yunke.rpa.accessibilty.UiDumpNodeParser.c = new kotlin.text.Regex("\\[(-?\\d+),(-?\\d+)\\]\\[(-?\\d+),(-?\\d+)\\]");
        return;
    }

    private UiDumpNodeParser()
    {
        return;
    }

    private final String a(org.xmlpull.v1.XmlPullParser p2, String p3)
    {
        String v2_1 = p2.getAttributeValue(0, p3);
        if (v2_1 == null) {
            v2_1 = "";
        }
        return v2_1;
    }

    private final boolean b(org.xmlpull.v1.XmlPullParser p1, String p2)
    {
        return Boolean.parseBoolean(this.a(p1, p2));
    }

    private final android.view.accessibility.AccessibilityNodeInfo c(org.xmlpull.v1.XmlPullParser p5)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = android.view.accessibility.AccessibilityNodeInfo.obtain();
        String v1_8 = this.a(p5, "text");
        String v3 = 0;
        if (v1_8.length() <= 0) {
            v1_8 = 0;
        }
        if (v1_8 != null) {
            v0.setText(v1_8);
        }
        String v1_1 = this.a(p5, "resource-id");
        if (v1_1.length() <= 0) {
            v1_1 = 0;
        }
        if (v1_1 != null) {
            v0.setViewIdResourceName(v1_1);
        }
        String v1_4 = this.a(p5, "class");
        if (v1_4.length() <= 0) {
            v1_4 = 0;
        }
        if (v1_4 != null) {
            v0.setClassName(v1_4);
        }
        String v1_6 = this.a(p5, "package");
        if (v1_6.length() <= 0) {
            v1_6 = 0;
        }
        if (v1_6 != null) {
            v0.setPackageName(v1_6);
        }
        String v1_9 = this.a(p5, "content-desc");
        if (v1_9.length() <= 0) {
            v1_9 = 0;
        }
        if (v1_9 != null) {
            v0.setContentDescription(v1_9);
        }
        String v1_11 = this.a(p5, "hint");
        if (v1_11.length() > 0) {
            v3 = v1_11;
        }
        if (v3 != null) {
            v0.setHintText(v3);
        }
        v0.setCheckable(this.b(p5, "checkable"));
        v0.setChecked(this.b(p5, "checked"));
        v0.setClickable(this.b(p5, "clickable"));
        v0.setEnabled(this.b(p5, "enabled"));
        v0.setFocusable(this.b(p5, "focusable"));
        v0.setFocused(this.b(p5, "focused"));
        v0.setScrollable(this.b(p5, "scrollable"));
        v0.setLongClickable(this.b(p5, "long-clickable"));
        v0.setPassword(this.b(p5, "password"));
        v0.setSelected(this.b(p5, "selected"));
        String v5_1 = this.e(this.a(p5, "bounds"));
        if (v5_1 != null) {
            v0.setBoundsInScreen(v5_1);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "node");
        return v0;
    }

    private final android.graphics.Rect e(String p5)
    {
        if (p5.length() != 0) {
            int v5_7 = kotlin.text.Regex.find$default(com.yunke.rpa.accessibilty.UiDumpNodeParser.c, p5, 0, 2, 0);
            if (v5_7 != 0) {
                int v5_1 = v5_7.getDestructured();
                return new android.graphics.Rect(Integer.parseInt(((String) v5_1.getMatch().getGroupValues().get(1))), Integer.parseInt(((String) v5_1.getMatch().getGroupValues().get(2))), Integer.parseInt(((String) v5_1.getMatch().getGroupValues().get(3))), Integer.parseInt(((String) v5_1.getMatch().getGroupValues().get(4))));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final android.view.accessibility.AccessibilityNodeInfo d(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "xml");
        if (!kotlin.text.StringsKt.isBlank(p9)) {
            String v0_4 = android.util.Xml.newPullParser();
            v0_4.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", 0);
            v0_4.setInput(new java.io.StringReader(p9));
            com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a.b();
            com.yunke.util.LogUtils v9_4 = new kotlin.collections.ArrayDeque();
            java.util.List v2_2 = v0_4.getEventType();
            java.util.List v3_0 = 0;
            while (v2_2 != 1) {
                if (v2_2 == 2) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_4.getName(), "node")) {
                        java.util.List v6_0;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "parser");
                        java.util.List v2_6 = this.c(v0_4);
                        com.yunke.rpa.accessibilty.SyntheticNodeRegistry v4_3 = ((com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending) v9_4.lastOrNull());
                        if (v4_3 == null) {
                            v6_0 = 0;
                        } else {
                            v6_0 = v4_3.g();
                        }
                        android.view.accessibility.AccessibilityNodeInfo v5_2 = new com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending(v2_6, v6_0, new java.util.ArrayList());
                        if (v4_3 != null) {
                            java.util.List v6_1 = v4_3.f();
                            if (v6_1 != null) {
                                v6_1.add(v2_6);
                            }
                        }
                        if ((v4_3 == null) && (v3_0 == null)) {
                            v3_0 = v2_6;
                        }
                        v9_4.addLast(v5_2);
                    }
                } else {
                    if ((v2_2 == 3) && ((kotlin.jvm.internal.Intrinsics.areEqual(v0_4.getName(), "node")) && (!v9_4.isEmpty()))) {
                        java.util.List v2_11 = ((com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending) v9_4.removeLast());
                        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a.e(v2_11.g(), v2_11.h(), v2_11.f());
                    }
                }
                v2_2 = v0_4.next();
            }
            if (v3_0 == null) {
                com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a.b();
                com.yunke.util.LogUtils.a.j("UiDumpNodeParser 未找到任何node节点");
            }
            return v3_0;
        } else {
            com.yunke.util.LogUtils.a.j("UiDumpNodeParser xml为空，跳过解析");
            return 0;
        }
    }
}
