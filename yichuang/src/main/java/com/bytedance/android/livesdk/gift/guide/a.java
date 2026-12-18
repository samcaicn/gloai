package com.bytedance.android.livesdk.gift.guide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.event.au;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.common.c;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.FirstChargeTipInfo;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: GiftGuideDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends c implements View.OnClickListener {
    private final String a;
    private final User b;
    private final h c;
    private final Room d;
    private final long e;
    private String f;
    private final com.bytedance.android.live.gift.b_.b g;
    private final long h;
    private final String i;
    private HSImageView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private View n;
    private boolean o;
    private com.bytedance.ies.sdk.widgets.a p;
    private Disposable q;
    private View r;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r4, com.bytedance.android.livesdkapi.depend.model.live.Room r5, com.bytedance.android.live.base.model.user.h r6, com.bytedance.android.live.gift.b_.b r7, long r8, java.lang.String r10, long r11, java.lang.String r13, com.bytedance.ies.sdk.widgets.a r14) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<com.bytedance.android.live.base.model.user.h> r0 = com.bytedance.android.live.base.model.user.h.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.base.model.user.h r6 = (com.bytedance.android.live.base.model.user.h) r6
            java.lang.Class<com.bytedance.android.live.gift.b_.b> r0 = com.bytedance.android.live.gift.b_.b.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.gift.b_.b r7 = (com.bytedance.android.live.gift.b_.b) r7
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r2 = "data_is_portrait"
            java.lang.Object r0 = r14.b(r2, r0)
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3.<init>(r4, r0)
            java.lang.String r4 = "@"
            r3.a = r4
            r4 = 0
            r3.o = r4
            r3.d = r5
            com.bytedance.android.live.base.model.user.User r4 = r5.getOwner()
            r3.b = r4
            r3.c = r6
            r3.g = r7
            r3.e = r8
            r3.f = r10
            r3.h = r11
            r3.i = r13
            r3.p = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.guide.a.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.base.model.user.h, com.bytedance.android.live.gift.b_.b, long, java.lang.String, long, java.lang.String, com.bytedance.ies.sdk.widgets.a):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        RelativeLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gift_guide, "layout", "ttlive_dialog_gift_guide"));
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_desc, "id", "tv_desc")), TextView.class, "com.byted.broadcast.lite");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_send_gift, "id", "tv_send_gift")), TextView.class, "com.byted.broadcast.lite");
        this.n = findViewById(ZeusTransformUtils.mapRes(R.id.container_blank, "id", "container_blank"));
        this.r = findViewById(ZeusTransformUtils.mapRes(R.id.container_guide, "id", "container_guide"));
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KET_GIFT_GUIDE_SHOW_BLANK_HINT, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.n.setContentDescription(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_close, "string", "ttlive_label_close")));
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(this.p.b("data_is_portrait", true) != null ? ((Boolean) ZeusTransformUtils.preCheckCast(this.p.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : true)) {
            if (getWindow() != null) {
                getWindow().setDimAmount(0.0f);
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.verticalMargin = an.a(20.0f) / bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                attributes.horizontalMargin = an.a(34.0f) / bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                getWindow().setAttributes(attributes);
            }
            if (ZeusTransformUtils.instanceOf(this.r.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.r.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            } else {
                layoutParams = new RelativeLayout.LayoutParams(this.r.getLayoutParams());
            }
            layoutParams.addRule(11);
            layoutParams.addRule(21);
            this.r.setLayoutParams(layoutParams);
        }
        setCanceledOnTouchOutside(true);
        l.a(this.j, this.b.getAvatarThumbByRoomAuth(this.d.mRoomAuthStatus));
        d();
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(this.e);
        if (TextUtils.isEmpty(this.f) || findGiftById == null) {
            this.f = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_send_gift_tip, "string", "ttlive_send_gift_tip"))), Integer.class, "com.byted.broadcast.lite")).intValue());
            findGiftById = GiftManager.inst().getFastGift();
        }
        try {
            final SpannableString spannableString = new SpannableString(this.f + " ");
            GiftManager.inst().getGiftIconBitmap(findGiftById.d(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.gift.guide.a.1
                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void onNewResultImpl(Bitmap bitmap) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), bitmap);
                    int a = an.a(16.0f);
                    bitmapDrawable.setBounds(0, 0, a, a);
                    com.bytedance.android.livesdk.widget.b bVar = new com.bytedance.android.livesdk.widget.b(bitmapDrawable);
                    spannableString.setSpan(bVar, r0.length() - 1, spannableString.length(), 33);
                    a.this.l.setText(spannableString);
                }

                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    com.bytedance.android.live.core.b_.a.b("GiftGuideDialog", bitmapDataSource.error);
                    a.this.l.setText(spannableString);
                }
            });
        } catch (Exception e) {
            Logger.e(e.toString());
        }
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        if (a()) {
            this.m.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_gift_buy_immediately, "string", "ttlive_send_gift_buy_immediately")));
            HashMap hashMap = new HashMap();
            hashMap.put("request_page", "live_detail");
            hashMap.put("panel_position", "room_detail");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_convenient_gift_panel_show", hashMap, new Object[]{s.class, Room.class});
        }
    }

    private boolean a() {
        User user = (User) ZeusTransformUtils.preCheckCast(this.p.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        FirstChargeTipInfo firstChargeTipInfo = (FirstChargeTipInfo) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO.getValue(), FirstChargeTipInfo.class, "com.byted.broadcast.lite");
        return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && user != null && user.isNeverRecharge() && this.h == 3 && firstChargeTipInfo != null && firstChargeTipInfo.getType() == 2 && firstChargeTipInfo.getChargeDeal() != null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.container_blank, "id", "container_blank")) {
            dismiss();
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_send_gift, "id", "tv_send_gift")) {
            b();
        }
    }

    private void b() {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
        hashMap.put("anchor_id", this.d.getOwnerUserId());
        hashMap.put("guide_style", this.h == 3 ? "charge" : "convenient_gift");
        com.bytedance.android.livesdk.log.h.a().a("gift_guide_popup_click", hashMap, new Object[]{new s().b("live_function").f("click").a("live_detail").c("gift_guide_popup"), Room.class});
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setSource("gift").setFromType(-1).build()).subscribe();
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return;
        }
        if (a()) {
            this.p.a("cmd_show_pay_dialog", new au(((FirstChargeTipInfo) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO.getValue(), FirstChargeTipInfo.class, "com.byted.broadcast.lite")).getChargeDeal(), "gift", "live_detail", 2));
            HashMap hashMap2 = new HashMap();
            hashMap2.put("request_page", "live_detail");
            hashMap2.put("panel_position", "room_detail");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_convenient_gift_panel_click", hashMap2, new Object[]{s.class, Room.class});
            dismiss();
            return;
        }
        c();
    }

    private void c() {
        if (((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            com.bytedance.android.live.core.utils.au.a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_PROTECT_UNDERAGE_STR, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"))), Integer.class, "com.byted.broadcast.lite")).intValue());
            return;
        }
        final com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(this.e);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (findGiftById != null && iWalletService != null && !iWalletService.walletCenter().b(findGiftById.e()) && !k.a()) {
            if (this.g != null) {
                long e = findGiftById.e() - ((IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
                if (LiveRechargeUtils.a.a(e)) {
                    ((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).showExchangeDialogWithCallBack((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE, findGiftById.b(), e, new IExchangeResultListener() { // from class: com.bytedance.android.livesdk.gift.guide.a.2
                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a() {
                            a.this.a(findGiftById);
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void b() {
                            a.this.g.a();
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a(Throwable th) {
                            a.this.g.a();
                        }
                    });
                    return;
                } else {
                    this.g.a();
                    return;
                }
            }
            return;
        }
        a(findGiftById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.android.livesdk.gift.model.c cVar) {
        if (this.o) {
            return;
        }
        this.o = true;
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).sendWithExtra(this.e, this.d.getId(), this.d.getOwner().getId(), 1, 125, 0, com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1, this.d.getId(), com.bytedance.android.live.core.gift.a.d().b()).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.guide.-$$Lambda$a$12iVmnUOh1hHGZeKNPmvy1Nd_nk
            public final void accept(Object obj) {
                a.this.a(uptimeMillis, cVar, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.guide.-$$Lambda$a$5EzLArtcjIJlDBUfVzWJh96ROYk
            public final void accept(Object obj) {
                a.this.a(cVar, (Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.guide.-$$Lambda$a$nkMHf6w5BL2oCXDt-ct9roXIdK8
            public final void run() {
                a.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, com.bytedance.android.livesdk.gift.model.c cVar, d dVar) throws Exception {
        com.bytedance.android.livesdk.gift.model.j jVar = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        com.bytedance.android.livesdk.gift.platform.core.h.a(this.e, this.d.getId(), dVar.logId, SystemClock.uptimeMillis() - j);
        if (cVar != null && cVar.F()) {
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.e, this.d.getId(), dVar.logId, 1, "gift_guide", SystemClock.uptimeMillis() - j);
        }
        com.bytedance.android.live.gift.b_.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(jVar);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().a(jVar.c());
        }
        a(jVar);
        GiftLogUtils.a(cVar, this.d, this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final com.bytedance.android.livesdk.gift.model.c cVar, Throwable th) throws Exception {
        this.o = false;
        com.bytedance.android.livesdk.gift.platform.core.h.a(this.e, this.d.getId(), th);
        if (cVar != null && cVar.F()) {
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.e, this.d.getId(), 1, "gift_guide", th);
        }
        if (this.g == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
            if (40001 == bVar.b()) {
                long e = cVar.e() - ((IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
                if (LiveRechargeUtils.a.a(e)) {
                    ((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).showExchangeDialogWithCallBack((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE, cVar.b(), e, new IExchangeResultListener() { // from class: com.bytedance.android.livesdk.gift.guide.a.3
                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a() {
                            a.this.a(cVar);
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void b() {
                            a.this.g.a();
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a(Throwable th2) {
                            a.this.g.a();
                        }
                    });
                    return;
                } else {
                    this.g.a();
                    return;
                }
            }
            this.g.a(bVar);
            return;
        }
        this.g.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() throws Exception {
        this.o = false;
    }

    private void a(com.bytedance.android.livesdk.gift.model.j jVar) {
        Room room;
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        if (jVar == null || (room = this.d) == null || !room.isStar() || (findGiftById = GiftManager.inst().findGiftById(jVar.g)) == null || !findGiftById.F()) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.TobGoldBoxHelper.b(1, "cny_send_gift", new JSONObject()));
    }

    @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog
    public void show() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_SHOW, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            super.show();
        }
    }

    @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
        Disposable disposable = this.q;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.q.dispose();
    }

    @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog
    public void onStart() {
        super.onStart();
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.q = Observable.timer(10L, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.guide.-$$Lambda$a$Tk8kfL1EIJ4VixZv-C00KvPFMOQ
                public final void accept(Object obj) {
                    a.this.a((Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (isShowing()) {
            dismiss();
        }
    }

    private void d() {
        if (this.k == null) {
            return;
        }
        h hVar = this.c;
        if (hVar != null && !StringUtils.isEmpty(hVar.getNickName())) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("@");
            stringBuffer.append(this.c.getNickName());
            this.k.setText(stringBuffer.toString());
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("@");
            stringBuffer2.append(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_guide_your_name_default, "string", "ttlive_live_gift_guide_your_name_default")));
            this.k.setText(stringBuffer2.toString());
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            h hVar2 = this.c;
            if (hVar2 != null && !StringUtils.isEmpty(hVar2.getNickName())) {
                this.k.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_gift_guide_audience_name, "string", "ttlive_gift_guide_audience_name"), this.c.getNickName()));
            } else {
                this.k.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_gift_guide_audience_not_login, "string", "ttlive_gift_guide_audience_not_login")));
            }
        }
    }
}
