package com.bytedance.android.live.liveinteract.plantform.utils;

import android.app.Activity;
import android.content.DialogInterface;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.f;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: InteractBindMobileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    static /* synthetic */ void b(Activity activity, String str, OnBindPhoneListener onBindPhoneListener) {
        c((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), str, (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite"));
    }

    public static void a(Activity activity, String str, OnBindPhoneListener onBindPhoneListener) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        OnBindPhoneListener onBindPhoneListener2 = (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("verify_type", "phone");
        h.a().a("livesdk_guest_connection_verify_popup_show", hashMap, new Object[]{Room.class, s.class});
        new f.a(activity2);
        new j.a(activity2).a(true).b(ZeusTransformUtils.mapRes(R.string.ttlive_interact_bind_mobile_dialog_title, "string", "ttlive_interact_bind_mobile_dialog_title")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_bind_mobile_dialog_cancel, "string", "ttlive_live_bind_mobile_dialog_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$e$qlT5ACHp7VLCp_GLaLM6dZ-zOz0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                e.a(dialogInterface, i);
            }
        }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_bind_mobile_dialog_sure, "string", "ttlive_live_bind_mobile_dialog_sure"), new DialogInterface.OnClickListener(activity2, str, onBindPhoneListener2) { // from class: com.bytedance.android.live.liveinteract.plantform.g.e.1
            final /* synthetic */ Activity a;
            final /* synthetic */ String b;
            final /* synthetic */ OnBindPhoneListener c;

            {
                Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                OnBindPhoneListener onBindPhoneListener3 = (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener2, OnBindPhoneListener.class, "com.byted.broadcast.lite");
                this.a = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
                this.b = str;
                this.c = onBindPhoneListener3;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                HashMap hashMap2 = new HashMap();
                hashMap2.put("verify_type", "phone");
                h.a().a("livesdk_guest_connection_verify_popup_click", hashMap2, new Object[]{Room.class, new s()});
                e.b(this.a, this.b, this.c);
            }
        }).a().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    private static void c(Activity activity, String str, OnBindPhoneListener onBindPhoneListener) {
        ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).startBindMobileFullFragment((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "live_detail", "live_detail", (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        hashMap.put("bind_page_source", str);
        h.a().a("livesdk_phone_bind_page_show", hashMap, new Object[]{new s(), Room.class});
    }
}
