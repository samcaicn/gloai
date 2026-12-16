package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.livesdk.utils.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: InteractAudienceOpenFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceOpenFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "openLinkBtn", "Landroid/view/View;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceOpenFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    private View f5468a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f5469b;

    public void a() {
        HashMap hashMap = this.f5469b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: InteractAudienceOpenFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function1<View, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f5470a = new a();

        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "it");
            g s = g.-CC.s();
            if (s != null) {
                s.b("right_away");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_audience_open, "layout", "ttlive_fragment_interact_audience_open"), container, false, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.open_link, "id", "open_link"));
        l.b(findViewById, "view.findViewById(R.id.open_link)");
        this.f5468a = findViewById;
        if (findViewById == null) {
            l.c("openLinkBtn");
        }
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(a.f5470a, Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        return inflate;
    }
}
