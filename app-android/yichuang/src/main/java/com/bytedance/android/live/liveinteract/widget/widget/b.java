package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.SubscriptSpan;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.widget.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractCancelDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static com.bytedance.android.livesdk.widget.j a(Context context, c.f fVar, DialogInterface.OnClickListener onClickListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.widget.j a = new j.a(context2, 0).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean_dialog_title, "string", "ttlive_live_interact_clean_dialog_title"))).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_float_quit, "string", "ttlive_live_float_quit"), (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$b$i7NP81tMkHGAngBG_huAZLkKeg4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                b.a(dialogInterface, i);
            }
        }).a();
        if (fVar == c.f.b) {
            TextView a2 = a.a();
            a2.setGravity(17);
            a2.setVisibility(8);
            String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean_dialog_title_pking, "string", "ttlive_live_interact_clean_dialog_title_pking"), new Object[]{com.bytedance.android.livesdk.ao.b.bd.getValue(), com.bytedance.android.livesdk.ao.b.j.getValue()});
            String[] split = a3.split("\n");
            int length = split[split.length - 1].length();
            SpannableString spannableString = new SpannableString(a3);
            spannableString.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s28, "color", "ttlive_hs_s28"))), 0, spannableString.length() - length, 17);
            spannableString.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s27, "color", "ttlive_core_hs_s27"))), (spannableString.length() - length) - 1, spannableString.length(), 17);
            spannableString.setSpan(new SubscriptSpan(), (spannableString.length() - length) - 1, spannableString.length(), 17);
            spannableString.setSpan(new RelativeSizeSpan(1.1428572f), (spannableString.length() - length) - 1, spannableString.length(), 17);
            a.a(spannableString);
            a.b().setLineSpacing(0.0f, 1.1f);
            a.b().setGravity(17);
            a.b().setVisibility(0);
        } else {
            a.a().setGravity(8388611);
            a.setTitle(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean_dialog_title, "string", "ttlive_live_interact_clean_dialog_title"));
            a.a().setVisibility(0);
            a.b().setVisibility(8);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }
}
