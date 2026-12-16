package com.bytedance.android.live.liveinteract.multianchor.layout.impl;

import android.view.View;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.multianchor.ComponentsOption;
import com.bytedance.android.live.liveinteract.multianchor.PkProgressBarOption;
import com.bytedance.android.live.liveinteract.multianchor.StatusBarOption;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.PlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.TransferParam;
import com.bytedance.android.live.liveinteract.multianchor.layout.ComponentLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.layout.IWindowFrame;
import com.bytedance.android.live.liveinteract.multianchor.layout.IWindowLayout;
import com.bytedance.android.live.liveinteract.multianchor.layout.d;
import com.bytedance.android.live.liveinteract.multianchor.transfer.Transfer;
import com.bytedance.android.live.liveinteract.multianchor.ui.f;
import com.bytedance.android.live.liveinteract.multianchor.ui.h;
import com.bytedance.android.live.liveinteract.multianchor.utils.g;
import com.bytedance.android.live.liveinteract.multianchor.utils.i;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WindowLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0016J \u0010#\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010\f\u001a\u00020!H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/WindowLayout;", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationOwner;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "transfer", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isAnchor", "", "layoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutData;", "specification", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/LayoutSpecification4Guest;", "getTransfer", "()Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;", "computeInlineBarContentHeight", "", "barLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "createMultiAnchorEvent", "Lcom/bytedance/android/livesdk/chatroom/event/MultiAnchorEvent;", "windowFrame", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;", "getCorePlayerLayoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "sei", "", "layoutBySei", "", "onPkProgressBarLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;", "onTitleLayout", "onWindowLayout", "window", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WindowLayout implements SpecificationOwner, IWindowLayout {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f5622a;

    /* renamed from: b, reason: collision with root package name */
    private final LayoutSpecification4Guest f5623b;

    /* renamed from: c, reason: collision with root package name */
    private PlayerLayoutData f5624c;
    private final a d;
    private final Transfer e;

    public WindowLayout(a aVar, Transfer transfer) {
        Transfer transfer2 = (Transfer) ZeusTransformUtils.wrapperContextForParams(transfer, Transfer.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        l.d(transfer2, "transfer");
        this.d = aVar;
        this.e = transfer2;
        this.f5623b = new LayoutSpecification4Guest((SpecificationOwner) ZeusTransformUtils.preCheckCast(this, SpecificationOwner.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.layout.IWindowLayout
    public void a(IWindowFrame iWindowFrame, String str) {
        CorePlayerLayoutData b2;
        PlayerLayoutData a2;
        PlayerLayoutData a3;
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        l.d(str, "sei");
        if (this.f5622a || g.b(str) < 2 || (b2 = b(iWindowFrame2, str)) == null || (a2 = b2.a(str)) == null || (a3 = a2.a(g.c(str))) == null) {
            return;
        }
        this.f5623b.a(new SpecificationParams(iWindowFrame2, a3.getTopMargin(), (an.b() - a3.getWidth()) / 2, a3.getWidth(), a3.getHeight()));
        this.f5624c = a3;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.layout.IWindowLayout
    public af a(IWindowFrame iWindowFrame) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        af afVar = null;
        if (this.f5622a) {
            return null;
        }
        PlayerLayoutData playerLayoutData = this.f5624c;
        if (playerLayoutData != null) {
            h b2 = iWindowFrame2.b();
            Integer a2 = d.a(iWindowFrame2.e(), iWindowFrame2.f(), playerLayoutData.getTopMargin(), playerLayoutData.getHeight(), iWindowFrame2.d());
            if (a2 != null) {
                int intValue = a2.intValue();
                Integer b3 = d.b(iWindowFrame2.e(), iWindowFrame2.f(), playerLayoutData.getTopMargin(), playerLayoutData.getHeight(), iWindowFrame2.d());
                if (b3 != null) {
                    int intValue2 = b3.intValue();
                    afVar = new af();
                    afVar.f = iWindowFrame2.a();
                    afVar.c = 1;
                    afVar.a = (b2 == null || b2.c()) ? false : true;
                    afVar.b = a(b2);
                    afVar.e = d.a(intValue, b2);
                    afVar.d = intValue2;
                }
            }
        }
        return afVar;
    }

    private final CorePlayerLayoutData b(IWindowFrame iWindowFrame, String str) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        h b2 = iWindowFrame2.b();
        return this.e.a(new TransferParam(an.b(), an.a(), true, str, new StatusBarOption(i.a(iWindowFrame2.e(), iWindowFrame2.f(), true), an.c()), new ComponentsOption(new PkProgressBarOption((this.f5622a || b2 == null || b2.c()) ? false : true, Integer.valueOf(a(b2))))), false, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.layout.impl.SpecificationOwner
    public void a(IWindowFrame iWindowFrame, f fVar, ComponentLayoutData componentLayoutData) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        l.d(fVar, "window");
        l.d(componentLayoutData, "layoutData");
        d.a((View) ZeusTransformUtils.preCheckCast(fVar, View.class, "com.byted.broadcast.lite"), componentLayoutData);
        Integer mPosition = fVar.getMPosition();
        if (mPosition != null) {
            fVar.a(iWindowFrame2.e(), ((Number) ZeusTransformUtils.preCheckCast(mPosition, Number.class, "com.byted.broadcast.lite")).intValue(), iWindowFrame2.a());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.layout.impl.SpecificationOwner
    public void a(IWindowFrame iWindowFrame, ComponentLayoutData componentLayoutData) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        l.d(componentLayoutData, "layoutData");
        iWindowFrame2.a(componentLayoutData, iWindowFrame2.e());
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.layout.impl.SpecificationOwner
    public void b(IWindowFrame iWindowFrame, ComponentLayoutData componentLayoutData) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        l.d(componentLayoutData, "layoutData");
        com.bytedance.android.live.liveinteract.multianchor.ui.i c2 = iWindowFrame2.c();
        iWindowFrame2.a(componentLayoutData, c2 != null ? c2.c() : null);
    }

    private final int a(h hVar) {
        if (hVar == null || hVar.c()) {
            return 0;
        }
        return hVar.e();
    }
}
