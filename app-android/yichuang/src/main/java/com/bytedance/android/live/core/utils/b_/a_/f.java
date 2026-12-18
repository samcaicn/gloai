package com.bytedance.android.live.core.utils.b_.a_;

import android.content.Context;
import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* compiled from: OnePlus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f implements com.bytedance.android.live.core.utils.b_.c {

    /* renamed from: a, reason: collision with root package name */
    public static final List<String> f3642a = Arrays.asList("ONEPLUS A6000");

    @Override // com.bytedance.android.live.core.utils.b_.c
    public boolean a(Context context) {
        return f3642a.contains(Build.MODEL);
    }
}
