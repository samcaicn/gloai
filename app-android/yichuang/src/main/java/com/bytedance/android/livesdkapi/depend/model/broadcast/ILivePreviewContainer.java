package com.bytedance.android.livesdkapi.depend.model.broadcast;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.annotation.a;

/* compiled from: ILivePreviewContainer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dJ\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\u0007H&J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0007H&J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0010H\u0016¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainer;", "", "createStartLiveFragment", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IStartLiveFragment;", "getFragment", "Landroidx/fragment/app/Fragment;", "handleUserVerifyResult", "", "paramsMap", "Ljava/util/HashMap;", "", "onHideFragment", "onShowBlessingSticker", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "type", "", "onShowFragment", "registerExtraCameraListener", "listener", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILiveCoreYuvExtraCameraListener;", "registerLivePreviewContainerListener", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainerBaseListener;", "setBundle", "bundle", "Landroid/os/Bundle;", "setCameraType", IPerformanceManager.SCENE_CLICK_CAMERA, "Companion", "LiveCameraType", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePreviewContainer {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_HEIGHT = "camera_height";
    public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_TYPE = "camera_type";
    public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_WIDTH = "camera_width";
    public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_INJECT_SURFACE = "inject_surface";

    /* compiled from: ILivePreviewContainer.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static IStartLiveFragment createStartLiveFragment(ILivePreviewContainer iLivePreviewContainer) {
            return null;
        }

        public static void registerExtraCameraListener(ILivePreviewContainer iLivePreviewContainer, ILiveCoreYuvExtraCameraListener iLiveCoreYuvExtraCameraListener) {
        }

        public static void registerLivePreviewContainerListener(ILivePreviewContainer iLivePreviewContainer, ILivePreviewContainerBaseListener iLivePreviewContainerBaseListener) {
        }

        public static void setCameraType(ILivePreviewContainer iLivePreviewContainer, int i) {
        }
    }

    IStartLiveFragment createStartLiveFragment();

    Fragment getFragment();

    void handleUserVerifyResult(HashMap<String, String> paramsMap);

    void onHideFragment();

    void onShowBlessingSticker(Sticker sticker, int type);

    void onShowFragment();

    void registerExtraCameraListener(ILiveCoreYuvExtraCameraListener listener);

    void registerLivePreviewContainerListener(ILivePreviewContainerBaseListener listener);

    void setBundle(Bundle bundle);

    void setCameraType(int camera);

    /* compiled from: ILivePreviewContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainer$Companion;", "", "()V", "LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_HEIGHT", "", "LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_TYPE", "LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_WIDTH", "LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_INJECT_SURFACE", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_HEIGHT = "camera_height";
        public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_TYPE = "camera_type";
        public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_CAMERA_WIDTH = "camera_width";
        public static final String LIVE_PREVIEW_CONTAINER_BUNDLE_KEY_INJECT_SURFACE = "inject_surface";

        private Companion() {
        }
    }

    /* compiled from: ILivePreviewContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainer$LiveCameraType;", "", "Companion", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(a.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface LiveCameraType {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int LIVE_CAMERA_TYPE_LIVE_CORE = 2;
        public static final int LIVE_CAMERA_TYPE_LIVE_CORE_YUV = 1;

        /* compiled from: ILivePreviewContainer.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainer$LiveCameraType$Companion;", "", "()V", "LIVE_CAMERA_TYPE_LIVE_CORE", "", "LIVE_CAMERA_TYPE_LIVE_CORE_YUV", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int LIVE_CAMERA_TYPE_LIVE_CORE = 2;
            public static final int LIVE_CAMERA_TYPE_LIVE_CORE_YUV = 1;

            private Companion() {
            }
        }
    }
}
