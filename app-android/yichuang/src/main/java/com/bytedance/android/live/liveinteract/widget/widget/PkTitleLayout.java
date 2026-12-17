package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.GradientTextView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleTitleConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PkTitleLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkTitleLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "setAnchorState", "setOperationalPlayState", "timeStamp", "", "setPenalState", "skinType", "setPkState", "setTitleBackground", "supportHandleSchemePenalty", "", "supportHandleSchemePk", "updateOperationalPlayTime", "updateTime", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkTitleLayout extends LinearLayout {
    public static final a a = new a(null);
    private HashMap b;

    public View a(int i) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PkTitleLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkTitleLayout$Companion;", "", "()V", "TITLE_CONTENT_LEFT_PADDING_NORMAL", "", "TITLE_CONTENT_LEFT_PADDING_SPECIAL_SKIN", "TITLE_CONTENT_RIGHT_PADDING_NORMAL", "TITLE_CONTENT_RIGHT_PADDING_SPECIAL_SKIN", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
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
    public PkTitleLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkTitleLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_title, "layout", "ttlive_view_pk_title"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        setOrientation(0);
        ((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite")).a(true, Color.parseColor("#ffca69e1"), Color.parseColor("#ff7851ff"));
    }

    public final void a() {
        setTitleBackground(0L);
        UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), 0);
        UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 0);
        UIUtils.setViewVisibility((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite"), 8);
        UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "rl_title");
        relativeLayout.setClickable(false);
        ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_linking_hint, "drawable", "ttlive_ic_linking_hint"));
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "iv_pk_icon");
        hSImageView.getLayoutParams().width = an.a(24.0f);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView2, "iv_pk_icon");
        hSImageView2.getLayoutParams().height = an.a(14.0f);
        ((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite")).setGradient(true);
        GradientTextView gradientTextView = (GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(gradientTextView, "tv_pk_title");
        gradientTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_in_progress, "string", "ttlive_live_interact_in_progress")), CharSequence.class, "com.byted.broadcast.lite"));
        ((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite")).a(true, Color.parseColor("#ffca69e1"), Color.parseColor("#ff7851ff"));
    }

    public final void a(long j, long j2) {
        BattleTitleConfig battleTitleConfig;
        ImageModel imageModel;
        ImageModel imageModel2;
        ImageModel imageModel3;
        ImageModel imageModel4;
        ImageModel imageModel5;
        ((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        setTitleBackground(j2);
        UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), 0);
        UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "rl_title");
        boolean z = true;
        relativeLayout.setClickable(true);
        BattleTitleConfig battleTitleConfig2 = com.bytedance.android.live.linkpk.c.h().t;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast((battleTitleConfig2 == null || (imageModel5 = battleTitleConfig2.newIcon) == null) ? null : imageModel5.getUrls(), Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
            BattleTitleConfig battleTitleConfig3 = com.bytedance.android.live.linkpk.c.h().t;
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, battleTitleConfig3 != null ? battleTitleConfig3.newIcon : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
            BattleTitleConfig battleTitleConfig4 = com.bytedance.android.live.linkpk.c.h().t;
            if ((battleTitleConfig4 == null || (imageModel4 = battleTitleConfig4.newIcon) == null || imageModel4.width != 0) && ((battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t) == null || (imageModel3 = battleTitleConfig.newIcon) == null || imageModel3.height != 0)) {
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView2, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
                BattleTitleConfig battleTitleConfig5 = com.bytedance.android.live.linkpk.c.h().t;
                layoutParams.width = an.a((battleTitleConfig5 == null || (imageModel2 = battleTitleConfig5.newIcon) == null) ? 0 : imageModel2.width);
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView3, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams2 = hSImageView3.getLayoutParams();
                BattleTitleConfig battleTitleConfig6 = com.bytedance.android.live.linkpk.c.h().t;
                layoutParams2.height = an.a((battleTitleConfig6 == null || (imageModel = battleTitleConfig6.newIcon) == null) ? 0 : imageModel.height);
            } else {
                HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView4, "iv_pk_icon");
                hSImageView4.getLayoutParams().width = an.a(24.0f);
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView5, "iv_pk_icon");
                hSImageView5.getLayoutParams().height = an.a(14.0f);
            }
        } else {
            if (j2 != 0) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map == null || map.isEmpty())) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.g : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence == null || charSequence.length() == 0)) {
                        HSImageView hSImageView6 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView6, anVar2 != null ? anVar2.g : null);
                    }
                }
            }
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
        }
        BattleTitleConfig battleTitleConfig7 = com.bytedance.android.live.linkpk.c.h().t;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig7 != null ? battleTitleConfig7.content : null, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 != null && charSequence2.length() != 0) {
            z = false;
        }
        if (!z) {
            UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 0);
            GradientTextView gradientTextView = (GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(gradientTextView, "tv_pk_title");
            BattleTitleConfig battleTitleConfig8 = com.bytedance.android.live.linkpk.c.h().t;
            gradientTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig8 != null ? battleTitleConfig8.content : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (c()) {
            UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 0);
        } else {
            UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 8);
        }
        c(j, j2);
    }

    /* compiled from: PkTitleLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILiveService liveService;
            HashMap hashMap = new HashMap();
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("game_name", "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("click_time", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a.a("livesdk_pk_time_click", map, new Object[]{Room.class, new s(), iVar, h.l()});
            BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.scheme : null, CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || charSequence.length() == 0) || (liveService = TTLiveService.getLiveService()) == null) {
                return;
            }
            liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkTitleLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(com.bytedance.android.live.linkpk.c.h().t.scheme));
        }
    }

    public final void setOperationalPlayState(long timeStamp) {
        BattleTitleConfig battleTitleConfig;
        ImageModel imageModel;
        ImageModel imageModel2;
        ImageModel imageModel3;
        ImageModel imageModel4;
        ImageModel imageModel5;
        ((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        setTitleBackground(0L);
        BattleTitleConfig battleTitleConfig2 = com.bytedance.android.live.linkpk.c.h().t;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast((battleTitleConfig2 == null || (imageModel5 = battleTitleConfig2.newIcon) == null) ? null : imageModel5.getUrls(), Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
            BattleTitleConfig battleTitleConfig3 = com.bytedance.android.live.linkpk.c.h().t;
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, battleTitleConfig3 != null ? battleTitleConfig3.newIcon : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
            BattleTitleConfig battleTitleConfig4 = com.bytedance.android.live.linkpk.c.h().t;
            if ((battleTitleConfig4 == null || (imageModel4 = battleTitleConfig4.newIcon) == null || imageModel4.width != 0) && ((battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t) == null || (imageModel3 = battleTitleConfig.newIcon) == null || imageModel3.height != 0)) {
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView2, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
                BattleTitleConfig battleTitleConfig5 = com.bytedance.android.live.linkpk.c.h().t;
                layoutParams.width = an.a((battleTitleConfig5 == null || (imageModel2 = battleTitleConfig5.newIcon) == null) ? 0 : imageModel2.width);
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView3, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams2 = hSImageView3.getLayoutParams();
                BattleTitleConfig battleTitleConfig6 = com.bytedance.android.live.linkpk.c.h().t;
                layoutParams2.height = an.a((battleTitleConfig6 == null || (imageModel = battleTitleConfig6.newIcon) == null) ? 0 : imageModel.height);
            } else {
                HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView4, "iv_pk_icon");
                hSImageView4.getLayoutParams().width = an.a(24.0f);
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView5, "iv_pk_icon");
                hSImageView5.getLayoutParams().height = an.a(14.0f);
            }
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
            HSImageView hSImageView6 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(hSImageView6, "iv_pk_icon");
            hSImageView6.getLayoutParams().width = an.a(24.0f);
            HSImageView hSImageView7 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(hSImageView7, "iv_pk_icon");
            hSImageView7.getLayoutParams().height = an.a(14.0f);
        }
        UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), 0);
        UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 8);
        UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 0);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "rl_title");
        relativeLayout.setClickable(true);
        a(timeStamp);
    }

    /* compiled from: PkTitleLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILiveService liveService;
            HashMap hashMap = new HashMap();
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("game_name", "best_three");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("click_time", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a.a("livesdk_pk_time_click", map, new Object[]{Room.class, new s(), iVar, h.l()});
            BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.scheme : null, CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || charSequence.length() == 0) || (liveService = TTLiveService.getLiveService()) == null) {
                return;
            }
            liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkTitleLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(com.bytedance.android.live.linkpk.c.h().t.scheme));
        }
    }

    public final void b(long j, long j2) {
        String a2;
        BattleTitleConfig battleTitleConfig;
        ImageModel imageModel;
        ImageModel imageModel2;
        ImageModel imageModel3;
        ImageModel imageModel4;
        ImageModel imageModel5;
        ((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        setTitleBackground(j2);
        UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), 8);
        UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 0);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_title, "id", "rl_title")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "rl_title");
        boolean z = true;
        relativeLayout.setClickable(true);
        ((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite")).setGradient(false);
        if (j2 != 0) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map == null || map.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.d : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || charSequence.length() == 0)) {
                    try {
                        GradientTextView gradientTextView = (GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite");
                        SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        gradientTextView.setTextColor(Color.parseColor(anVar2 != null ? anVar2.d : null));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        BattleTitleConfig battleTitleConfig2 = com.bytedance.android.live.linkpk.c.h().u;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast((battleTitleConfig2 == null || (imageModel5 = battleTitleConfig2.newIcon) == null) ? null : imageModel5.getUrls(), Collection.class, "com.byted.broadcast.lite");
        if (collection != null && !collection.isEmpty()) {
            z = false;
        }
        if (!z) {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite"), 0);
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
            BattleTitleConfig battleTitleConfig3 = com.bytedance.android.live.linkpk.c.h().u;
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, battleTitleConfig3 != null ? battleTitleConfig3.newIcon : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk, "drawable", "ttlive_ic_pk"));
            BattleTitleConfig battleTitleConfig4 = com.bytedance.android.live.linkpk.c.h().u;
            if ((battleTitleConfig4 == null || (imageModel4 = battleTitleConfig4.newIcon) == null || imageModel4.width != 0) && ((battleTitleConfig = com.bytedance.android.live.linkpk.c.h().u) == null || (imageModel3 = battleTitleConfig.newIcon) == null || imageModel3.height != 0)) {
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView2, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
                BattleTitleConfig battleTitleConfig5 = com.bytedance.android.live.linkpk.c.h().u;
                layoutParams.width = an.a((battleTitleConfig5 == null || (imageModel2 = battleTitleConfig5.newIcon) == null) ? 0 : imageModel2.width);
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView3, "iv_pk_icon");
                ViewGroup.LayoutParams layoutParams2 = hSImageView3.getLayoutParams();
                BattleTitleConfig battleTitleConfig6 = com.bytedance.android.live.linkpk.c.h().u;
                layoutParams2.height = an.a((battleTitleConfig6 == null || (imageModel = battleTitleConfig6.newIcon) == null) ? 0 : imageModel.height);
            } else {
                HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView4, "iv_pk_icon");
                hSImageView4.getLayoutParams().width = an.a(24.0f);
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_pk_icon, "id", "iv_pk_icon")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView5, "iv_pk_icon");
                hSImageView5.getLayoutParams().height = an.a(14.0f);
            }
        }
        GradientTextView gradientTextView2 = (GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(gradientTextView2, "tv_pk_title");
        BattleTitleConfig battleTitleConfig7 = com.bytedance.android.live.linkpk.c.h().u;
        if (battleTitleConfig7 == null || (a2 = battleTitleConfig7.content) == null) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_penalty_title, "string", "ttlive_live_interact_penalty_title"));
        }
        gradientTextView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        if (d()) {
            UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 0);
        } else {
            UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 8);
        }
        UIUtils.setViewVisibility((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite"), 8);
        c(j, j2);
    }

    /* compiled from: PkTitleLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILiveService liveService;
            HashMap hashMap = new HashMap();
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("game_name", "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("click_time", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a.a("livesdk_pk_time_click", map, new Object[]{Room.class, new s(), iVar, h.l()});
            BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().u;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.scheme : null, CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || charSequence.length() == 0) || (liveService = TTLiveService.getLiveService()) == null) {
                return;
            }
            liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkTitleLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(com.bytedance.android.live.linkpk.c.h().u.scheme));
        }
    }

    public final void c(long j, long j2) {
        CharSequence charSequence;
        BattleSetting battleSetting;
        UIUtils.setViewVisibility((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite"), 0);
        if (j2 != 0) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map == null || map.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.d : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence2 == null || charSequence2.length() == 0)) {
                    try {
                        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                        SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        noPaddingTextView.setTextColor(Color.parseColor(anVar2 != null ? anVar2.d : null));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView2, "tv_time");
        if (((c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite")) == c.f.e && (battleSetting = com.bytedance.android.live.linkpk.c.h().bn) != null && battleSetting.punishOptimizeOn) {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast('(' + j + "s)", CharSequence.class, "com.byted.broadcast.lite");
        } else {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(br.a(j), CharSequence.class, "com.byted.broadcast.lite");
        }
        noPaddingTextView2.setText(charSequence);
    }

    public final void a(long j) {
        UIUtils.setViewVisibility((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite"), 0);
        UIUtils.setViewVisibility((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite"), 0);
        ((GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite")).setGradient(false);
        GradientTextView gradientTextView = (GradientTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_pk_title, "id", "tv_pk_title")), GradientTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(gradientTextView, "tv_pk_title");
        BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t;
        gradientTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.content : null, CharSequence.class, "com.byted.broadcast.lite"));
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView, "tv_time");
        noPaddingTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_title_count_s, "string", "ttlive_interact_pk_operational_play_title_count_s"), new Object[]{Long.valueOf(j)}), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void setTitleBackground(long skinType) {
        if (skinType != 0) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            boolean z = true;
            if (!(map == null || map.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(skinType)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.f : null, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                }
                if (!z) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(skinType)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    int c2 = bg.c(anVar2 != null ? anVar2.e : null);
                    HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(hSImageView, "title_background");
                    ae.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), an.a(c2));
                    ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_content, "id", "title_content")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(an.a(20.0f), 0, an.a(20.0f), 0);
                    HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite");
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey4 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey4, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar3 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(skinType)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, anVar3 != null ? anVar3.f : null);
                    UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite"), 0);
                    return;
                }
            }
        }
        ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_content, "id", "title_content")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(an.a(12.0f), 0, an.a(12.0f), 0);
        ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_new_title, "drawable", "ttlive_bg_pk_new_title"));
        UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title_background, "id", "title_background")), HSImageView.class, "com.byted.broadcast.lite"), 0);
    }

    private final boolean c() {
        BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().t;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.scheme : null, CharSequence.class, "com.byted.broadcast.lite");
        return !(charSequence == null || charSequence.length() == 0);
    }

    private final boolean d() {
        BattleTitleConfig battleTitleConfig = com.bytedance.android.live.linkpk.c.h().u;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleTitleConfig != null ? battleTitleConfig.scheme : null, CharSequence.class, "com.byted.broadcast.lite");
        return !(charSequence == null || charSequence.length() == 0);
    }
}
