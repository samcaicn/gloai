package com.bytedance.android.latch.internal.util;

import androidx.core.app.NotificationManagerCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LatchException.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/latch/internal/util/LatchException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "code", "", "message", "", "cause", "", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "Companion", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchException extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2067a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final int f2068b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2069c;

    /* renamed from: a, reason: from getter */
    public final int getF2068b() {
        return this.f2068b;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f2069c;
    }

    public /* synthetic */ LatchException(int i, String str, Throwable th, int i2, g gVar) {
        this(i, str, (i2 & 4) != 0 ? (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite") : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchException(int i, String str, Throwable th) {
        super(str, th);
        l.d(str, "message");
        this.f2068b = i;
        this.f2069c = str;
    }

    /* compiled from: LatchException.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/latch/internal/util/LatchException$Companion;", "", "()V", "ERR_CODE_INIT_JS_NOT_FOUND", "", "ERR_CODE_NATIVE_ERROR", "ERR_CODE_PREFETCH_JS_NOT_FOUND", "ERR_CODE_SCRIPT_CONTENT_STILL_LOADING", "convert", "Lcom/bytedance/android/latch/internal/util/LatchException;", "throwable", "", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final LatchException a(Throwable th) {
            l.d(th, "throwable");
            if (ZeusTransformUtils.instanceOf(th, LatchException.class)) {
                return (LatchException) ZeusTransformUtils.preCheckCast(th, LatchException.class, "com.byted.broadcast.lite");
            }
            String message = th.getMessage();
            if (message == null) {
                message = "[unknown error]";
            }
            return new LatchException(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, message, th);
        }
    }
}
