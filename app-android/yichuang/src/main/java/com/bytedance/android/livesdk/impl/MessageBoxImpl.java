package com.bytedance.android.livesdk.impl;

import android.content.Context;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.impl.api.MessageBoxApi;
import com.bytedance.android.livesdk.impl.api.NoticeCount;
import com.bytedance.android.livesdk.impl.api.NoticeCountResponse;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.user.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: MessageBoxImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/impl/MessageBoxImpl;", "Lcom/bytedance/android/livesdk/messagebox/IMessageBox;", "Lcom/bytedance/android/livehostapi/business/IHostDouyinIm$IDouyinImEventListener;", "()V", "value", "", "currentUnreadCount", "getCurrentUnreadCount", "()J", "setCurrentUnreadCount", "(J)V", "loginCheck", "Lio/reactivex/disposables/Disposable;", "needBindDouyinListener", "", "refreshRequest", "existsMessageToRead", "getToolbarButtonBehavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "makeNotification", "", "messageToReadCount", "onGetUnreadCount", "count", "", "onMessageCountChanged", "msgNotReadCount", "refreshMessageBox", "refreshUnreadCount", "waitLogin", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.impl.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageBoxImpl implements IHostDouyinIm.IDouyinImEventListener, com.bytedance.android.livesdk.w.a {
    private long a;
    private Disposable b;
    private Disposable c;
    private boolean d = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "resp", "Lcom/bytedance/android/livesdk/impl/api/NoticeCountResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.impl.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<NoticeCountResponse> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NoticeCountResponse) ZeusTransformUtils.preCheckCast(obj, NoticeCountResponse.class, "com.byted.broadcast.lite"));
        }

        public final void a(NoticeCountResponse noticeCountResponse) {
            MessageBoxImpl messageBoxImpl = MessageBoxImpl.this;
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(noticeCountResponse.a(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(Long.valueOf(((NoticeCount) ZeusTransformUtils.preCheckCast(it.next(), NoticeCount.class, "com.byted.broadcast.lite")).getB()));
            }
            messageBoxImpl.a(s.t((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "err", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.impl.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            j.b().a("messageBox", "messagebox fetch err", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.impl.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<l> {
        final /* synthetic */ MessageBoxImpl a;
        final /* synthetic */ f b;

        c(MessageBoxImpl messageBoxImpl, f fVar) {
            f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
            this.a = messageBoxImpl;
            this.b = fVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((l) ZeusTransformUtils.preCheckCast(obj, l.class, "com.byted.broadcast.lite"));
        }

        public final void a(l lVar) {
            if (this.b.d()) {
                this.a.e();
            }
        }
    }

    /* renamed from: a, reason: from getter */
    public final long getA() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        if (this.a != j) {
            this.a = j;
            b(j);
        }
    }

    public n.b a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarMessageBoxBehavior(context2, this), n.b.class, "com.byted.broadcast.lite");
    }

    public void b() {
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            e();
        } else {
            d();
        }
    }

    private final void d() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        f user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        this.c = user.i().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(this, user), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
        if (hostDouyinIm != null) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.SH…_DOUYIN_IM_ENTRANCE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                a(hostDouyinIm.getUnreadCount());
                if (this.d) {
                    this.d = false;
                    hostDouyinIm.bindDouyinImEventListener((IHostDouyinIm.IDouyinImEventListener) ZeusTransformUtils.preCheckCast(this, IHostDouyinIm.IDouyinImEventListener.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = MessageBoxApi.a.a((MessageBoxApi) ZeusTransformUtils.preCheckCast(h.k().b().a(MessageBoxApi.class), MessageBoxApi.class, "com.byted.broadcast.lite"), 0, 1, null).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void b(long j) {
        al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(j > 0), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
        al.b().a(ToolbarButton.MESSAGE_BOX, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(j > 0), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
    }

    public void a(int i) {
        if (TTLiveSDK.hostService().hostDouyinIm() != null) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.SH…_DOUYIN_IM_ENTRANCE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return;
            }
        }
        a(i);
    }

    public boolean c() {
        return this.a > 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostDouyinIm.IDouyinImEventListener
    public void onGetUnreadCount(int count) {
        a(count);
    }
}
