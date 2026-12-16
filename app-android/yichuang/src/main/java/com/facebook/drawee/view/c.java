package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.g;
import com.facebook.drawee.g.b;
import com.facebook.drawee.view.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: DraweeView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c<DH extends com.facebook.drawee.g.b> extends ImageView {
    private static boolean sGlobalLegacyVisibilityHandlingEnabled = false;
    private float mAspectRatio;
    private b<DH> mDraweeHolder;
    private boolean mInitialised;
    private e mLazySizeAttach;
    private boolean mLegacyVisibilityHandlingEnabled;
    private final a.C0122a mMeasureSpec;
    private com.facebook.imagepipeline.a mSizeDeterminer;

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        sGlobalLegacyVisibilityHandlingEnabled = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            com.facebook.drawee.view.a$a r0 = new com.facebook.drawee.view.a$a
            r0.<init>()
            r2.mMeasureSpec = r0
            r0 = 0
            r2.mAspectRatio = r0
            r0 = 0
            r2.mInitialised = r0
            r2.mLegacyVisibilityHandlingEnabled = r0
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.c.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            com.facebook.drawee.view.a$a r4 = new com.facebook.drawee.view.a$a
            r4.<init>()
            r2.mMeasureSpec = r4
            r4 = 0
            r2.mAspectRatio = r4
            r4 = 0
            r2.mInitialised = r4
            r2.mLegacyVisibilityHandlingEnabled = r4
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.c.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            com.facebook.drawee.view.a$a r4 = new com.facebook.drawee.view.a$a
            r4.<init>()
            r2.mMeasureSpec = r4
            r4 = 0
            r2.mAspectRatio = r4
            r4 = 0
            r2.mInitialised = r4
            r2.mLegacyVisibilityHandlingEnabled = r4
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.c.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5, r6)
            com.facebook.drawee.view.a$a r4 = new com.facebook.drawee.view.a$a
            r4.<init>()
            r2.mMeasureSpec = r4
            r4 = 0
            r2.mAspectRatio = r4
            r4 = 0
            r2.mInitialised = r4
            r2.mLegacyVisibilityHandlingEnabled = r4
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.c.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    private void init(Context context) {
        boolean b;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("DraweeView#init");
            }
            if (this.mInitialised) {
                if (b) {
                    return;
                } else {
                    return;
                }
            }
            boolean z = true;
            this.mInitialised = true;
            this.mDraweeHolder = b.a(null, context2);
            this.mSizeDeterminer = new com.facebook.imagepipeline.a(this);
            if (Build.VERSION.SDK_INT >= 21) {
                ColorStateList imageTintList = getImageTintList();
                if (imageTintList == null) {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                        return;
                    }
                    return;
                }
                setColorFilter(imageTintList.getDefaultColor());
            }
            if (!sGlobalLegacyVisibilityHandlingEnabled || context2.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.mLegacyVisibilityHandlingEnabled = z;
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHierarchy(DH dh) {
        this.mDraweeHolder.a((b<DH>) ZeusTransformUtils.wrapperContextForParams(dh, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        super.setImageDrawable(this.mDraweeHolder.h());
    }

    public DH getHierarchy() {
        return this.mDraweeHolder.f();
    }

    public boolean hasHierarchy() {
        return this.mDraweeHolder.g();
    }

    @Nullable
    public Drawable getTopLevelDrawable() {
        return this.mDraweeHolder.h();
    }

    public void setController(@Nullable com.facebook.drawee.g.a aVar) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        controllerAttachSizeDeterminer(aVar2);
        this.mDraweeHolder.a(aVar2);
        super.setImageDrawable(this.mDraweeHolder.h());
    }

    @Nullable
    public com.facebook.drawee.g.a getController() {
        return this.mDraweeHolder.e();
    }

    public boolean hasController() {
        return this.mDraweeHolder.e() != null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        maybeOverrideVisibilityHandling();
        onAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        maybeOverrideVisibilityHandling();
        this.mSizeDeterminer.c();
        onDetach();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        maybeOverrideVisibilityHandling();
        onDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        maybeOverrideVisibilityHandling();
        onAttach();
    }

    public void onAttach() {
        doAttach();
    }

    public void onDetach() {
        doDetach();
    }

    public void doAttach() {
        this.mDraweeHolder.b();
    }

    public void doDetach() {
        this.mDraweeHolder.d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mDraweeHolder.a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mDraweeHolder.a((com.facebook.drawee.g.a) null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mDraweeHolder.a((com.facebook.drawee.g.a) null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mDraweeHolder.a((com.facebook.drawee.g.a) null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mDraweeHolder.a((com.facebook.drawee.g.a) null);
        super.setImageURI(uri);
    }

    public void setAspectRatio(float f) {
        if (f == this.mAspectRatio) {
            return;
        }
        this.mAspectRatio = f;
        requestLayout();
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.mLegacyVisibilityHandlingEnabled = z;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        this.mMeasureSpec.a = i;
        this.mMeasureSpec.b = i2;
        a.a(this.mMeasureSpec, this.mAspectRatio, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        super.onMeasure(this.mMeasureSpec.a, this.mMeasureSpec.b);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        maybeOverrideVisibilityHandling();
    }

    private void maybeOverrideVisibilityHandling() {
        Drawable drawable;
        if (!this.mLegacyVisibilityHandlingEnabled || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    @Override // android.view.View
    public String toString() {
        g.a a = g.a(this);
        b<DH> bVar = this.mDraweeHolder;
        return a.a("holder", bVar != null ? bVar.toString() : "<no holder set>").toString();
    }

    public void setLazySizeAttach(e eVar) {
        if (this.mLazySizeAttach != null) {
            cancelLazySizeAttach();
        }
        this.mLazySizeAttach = eVar;
        this.mSizeDeterminer.a(eVar);
    }

    public boolean hasLazySizeAttached() {
        return this.mLazySizeAttach != null;
    }

    public void cancelLazySizeAttach() {
        e eVar = this.mLazySizeAttach;
        if (eVar != null) {
            this.mSizeDeterminer.b(eVar);
            this.mLazySizeAttach = null;
        }
    }

    public void controllerAttachSizeDeterminer(com.facebook.drawee.g.a aVar) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(aVar2, com.facebook.drawee.b.a.class)) {
            com.facebook.imagepipeline.k.b s = ((com.facebook.drawee.b.a) ZeusTransformUtils.preCheckCast(aVar2, com.facebook.drawee.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).s();
            if (s != null) {
                s.a(this.mSizeDeterminer);
            } else {
                ((com.facebook.drawee.b.a) ZeusTransformUtils.preCheckCast(aVar2, com.facebook.drawee.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.mSizeDeterminer);
            }
        }
    }
}
