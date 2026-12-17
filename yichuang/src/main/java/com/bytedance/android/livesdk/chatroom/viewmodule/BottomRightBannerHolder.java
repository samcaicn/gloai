package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.t;
import kotlin.u;

/* compiled from: BottomRightBannerContainerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \n*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerHolder;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerWidget;", "parentView", "Landroid/view/ViewGroup;", "stateChangeListener", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder$StateChangeListener;", "(Landroid/view/ViewGroup;Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder$StateChangeListener;)V", "backgroundView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "barContainerView", "expandDrawable", "Landroid/graphics/drawable/TransitionDrawable;", "titleView", "Landroid/widget/TextView;", "createHolderView", "Landroid/view/View;", "onAttach", "", "onCollapse", "onDetach", "onExpand", "setBackgroundColor", "color", "", "updateStyle", "info", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection$BannerInfo;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomRightBannerHolder extends BannerHolder<BottomRightBannerWidget> {

    @Deprecated
    public static final b b = new b(null);
    private static boolean g;
    private final ViewGroup c;
    private final HSImageView d;
    private final TextView e;
    private final TransitionDrawable f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BottomRightBannerHolder(android.view.ViewGroup r8, com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f r9) {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.viewmodule.a$f> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            com.bytedance.android.livesdk.chatroom.viewmodule.a$f r9 = (com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f) r9
            java.lang.String r0 = "parentView"
            kotlin.jvm.internal.l.d(r8, r0)
            java.lang.String r0 = "stateChangeListener"
            kotlin.jvm.internal.l.d(r9, r0)
            int r0 = com.byted.broadcast.lite.R.id.regular_widget_container
            java.lang.String r2 = "id"
            java.lang.String r3 = "regular_widget_container"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r7.<init>(r8, r0, r9)
            android.view.View r8 = r7.a()
            int r9 = com.byted.broadcast.lite.R.id.bar_container
            java.lang.String r0 = "bar_container"
            int r9 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r9, r2, r0)
            android.view.View r8 = r8.findViewById(r9)
            java.lang.Class<android.view.ViewGroup> r9 = android.view.ViewGroup.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r1)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            com.bytedance.android.livesdk.chatroom.viewmodule.e$a r0 = new com.bytedance.android.livesdk.chatroom.viewmodule.e$a
            r0.<init>()
            java.lang.Class<android.view.View$OnClickListener> r3 = android.view.View.OnClickListener.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            android.view.View$OnClickListener r0 = (android.view.View.OnClickListener) r0
            r9.setOnClickListener(r0)
            java.lang.Class<android.view.ViewGroup> r9 = android.view.ViewGroup.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r1)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            r7.c = r8
            int r9 = com.byted.broadcast.lite.R.id.background
            java.lang.String r0 = "background"
            int r9 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r9, r2, r0)
            android.view.View r9 = r8.findViewById(r9)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r0 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r0, r1)
            com.bytedance.android.live.core.widget.HSImageView r9 = (com.bytedance.android.live.core.widget.HSImageView) r9
            r7.d = r9
            int r9 = com.byted.broadcast.lite.R.id.title
            java.lang.String r0 = "title"
            int r9 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r9, r2, r0)
            android.view.View r9 = r8.findViewById(r9)
            java.lang.Class<android.widget.TextView> r0 = android.widget.TextView.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r0, r1)
            android.widget.TextView r9 = (android.widget.TextView) r9
            r7.e = r9
            android.graphics.drawable.TransitionDrawable r9 = new android.graphics.drawable.TransitionDrawable
            r0 = 2
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r0]
            int r3 = com.byted.broadcast.lite.R.drawable.ttlive_ic_banner_collapsed
            java.lang.String r4 = "drawable"
            java.lang.String r5 = "ttlive_ic_banner_collapsed"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.graphics.drawable.Drawable r3 = com.bytedance.android.live.core.utils.an.c(r3)
            r5 = 0
            r0[r5] = r3
            int r3 = com.byted.broadcast.lite.R.drawable.ttlive_ic_banner_expanded
            java.lang.String r6 = "ttlive_ic_banner_expanded"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r6)
            android.graphics.drawable.Drawable r3 = com.bytedance.android.live.core.utils.an.c(r3)
            r4 = 1
            r0[r4] = r3
            r9.<init>(r0)
            r9.setCrossFadeEnabled(r4)
            int r0 = com.byted.broadcast.lite.R.id.expand_icon
            java.lang.String r3 = "expand_icon"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r8 = r8.findViewById(r0)
            java.lang.Class<android.widget.ImageView> r0 = android.widget.ImageView.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r1)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r0, r1)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r8.setImageDrawable(r0)
            r9.startTransition(r5)
            r7.f = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerHolder.<init>(android.view.ViewGroup, com.bytedance.android.livesdk.chatroom.viewmodule.a$f):void");
    }

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerHolder$Companion;", "", "()V", "shouldCollapse", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerHolder$barContainerView$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            kotlin.n[] nVarArr = new kotlin.n[2];
            nVarArr[0] = t.a("click_type", BottomRightBannerHolder.this.getG() ? "open" : "retract");
            nVarArr[1] = t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            a.a("live_activity_banner_button_click", ak.a(nVarArr), new Object[]{s.class, Room.class});
            BottomRightBannerHolder.this.q();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public View a(ViewGroup viewGroup) {
        kotlin.jvm.internal.l.d(viewGroup, "parentView");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_bottom_right_banner_holder, "layout", "ttlive_view_bottom_right_banner_holder"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(pare…older, parentView, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void g() {
        BottomRightBannerWidget bottomRightBannerWidget = (BottomRightBannerWidget) ZeusTransformUtils.preCheckCast(b(), BottomRightBannerWidget.class, "com.byted.broadcast.lite");
        if (bottomRightBannerWidget != null) {
            bottomRightBannerWidget.a((IBannerController) ZeusTransformUtils.preCheckCast(this, IBannerController.class, "com.byted.broadcast.lite"));
        }
        if (g) {
            p();
        } else {
            o();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void h() {
        TextView textView = this.e;
        kotlin.jvm.internal.l.b(textView, "titleView");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
        this.d.setActualImageResource(0);
        this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_regular_banner_collapse_default, "drawable", "ttlive_bg_regular_banner_collapse_default"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void e() {
        this.f.startTransition((int) 300);
        g = false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void f() {
        this.f.reverseTransition((int) 300);
        g = true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void a(i.a aVar) {
        ImageModel imageModel;
        Text text;
        kotlin.jvm.internal.l.d(aVar, "info");
        super.a(aVar);
        com.bytedance.android.livesdk.chatroom.model.h hVar = aVar.e;
        if (hVar != null) {
            if (Boolean.valueOf(hVar.d).booleanValue()) {
                ViewGroup viewGroup = this.c;
                kotlin.jvm.internal.l.b(viewGroup, "barContainerView");
                viewGroup.setVisibility(0);
            } else {
                ViewGroup viewGroup2 = this.c;
                kotlin.jvm.internal.l.b(viewGroup2, "barContainerView");
                viewGroup2.setVisibility(8);
                o();
            }
        }
        com.bytedance.android.livesdk.chatroom.model.h hVar2 = aVar.e;
        if (hVar2 != null && (text = hVar2.a) != null) {
            TextView textView = this.e;
            kotlin.jvm.internal.l.b(textView, "titleView");
            textView.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(text));
        }
        com.bytedance.android.livesdk.chatroom.model.h hVar3 = aVar.e;
        if (hVar3 != null && (imageModel = hVar3.c) != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, imageModel);
            a(0);
            if (imageModel != null) {
                return;
            }
        }
        BottomRightBannerHolder bottomRightBannerHolder = (BottomRightBannerHolder) ZeusTransformUtils.preCheckCast(this, BottomRightBannerHolder.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.model.h hVar4 = aVar.e;
        Integer num = null;
        String str = hVar4 != null ? hVar4.b : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(!(charSequence == null || charSequence.length() == 0))) {
            str = null;
        }
        try {
            num = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable unused) {
        }
        if (num != null) {
            bottomRightBannerHolder.a(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue());
        } else {
            bottomRightBannerHolder.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_regular_banner_collapse_default, "drawable", "ttlive_bg_regular_banner_collapse_default"));
        }
        ab abVar = ab.a;
    }

    private final void a(int i) {
        HSImageView hSImageView = this.d;
        kotlin.jvm.internal.l.b(hSImageView, "backgroundView");
        Drawable background = hSImageView.getBackground();
        if (ZeusTransformUtils.instanceOf(background, ShapeDrawable.class)) {
            HSImageView hSImageView2 = this.d;
            kotlin.jvm.internal.l.b(hSImageView2, "backgroundView");
            Drawable background2 = hSImageView2.getBackground();
            if (background2 == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.ShapeDrawable");
            }
            Paint paint = ((ShapeDrawable) ZeusTransformUtils.preCheckCast(background2, ShapeDrawable.class, "com.byted.broadcast.lite")).getPaint();
            kotlin.jvm.internal.l.b(paint, "(backgroundView.background as ShapeDrawable).paint");
            paint.setColor(i);
            return;
        }
        if (ZeusTransformUtils.instanceOf(background, GradientDrawable.class)) {
            HSImageView hSImageView3 = this.d;
            kotlin.jvm.internal.l.b(hSImageView3, "backgroundView");
            Drawable background3 = hSImageView3.getBackground();
            if (background3 == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            }
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(background3, GradientDrawable.class, "com.byted.broadcast.lite")).setColor(i);
            return;
        }
        if (ZeusTransformUtils.instanceOf(background, ColorDrawable.class)) {
            HSImageView hSImageView4 = this.d;
            kotlin.jvm.internal.l.b(hSImageView4, "backgroundView");
            Drawable background4 = hSImageView4.getBackground();
            if (background4 == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            }
            ((ColorDrawable) ZeusTransformUtils.preCheckCast(background4, ColorDrawable.class, "com.byted.broadcast.lite")).setColor(i);
        }
    }
}
