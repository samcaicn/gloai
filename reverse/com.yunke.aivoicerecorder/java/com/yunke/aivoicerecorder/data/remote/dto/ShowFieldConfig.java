package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldConfig {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public ShowFieldConfig(String p1, String p2, int p3, int p4, int p5, int p6, int p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public synthetic ShowFieldConfig(String p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).d) {
                                if (this.e == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).e) {
                                    if (this.f == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).f) {
                                        if (this.g == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).g) {
                                            if (this.h == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p5).h) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_7;
        int v0_0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_7 = v1_0.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_8 = (v1_7 * 31);
        String v3 = this.b;
        if (v3 != null) {
            v0_0 = v3.hashCode();
        }
        return (Integer.hashCode(this.h) + r.i.a(this.g, r.i.a(this.f, r.i.a(this.e, r.i.a(this.d, r.i.a(this.c, ((v1_8 + v0_0) * 31), 31), 31), 31), 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("ShowFieldConfig(fieldCode=", this.a, ", showName=", this.b, ", required=");
        v0_1.append(this.c);
        v0_1.append(", type=");
        v0_1.append(this.d);
        v0_1.append(", isDefine=");
        v0_1.append(this.e);
        v0_1.append(", fieldType=");
        v0_1.append(this.f);
        v0_1.append(", orderNum=");
        v0_1.append(this.g);
        v0_1.append(", editValue=");
        v0_1.append(this.h);
        v0_1.append(")");
        return v0_1.toString();
    }
}
