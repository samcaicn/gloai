package com.bytedance.android.livesdk.schema;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.schema.model.WithdrawSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: WithdrawSchemaHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p implements com.bytedance.android.livesdk.schema.interfaces.d<WithdrawSchemaModel> {
    private Dialog a;

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, WithdrawSchemaModel withdrawSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (WithdrawSchemaModel) ZeusTransformUtils.preCheckCast(withdrawSchemaModel, WithdrawSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return TextUtils.equals("webcast_withdraw", uri.getHost());
    }

    public boolean a(Context context, Uri uri, WithdrawSchemaModel withdrawSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter(AppConstants.KEY_OPEN_URL);
        final String queryParameter2 = uri.getQueryParameter("tag");
        if (!TextUtils.isEmpty(queryParameter2)) {
            HashMap hashMap = new HashMap();
            hashMap.put(ILiveRoomPlayFragment.REQUEST_PAGE, "wallet");
            hashMap.put("entrance_position", "wallet_live_gift");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_withdraw_entrance_click", hashMap, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("bindPhone");
        arrayList.add("verify");
        arrayList.add("faceRecognize");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || !ZeusTransformUtils.instanceOf(context2, LifecycleOwner.class)) {
            return false;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(activity);
        ((ac) ZeusTransformUtils.preCheckCast(((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).verifyWithDrawCertification(activity, queryParameter2, arrayList).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(context2, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))), ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer<Map<String, Boolean>>(this, queryParameter2, queryParameter, context2) { // from class: com.bytedance.android.livesdk.schema.p.1
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ Context c;
            final /* synthetic */ p d;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.c = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(Map<String, Boolean> map) throws Exception {
                Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d.a();
                if (map2 == null) {
                    com.bytedance.android.live.core.b.a.e("WithdrawSchemaHandler", "withdraw preVerify " + this.a);
                    return;
                }
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(entry.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                        com.bytedance.android.live.core.b.a.e("WithdrawSchemaHandler", "withdraw preVerify " + this.a + ", " + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + " -> " + entry.getValue());
                        return;
                    }
                }
                if (TextUtils.isEmpty(this.b) || this.c == null) {
                    return;
                }
                ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).actionHandler().handle(this.c, this.b);
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.schema.p.2
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(Throwable th) throws Exception {
                p.this.a();
                com.bytedance.android.live.core.b.a.b("WithdrawSchemaHandler", "withdraw preVerify " + queryParameter2, th);
            }
        });
        return true;
    }

    private void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null || activity2.isFinishing()) {
            return;
        }
        if (this.a == null) {
            this.a = new com.bytedance.android.livesdk.widget.m(activity2);
        }
        this.a.setCancelable(false);
        this.a.setCanceledOnTouchOutside(false);
        try {
            this.a.show();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Dialog dialog = this.a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.a.dismiss();
        this.a = null;
    }
}
