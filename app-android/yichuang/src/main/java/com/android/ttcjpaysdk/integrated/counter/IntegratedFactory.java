package com.android.ttcjpaysdk.integrated.counter;

import android.content.Context;
import android.view.View;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedDyImService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedDyPayService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedFullScreenService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedGameService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedLiteService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedNormalService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedStyleService;
import com.android.ttcjpaysdk.integrated.counter.adapter.ConfirmAdapterProxy;
import com.android.ttcjpaysdk.integrated.counter.adapter.MethodAdapterProxy;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IntegratedFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/IntegratedFactory;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class IntegratedFactory {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: IntegratedFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n¨\u0006\u0013"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/IntegratedFactory$Companion;", "", "()V", "getConfirmAdapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/ConfirmAdapterProxy;", "context", "Landroid/content/Context;", "clazz", "Ljava/lang/Class;", "type", "", "getConfirmWrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper;", "contentView", "Landroid/view/View;", "getMethodAdapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/MethodAdapterProxy;", "getMethodWrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final BaseConfirmWrapper getConfirmWrapper(View contentView, int type) {
            l.d(contentView, "contentView");
            BaseConfirmWrapper baseConfirmWrapper = (BaseConfirmWrapper) ZeusTransformUtils.preCheckCast((Object) null, BaseConfirmWrapper.class, "com.byted.broadcast.lite");
            if (type == 0) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedNormalService.class);
            } else if (type == 1) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedFullScreenService.class);
            } else if (type == 2) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedGameService.class);
            } else if (type == 3) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedLiteService.class);
            } else if (type == 4) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedDyImService.class);
            } else if (type == 6) {
                baseConfirmWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedDyPayService.class);
            }
            return baseConfirmWrapper == null ? ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmWrapper(contentView, ICJPayIntegratedNormalService.class) : baseConfirmWrapper;
        }

        private final BaseConfirmWrapper getConfirmWrapper(View contentView, Class<?> clazz) {
            ICJPayIntegratedStyleService iCJPayIntegratedStyleService = (ICJPayIntegratedStyleService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(clazz), ICJPayIntegratedStyleService.class, "com.byted.broadcast.lite");
            Object confirmWrapper = iCJPayIntegratedStyleService != null ? iCJPayIntegratedStyleService.getConfirmWrapper(contentView) : null;
            return (BaseConfirmWrapper) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(confirmWrapper, BaseConfirmWrapper.class) ? confirmWrapper : null, BaseConfirmWrapper.class, "com.byted.broadcast.lite");
        }

        public final BaseMethodWrapper getMethodWrapper(View contentView, int type) {
            l.d(contentView, "contentView");
            BaseMethodWrapper baseMethodWrapper = (BaseMethodWrapper) ZeusTransformUtils.preCheckCast((Object) null, BaseMethodWrapper.class, "com.byted.broadcast.lite");
            if (type == 0) {
                baseMethodWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodWrapper(contentView, ICJPayIntegratedNormalService.class);
            } else if (type == 1) {
                baseMethodWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodWrapper(contentView, ICJPayIntegratedFullScreenService.class);
            } else if (type == 4) {
                baseMethodWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodWrapper(contentView, ICJPayIntegratedDyImService.class);
            } else if (type == 6) {
                baseMethodWrapper = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodWrapper(contentView, ICJPayIntegratedDyPayService.class);
            }
            return baseMethodWrapper == null ? ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodWrapper(contentView, ICJPayIntegratedNormalService.class) : baseMethodWrapper;
        }

        private final BaseMethodWrapper getMethodWrapper(View contentView, Class<?> clazz) {
            ICJPayIntegratedStyleService iCJPayIntegratedStyleService = (ICJPayIntegratedStyleService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(clazz), ICJPayIntegratedStyleService.class, "com.byted.broadcast.lite");
            Object methodWrapper = iCJPayIntegratedStyleService != null ? iCJPayIntegratedStyleService.getMethodWrapper(contentView) : null;
            return (BaseMethodWrapper) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(methodWrapper, BaseMethodWrapper.class) ? methodWrapper : null, BaseMethodWrapper.class, "com.byted.broadcast.lite");
        }

        public final ConfirmAdapterProxy getConfirmAdapter(Context context, int type) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ConfirmAdapterProxy confirmAdapterProxy = (ConfirmAdapterProxy) ZeusTransformUtils.preCheckCast((Object) null, ConfirmAdapterProxy.class, "com.byted.broadcast.lite");
            if (type == 0) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedNormalService.class);
            } else if (type == 1) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedFullScreenService.class);
            } else if (type == 2) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedGameService.class);
            } else if (type == 3) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedLiteService.class);
            } else if (type == 4) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedDyImService.class);
            } else if (type == 6) {
                confirmAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedDyPayService.class);
            }
            return confirmAdapterProxy == null ? ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getConfirmAdapter(context2, ICJPayIntegratedNormalService.class) : confirmAdapterProxy;
        }

        private final ConfirmAdapterProxy getConfirmAdapter(Context context, Class<?> clazz) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ICJPayIntegratedStyleService iCJPayIntegratedStyleService = (ICJPayIntegratedStyleService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(clazz), ICJPayIntegratedStyleService.class, "com.byted.broadcast.lite");
            Object confirmAdapter = iCJPayIntegratedStyleService != null ? iCJPayIntegratedStyleService.getConfirmAdapter(context2) : null;
            return (ConfirmAdapterProxy) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(confirmAdapter, ConfirmAdapterProxy.class) ? confirmAdapter : null, ConfirmAdapterProxy.class, "com.byted.broadcast.lite");
        }

        public final MethodAdapterProxy getMethodAdapter(Context context, int type) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            MethodAdapterProxy methodAdapterProxy = (MethodAdapterProxy) ZeusTransformUtils.preCheckCast((Object) null, MethodAdapterProxy.class, "com.byted.broadcast.lite");
            if (type == 0) {
                methodAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodAdapter(context2, ICJPayIntegratedNormalService.class);
            } else if (type == 1) {
                methodAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodAdapter(context2, ICJPayIntegratedFullScreenService.class);
            } else if (type == 4) {
                methodAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodAdapter(context2, ICJPayIntegratedDyImService.class);
            } else if (type == 6) {
                methodAdapterProxy = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodAdapter(context2, ICJPayIntegratedDyPayService.class);
            }
            return methodAdapterProxy == null ? ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getMethodAdapter(context2, ICJPayIntegratedNormalService.class) : methodAdapterProxy;
        }

        private final MethodAdapterProxy getMethodAdapter(Context context, Class<?> clazz) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ICJPayIntegratedStyleService iCJPayIntegratedStyleService = (ICJPayIntegratedStyleService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(clazz), ICJPayIntegratedStyleService.class, "com.byted.broadcast.lite");
            Object methodAdapter = iCJPayIntegratedStyleService != null ? iCJPayIntegratedStyleService.getMethodAdapter(context2) : null;
            return (MethodAdapterProxy) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(methodAdapter, MethodAdapterProxy.class) ? methodAdapter : null, MethodAdapterProxy.class, "com.byted.broadcast.lite");
        }
    }
}
