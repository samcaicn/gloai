package com.yunke.live.interaction;
public final class b {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public b(int p1, int p2, int p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final int a()
    {
        return this.c;
    }

    public final int b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.interaction.b)) {
                if (this.a == ((com.yunke.live.interaction.b) p5).a) {
                    if (this.b == ((com.yunke.live.interaction.b) p5).b) {
                        if (this.c == ((com.yunke.live.interaction.b) p5).c) {
                            if (this.d == ((com.yunke.live.interaction.b) p5).d) {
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

    public int hashCode()
    {
        return (Boolean.hashCode(this.d) + com.yunke.live.business.avsync.i.a(this.c, com.yunke.live.business.avsync.i.a(this.b, (Integer.hashCode(this.a) * 31), 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        String v5_3 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("InteractionConfig(welcomeIntervalMs=");
        v3_1.append(v0_0);
        v3_1.append(", likeBroadcastIntervalMs=");
        v3_1.append(v1);
        v3_1.append(", followBroadcastIntervalMs=");
        v3_1.append(v2);
        v3_1.append(", processAllAudiences=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
