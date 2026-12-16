package com.ss.android.ugc.live.async_pre_layout_view.widget;

import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;

/* compiled from: LongClickableSpan.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/widget/LongClickableSpan;", "Landroid/text/style/ClickableSpan;", "responseLongClick", "", "(Z)V", "supportLongClick", "getSupportLongClick", "()Z", "onLongClick", "", "widget", "Landroid/view/View;", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
/* renamed from: com.ss.android.ugc.a.a.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class LongClickableSpan extends ClickableSpan {
    private final boolean a;

    public abstract void a(View view);

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }
}
