package com.bytedance.android.live.liveinteract.multianchor.layout.impl;

import com.bytedance.android.live.liveinteract.multianchor.layout.ComponentLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.layout.d;
import com.bytedance.android.live.liveinteract.multianchor.transfer.e;
import com.bytedance.android.live.liveinteract.multianchor.ui.f;
import com.bytedance.android.live.liveinteract.multianchor.ui.h;
import com.bytedance.android.live.liveinteract.multianchor.ui.i;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LayoutSpecification4Guest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/LayoutSpecification4Guest;", "", "listener", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationOwner;", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationOwner;)V", "getListener", "()Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationOwner;", "getBarTopMargin", "", "solidTopMargin", "barLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "layout", "", "params", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationParams;", "layoutPkProgressBar", "layoutTitle", "layoutWindows", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LayoutSpecification4Guest {

    /* renamed from: a, reason: collision with root package name */
    private final SpecificationOwner f5618a;

    public LayoutSpecification4Guest(SpecificationOwner specificationOwner) {
        SpecificationOwner specificationOwner2 = (SpecificationOwner) ZeusTransformUtils.wrapperContextForParams(specificationOwner, SpecificationOwner.class, "com.byted.broadcast.lite");
        l.d(specificationOwner2, "listener");
        this.f5618a = specificationOwner2;
    }

    public final void a(SpecificationParams specificationParams) {
        l.d(specificationParams, "params");
        c(specificationParams);
        b(specificationParams);
        d(specificationParams);
    }

    private final void b(SpecificationParams specificationParams) {
        Integer a2;
        i c2 = specificationParams.getWindowFrame().c();
        if (c2 == null || (a2 = d.a(specificationParams.getWindowFrame().e(), specificationParams.getWindowFrame().f(), specificationParams.getPlayerTopMargin(), specificationParams.getPlayerHeight(), specificationParams.getWindowFrame().d())) == null) {
            return;
        }
        int intValue = a2.intValue();
        if (c2.a()) {
            this.f5618a.b(specificationParams.getWindowFrame(), new ComponentLayoutData(-2, -2, intValue + c2.b(), 0, 0, 1));
        } else {
            this.f5618a.b(specificationParams.getWindowFrame(), new ComponentLayoutData(-2, -2, intValue, 0, 0, 1));
        }
    }

    private final void c(SpecificationParams specificationParams) {
        h b2 = specificationParams.getWindowFrame().b();
        if (b2 != null) {
            int a2 = b2.a();
            int b3 = b2.b();
            Integer a3 = d.a(specificationParams.getWindowFrame().e(), specificationParams.getWindowFrame().f(), specificationParams.getPlayerTopMargin(), specificationParams.getPlayerHeight(), specificationParams.getWindowFrame().d());
            if (a3 != null) {
                int a4 = d.a(a3.intValue(), b2);
                if (b2.c()) {
                    this.f5618a.a(specificationParams.getWindowFrame(), new ComponentLayoutData(a2, b3, a(a4 + b2.f(), b2), 0, 0, 1));
                } else {
                    this.f5618a.a(specificationParams.getWindowFrame(), new ComponentLayoutData(a2, b3, a(a4, b2), 0, 0, 1));
                }
            }
        }
    }

    private final int a(int i, h hVar) {
        return (int) (i - ((hVar.d() - hVar.e()) / 2.0f));
    }

    private final void d(SpecificationParams specificationParams) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(specificationParams.getWindowFrame().d(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
            SeiRegion mSeiRegion = fVar.getMSeiRegion();
            if (mSeiRegion != null) {
                this.f5618a.a(specificationParams.getWindowFrame(), fVar, new ComponentLayoutData((int) (specificationParams.getPlayerWidth() * mSeiRegion.getWidth()), (int) (specificationParams.getPlayerHeight() * mSeiRegion.getHeight()), (int) ((specificationParams.getPlayerHeight() * mSeiRegion.getY()) + specificationParams.getPlayerTopMargin() + e.a(specificationParams.getWindowFrame().e(), specificationParams.getWindowFrame().f())), (int) ((specificationParams.getPlayerWidth() * mSeiRegion.getX()) + specificationParams.getPlayerLeftMargin()), 0, 51));
            }
        }
    }
}
