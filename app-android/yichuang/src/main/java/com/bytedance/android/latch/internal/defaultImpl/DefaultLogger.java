package com.bytedance.android.latch.internal.defaultImpl;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.latch.LatchOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/latch/internal/defaultImpl/DefaultLogger;", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "()V", "d", "", NotificationCompat.CATEGORY_MESSAGE, "", "throwable", "", "e", "i", "w", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultLogger implements LatchOptions.b {

    /* renamed from: a, reason: collision with root package name */
    public static final DefaultLogger f2060a = new DefaultLogger();

    private DefaultLogger() {
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void a(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.d("Latch", str, th);
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void b(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.i("Latch", str, th);
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void c(String str, Throwable th) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.w("Latch", str, th);
    }

    @Override // com.bytedance.android.latch.LatchOptions.b
    public void d(String msg, Throwable throwable) {
        l.d(msg, NotificationCompat.CATEGORY_MESSAGE);
        Log.e("Latch", msg, throwable);
    }
}
