package com.apm.insight.runtime;

import androidx.core.os.EnvironmentCompat;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator<a> f844a = new Comparator<a>() { // from class: com.apm.insight.runtime.g.1
        public final int a(a aVar, a aVar2) {
            int i = aVar.f847b + aVar.f848c;
            int i2 = aVar2.f847b + aVar2.f848c;
            if (i != i2) {
                return i > i2 ? -1 : 1;
            }
            return 0;
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(a aVar, a aVar2) {
            return a((a) ZeusTransformUtils.preCheckCast(aVar, a.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(aVar2, a.class, "com.byted.broadcast.lite"));
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static byte[] f845b = new byte[4096];

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f846a = EnvironmentCompat.MEDIA_UNKNOWN;

        /* renamed from: b, reason: collision with root package name */
        public int f847b;

        /* renamed from: c, reason: collision with root package name */
        public int f848c;

        a() {
        }
    }

    public static long a(int i) {
        return NativeImpl.c(i) * r.a.a();
    }
}
