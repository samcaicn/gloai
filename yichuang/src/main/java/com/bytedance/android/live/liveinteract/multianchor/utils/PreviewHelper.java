package com.bytedance.android.live.liveinteract.multianchor.utils;

import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.TransferParam;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PreviewHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/utils/PreviewHelper;", "", "()V", "computeHLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "param", "Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;", "computeLayout", "computeVLayout", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.j.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreviewHelper {
    public final CorePlayerLayoutData a(TransferParam transferParam) {
        Float a2;
        l.d(transferParam, "param");
        if (transferParam.getParentW() == 0 || transferParam.getParentH() == 0 || (a2 = transferParam.a()) == null) {
            return null;
        }
        if (transferParam.getParentW() / transferParam.getParentH() > a2.floatValue()) {
            return c(transferParam);
        }
        return b(transferParam);
    }

    private final CorePlayerLayoutData b(TransferParam transferParam) {
        int parentW = transferParam.getParentW();
        Integer a2 = i.a(parentW, transferParam.a());
        if (a2 == null) {
            return null;
        }
        return new CorePlayerLayoutData(parentW, a2.intValue(), (int) ((transferParam.getParentH() - r1) / 2.0f), 0);
    }

    private final CorePlayerLayoutData c(TransferParam transferParam) {
        int parentH = transferParam.getParentH();
        Integer b2 = i.b(parentH, transferParam.a());
        if (b2 == null) {
            return null;
        }
        return new CorePlayerLayoutData(b2.intValue(), parentH, 0, (int) ((transferParam.getParentW() - r1) / 2.0f));
    }
}
