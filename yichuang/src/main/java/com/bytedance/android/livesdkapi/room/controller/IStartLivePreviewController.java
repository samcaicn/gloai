package com.bytedance.android.livesdkapi.room.controller;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.state.UserState;
import kotlin.Metadata;

/* compiled from: IStartLivePreviewController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "", "onContextAttached", "", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onStart", "onStop", "onUserInfoChanged", "userState", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewCreated", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IStartLivePreviewController {

    /* compiled from: IStartLivePreviewController.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void onCreate(IStartLivePreviewController iStartLivePreviewController) {
        }

        public static void onDestroy(IStartLivePreviewController iStartLivePreviewController) {
        }

        public static void onDestroyView(IStartLivePreviewController iStartLivePreviewController) {
        }

        public static void onStart(IStartLivePreviewController iStartLivePreviewController) {
        }

        public static void onStop(IStartLivePreviewController iStartLivePreviewController) {
        }

        public static void onViewCreated(IStartLivePreviewController iStartLivePreviewController) {
        }
    }

    void onContextAttached(Context context);

    void onCreate();

    void onDestroy();

    void onDestroyView();

    void onStart();

    void onStop();

    void onUserInfoChanged(UserState userState);

    void onViewCreated();

    void onViewHandlerAttached(ILiveRoomViewHandler handler);
}
