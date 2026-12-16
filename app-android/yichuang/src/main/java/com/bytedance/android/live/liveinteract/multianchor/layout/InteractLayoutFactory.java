package com.bytedance.android.live.liveinteract.multianchor.layout;

import com.bytedance.android.live.liveinteract.multianchor.layout.impl.WindowLayout;
import com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4FoldFull;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4Mobile;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4PadH;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4PadV;
import com.bytedance.android.live.liveinteract.multianchor.utils.DeviceType;
import com.bytedance.android.live.liveinteract.multianchor.utils.LiveType;
import com.bytedance.android.live.liveinteract.multianchor.utils.NewLayoutSupport;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractLayoutFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/InteractLayoutFactory;", "", "()V", "createLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;", "param", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/LayoutCreatorParam;", "createNewLayout", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractLayoutFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final InteractLayoutFactory f5625a = new InteractLayoutFactory();

    private InteractLayoutFactory() {
    }

    public final IWindowLayout a(LayoutCreatorParam layoutCreatorParam) {
        l.d(layoutCreatorParam, "param");
        if (layoutCreatorParam.getIsAnchor()) {
            return null;
        }
        if (layoutCreatorParam.getLiveType() == LiveType.PC_LIVE || layoutCreatorParam.getLiveType() == LiveType.VIDEO) {
            return b(layoutCreatorParam);
        }
        return null;
    }

    private final IWindowLayout b(LayoutCreatorParam layoutCreatorParam) {
        Transfer transfer;
        if (!NewLayoutSupport.f5716a.a(layoutCreatorParam.getLiveType(), layoutCreatorParam.getDeviceType(), layoutCreatorParam.getIsPortrait())) {
            return null;
        }
        if (layoutCreatorParam.getDeviceType() == DeviceType.NORMAL_MOBILE) {
            transfer = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4Mobile(), Transfer.class, "com.byted.broadcast.lite");
        } else if (layoutCreatorParam.getDeviceType() == DeviceType.FOLD_FULL) {
            transfer = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4FoldFull(), Transfer.class, "com.byted.broadcast.lite");
        } else if (layoutCreatorParam.getDeviceType() == DeviceType.PAD && layoutCreatorParam.getIsPortrait()) {
            transfer = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4PadV(), Transfer.class, "com.byted.broadcast.lite");
        } else {
            transfer = (layoutCreatorParam.getDeviceType() != DeviceType.PAD || layoutCreatorParam.getIsPortrait()) ? null : (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4PadH(), Transfer.class, "com.byted.broadcast.lite");
        }
        if (transfer != null) {
            return (IWindowLayout) ZeusTransformUtils.preCheckCast(new WindowLayout(layoutCreatorParam.getDataCenter(), transfer), IWindowLayout.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
