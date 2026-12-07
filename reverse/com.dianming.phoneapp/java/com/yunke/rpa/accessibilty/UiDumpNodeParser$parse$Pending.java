package com.yunke.rpa.accessibilty;
public final class UiDumpNodeParser$parse$Pending {
    private final android.view.accessibility.AccessibilityNodeInfo a;
    private final android.view.accessibility.AccessibilityNodeInfo b;
    private final java.util.List c;

    public UiDumpNodeParser$parse$Pending(android.view.accessibility.AccessibilityNodeInfo p2, android.view.accessibility.AccessibilityNodeInfo p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "children");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending e(com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending p0, android.view.accessibility.AccessibilityNodeInfo p1, android.view.accessibility.AccessibilityNodeInfo p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final android.view.accessibility.AccessibilityNodeInfo a()
    {
        return this.a;
    }

    public final android.view.accessibility.AccessibilityNodeInfo b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending d(android.view.accessibility.AccessibilityNodeInfo p2, android.view.accessibility.AccessibilityNodeInfo p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "children");
        return new com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.rpa.accessibilty.UiDumpNodeParser$parse$Pending) p5).c)) {
                            return 1;
                        } else {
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
        } else {
            return 1;
        }
    }

    public final java.util.List f()
    {
        return this.c;
    }

    public final android.view.accessibility.AccessibilityNodeInfo g()
    {
        return this.a;
    }

    public final android.view.accessibility.AccessibilityNodeInfo h()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_4 = (this.a.hashCode() * 31);
        int v1_2 = this.b;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (((v0_4 + v1_3) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        android.view.accessibility.AccessibilityNodeInfo v1 = this.b;
        java.util.List v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("Pending(info=");
        v3_1.append(v0_0);
        v3_1.append(", parent=");
        v3_1.append(v1);
        v3_1.append(", children=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
