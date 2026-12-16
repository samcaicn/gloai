package system.ext.registry;

import android.animation.AnimationSocExtImpl;
import android.animation.IAnimationSocExt;
import android.app.ActivityThreadSocExtImpl;
import android.app.IActivityThreadSocExt;
import android.content.res.AssetManagerSocExtImpl;
import android.content.res.IAssetManagerSocExt;
import android.inputmethodservice.IInputMethodServiceSocExt;
import android.inputmethodservice.InputMethodServiceSocExtImpl;
import android.util.apk.ApkSignatureVerifierSocExtImpl;
import android.util.apk.IApkSignatureVerifierSocExt;
import android.view.ChoreographerSocExtImpl;
import android.view.IChoreographerSocExt;
import android.view.ISurfaceSocExt;
import android.view.ISurfaceViewSocExt;
import android.view.ITextureViewSocExt;
import android.view.IViewRootImplSocExt;
import android.view.IViewSocExt;
import android.view.SurfaceSocExtImpl;
import android.view.SurfaceViewSocExtImpl;
import android.view.TextureViewSocExtImpl;
import android.view.ViewRootImplSocExtImpl;
import android.view.ViewSocExtImpl;
import android.widget.AbsListviewSocExtImpl;
import android.widget.IAbsListviewSocExt;
import android.widget.IOverScrollerSocExt;
import android.widget.IScrollerSocExt;
import android.widget.ISplineOverScrollerSocExt;
import android.widget.OverScrollerSocExtImpl;
import android.widget.ScrollerSocExtImpl;
import android.widget.SplineOverScrollerSocExtImpl;
import com.android.internal.os.IZygoteConfigSocExt;
import com.android.internal.os.ZygoteConfigSocExtImpl;
import com.android.server.ISystemConfigSocExt;
import com.android.server.SystemConfigSocExtImpl;
import system.ext.loader.core.ExtCreator;
import system.ext.loader.core.ExtRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class SocCommonCoreRegistry {
    static {
        ExtRegistry.registerExt(IZygoteConfigSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda0
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return ZygoteConfigSocExtImpl.getInstance(obj);
            }
        });
        ExtRegistry.registerExt(IChoreographerSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda9
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new ChoreographerSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(ISurfaceSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda10
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new SurfaceSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IActivityThreadSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda11
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new ActivityThreadSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IActivityThreadSocExt.IStaticExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda12
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return ActivityThreadSocExtImpl.StaticExtImpl.getInstance(obj);
            }
        });
        ExtRegistry.registerExt(IOverScrollerSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda13
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new OverScrollerSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(ISplineOverScrollerSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda14
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new SplineOverScrollerSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IAbsListviewSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda15
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new AbsListviewSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IViewSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda16
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new ViewSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IViewRootImplSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda17
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new ViewRootImplSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(ISurfaceViewSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda1
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new SurfaceViewSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(ITextureViewSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda2
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new TextureViewSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IAnimationSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda3
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new AnimationSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IAssetManagerSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda4
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new AssetManagerSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IApkSignatureVerifierSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda5
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return ApkSignatureVerifierSocExtImpl.getInstance(obj);
            }
        });
        ExtRegistry.registerExt(IScrollerSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda6
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new ScrollerSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(ISystemConfigSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda7
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new SystemConfigSocExtImpl(obj);
            }
        });
        ExtRegistry.registerExt(IInputMethodServiceSocExt.class, new ExtCreator() { // from class: system.ext.registry.SocCommonCoreRegistry$$ExternalSyntheticLambda8
            @Override // system.ext.loader.core.ExtCreator
            public final Object createExtWith(Object obj) {
                return new InputMethodServiceSocExtImpl(obj);
            }
        });
    }
}
