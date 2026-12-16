package com.lynx.tasm.behavior.shadow.text;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;

/* compiled from: StaticLayoutCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    public static StaticLayout a(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, Layout.Alignment alignment, float f, float f2, boolean z, TextUtils.TruncateAt truncateAt, int i4, TextDirectionHeuristic textDirectionHeuristic) {
        int i5 = i4;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextDirectionHeuristic textDirectionHeuristic2 = (TextDirectionHeuristic) ZeusTransformUtils.wrapperContextForParams(textDirectionHeuristic, TextDirectionHeuristic.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i5 != -1 || textDirectionHeuristic2 != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            try {
                Constructor constructor = StaticLayout.class.getConstructor(CharSequence.class, Integer.TYPE, Integer.TYPE, TextPaint.class, Integer.TYPE, Layout.Alignment.class, TextDirectionHeuristic.class, Float.TYPE, Float.TYPE, Boolean.TYPE, TextUtils.TruncateAt.class, Integer.TYPE, Integer.TYPE);
                Object[] objArr = new Object[13];
                objArr[0] = charSequence2;
                objArr[1] = Integer.valueOf(i);
                objArr[2] = Integer.valueOf(i2);
                objArr[3] = textPaint;
                objArr[4] = Integer.valueOf(i3);
                objArr[5] = alignment;
                objArr[6] = textDirectionHeuristic2;
                objArr[7] = Float.valueOf(f);
                objArr[8] = Float.valueOf(f2);
                objArr[9] = Boolean.valueOf(z);
                objArr[10] = truncateAt;
                objArr[11] = Integer.valueOf(i3);
                if (i5 == -1) {
                    i5 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
                }
                objArr[12] = Integer.valueOf(i5);
                return (StaticLayout) ZeusTransformUtils.preCheckCast(constructor.newInstance(objArr), StaticLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable th) {
                Log.e("Lynx", "create StaticLayout failed!", th);
                return new StaticLayout(charSequence2, i, i2, textPaint, i3, alignment, f, f2, z);
            }
        }
        return new StaticLayout(charSequence2, i, i2, textPaint, i3, alignment, f, f2, z);
    }
}
