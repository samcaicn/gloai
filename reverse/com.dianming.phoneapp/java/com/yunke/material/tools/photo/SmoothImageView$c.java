package com.yunke.material.tools.photo;
 class SmoothImageView$c implements java.lang.Cloneable {
    float a;
    float b;
    float c;
    float d;
    final synthetic com.yunke.material.tools.photo.SmoothImageView e;

    private SmoothImageView$c(com.yunke.material.tools.photo.SmoothImageView p1)
    {
        this.e = p1;
        return;
    }

    synthetic SmoothImageView$c(com.yunke.material.tools.photo.SmoothImageView p1, com.yunke.material.tools.photo.b p2)
    {
        this(p1);
        return;
    }

    public Object clone()
    {
        return super.clone();
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("[left:");
        v0_1.append(this.a);
        v0_1.append(" top:");
        v0_1.append(this.b);
        v0_1.append(" width:");
        v0_1.append(this.c);
        v0_1.append(" height:");
        v0_1.append(this.d);
        v0_1.append("]");
        return v0_1.toString();
    }
}
