package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FixedForAppBarLayoutManager extends LinearLayoutManager {
    public FixedForAppBarLayoutManager(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastCompletelyVisibleItemPosition() {
        View a2 = a(getChildCount() - 1, -1, true);
        if (a2 == null) {
            return -1;
        }
        return getPosition(a2);
    }

    private View a(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (a(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    private boolean a(View view, boolean z) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        boolean z2 = rect.bottom - rect.top == view.getHeight();
        View view2 = (View) ZeusTransformUtils.preCheckCast(view.getParent(), View.class, "com.byted.broadcast.lite");
        Rect rect2 = new Rect();
        view2.getGlobalVisibleRect(rect2);
        if (getOrientation() != 0) {
            return z ? z2 : iArr[1] <= rect2.bottom && iArr[1] + view.getHeight() >= rect2.top;
        }
        int i = iArr[0];
        int width = iArr[0] + view.getWidth();
        if (z) {
            if (i >= rect2.left && width <= rect2.right) {
                return true;
            }
        } else if (i <= rect2.right && width >= rect2.left) {
            return true;
        }
        return false;
    }
}
