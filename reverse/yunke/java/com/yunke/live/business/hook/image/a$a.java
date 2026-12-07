package com.yunke.live.business.hook.image;
public abstract class a$a {

    public static synthetic void a(com.yunke.live.business.hook.image.a p0, com.yunke.api.live.model.DataSizeType p1, int p2, int p3, int p4, Object p5)
    {
        if (p5 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateOutputFormat");
        } else {
            if ((p4 & 2) != 0) {
                p2 = 1920;
            }
            if ((p4 & 4) != 0) {
                p3 = 1080;
            }
            p0.c(p1, p2, p3);
            return;
        }
    }
}
