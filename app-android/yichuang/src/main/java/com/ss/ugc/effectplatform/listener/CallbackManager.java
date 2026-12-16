package com.ss.ugc.effectplatform.listener;

import c.a.a.b;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CallbackManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\u0006\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u0005J\"\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u0006J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/effectplatform/listener/CallbackManager;", "", "()V", "effectPlatformBaseListeners", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "destroy", "", "getEffectPlatformBaseListener", "T", DBDefinition.TASK_ID, "putEffectPlatformBaseListener", "listener", "removeEffectPlatformBaseListener", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CallbackManager {
    private final b<String, IEffectPlatformBaseListener<?>> a = new b<>(true);

    public final <T> void a(String taskId, IEffectPlatformBaseListener<T> iEffectPlatformBaseListener) {
        IEffectPlatformBaseListener listener = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(taskId, "taskId");
        l.d(listener, "listener");
        ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, "com.byted.broadcast.lite")).put(taskId, listener);
    }

    public final <T> IEffectPlatformBaseListener<T> a(String taskId) {
        l.d(taskId, "taskId");
        Object obj = this.a.get(taskId);
        if (!ZeusTransformUtils.instanceOf(obj, IEffectPlatformBaseListener.class)) {
            obj = null;
        }
        IEffectPlatformBaseListener<T> iEffectPlatformBaseListener = (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(obj, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        if (iEffectPlatformBaseListener != null) {
            return iEffectPlatformBaseListener;
        }
        return null;
    }

    public final void b(String taskId) {
        l.d(taskId, "taskId");
        this.a.remove(taskId);
    }
}
