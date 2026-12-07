package com.yunke.home.data;
public abstract class k$a {

    public static synthetic Object a(com.yunke.home.data.k p0, String p1, int p2, int p3, int p4, String p5, kotlin.coroutines.c p6, int p7, Object p8)
    {
        if (p8 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAgentList");
        } else {
            if ((p7 & 1) != 0) {
                p1 = "34435631-1870-484e-a637-8a7dbf2ddef8";
            }
            return p0.g(p1, p2, p3, p4, p5, p6);
        }
    }

    public static synthetic Object b(com.yunke.home.data.k p0, com.yunke.home.model.request.EmptyBody p1, kotlin.coroutines.c p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyBindRobot");
        } else {
            if ((p3 & 1) != 0) {
                p1 = new com.yunke.home.model.request.EmptyBody();
            }
            return p0.e(p1, p2);
        }
    }

    public static synthetic Object c(com.yunke.home.data.k p0, String p1, int p2, String p3, com.yunke.home.model.request.CreateAgentRequest p4, kotlin.coroutines.c p5, int p6, Object p7)
    {
        if (p7 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAgent");
        } else {
            if ((p6 & 2) != 0) {
                p2 = 2;
            }
            return p0.o(p1, p2, p3, p4, p5);
        }
    }
}
