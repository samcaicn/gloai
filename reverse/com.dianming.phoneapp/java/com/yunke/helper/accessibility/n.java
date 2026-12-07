package com.yunke.helper.accessibility;
public class n {
    private static final String a = "n";
    private static final reflect.Field b;

    static n()
    {
        try {
            reflect.Field v0 = android.view.accessibility.AccessibilityNodeInfo.getDeclaredField("mSourceNodeId");
            v0.setAccessible(1);
        } catch (Exception) {
        }
        com.yunke.helper.accessibility.n.b = v0;
        return;
    }

    private n()
    {
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo A(String p2)
    {
        return com.yunke.helper.accessibility.n.z(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p2, 0);
    }

    public static void A0(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        try {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.helper.accessibility.n.m1(p9);
                return;
            } else {
                android.graphics.Rect v9_5 = com.yunke.helper.accessibility.n.j0(p9);
                com.yunke.util.InjectSdkHelper.B("injectGuestScrollRight", (com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) + -200), v9_5.centerY(), 150, v9_5.centerY(), 400, new com.yunke.helper.accessibility.h());
                return;
            }
        } catch (int v0_5) {
            android.graphics.Rect v9_1 = v0_5;
            int v0_7 = new StringBuilder();
            v0_7.append("---injectGuestScrollRight--error");
            v0_7.append(com.yunke.util.GsonUtils.a.d(v9_1.getMessage()));
            com.yunke.util.j.d(v0_7.toString());
            return;
        }
    }

    public static void A1(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        if (p1 != null) {
            try {
                p1.performAction(android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_DOWN.getId());
                return;
            } catch (Exception v1_1) {
                v1_1.toString();
                return;
            }
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo B(String p2)
    {
        return com.yunke.helper.accessibility.n.z(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p2, 1);
    }

    public static void B0(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        try {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.helper.accessibility.n.r1(p9);
                return;
            } else {
                android.graphics.Rect v9_5 = com.yunke.helper.accessibility.n.j0(p9);
                com.yunke.util.InjectSdkHelper.B("injectGuestScrollRight", 250, v9_5.centerY(), (com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) + -200), v9_5.centerY(), 600, new com.yunke.helper.accessibility.j());
                return;
            }
        } catch (int v0_5) {
            android.graphics.Rect v9_1 = v0_5;
            int v0_7 = new StringBuilder();
            v0_7.append("---injectGuestScrollRight--error");
            v0_7.append(com.yunke.util.GsonUtils.a.d(v9_1.getMessage()));
            com.yunke.util.j.d(v0_7.toString());
            return;
        }
    }

    public static boolean B1(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (p3) {
            try {
                if (android.text.TextUtils.equals("android.widget.EditText", p3.getClassName())) {
                    p3.performAction(1);
                    return p3.performAction(32768);
                }
            } catch (boolean v3_2) {
                v3_2.toString();
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo C(String p3, String p4)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                if (!android.text.TextUtils.isEmpty(p4)) {
                    android.view.accessibility.AccessibilityNodeInfo v1_7 = com.yunke.helper.accessibility.n.o0();
                    if (v1_7 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v1_0 = v1_7.getRootInActiveWindow();
                        if (v1_0 == null) {
                            return 0;
                        } else {
                            java.util.Iterator v4_1 = v1_0.findAccessibilityNodeInfosByText(p4);
                            if (v4_1 != null) {
                                if (!v4_1.isEmpty()) {
                                    java.util.Iterator v4_2 = v4_1.iterator();
                                    while (v4_2.hasNext()) {
                                        android.view.accessibility.AccessibilityNodeInfo v1_5 = ((android.view.accessibility.AccessibilityNodeInfo) v4_2.next());
                                        if ((v1_5 != null) && (android.text.TextUtils.equals(v1_5.getClassName(), p3))) {
                                            return v1_5;
                                        }
                                    }
                                    return 0;
                                } else {
                                }
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            }
        } catch (Exception v3_1) {
            v3_1.toString();
            return 0;
        }
        return 0;
    }

    public static void C0(int p2, int p3)
    {
        try {
            com.yunke.util.InjectSdkHelper.t("injectLongClick", p2, p3, new com.yunke.helper.accessibility.g());
            return;
        } catch (String v2_4) {
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("---injectLongClick--error--");
            v3_2.append(com.yunke.util.GsonUtils.a.d(v2_4.getMessage()));
            com.yunke.util.j.d(v3_2.toString());
            return;
        }
    }

    public static void C1(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        android.os.Bundle v0_1 = new StringBuilder();
        v0_1.append("-----performSetText---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (p2 != null) {
            if (p3 != 0) {
                try {
                    if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                        android.os.Bundle v0_4 = p2.getClassName();
                        if ((v0_4 != null) && (android.text.TextUtils.equals("android.widget.EditText", v0_4))) {
                            android.os.Bundle v0_7 = new android.os.Bundle();
                            v0_7.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p3);
                            p2.performAction(2097152, v0_7);
                        }
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.t0(p2, p3);
                        return;
                    }
                } catch (Exception v2_1) {
                    v2_1.toString();
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static java.util.List D(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            int v1 = 0;
            while ((p4 != null) && (v1 < p4.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = p4.getChild(v1);
                if ((v2_0 != null) && (android.text.TextUtils.equals(p5, v2_0.getClassName()))) {
                    v0_2.add(v2_0);
                }
                v1++;
            }
            return v0_2;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static void D0(int p6, int p7, Long p8)
    {
        try {
            com.yunke.util.InjectSdkHelper.s("injectLongClick", p6, p7, p8.longValue(), new com.yunke.helper.accessibility.a());
            return;
        } catch (Exception v0_1) {
            String v6_1 = v0_1;
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("---injectLongClick--error--");
            v7_2.append(com.yunke.util.GsonUtils.a.d(v6_1.getMessage()));
            com.yunke.util.j.d(v7_2.toString());
            return;
        }
    }

    public static boolean D1(android.view.accessibility.AccessibilityNodeInfo p3, String p4)
    {
        if (p3) {
            if (p4 != 0) {
                try {
                    if (android.text.TextUtils.equals("android.widget.EditText", p3.getClassName())) {
                        android.os.Bundle v1_1 = new android.os.Bundle();
                        v1_1.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p4);
                        return p3.performAction(2097152, v1_1);
                    }
                } catch (boolean v3_2) {
                    v3_2.toString();
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static java.util.List E(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.o0().getRootInActiveWindow();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = 0;
            while ((v0_2 != null) && (v2 < v0_2.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = v0_2.getChild(v2);
                if ((v3_1 != null) && (android.text.TextUtils.equals(p5, v3_1.getClassName()))) {
                    v1_1.add(v3_1);
                }
                v2++;
            }
            return v1_1;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static boolean E0()
    {
        if ((com.yunke.helper.a0.n() == null) || (com.yunke.helper.a0.n().p() == null)) {
            String v1_6 = 0;
            if (v1_6 != null) {
                String v2_3 = v1_6.getPackageName();
                if (!android.text.TextUtils.isEmpty(v2_3)) {
                    StringBuilder v3_4 = new android.content.ComponentName(v2_3, "com.dianming.phoneapp.MyAccessibilityService");
                    if (android.provider.Settings$Secure.getInt(v1_6.getContentResolver(), "accessibility_enabled") == 1) {
                        String v1_9 = android.provider.Settings$Secure.getString(v1_6.getContentResolver(), "enabled_accessibility_services");
                        if (!android.text.TextUtils.isEmpty(v1_9)) {
                            String v5_1 = new StringBuilder();
                            v5_1.append("Enabled services: ");
                            v5_1.append(v1_9);
                            com.yunke.util.j.a(com.yunke.helper.accessibility.n.a, v5_1.toString());
                            String v2_10 = new android.text.TextUtils$SimpleStringSplitter(58);
                            v2_10.setString(v1_9);
                            while (v2_10.hasNext()) {
                                String v1_13 = v2_10.next().trim();
                                if (!android.text.TextUtils.isEmpty(v1_13)) {
                                    String v5_5 = android.content.ComponentName.unflattenFromString(v1_13);
                                    if ((v5_5 != null) && (v3_4.equals(v5_5))) {
                                        StringBuilder v3_6 = new StringBuilder();
                                        v3_6.append("Target service enabled: ");
                                        v3_6.append(v1_13);
                                        com.yunke.util.j.a(com.yunke.helper.accessibility.n.a, v3_6.toString());
                                        return 1;
                                    }
                                } else {
                                }
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.accessibility.n.a, "No enabled accessibility services");
                            return 0;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.accessibility.n.a, "Global accessibility disabled");
                        return 0;
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.accessibility.n.a, "Package name is empty!");
                    return 0;
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.accessibility.n.a, "Context is null!");
                return 0;
            }
        } else {
            v1_6 = com.yunke.helper.a0.n().p().a();
        }
        return 0;
    }

    public static void E1(int p1)
    {
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, p1));
        if (p1 == 1) {
            android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "通讯录");
            if (v1_2 != null) {
                com.yunke.helper.accessibility.n.R0(v1_2);
            }
        }
        return;
    }

    public static java.util.List F(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        if ((!android.text.TextUtils.isEmpty(p5)) && (p4 != null)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            int v1 = 0;
            while (v1 < p4.getChildCount()) {
                java.util.List v2_0 = p4.getChild(v1);
                if (v2_0 != null) {
                    if (android.text.TextUtils.equals(p5, v2_0.getClassName())) {
                        v0_2.add(v2_0);
                    }
                    if (v2_0.getChildCount() > 0) {
                        v0_2.addAll(com.yunke.helper.accessibility.n.F(v2_0, p5));
                    }
                }
                v1++;
            }
            return v0_2;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static Boolean F0(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        if (p4 != null) {
            int v5_8 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p5);
            android.graphics.Rect v0_3 = new android.graphics.Rect();
            p4.getBoundsInScreen(v0_3);
            Boolean v4_1 = v5_8.iterator();
            while (v4_1.hasNext()) {
                int v5_3 = ((android.view.accessibility.AccessibilityNodeInfo) v4_1.next());
                int v1_1 = new android.graphics.Rect();
                v5_3.getBoundsInScreen(v1_1);
                if ((com.yunke.helper.accessibility.n.o((v0_3.top + (v0_3.height() / 2)), (v1_1.top + (v1_1.height() / 2)))) && (v0_3.left > v1_1.right)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } else {
            return 0;
        }
    }

    public static boolean F1(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return p2.performAction(8192);
            } else {
                com.yunke.helper.accessibility.n.x0(p2);
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo G(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            int v0_1 = 0;
            while ((p4 != null) && (v0_1 < p4.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = p4.getChild(v0_1);
                if (v2_0 != null) {
                    if (!android.text.TextUtils.equals(p5, v2_0.getClassName())) {
                        if (v2_0.getChildCount() > 0) {
                            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.G(v2_0, p5);
                            if (v2_1 != null) {
                                return v2_1;
                            }
                        }
                    } else {
                        return v2_0;
                    }
                }
                v0_1++;
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean G0(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        if (p5) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                if (!p5.isClickable()) {
                    boolean v5_1 = p5.getParent();
                    if (!v5_1) {
                        return 0;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v5_1);
                    }
                } else {
                    if ((!p5.performAction(16)) && (com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a()))) {
                        return 0;
                    }
                }
                return 1;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                boolean v5_7 = com.yunke.helper.accessibility.n.j0(p5);
                int v3_1 = v5_7.top;
                com.yunke.helper.accessibility.n.u0(v5_7.centerX(), (v3_1 + ((v5_7.bottom - v3_1) / 5)));
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean G1(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            try {
                return p2.performAction(4096);
            } catch (Exception v2_2) {
                v2_2.toString();
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo H(android.view.accessibility.AccessibilityNodeInfo p5, String p6, String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (p5 != null)) {
            int v0_1 = 0;
            while (v0_1 < p5.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = p5.getChild(v0_1);
                if (v2_0 != null) {
                    boolean v3_0 = v2_0.getText();
                    if ((!android.text.TextUtils.equals(p6, v2_0.getClassName())) || ((!v3_0) || (!android.text.TextUtils.equals(p7, v3_0)))) {
                        if (v2_0.getChildCount() > 0) {
                            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.H(v2_0, p6, p7);
                            if (v2_1 != null) {
                                return v2_1;
                            }
                        }
                    } else {
                        return v2_0;
                    }
                }
                v0_1++;
            }
        }
        return 0;
    }

    public static boolean H0(android.accessibilityservice.AccessibilityService p4)
    {
        if (p4 != 0) {
            java.util.Iterator v1_4 = ((android.view.accessibility.AccessibilityManager) p4.getSystemService("accessibility"));
            int v4_2 = p4.getServiceInfo();
            if (v4_2 != 0) {
                java.util.Iterator v1_1 = v1_4.getEnabledAccessibilityServiceList(16).iterator();
                while (v1_1.hasNext()) {
                    if (((android.accessibilityservice.AccessibilityServiceInfo) v1_1.next()).getId().equals(v4_2.getId())) {
                        return 1;
                    }
                }
                com.yunke.helper.accessibility.n.E0();
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean H1(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != 0) {
            if (!p2.isClickable()) {
                return 0;
            } else {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    return p2.performAction(16);
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    int v2_2 = com.yunke.helper.accessibility.n.j0(p2);
                    int v1_0 = v2_2.top;
                    com.yunke.helper.accessibility.n.u0(v2_2.centerX(), (v1_0 + ((v2_2.bottom - v1_0) / 5)));
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo I(String p1)
    {
        return com.yunke.helper.accessibility.n.G(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p1);
    }

    public static void I0(android.app.Activity p2)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent("android.settings.ACCESSIBILITY_SETTINGS");
            v0_1.addFlags(268435456);
        } catch (Exception) {
            return;
        }
        if (p2 != null) {
            p2.startActivity(v0_1);
            return;
        } else {
            com.yunke.helper.a0.n().p().a().startActivity(v0_1);
            return;
        }
    }

    public static void I1(android.view.accessibility.AccessibilityNodeInfo p0)
    {
        if (p0 != null) {
            p0.recycle();
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo J(String p1, String p2)
    {
        return com.yunke.helper.accessibility.n.H(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p1, p2);
    }

    public static void J0(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (p2 != null) {
            if (p3 != 0) {
                try {
                    if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                        android.os.Bundle v0_5 = p2.getClassName();
                        if ((v0_5 != null) && (android.text.TextUtils.equals("android.widget.EditText", v0_5))) {
                            android.os.Bundle v0_2 = new android.os.Bundle();
                            v0_2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p3);
                            p2.performAction(2097152, v0_2);
                        }
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.s0(p2, p3);
                        return;
                    }
                } catch (Exception v2_1) {
                    v2_1.toString();
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo K(android.view.accessibility.AccessibilityNodeInfo p4, String p5, String p6)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                int v1_1 = 0;
                while ((p4 != null) && (v1_1 < p4.getChildCount())) {
                    android.view.accessibility.AccessibilityNodeInfo v2_0 = p4.getChild(v1_1);
                    if (v2_0 != null) {
                        if (!android.text.TextUtils.equals(p5, v2_0.getClassName())) {
                            if (v2_0.getChildCount() > 0) {
                                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.K(v2_0, p5, p6);
                                if (v2_1 != null) {
                                    return v2_1;
                                }
                            }
                        } else {
                            if ((v2_0.getText() == null) || (!v2_0.getText().toString().startsWith(p6))) {
                                if ((v2_0.getContentDescription() == null) || (!v2_0.getContentDescription().toString().startsWith(p6))) {
                                    v1_1++;
                                }
                            } else {
                            }
                            return v2_0;
                        }
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static void K0(android.accessibilityservice.AccessibilityService p1)
    {
        if (p1 != null) {
            p1.performGlobalAction(1);
            return;
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo L(String p1, String p2)
    {
        return com.yunke.helper.accessibility.n.K(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p1, p2);
    }

    public static boolean L0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (com.yunke.helper.accessibility.n.o0() != null) {
                return com.yunke.helper.accessibility.n.o0().performGlobalAction(1);
            } else {
                return 0;
            }
        } else {
            com.yunke.util.InjectSdkHelper.a("Pback", new com.yunke.helper.accessibility.b());
            return 1;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo M(String p4, String p5)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p4)) {
                if (!android.text.TextUtils.isEmpty(p5)) {
                    android.view.accessibility.AccessibilityNodeInfo v1_6 = com.yunke.helper.accessibility.n.o0();
                    if (v1_6 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v1_0 = v1_6.getRootInActiveWindow();
                        if (v1_0 != null) {
                            java.util.Iterator v4_1 = com.yunke.helper.accessibility.n.F(v1_0, p4);
                            if (v4_1 == null) {
                                return 0;
                            } else {
                                java.util.Iterator v4_2 = v4_1.iterator();
                                while (v4_2.hasNext()) {
                                    android.view.accessibility.AccessibilityNodeInfo v1_4 = ((android.view.accessibility.AccessibilityNodeInfo) v4_2.next());
                                    boolean v2_0 = com.yunke.helper.accessibility.n.g0(v1_4);
                                    if ((v1_4 != null) && ((!android.text.TextUtils.isEmpty(v2_0)) && (v2_0.contains(p5)))) {
                                        return v1_4;
                                    }
                                }
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            }
        } catch (java.util.Iterator v4_3) {
            v4_3.toString();
            return 0;
        }
        return 0;
    }

    public static boolean M0(String p0)
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.p(p0)) {
            return 0;
        } else {
            return com.yunke.helper.accessibility.n.L0();
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo N(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (p2 != null) {
            try {
                if (p3 != 0) {
                    if (!android.text.TextUtils.isEmpty(p3)) {
                        android.view.accessibility.AccessibilityNodeInfo v2_3 = p2.findAccessibilityNodeInfosByViewId(p3);
                        if ((v2_3 != null) && (!v2_3.isEmpty())) {
                            return ((android.view.accessibility.AccessibilityNodeInfo) v2_3.get(0));
                        }
                    } else {
                    }
                }
            } catch (Exception) {
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static void N0(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            try {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    if (!p2.isClickable()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_4 = p2.getParent();
                        if (v2_4 != null) {
                            com.yunke.helper.accessibility.n.N0(v2_4);
                        }
                        return;
                    } else {
                        if ((!p2.performAction(16)) && (com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a()))) {
                            com.yunke.helper.accessibility.n.V0(p2);
                            return;
                        }
                    }
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.j0(p2);
                    com.yunke.helper.accessibility.n.u0(v2_1.centerX(), v2_1.centerY());
                    return;
                }
            } catch (android.view.accessibility.AccessibilityNodeInfo v2_3) {
                v2_3.toString();
            }
            return;
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo O(String p2)
    {
        if (p2 != null) {
            try {
                if (!android.text.TextUtils.isEmpty(p2)) {
                    int v1_3 = com.yunke.helper.accessibility.n.o0();
                    if (v1_3 != 0) {
                        int v1_4 = v1_3.getRootInActiveWindow();
                        if (v1_4 != 0) {
                            android.view.accessibility.AccessibilityNodeInfo v2_1 = v1_4.findAccessibilityNodeInfosByViewId(p2);
                            if ((v2_1 != null) && (!v2_1.isEmpty())) {
                                return ((android.view.accessibility.AccessibilityNodeInfo) v2_1.get(0));
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            } catch (android.view.accessibility.AccessibilityNodeInfo v2_4) {
                v2_4.toString();
            }
        }
        return 0;
    }

    public static void O0(String p0)
    {
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(p0));
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo P(String p2, int p3)
    {
        if ((p2 != null) && (!android.text.TextUtils.isEmpty(p2))) {
            if (p3 >= 0) {
                int v1_3 = com.yunke.helper.accessibility.n.o0();
                if (v1_3 != 0) {
                    int v1_0 = v1_3.getRootInActiveWindow();
                    if (v1_0 != 0) {
                        try {
                            android.view.accessibility.AccessibilityNodeInfo v2_1 = v1_0.findAccessibilityNodeInfosByViewId(p2);
                        } catch (android.view.accessibility.AccessibilityNodeInfo v2_2) {
                            v2_2.toString();
                        }
                        if ((v2_1 != null) && (v2_1.size() > p3)) {
                            return ((android.view.accessibility.AccessibilityNodeInfo) v2_1.get(p3));
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public static boolean P0(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (p3) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                if (!p3.isClickable()) {
                    boolean v3_1 = p3.getParent();
                    if (!v3_1) {
                        return 0;
                    } else {
                        return com.yunke.helper.accessibility.n.P0(v3_1);
                    }
                } else {
                    return p3.performAction(16);
                }
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                boolean v3_4 = com.yunke.helper.accessibility.n.j0(p3);
                int v2_0 = v3_4.top;
                com.yunke.helper.accessibility.n.u0(v3_4.centerX(), (v2_0 + ((v3_4.bottom - v2_0) / 5)));
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo Q(android.view.accessibility.AccessibilityNodeInfo p2, String p3, int p4)
    {
        if (p2 != null) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                if (p4 >= 0) {
                    try {
                        android.view.accessibility.AccessibilityNodeInfo v2_4 = p2.findAccessibilityNodeInfosByViewId(p3);
                    } catch (android.view.accessibility.AccessibilityNodeInfo v2_1) {
                        v2_1.toString();
                        return 0;
                    }
                    if (v2_4 == null) {
                        return 0;
                    } else {
                        int v3_1 = 0;
                        while (v3_1 < v2_4.size()) {
                            if (v3_1 != p4) {
                                v3_1++;
                            } else {
                                return ((android.view.accessibility.AccessibilityNodeInfo) v2_4.get(v3_1));
                            }
                        }
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void Q0(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            try {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    if (!p2.isClickable()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_4 = p2.getParent();
                        if (v2_4 != null) {
                            com.yunke.helper.accessibility.n.N0(v2_4);
                            com.yunke.helper.accessibility.n.N0(v2_4);
                        }
                        return;
                    } else {
                        if ((!p2.performAction(16)) && (com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a()))) {
                            com.yunke.helper.accessibility.n.V0(p2);
                            com.yunke.helper.accessibility.n.V0(p2);
                            return;
                        }
                    }
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.j0(p2);
                    com.yunke.helper.accessibility.n.v0(v2_1.centerX(), v2_1.centerY());
                    return;
                }
            } catch (android.view.accessibility.AccessibilityNodeInfo v2_3) {
                v2_3.toString();
            }
            return;
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo R(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        if (p1 != null) {
            android.view.accessibility.AccessibilityNodeInfo v1_3 = p1.findAccessibilityNodeInfosByText(p2);
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                return ((android.view.accessibility.AccessibilityNodeInfo) v1_3.get(0));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void R0(android.view.accessibility.AccessibilityNodeInfo p8)
    {
        if (p8 != null) {
            try {
                int v0_0 = com.yunke.helper.accessibility.n.o0();
            } catch (int v0_3) {
                v0_3.toString();
                return;
            }
            if (v0_0 != 0) {
                int v1_7 = new android.graphics.Rect();
                p8.getBoundsInScreen(v1_7);
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    android.accessibilityservice.GestureDescription v8_2 = new android.accessibilityservice.GestureDescription$Builder();
                    android.graphics.Path v3_1 = new android.graphics.Path();
                    v3_1.moveTo(((float) v1_7.centerX()), ((float) v1_7.centerY()));
                    v8_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 0, 100));
                    v0_0.dispatchGesture(v8_2.build(), 0, 0);
                    return;
                } else {
                    int v0_1 = v1_7.top;
                    com.yunke.helper.accessibility.n.u0(v1_7.centerX(), (v0_1 + ((v1_7.bottom - v0_1) / 5)));
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo S(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (p2 != null) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                try {
                    android.view.accessibility.AccessibilityNodeInfo v2_4 = p2.findAccessibilityNodeInfosByText(p3);
                } catch (android.view.accessibility.AccessibilityNodeInfo v2_3) {
                    v2_3.toString();
                    return 0;
                }
                if (v2_4 != null) {
                    if (!v2_4.isEmpty()) {
                        return ((android.view.accessibility.AccessibilityNodeInfo) v2_4.get(0));
                    } else {
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void S0(float p2, float p3)
    {
        com.yunke.helper.accessibility.n.U0(p2, p3, Boolean.TRUE, Boolean.FALSE);
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo T(String p2)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p2)) {
                int v1_3 = com.yunke.helper.accessibility.n.o0();
                if (v1_3 != 0) {
                    int v1_4 = v1_3.getRootInActiveWindow();
                    if (v1_4 != 0) {
                        android.view.accessibility.AccessibilityNodeInfo v2_1 = v1_4.findAccessibilityNodeInfosByText(p2);
                        if (v2_1 != null) {
                            if (!v2_1.isEmpty()) {
                                return ((android.view.accessibility.AccessibilityNodeInfo) v2_1.get(0));
                            } else {
                            }
                        }
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } catch (android.view.accessibility.AccessibilityNodeInfo v2_4) {
            v2_4.toString();
        }
        return 0;
    }

    public static void T0(float p7, float p8, long p9)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            try {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    long v0_7 = new android.accessibilityservice.GestureDescription$Builder();
                    android.graphics.Path v2_0 = new android.graphics.Path();
                    v2_0.moveTo(p7, p8);
                    v0_7.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_0, 0, p9));
                    com.yunke.helper.accessibility.n.o0().dispatchGesture(v0_7.build(), 0, 0);
                    return;
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    com.yunke.helper.accessibility.n.D0(((int) p7), ((int) p8), Long.valueOf(p9));
                    return;
                }
            } catch (long v0_4) {
                v0_4.toString();
            }
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo U(android.view.accessibility.AccessibilityNodeInfo p2, String p3, String p4)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                if (!android.text.TextUtils.isEmpty(p4)) {
                    android.view.accessibility.AccessibilityNodeInfo v0_6 = com.yunke.helper.accessibility.n.o0();
                    if (v0_6 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v0_0 = v0_6.getRootInActiveWindow();
                        if (v0_0 != null) {
                            java.util.Iterator v3_1 = com.yunke.helper.accessibility.n.F(v0_0, p3);
                            if (v3_1 == null) {
                                return 0;
                            } else {
                                java.util.Iterator v3_2 = v3_1.iterator();
                                while (v3_2.hasNext()) {
                                    android.view.accessibility.AccessibilityNodeInfo v0_4 = ((android.view.accessibility.AccessibilityNodeInfo) v3_2.next());
                                    if ((v0_4 != null) && ((!android.text.TextUtils.isEmpty(v0_4.getViewIdResourceName())) && (v0_4.getViewIdResourceName().contains(p4)))) {
                                        return v0_4;
                                    }
                                }
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            }
        } catch (java.util.Iterator v3_3) {
            v3_3.toString();
            return 0;
        }
        return 0;
    }

    public static void U0(float p6, float p7, Boolean p8, Boolean p9)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            try {
                if ((!p8.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                    long v8_2 = new android.accessibilityservice.GestureDescription$Builder();
                    android.graphics.Path v1_1 = new android.graphics.Path();
                    v1_1.moveTo(p6, p7);
                    v8_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v1_1, 0, 100));
                    com.yunke.helper.accessibility.n.o0().dispatchGesture(v8_2.build(), 0, 0);
                    return;
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    com.yunke.helper.accessibility.n.u0(((int) p6), ((int) p7));
                    return;
                }
            } catch (android.accessibilityservice.GestureDescription$StrokeDescription v0_2) {
                v0_2.toString();
            }
        }
        return;
    }

    public static java.util.List V(String p2)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        try {
            if (!android.text.TextUtils.isEmpty(p2)) {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.o0();
                if (v1_1 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v1_2 = v1_1.getRootInActiveWindow();
                    if (v1_2 != null) {
                        java.util.List v2_1 = v1_2.findAccessibilityNodeInfosByText(p2);
                        if (v2_1 != null) {
                            return v2_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            } else {
                return v0_1;
            }
        } catch (java.util.List v2_2) {
            v2_2.toString();
        }
        return v0_1;
    }

    public static void V0(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        com.yunke.helper.accessibility.n.X0(p2, Boolean.TRUE, Boolean.FALSE);
        return;
    }

    public static java.util.List W(String p2)
    {
        if ((p2 != null) && (!android.text.TextUtils.isEmpty(p2))) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            try {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.o0();
            } catch (java.util.List v2_2) {
                v2_2.toString();
                return v0_2;
            }
            if (v1_1 != null) {
                android.view.accessibility.AccessibilityNodeInfo v1_0 = v1_1.getRootInActiveWindow();
                if (v1_0 == null) {
                    return v0_2;
                } else {
                    java.util.List v2_1 = v1_0.findAccessibilityNodeInfosByViewId(p2);
                    if (v2_1 == null) {
                        return v0_2;
                    } else {
                        v0_2.addAll(v2_1);
                        return v0_2;
                    }
                }
            } else {
                return v0_2;
            }
        } else {
            return 0;
        }
    }

    public static void W0(android.view.accessibility.AccessibilityNodeInfo p7, long p8)
    {
        if ((p7 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                float v0_5 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_5);
            } catch (float v0_6) {
                v0_6.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                v2_1.moveTo((((float) v0_5.left) + (((float) v0_5.width()) / 1073741824)), (((float) v0_5.top) + (((float) v0_5.height()) / 1073741824)));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, p8));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                int v8_2 = v0_5.top;
                com.yunke.helper.accessibility.n.u0(v0_5.centerX(), (v8_2 + ((v0_5.bottom - v8_2) / 5)));
                return;
            }
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo X(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        try {
            if (p3 != 0) {
                if (!android.text.TextUtils.isEmpty(p3)) {
                    if (p2 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v2_3 = p2.findAccessibilityNodeInfosByViewId(p3);
                        if ((v2_3 != null) && (!v2_3.isEmpty())) {
                            return ((android.view.accessibility.AccessibilityNodeInfo) v2_3.get(0));
                        }
                    }
                } else {
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    public static void X0(android.view.accessibility.AccessibilityNodeInfo p7, Boolean p8, Boolean p9)
    {
        if (p7 != 0) {
            try {
                if (com.yunke.helper.accessibility.n.o0() != null) {
                    float v0_5 = new android.graphics.Rect();
                    p7.getBoundsInScreen(v0_5);
                    android.accessibilityservice.GestureDescription$StrokeDescription v1_4 = new StringBuilder();
                    v1_4.append("isWx");
                    v1_4.append(p8);
                    v1_4.append("---isQW");
                    v1_4.append(p9);
                    com.yunke.util.j.c("执行操作", v1_4.toString());
                    if ((!p8.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                        int v7_5 = new android.accessibilityservice.GestureDescription$Builder();
                        android.graphics.Path v2_3 = new android.graphics.Path();
                        v2_3.moveTo((((float) v0_5.left) + (((float) v0_5.width()) / 1073741824)), (((float) v0_5.top) + (((float) v0_5.height()) / 1073741824)));
                        v7_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_3, 0, 100));
                        com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_5.build(), 0, 0);
                        return;
                    } else {
                        if (com.yunke.util.NotificationPopupHandlingState.c()) {
                            com.yunke.helper.w0.h(2000);
                        }
                        int v8_5 = v0_5.top;
                        com.yunke.helper.accessibility.n.u0(v0_5.centerX(), (v8_5 + ((v0_5.bottom - v8_5) / 5)));
                        return;
                    }
                } else {
                }
            } catch (float v0_6) {
                v0_6.toString();
            }
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo Y(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        try {
            if (p1 != null) {
                android.view.accessibility.AccessibilityNodeInfo v1_3 = p1.findAccessibilityNodeInfosByText(p2);
                if (v1_3 != null) {
                    if (!v1_3.isEmpty()) {
                        return ((android.view.accessibility.AccessibilityNodeInfo) v1_3.get(0));
                    } else {
                    }
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    public static void Y0(com.yunke.rpa.uni.UiObject p7)
    {
        if ((p7 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                int v0_9 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_9);
            } catch (int v0_10) {
                v0_10.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                v2_1.moveTo((((float) (v0_9.left + v0_9.right)) / 1073741824), (((float) (v0_9.top + v0_9.bottom)) / 1073741824));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, 100));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                int v1_8 = v0_9.top;
                com.yunke.helper.accessibility.n.u0(v0_9.centerX(), (v1_8 + ((v0_9.bottom - v1_8) / 5)));
                return;
            }
        }
        return;
    }

    public static java.util.List Z(android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        if ((p2 != null) && (!android.text.TextUtils.isEmpty(p2))) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            try {
                if (p1 != null) {
                    java.util.List v1_2 = p1.findAccessibilityNodeInfosByViewId(p2);
                    if (v1_2 != null) {
                        v0_2.addAll(v1_2);
                    }
                }
            } catch (Exception) {
            }
            return v0_2;
        } else {
            return 0;
        }
    }

    public static void Z0(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        if ((p7 != null) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                android.accessibilityservice.AccessibilityService v0_8 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_8);
            } catch (android.accessibilityservice.AccessibilityService v0_7) {
                v0_7.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                android.accessibilityservice.GestureDescription v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                v2_1.moveTo((((float) v0_8.left) + (((float) v0_8.width()) / 1073741824)), (((float) v0_8.top) + (((float) v0_8.height()) / 1073741824)));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, 1000));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                com.yunke.helper.accessibility.n.C0(v0_8.centerX(), v0_8.centerY());
                return;
            }
        }
        return;
    }

    public static synthetic void a(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectGuestScrollRight--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String a0(android.view.accessibility.AccessibilityNodeInfo p9, java.util.List p10)
    {
        String v0 = "";
        try {
            if ((p9 != null) && ((p10 != null) && (!p10.isEmpty()))) {
                android.graphics.Rect v1_2 = new android.graphics.Rect();
                p9.getBoundsInScreen(v1_2);
                java.util.Iterator v10_1 = p10.iterator();
                android.view.accessibility.AccessibilityNodeInfo v2 = 0;
                int v3 = 2147483647;
                while (v10_1.hasNext()) {
                    android.view.accessibility.AccessibilityNodeInfo v4_2 = ((android.view.accessibility.AccessibilityNodeInfo) v10_1.next());
                    if ((v4_2 != null) && (v4_2 != p9)) {
                        int v5_1 = new android.graphics.Rect();
                        v4_2.getBoundsInScreen(v5_1);
                        int v6_1 = (v1_2.left - v5_1.right);
                        int v7_2 = (v5_1.left - v1_2.right);
                        if ((v6_1 < 0) || (v6_1 > 40)) {
                            if ((v7_2 >= 0) && (v7_2 <= 40)) {
                                v6_1 = v7_2;
                            }
                        }
                        if ((v5_1.top < v1_2.bottom) && ((v5_1.bottom > v1_2.top) && (v6_1 < v3))) {
                            v2 = v4_2;
                            v3 = v6_1;
                        }
                    }
                }
                if (v2 != null) {
                    CharSequence v9_1 = v2.getText();
                    if (v9_1 != null) {
                        v0 = v9_1.toString();
                    } else {
                    }
                } else {
                    return "";
                }
            }
        } catch (Exception) {
        }
        return v0;
    }

    public static void a1(android.view.accessibility.AccessibilityNodeInfo p7, long p8)
    {
        if ((p7 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                int v0_5 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_5);
            } catch (int v0_7) {
                v0_7.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                v2_1.moveTo((((float) v0_5.left) + (((float) v0_5.width()) / 1073741824)), (((float) v0_5.top) + (((float) v0_5.height()) / 1073741824)));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, p8));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                com.yunke.helper.accessibility.n.D0(v0_5.centerX(), v0_5.centerY(), Long.valueOf(p8));
                return;
            }
        }
        return;
    }

    public static synthetic void b(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectClearInputText--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String b0(String p1)
    {
        return com.yunke.helper.accessibility.n.c0(p1, com.yunke.helper.accessibility.n.p());
    }

    public static void b1(com.yunke.rpa.uni.UiObject p2, long p3)
    {
        com.yunke.helper.accessibility.n.c1(p2, p3, Boolean.TRUE, Boolean.FALSE);
        return;
    }

    public static synthetic void c(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectClick--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String c0(String p3, java.util.List p4)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            try {
                String v0_6 = com.yunke.helper.accessibility.n.o0();
            } catch (java.util.Iterator v3_3) {
                v3_3.getMessage();
                return "";
            }
            if (v0_6 != null) {
                String v0_7 = v0_6.getRootInActiveWindow();
                if (v0_7 != null) {
                    java.util.Iterator v3_1 = v0_7.findAccessibilityNodeInfosByText(p3);
                    if (v3_1 != null) {
                        if (!v3_1.isEmpty()) {
                            java.util.Iterator v3_2 = v3_1.iterator();
                            while (v3_2.hasNext()) {
                                String v0_4 = ((android.view.accessibility.AccessibilityNodeInfo) v3_2.next());
                                if (v0_4 != null) {
                                    String v0_5 = com.yunke.helper.accessibility.n.a0(v0_4, p4);
                                    if (!android.text.TextUtils.isEmpty(v0_5)) {
                                        return v0_5;
                                    }
                                } else {
                                }
                            }
                            return "";
                        } else {
                        }
                    }
                    return "";
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public static void c1(com.yunke.rpa.uni.UiObject p6, long p7, Boolean p9, Boolean p10)
    {
        if ((p6 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                float v10_4 = new android.graphics.Rect();
                p6.getBoundsInScreen(v10_4);
            } catch (long v0_3) {
                v0_3.toString();
            }
            if ((!p9.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                int v6_4 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v1_1 = new android.graphics.Path();
                v1_1.moveTo(((float) v10_4.centerX()), ((float) v10_4.centerY()));
                v6_4.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v1_1, 0, p7));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v6_4.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                com.yunke.helper.accessibility.n.D0(v10_4.centerX(), v10_4.centerY(), Long.valueOf(p7));
                return;
            }
        }
        return;
    }

    public static synthetic void d(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---performBack--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo d0(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (p2 != null) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                if (!android.text.TextUtils.equals(p3, p2.getClassName())) {
                    return com.yunke.helper.accessibility.n.d0(p2.getParent(), p3);
                } else {
                    return p2;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void d1(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        if ((p7 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                int v0_9 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_9);
            } catch (int v0_10) {
                v0_10.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                v2_1.moveTo(((float) com.yunke.helper.accessibility.n.k0(v0_9.left, v0_9.right)), ((float) com.yunke.helper.accessibility.n.k0(v0_9.top, v0_9.bottom)));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, 100));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                int v1_7 = v0_9.top;
                com.yunke.helper.accessibility.n.u0(v0_9.centerX(), (v1_7 + ((v0_9.bottom - v1_7) / 5)));
                return;
            }
        }
        return;
    }

    public static synthetic void e(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---ScrollBackward--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo e0(String p4)
    {
        if (p4 != null) {
            try {
                if (!android.text.TextUtils.isEmpty(p4)) {
                    java.util.Iterator v1_2 = com.yunke.helper.accessibility.n.o0();
                    if (v1_2 != null) {
                        java.util.Iterator v1_3 = v1_2.getWindows();
                        if ((v1_3 != null) && (v1_3.size() > 0)) {
                            java.util.Iterator v1_0 = v1_3.iterator();
                            while (v1_0.hasNext()) {
                                java.util.List v2_3 = ((android.view.accessibility.AccessibilityWindowInfo) v1_0.next());
                                if ((v2_3 != null) && (v2_3.getRoot() != null)) {
                                    java.util.List v2_5 = v2_3.getRoot().findAccessibilityNodeInfosByViewId(p4);
                                    if ((v2_5 != null) && (v2_5.size() > 0)) {
                                        return ((android.view.accessibility.AccessibilityNodeInfo) v2_5.get(0));
                                    }
                                }
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            } catch (android.view.accessibility.AccessibilityNodeInfo v4_4) {
                v4_4.toString();
            }
        }
        return 0;
    }

    public static void e1(android.view.accessibility.AccessibilityNodeInfo p7, int p8)
    {
        if ((p7 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            try {
                int v0_7 = new android.graphics.Rect();
                p7.getBoundsInScreen(v0_7);
            } catch (int v0_10) {
                v0_10.toString();
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v7_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_1 = new android.graphics.Path();
                android.accessibilityservice.GestureDescription$StrokeDescription v1_0 = v0_7.right;
                long v3_0 = v0_7.left;
                v2_1.moveTo(((float) com.yunke.helper.accessibility.n.k0(v3_0, (v1_0 - ((v1_0 - v3_0) / p8)))), ((float) com.yunke.helper.accessibility.n.k0(v0_7.top, v0_7.bottom)));
                v7_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, 100));
                com.yunke.helper.accessibility.n.o0().dispatchGesture(v7_2.build(), 0, 0);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.helper.w0.h(2000);
                }
                int v8_4 = v0_7.top;
                com.yunke.helper.accessibility.n.u0(v0_7.centerX(), (v8_4 + ((v0_7.bottom - v8_4) / 5)));
                return;
            }
        }
        return;
    }

    public static synthetic void f(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectAddInputText--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String f0(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        try {
            if (p2 != null) {
                if (p2.getContentDescription() != null) {
                    return p2.getContentDescription().toString();
                } else {
                }
            }
        } catch (Exception) {
        }
        return "";
    }

    public static void f1(String p0)
    {
        com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(p0));
        return;
    }

    public static synthetic void g(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectLongClick--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String g0(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        try {
            if (p2 != null) {
                if (p2.getText() != null) {
                    return p2.getText().toString();
                } else {
                }
            }
        } catch (Exception) {
        }
        return "";
    }

    public static boolean g1(float p3, float p4, float p5, float p6, float p7, float p8)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            try {
                Exception v0_3 = new android.accessibilityservice.GestureDescription$Builder();
                android.accessibilityservice.AccessibilityService v4_3 = new android.graphics.Path();
                v4_3.moveTo(p3, p4);
                v4_3.lineTo(p5, p6);
                v4_3.lineTo(p7, p8);
                v0_3.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v4_3, 10, 1500));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v0_3.build(), 0, 0);
            } catch (Exception v0_1) {
                v0_1.toString();
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void h(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---ScrollForward--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String h0(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (p2 != null) {
            try {
                if (!android.text.TextUtils.isEmpty(p3)) {
                    String v2_6 = p2.findAccessibilityNodeInfosByViewId(p3);
                    if ((v2_6 != null) && (!v2_6.isEmpty())) {
                        String v2_3 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v2_6.get(0)));
                        if (!android.text.TextUtils.isEmpty(v2_3)) {
                            return v2_3.trim();
                        }
                    }
                } else {
                    return 0;
                }
            } catch (String v2_5) {
                v2_5.toString();
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean h1(float p8, float p9, float p10, float p11)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                android.accessibilityservice.GestureDescription$Builder v0_5 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v3_1 = new android.graphics.Path();
                v3_1.moveTo(p8, p9);
                v3_1.lineTo(p10, p11);
                v0_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 10, 400));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v0_5.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.y0(((int) p8), ((int) p9), ((int) p10), ((int) p11));
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void i(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---ScrollForward--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String i0(String p2)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p2)) {
                boolean v1_4 = com.yunke.helper.accessibility.n.o0();
                if (v1_4) {
                    boolean v1_5 = v1_4.getRootInActiveWindow();
                    if (v1_5) {
                        String v2_1 = v1_5.findAccessibilityNodeInfosByViewId(p2);
                        if ((v2_1 != null) && (!v2_1.isEmpty())) {
                            String v2_4 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v2_1.get(0)));
                            if (!android.text.TextUtils.isEmpty(v2_4)) {
                                return v2_4.trim();
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } catch (String v2_6) {
            v2_6.toString();
        }
        return 0;
    }

    public static boolean i1(int p2, int p3, int p4)
    {
        return com.yunke.helper.accessibility.n.k1(p2, p3, p4, Boolean.TRUE, Boolean.FALSE);
    }

    public static synthetic void j(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---ScrollForward--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static android.graphics.Rect j0(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        android.graphics.Rect v0_1 = new android.graphics.Rect();
        p1.getBoundsInScreen(v0_1);
        return v0_1;
    }

    public static boolean j1(int p8, int p9, int p10, long p11)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                boolean v8_2 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v3_1 = new android.graphics.Path();
                v3_1.moveTo(((float) p8), ((float) p9));
                v3_1.lineTo(((float) p8), ((float) p10));
                v8_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 0, p11));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v8_2.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.w0(p8, p9, p8, p10, p11);
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void k(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectLongClick--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static int k0(int p1, int p2)
    {
        if (p2 > p1) {
            try {
                return (new java.util.Random().nextInt((p2 - p1)) + p1);
            } catch (Exception v2_4) {
                v2_4.toString();
                return p1;
            }
        } else {
            return p1;
        }
    }

    public static boolean k1(int p8, int p9, int p10, Boolean p11, Boolean p12)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            android.accessibilityservice.GestureDescription$StrokeDescription v2_3 = new StringBuilder();
            v2_3.append("isWx");
            v2_3.append(p11);
            v2_3.append("---isQW");
            v2_3.append(p12);
            com.yunke.util.j.c("执行操作", v2_3.toString());
            if ((!p11.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                android.accessibilityservice.GestureDescription$Builder v11_5 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v3_2 = new android.graphics.Path();
                v3_2.moveTo(((float) p8), ((float) p9));
                v3_2.lineTo(((float) p8), ((float) p10));
                v11_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_2, 0, 150));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v11_5.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.y0(p8, p9, p8, p10);
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void l(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectClick--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static long l0(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        long v0_0 = com.yunke.helper.accessibility.n.b;
        if (v0_0 != 0) {
            try {
                return v0_0.getLong(p3);
            } catch (Exception) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static boolean l1(android.view.accessibility.AccessibilityNodeInfo p8)
    {
        if (com.yunke.helper.accessibility.n.o0() != null) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                boolean v8_9 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v3_1 = new android.graphics.Path();
                v3_1.moveTo(1128792064, 1153138688);
                v3_1.lineTo(1128792064, 1140457472);
                v8_9.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 0, 100));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v8_9.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.y0(200, 1500, 200, 500);
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void m(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        if (!p2.j()) {
            String v1_3 = new StringBuilder();
            v1_3.append("---injectGuestScrollRight--");
            v1_3.append(com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.util.j.d(v1_3.toString());
        }
        return;
    }

    public static String m0(android.view.accessibility.AccessibilityNodeInfo p0)
    {
        return p0.getViewIdResourceName();
    }

    public static boolean m1(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return com.yunke.helper.accessibility.n.n1(p1, Boolean.TRUE);
    }

    public static void n(android.view.accessibility.AccessibilityNodeInfo p4, String p5, android.content.Context p6)
    {
        if (p4 != null) {
            try {
                if (!android.text.TextUtils.isEmpty(p5)) {
                    if (p6 != null) {
                        android.content.ClipboardManager v6_2 = ((android.content.ClipboardManager) p6.getSystemService("clipboard"));
                        if (v6_2 != null) {
                            char[] v5_1 = p5.toCharArray();
                            int v0_0 = v5_1.length;
                            int v1 = 0;
                            while (v1 < v0_0) {
                                v6_2.setPrimaryClip(android.content.ClipData.newPlainText("label", Character.toString(v5_1[v1])));
                                if (p4.performAction(32768)) {
                                    com.yunke.helper.w0.h(50);
                                    v1++;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception v4_1) {
                v4_1.toString();
            }
            return;
        } else {
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo n0(int p1)
    {
        return com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, p1);
    }

    public static boolean n1(android.view.accessibility.AccessibilityNodeInfo p9, Boolean p10)
    {
        if ((p9 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            float v2_6 = new StringBuilder();
            v2_6.append("isWx");
            v2_6.append(p10);
            com.yunke.util.j.c("执行操作", v2_6.toString());
            int v0_1 = new android.graphics.Rect();
            p9.getBoundsInScreen(v0_1);
            float v2_1 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) + -200);
            if ((!p10.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                int v9_9 = new android.accessibilityservice.GestureDescription$Builder();
                int v4_1 = new android.graphics.Path();
                v4_1.moveTo(((float) v2_1), (((float) v0_1.top) + (((float) v0_1.height()) / 1073741824)));
                v4_1.lineTo(1125515264, (((float) v0_1.top) + (((float) v0_1.height()) / 1073741824)));
                v9_9.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v4_1, 10, 600));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v9_9.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.w0(v2_1, v0_1.centerY(), 150, v0_1.centerY(), 600);
                return 1;
            }
        }
        return 0;
    }

    public static boolean o(int p0, int p1)
    {
        if (Math.abs((p0 - p1)) > 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static android.accessibilityservice.AccessibilityService o0()
    {
        return m3.c.a;
    }

    public static boolean o1(com.yunke.rpa.uni.UiObject p1)
    {
        return com.yunke.helper.accessibility.n.p1(p1, Boolean.TRUE);
    }

    public static java.util.List p()
    {
        try {
            java.util.List v0_0 = com.yunke.helper.accessibility.n.o0();
        } catch (java.util.List v0_1) {
            v0_1.getMessage();
            return java.util.Collections.EMPTY_LIST;
        }
        if (v0_0 != null) {
            return com.yunke.helper.accessibility.n.q(v0_0.getRootInActiveWindow());
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public static void p0()
    {
        try {
            if (com.yunke.helper.accessibility.n.o0() != null) {
                com.yunke.helper.accessibility.n.o0().performGlobalAction(3);
                return;
            }
        } catch (android.accessibilityservice.AccessibilityService v0_1) {
            v0_1.getMessage();
        }
        return;
    }

    public static boolean p1(com.yunke.rpa.uni.UiObject p1, Boolean p2)
    {
        return com.yunke.helper.accessibility.n.q1(p1, p2, Boolean.FALSE);
    }

    public static java.util.List q(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (p5 != null) {
            java.util.HashSet v1_1 = new java.util.HashSet();
            int v2 = 0;
            while (v2 <= 9) {
                try {
                    java.util.Iterator v3_0 = p5.findAccessibilityNodeInfosByText(String.valueOf(v2));
                } catch (java.util.Iterator v3_2) {
                    v3_2.getMessage();
                    v2++;
                }
                if (v3_0 != null) {
                    java.util.Iterator v3_1 = v3_0.iterator();
                    while (v3_1.hasNext()) {
                        com.yunke.helper.accessibility.n.r0(((android.view.accessibility.AccessibilityNodeInfo) v3_1.next()), v1_1, v0_1);
                    }
                } else {
                }
            }
        }
        return v0_1;
    }

    public static void q0(android.view.accessibility.AccessibilityEvent p3, String p4)
    {
        if (p3 != null) {
            try {
                if (p3.getSource() != null) {
                    if (!android.text.TextUtils.isEmpty(p4)) {
                        java.util.List v3_1 = p3.getSource().findAccessibilityNodeInfosByText(p4);
                        if ((v3_1 != null) && (!v3_1.isEmpty())) {
                            int v4_2 = 0;
                            while (v4_2 < v3_1.size()) {
                                android.view.accessibility.AccessibilityNodeInfo v0_3 = ((android.view.accessibility.AccessibilityNodeInfo) v3_1.get(v4_2));
                                if ((v0_3 != null) && ((android.text.TextUtils.equals(v0_3.getClassName(), "android.widget.Button")) && (v0_3.isEnabled()))) {
                                    v0_3.performAction(16);
                                }
                                v4_2++;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                }
            } catch (java.util.List v3_2) {
                v3_2.toString();
            }
        }
        return;
    }

    public static boolean q1(com.yunke.rpa.uni.UiObject p9, Boolean p10, Boolean p11)
    {
        if ((p9 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            float v2_5 = new StringBuilder();
            v2_5.append("isWx");
            v2_5.append(p10);
            v2_5.append("---isQW");
            v2_5.append(p11);
            com.yunke.util.j.c("执行操作", v2_5.toString());
            int v11_3 = new android.graphics.Rect();
            p9.getBoundsInScreen(v11_3);
            float v2_0 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) + -200);
            if ((!p10.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                int v9_9 = new android.accessibilityservice.GestureDescription$Builder();
                int v4_1 = new android.graphics.Path();
                v4_1.moveTo(((float) v2_0), (((float) v11_3.top) + (((float) v11_3.height()) / 1073741824)));
                v4_1.lineTo(1125515264, (((float) v11_3.top) + (((float) v11_3.height()) / 1073741824)));
                v9_9.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v4_1, 10, 600));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v9_9.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.w0(v2_0, v11_3.centerY(), 150, v11_3.centerY(), 600);
                return 1;
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo r(String p4)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p4)) {
                java.util.Iterator v1_3 = com.yunke.helper.accessibility.n.o0();
                if (v1_3 != null) {
                    java.util.Iterator v1_4 = v1_3.getRootInActiveWindow();
                    if (v1_4 != null) {
                        java.util.Iterator v1_0 = com.yunke.helper.accessibility.n.F(v1_4, "android.widget.EditText");
                        if (v1_0 != null) {
                            java.util.Iterator v1_1 = v1_0.iterator();
                            while (v1_1.hasNext()) {
                                android.view.accessibility.AccessibilityNodeInfo v2_3 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.next());
                                if ((v2_3 != null) && (android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v2_3), p4))) {
                                    return v2_3;
                                }
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } catch (Exception v4_1) {
            v4_1.toString();
        }
        return 0;
    }

    private static void r0(android.view.accessibility.AccessibilityNodeInfo p4, java.util.Set p5, java.util.List p6)
    {
        try {
            if (p4 != null) {
                int v1_0 = p4.getText();
                if (v1_0 != 0) {
                    int v1_4 = v1_0.toString();
                    int v2_0 = 0;
                    while (v2_0 < v1_4.length()) {
                        if (!Character.isDigit(v1_4.charAt(v2_0))) {
                            v2_0++;
                        } else {
                            int v2_2 = new android.graphics.Rect();
                            p4.getBoundsInScreen(v2_2);
                            if (v2_2.width() <= 0) {
                                break;
                            }
                            if (v2_2.height() > 0) {
                                StringBuilder v3_5 = new StringBuilder();
                                v3_5.append(v1_4);
                                v3_5.append("_");
                                v3_5.append(v2_2.left);
                                v3_5.append("_");
                                v3_5.append(v2_2.top);
                                v3_5.append("_");
                                v3_5.append(v2_2.right);
                                v3_5.append("_");
                                v3_5.append(v2_2.bottom);
                                if (!p5.add(v3_5.toString())) {
                                    break;
                                }
                                p6.add(p4);
                                return;
                            } else {
                                break;
                            }
                        }
                    }
                } else {
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public static boolean r1(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return com.yunke.helper.accessibility.n.s1(p1, Boolean.TRUE);
    }

    public static android.view.accessibility.AccessibilityNodeInfo s(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            android.view.accessibility.AccessibilityNodeInfo v2_2 = p2.getParent();
            if (v2_2 == null) {
                return 0;
            } else {
                if (!android.text.TextUtils.equals(v2_2.getClassName(), "android.widget.ListView")) {
                    return com.yunke.helper.accessibility.n.s(v2_2);
                } else {
                    return v2_2;
                }
            }
        } else {
            return 0;
        }
    }

    public static void s0(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        try {
            com.yunke.helper.accessibility.n.N0(p2);
            com.yunke.helper.w0.h(1000);
            com.yunke.util.InjectSdkHelper.p("injectAddInputText", p3, new com.yunke.helper.accessibility.m());
            return;
        } catch (String v2_5) {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("---injectAddInputText--error ");
            v3_1.append(com.yunke.util.GsonUtils.a.d(v2_5.getMessage()));
            com.yunke.util.j.d(v3_1.toString());
            return;
        }
    }

    public static boolean s1(android.view.accessibility.AccessibilityNodeInfo p1, Boolean p2)
    {
        return com.yunke.helper.accessibility.n.t1(p1, p2, Boolean.FALSE);
    }

    public static android.view.accessibility.AccessibilityNodeInfo t(android.view.accessibility.AccessibilityNodeInfo p5, String p6)
    {
        if (p5 != null) {
            android.view.accessibility.AccessibilityNodeInfo v6_4 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p6);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            p5.getBoundsInScreen(v1_3);
            java.util.Iterator v5_1 = v6_4.iterator();
            while (v5_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v6_3 = ((android.view.accessibility.AccessibilityNodeInfo) v5_1.next());
                int v2_1 = new android.graphics.Rect();
                v6_3.getBoundsInScreen(v2_1);
                if ((v1_3.bottom > v2_1.bottom) && (v1_3.top < v2_1.top)) {
                    return v6_3;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static void t0(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        try {
            com.yunke.helper.accessibility.n.N0(p2);
            com.yunke.helper.w0.h(1000);
            com.yunke.util.InjectSdkHelper.b("injectClick", p3, new com.yunke.helper.accessibility.k());
            return;
        } catch (String v2_5) {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("---injectClearInputText--error ");
            v3_1.append(com.yunke.util.GsonUtils.a.d(v2_5.getMessage()));
            com.yunke.util.j.d(v3_1.toString());
            return;
        }
    }

    public static boolean t1(android.view.accessibility.AccessibilityNodeInfo p11, Boolean p12, Boolean p13)
    {
        if ((p11 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            int v2_2 = new StringBuilder();
            v2_2.append("isWx");
            v2_2.append(p12);
            v2_2.append("---isQW");
            v2_2.append(p13);
            com.yunke.util.j.c("执行操作", v2_2.toString());
            int v13_3 = new android.graphics.Rect();
            p11.getBoundsInScreen(v13_3);
            int v4 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) + -200);
            if ((!p12.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                int v11_9 = new android.accessibilityservice.GestureDescription$Builder();
                long v6_1 = new android.graphics.Path();
                v6_1.moveTo(1125515264, (((float) v13_3.top) + (((float) v13_3.height()) / 1073741824)));
                v6_1.lineTo(((float) v4), (((float) v13_3.top) + (((float) v13_3.height()) / 1073741824)));
                v11_9.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v6_1, 10, 600));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v11_9.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.w0(150, v13_3.centerY(), v4, v13_3.centerY(), 600);
                return 1;
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo u(android.view.accessibility.AccessibilityNodeInfo p6, String p7)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = 0;
        if (p6 != null) {
            int v7_2 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p7);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            android.graphics.Rect v2_1 = new android.graphics.Rect();
            p6.getBoundsInScreen(v1_3);
            java.util.Iterator v6_1 = v7_2.iterator();
            int v7_1 = -1;
            while (v6_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v6_1.next());
                v3_2.getBoundsInScreen(v2_1);
                int v5 = v2_1.bottom;
                if ((v1_3.top >= v5) && ((v7_1 < 0) || (v5 > v7_1))) {
                    v0 = v3_2;
                    v7_1 = v5;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public static void u0(int p2, int p3)
    {
        try {
            com.yunke.util.InjectSdkHelper.c("injectClick", p2, p3, new com.yunke.helper.accessibility.d());
            return;
        } catch (String v2_4) {
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("---injectClick--error--");
            v3_2.append(com.yunke.util.GsonUtils.a.d(v2_4.getMessage()));
            com.yunke.util.j.d(v3_2.toString());
            return;
        }
    }

    public static boolean u1(com.yunke.rpa.uni.UiObject p1)
    {
        return com.yunke.helper.accessibility.n.v1(p1, Boolean.TRUE);
    }

    public static android.view.accessibility.AccessibilityNodeInfo v(com.yunke.rpa.uni.UiObject p6, String p7)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = 0;
        if (p6 != null) {
            int v7_2 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p7);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            android.graphics.Rect v2_1 = new android.graphics.Rect();
            p6.getBoundsInScreen(v1_3);
            java.util.Iterator v6_1 = v7_2.iterator();
            int v7_1 = -1;
            while (v6_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v6_1.next());
                v3_2.getBoundsInScreen(v2_1);
                int v5 = v2_1.bottom;
                if ((v1_3.top >= v5) && ((v7_1 < 0) || (v5 > v7_1))) {
                    v0 = v3_2;
                    v7_1 = v5;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public static void v0(int p2, int p3)
    {
        try {
            com.yunke.util.InjectSdkHelper.g("injectDoubleClick", p2, p3, new com.yunke.helper.accessibility.l());
            return;
        } catch (String v2_4) {
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("---injectClick--error--");
            v3_2.append(com.yunke.util.GsonUtils.a.d(v2_4.getMessage()));
            com.yunke.util.j.d(v3_2.toString());
            return;
        }
    }

    public static boolean v1(com.yunke.rpa.uni.UiObject p1, Boolean p2)
    {
        return com.yunke.helper.accessibility.n.w1(p1, p2, Boolean.FALSE);
    }

    public static android.view.accessibility.AccessibilityNodeInfo w(android.view.accessibility.AccessibilityNodeInfo p6, String p7)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = 0;
        if (p6 != null) {
            int v7_2 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p7);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            android.graphics.Rect v2_1 = new android.graphics.Rect();
            p6.getBoundsInScreen(v1_3);
            java.util.Iterator v6_1 = v7_2.iterator();
            int v7_1 = -1;
            while (v6_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v6_1.next());
                v3_2.getBoundsInScreen(v2_1);
                int v5 = v2_1.top;
                if ((v1_3.bottom <= v5) && ((v7_1 < 0) || (v5 < v7_1))) {
                    v0 = v3_2;
                    v7_1 = v5;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public static void w0(int p9, int p10, int p11, int p12, long p13)
    {
        Exception v0_1 = new StringBuilder();
        v0_1.append("---injectGuestScroll--");
        v0_1.append(p9);
        v0_1.append("----");
        v0_1.append(p11);
        v0_1.append(p10);
        v0_1.append("----");
        v0_1.append(p12);
        com.yunke.util.j.d(v0_1.toString());
        try {
            if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.util.InjectSdkHelper.B("ScrollForward", p9, p10, p11, p12, p13, new com.yunke.helper.accessibility.i());
                return;
            }
        } catch (Exception v0_5) {
            String v9_1 = v0_5;
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append("---ScrollForward--error");
            v10_2.append(com.yunke.util.GsonUtils.a.d(v9_1.getMessage()));
            com.yunke.util.j.d(v10_2.toString());
        }
        return;
    }

    public static boolean w1(com.yunke.rpa.uni.UiObject p8, Boolean p9, Boolean p10)
    {
        if ((p8 != 0) && (com.yunke.helper.accessibility.n.o0() != null)) {
            int v2_3 = new StringBuilder();
            v2_3.append("isWx");
            v2_3.append(p9);
            v2_3.append("---isQW");
            v2_3.append(p10);
            com.yunke.util.j.c("执行操作", v2_3.toString());
            int v10_3 = new android.graphics.Rect();
            p8.getBoundsInScreen(v10_3);
            int v8_4 = com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a());
            if ((!p9.booleanValue()) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                int v8_9 = new android.accessibilityservice.GestureDescription$Builder();
                int v3_2 = new android.graphics.Path();
                v3_2.moveTo(1125515264, (((float) v10_3.top) + (((float) v10_3.height()) / 1073741824)));
                v3_2.lineTo(((float) (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) + -200)), (((float) v10_3.top) + (((float) v10_3.height()) / 1073741824)));
                v8_9.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_2, 10, 600));
                return com.yunke.helper.accessibility.n.o0().dispatchGesture(v8_9.build(), 0, 0);
            } else {
                com.yunke.helper.accessibility.n.w0(150, v10_3.centerY(), (v8_4 + -200), v10_3.centerY(), 600);
                return 1;
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo x(com.yunke.rpa.uni.UiObject p6, String p7)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = 0;
        if (p6 != null) {
            int v7_2 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p7);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            android.graphics.Rect v2_1 = new android.graphics.Rect();
            p6.getBoundsInScreen(v1_3);
            java.util.Iterator v6_1 = v7_2.iterator();
            int v7_1 = -1;
            while (v6_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v6_1.next());
                v3_2.getBoundsInScreen(v2_1);
                int v5 = v2_1.top;
                if ((v1_3.bottom <= v5) && ((v7_1 < 0) || (v5 < v7_1))) {
                    v0 = v3_2;
                    v7_1 = v5;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public static void x0(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        try {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.util.j.d("---ScrollBackward--无权限---");
                return;
            } else {
                String v9_7 = com.yunke.helper.accessibility.n.j0(p9);
                com.yunke.util.InjectSdkHelper.B("ScrollBackward", v9_7.centerX(), Integer.max(50, v9_7.top), v9_7.centerX(), Integer.min((com.yunke.common.utils.e0.b(com.yunke.helper.a0.n().p().a()) - 50), v9_7.bottom), 1000, new com.yunke.helper.accessibility.e());
                return;
            }
        } catch (int v0_7) {
            String v9_2 = v0_7;
            int v0_9 = new StringBuilder();
            v0_9.append("---ScrollBackward--error");
            v0_9.append(com.yunke.util.GsonUtils.a.d(v9_2.getMessage()));
            com.yunke.util.j.d(v0_9.toString());
            return;
        }
    }

    public static void x1()
    {
        try {
            if (com.yunke.helper.accessibility.n.o0() != null) {
                com.yunke.helper.accessibility.n.o0().performGlobalAction(2);
                return;
            }
        } catch (android.accessibilityservice.AccessibilityService v0_1) {
            v0_1.getMessage();
        }
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo y(android.view.accessibility.AccessibilityNodeInfo p7, String p8)
    {
        android.view.accessibility.AccessibilityNodeInfo v0 = 0;
        if (p7 != null) {
            int v8_2 = com.yunke.helper.accessibility.n.F(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow(), p8);
            android.graphics.Rect v1_3 = new android.graphics.Rect();
            android.graphics.Rect v2_1 = new android.graphics.Rect();
            p7.getBoundsInScreen(v1_3);
            java.util.Iterator v7_1 = v8_2.iterator();
            int v8_1 = -1;
            while (v7_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v7_1.next());
                v3_2.getBoundsInScreen(v2_1);
                if ((com.yunke.helper.accessibility.n.o((v1_3.top + (v1_3.height() / 2)), (v2_1.top + (v2_1.height() / 2)))) && ((v1_3.left > v2_1.right) && ((v8_1 < 0) || (v2_1.bottom > v8_1)))) {
                    v8_1 = v2_1.bottom;
                    v0 = v3_2;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public static void y0(int p7, int p8, int p9, int p10)
    {
        try {
            if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.util.InjectSdkHelper.C("ScrollForward", p7, p8, p9, p10, new com.yunke.helper.accessibility.c());
                return;
            }
        } catch (Exception v0_2) {
            String v7_4 = v0_2;
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("---ScrollForward--error");
            v8_2.append(com.yunke.util.GsonUtils.a.d(v7_4.getMessage()));
            com.yunke.util.j.d(v8_2.toString());
        }
        return;
    }

    public static void y1()
    {
        com.yunke.helper.accessibility.n.o0().performGlobalAction(8);
        return;
    }

    public static android.view.accessibility.AccessibilityNodeInfo z(android.view.accessibility.AccessibilityNodeInfo p6, String p7, boolean p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            int v2 = 0;
            while ((p6 != null) && (v2 < p6.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v3_0 = p6.getChild(v2);
                if (v3_0 != null) {
                    int v4_1;
                    int v4_0 = v3_0.getContentDescription();
                    if (!p8) {
                        v4_1 = android.text.TextUtils.equals(p7, v4_0);
                    } else {
                        if ((android.text.TextUtils.isEmpty(v4_0)) || (!v4_0.toString().contains(p7))) {
                            v4_1 = 0;
                        } else {
                            v4_1 = 1;
                        }
                    }
                    if (v4_1 == 0) {
                        if (v3_0.getChildCount() > 0) {
                            android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.z(v3_0, p7, p8);
                            if (v3_1 != null) {
                                return v3_1;
                            }
                        }
                    } else {
                        return v3_0;
                    }
                }
                v2++;
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static void z0(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        try {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.helper.accessibility.n.G1(p10);
                return;
            } else {
                int v10_7 = com.yunke.helper.accessibility.n.j0(p10);
                int v0_3 = com.yunke.common.utils.e0.b(com.yunke.helper.a0.n().p().a());
                int v1_0 = (v0_3 / 8);
                com.yunke.util.InjectSdkHelper.B("ScrollForward", v10_7.centerX(), Integer.min((v0_3 - v1_0), v10_7.bottom), v10_7.centerX(), Integer.max(v1_0, (v10_7.top + (v10_7.height() / 3))), 1000, new com.yunke.helper.accessibility.f());
                return;
            }
        } catch (int v0_8) {
            int v10_3 = v0_8;
            int v0_10 = new StringBuilder();
            v0_10.append("---ScrollForward--error");
            v0_10.append(com.yunke.util.GsonUtils.a.d(v10_3.getMessage()));
            com.yunke.util.j.d(v0_10.toString());
            return;
        }
    }

    public static void z1(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != 0) {
            try {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    p2.performAction(32);
                    return;
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        com.yunke.helper.w0.h(2000);
                    }
                    int v2_1 = com.yunke.helper.accessibility.n.j0(p2);
                    com.yunke.helper.accessibility.n.C0(v2_1.centerX(), v2_1.centerY());
                    return;
                }
            } catch (int v2_3) {
                v2_3.toString();
                return;
            }
        } else {
            return;
        }
    }
}
