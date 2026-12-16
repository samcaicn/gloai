package com.bytedance.android.annie.service.latch;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService;
import com.bytedance.android.latch.LatchOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LatchLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchLogger;", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "()V", "TAG", "", "d", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "e", "i", "w", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchLogger implements LatchOptions.b {

    /* renamed from: a, reason: collision with root package name */
    public static final LatchLogger f1817a = new LatchLogger();

    private LatchLogger() {
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void a(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.d("Latch", str, th);
        if (AnnieEnv.f1249c.h() && AnnieEnv.f1249c.a().getF977b()) {
            ((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a(3, "Latch", str);
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void b(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.i("Latch", str, th);
        if (AnnieEnv.f1249c.h() && AnnieEnv.f1249c.a().getF977b()) {
            ((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a(4, "Latch", str);
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void c(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.w("Latch", str, th);
        if (AnnieEnv.f1249c.h() && AnnieEnv.f1249c.a().getF977b()) {
            ((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a(5, "Latch", str);
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void d(String msg, Throwable throwable) {
        l.d(msg, NotificationCompat.CATEGORY_MESSAGE);
        Log.e("Latch", msg, throwable);
        if (AnnieEnv.f1249c.h() && AnnieEnv.f1249c.a().getF977b()) {
            ((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a(6, "Latch", msg);
        }
    }
}
