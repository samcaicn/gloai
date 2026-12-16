package com.bytedance.android.live.core.utils;

import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;

/* compiled from: TypeDelegationPrefs.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\b\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\b\u0010\u0006\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"LOW_32_MASK", "", "MASK_BIT_COUNT", "", "currentTimeZoneOffset", "currentWeek", "today", "liveutility_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class aw {

    /* renamed from: a, reason: collision with root package name */
    private static final int f3632a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c() {
        return ((System.currentTimeMillis() + f3632a) / 86400000) & 4294967295L;
    }

    static {
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.l.b(timeZone, "TimeZone.getDefault()");
        f3632a = timeZone.getRawOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d() {
        return Calendar.getInstance().get(3) & 4294967295L;
    }
}
