package com.bytedance.android.livesdk.interactivity.a.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: BindMobileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    static /* synthetic */ void a(Activity activity, String str, OnBindPhoneListener onBindPhoneListener) {
        b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), str, (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite"));
    }

    public static void a(Activity activity, String str, OnBindPhoneListener onBindPhoneListener, View.OnClickListener onClickListener) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        OnBindPhoneListener onBindPhoneListener2 = (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
        builder.setCustomTitle(a(activity2, ZeusTransformUtils.mapRes(R.string.ttlive_live_bind_mobile_dialog_title, "string", "ttlive_live_bind_mobile_dialog_title"), onClickListener2)).setNegativeButton(ZeusTransformUtils.mapRes(R.string.ttlive_live_bind_mobile_dialog_cancel, "string", "ttlive_live_bind_mobile_dialog_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.a.a.b.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }).setPositiveButton(ZeusTransformUtils.mapRes(R.string.ttlive_live_bind_mobile_dialog_sure, "string", "ttlive_live_bind_mobile_dialog_sure"), new DialogInterface.OnClickListener(activity2, str, onBindPhoneListener2) { // from class: com.bytedance.android.livesdk.interactivity.a.a.b.1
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
                b.a(this.a, this.b, this.c);
            }
        }).setCancelable(false);
        AlertDialog create = builder.create();
        create.show();
        create.getButton(-1).setTextColor(ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_light_blue, "color", "ttlive_light_blue")));
        create.getButton(-2).setTextColor(ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s44, "color", "ttlive_hs_s44")));
    }

    private static TextView a(Context context, int i, View.OnClickListener onClickListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        SpannableString spannableString = new SpannableString(context2.getString(i));
        spannableString.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_light_blue, "color", "ttlive_light_blue"))), 1, 16, 33);
        TextView textView = new TextView(context2);
        textView.setTextSize(18.0f);
        textView.setText(spannableString);
        textView.setPadding(an.a(30.0f), an.a(20.0f), an.a(30.0f), an.a(10.0f));
        textView.setTextColor(-16777216);
        textView.setOnClickListener(onClickListener2);
        return textView;
    }

    private static void b(Activity activity, String str, OnBindPhoneListener onBindPhoneListener) {
        ((IHostApp) ZeusTransformUtils.preCheckCast(e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).startBindMobileFullFragment((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "live_detail", "live_detail", (OnBindPhoneListener) ZeusTransformUtils.wrapperContextForParams(onBindPhoneListener, OnBindPhoneListener.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        hashMap.put("bind_page_source", str);
        h.a().a("livesdk_phone_bind_page_show", hashMap, new Object[]{new s(), Room.class});
    }
}
