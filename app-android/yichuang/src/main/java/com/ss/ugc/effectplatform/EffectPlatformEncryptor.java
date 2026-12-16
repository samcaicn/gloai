package com.ss.ugc.effectplatform;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: EffectPlatformEncryptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectPlatformEncryptor;", "", "()V", "encryptor", "Lcom/ss/ugc/effectplatform/IEffectPlatformEncryptor;", "getEncryptor", "()Lcom/ss/ugc/effectplatform/IEffectPlatformEncryptor;", "setEncryptor", "(Lcom/ss/ugc/effectplatform/IEffectPlatformEncryptor;)V", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectPlatformEncryptor {
    public static final EffectPlatformEncryptor a = new EffectPlatformEncryptor();
    private static IEffectPlatformEncryptor b;

    private EffectPlatformEncryptor() {
    }

    public final IEffectPlatformEncryptor a() {
        return b;
    }

    public final void a(IEffectPlatformEncryptor iEffectPlatformEncryptor) {
        b = (IEffectPlatformEncryptor) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformEncryptor, IEffectPlatformEncryptor.class, "com.byted.broadcast.lite");
    }
}
