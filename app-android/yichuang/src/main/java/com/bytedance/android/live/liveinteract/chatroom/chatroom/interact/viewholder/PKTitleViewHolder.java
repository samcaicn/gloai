package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PKTitleViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J0\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKTitleViewHolder$PKTitleExpandCollapseClickListener;", "(Landroid/view/View;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKTitleViewHolder$PKTitleExpandCollapseClickListener;)V", "mIsRecommendFilterTitle", "", "getMIsRecommendFilterTitle", "()Z", "setMIsRecommendFilterTitle", "(Z)V", "mItemView", "mListener", "onBindViewHolder", "", "title", "", "showDivider", "isFilterTitle", "filterTab", "", "isOpenLocation", "Companion", "PKTitleExpandCollapseClickListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKTitleViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5193a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final View f5194b;

    /* renamed from: c, reason: collision with root package name */
    private final b f5195c;
    private boolean d;

    /* compiled from: PKTitleViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKTitleViewHolder$PKTitleExpandCollapseClickListener;", "", "onRecommendTitleFilterClick", "", "tabType", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void c(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKTitleViewHolder(View view, b bVar) {
        super(view);
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(view, "itemView");
        l.d(bVar2, "listener");
        this.f5194b = view;
        this.f5195c = bVar2;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* compiled from: PKTitleViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKTitleViewHolder$Companion;", "", "()V", "NORMAL_TITLE_HEIGHT", "", "RIVALS_ACCEPTABLE_TAB", "RIVALS_DEFAULT_TAB", "RIVALS_NEARBY_TAB", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(String str, boolean z, boolean z2, int i, boolean z3) {
        ae.b(this.f5194b, ay.b(44));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "mItemView.title");
        textView.setVisibility(0);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "mItemView.title");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        View findViewById = this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
        l.b(findViewById, "mItemView.divider");
        findViewById.setVisibility(z ? 0 : 8);
        this.d = z2;
        if (z2) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.ll_filter, "id", "ll_filter")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "mItemView.ll_filter");
            linearLayout.setVisibility(0);
            if (z3) {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "mItemView.tv_nearby");
                textView3.setVisibility(0);
            } else {
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView4, "mItemView.tv_nearby");
                textView4.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.ll_filter, "id", "ll_filter")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "mItemView.ll_filter");
            linearLayout2.setVisibility(8);
        }
        if (i == 0) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_default, "id", "tv_default")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_acceptable, "id", "tv_acceptable")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
        } else if (i == 1) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_default, "id", "tv_default")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_acceptable, "id", "tv_acceptable")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
        } else if (i == 2) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_default, "id", "tv_default")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_acceptable, "id", "tv_acceptable")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
        }
        ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_default, "id", "tv_default")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nearby, "id", "tv_nearby")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(this.f5194b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_acceptable, "id", "tv_acceptable")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PKTitleViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKTitleViewHolder.this.f5195c.c(0);
        }
    }

    /* compiled from: PKTitleViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKTitleViewHolder.this.f5195c.c(1);
        }
    }

    /* compiled from: PKTitleViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKTitleViewHolder.this.f5195c.c(2);
        }
    }
}
