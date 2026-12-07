package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupScriptUtil$GroupSettingSession {
    public static final int c = 8;
    private final com.yunke.common.net.request.TaskCompleteBody a;
    private final java.util.List b;

    static WeworkGroupScriptUtil$GroupSettingSession()
    {
        return;
    }

    public WeworkGroupScriptUtil$GroupSettingSession(com.yunke.common.net.request.TaskCompleteBody p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "logs");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic WeworkGroupScriptUtil$GroupSettingSession(com.yunke.common.net.request.TaskCompleteBody p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession d(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p0, com.yunke.common.net.request.TaskCompleteBody p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final com.yunke.common.net.request.TaskCompleteBody a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession c(com.yunke.common.net.request.TaskCompleteBody p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "logs");
        return new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession(p2, p3);
    }

    public final com.yunke.common.net.request.TaskCompleteBody e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) p5).b)) {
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
            return 1;
        }
    }

    public final java.util.List f()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GroupSettingSession(body=");
        v2_1.append(v0_0);
        v2_1.append(", logs=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
