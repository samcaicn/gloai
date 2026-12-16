package com.ss.ugc.effectplatform.settings;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SettingsFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¨\u0006\b"}, d2 = {"Lcom/ss/ugc/effectplatform/settings/SettingsFactory;", "", "()V", "createSettings", "Lcom/ss/ugc/effectplatform/settings/Setttings;", "name", "", "context", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.j.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SettingsFactory {
    public static final SettingsFactory a = new SettingsFactory();

    private SettingsFactory() {
    }

    public final Setttings a(String name, Object obj) {
        l.d(name, "name");
        if (!ZeusTransformUtils.instanceOf(obj, Context.class)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("must parse context arguement in Settings!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        return (Setttings) ZeusTransformUtils.preCheckCast(new AndroidSettings((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"), name), Setttings.class, "com.byted.broadcast.lite");
    }
}
