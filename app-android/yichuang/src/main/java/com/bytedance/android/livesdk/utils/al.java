package com.bytedance.android.livesdk.utils;

import android.text.Editable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: LiveInputDialogUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class al {

    /* compiled from: LiveInputDialogUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;

        public String toString() {
            return "InputCheckResult{validEndIndex=" + this.a + ", totalCount=" + this.b + ", emojiCount=" + this.c + ", liveEmojiCount=" + this.d + ", length=" + this.e + '}';
        }
    }

    @Nullable
    public static a a(Editable editable, int i) {
        return a((Editable) ZeusTransformUtils.wrapperContextForParams(editable, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, true);
    }

    @Nullable
    public static a a(Editable editable, int i, boolean z) {
        com.bytedance.android.live.core.widget.c.a aVar;
        int i2;
        Editable editable2 = (Editable) ZeusTransformUtils.wrapperContextForParams(editable, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (editable2 == null) {
            return null;
        }
        String obj = editable2.toString();
        int i3 = 0;
        com.bytedance.android.live.core.widget.c.a[] aVarArr = z ? (com.bytedance.android.live.core.widget.c.a[]) editable2.getSpans(0, obj.length(), com.bytedance.android.live.core.widget.c.a.class) : null;
        if (aVarArr == null || aVarArr.length <= 0) {
            aVar = null;
            i2 = 0;
        } else {
            aVar = aVarArr[0];
            i2 = editable2.getSpanStart(aVar);
        }
        char[] charArray = obj.toCharArray();
        com.bytedance.android.live.core.widget.c.a aVar2 = aVar;
        int i4 = i2;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i3 < obj.length()) {
            if (t.a(charArray[i3])) {
                int i10 = i3 + 1;
                if (i10 >= obj.length() || !t.a(charArray[i10])) {
                    i3 = i10;
                } else {
                    i7++;
                    i5++;
                    i3 += 2;
                }
            } else if (aVar2 == null || i3 != i4) {
                i7++;
                i3++;
            } else {
                i7++;
                i6++;
                i3 = aVar2.a() != null ? i3 + aVar2.a().length() : i3 + 4;
                i9++;
                if (i9 < aVarArr.length) {
                    aVar2 = aVarArr[i9];
                    i4 = editable2.getSpanStart(aVar2);
                } else {
                    aVar2 = null;
                }
            }
            if (i7 <= i) {
                i8 = i3;
            }
        }
        a aVar3 = new a();
        aVar3.c = i5;
        aVar3.d = i6;
        aVar3.e = obj.length();
        aVar3.b = i7;
        aVar3.a = i8;
        return aVar3;
    }
}
