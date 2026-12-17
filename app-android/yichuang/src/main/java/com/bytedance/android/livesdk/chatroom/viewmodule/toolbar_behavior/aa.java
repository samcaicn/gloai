package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.animation.Animation;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.event.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.commerce.ICommerceEntranceData;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ToolbarRechargeGuideConfig;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ToolbarRechargeGuideBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aa implements Observer<d>, n.b {
    private static final int e = an.a(2.0f);
    private static final int f = an.a(44.0f);
    private boolean a;
    private a b;
    private View c;
    private WeakReference<Context> d;
    private Disposable g;
    private Animation h;
    private c i;
    private Disposable j;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.c = view;
        this.d = new WeakReference<>((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.b = aVar;
        this.a = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.b.a("data_first_charge_in_room", this);
        this.b.a("data_user_in_room", this);
        this.b.a("data_login_event", this);
        this.b.a("data_has_fast_gift", this);
        this.b.a("cmd_douyin_commerce_ready", this);
        this.b.a("cmd_commerce_ad_show", this);
        this.b.a("data_live_mini_app_show", this, true);
        ToolbarRechargeGuideConfig toolbarRechargeGuideConfig = (ToolbarRechargeGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TOOLBAR_RECHARGE_GUIDE.getValue(), ToolbarRechargeGuideConfig.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(this.c, HSImageView.class) && ToolbarRechargeGuideConfig.enableRechargeGuide(toolbarRechargeGuideConfig)) {
            com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse(toolbarRechargeGuideConfig.getIconUrl())).c(true), e.class, "com.byted.broadcast.lite")).j();
            this.c.setBackgroundColor(0);
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(((HSImageView) ZeusTransformUtils.preCheckCast(this.c, HSImageView.class, "com.byted.broadcast.lite")).getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_recharge_guide, "drawable", "ttlive_ic_toolbar_recharge_guide"));
            ((HSImageView) ZeusTransformUtils.preCheckCast(this.c, HSImageView.class, "com.byted.broadcast.lite")).setController(j);
        }
        al.a().b(ToolbarButton.RECHARGE_GUIDE.extended());
        Disposable disposable = this.j;
        if (disposable != null && !disposable.isDisposed()) {
            this.j.dispose();
        }
        this.j = com.bytedance.android.livesdk.ak.a.a().a(i.class).subscribe(new Consumer<i>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.aa.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((i) ZeusTransformUtils.preCheckCast(obj, i.class, "com.byted.broadcast.lite"));
            }

            public void a(i iVar) throws Exception {
                aa.this.a(false);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Animation animation = this.h;
        if (animation != null) {
            animation.cancel();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("discount_type", String.valueOf(1));
        h.a().a("discount_recharge_click", hashMap, new Object[]{Room.class, new s().a("live_detail").c("function").b("live_function"), new v()});
        if (!TTLiveSDKContext.getHostService().g().d()) {
            WeakReference<Context> weakReference = this.d;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_comment, "string", "ttlive_login_dialog_2_1_live_comment"))).setSource("recharge").setFromType(-1).build()).subscribe(new g());
            return;
        }
        if (TTLiveSDKContext.getHostService().g().a(com.bytedance.android.livesdk.user.h.f)) {
            return;
        }
        c cVar = this.i;
        if (cVar != null && cVar.i()) {
            this.i.j();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("times", 3);
            b.bS.setValue(jSONObject.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.b.a("cmd_show_recharge_dialog", new av(1, "live_detail", "", "one_charge"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            this.g.dispose();
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.j.dispose();
        }
        this.b.a(this);
        this.d.clear();
        Animation animation = this.h;
        if (animation != null) {
            animation.cancel();
        }
        this.k = false;
        this.l = false;
    }

    public void a(d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -1741164106:
                if (a.equals("data_user_in_room")) {
                    c = 0;
                    break;
                }
                break;
            case -1688481778:
                if (a.equals("data_first_charge_in_room")) {
                    c = 1;
                    break;
                }
                break;
            case -993343495:
                if (a.equals("data_has_fast_gift")) {
                    c = 2;
                    break;
                }
                break;
            case 506917167:
                if (a.equals("data_login_event")) {
                    c = 3;
                    break;
                }
                break;
            case 776277477:
                if (a.equals("data_live_mini_app_show")) {
                    c = 4;
                    break;
                }
                break;
            case 1579247770:
                if (a.equals("cmd_commerce_ad_show")) {
                    c = 5;
                    break;
                }
                break;
            case 2053327813:
                if (a.equals("cmd_douyin_commerce_ready")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a(a((User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite"), (FirstChargeCheck) null));
                return;
            case 1:
                a(a((User) null, (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.b.e("data_first_charge_in_room"), FirstChargeCheck.class, "com.byted.broadcast.lite")));
                return;
            case 2:
                a(a((User) ZeusTransformUtils.preCheckCast(this.b.e("data_user_in_room"), User.class, "com.byted.broadcast.lite"), (FirstChargeCheck) null));
                return;
            case 3:
                if (((ab) ZeusTransformUtils.preCheckCast(dVar.b(), ab.class, "com.byted.broadcast.lite")).a) {
                    a(a((User) ZeusTransformUtils.preCheckCast(this.b.e("data_user_in_room"), User.class, "com.byted.broadcast.lite"), (FirstChargeCheck) null));
                    return;
                }
                return;
            case 4:
                this.m = ((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("data_live_mini_app_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                return;
            case 5:
                this.l = ((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                return;
            case 6:
                ICommerceEntranceData iCommerceEntranceData = (ICommerceEntranceData) ZeusTransformUtils.preCheckCast(this.b.b("cmd_douyin_commerce_ready", (Object) null), ICommerceEntranceData.class, "com.byted.broadcast.lite");
                if (iCommerceEntranceData != null && iCommerceEntranceData.isShowEntrance() && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                    al.a().b(ToolbarButton.FAST_GIFT.extended());
                }
                if (iCommerceEntranceData == null || !iCommerceEntranceData.isShowEntrance()) {
                    return;
                }
                this.k = true;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (!z) {
            if (this.c != null) {
                al.a().b(ToolbarButton.RECHARGE_GUIDE.extended());
            }
            al.a().a(ToolbarButton.FAST_GIFT.extended());
            return;
        }
        View view = this.c;
        if (view != null && view.getVisibility() != 0) {
            al.a().a(ToolbarButton.RECHARGE_GUIDE.extended());
            if (al.a().a(ToolbarButton.RECHARGE_GUIDE)) {
                a();
            }
        }
        if (!this.k && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            al.a().b(ToolbarButton.FAST_GIFT.extended());
        }
        ICommerceEntranceData iCommerceEntranceData = (ICommerceEntranceData) ZeusTransformUtils.preCheckCast(this.b.b("cmd_douyin_commerce_ready", (Object) null), ICommerceEntranceData.class, "com.byted.broadcast.lite");
        if (iCommerceEntranceData != null && iCommerceEntranceData.isShowEntrance() && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            al.a().b(ToolbarButton.FAST_GIFT.extended());
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            al.a().b(ToolbarButton.FAST_GIFT.extended());
        }
    }

    private void a() {
        HashMap hashMap = new HashMap();
        hashMap.put("discount_type", String.valueOf(1));
        h.a().a("discount_recharge_show", hashMap, new Object[]{Room.class, new s().a("live_detail").c("function").b("live_function"), new v()});
        HashMap hashMap2 = new HashMap();
        hashMap2.put("request_page", "live_detail");
        hashMap2.put("charge_reason", "one_charge");
        hashMap2.put("charge_style", "first_charge_window");
        h.a().a("livesdk_rechargeicon_show", hashMap2, new Object[]{Room.class, new s()});
    }

    private boolean a(User user, FirstChargeCheck firstChargeCheck) {
        return firstChargeCheck != null && firstChargeCheck.isFirstCharge();
    }
}
