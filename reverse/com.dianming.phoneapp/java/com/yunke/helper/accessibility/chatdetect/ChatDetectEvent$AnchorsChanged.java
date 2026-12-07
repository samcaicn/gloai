package com.yunke.helper.accessibility.chatdetect;
public final class ChatDetectEvent$AnchorsChanged extends com.yunke.helper.accessibility.chatdetect.ChatDetectEvent {
    public static final int c;
    private final boolean b;

    static ChatDetectEvent$AnchorsChanged()
    {
        return;
    }

    public ChatDetectEvent$AnchorsChanged(boolean p2)
    {
        super(0);
        super.b = p2;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged c(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.b;
        }
        return p0.b(p1);
    }

    public final boolean a()
    {
        return this.b;
    }

    public final com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged b(boolean p2)
    {
        return new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged(p2);
    }

    public final boolean d()
    {
        return this.b;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged)) {
                if (this.b == ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged) p4).b) {
                    return 1;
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

    public int hashCode()
    {
        int v0 = this.b;
        if (v0 != 0) {
            v0 = 1;
        }
        return v0;
    }

    public String toString()
    {
        String v0_0 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AnchorsChanged(present=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
