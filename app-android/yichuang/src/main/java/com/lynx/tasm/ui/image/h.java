package com.lynx.tasm.ui.image;

import com.facebook.drawee.d.q;
import io.reactivex.annotations.SchedulerSupport;

/* compiled from: ImageResizeMode.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public static q.b a(String str) {
        if ("aspectFit".equals(str)) {
            return q.b.c;
        }
        if ("aspectFill".equals(str)) {
            return q.b.g;
        }
        if ("scaleToFill".equals(str)) {
            return q.b.a;
        }
        if ("center".equals(str)) {
            return q.b.e;
        }
        if (str == null || str.equals(SchedulerSupport.NONE) || str.length() == 0) {
            return a();
        }
        throw new RuntimeException("Invalid resize mode: '" + str + "'");
    }

    public static q.b a() {
        return q.b.a;
    }
}
