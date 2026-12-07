package com.yunke.common.view;
public final class NineGridImageView$Companion {

    private NineGridImageView$Companion()
    {
        return;
    }

    public synthetic NineGridImageView$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    protected final int[] a(int p6, int p7)
    {
        int[] v1 = new int[2];
        if (p7 == 0) {
            int v6_1;
            if ((p6 % 3) != 0) {
                v6_1 = 1;
            } else {
                v6_1 = 0;
            }
            v1[0] = ((p6 / 3) + v6_1);
            v1[1] = 3;
            return v1;
        } else {
            if (p7 == 1) {
                if (p6 >= 3) {
                    if (p6 > 4) {
                        int v6_3;
                        if ((p6 % 3) != 0) {
                            v6_3 = 1;
                        } else {
                            v6_3 = 0;
                        }
                        v1[0] = ((p6 / 3) + v6_3);
                        v1[1] = 3;
                        return v1;
                    } else {
                        v1[0] = 2;
                        v1[1] = 2;
                        return v1;
                    }
                } else {
                    v1[0] = 1;
                    v1[1] = p6;
                    return v1;
                }
            } else {
                int v6_5;
                if ((p6 % 3) != 0) {
                    v6_5 = 1;
                } else {
                    v6_5 = 0;
                }
                v1[0] = ((p6 / 3) + v6_5);
                v1[1] = 3;
                return v1;
            }
        }
    }
}
