package com.bytedance.android.livesdk.jsbridge.methods.draft;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.jsbridge.methods.LiveCommerceSaveDraftMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: SaveDraftServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/SaveDraftServiceImpl;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/SaveDraftService;", "rxDownloadApi", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxDownloadApi;", "rxSaveDraftApi", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxSaveDraftApi;", "userService", "Lcom/bytedance/android/live/user/IUserService;", "(Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxDownloadApi;Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxSaveDraftApi;Lcom/bytedance/android/live/user/IUserService;)V", "createAnchor", "Lcom/bytedance/android/live/base/model/user/User;", "user", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "createLocalPath", "", IHostAction.BUNDLE_URL, "createRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "params", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$Params;", "saveDraft", "Lio/reactivex/Observable;", "", "context", "Landroid/content/Context;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SaveDraftServiceImpl implements SaveDraftService {
    private final RxDownloadApi a;
    private final RxSaveDraftApi b;
    private final IUserService c;

    public SaveDraftServiceImpl() {
        this(null, null, null, 7, null);
    }

    public SaveDraftServiceImpl(RxDownloadApi rxDownloadApi, RxSaveDraftApi rxSaveDraftApi, IUserService iUserService) {
        IUserService iUserService2 = (IUserService) ZeusTransformUtils.wrapperContextForParams(iUserService, IUserService.class, "com.byted.broadcast.lite");
        l.d(rxDownloadApi, "rxDownloadApi");
        l.d(rxSaveDraftApi, "rxSaveDraftApi");
        l.d(iUserService2, "userService");
        this.a = rxDownloadApi;
        this.b = rxSaveDraftApi;
        this.c = iUserService2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SaveDraftServiceImpl(com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi r2, com.bytedance.android.livesdk.jsbridge.methods.draft.RxSaveDraftApi r3, com.bytedance.android.live.user.IUserService r4, int r5, kotlin.jvm.internal.g r6) {
        /*
            r1 = this;
            java.lang.Class<com.bytedance.android.live.user.IUserService> r6 = com.bytedance.android.live.user.IUserService.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r6, r0)
            com.bytedance.android.live.user.IUserService r4 = (com.bytedance.android.live.user.IUserService) r4
            r6 = r5 & 1
            if (r6 == 0) goto L13
            com.bytedance.android.livesdk.jsbridge.methods.a.i r2 = new com.bytedance.android.livesdk.jsbridge.methods.a.i
            r2.<init>()
        L13:
            r6 = r5 & 2
            if (r6 == 0) goto L1c
            com.bytedance.android.livesdk.jsbridge.methods.a.j r3 = new com.bytedance.android.livesdk.jsbridge.methods.a.j
            r3.<init>()
        L1c:
            r5 = r5 & 4
            if (r5 == 0) goto L33
            java.lang.Class<com.bytedance.android.live.user.IUserService> r4 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.m.e.a(r4)
            java.lang.String r5 = "ServiceManager.getServic…IUserService::class.java)"
            kotlin.jvm.internal.l.b(r4, r5)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r5 = com.bytedance.android.live.user.IUserService.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)
            com.bytedance.android.live.user.IUserService r4 = (com.bytedance.android.live.user.IUserService) r4
        L33:
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.jsbridge.methods.draft.SaveDraftServiceImpl.<init>(com.bytedance.android.livesdk.jsbridge.methods.a.i, com.bytedance.android.livesdk.jsbridge.methods.a.j, com.bytedance.android.live.user.IUserService, int, kotlin.jvm.internal.g):void");
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.SaveDraftService
    public Observable<Integer> a(Context context, LiveCommerceSaveDraftMethod.Params params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        String a = a(params.getVideoUrl());
        if (a == null) {
            Observable<Integer> error = Observable.error(new Throwable("localPath is null"));
            l.b(error, "Observable.error(\n      …lPath is null\")\n        )");
            return error;
        }
        Draft draft = (Draft) ZeusTransformUtils.preCheckCast(new RealDraft(a, params.getVideoId(), params.getTitle(), params.getType(), params.getRoomId(), params.getRoomTime(), params.getStartTime(), params.getEndTime(), params.getShootWay(), params.getFragmentId(), params.getShoppingExtras().getType(), params.getShoppingExtras().getContent(), params.getShoppingExtras().getTitle(), params.getShoppingExtras().getSource(), a(params), a(this.c.user()), params.getShoppingExtras(), params.getTrackExtras()), Draft.class, "com.byted.broadcast.lite");
        Observable<Integer> concat = Observable.concat((Iterable) ZeusTransformUtils.preCheckCast(s.b(new Observable[]{this.a.a(params.getVideoUrl(), a), this.b.a(context2, draft), this.b.b(context2, draft)}), Iterable.class, "com.byted.broadcast.lite"));
        l.b(concat, "Observable.concat(\n     …)\n            )\n        )");
        return concat;
    }

    private final Room a(LiveCommerceSaveDraftMethod.Params params) {
        Room room = new Room();
        room.setId(Long.parseLong(params.getRoomId()));
        room.setCreateTime(params.getCreateTime());
        return room;
    }

    private final User a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        User user = new User();
        h a = fVar2.a();
        l.b(a, "user.currentUser");
        user.setId(a.getId());
        h a2 = fVar2.a();
        l.b(a2, "user.currentUser");
        user.setNickName(a2.getNickName());
        return user;
    }

    private final String a(String str) {
        Uri parse = Uri.parse(str);
        l.b(parse, "Uri.parse(url)");
        String lastPathSegment = parse.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "ts";
        }
        return com.bytedance.android.livesdk.chatroom.record.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), lastPathSegment);
    }
}
