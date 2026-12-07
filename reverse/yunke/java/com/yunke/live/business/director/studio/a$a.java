package com.yunke.live.business.director.studio;
public final class a$a {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public a$a(float p1, float p2, float p3, float p4, boolean p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public final float a()
    {
        return this.b;
    }

    public final float b()
    {
        return this.a;
    }

    public final float c()
    {
        return this.c;
    }

    public final float d()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.business.director.studio.a$a)) {
                if (Float.compare(this.a, ((com.yunke.live.business.director.studio.a$a) p5).a) == 0) {
                    if (Float.compare(this.b, ((com.yunke.live.business.director.studio.a$a) p5).b) == 0) {
                        if (Float.compare(this.c, ((com.yunke.live.business.director.studio.a$a) p5).c) == 0) {
                            if (Float.compare(this.d, ((com.yunke.live.business.director.studio.a$a) p5).d) == 0) {
                                if (this.e == ((com.yunke.live.business.director.studio.a$a) p5).e) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.e) + ((Float.hashCode(this.d) + ((Float.hashCode(this.c) + ((Float.hashCode(this.b) + (Float.hashCode(this.a) * 31)) * 31)) * 31)) * 31));
    }

    public String toString()
    {
        String v0_0 = this.a;
        float v1 = this.b;
        float v2 = this.c;
        float v3 = this.d;
        String v6_3 = this.e;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("CanvasLayout(width=");
        v4_1.append(v0_0);
        v4_1.append(", height=");
        v4_1.append(v1);
        v4_1.append(", x=");
        v4_1.append(v2);
        v4_1.append(", y=");
        v4_1.append(v3);
        v4_1.append(", wasClamped=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
