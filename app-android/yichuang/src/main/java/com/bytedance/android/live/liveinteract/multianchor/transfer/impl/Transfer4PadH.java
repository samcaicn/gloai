package com.bytedance.android.live.liveinteract.multianchor.transfer.impl;

import com.bytedance.android.live.liveinteract.multianchor.ComponentsOption;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.TransferParam;
import com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer;
import com.bytedance.android.live.liveinteract.multianchor.utils.PreviewHelper;
import com.bytedance.android.live.liveinteract.multianchor.utils.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Transfer4PadH.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J)\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/transfer/impl/Transfer4PadH;", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;", "()V", "previewLayoutHelper", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/PreviewHelper;", "computeLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "param", "Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;", "isPreview", "", "smoothEnter", "(Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;ZLjava/lang/Boolean;)Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "supportHorizontal", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Transfer4PadH implements Transfer {

    /* renamed from: a, reason: collision with root package name */
    private final PreviewHelper f5701a = new PreviewHelper();

    @Override // com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer
    public CorePlayerLayoutData a(TransferParam transferParam, boolean z, Boolean bool) {
        l.d(transferParam, "param");
        if (z && l.a(bool, false) && transferParam.getParentW() < transferParam.getParentH()) {
            return this.f5701a.a(transferParam);
        }
        int parentH = transferParam.getParentH();
        Integer b2 = i.b(parentH, transferParam.a());
        if (b2 == null) {
            return null;
        }
        int intValue = b2.intValue();
        int a2 = transferParam.getStatusBarOption().a(transferParam.getIsFullScreen());
        ComponentsOption components = transferParam.getComponents();
        return new CorePlayerLayoutData(intValue, parentH, a2 + (components != null ? components.a() : 0), (int) ((transferParam.getParentW() - intValue) / 2.0f));
    }
}
