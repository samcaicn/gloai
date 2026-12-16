package com.bytedance.android.livesdk.vipim;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.livesdk.message.model.cr;
import com.bytedance.android.livesdk.r;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.ss.ugc.live.b.a.c.d;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.SingleSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VipIMViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$J\u0012\u0010%\u001a\u0004\u0018\u00010\u001b2\b\u0010&\u001a\u0004\u0018\u00010\u001bJ\b\u0010'\u001a\u00020(H\u0014J\u0012\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/vipim/VipIMViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "getMessageManager", "()Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "setMessageManager", "(Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;)V", ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, "", "getSchema", "()Ljava/lang/String;", "setSchema", "(Ljava/lang/String;)V", "checkSupportVipIM", "Lio/reactivex/Single;", "Lcom/bytedance/android/livesdk/vipim/VipIMResult;", "roomId", "", "getUrl", "uriStr", "onCleared", "", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.vipim.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VipIMViewModel extends ViewModel implements g {
    private Disposable a;
    private d b;
    private boolean c;
    private String d;
    private com.bytedance.ies.sdk.widgets.a e;

    /* compiled from: VipIMViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/vipim/VipIMResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.vipim.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<VipIMResult>> {
        final /* synthetic */ SingleSubject a;

        a(SingleSubject singleSubject) {
            this.a = singleSubject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<VipIMResult> dVar) {
            VipIMResult vipIMResult;
            if (dVar == null || (vipIMResult = (VipIMResult) ZeusTransformUtils.preCheckCast(dVar.data, VipIMResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            this.a.onSuccess(vipIMResult);
        }
    }

    /* compiled from: VipIMViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.vipim.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ SingleSubject a;

        b(SingleSubject singleSubject) {
            this.a = singleSubject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    public VipIMViewModel(com.bytedance.ies.sdk.widgets.a aVar) {
        Boolean bool;
        this.e = aVar;
        d dVar = aVar != null ? (d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (String) null), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        this.b = dVar;
        if (dVar != null) {
            dVar.a(MessageType.NABOB_IM_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
        boolean z = false;
        if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            z = bool.booleanValue();
        }
        this.c = z;
    }

    /* renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final Single<VipIMResult> a(long j) {
        SingleSubject create = SingleSubject.create();
        l.b(create, "SingleSubject.create()");
        if (this.c) {
            return (Single) ZeusTransformUtils.preCheckCast(create, Single.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.a = ((VipIMApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(VipIMApi.class), VipIMApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).checkSupportVipIM(Long.valueOf(j)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(create), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new b(create), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (Single) ZeusTransformUtils.preCheckCast(create, Single.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        String b2;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c || !ZeusTransformUtils.instanceOf(bVar2, cr.class) || (b2 = b(this.d)) == null || r.a.a().b(b2)) {
            return;
        }
        VipIMManager.a.a().a(true);
    }

    public final String b(String str) {
        Uri uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str != null) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (uri == null) {
            return null;
        }
        String queryParameter = uri != null ? uri.getQueryParameter("url") : null;
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        Uri parse = Uri.parse(queryParameter);
        String queryParameter2 = uri != null ? uri.getQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT) : null;
        if (!StringUtils.isEmpty(queryParameter2)) {
            parse = parse.buildUpon().appendQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT, queryParameter2).build();
        }
        String queryParameter3 = uri != null ? uri.getQueryParameter("web_bg_color") : null;
        if (StringUtils.isEmpty(parse.getQueryParameter("web_bg_color")) && !StringUtils.isEmpty(queryParameter3)) {
            parse = parse.buildUpon().appendQueryParameter("web_bg_color", queryParameter3).build();
        }
        return parse.toString();
    }

    public void onCleared() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
