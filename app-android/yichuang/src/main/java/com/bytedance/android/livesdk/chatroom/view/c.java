package com.bytedance.android.livesdk.chatroom.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScaleLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends FrameLayout {
    public c(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutWidth() {
        View childAt;
        if (getChildCount() == 1 && (childAt = getChildAt(0)) != null && childAt.getVisibility() == 0 && childAt.getWidth() > 0) {
            getLayoutParams().width = childAt.getWidth();
            return childAt.getWidth();
        }
        getLayoutParams().width = -2;
        return 0;
    }
}
