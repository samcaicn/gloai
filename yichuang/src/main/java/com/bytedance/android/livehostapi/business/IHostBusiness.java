package com.bytedance.android.livehostapi.business;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.g.a;
import com.bytedance.android.live.base.model.g.b;
import com.bytedance.android.live.base.model.g.c;
import com.bytedance.android.livehostapi.business.depend.DialogListener;
import com.bytedance.android.livehostapi.business.depend.IShowDialogParam;
import com.bytedance.android.livehostapi.business.depend.OnStickerViewListener;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;
import com.bytedance.android.livehostapi.business.depend.floatwindow.IFloatWindowPermissionCallback;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostBusiness extends IService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface AuthorizeCallback {
        void onAuthorized();

        void onDisauthorized();

        void onInterrupted();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface HashTagCallback {
        void onDismiss();

        void onJumpToOtherRoom(long j, long j2, long j3);

        void onShow();

        void onVideoRecordOpened();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface HotSpotCallback {
        void onDismiss();

        void onJumpToHotSpotDetail();

        void onShow();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface OnActionCallback {
        void onActionError(String str);

        void onActionSuccess();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface TemplateCallback {
        void onFailed(String str);

        void onSuccess(byte[] bArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface onLightLivePublishCallback {
        void response(int i, String str, String str2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface onLivePublishCallback {
        void onClose();

        void onPublish(JSONObject jSONObject);
    }

    void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2);

    void checkImportVideo(Context context, c cVar, a aVar);

    boolean checkLynxPlugin();

    int concatVideo(String[] strArr, String str);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener);

    Dialog getHotSpotDialog(Activity activity, boolean z, String str, String str2, HotSpotCallback hotSpotCallback);

    String getLivePoiId();

    String getLivePoiName();

    void hideStickerView();

    boolean isShowStickerView();

    void loadTemplate(String str, TemplateCallback templateCallback);

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openTaobaoApp(Context context, String str, OnActionCallback onActionCallback);

    void openVideoDetailPage(String str, String str2);

    void publishVideo(Context context, c cVar, b bVar);

    void releaseStickerView();

    void requestForShoppingAccess(Context context, String str);

    void resetPoiMemoryPoiDetailData();

    void setStickerMobHelper(ILiveStickerMobHelper iLiveStickerMobHelper);

    Dialog showDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, DialogListener dialogListener, CharSequence charSequence4, DialogListener dialogListener2, IShowDialogParam iShowDialogParam);

    DialogFragment showHashTagDialog(Activity activity, String str, HashTagCallback hashTagCallback);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);

    void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, OnStickerViewListener onStickerViewListener);

    void showToutiaoFloatWindow(FloatWindowContext floatWindowContext, IFloatWindowPermissionCallback iFloatWindowPermissionCallback);

    void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, AuthorizeCallback authorizeCallback);

    void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, AuthorizeCallback authorizeCallback);

    void startLightPublishActivity(Context context, Intent intent, onLightLivePublishCallback onlightlivepublishcallback);

    void startLivePublishActivity(Context context, Intent intent, onLivePublishCallback onlivepublishcallback);

    boolean tryOpenAdByOpenUrl(Context context, long j, String str, String str2);

    boolean videoIsPublishable();
}
