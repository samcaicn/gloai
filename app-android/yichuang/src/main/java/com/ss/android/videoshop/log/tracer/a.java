package com.ss.android.videoshop.log.tracer;

import java.util.HashSet;
import java.util.Set;

/* compiled from: AllowPathIds.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static final Set<PathID> a = new HashSet();

    public static boolean a(PathID pathID) {
        return a.contains(pathID);
    }
}
