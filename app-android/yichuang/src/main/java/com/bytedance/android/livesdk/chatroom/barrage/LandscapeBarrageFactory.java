package com.bytedance.android.livesdk.chatroom.barrage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.barrage.setting.a;
import com.bytedance.android.livesdk.chatroom.barrage.viewholder.AdvancedBarrageViewHolder;
import com.bytedance.android.livesdk.chatroom.barrage.viewholder.GiftDanmakuViewHolder;
import com.bytedance.android.livesdk.chatroom.barrage.viewholder.SupremeDanmakuViewHolder;
import com.bytedance.android.livesdk.chatroom.barrage.viewholder.f;
import com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdk.setting.AdminDanmakuSettingConfig;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: LandscapeBarrageFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020 J \u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020 H\u0003J \u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020 H\u0007J0\u0010'\u001a\u0004\u0018\u00010\u00162\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020.J\u0018\u0010/\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020 H\u0002J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/LandscapeBarrageFactory;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cachedAdminViewHolder", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/NewAdminBarrageViewHolder;", "cachedAdvancedViewHolder", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/AdvancedBarrageViewHolder;", "cachedSupremeViewHolder", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeDanmakuViewHolder;", "cachedViewHolder", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/GiftDanmakuViewHolder;", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "getConfig", "()Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "config$delegate", "Lkotlin/Lazy;", "mBarrageLayout", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "createAdminBarrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "message", "Lcom/bytedance/android/livesdk/message/model/ScreenMessage;", "isSender", "", "isPortrait", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig;", "createChatBarrage", "Lcom/bytedance/android/livesdk/message/model/ChatMessage;", "Lcom/bytedance/android/livesdk/chatroom/barrage/setting/DanmakuSettingConfig;", "createChatViewBarrage", "self", "createGiftBarrage", "Lcom/ss/ugc/live/barrage/barrage/ViewWrapperBarrage;", "event", "Lcom/bytedance/android/livesdk/chatroom/event/GiftDanmakuEvent;", "createPrivilegeBarrage", "privilegeScreenChatMessage", "Lcom/bytedance/android/livesdk/message/model/PrivilegeScreenChatMessage;", "scrollBarrageController", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;", "speedStrategy", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "createSimpleChatBarrage", "setView", "", "view", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeBarrageFactory {
    private final g a;
    private f b;
    private AdvancedBarrageViewHolder c;
    private SupremeDanmakuViewHolder d;
    private BarrageLayout e;
    private final Context f;

    public final a.b a() {
        return (a.b) ZeusTransformUtils.preCheckCast(this.a.a(), a.b.class, "com.byted.broadcast.lite");
    }

    public LandscapeBarrageFactory(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.a = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LandscapeBarrageFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<a.b> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a.b invoke() {
            return new a.b(0, an.a(8.0f), 0, (com.ss.ugc.live.barrage.b.a) ZeusTransformUtils.preCheckCast(new com.ss.ugc.live.barrage.b.b(5, 0L, 2, (kotlin.jvm.internal.g) null), com.ss.ugc.live.barrage.b.a.class, "com.byted.broadcast.lite"), (Executor) null, 21, (kotlin.jvm.internal.g) null);
        }
    }

    public final com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage a(GiftDanmakuEvent giftDanmakuEvent, Context context, com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(giftDanmakuEvent, "event");
        l.d(context2, "context");
        l.d(aVar, "danmakuSettingConfig");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_gift, "layout", "ttlive_layout_barrage_gift"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont…ull\n                    )");
        GiftDanmakuViewHolder a2 = new GiftDanmakuViewHolder(inflate, a()).a(giftDanmakuEvent, aVar);
        GiftDanmakuBarrage giftDanmakuBarrage = new GiftDanmakuBarrage(a2.getJ(), a2.getK());
        GiftDanmakuViewHolder.a(a2, giftDanmakuEvent, (com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage) ZeusTransformUtils.preCheckCast(giftDanmakuBarrage, com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage.class, "com.byted.broadcast.lite"), null, 4, null);
        return (com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage) ZeusTransformUtils.preCheckCast(giftDanmakuBarrage, com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage.class, "com.byted.broadcast.lite");
    }

    public final com.ss.ugc.live.barrage.barrage.AbsBarrage a(s sVar, com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        l.d(sVar, "message");
        l.d(aVar, "danmakuSettingConfig");
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        User b2 = sVar.b();
        if (l.a(b, b2 != null ? b2.getId() : null)) {
            return a(sVar, true, aVar);
        }
        l.b(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a_.class), com.bytedance.android.live.emoji.api.a_.class, "com.byted.broadcast.lite")).parseEmojiIndexList((CharSequence) ZeusTransformUtils.preCheckCast(sVar.a(), CharSequence.class, "com.byted.broadcast.lite")), "ServiceManager.getServic…ndexList(message.content)");
        if ((!((Collection) ZeusTransformUtils.preCheckCast(r0, Collection.class, "com.byted.broadcast.lite")).isEmpty()) & true) {
            return a(sVar, false, aVar);
        }
        return b(sVar, aVar);
    }

    private final com.ss.ugc.live.barrage.barrage.AbsBarrage a(s sVar, boolean z, com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_landscape_text, "layout", "ttlive_layout_barrage_landscape_text"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_danmaku_text, "id", "tv_danmaku_text"));
        l.b(findViewById, "view.findViewById(R.id.tv_danmaku_text)");
        StrokeTextView strokeTextView = (StrokeTextView) ZeusTransformUtils.preCheckCast(findViewById, StrokeTextView.class, "com.byted.broadcast.lite");
        if (z) {
            strokeTextView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_landscape_self_text_danmaku, "drawable", "ttlive_bg_landscape_self_text_danmaku"));
            View view = (View) ZeusTransformUtils.preCheckCast(strokeTextView, View.class, "com.byted.broadcast.lite");
            a.C0055a b = aVar.b();
            l.b(b, "danmakuSettingConfig.curBarrageAttrs");
            ae.b(view, b.j());
        }
        if (sVar.a() != null) {
            com.bytedance.android.live.emoji.api.a aVar2 = (com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a_.class), com.bytedance.android.live.emoji.api.a_.class, "com.byted.broadcast.lite");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(sVar.a(), CharSequence.class, "com.byted.broadcast.lite");
            l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
            strokeTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar2.parseEmojiWithFontSize(context, charSequence, r6.i(), false), CharSequence.class, "com.byted.broadcast.lite"));
        }
        strokeTextView.a(3.0f, an.b(ZeusTransformUtils.mapRes(R.color.ttlive_obs_barrage_text_border_color, "color", "ttlive_obs_barrage_text_border_color")));
        strokeTextView.setShadowLayer(3.0f, 3.0f, 3.0f, an.b(ZeusTransformUtils.mapRes(R.color.ttlive_obs_barrage_text_shadow_color, "color", "ttlive_obs_barrage_text_shadow_color")));
        strokeTextView.setTypeface(Typeface.DEFAULT_BOLD);
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        strokeTextView.setTextSize(0, r8.i());
        strokeTextView.setAlpha(aVar.e() / 100.0f);
        l.b(inflate, "view");
        return (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(new com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage(inflate, a()), com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
    }

    private final com.ss.ugc.live.barrage.barrage.AbsBarrage b(s sVar, com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        int b = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_obs_barrage_text_border_color, "color", "ttlive_obs_barrage_text_border_color"));
        String a2 = sVar.a();
        l.b(a2, "message.content");
        a.C0055a b2 = aVar.b();
        l.b(b2, "danmakuSettingConfig.curBarrageAttrs");
        float i = b2.i();
        float f = NormalGiftView.ALPHA_255;
        return (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(new com.ss.ugc.live.barrage.a.e(a2, i, Color.argb((int) ((aVar.e() / 100.0f) * f), Color.red(-1), Color.green(-1), Color.blue(-1)), Typeface.DEFAULT_BOLD, an.a(100.0f), a(), 3.0f, Color.argb((int) ((aVar.e() / 100.0f) * f), Color.red(b), Color.green(b), Color.blue(b)), 0), com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
    }

    public final com.ss.ugc.live.barrage.barrage.AbsBarrage a(dc dcVar, com.ss.ugc.live.barrage.controller.ScrollBarrageController dVar, d.h hVar, boolean z, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        d.h hVar2 = (d.h) ZeusTransformUtils.wrapperContextForParams(hVar, d.h.class, "com.byted.broadcast.lite");
        l.d(dcVar, "privilegeScreenChatMessage");
        l.d(dVar, "scrollBarrageController");
        l.d(hVar2, "speedStrategy");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
        long j = dcVar.d;
        if (j == dc.e || j == dc.f) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.ENABLE_BARRAGE_VIEWHOLDER_RECREATED;
            l.b(settingKey, "LiveConfigSettingKeys.EN…RAGE_VIEWHOLDER_RECREATED");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.EN…IEWHOLDER_RECREATED.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_advanced, "layout", "ttlive_layout_barrage_advanced"), (ViewGroup) null, "com.byted.broadcast.lite");
                l.b(inflate, "LayoutInflater.from(cont…t_barrage_advanced, null)");
                BarrageLayout barrageLayout = this.e;
                if (barrageLayout == null) {
                    l.c("mBarrageLayout");
                }
                this.c = new AdvancedBarrageViewHolder(inflate, barrageLayout, privilegeDanmakuSettingConfig);
            } else if (this.c == null) {
                View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_advanced, "layout", "ttlive_layout_barrage_advanced"), (ViewGroup) null, "com.byted.broadcast.lite");
                l.b(inflate2, "LayoutInflater.from(cont…t_barrage_advanced, null)");
                BarrageLayout barrageLayout2 = this.e;
                if (barrageLayout2 == null) {
                    l.c("mBarrageLayout");
                }
                this.c = new AdvancedBarrageViewHolder(inflate2, barrageLayout2, privilegeDanmakuSettingConfig);
            }
            AdvancedBarrageViewHolder advancedBarrageViewHolder = this.c;
            if (advancedBarrageViewHolder != null) {
                advancedBarrageViewHolder.a(dcVar, z, privilegeDanmakuSettingConfig);
            }
            AdvancedBarrageViewHolder advancedBarrageViewHolder2 = this.c;
            return (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(advancedBarrageViewHolder2 != null ? advancedBarrageViewHolder2.getB() : null, com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
        }
        if (j != dc.g) {
            return null;
        }
        SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.ENABLE_BARRAGE_VIEWHOLDER_RECREATED;
        l.b(settingKey2, "LiveConfigSettingKeys.EN…RAGE_VIEWHOLDER_RECREATED");
        Object value2 = settingKey2.getValue();
        l.b(value2, "LiveConfigSettingKeys.EN…IEWHOLDER_RECREATED.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            BarrageLayout barrageLayout3 = this.e;
            if (barrageLayout3 == null) {
                l.c("mBarrageLayout");
            }
            View inflate3 = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_supreme, "layout", "ttlive_layout_barrage_supreme"), (ViewGroup) null, "com.byted.broadcast.lite");
            l.b(inflate3, "LayoutInflater.from(cont…ut_barrage_supreme, null)");
            this.d = new SupremeDanmakuViewHolder(barrageLayout3, dVar, inflate3, this.f, z, hVar2, privilegeDanmakuSettingConfig);
        } else if (this.d == null) {
            BarrageLayout barrageLayout4 = this.e;
            if (barrageLayout4 == null) {
                l.c("mBarrageLayout");
            }
            View inflate4 = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_supreme, "layout", "ttlive_layout_barrage_supreme"), (ViewGroup) null, "com.byted.broadcast.lite");
            l.b(inflate4, "LayoutInflater.from(cont…ut_barrage_supreme, null)");
            this.d = new SupremeDanmakuViewHolder(barrageLayout4, dVar, inflate4, this.f, z, hVar2, privilegeDanmakuSettingConfig);
        }
        SupremeDanmakuViewHolder supremeDanmakuViewHolder = this.d;
        if (supremeDanmakuViewHolder != null) {
            supremeDanmakuViewHolder.a(dcVar, z, privilegeDanmakuSettingConfig);
        }
        SupremeDanmakuViewHolder supremeDanmakuViewHolder2 = this.d;
        return (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(supremeDanmakuViewHolder2 != null ? supremeDanmakuViewHolder2.getA() : null, com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
    }

    public final com.ss.ugc.live.barrage.barrage.AbsBarrage a(eg egVar, boolean z, boolean z2, AdminDanmakuSettingConfig adminDanmakuSettingConfig) {
        l.d(egVar, "message");
        l.d(adminDanmakuSettingConfig, "danmakuSettingConfig");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.ENABLE_BARRAGE_VIEWHOLDER_RECREATED;
        l.b(settingKey, "LiveConfigSettingKeys.EN…RAGE_VIEWHOLDER_RECREATED");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.EN…IEWHOLDER_RECREATED.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.b = new f(ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_admin_new, "layout", "ttlive_layout_barrage_admin_new"), (ViewGroup) null, "com.byted.broadcast.lite"), adminDanmakuSettingConfig);
        } else if (this.b == null) {
            this.b = new f(ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_admin_new, "layout", "ttlive_layout_barrage_admin_new"), (ViewGroup) null, "com.byted.broadcast.lite"), adminDanmakuSettingConfig);
        }
        f fVar = this.b;
        if (fVar != null) {
            fVar.a(adminDanmakuSettingConfig);
        }
        f fVar2 = this.b;
        if (fVar2 != null) {
            fVar2.a(egVar, z2, z);
        }
        f fVar3 = this.b;
        return (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(fVar3 != null ? fVar3.a() : null, com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
    }

    public final void a(BarrageLayout barrageLayout) {
        l.d(barrageLayout, "view");
        this.e = barrageLayout;
    }
}
