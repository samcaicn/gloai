package com.yunke.helper.action;
public final synthetic class a {

    public static synthetic java.util.List a(Object[] p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(p4.length);
        int v1_1 = p4.length;
        int v2 = 0;
        while (v2 < v1_1) {
            Object v3 = p4[v2];
            java.util.Objects.requireNonNull(v3);
            v0_1.add(v3);
            v2++;
        }
        return java.util.Collections.unmodifiableList(v0_1);
    }
}
