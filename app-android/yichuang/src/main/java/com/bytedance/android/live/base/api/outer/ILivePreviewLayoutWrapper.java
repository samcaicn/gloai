package com.bytedance.android.live.base.api.outer;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILivePreviewLayoutWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILivePreviewLayout";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnRefreshListenerWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILivePreviewLayout$OnRefreshListener";

        void onError(String str);

        void onSuccess();
    }

    View getView();

    void onPlay();

    void onPullRefresh();

    void onRelease();

    void onStop();

    void setRefreshListener(OnRefreshListenerWrapper onRefreshListenerWrapper);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class BuilderWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILivePreviewLayout$Builder";
        private final Bundle arguments;
        private boolean autoEnterEnable;
        private boolean canShowDislike;
        private Context context;
        private boolean enablePullToRefresh;
        private ILiveBorderAnimControllerWrapper liveBorderAnimController;
        private Object mBase;
        private boolean showTopList;
        private boolean showTopListAtOnce;
        private boolean smoothEnterEnable;

        public BuilderWrapper(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.liveBorderAnimController = null;
            this.arguments = new Bundle();
            this.showTopList = false;
            this.showTopListAtOnce = false;
            this.enablePullToRefresh = true;
            this.smoothEnterEnable = false;
            this.autoEnterEnable = false;
            this.canShowDislike = true;
            this.context = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public BuilderWrapper(Object obj) {
            this.liveBorderAnimController = null;
            this.arguments = new Bundle();
            this.showTopList = false;
            this.showTopListAtOnce = false;
            this.enablePullToRefresh = true;
            this.smoothEnterEnable = false;
            this.autoEnterEnable = false;
            this.canShowDislike = true;
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj == null) {
                try {
                    obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                    WrapperUtils.setField(obj, "context", this.context);
                    try {
                        WrapperUtils.setField(obj, "liveBorderAnimController", WrapperUtils.createBaseInterface(this.liveBorderAnimController, ZeusTransformUtils.forName(ILiveBorderAnimControllerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                        WrapperUtils.invokeMethod(obj, "setArguments", this.arguments);
                        WrapperUtils.setField(obj, "showTopList", Boolean.valueOf(this.showTopList));
                        WrapperUtils.setField(obj, "showTopListAtOnce", Boolean.valueOf(this.showTopListAtOnce));
                        WrapperUtils.setField(obj, "enablePullToRefresh", Boolean.valueOf(this.enablePullToRefresh));
                        WrapperUtils.setField(obj, "smoothEnterEnable", Boolean.valueOf(this.smoothEnterEnable));
                        WrapperUtils.setField(obj, "autoEnterEnable", Boolean.valueOf(this.autoEnterEnable));
                        WrapperUtils.setField(obj, "canShowDislike", Boolean.valueOf(this.canShowDislike));
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Reflector.ReflectedException e2) {
                    e2.printStackTrace();
                }
            }
            return obj;
        }

        public BuilderWrapper setLiveBorderAnimController(ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper) {
            ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.liveBorderAnimController = iLiveBorderAnimControllerWrapper2;
            } else {
                try {
                    WrapperUtils.setField(obj, "liveBorderAnimController", WrapperUtils.createBaseInterface(iLiveBorderAnimControllerWrapper2, ZeusTransformUtils.forName(ILiveBorderAnimControllerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return this;
        }

        public BuilderWrapper setShowTopList(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.showTopList = z;
            } else {
                WrapperUtils.setField(obj, "showTopList", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setEnablePullToRefresh(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.enablePullToRefresh = z;
            } else {
                WrapperUtils.setField(obj, "enablePullToRefresh", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setShowTopListAtOnce(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.showTopListAtOnce = z;
            } else {
                WrapperUtils.setField(obj, "showTopListAtOnce", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setSmoothEnterEnable(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.smoothEnterEnable = z;
            } else {
                WrapperUtils.setField(obj, "smoothEnterEnable", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setAutoEnterEnable(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.autoEnterEnable = z;
            } else {
                WrapperUtils.setField(obj, "autoEnterEnable", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setCanShowDislike(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.canShowDislike = z;
            } else {
                WrapperUtils.setField(obj, "canShowDislike", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setArguments(Bundle bundle) {
            if (bundle != null) {
                Object obj = this.mBase;
                if (obj == null) {
                    this.arguments.putAll(bundle);
                } else {
                    WrapperUtils.invokeMethod(obj, "setArguments", bundle);
                }
            }
            return this;
        }

        public Context getContext() {
            Object obj = this.mBase;
            return obj == null ? this.context : (Context) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "context"), Context.class, "com.byted.broadcast.lite");
        }

        public ILiveBorderAnimControllerWrapper getLiveBorderAnimController() {
            Object obj = this.mBase;
            return obj == null ? this.liveBorderAnimController : (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(WrapperUtils.getField(obj, "liveBorderAnimController"), ILiveBorderAnimControllerWrapper.class), ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
        }

        public Bundle getArguments() {
            Object obj = this.mBase;
            return obj == null ? this.arguments : (Bundle) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "arguments"), Bundle.class, "com.byted.broadcast.lite");
        }

        public boolean isShowTopList() {
            Object obj = this.mBase;
            return obj == null ? this.showTopList : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "showTopList", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public boolean isShowTopListAtOnce() {
            Object obj = this.mBase;
            return obj == null ? this.showTopListAtOnce : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "showTopListAtOnce", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public boolean isEnablePullToRefresh() {
            Object obj = this.mBase;
            return obj == null ? this.enablePullToRefresh : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "enablePullToRefresh", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public boolean isSmoothEnterEnable() {
            Object obj = this.mBase;
            return obj == null ? this.smoothEnterEnable : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "smoothEnterEnable", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public boolean isAutoEnterEnable() {
            Object obj = this.mBase;
            return obj == null ? this.autoEnterEnable : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "autoEnterEnable", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public boolean isCanShowDislike() {
            Object obj = this.mBase;
            return obj == null ? this.canShowDislike : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "canShowDislike", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    }
}
