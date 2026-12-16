package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefaultGiftViewHolderV1.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a> {
    private final View k;

    public c(View view, r rVar) {
        super(view, rVar);
        this.k = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_num, "id", "tv_gift_num"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.a, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.b, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        super.a(bVar);
        f fVar = ZeusTransformUtils.instanceOf(bVar, f.class) ? (f) ZeusTransformUtils.preCheckCast(bVar, f.class, "com.byted.broadcast.lite") : null;
        if (fVar == null) {
            return;
        }
        this.k.setVisibility(8);
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_SELECT_AND_DOODLE_SETTING.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (fVar.u()) {
            return;
        }
        if ((intValue == 1 || intValue == 3) && fVar.A() && this.b.k()) {
            a(fVar.w());
            if (!fVar.w() || fVar.y() == null) {
                return;
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(fVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
        }
    }
}
