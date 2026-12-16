package com.bytedance.android.livehostapi.wrap;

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
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.ILiveStickerMobHelper;
import com.bytedance.android.livehostapi.business.depend.DialogListener;
import com.bytedance.android.livehostapi.business.depend.IShowDialogParam;
import com.bytedance.android.livehostapi.business.depend.OnStickerViewListener;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;
import com.bytedance.android.livehostapi.business.depend.floatwindow.IFloatWindowPermissionCallback;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsHostBusiness.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J&\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J)\u0010\u0016\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001cJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020 H\u0016J6\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u001aH\u0016J\b\u0010+\u001a\u00020\u001aH\u0016J\b\u0010,\u001a\u00020\u0004H\u0016J\b\u0010-\u001a\u00020\fH\u0016J\u001a\u0010.\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010/H\u0016J\u001c\u00100\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u00101\u001a\u0004\u0018\u000102H\u0016J&\u00103\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010\u001a2\b\u00108\u001a\u0004\u0018\u00010\u001aH\u0016J&\u00109\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010:H\u0016J\b\u0010;\u001a\u00020\u0004H\u0016J\u001c\u0010<\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010=\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010>\u001a\u00020\u0004H\u0016J\u0012\u0010?\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010AH\u0016JZ\u0010B\u001a\u0004\u0018\u00010\"2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010E\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\"\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010#\u001a\u00020$2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020OH\u0016J,\u0010P\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010Q\u001a\u00020\f2\u0006\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J0\u0010V\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010W\u001a\u0004\u0018\u00010\u001a2\b\u0010X\u001a\u0004\u0018\u00010\u001a2\b\u0010R\u001a\u0004\u0018\u00010\u001aH\u0016J0\u0010Y\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020]H\u0016J\u001a\u0010^\u001a\u00020\u00042\u0006\u0010_\u001a\u00020`2\b\u0010(\u001a\u0004\u0018\u00010aH\u0016J(\u0010b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020c2\u0006\u0010D\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020dH\u0016J(\u0010e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020c2\u0006\u0010D\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020dH\u0016J&\u0010f\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u00101\u001a\u0004\u0018\u0001022\b\u0010(\u001a\u0004\u0018\u00010gH\u0016J&\u0010h\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00102\b\u00101\u001a\u0004\u0018\u0001022\b\u0010(\u001a\u0004\u0018\u00010iH\u0016J.\u0010j\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010k\u001a\u00020S2\b\u0010l\u001a\u0004\u0018\u00010\u001a2\b\u0010m\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010n\u001a\u00020\fH\u0016¨\u0006o"}, d2 = {"Lcom/bytedance/android/livehostapi/wrap/AbsHostBusiness;", "Lcom/bytedance/android/livehostapi/business/IHostBusiness;", "()V", "addStickersWithModel", "", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", FileUtils.STICKER, "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "root", "Landroid/widget/FrameLayout;", "isPinFirst", "", "isAutoUse", "checkImportVideo", "context", "Landroid/content/Context;", "livePublishModel", "Lcom/bytedance/android/live/base/model/video/LivePublishModel;", "listener", "Lcom/bytedance/android/live/base/model/video/ICheckVideoImportListener;", "checkLynxPlugin", "concatVideo", "", "tsPaths", "", "", "path", "([Ljava/lang/String;Ljava/lang/String;)I", "connectWebsocket", "Lcom/bytedance/android/livesdkapi/game_ws/ILiveWsClient;", IHostAction.BUNDLE_URL, "Lcom/bytedance/android/livesdkapi/game_ws/ILiveWsListener;", "getHotSpotDialog", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "isAnchor", IHostAction.BUNDLE_TITLE, "previousPage", "callback", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$HotSpotCallback;", "getLivePoiId", "getLivePoiName", "hideStickerView", "isShowStickerView", "loadTemplate", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$TemplateCallback;", "openLiveCommonVerifyActivity", "intent", "Landroid/content/Intent;", "openTaobaoApp", "actionCallback", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$OnActionCallback;", "openVideoDetailPage", "raw", "source", "publishVideo", "Lcom/bytedance/android/live/base/model/video/IDraftSaveListener;", "releaseStickerView", "requestForShoppingAccess", "enterFrom", "resetPoiMemoryPoiDetailData", "setStickerMobHelper", "helper", "Lcom/bytedance/android/livehostapi/business/ILiveStickerMobHelper;", "showDialog", "", "content", "confirmText", "confirmListener", "Lcom/bytedance/android/livehostapi/business/depend/DialogListener;", "cancelText", "cancelListener", "param", "Lcom/bytedance/android/livehostapi/business/depend/IShowDialogParam;", "showHashTagDialog", "Landroidx/fragment/app/DialogFragment;", "challengeJsonStr", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$HashTagCallback;", "showManagePoiDialog", "isInRoom", "roomId", "", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "showPoiInfoDialogForAudience", "poiId", "anchorId", "showStickerView", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "panel", "Lcom/bytedance/android/livehostapi/business/depend/OnStickerViewListener;", "showToutiaoFloatWindow", "floatWindowContext", "Lcom/bytedance/android/livehostapi/business/depend/floatwindow/FloatWindowContext;", "Lcom/bytedance/android/livehostapi/business/depend/floatwindow/IFloatWindowPermissionCallback;", "showVcdContentGrant", "Landroidx/fragment/app/FragmentActivity;", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "showVcdRelationshipGrant", "startLightPublishActivity", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$onLightLivePublishCallback;", "startLivePublishActivity", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$onLivePublishCallback;", "tryOpenAdByOpenUrl", "adId", "openUrl", "logExtra", "videoIsPublishable", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AbsHostBusiness implements IHostBusiness {
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout root, boolean isPinFirst, boolean isAutoUse) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void checkImportVideo(Context context, c cVar, a aVar) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public boolean checkLynxPlugin() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public int concatVideo(String[] tsPaths, String path) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public ILiveWsClient connectWebsocket(Context context, String url, ILiveWsListener listener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILiveWsListener iLiveWsListener = (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveWsListener.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(url, IHostAction.BUNDLE_URL);
        l.d(iLiveWsListener, "listener");
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public Dialog getHotSpotDialog(Activity activity, boolean isAnchor, String title, String previousPage, IHostBusiness.HotSpotCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IHostBusiness.HotSpotCallback hotSpotCallback = (IHostBusiness.HotSpotCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.HotSpotCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(hotSpotCallback, "callback");
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public String getLivePoiId() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public String getLivePoiName() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void hideStickerView() {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public boolean isShowStickerView() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void loadTemplate(String url, IHostBusiness.TemplateCallback callback) {
        l.d(url, IHostAction.BUNDLE_URL);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void openLiveCommonVerifyActivity(Context context, Intent intent) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void openTaobaoApp(Context context, String url, IHostBusiness.OnActionCallback actionCallback) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void openVideoDetailPage(String raw, String source) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void publishVideo(Context context, c cVar, b bVar) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void releaseStickerView() {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void requestForShoppingAccess(Context context, String enterFrom) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void resetPoiMemoryPoiDetailData() {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void setStickerMobHelper(ILiveStickerMobHelper helper) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public Dialog showDialog(Context context, CharSequence title, CharSequence content, CharSequence confirmText, DialogListener confirmListener, CharSequence cancelText, DialogListener cancelListener, IShowDialogParam param) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public DialogFragment showHashTagDialog(Activity activity, String challengeJsonStr, IHostBusiness.HashTagCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IHostBusiness.HashTagCallback hashTagCallback = (IHostBusiness.HashTagCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.HashTagCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(challengeJsonStr, "challengeJsonStr");
        l.d(hashTagCallback, "callback");
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showManagePoiDialog(Context context, boolean isInRoom, long roomId, DialogInterface.OnDismissListener dismissListener) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showPoiInfoDialogForAudience(Context context, String poiId, String anchorId, String roomId) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showStickerView(AppCompatActivity activity, FragmentManager fragmentManager, String panel, FrameLayout root, OnStickerViewListener listener) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) ZeusTransformUtils.wrapperContextForParams(activity, AppCompatActivity.class, "com.byted.broadcast.lite");
        OnStickerViewListener onStickerViewListener = (OnStickerViewListener) ZeusTransformUtils.wrapperContextForParams(listener, OnStickerViewListener.class, "com.byted.broadcast.lite");
        l.d(appCompatActivity, "activity");
        l.d(fragmentManager, "fragmentManager");
        l.d(panel, "panel");
        l.d(root, "root");
        l.d(onStickerViewListener, "listener");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showToutiaoFloatWindow(FloatWindowContext floatWindowContext, IFloatWindowPermissionCallback callback) {
        l.d(floatWindowContext, "floatWindowContext");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showVcdContentGrant(FragmentActivity context, String content, String source, IHostBusiness.AuthorizeCallback callback) {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(context, FragmentActivity.class, "com.byted.broadcast.lite");
        IHostBusiness.AuthorizeCallback authorizeCallback = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity, "context");
        l.d(content, "content");
        l.d(source, "source");
        l.d(authorizeCallback, "callback");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void showVcdRelationshipGrant(FragmentActivity context, String content, String source, IHostBusiness.AuthorizeCallback callback) {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(context, FragmentActivity.class, "com.byted.broadcast.lite");
        IHostBusiness.AuthorizeCallback authorizeCallback = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity, "context");
        l.d(content, "content");
        l.d(source, "source");
        l.d(authorizeCallback, "callback");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void startLightPublishActivity(Context context, Intent intent, IHostBusiness.onLightLivePublishCallback callback) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public void startLivePublishActivity(Context activity, Intent intent, IHostBusiness.onLivePublishCallback callback) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public boolean tryOpenAdByOpenUrl(Context context, long adId, String openUrl, String logExtra) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public boolean videoIsPublishable() {
        return false;
    }

    public AbsHostBusiness() {
        e.a((Class<IService>) IHostBusiness.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }
}
