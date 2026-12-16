package com.bytedance.android.live.liveinteract.multianchor.transfer.impl;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.multianchor.ComponentsOption;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.TransferParam;
import com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer;
import com.bytedance.android.live.liveinteract.multianchor.transfer.e;
import com.bytedance.android.live.liveinteract.multianchor.utils.PreviewHelper;
import com.bytedance.android.live.liveinteract.multianchor.utils.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Transfer4Mobile.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J)\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u0018\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/transfer/impl/Transfer4Mobile;", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;", "()V", "fixTopMarginRatio", "", "kotlin.jvm.PlatformType", "Ljava/lang/Float;", "previewLayoutHelper", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/PreviewHelper;", "computeLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "param", "Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;", "isPreview", "", "smoothEnter", "(Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;ZLjava/lang/Boolean;)Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "supportHorizontal", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Transfer4Mobile implements Transfer {

    /* renamed from: a, reason: collision with root package name */
    private final PreviewHelper f5699a = new PreviewHelper();

    /* renamed from: b, reason: collision with root package name */
    private final Float f5700b;

    @Override // com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer
    public boolean a() {
        return false;
    }

    public Transfer4Mobile() {
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_PC_ANCHOR_INTERACT_VIDEO_MARGIN_TOP;
        l.b(settingKey, "LiveConfigSettingKeys.LI…INTERACT_VIDEO_MARGIN_TOP");
        this.f5700b = (Float) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Float.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer
    public CorePlayerLayoutData a(TransferParam transferParam, boolean z, Boolean bool) {
        l.d(transferParam, "param");
        if (z && l.a(bool, false) && transferParam.getParentW() > transferParam.getParentH()) {
            return this.f5699a.a(transferParam);
        }
        int parentW = transferParam.getParentW();
        Integer a2 = i.a(parentW, transferParam.a());
        if (a2 == null) {
            return null;
        }
        int intValue = a2.intValue();
        int floatValue = ((int) (this.f5700b.floatValue() * e.a(parentW, 0.5625f))) + transferParam.getStatusBarOption().a(transferParam.getIsFullScreen());
        ComponentsOption components = transferParam.getComponents();
        return new CorePlayerLayoutData(parentW, intValue, floatValue + (components != null ? components.a() : 0), 0);
    }
}
