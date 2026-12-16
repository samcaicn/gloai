package com.facebook.drawee.e;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.g;
import com.facebook.drawee.d.t;
import com.facebook.drawee.d.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: RootDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends g implements t {

    @Nullable
    Drawable a;

    @Nullable
    private u c;

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    public d(Drawable drawable) {
        super(drawable);
        this.a = null;
    }

    @Override // com.facebook.drawee.d.t
    public void a(@Nullable u uVar) {
        this.c = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        u uVar = this.c;
        if (uVar != null) {
            uVar.a(z);
        }
        return super.setVisible(z, z2);
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            u uVar = this.c;
            if (uVar != null) {
                uVar.a();
            }
            super.draw(canvas);
            Drawable drawable = this.a;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.a.draw(canvas);
            }
        }
    }

    public void d(@Nullable Drawable drawable) {
        this.a = drawable;
        invalidateSelf();
    }
}
