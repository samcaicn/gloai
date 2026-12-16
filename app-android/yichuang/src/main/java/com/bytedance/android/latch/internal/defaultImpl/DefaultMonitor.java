package com.bytedance.android.latch.internal.defaultImpl;

import com.bytedance.android.latch.LatchOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\tH\u0016J4\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/latch/internal/defaultImpl/DefaultMonitor;", "Lcom/bytedance/android/latch/LatchOptions$Monitor;", "()V", "duration", "", "pageUrl", "", "occasion", "", "", "error", "message", "extra", "", "", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultMonitor implements LatchOptions.c {

    /* renamed from: a, reason: collision with root package name */
    public static final DefaultMonitor f2061a = new DefaultMonitor();

    @Override // com.bytedance.android.latch.LatchOptions.c
    public void a(String str, int i, long j) {
        l.d(str, "pageUrl");
    }

    @Override // com.bytedance.android.latch.LatchOptions.c
    public void a(String str, int i, String str2, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "pageUrl");
        l.d(str2, "message");
        l.d(map2, "extra");
    }

    private DefaultMonitor() {
    }
}
