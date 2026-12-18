package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.g_.a_.aa;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PkTopTipView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkTopTipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "setData", "topTip", "Lcom/bytedance/android/livesdk/chatroom/interact/model/TopTip;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkTopTipView extends ConstraintLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4873a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private HashMap f4874b;

    public View a(int i) {
        if (this.f4874b == null) {
            this.f4874b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f4874b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f4874b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PkTopTipView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkTopTipView$Companion;", "", "()V", "TOP_TIP_HEIGHT", "", "TOP_TIP_MARQUEE_DELAY", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkTopTipView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTopTipView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_top_tip, "layout", "ttlive_view_pk_top_tip"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
        l.b(constraintLayout, "root_top_tip");
        ae.b((View) ZeusTransformUtils.preCheckCast(constraintLayout, View.class, "com.byted.broadcast.lite"), 0);
    }

    public final void setData(aa aaVar) {
        com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_top_tip, "id", "iv_top_tip")), HSImageView.class, "com.byted.broadcast.lite"), aaVar != null ? aaVar.b : null);
        String str = aaVar != null ? aaVar.a : null;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_top_tip");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_top_tip");
        textView2.setFocusable(false);
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "tv_top_tip");
        textView3.setFocusableInTouchMode(false);
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite")).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"), 2000L);
        if (aaVar != null && ((int) aaVar.c) == aa.a.c.ordinal()) {
            ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_top_tip_text_color_red, "color", "ttlive_pk_top_tip_text_color_red")));
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_tip_close, "id", "iv_tip_close")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_top_tip_close_red, "drawable", "ttlive_ic_pk_top_tip_close_red"));
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "tv_top_tip");
            textView4.setVisibility(0);
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_tip_close, "id", "iv_tip_close")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_tip_close");
            hSImageView.setVisibility(0);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout, "root_top_tip");
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout2, "root_top_tip");
            ae.b((View) ZeusTransformUtils.preCheckCast(constraintLayout2, View.class, "com.byted.broadcast.lite"), ay.b(32));
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("action_type", "show");
            map.put("content", String.valueOf((int) aaVar.c));
            h.a().a("livesdk_pk_invite_yellow_bar", map, new Object[]{Room.class});
        } else {
            if (aaVar != null && ((int) aaVar.c) == aa.a.b.ordinal()) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bC;
                l.b(cVar, "LivePluginProperties.LIV…K_TOP_TIP_HAS_BEEN_CLOSED");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_top_tip_text_color_normal, "color", "ttlive_pk_top_tip_text_color_normal")));
                    ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_tip_close, "id", "iv_tip_close")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_top_tip_close, "drawable", "ttlive_ic_pk_top_tip_close"));
                    TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView5, "tv_top_tip");
                    textView5.setVisibility(0);
                    HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_tip_close, "id", "iv_tip_close")), HSImageView.class, "com.byted.broadcast.lite");
                    l.b(hSImageView2, "iv_tip_close");
                    hSImageView2.setVisibility(0);
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
                    l.b(constraintLayout3, "root_top_tip");
                    constraintLayout3.setVisibility(0);
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
                    l.b(constraintLayout4, "root_top_tip");
                    ae.b((View) ZeusTransformUtils.preCheckCast(constraintLayout4, View.class, "com.byted.broadcast.lite"), ay.b(32));
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                    map2.put("action_type", "show");
                    map2.put("content", String.valueOf((int) aaVar.c));
                    h.a().a("livesdk_pk_invite_yellow_bar", map2, new Object[]{Room.class});
                }
            }
            ConstraintLayout constraintLayout5 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout5, "root_top_tip");
            constraintLayout5.setVisibility(8);
        }
        ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_tip_close, "id", "iv_tip_close")), HSImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(aaVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PkTopTipView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkTopTipView$setData$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkTopTipView.this.a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_top_tip");
            textView.setFocusable(true);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(PkTopTipView.this.a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_top_tip");
            textView2.setFocusableInTouchMode(true);
            ((TextView) ZeusTransformUtils.preCheckCast(PkTopTipView.this.a(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, "com.byted.broadcast.lite")).requestFocus();
        }
    }

    /* compiled from: PkTopTipView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ aa f4877b;

        c(aa aaVar) {
            this.f4877b = aaVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkTopTipView.this.a(ZeusTransformUtils.mapRes(R.id.root_top_tip, "id", "root_top_tip")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout, "root_top_tip");
            constraintLayout.setVisibility(8);
            aa aaVar = this.f4877b;
            if (aaVar != null && ((int) aaVar.c) == aa.a.b.ordinal()) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bC;
                l.b(cVar, "LivePluginProperties.LIV…K_TOP_TIP_HAS_BEEN_CLOSED");
                cVar.setValue(true);
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            aa aaVar2 = this.f4877b;
            map.put("content", String.valueOf(aaVar2 != null ? Integer.valueOf((int) aaVar2.c) : null));
            map.put("action_type", "click");
            h.a().a("livesdk_pk_invite_yellow_bar", map, new Object[]{Room.class});
        }
    }
}
