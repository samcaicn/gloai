package com.bytedance.ies.xelement.viewpager;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BarItemLinearLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends LinearLayout {
    private int a;

    public a(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.a != 0) {
            a();
        }
    }

    public void setOverflow(int i) {
        this.a = i;
    }

    public int getOverflow() {
        return this.a;
    }

    private void a() {
        if (this.a != 0) {
            if (ZeusTransformUtils.instanceOf(getParent(), ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipChildren(false);
            }
            setClipChildren(false);
        }
        ViewCompat.setClipBounds(this, getBoundRectForOverflow());
        if (getChildAt(0) != null) {
            ViewCompat.setClipBounds(getChildAt(0), getBoundRectForOverflow());
        }
    }

    private Rect getBoundRectForOverflow() {
        int i;
        if (this.a == 3 || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class)) {
            return null;
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int width = getWidth();
        int height = getHeight();
        DisplayMetrics c = jVar.c();
        int i2 = 0;
        if ((getOverflow() & 1) != 0) {
            i = 0 - c.widthPixels;
            width += c.widthPixels * 2;
        } else {
            i = 0;
        }
        if ((getOverflow() & 2) != 0) {
            i2 = 0 - c.heightPixels;
            height += c.heightPixels * 2;
        }
        return new Rect(i, i2, width + i, height + i2);
    }
}
