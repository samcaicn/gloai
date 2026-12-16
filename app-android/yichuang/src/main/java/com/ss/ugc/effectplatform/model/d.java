package com.ss.ugc.effectplatform.model;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Effect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"expectedMd5", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "effect_model_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {
    public static final String a(Effect expectedMd5) {
        l.d(expectedMd5, "$this$expectedMd5");
        if (l.a((Object) expectedMd5.getFile_url().getUri(), (Object) "")) {
            return null;
        }
        return expectedMd5.getFile_url().getUri();
    }
}
