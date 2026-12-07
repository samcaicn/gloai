package com.yunke.home.data;
public abstract class i$a {

    public static synthetic Object a(com.yunke.home.data.i p0, com.yunke.home.model.request.EmptyBody p1, kotlin.coroutines.c p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCurrentTask");
        } else {
            if ((p3 & 1) != 0) {
                p1 = new com.yunke.home.model.request.EmptyBody();
            }
            return p0.c(p1, p2);
        }
    }
}
