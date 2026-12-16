package com.bytedance.android.live.core.setting.v2.update;

import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3553a;

    static {
        int[] iArr = new int[SettingIncStrategy.a.values().length];
        f3553a = iArr;
        iArr[SettingIncStrategy.a.COLD_LAUNCH.ordinal()] = 1;
        iArr[SettingIncStrategy.a.FRONTIER.ordinal()] = 2;
    }
}
