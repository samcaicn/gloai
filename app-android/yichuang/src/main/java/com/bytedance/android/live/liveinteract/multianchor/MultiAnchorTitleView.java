package com.bytedance.android.live.liveinteract.multianchor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.pk.j;
import com.bytedance.android.live.liveinteract.widget.widget.NoPaddingTextView;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorTitleView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\tJ\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorTitleView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentState", "getCurrentState", "()I", "setCurrentState", "(I)V", "init", "", "resetBackground", "updateBackground", "resId", "updatePkState", "state", "updatePkTime", "timeStamp", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiAnchorTitleView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private int f5613a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f5614b;

    public View c(int i) {
        if (this.f5614b == null) {
            this.f5614b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f5614b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f5614b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: getCurrentState, reason: from getter */
    public final int getF5613a() {
        return this.f5613a;
    }

    public final void setCurrentState(int i) {
        this.f5613a = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorTitleView(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            int r3 = com.bytedance.android.live.liveinteract.multianchor.pk.j.a()
            r2.f5613a = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorTitleView.<init>(android.content.Context):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_anchor_link_title, "layout", "ttlive_view_multi_anchor_link_title"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    public final void a(int i) {
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "title_background");
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        layoutParams.height = an.a(20.0f);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "title_background");
        hSImageView2.setLayoutParams(layoutParams);
        ((HSImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite")).setActualImageResource(i);
    }

    public final void a() {
        a(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_multi_anchor_link_title, "drawable", "ttlive_bg_multi_anchor_link_title"));
    }

    public final void b(int i) {
        if (i == this.f5613a) {
            return;
        }
        this.f5613a = i;
        if (i == j.b()) {
            UIUtils.updateLayout((ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite"), ay.b(24), ay.b(14));
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite");
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite");
            if (imageView2 != null) {
                imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
            }
            NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            if (noPaddingTextView != null) {
                noPaddingTextView.setVisibility(8);
            }
            NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            if (noPaddingTextView2 != null) {
                noPaddingTextView2.setVisibility(0);
                return;
            }
            return;
        }
        if (i == j.c()) {
            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite");
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            NoPaddingTextView noPaddingTextView3 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            if (noPaddingTextView3 != null) {
                noPaddingTextView3.setVisibility(0);
            }
            NoPaddingTextView noPaddingTextView4 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            if (noPaddingTextView4 != null) {
                noPaddingTextView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_penalty_title_optimize, "string", "ttlive_live_interact_penalty_title_optimize")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            NoPaddingTextView noPaddingTextView5 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            if (noPaddingTextView5 != null) {
                noPaddingTextView5.setVisibility(0);
                return;
            }
            return;
        }
        UIUtils.updateLayout((ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite"), ay.b(14), ay.b(14));
        ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        ImageView imageView5 = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.iv_link_icon, "id", "iv_link_icon")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView5 != null) {
            imageView5.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_anchor_link_title_linking_hint, "drawable", "ttlive_ic_multi_anchor_link_title_linking_hint"));
        }
        NoPaddingTextView noPaddingTextView6 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView6 != null) {
            noPaddingTextView6.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_in_progress, "string", "ttlive_live_interact_in_progress"));
        }
        NoPaddingTextView noPaddingTextView7 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView7 != null) {
            noPaddingTextView7.setVisibility(0);
        }
        NoPaddingTextView noPaddingTextView8 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView8 != null) {
            noPaddingTextView8.setVisibility(8);
        }
    }

    public final void a(long j) {
        CharSequence charSequence;
        BattleSetting f;
        com.bytedance.ies.sdk.widgets.e b2;
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        l.b(noPaddingTextView, "tv_time");
        com.bytedance.android.live.liveinteract.multianchor.pk.b context = com.bytedance.android.live.liveinteract.multianchor.pk.b.b.getContext();
        if (context != null && (f = context.f()) != null && f.punishOptimizeOn) {
            com.bytedance.android.live.liveinteract.multianchor.pk.b context2 = com.bytedance.android.live.liveinteract.multianchor.pk.b.b.getContext();
            Integer num = (context2 == null || (b2 = context2.b()) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite");
            int c2 = j.c();
            if (num != null && num.intValue() == c2) {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast('(' + j + "s)", CharSequence.class, "com.byted.broadcast.lite");
                noPaddingTextView.setText(charSequence);
            }
        }
        charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(br.a(j), CharSequence.class, "com.byted.broadcast.lite");
        noPaddingTextView.setText(charSequence);
    }
}
