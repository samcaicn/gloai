package com.yunke.helper.stellar;
public final class StellarState$Connected extends com.yunke.helper.stellar.StellarState {
    public static final int e;
    private final int b;
    private final boolean c;
    private final int d;

    static StellarState$Connected()
    {
        return;
    }

    public StellarState$Connected(int p2, boolean p3, int p4)
    {
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public static synthetic com.yunke.helper.stellar.StellarState$Connected e(com.yunke.helper.stellar.StellarState$Connected p0, int p1, boolean p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.c;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.d;
        }
        return p0.d(p1, p2, p3);
    }

    public final int a()
    {
        return this.b;
    }

    public final boolean b()
    {
        return this.c;
    }

    public final int c()
    {
        return this.d;
    }

    public final com.yunke.helper.stellar.StellarState$Connected d(int p2, boolean p3, int p4)
    {
        return new com.yunke.helper.stellar.StellarState$Connected(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.stellar.StellarState$Connected)) {
                if (this.b == ((com.yunke.helper.stellar.StellarState$Connected) p5).b) {
                    if (this.c == ((com.yunke.helper.stellar.StellarState$Connected) p5).c) {
                        if (this.d == ((com.yunke.helper.stellar.StellarState$Connected) p5).d) {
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

    public final int f()
    {
        return this.b;
    }

    public final int g()
    {
        return this.d;
    }

    public final boolean h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int vtmp1 = Integer.hashCode(this.b);
        int v1_1 = this.c;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((((vtmp1 * 31) + v1_1) * 31) + Integer.hashCode(this.d));
    }

    public String toString()
    {
        String v0_0 = this.b;
        boolean v1 = this.c;
        int v2 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("Connected(uid=");
        v3_1.append(v0_0);
        v3_1.append(", isRoot=");
        v3_1.append(v1);
        v3_1.append(", version=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
