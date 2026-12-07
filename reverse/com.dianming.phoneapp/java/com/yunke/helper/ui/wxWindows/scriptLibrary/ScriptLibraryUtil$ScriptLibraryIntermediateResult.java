package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryUtil$ScriptLibraryIntermediateResult {
    public static final int d = 8;
    private String a;
    private java.util.Set b;
    private java.util.Set c;

    static ScriptLibraryUtil$ScriptLibraryIntermediateResult()
    {
        return;
    }

    public ScriptLibraryUtil$ScriptLibraryIntermediateResult(String p2, java.util.Set p3, java.util.Set p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult e(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult p0, String p1, java.util.Set p2, java.util.Set p3, int p4, Object p5)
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

    public final String a()
    {
        return this.a;
    }

    public final java.util.Set b()
    {
        return this.b;
    }

    public final java.util.Set c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult d(String p2, java.util.Set p3, java.util.Set p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) p5).c)) {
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

    public final java.util.Set f()
    {
        return this.c;
    }

    public final String g()
    {
        return this.a;
    }

    public final java.util.Set h()
    {
        return this.b;
    }

    public int hashCode()
    {
        java.util.Set v1_2;
        int v0_5 = (this.a.hashCode() * 31);
        java.util.Set v1_1 = this.b;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        java.util.Set v1_0 = this.c;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public final void i(java.util.Set p1)
    {
        this.c = p1;
        return;
    }

    public final void j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void k(java.util.Set p1)
    {
        this.b = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.Set v1 = this.b;
        java.util.Set v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ScriptLibraryIntermediateResult(groupId=");
        v3_1.append(v0_0);
        v3_1.append(", keys=");
        v3_1.append(v1);
        v3_1.append(", contents=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
