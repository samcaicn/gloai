package com.bytedance.android.brick.runtime;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FallbackModuleBase.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007¢\u0006\u0002\u0010\bJ'\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0003\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\t\u001a\u00020\nH\u0086\b¢\u0006\u0002\u0010\fJ+\u0010\r\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010J \u0010\r\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086\b¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u000f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0001J\u0014\u0010\u0013\u001a\u00020\u000f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0001¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/brick/runtime/FallbackModuleBase;", "", "()V", "createDynamicProxy", "T", "()Ljava/lang/Object;", "cls", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "handler", "Ljava/lang/reflect/InvocationHandler;", "(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;", "(Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;", "failFast", NotificationCompat.CATEGORY_MESSAGE, "", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "generateDefaultCannotCreateDynamicProxyMsg", "generateDefaultFailFastMsg", "brick-runtime"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.brick.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FallbackModuleBase {
    public final <T> T a(Class<T> cls, String str) {
        l.d(cls, "cls");
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(str.toString()), Throwable.class, "com.byted.broadcast.lite"));
    }

    public final <T> T a(Class<T> cls) {
        l.d(cls, "cls");
        T t = (T) BrickDynamicProxy.a(BrickDynamicProxy.f1923a, cls, null, 2, null);
        return t != null ? t : (T) a(cls, b(cls));
    }

    public final String b(Class<?> cls) {
        l.d(cls, "cls");
        return "Failed to create dynamic proxy for class [" + cls.getCanonicalName() + "]. Possibly not a interface?";
    }
}
