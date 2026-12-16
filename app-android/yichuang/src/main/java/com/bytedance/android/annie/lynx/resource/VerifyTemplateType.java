package com.bytedance.android.annie.lynx.resource;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LynxTemplateProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/lynx/resource/VerifyTemplateType;", "", "TYPE", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTYPE", "()Ljava/lang/String;", "EMPTY_FILE", "BROKEN_FILE", "VERIFY_SUCCEED", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum VerifyTemplateType {
    EMPTY_FILE("Empty file"),
    BROKEN_FILE("Broken file"),
    VERIFY_SUCCEED("Verify succeed");

    private final String e;

    public static VerifyTemplateType valueOf(String str) {
        return (VerifyTemplateType) ZeusTransformUtils.preCheckCast(Enum.valueOf(VerifyTemplateType.class, str), VerifyTemplateType.class, "com.byted.broadcast.lite");
    }

    VerifyTemplateType(String str) {
        this.e = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getE() {
        return this.e;
    }
}
