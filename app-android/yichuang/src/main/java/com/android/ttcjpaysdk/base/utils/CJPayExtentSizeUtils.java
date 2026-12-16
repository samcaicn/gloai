package com.android.ttcjpaysdk.base.utils;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayExtentSizeUtils {
    public static void expendTouchArea(final View view, final int[] iArr) {
        if (view != null) {
            try {
                if (iArr.length == 4) {
                    final View view2 = (View) ZeusTransformUtils.preCheckCast(view.getParent(), View.class, "com.byted.broadcast.lite");
                    view2.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.utils.CJPayExtentSizeUtils.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Rect rect = new Rect();
                            view.getHitRect(rect);
                            rect.left -= iArr[0];
                            rect.top -= iArr[1];
                            rect.right += iArr[2];
                            rect.bottom += iArr[3];
                            view2.setTouchDelegate(new TouchDelegate(rect, view));
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
