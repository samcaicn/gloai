package com.lynx.tasm.ui.image;

import android.content.Context;
import android.view.View;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.utils.ColorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UIFilterImage extends UIImage<FrescoFilterImageView> {
    @Override // com.lynx.tasm.ui.image.UIImage
    public /* synthetic */ FrescoFilterImageView a(Context context) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.lynx.tasm.ui.image.UIImage
    public /* synthetic */ View createView(Context context) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public UIFilterImage(com.lynx.tasm.behavior.j jVar) {
        super((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite"));
    }

    public FrescoFilterImageView b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = com.facebook.drawee.backends.pipeline.c.a();
        FrescoFilterImageView frescoFilterImageView = new FrescoFilterImageView(context2, this.b, null, null);
        frescoFilterImageView.setImageLoaderCallback(new e() { // from class: com.lynx.tasm.ui.image.UIFilterImage.1
            @Override // com.lynx.tasm.ui.image.e
            public void a(int i, int i2) {
                if (UIFilterImage.this.mEvents == null || !UIFilterImage.this.mEvents.containsKey("load")) {
                    return;
                }
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(UIFilterImage.this.getSign(), "load");
                cVar.a("height", Integer.valueOf(i2));
                cVar.a("width", Integer.valueOf(i));
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIFilterImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(cVar);
            }

            @Override // com.lynx.tasm.ui.image.e
            public void a(String str) {
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(UIFilterImage.this.getSign(), "error");
                cVar.a("errMsg", str);
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIFilterImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(cVar);
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIFilterImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(new com.lynx.tasm.b.f(UIFilterImage.this.getSign(), 0));
            }
        });
        return frescoFilterImageView;
    }

    @Override // com.lynx.tasm.ui.image.UIImage
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).markShadowDirty();
    }

    @LynxProp(name = "drop-shadow")
    public void setDropShadow(String str) {
        boolean z = false;
        if (str == null) {
            ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowOffsetX(0);
            ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowOffsetY(0);
            ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowColor(0);
            ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowRadius(0);
            return;
        }
        String[] split = str.split(" +");
        boolean z2 = true;
        try {
            if (split.length == 4) {
                UIBody p = this.mContext.p();
                ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowOffsetX(Math.round(com.lynx.tasm.utils.l.a(split[0], p.getFontSize(), this.mFontSize, p.getWidth(), p.getHeight(), 0.0f, this.mContext.c())));
                ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowOffsetY(Math.round(com.lynx.tasm.utils.l.a(split[1], p.getFontSize(), this.mFontSize, p.getWidth(), p.getHeight(), 0.0f, this.mContext.c())));
                ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowRadius(Math.round(com.lynx.tasm.utils.l.a(split[2], p.getFontSize(), this.mFontSize, p.getWidth(), p.getHeight(), 0.0f, this.mContext.c())));
                ((FrescoFilterImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoFilterImageView.class, "com.byted.broadcast.lite")).setShadowColor(ColorUtils.a(split[3]));
            } else {
                z = true;
            }
            z2 = z;
        } catch (Exception unused) {
        }
        if (z2) {
            LLog.d("UIShadowImage", "Parse error for drop-shadow!");
        }
    }
}
