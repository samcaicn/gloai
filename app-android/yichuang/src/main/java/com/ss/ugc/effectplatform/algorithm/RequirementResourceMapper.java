package com.ss.ugc.effectplatform.algorithm;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: RequirementResourceMapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/RequirementResourceMapper;", "", "()V", "peekResourcesNeededByRequirements", "", "", "requirements", "([Ljava/lang/String;)[Ljava/lang/String;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class RequirementResourceMapper {
    public static final RequirementResourceMapper a = new RequirementResourceMapper();

    private RequirementResourceMapper() {
    }

    @JvmStatic
    public static final String[] a(String[] strArr) {
        return com.bef.effectsdk.RequirementResourceMapper.peekResourcesNeededByRequirements(strArr);
    }
}
