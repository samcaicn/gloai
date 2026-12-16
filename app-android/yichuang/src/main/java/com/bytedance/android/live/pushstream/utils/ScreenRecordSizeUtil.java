package com.bytedance.android.live.pushstream.utils;

import android.graphics.Point;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: ScreenRecordSizeUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/pushstream/utils/ScreenRecordSizeUtil;", "", "()V", "getGcdRecursion", "", "big", "small", "resizeTo16x", "Landroid/graphics/Point;", "width", "height", "targetWidth", "targetHeight", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.f.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ScreenRecordSizeUtil {
    public static final ScreenRecordSizeUtil a = new ScreenRecordSizeUtil();

    private ScreenRecordSizeUtil() {
    }

    public final Point a(int i, int i2, int i3, int i4) {
        Point point = new Point(i3, i4);
        int a2 = i > i2 ? a(i, i2) : a(i2, i);
        int i5 = (i / a2) * 16;
        int i6 = (i2 / a2) * 16;
        boolean z = false;
        int i7 = i5;
        int i8 = i6;
        while (i7 * i8 < i3 * i4) {
            i7 += i5;
            i8 += i6;
            z = true;
        }
        if (z) {
            point.x = i7;
            point.y = i8;
        }
        return point;
    }

    private final int a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 1;
        }
        int i3 = i % i2;
        return i3 == 0 ? i2 : a(i2, i3);
    }
}
