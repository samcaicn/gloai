package com.bytedance.android.livesdk.widget.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.widget.recyclerview.j;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnimateLayoutChangeDetector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a {
    private static final ViewGroup.MarginLayoutParams a;
    private j b;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        a = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(j jVar) {
        this.b = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return (!b() || this.b.v() <= 1) && c();
    }

    private boolean b() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int top;
        int i;
        int bottom;
        int i2;
        int v = this.b.v();
        if (v == 0) {
            return true;
        }
        boolean z = this.b.h() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, v, 2);
        for (int i3 = 0; i3 < v; i3++) {
            View i4 = this.b.i(i3);
            if (i4 == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = i4.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                marginLayoutParams = a;
            }
            int[] iArr2 = iArr[i3];
            if (z) {
                top = i4.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top = i4.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = i4.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = i4.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new Comparator<int[]>() { // from class: com.bytedance.android.livesdk.widget.viewpager2.widget.a.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(int[] iArr4, int[] iArr5) {
                return iArr4[0] - iArr5[0];
            }
        });
        for (int i5 = 1; i5 < v; i5++) {
            if (iArr[i5 - 1][1] != iArr[i5][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[v - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    private boolean c() {
        int v = this.b.v();
        for (int i = 0; i < v; i++) {
            if (a(this.b.i(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(View view) {
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (a(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
