package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PKRivalsSearchHistoryView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0006\u0010\u0017\u001a\u00020\u0013J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0014J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\fJ\u0016\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "callback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView$Callback;", "maxHeight", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "bindData", "", "words", "", "", "init", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setCallBack", "cb", "setData", "Callback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsSearchHistoryView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private int f5301a;

    /* renamed from: b, reason: collision with root package name */
    private a f5302b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f5303c;

    /* compiled from: PKRivalsSearchHistoryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView$Callback;", "", "onClearHistoryClick", "", "onSearchHistoryClick", "words", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void b();

        void b(String str);
    }

    public View a(int i) {
        if (this.f5303c == null) {
            this.f5303c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f5303c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f5303c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: getMaxHeight, reason: from getter */
    public final int getF5301a() {
        return this.f5301a;
    }

    public final void setMaxHeight(int i) {
        this.f5301a = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PKRivalsSearchHistoryView(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5)
            r0 = -1
            r3.f5301a = r0
            if (r4 == 0) goto L21
            int[] r1 = com.byted.broadcast.lite.R.styleable.PKRivalsSearchHistoryView
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            goto L22
        L21:
            r4 = 0
        L22:
            if (r4 == 0) goto L3d
            int r5 = com.byted.broadcast.lite.R.styleable.PKRivalsSearchHistoryView_maxHeight     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "styleable"
            java.lang.String r2 = "PKRivalsSearchHistoryView_maxHeight"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r1, r2)     // Catch: java.lang.Throwable -> L36
            int r5 = r4.getDimensionPixelSize(r5, r0)     // Catch: java.lang.Throwable -> L36
            r3.f5301a = r5     // Catch: java.lang.Throwable -> L36
            goto L3d
        L36:
            r5 = move-exception
            if (r4 == 0) goto L3c
            r4.recycle()
        L3c:
            throw r5
        L3d:
            if (r4 == 0) goto L42
            r4.recycle()
        L42:
            r3.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchHistoryView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_rivals_search_history, "layout", "ttlive_view_pk_rivals_search_history"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        setVisibility(8);
    }

    public final void setCallBack(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "cb");
        this.f5302b = aVar2;
    }

    public final void setData(List<String> words) {
        List<String> list = (List) ZeusTransformUtils.wrapperContextForParams(words, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_title");
            textView.setVisibility(8);
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_clear, "id", "iv_clear")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "iv_clear");
            imageView.setVisibility(8);
        } else {
            setVisibility(0);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_title");
            textView2.setVisibility(0);
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_clear, "id", "iv_clear")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "iv_clear");
            imageView2.setVisibility(0);
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_clear, "id", "tv_clear")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "tv_clear");
            textView3.setVisibility(8);
            a(list);
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_clear, "id", "iv_clear")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_clear, "id", "tv_clear")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PKRivalsSearchHistoryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(PKRivalsSearchHistoryView.this.a(ZeusTransformUtils.mapRes(R.id.iv_clear, "id", "iv_clear")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "iv_clear");
            imageView.setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PKRivalsSearchHistoryView.this.a(ZeusTransformUtils.mapRes(R.id.tv_clear, "id", "tv_clear")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_clear");
            textView.setVisibility(0);
        }
    }

    /* compiled from: PKRivalsSearchHistoryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRivalsSearchHistoryView.this.setVisibility(8);
            a aVar = PKRivalsSearchHistoryView.this.f5302b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    private final void a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fl_search_history, "id", "fl_search_history")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_pk_rivals_search_history_chunk, "layout", "ttlive_item_pk_rivals_search_history_chunk"), (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fl_search_history, "id", "fl_search_history")), WrapLineFlowLayout.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_history_words, "id", "tv_history_words")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                textView.setTag(str);
            }
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (textView != null) {
                textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fl_search_history, "id", "fl_search_history")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).addView(inflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PKRivalsSearchHistoryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView$bindData$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRivalsSearchHistoryView pKRivalsSearchHistoryView = PKRivalsSearchHistoryView.this;
            l.b(view, "v");
            Object tag = view.getTag();
            if (tag != null) {
                String str = (String) ZeusTransformUtils.preCheckCast(tag, String.class, "com.byted.broadcast.lite");
                a aVar = pKRivalsSearchHistoryView.f5302b;
                if (aVar != null) {
                    aVar.b(str);
                    return;
                }
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.String");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = this.f5301a;
        if (i >= 0) {
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
