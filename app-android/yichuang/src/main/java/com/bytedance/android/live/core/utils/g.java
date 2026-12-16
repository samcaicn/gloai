package com.bytedance.android.live.core.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ClipPrimaryUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static CharSequence f3669a;

    public static void a(CharSequence charSequence) throws Exception {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        f3669a = charSequence2;
        ((ClipboardManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("clipboard"), ClipboardManager.class, "com.byted.broadcast.lite")).setPrimaryClip(ClipData.newPlainText(charSequence2, charSequence2));
    }
}
