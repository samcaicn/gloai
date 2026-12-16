package com.bytedance.android.annie.service.latch;

import android.content.Context;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.latch.Latch;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LatchService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096\u0001J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0096\u0001J\u0019\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096\u0001¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchService;", "Lcom/bytedance/android/annie/service/latch/ILatchService;", "()V", "attachPage", "Lcom/bytedance/android/latch/Latch$Process;", "context", "Landroid/content/Context;", "pageUrl", "", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "reportComponentDuration", "", "url", "reportComponentStart", "isLatch", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchService implements ILatchService {

    /* renamed from: a, reason: collision with root package name */
    public static final LatchService f1822a = new LatchService();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ILatchService f1823b = (ILatchService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ILatchService.class), ILatchService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public Latch.d a(Context context, String str, Latch.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Latch.b bVar2 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar, Latch.b.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "pageUrl");
        l.d(bVar2, "dataHolder");
        return this.f1823b.a(context2, str, bVar2);
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public void a(String str) {
        l.d(str, "url");
        this.f1823b.a(str);
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public void a(String str, boolean z) {
        l.d(str, "url");
        this.f1823b.a(str, z);
    }

    private LatchService() {
    }
}
