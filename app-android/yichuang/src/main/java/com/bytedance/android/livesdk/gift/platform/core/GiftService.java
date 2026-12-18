package com.bytedance.android.livesdk.gift.platform.core;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.IGiftWidget;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.platform.business.GiftInternalServiceImpl;
import com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper.CustomGiftHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftComboViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftDialogViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftExtraViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftLazyActionManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftListViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftPluginActionManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftTabViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.model.PrivilegeEntranceInfo;
import com.bytedance.android.livesdk.gift.platform.core.providers.CommentGiftGuideViewFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuideDialogFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuidePresenterFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.log.model.y;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.reflect.TypeToken;
import com.ss.ugc.live.a.a.e_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftService implements com.bytedance.android.live.base.c, IGiftCoreService, IGiftService {

    @Inject
    CommentGiftGuideViewFactory mCommentGiftGuideViewFactory;

    @Inject
    IGiftConfigFactory mGiftConfigFactory;

    @Inject
    GuideDialogFactory mGuideDialogFactory;

    @Inject
    GuidePresenterFactory mGuidePresenterFactory;

    @Inject
    Map<String, ViewFactory> mViewFactoryMap;

    public void updateHotRoomInfo(float f, double d, double d2) {
    }

    public GiftService() {
        com.bytedance.android.live.m.e.a((Class<GiftService>) IGiftCoreService.class, this);
        com.bytedance.android.livesdk.gift.platform.business.di.a.a().a(this);
    }

    public void initGiftResourceManager(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        e.a aVar = new e.a(context2);
        aVar.a(new com.bytedance.android.livesdk.gift.platform.core.a_.c());
        aVar.a(new com.bytedance.android.livesdk.gift.platform.business.effect.assets.a(context2));
        aVar.b(5);
        aVar.a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_DOWNLOAD_RES_MAX_TASK_COUNT, 3), Integer.class, "com.byted.broadcast.lite")).intValue());
        com.ss.ugc.live.a.a.f.a(aVar.a());
    }

    public void openGiftDialog(int i) {
        openGiftDialog(i, -1L, false, "", null);
    }

    public void openGiftDialog(int i, long j, boolean z, String str, Bundle bundle) {
        LocateGiftInfo locateGiftInfo;
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(j);
        if (findGiftById != null) {
            locateGiftInfo = new LocateGiftInfo(i, findGiftById, "", 0, true);
        } else if (j > 0) {
            com.bytedance.android.livesdk.gift.model.c cVar = new com.bytedance.android.livesdk.gift.model.c();
            cVar.a(j);
            locateGiftInfo = new LocateGiftInfo(i, cVar, "", 0, true);
        } else {
            locateGiftInfo = LocateGiftInfo.getDefault(i);
        }
        com.bytedance.android.livesdk.ak.a.a().a(new bg(null, locateGiftInfo, bundle, str, i));
    }

    public void openGiftDialog(User user, Bundle bundle) {
        com.bytedance.android.livesdk.ak.a.a().a(new bg(user, LocateGiftInfo.getDefault(), bundle, "", 1));
    }

    public void openGiftDialog(int i, User user) {
        com.bytedance.android.livesdk.ak.a.a().a(new bg(user, LocateGiftInfo.getDefault(), null, "", i));
    }

    public void openGiftDialog(User user) {
        openGiftDialog(1, user);
    }

    public void openGiftDialog(String str) {
        openGiftDialog("gift".equals(str) ? 1 : 5, -1L, false, "", null);
    }

    public void openGiftDialog(String str, User user) {
        openGiftDialog("gift".equals(str) ? 1 : 5, user);
    }

    public ILiveGiftPlayControllerManager giftPlayControllerManager() {
        return com.bytedance.android.livesdk.gift.platform.business.effect.player.c.a();
    }

    public void syncGiftList() {
        GiftManager.inst().syncGiftList(1);
    }

    public void syncGiftList(com.bytedance.android.live.gift.e eVar, long j, int i, boolean z, String str) {
        GiftManager.inst().syncGiftList(eVar, j, i, z, str);
    }

    public Dialog getGiftGuideDialog(Context context, Room room, com.bytedance.android.live.base.model.user.h hVar, com.bytedance.android.live.gift.b_.b bVar, long j, String str, long j2, String str2, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.gift.b_.b bVar2 = (com.bytedance.android.live.gift.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.gift.b_.b.class, "com.byted.broadcast.lite");
        GuideDialogFactory guideDialogFactory = this.mGuideDialogFactory;
        if (guideDialogFactory != null) {
            return guideDialogFactory.a(context2, room, hVar2, bVar2, j, str, j2, str2, aVar);
        }
        return null;
    }

    public void openGiftDialogWithTip(String str) {
        GiftContext a = com.bytedance.android.livesdk.gift.util.a.a();
        if (a != null) {
            a.j().a((PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, new TypeToken<PrivilegeEntranceInfo>() { // from class: com.bytedance.android.livesdk.gift.platform.core.GiftService.1
            }.getType()), PrivilegeEntranceInfo.class, "com.byted.broadcast.lite"));
        }
    }

    public com.bytedance.android.live.gift.b_.a getGiftGuidePresenter(com.bytedance.ies.sdk.widgets.a aVar) {
        GuidePresenterFactory guidePresenterFactory = this.mGuidePresenterFactory;
        if (guidePresenterFactory != null) {
            return guidePresenterFactory.a(aVar);
        }
        return null;
    }

    public void syncAssetsList(String str, int i) {
        com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).a(i);
    }

    public String getAssetsPath(String str, long j) {
        return com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).b(j);
    }

    public void setAllowSendToGuest(boolean z) {
        GiftManager.inst().setAllowSendToGuest(z);
    }

    public void downloadAssets(String str, long j, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e eVar, int i) {
        com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).a(j, (com.bytedance.android.livesdk.gift.platform.business.effect.assets.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e.class, "com.byted.broadcast.lite"), i);
    }

    public boolean isAssetsDownloaded(String str, long j) {
        return com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).a(j);
    }

    public void clearAssets(String str) {
        com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).a();
    }

    public AssetsModel getAssets(String str, long j) {
        return com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a(str).c(j);
    }

    public void registerMonkeyGameEngine(com.bytedance.android.live.gift.BaseCommentGiftGuideView.a.a aVar) {
        com.bytedance.android.livesdk.gift.platform.core.manager.e.a().a((com.bytedance.android.live.gift.BaseCommentGiftGuideView.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.gift.BaseCommentGiftGuideView.a.a.class, "com.byted.broadcast.lite"));
    }

    public void removeMonkeyGameEngine() {
        com.bytedance.android.livesdk.gift.platform.core.manager.e.a().b();
    }

    public com.bytedance.android.livesdk.gift.model.c findGiftById(long j) {
        return GiftManager.inst().findGiftById(j);
    }

    public Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.gift.model.j>> sendGift(long j, long j2, String str, int i) {
        return ((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).send(j, j2, str, i, 0, com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1, j2);
    }

    public Single<com.bytedance.android.livesdk.gift.model.j> sendGiftInternal(long j, int i, int i2) {
        return GiftManager.inst().sendGiftInternal(j, i, i2);
    }

    public Single<com.bytedance.android.livesdk.gift.model.j> sendPropInternal(long j, int i) {
        return GiftManager.inst().sendPropInternal(j, i);
    }

    public void closeGiftDialog() {
        if (com.bytedance.android.livesdk.gift.util.a.b() != null) {
            com.bytedance.android.livesdk.gift.util.a.b().a();
        }
    }

    public void toggleVideoGiftView(boolean z) {
        GiftContext a = com.bytedance.android.livesdk.gift.util.a.a();
        if (a == null || a.l() == null) {
            return;
        }
        a.l().a(Boolean.valueOf(z));
    }

    public com.bytedance.android.livesdk.gift.platform.business.effect.assets.f getAssetsManager() {
        return com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects");
    }

    public IGiftWidget getGiftWidget(Context context, Fragment fragment, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            initGiftContext(context2, fragment, aVar);
        }
        return new GiftWidget();
    }

    public Widget getAnchorTicketWidget(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        return new GiftAnchorTicketWidget();
    }

    private void initGiftContext(Context context, Fragment fragment, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        r rVar = (r) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite")).get(r.class), r.class, "com.byted.broadcast.lite");
        final GiftContext giftContext = (GiftContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(fragment).a(GiftContext.class), GiftContext.class, "com.byted.broadcast.lite");
        giftContext.a().b(new GiftInternalServiceImpl(rVar, context2));
        com.bytedance.live.datacontext.DataContexts.a(giftContext, "IGiftInternalService");
        if (this.mGiftConfigFactory == null) {
            this.mGiftConfigFactory = new DefaultConfigFactory();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("GifDialogViewModel", new GiftDialogViewModelNew(aVar, rVar, fragment));
        hashMap.put("GiftTabViewModel", new GiftTabViewModelNew(fragment));
        hashMap.put("GiftListViewModel", new GiftListViewModelNew(aVar, rVar, fragment));
        hashMap.put("GiftComboViewModel", new GiftComboViewModelNew(aVar, rVar, fragment));
        hashMap.put("GiftExtraViewModel", new GiftExtraViewModel(rVar, fragment));
        giftContext.c().b(hashMap);
        giftContext.d().a(new Function0() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftService$AA2anvSi3PufSAZrZrjzwWIsxUY
            public final Object invoke() {
                return GiftService.lambda$initGiftContext$0(GiftContext.this);
            }
        });
        giftContext.e().a(new Function0() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$dmoP4yMnxC536XQSIppLXcFITgw
            public final Object invoke() {
                return new GiftLazyActionManager();
            }
        });
        giftContext.f().b(this.mGiftConfigFactory.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ GiftPluginActionManager lambda$initGiftContext$0(GiftContext giftContext) {
        return new GiftPluginActionManager(giftContext);
    }

    public void setGiftAnimationEngine(com.bytedance.android.live.gift.b bVar, com.bytedance.android.live.gift.c cVar) throws Exception {
        com.bytedance.android.livesdk.gift.platform.core.manager.a.a().a(bVar, (com.bytedance.android.live.gift.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.gift.c.class, "com.byted.broadcast.lite"));
    }

    public void removeAnimationEngine(com.bytedance.android.live.gift.b bVar) {
        com.bytedance.android.livesdk.gift.platform.core.manager.a.a().b(bVar);
    }

    public bb getGiftMessage(long j, com.bytedance.android.livesdk.gift.model.j jVar, User user) {
        return com.bytedance.android.livesdk.gift.platform.core.utils.d.a(j, jVar, user);
    }

    public y getSendGiftResultLog(com.bytedance.android.livesdk.gift.model.j jVar) {
        return com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
    }

    public com.bytedance.android.livesdk.message.c getGiftInterceptor(long j, boolean z) {
        return new com.bytedance.android.livesdk.gift.platform.core.b.b(j, z);
    }

    public com.bytedance.android.livesdk.message.c getAssetsInterceptor(boolean z) {
        return new com.bytedance.android.livesdk.gift.platform.core.b.a(z);
    }

    public com.bytedance.android.livesdk.gift.model.c getFastGift() {
        return GiftManager.inst().getFastGift();
    }

    public List<com.bytedance.android.livesdk.gift.model.c> getStickerGifts() {
        return GiftManager.inst().getStickerGifts();
    }

    public void syncGiftList(int i) {
        GiftManager.inst().syncGiftList(i);
    }

    public void setTemporaryFastGift(long j) {
        GiftManager.inst().setTemporaryFastGift(j);
    }

    public void removeTemporaryFastGift(long j) {
        GiftManager.inst().removeTemporaryFastGift(j);
    }

    public void removeFastGiftFromMap(long j) {
        GiftManager.inst().removeFastGiftByRoomId(Long.valueOf(j));
    }

    public View createView(String str, Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        if (TextUtils.equals(str, context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_placeholder_airdropgift, "string", "ttlive_placeholder_airdropgift")))) {
            return new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.e(context2, attributeSet2);
        }
        ViewFactory viewFactory = TextUtils.equals(str, context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_placeholder_fastgift, "string", "ttlive_placeholder_fastgift"))) ? (ViewFactory) ZeusTransformUtils.preCheckCast(this.mViewFactoryMap.get("fast_gift"), ViewFactory.class, "com.byted.broadcast.lite") : null;
        if (viewFactory != null) {
            return viewFactory.a(context2, attributeSet2);
        }
        return null;
    }

    public com.bytedance.android.live.gift.d getGiftUIStrategy() {
        final com.bytedance.android.livesdk.gift.platform.core.strategy.c a = c.CC.a();
        return new com.bytedance.android.live.gift.d() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftService$GYFLxH3otwYAdcXm3NWVekjPQx0
            public final int getGiftViewBg(int i) {
                int a2;
                a2 = ((com.bytedance.android.livesdk.gift.platform.core.strategy.c) ZeusTransformUtils.wrapperContextForParams(com.bytedance.android.livesdk.gift.platform.core.strategy.c.this, com.bytedance.android.livesdk.gift.platform.core.strategy.c.class, "com.byted.broadcast.lite")).a(i);
                return a2;
            }
        };
    }

    public com.bytedance.android.live.gift.BaseCommentGiftGuideView getCommentGiftGuideView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CommentGiftGuideViewFactory commentGiftGuideViewFactory = this.mCommentGiftGuideViewFactory;
        if (commentGiftGuideViewFactory != null) {
            return commentGiftGuideViewFactory.a(context2);
        }
        return null;
    }

    public GiftExtraInfo findGiftExtraInfo(long j) {
        return CustomGiftHelper.a(findGiftById(j));
    }

    public void syncGiftPanel() {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.p(false, true, true));
        com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.s.a);
    }
}
