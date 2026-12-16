package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AnchorLinkRandomPagerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomPagerAdapter;", "Lcom/bytedance/android/live/uikit/viewpager/AbsPagerAdapter;", "context", "Landroid/content/Context;", "inflater", "Landroid/view/LayoutInflater;", "(Landroid/content/Context;Landroid/view/LayoutInflater;)V", "items", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkAutoMatchPreviewUser;", "Lkotlin/collections/ArrayList;", "getCount", "", "getView", "Landroid/view/View;", "position", "convertView", "parent", "Landroid/view/ViewGroup;", "setItemList", "", "list", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorLinkRandomPagerAdapter extends com.bytedance.android.live.uikit.viewpager.a {
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.b> d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorLinkRandomPagerAdapter(android.content.Context r3, android.view.LayoutInflater r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.ui.AnchorLinkRandomPagerAdapter.<init>(android.content.Context, android.view.LayoutInflater):void");
    }

    public final void a(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            this.d.clear();
            this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.uikit.viewpager.a
    public View a(int i, View view, ViewGroup viewGroup) {
        if (!ZeusTransformUtils.instanceOf(view, a.class)) {
            view = null;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(view, a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            aVar = new a(this.c);
        }
        aVar.setTag(Integer.valueOf(i));
        aVar.a(((com.bytedance.android.live.liveinteract.multianchor.g.b) ZeusTransformUtils.preCheckCast(this.d.get(Math.abs(i) % this.d.size()), com.bytedance.android.live.liveinteract.multianchor.g.b.class, "com.byted.broadcast.lite")).b);
        return (View) ZeusTransformUtils.preCheckCast(aVar, View.class, "com.byted.broadcast.lite");
    }

    public int getCount() {
        ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.b> arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.size() > 1) {
            return Integer.MAX_VALUE;
        }
        return this.d.size();
    }
}
