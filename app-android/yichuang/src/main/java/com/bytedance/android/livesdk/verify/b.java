package com.bytedance.android.livesdk.verify;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.by;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VerifyUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    static /* synthetic */ void a(Activity activity, int i, String str) {
        b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, str);
    }

    public static void a(Activity activity, final int i, final com.bytedance.android.live.base.model.f.a aVar, final Bundle bundle) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null) {
            return;
        }
        SpannableString spannableString = new SpannableString(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_verify_at_now, "string", "ttlive_verify_at_now")));
        spannableString.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_sys3, "color", "ttlive_core_hs_sys3"))), 0, spannableString.length(), 33);
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_verify_hint, "string", "ttlive_verify_hint");
        if (bundle != null) {
            String string = bundle.getString("enter_from", "");
            if (TextUtils.equals(string, "guest_connection") || TextUtils.equals(string, "voice_live")) {
                mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_verify_guest_hint, "string", "ttlive_verify_guest_hint");
            }
        }
        new al.a(activity2, 2).a(false).d(ZeusTransformUtils.mapRes(R.string.ttlive_verify_label, "string", "ttlive_verify_label")).e(mapRes).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.verify.-$$Lambda$b$lwrMyHexyK_FoSazmIE2kvxVh-0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.a(dialogInterface, i2);
            }
        }).c(spannableString, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.verify.-$$Lambda$b$Ih81KxGFYdar2RsPvAw9_5oZuXk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.a(bundle, activity2, i, aVar, dialogInterface, i2);
            }
        }).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Bundle bundle, Activity activity, int i, com.bytedance.android.live.base.model.f.a aVar, DialogInterface dialogInterface, int i2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
        if (bundle != null) {
            String string = bundle.getString("enter_from", "");
            if (TextUtils.equals(string, "guest_connection") || TextUtils.equals(string, "voice_live")) {
                HashMap hashMap = new HashMap();
                hashMap.put("verify_type", "realname");
                h.a().a("livesdk_guest_connection_verify_popup_click", hashMap, Room.class, new s());
            }
        }
        b(activity2, i, aVar, bundle);
    }

    public static void b(Activity activity, int i, com.bytedance.android.live.base.model.f.a aVar, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null && aVar.d() == 5) {
            TTLiveSDKContext.getHostService().j().verifyForStartLive(activity2, i, "1");
            return;
        }
        if (aVar != null && aVar.d() == 2) {
            a(activity2, i, aVar);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (aVar != null) {
                jSONObject.put("realname_verify", 0);
            } else {
                jSONObject.put("realname_verify", 0);
            }
            jSONObject.put("is_phone_binded", false);
            TTLiveSDKContext.getHostService().j().verifyForStartLive(activity2, i, jSONObject.toString(), bundle);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static void a(Activity activity, int i, com.bytedance.android.live.base.model.f.a aVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String c = aVar != null ? aVar.c() : "";
        SpannableString spannableString = new SpannableString(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_withdraw_reset_new_identify, "string", "ttlive_withdraw_reset_new_identify")));
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ff4e33")), 0, spannableString.length(), 33);
        new al.a(activity2, 2).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_withdraw_reset_verify_dialog_title, "string", "ttlive_withdraw_reset_verify_dialog_title"), new Object[]{c})).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_withdraw_reset_verify_dialog_content, "string", "ttlive_withdraw_reset_verify_dialog_content"), new Object[]{c})).b(spannableString, new DialogInterface.OnClickListener(activity2, i) { // from class: com.bytedance.android.livesdk.verify.b.2
            final /* synthetic */ Activity a;
            final /* synthetic */ int b;

            {
                this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = i;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
                TTLiveSDKContext.getHostService().j().verifyForStartLive(this.a, this.b, Room.USER_FROM_FOLLOW);
            }
        }).c(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_withdraw_ensure_associate, "string", "ttlive_withdraw_ensure_associate")), new DialogInterface.OnClickListener(activity2, i) { // from class: com.bytedance.android.livesdk.verify.b.1
            final /* synthetic */ Activity a;
            final /* synthetic */ int b;

            {
                this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = i;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
                b.a(this.a, this.b, "use_withdraw");
            }
        }).b();
    }

    private static void b(Activity activity, int i, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ProgressDialog a = by.a(activity2);
        a.setCancelable(false);
        a.setCanceledOnTouchOutside(false);
        ((HotsoonVerifyApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(HotsoonVerifyApi.class), HotsoonVerifyApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unbindOldWithdrawAccount(str).subscribe(new Consumer<d<Void>>(a, activity2, i) { // from class: com.bytedance.android.livesdk.verify.b.3
            final /* synthetic */ ProgressDialog a;
            final /* synthetic */ Activity b;
            final /* synthetic */ int c;

            {
                this.b = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = i;
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(d<Void> dVar) throws Exception {
                if (this.a.isShowing()) {
                    this.a.dismiss();
                }
                TTLiveSDKContext.getHostService().j().verifyForStartLive(this.b, this.c, "1");
            }
        }, new Consumer<Throwable>(a, activity2) { // from class: com.bytedance.android.livesdk.verify.b.4
            final /* synthetic */ ProgressDialog a;
            final /* synthetic */ Activity b;

            {
                this.b = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(Throwable th) throws Exception {
                if (this.a.isShowing()) {
                    this.a.dismiss();
                }
                o.a(this.b, th);
            }
        });
    }
}
