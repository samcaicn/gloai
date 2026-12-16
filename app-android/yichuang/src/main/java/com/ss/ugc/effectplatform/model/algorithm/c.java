package com.ss.ugc.effectplatform.model.algorithm;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ModelInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getMD5", "", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "effect_model_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {
    public static final String a(ModelInfo getMD5) {
        l.d(getMD5, "$this$getMD5");
        ExtendedUrlModel file_url = getMD5.getFile_url();
        if (file_url != null) {
            return file_url.getUri();
        }
        return null;
    }
}
