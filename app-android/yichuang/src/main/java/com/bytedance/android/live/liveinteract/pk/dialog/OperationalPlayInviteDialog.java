package com.bytedance.android.live.liveinteract.pk.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInteractGameConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.i;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: OperationalPlayInviteDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020!H\u0002R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/dialog/OperationalPlayInviteDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "time", "", "battleInviteType", "(Landroid/content/Context;II)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "inviteStateDispose", "Lio/reactivex/disposables/Disposable;", "leftTime", "operationalPlayType", "timeOutDispose", "cancelInvite", "", "getLayoutId", "getUserAvatarUrl", "", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "loadUserAvatar", "onAttachedToWindow", "onClick", v.a, "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onTimeoutTick", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OperationalPlayInviteDialog extends com.bytedance.android.livesdk.widget.c implements View.OnClickListener {
    public static final a a = new a(null);
    private Disposable b;
    private int c;
    private int d;
    private final CompositeDisposable e;
    private final int f;
    private final int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OperationalPlayInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.live.linkpk.c.h().a("cmd_log_link", "CANCEL_INVITE_OPERATIONAL_PLAY");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OperationalPlayInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: OperationalPlayInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "time", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            OperationalPlayInviteDialog operationalPlayInviteDialog = OperationalPlayInviteDialog.this;
            long j = operationalPlayInviteDialog.c;
            l.b(l, "time");
            operationalPlayInviteDialog.a(j - l.longValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OperationalPlayInviteDialog(android.content.Context r3, int r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.f = r4
            r2.g = r5
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.pk.dialog.OperationalPlayInviteDialog.<init>(android.content.Context, int, int):void");
    }

    /* compiled from: OperationalPlayInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/dialog/OperationalPlayInviteDialog$Companion;", "", "()V", "showDialog", "Lcom/bytedance/android/live/liveinteract/pk/dialog/OperationalPlayInviteDialog;", "context", "Landroid/content/Context;", "time", "", "battleInviteType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final OperationalPlayInviteDialog a(Context context, int i, int i2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            OperationalPlayInviteDialog operationalPlayInviteDialog = new OperationalPlayInviteDialog(context2, i, i2);
            operationalPlayInviteDialog.show();
            return operationalPlayInviteDialog;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.c = this.f;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_cancel");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_operational_play_invite_cancel_invite, "string", "ttlive_interact_pk_dialog_operational_play_invite_cancel_invite"), new Object[]{Integer.valueOf(this.c)}), CharSequence.class, "com.byted.broadcast.lite"));
        this.d = this.g;
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_wait, "id", "tv_wait")), TextView.class, "com.byted.broadcast.lite");
        if (textView3 != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.bg_cover, "id", "bg_cover")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey<LiveInteractGameConfig> settingKey = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, ((LiveInteractGameConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveInteractGameConfig.class, "com.byted.broadcast.lite")).getGameDialogCommonBackground(), 0);
        a();
        this.b = com.bytedance.android.livesdk.utils.c.b.a(1L, this.c, 1200L, 1000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        i iVar = new i();
        if (com.bytedance.android.live.linkpk.c.h().N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("game_name", "best_three");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_launch", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        h a2 = h.a();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        l.b(h, "LinkCrossRoomDataHolder.inst()");
        a2.a("livesdk_pk_game_window_show", map, new Object[]{Room.class, new s(), iVar, h.l()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_cancel");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_operational_play_invite_cancel_invite, "string", "ttlive_interact_pk_dialog_operational_play_invite_cancel_invite"), new Object[]{Long.valueOf(j)}), CharSequence.class, "com.byted.broadcast.lite"));
        if (j <= 0) {
            com.bytedance.android.live.linkpk.c.h().x = false;
            b();
            dismiss();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e.dispose();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_operational_play_invite, "layout", "ttlive_dialog_pk_operational_play_invite");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int mapRes = ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel");
        if (valueOf != null && valueOf.intValue() == mapRes) {
            HashMap hashMap = new HashMap();
            i iVar = new i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("game_name", "best_three");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_launch", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("click_content", "cancel");
            h a2 = h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("livesdk_pk_game_window_click", map, new Object[]{Room.class, new s(), iVar, h.l()});
            com.bytedance.android.live.linkpk.c.h().x = false;
            b();
            dismiss();
            return;
        }
        int mapRes2 = ZeusTransformUtils.mapRes(R.id.tv_wait, "id", "tv_wait");
        if (valueOf != null && valueOf.intValue() == mapRes2) {
            HashMap hashMap2 = new HashMap();
            i iVar2 = new i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar2.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("game_name", "best_three");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("is_launch", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("click_content", "wait");
            h a3 = h.a();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
            l.b(h2, "LinkCrossRoomDataHolder.inst()");
            a3.a("livesdk_pk_game_window_click", map2, new Object[]{Room.class, new s(), iVar2, h2.l()});
            dismiss();
        }
    }

    private final void a() {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.iv_my_avatar, "id", "iv_my_avatar"));
        if (findViewById == null) {
            l.a();
        }
        l.b(findViewById, "findViewById<HSImageView>(R.id.iv_my_avatar)!!");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
        com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        aVar.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
        aVar.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        l.b(a2, "ServiceManager.getServic….java).user().currentUser");
        hSImageView.setImageURI(a(a2));
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.iv_guest_avatar, "id", "iv_guest_avatar"));
        if (findViewById2 == null) {
            l.a();
        }
        l.b(findViewById2, "findViewById<HSImageView>(R.id.iv_guest_avatar)!!");
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
        com.facebook.drawee.e.a aVar2 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView2.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        aVar2.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
        aVar2.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
        IService a3 = e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.base.model.user.h pkRival = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getPkRival();
        l.b(pkRival, "ServiceManager.getServic…vice::class.java).pkRival");
        hSImageView2.setImageURI(a(pkRival));
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.anim_inviting, "id", "anim_inviting"));
        if (findViewById3 == null) {
            l.a();
        }
        l.b(findViewById3, "findViewById<HSImageView>(R.id.anim_inviting)!!");
        ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById3, HSImageView.class, "com.byted.broadcast.lite")).setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a("http://lf3-dycdn-tos.pstatp.com/obj/live-android/ttlive_anim_game_inviting.webp").j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    private final String a(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        ImageModel avatarThumb = hVar2.getAvatarThumb();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(avatarThumb != null ? avatarThumb.getUrls() : null, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            ImageModel avatarThumb2 = hVar2.getAvatarThumb();
            l.b(avatarThumb2, "user.avatarThumb");
            List urls = avatarThumb2.getUrls();
            l.b(urls, "user.avatarThumb.urls");
            return (String) ZeusTransformUtils.preCheckCast(kotlin.collections.s.g(urls), String.class, "com.byted.broadcast.lite");
        }
        ImageModel avatarMedium = hVar2.getAvatarMedium();
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(avatarMedium != null ? avatarMedium.getUrls() : null, Collection.class, "com.byted.broadcast.lite");
        if (!(collection2 == null || collection2.isEmpty())) {
            ImageModel avatarMedium2 = hVar2.getAvatarMedium();
            l.b(avatarMedium2, "user.avatarMedium");
            List urls2 = avatarMedium2.getUrls();
            l.b(urls2, "user.avatarMedium.urls");
            return (String) ZeusTransformUtils.preCheckCast(kotlin.collections.s.g(urls2), String.class, "com.byted.broadcast.lite");
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(hVar2.getAvatarUrl(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            return hVar2.getAvatarUrl();
        }
        ImageModel avatarLarge = hVar2.getAvatarLarge();
        Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(avatarLarge != null ? avatarLarge.getUrls() : null, Collection.class, "com.byted.broadcast.lite");
        if (collection3 == null || collection3.isEmpty()) {
            return null;
        }
        ImageModel avatarLarge2 = hVar2.getAvatarLarge();
        l.b(avatarLarge2, "user.avatarLarge");
        List urls3 = avatarLarge2.getUrls();
        l.b(urls3, "user.avatarLarge.urls");
        return (String) ZeusTransformUtils.preCheckCast(kotlin.collections.s.g(urls3), String.class, "com.byted.broadcast.lite");
    }

    private final void b() {
        System.currentTimeMillis();
        this.e.add(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleCancelInvite(com.bytedance.android.live.linkpk.c.h().c, this.d).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite")));
    }
}
