package com.ss.android.ugc.live.async_pre_layout_view.provider;

import android.graphics.Canvas;
import android.text.Layout;
import kotlin.Metadata;

/* compiled from: AbsLayoutProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001 B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\fH&J\u000b\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010\u0013J\b\u0010\u001c\u001a\u00020\fH&J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0004¨\u0006!"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/provider/AbsLayoutProvider;", "T", "", "t", "(Ljava/lang/Object;)V", "layout", "Landroid/text/Layout;", "getLayout", "()Landroid/text/Layout;", "setLayout", "(Landroid/text/Layout;)V", "layoutType", "", "getLayoutType", "()I", "setLayoutType", "(I)V", "message", "getMessage", "()Ljava/lang/Object;", "setMessage", "Ljava/lang/Object;", "buildLayout", "", "dummyCanvas", "Landroid/graphics/Canvas;", "getLayoutWidthInPixel", "getOriginMessage", "getTextSizeInPixel", "parse", "listener", "Lcom/ss/android/ugc/live/async_pre_layout_view/provider/AbsLayoutProvider$ParseListener;", "ParseListener", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
/* renamed from: com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AbsLayoutProvider<T> {
    private T a;
    private Layout b;
    private int c;

    /* compiled from: AbsLayoutProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/provider/AbsLayoutProvider$ParseListener;", "", "parseFinish", "", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
    /* renamed from: com.ss.android.ugc.a.a.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a();
    }

    public abstract void a(Canvas canvas);

    public abstract void a(a aVar);

    public AbsLayoutProvider(T t) {
        this.a = t;
    }

    public final void a(Layout layout) {
        this.b = layout;
    }

    /* renamed from: e, reason: from getter */
    public final Layout getB() {
        return this.b;
    }

    public final void a(int i) {
        this.c = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final T g() {
        return this.a;
    }
}
