package com.bytedance.android.livesdk.fansclub;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FansClubEntryAnchorView extends LinearLayout implements d {
    public FansClubEntryAnchorView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public float getAnchorX() {
        return getX() + ((getWidth() * 3.0f) / 4.0f);
    }

    public float getAnchorY() {
        return getY() + (getHeight() / 2.0f);
    }
}
