package com.bytedance.android.livesdk.ap.core;

import android.graphics.Color;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: RenderStyle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l {
    public static int a(int i, @Nullable TextFormat textFormat, @Nullable TextFormat textFormat2, a aVar) {
        if (aVar == null) {
            aVar = new a();
        }
        boolean z = textFormat != null && textFormat.isUseRemoteColor();
        boolean z2 = i == PieceType.STRING.getPieceType() && textFormat != null && textFormat.isUseHeighLight();
        int a = textFormat == null ? 0 : a(textFormat.getColor(), 0);
        int e = aVar.e();
        int a2 = a(aVar, i);
        int a3 = textFormat2 != null ? a(textFormat2.getColor(), 0) : 0;
        if (z && a != 0) {
            return a;
        }
        if (z2 && e != 0) {
            return e;
        }
        if (a3 != 0 && textFormat2 != null && textFormat2.isUseRemoteColor()) {
            return a3;
        }
        if (a2 != 0) {
            return a2;
        }
        if (a3 != 0) {
            return a3;
        }
        return -1;
    }

    public static int a(a aVar, int i) {
        if (i == PieceType.STRING.getPieceType()) {
            return aVar.d();
        }
        if (i == PieceType.USER.getPieceType()) {
            return aVar.a();
        }
        if (i == PieceType.GIFT.getPieceType()) {
            return aVar.b();
        }
        if (i == PieceType.PATTERN_REF.getPieceType()) {
            return aVar.c();
        }
        return aVar.d();
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Color.parseColor(str);
        } catch (Exception e) {
            Logger.e("I18N_MESSAGE", e.getMessage());
            return i;
        }
    }

    public static a a() {
        a aVar = new a();
        aVar.b(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_special_color, "color", "ttlive_text_message_special_color")));
        aVar.a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_medium_color, "color", "ttlive_text_message_medium_color")));
        aVar.c(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_low_color, "color", "ttlive_text_message_low_color")));
        aVar.d(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_medium_color, "color", "ttlive_text_message_medium_color")));
        aVar.a(0L);
        aVar.a(false);
        return aVar;
    }
}
