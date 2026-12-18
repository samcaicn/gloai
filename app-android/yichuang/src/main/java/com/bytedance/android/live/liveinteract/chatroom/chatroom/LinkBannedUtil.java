package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkBannedUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J6\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004J,\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil;", "", "()V", "ANCHOR_LINK", "", "PK", "PK_ROOM_BUTTON_LEFT_PADDING", "", "RADIO_LIVE_LINK", "VIDEO_LIVE_LINK", "getBanTime", "contentStringId", "", "latestBanRecord", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LatestBanRecord;", "handleBanned", "", "context", "Landroid/content/Context;", "titleStringId", "banType", "showAnchorLinkBanDialog", "banUser", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/BanUser;", "showAudienceLinkBanDialog", "isAnchor", "", "showPkBanDialog", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkBannedUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkBannedUtil f4580a = new LinkBannedUtil();

    private LinkBannedUtil() {
    }

    public final void a(Context context, com.bytedance.android.live.network.response.d<LatestBanRecord> dVar, int i, int i2, String str) {
        String a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(dVar, "latestBanRecord");
        l.d(str, "banType");
        if (context2 == null) {
            return;
        }
        if (((LatestBanRecord) ZeusTransformUtils.preCheckCast(dVar.data, LatestBanRecord.class, "com.byted.broadcast.lite")).getD()) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_being_banned_tip_forever, "string", "ttlive_live_being_banned_tip_forever"));
            l.b(a2, "ResUtil.getString(R.stri…being_banned_tip_forever)");
        } else {
            StringBuilder sb = new StringBuilder();
            int f4422a = (int) (((((LatestBanRecord) ZeusTransformUtils.preCheckCast(dVar.data, LatestBanRecord.class, "com.byted.broadcast.lite")).getF4422a() - (dVar.extra.now / 1000)) + ((LatestBanRecord) ZeusTransformUtils.preCheckCast(dVar.data, LatestBanRecord.class, "com.byted.broadcast.lite")).getF4423b()) / 60);
            if (f4422a < 60) {
                sb.append(f4422a);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_minute, "plurals", "ttlive_core_time_minute"), f4422a));
            } else if (f4422a < 1440) {
                int i3 = f4422a / 60;
                sb.append(i3);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_hour, "plurals", "ttlive_core_time_hour"), f4422a));
                sb.append(f4422a - (i3 * 60));
                sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_minute, "plurals", "ttlive_core_time_minute"), f4422a));
            } else {
                sb.append(f4422a / 1440);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_day, "plurals", "ttlive_core_time_day"), f4422a));
                sb.append((f4422a % 1440) / 60);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_hour, "plurals", "ttlive_core_time_hour"), f4422a));
            }
            a2 = an.a(i2, sb.toString());
            l.b(a2, "ResUtil.getString(conten… finalContent.toString())");
        }
        String str2 = a2;
        com.bytedance.android.livesdk.chatroom.ui.g gVar = new com.bytedance.android.livesdk.chatroom.ui.g(context2);
        TextView b2 = gVar.b();
        if (b2 != null) {
            Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            b2.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources != null ? resources.getString(i) : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView c2 = gVar.c();
        if (c2 != null) {
            c2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView d2 = gVar.d();
        if (d2 != null) {
            Resources resources2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            d2.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources2 != null ? resources2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_ban_tips_enter, "string", "ttlive_ban_tips_enter")) : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        View a3 = gVar.a();
        if (a3 != null) {
            a3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(gVar, context2, i, str2, dVar, str), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button f = gVar.f();
        if (f != null) {
            Resources resources3 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            glide.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources3 != null ? resources3.getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_banned_tips_known, "string", "ttlive_interact_pk_dialog_banned_tips_known")) : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Button f2 = gVar.f();
        if (f2 != null) {
            f2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(gVar, context2, i, str2, dVar, str), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        String h = ((LatestBanRecord) ZeusTransformUtils.preCheckCast(dVar.data, LatestBanRecord.class, "com.byted.broadcast.lite")).getH();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(h, CharSequence.class, "com.byted.broadcast.lite"))) {
            Button g = gVar.g();
            if (g != null) {
                g.setVisibility(8);
            }
            TextView h2 = gVar.h();
            if (h2 != null) {
                h2.setVisibility(8);
            }
        } else {
            Button g2 = gVar.g();
            if (g2 != null) {
                Resources resources4 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
                g2.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources4 != null ? resources4.getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_banned_tips_appeal, "string", "ttlive_interact_pk_dialog_banned_tips_appeal")) : null, CharSequence.class, "com.byted.broadcast.lite"));
            }
            Button g3 = gVar.g();
            if (g3 != null) {
                g3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(gVar, h, context2, i, str2, dVar, str), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
        gVar.show();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("ban_type", str);
        com.bytedance.android.livesdk.log.h.a().a("audience_ban_feature_disable_popup_show", map, new Object[0]);
    }

    /* compiled from: LinkBannedUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil$handleBanned$bannedTipsDialog$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.ui.g f4581a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f4582b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4583c;
        final /* synthetic */ String d;
        final /* synthetic */ com.bytedance.android.live.network.response.d e;
        final /* synthetic */ String f;

        a(com.bytedance.android.livesdk.chatroom.ui.g gVar, Context context, int i, String str, com.bytedance.android.live.network.response.d dVar, String str2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f4581a = gVar;
            this.f4582b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.f4583c = i;
            this.d = str;
            this.e = dVar;
            this.f = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String g = ((LatestBanRecord) ZeusTransformUtils.preCheckCast(this.e.data, LatestBanRecord.class, "com.byted.broadcast.lite")).getG();
            if (g != null) {
                IFullScreenWebPageBuilder buildFullScreenWebPage = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(this.f4582b, g);
                Resources resources = ZeusTransformUtils.getResources(this.f4582b, "com.byted.broadcast.lite");
                buildFullScreenWebPage.b(resources != null ? resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_ban_info, "string", "ttlive_ban_info")) : null).b(true).a();
                this.f4581a.dismiss();
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("ban_type", this.f);
            map.put("click_position", "ban_detail");
            com.bytedance.android.livesdk.log.h.a().a("audience_ban_feature_disable_popup_click", map, new Object[0]);
        }
    }

    /* compiled from: LinkBannedUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil$handleBanned$bannedTipsDialog$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.ui.g f4587a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f4588b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4589c;
        final /* synthetic */ String d;
        final /* synthetic */ com.bytedance.android.live.network.response.d e;
        final /* synthetic */ String f;

        b(com.bytedance.android.livesdk.chatroom.ui.g gVar, Context context, int i, String str, com.bytedance.android.live.network.response.d dVar, String str2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f4587a = gVar;
            this.f4588b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.f4589c = i;
            this.d = str;
            this.e = dVar;
            this.f = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f4587a.dismiss();
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("ban_type", this.f);
            map.put("click_position", "ok");
            com.bytedance.android.livesdk.log.h.a().a("audience_ban_feature_disable_popup_click", map, new Object[0]);
        }
    }

    /* compiled from: LinkBannedUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil$handleBanned$bannedTipsDialog$1$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.ui.g f4590a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4591b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f4592c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ com.bytedance.android.live.network.response.d f;
        final /* synthetic */ String g;

        c(com.bytedance.android.livesdk.chatroom.ui.g gVar, String str, Context context, int i, String str2, com.bytedance.android.live.network.response.d dVar, String str3) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f4590a = gVar;
            this.f4591b = str;
            this.f4592c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.d = i;
            this.e = str2;
            this.f = dVar;
            this.g = str3;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f4591b != null) {
                ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f4590a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f4591b);
                this.f4590a.dismiss();
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("ban_type", this.g);
            map.put("click_position", "appeal");
            com.bytedance.android.livesdk.log.h.a().a("audience_ban_feature_disable_popup_click", map, new Object[0]);
        }
    }

    public final void a(Context context, BanUser banUser) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (banUser == null || (str = banUser.reason) == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.ui.g gVar = new com.bytedance.android.livesdk.chatroom.ui.g(context2);
        TextView b2 = gVar.b();
        if (b2 != null) {
            Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            b2.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources != null ? resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_pk_hasbeen_banned, "string", "ttlive_pk_hasbeen_banned")) : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView c2 = gVar.c();
        if (c2 != null) {
            c2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(banUser.url, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView d2 = gVar.d();
            if (d2 != null) {
                d2.setVisibility(8);
            }
            View e2 = gVar.e();
            if (e2 != null) {
                e2.setVisibility(8);
            }
        } else {
            TextView d3 = gVar.d();
            if (d3 != null) {
                d3.setVisibility(0);
            }
            View e3 = gVar.e();
            if (e3 != null) {
                e3.setVisibility(0);
            }
            TextView d4 = gVar.d();
            if (d4 != null) {
                Resources resources2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
                d4.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources2 != null ? resources2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_ban_tips_enter, "string", "ttlive_ban_tips_enter")) : null, CharSequence.class, "com.byted.broadcast.lite"));
            }
            View a2 = gVar.a();
            if (a2 != null) {
                a2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(gVar, str, context2, banUser), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
        Button f = gVar.f();
        if (f != null) {
            Resources resources3 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            glide.setText((CharSequence) ZeusTransformUtils.preCheckCast(resources3 != null ? resources3.getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_banned_tips_known, "string", "ttlive_interact_pk_dialog_banned_tips_known")) : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Button g = gVar.g();
        if (g != null) {
            g.setVisibility(8);
        }
        TextView h = gVar.h();
        if (h != null) {
            h.setVisibility(8);
        }
        Button f2 = gVar.f();
        if (f2 != null) {
            f2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(gVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        gVar.show();
    }

    /* compiled from: LinkBannedUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil$showPkBanDialog$1$bannedTipsDialog$1$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/LinkBannedUtil$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.ui.g f4593a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4594b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f4595c;
        final /* synthetic */ BanUser d;

        d(com.bytedance.android.livesdk.chatroom.ui.g gVar, String str, Context context, BanUser banUser) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f4593a = gVar;
            this.f4594b = str;
            this.f4595c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.d = banUser;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = this.d.url;
            if (str != null) {
                IFullScreenWebPageBuilder buildFullScreenWebPage = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(this.f4595c, str);
                Resources resources = ZeusTransformUtils.getResources(this.f4595c, "com.byted.broadcast.lite");
                buildFullScreenWebPage.b(resources != null ? resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_ban_info, "string", "ttlive_ban_info")) : null).b(true).a();
                this.f4593a.dismiss();
            }
        }
    }

    /* compiled from: LinkBannedUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.ui.g f4596a;

        e(com.bytedance.android.livesdk.chatroom.ui.g gVar) {
            this.f4596a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f4596a.dismiss();
        }
    }
}
