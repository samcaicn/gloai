package com.yunke.live.business.director.lanso;
public abstract class b$a {

    public static synthetic void a(com.yunke.live.business.director.lanso.b p1, com.yunke.api.live.model.VideoInfo p2, com.yunke.api.live.model.AudioInfo p3, com.yunke.api.rpa.model.MaterialType p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayChanged");
        } else {
            if ((p5 & 1) != 0) {
                p2 = 0;
            }
            if ((p5 & 2) != 0) {
                p3 = 0;
            }
            if ((p5 & 4) != 0) {
                p4 = com.yunke.api.rpa.model.MaterialType.BACK;
            }
            p1.f(p2, p3, p4);
            return;
        }
    }
}
