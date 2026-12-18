package com.bytedance.android.live.liveinteract.multianchor.pk.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.g.m;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkDataContext;
import com.bytedance.android.live.liveinteract.multianchor.pk.j;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.PKAtmosphereAnimationUrl;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPkScoreView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\tJ\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\tJ\b\u0010\u001d\u001a\u00020\u0016H\u0002J\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\tJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010!\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/ui/MultiPkScoreView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "leftTime", "", "pkState", "punishOptimizedBlood", "", "punishOptimizedStatus", "rank", "role", "scoreText", "", "init", "", "reset", "setNormalMode", "setPkState", "state", "setRankMode", "setRole", "setScoreMode", "showResult", "result", "updateLeftTime", "updateScore", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiPkScoreView extends FrameLayout {
    private int a;
    private long b;
    private String c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private HashMap h;

    public View b(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiPkScoreView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = (long) r3
            r2.b = r3
            r3 = -1
            r2.d = r3
            int r3 = com.bytedance.android.live.liveinteract.multianchor.pk.j.a()
            r2.e = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.pk.ui.MultiPkScoreView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_pk_score, "layout", "ttlive_view_multi_pk_score"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "score_text");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(0), CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void setPkState(int state) {
        this.e = state;
        if (state != j.c()) {
            this.g = false;
            this.f = false;
            c();
        }
    }

    public final void a() {
        this.b = Integer.MAX_VALUE;
        a(IHostAction.IBeautyValueChangeService.GENDER_MALE, 0);
    }

    public final void setRole(int role) {
        this.a = role;
        if (m.a(role)) {
            ((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_multi_pk_audience, "string", "ttlive_multi_pk_audience"));
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "score_tag");
            ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), false);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "score_text");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), true);
            return;
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "score_text");
        String str = this.c;
        textView2.setText((CharSequence) (str != null ? ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(String.valueOf(0), CharSequence.class, "com.byted.broadcast.lite")));
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "score_tag");
        ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"), true);
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "score_text");
        ay.a((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"), true);
    }

    public final void a(long j) {
        MultiAnchorPkDataContext context;
        BattleSetting k;
        String str;
        this.b = j;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, "com.byted.broadcast.lite")) && this.d > 0 && this.e == j.b() && (str = this.c) != null) {
            a(str, this.d);
        }
        if (this.e != j.c() || (context = MultiAnchorPkDataContext.b.getContext()) == null || (k = context.getK()) == null) {
            return;
        }
        if (!this.f && k.needHide(k.getStatusDisplayDuration(), j)) {
            a.e(MultiAnchorPkDataContext.b.a(), "hide emoji and rank  " + k);
            e();
            this.f = true;
        }
        if (this.g || !k.needHide(k.getBloodDisplayDuration(), j)) {
            return;
        }
        a.e(MultiAnchorPkDataContext.b.a(), "hide pk score " + k);
        d();
        this.g = true;
    }

    public final void a(int i) {
        if (i == MultiAnchorPkDataContext.b.d()) {
            z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_score_empty, "drawable", "ttlive_ic_multi_pk_score_empty")));
            return;
        }
        SettingKey<PKAtmosphereAnimationUrl> settingKey = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
        l.b(settingKey, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
        PKAtmosphereAnimationUrl pKAtmosphereAnimationUrl = (PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite");
        if (i == MultiAnchorPkDataContext.b.b()) {
            z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), pKAtmosphereAnimationUrl.getE(), ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
        } else {
            z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), pKAtmosphereAnimationUrl.getF(), ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
        }
    }

    public final void a(String str, int i) {
        int mapRes;
        l.d(str, "scoreText");
        if (m.a(this.a)) {
            return;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "score_text");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        if (this.e != j.b()) {
            this.c = str;
            this.d = i;
            return;
        }
        if (this.b > 10) {
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"))) {
                z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_score_empty, "drawable", "ttlive_ic_multi_pk_score_empty")));
            } else {
                if (i == 1) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_one, "drawable", "ttlive_ic_multi_pk_one");
                } else if (i == 2) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_two, "drawable", "ttlive_ic_multi_pk_two");
                } else if (i == 3) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_three, "drawable", "ttlive_ic_multi_pk_three");
                } else if (i == 4) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_four, "drawable", "ttlive_ic_multi_pk_four");
                } else {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_score_empty, "drawable", "ttlive_ic_multi_pk_score_empty");
                }
                z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), Integer.valueOf(mapRes));
            }
        } else {
            SettingKey<PKAtmosphereAnimationUrl> settingKey = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
            l.b(settingKey, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
            PKAtmosphereAnimationUrl pKAtmosphereAnimationUrl = (PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite");
            if (i != this.d || this.b == 10) {
                if (i == 1) {
                    z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), pKAtmosphereAnimationUrl.getE(), ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
                } else {
                    z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), pKAtmosphereAnimationUrl.getF(), ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
                }
            }
        }
        this.c = str;
        this.d = i;
    }

    private final void c() {
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "score_tag");
        ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), true);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "score_text");
        ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), true);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_score_view, "id", "ll_score_view")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "ll_score_view");
        linearLayout.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_multi_pk_score, "drawable", "ttlive_bg_multi_pk_score")));
    }

    private final void d() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_text, "id", "score_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "score_text");
        ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), false);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_score_view, "id", "ll_score_view")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "ll_score_view");
        linearLayout.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"))) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "score_tag");
            ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), false);
        }
    }

    private final void e() {
        z.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.score_tag, "id", "score_tag")), HSImageView.class, "com.byted.broadcast.lite"), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_pk_score_empty, "drawable", "ttlive_ic_multi_pk_score_empty")));
    }
}
