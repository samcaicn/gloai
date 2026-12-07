package com.yunke.home.ui.pasterbank.add.local.layer;
public final class LayerItem {
    public static final com.yunke.home.ui.pasterbank.add.local.layer.LayerItem$Companion Companion;
    public final String a;
    public final String b;
    public final com.LanSongSDK.box.LSOCamLayer c;
    public final String d;
    public final String e;
    public boolean f;
    public boolean g;
    public int h;

    static LayerItem()
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerItem.Companion = new com.yunke.home.ui.pasterbank.add.local.layer.LayerItem$Companion(0);
        return;
    }

    public LayerItem(String p2, String p3, com.LanSongSDK.box.LSOCamLayer p4, String p5, String p6, boolean p7, boolean p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layer");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        return;
    }

    public synthetic LayerItem(String p2, String p3, com.LanSongSDK.box.LSOCamLayer p4, String p5, String p6, boolean p7, boolean p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 1;
        }
        if ((p10 & 64) != 0) {
            p8 = 1;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final boolean a()
    {
        return this.g;
    }

    public final String b()
    {
        return this.d;
    }

    public final String c()
    {
        return this.a;
    }

    public final com.LanSongSDK.box.LSOCamLayer d()
    {
        return this.c;
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).e)) {
                                    if (this.f == ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).f) {
                                        if (this.g == ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).g) {
                                            if (this.h == ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p5).h) {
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

    public final int f()
    {
        return this.h;
    }

    public final boolean g()
    {
        return this.f;
    }

    public final void h(boolean p1)
    {
        this.g = p1;
        return;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31);
        int v1_1 = this.d;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.e;
        if (v1_3 != 0) {
            v2 = v1_3.hashCode();
        }
        return (((((((v0_5 + v2) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.g)) * 31) + Integer.hashCode(this.h));
    }

    public final void i(int p1)
    {
        this.h = p1;
        return;
    }

    public final void j(boolean p1)
    {
        this.f = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.LanSongSDK.box.LSOCamLayer v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        boolean v5 = this.f;
        boolean v6 = this.g;
        String v9_3 = this.h;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("LayerItem(id=");
        v7_1.append(v0_0);
        v7_1.append(", name=");
        v7_1.append(v1);
        v7_1.append(", layer=");
        v7_1.append(v2);
        v7_1.append(", filePath=");
        v7_1.append(v3);
        v7_1.append(", thumbnailPath=");
        v7_1.append(v4);
        v7_1.append(", isVisible=");
        v7_1.append(v5);
        v7_1.append(", deleteAble=");
        v7_1.append(v6);
        v7_1.append(", order=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }
}
