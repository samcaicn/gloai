package com.yunke.helper.ui.materialHome.aiWork.utils;
public final class FriendVerificationTaskManager$ExecutionMode {
    public static final com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode$Companion e;
    public static final int f;
    private static final com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode g;
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;

    static FriendVerificationTaskManager$ExecutionMode()
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode.e = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode.g = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode(0, 0, 0, 0, 15, 0);
        return;
    }

    public FriendVerificationTaskManager$ExecutionMode()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public FriendVerificationTaskManager$ExecutionMode(boolean p1, boolean p2, boolean p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic FriendVerificationTaskManager$ExecutionMode(boolean p2, boolean p3, boolean p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 1;
        }
        if ((p6 & 4) != 0) {
            p4 = 1;
        }
        if ((p6 & 8) != 0) {
            p5 = 1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode a()
    {
        return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode.g;
    }

    public static synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode g(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p0, boolean p1, boolean p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.f(p1, p2, p3, p4);
    }

    public final boolean b()
    {
        return this.a;
    }

    public final boolean c()
    {
        return this.b;
    }

    public final boolean d()
    {
        return this.c;
    }

    public final boolean e()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode)) {
                if (this.a == ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode) p5).d) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode f(boolean p2, boolean p3, boolean p4, boolean p5)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode(p2, p3, p4, p5);
    }

    public final boolean h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        boolean v1 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        boolean v2_2 = this.b;
        if (v2_2) {
            v2_2 = 1;
        }
        boolean v2_0 = this.c;
        if (v2_0) {
            v2_0 = 1;
        }
        boolean v2_1 = this.d;
        if (!v2_1) {
            v1 = v2_1;
        }
        return ((((((v0_0 * 31) + v2_2) * 31) + v2_0) * 31) + v1);
    }

    public final boolean i()
    {
        return this.d;
    }

    public final boolean j()
    {
        return this.a;
    }

    public final boolean k()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ExecutionMode(showApp=");
        v4_1.append(v0_0);
        v4_1.append(", window=");
        v4_1.append(v1);
        v4_1.append(", enableSequentialExecution=");
        v4_1.append(v2);
        v4_1.append(", passiveFirst=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
