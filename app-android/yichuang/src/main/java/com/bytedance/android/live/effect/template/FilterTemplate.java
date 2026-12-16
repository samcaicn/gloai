package com.bytedance.android.live.effect.template;

import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: FilterTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/effect/template/FilterTemplate;", "", "itemLayoutId", "", "decor", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "(ILandroid/support/v7/widget/RecyclerView$ItemDecoration;)V", "getDecor", "()Landroid/support/v7/widget/RecyclerView$ItemDecoration;", "getItemLayoutId", "()I", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.i.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FilterTemplate {

    /* renamed from: a, reason: collision with root package name */
    private final int f4012a;

    /* renamed from: b, reason: collision with root package name */
    private final RecyclerView.ItemDecoration f4013b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FilterTemplate() {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 3
            r3.<init>(r0, r1, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.template.FilterTemplate.<init>():void");
    }

    public FilterTemplate(int i, RecyclerView.ItemDecoration itemDecoration) {
        this.f4012a = i;
        this.f4013b = itemDecoration;
    }

    public /* synthetic */ FilterTemplate(int i, RecyclerView.ItemDecoration itemDecoration, int i2, g gVar) {
        this((i2 & 1) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_live_filter_c, "layout", "ttlive_effect_item_live_filter_c") : i, (i2 & 2) != 0 ? (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite") : itemDecoration);
    }

    /* renamed from: a, reason: from getter */
    public final int getF4012a() {
        return this.f4012a;
    }

    /* renamed from: b, reason: from getter */
    public final RecyclerView.ItemDecoration getF4013b() {
        return this.f4013b;
    }
}
