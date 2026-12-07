package com.yunke.helper.script.wechat;
public final class WechatFriendSelectorChooseNineUtil$FriendSelectorState {
    public static final int h = 8;
    private boolean a;
    private int b;
    private final java.util.List c;
    private final kotlin.collections.ArrayDeque d;
    private String e;
    private int f;
    private final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState g;

    static WechatFriendSelectorChooseNineUtil$FriendSelectorState()
    {
        return;
    }

    public WechatFriendSelectorChooseNineUtil$FriendSelectorState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public WechatFriendSelectorChooseNineUtil$FriendSelectorState(boolean p2, int p3, java.util.List p4, kotlin.collections.ArrayDeque p5, String p6, int p7, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "sendList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "currentLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "bottomState");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic WechatFriendSelectorChooseNineUtil$FriendSelectorState(boolean p12, int p13, java.util.List p14, kotlin.collections.ArrayDeque p15, String p16, int p17, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p18, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        int v1 = 0;
        if ((p19 & 1) != 0) {
            p12 = 0;
        }
        if ((p19 & 2) != 0) {
            p13 = 0;
        }
        java.util.List v0_2;
        if ((p19 & 4) == 0) {
            v0_2 = p14;
        } else {
            v0_2 = new java.util.ArrayList();
        }
        kotlin.collections.ArrayDeque v2_1;
        if ((p19 & 8) == 0) {
            v2_1 = p15;
        } else {
            v2_1 = new kotlin.collections.ArrayDeque();
        }
        String v3_1;
        if ((p19 & 16) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = "";
        }
        if ((p19 & 32) == 0) {
            v1 = p17;
        }
        int v19_1;
        if ((p19 & 64) == 0) {
            v19_1 = p18;
        } else {
            com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState v4_2 = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState;
            v4_2(0, 0, 0, 0, 15, 0);
            v19_1 = v4_2;
        }
        this(p12, p13, v0_2, v2_1, v3_1, v1, v19_1);
        return;
    }

    public static synthetic com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState i(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p0, boolean p1, int p2, java.util.List p3, kotlin.collections.ArrayDeque p4, String p5, int p6, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final kotlin.collections.ArrayDeque d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState)) {
                if (this.a == ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).a) {
                    if (this.b == ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).e)) {
                                    if (this.f == ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) p5).g)) {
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

    public final int f()
    {
        return this.f;
    }

    public final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState g()
    {
        return this.g;
    }

    public final com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState h(boolean p10, int p11, java.util.List p12, kotlin.collections.ArrayDeque p13, String p14, int p15, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "sendList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "mQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "currentLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "bottomState");
        return new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((((((((((v0_0 * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Integer.hashCode(this.f)) * 31) + this.g.hashCode());
    }

    public final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState j()
    {
        return this.g;
    }

    public final int k()
    {
        return this.b;
    }

    public final String l()
    {
        return this.e;
    }

    public final boolean m()
    {
        return this.a;
    }

    public final kotlin.collections.ArrayDeque n()
    {
        return this.d;
    }

    public final java.util.List o()
    {
        return this.c;
    }

    public final int p()
    {
        return this.f;
    }

    public final void q(int p1)
    {
        this.b = p1;
        return;
    }

    public final void r(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void s(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void t(int p1)
    {
        this.f = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        java.util.List v2 = this.c;
        kotlin.collections.ArrayDeque v3 = this.d;
        String v4 = this.e;
        int v5 = this.f;
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("FriendSelectorState(mOver=");
        v7_1.append(v0_0);
        v7_1.append(", chooseCount=");
        v7_1.append(v1);
        v7_1.append(", sendList=");
        v7_1.append(v2);
        v7_1.append(", mQueue=");
        v7_1.append(v3);
        v7_1.append(", currentLabel=");
        v7_1.append(v4);
        v7_1.append(", stareIndex=");
        v7_1.append(v5);
        v7_1.append(", bottomState=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
