package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GradientTextView extends AppCompatTextView {
    private int[] a;
    private boolean b;
    private boolean c;

    public GradientTextView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = true;
        this.c = false;
        this.a = new int[]{-3511839, -8891905};
    }

    public void setColorList(int[] iArr) {
        this.a = iArr;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            if (this.b) {
                TextPaint paint = getPaint();
                float width = this.c ? getWidth() : 0.0f;
                float height = this.c ? 0.0f : getHeight();
                int[] iArr = this.a;
                paint.setShader(new LinearGradient(0.0f, 0.0f, width, height, iArr[0], iArr[1], Shader.TileMode.CLAMP));
                return;
            }
            getPaint().setShader(null);
        }
    }

    public void setGradient(boolean z) {
        this.b = z;
    }

    public void a(boolean z, int i, int i2) {
        this.c = z;
        this.a = new int[]{i, i2};
    }
}
