package com.bytedance.android.live.effect.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.android.live.effect.api.IHostLiveService;
import com.bytedance.android.live.effect.api.ILiveCamera;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.cukaie.BeautyPanelHelper;
import com.bytedance.android.live.effect.cukaie.IBeautyPanelHelper;
import com.bytedance.android.live.effect.g;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.live.effect.j;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.avframework.livestreamv2.d.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: EffectLiveBroadcastActivityProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000õ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0017*\u0001@\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001~B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020EH\u0002J\u0006\u0010F\u001a\u00020\u000bJ\u0006\u0010G\u001a\u00020\u000bJ\u0012\u0010H\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u0010\u0010K\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u001fH\u0002J\u000e\u0010M\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u001fJ\u0006\u0010N\u001a\u00020\u000bJ\u001c\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u001f2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\b\u0010R\u001a\u00020\u000bH\u0014J\b\u0010S\u001a\u00020\u000bH\u0014J\u0012\u0010T\u001a\u00020\u000b2\b\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u000e\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020WJ\u0010\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020XH\u0002J\u0010\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020YH\u0002J\u0006\u0010Z\u001a\u00020\u000bJ*\u0010[\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020E2\u0006\u0010]\u001a\u00020E2\u0006\u0010^\u001a\u00020E2\b\u0010_\u001a\u0004\u0018\u000102H\u0016J\b\u0010`\u001a\u00020\u000bH\u0014J\u0006\u0010a\u001a\u00020\u000bJ\u0014\u0010b\u001a\u00020\u000b2\n\u0010c\u001a\u0006\u0012\u0002\b\u00030dH\u0002J\u0018\u0010e\u001a\u00020\u000b2\u0006\u0010f\u001a\u0002022\u0006\u0010g\u001a\u00020hH\u0002J\u001a\u0010i\u001a\u00020\u000b2\b\u0010j\u001a\u0004\u0018\u0001022\u0006\u0010k\u001a\u000202H\u0002J\b\u0010l\u001a\u00020\u000bH\u0002J\b\u0010m\u001a\u00020\u000bH\u0002J\u000e\u0010n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010o\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010p\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\u001fJ\u0006\u0010r\u001a\u00020\u000bJ\u0006\u0010s\u001a\u00020\u001fJ\u0006\u0010t\u001a\u00020\u000bJ\u000e\u0010u\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020\u001fJ\u0010\u0010w\u001a\u00020\u000b2\u0006\u0010x\u001a\u00020\u001fH\u0002J\b\u0010y\u001a\u00020\u000bH\u0002J\u001a\u0010z\u001a\u00020\u000b2\b\u0010{\u001a\u0004\u0018\u00010\u000f2\u0006\u0010|\u001a\u00020\u001fH\u0002J\u001a\u0010}\u001a\u00020\u000b2\b\u0010{\u001a\u0004\u0018\u00010\u000f2\u0006\u0010|\u001a\u00020\u001fH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R*\u00100\u001a\u001e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301j\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203`4X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00106\u001a\u0012\u0012\u0004\u0012\u00020207j\b\u0012\u0004\u0012\u000202`8X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u001107j\b\u0012\u0004\u0012\u00020\u0011`8X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0004\n\u0002\u0010AR\u0010\u0010B\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u007f"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLiveBroadcastActivityProxy;", "Lcom/bytedance/android/live/effect/view/LiveEffectActivityProxy;", "Lcom/bef/effectsdk/message/MessageCenter$Listener;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroid/support/v4/app/FragmentActivity;)V", "audioManager", "Lcom/ss/avframework/livestreamv2/filter/IAudioFilterManager;", "beautyDismiss", "Lkotlin/Function0;", "", "beautyHelper", "Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper;", "lastMakeups", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "lastMakeupsUseTime", "", "liveCamera", "Lcom/bytedance/android/live/effect/api/ILiveCamera;", "liveEffectSQLHelper", "Lcom/bytedance/android/live/effect/LiveEffectSQLHelper;", "mBeautyDialog", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "mComposerTagValueChangeListener", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$ComposerTagValueChangeListener;", "mCurrentStickerChangeListener", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$CurrentStickerChangeListener;", "mFilterDialog", "Lcom/bytedance/android/live/effect/LiveFilterDialogFragment;", "mFilterUse", "", "mGestureUse", "mHandler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "mLiveComposerHandler", "Lcom/bytedance/android/live/effect/api/ComposerHandler;", "mLiveFilterHelper", "Lcom/bytedance/android/live/effect/LiveFilterHelper;", "mLiveGestureMagicDialog", "Lcom/bytedance/android/live/effect/sticker/ui/ILiveGestureMagicDialog;", "mLiveStickerDialog", "Lcom/bytedance/android/live/effect/sticker/ui/LiveStickerComposerDialog;", "mOnFilterItemClick", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "mSelectedSticker", "mSendGestureLogSubscribe", "Lio/reactivex/disposables/Disposable;", "mSendLogSmallItemBeautyTagRunnableMap", "Ljava/util/HashMap;", "", "Ljava/lang/Runnable;", "Lkotlin/collections/HashMap;", "mSendMakeupsLogSubscribe", "mSentLogSmallItemBeautyTagList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mSentLogStickerIdList", "mSmallItemBeautyUse", "mSoundEffectDialog", "mStickerUseTime", "mTouchEventHelper", "Lcom/bytedance/android/live/effect/LiveTouchEventHelper;", "panelShowListener", "com/bytedance/android/live/effect/view/EffectLiveBroadcastActivityProxy$panelShowListener$1", "Lcom/bytedance/android/live/effect/view/EffectLiveBroadcastActivityProxy$panelShowListener$1;", "rxBusSubscribe", "changeFilter", "pos", "", "dismissGestureMagicDialog", "dismissStickerView", "handleMsg", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "initComposerManager", "isXtMedia", "initEffect", "liveStreamStop", "onBeautyClick", "isNewStyle", "dismiss", "onCreate", "onDestroy", "onEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/live/effect/event/FilterChangeEvent;", "Lcom/bytedance/android/live/effect/event/LiveFilterChangeEvent;", "Lcom/bytedance/android/live/effect/event/LiveFilterChangedEvent;", "Lcom/bytedance/android/live/effect/gesture/LiveTouchEvent;", "onFilterClick", "onMessageReceived", "messageType", "arg1", "arg2", "arg3", "onResume", "onSoundEffectClick", "register", "clazz", "Ljava/lang/Class;", "sendBeautyUseLog", "tag", "value", "", "sendEffectiveFilterLog", "filterId", "actionType", "sendEnterWithEffectLog", "sendStickerUseEvent", "setAudioManager", "setLiveCamera", "showFilterStyleText", "fromLeft", "showGestureMagicDialog", "showGestureMagicRedDot", "showLiveEndDialog", "showStickerView", "sendLog", "startSendEffectiveLog", "isActionClick", "startSendGestureLog", "startSendMakeupsLog", "sticker", "isAdd", "startSendMakeupsTimeLog", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectLiveBroadcastActivityProxy extends LiveEffectActivityProxy implements MessageCenter.Listener, WeakHandler.IHandler {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4159a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private ILiveCamera f4160c;
    private d d;
    private final WeakHandler e;
    private Disposable f;
    private g g;
    private j h;
    private LiveEffectSQLHelper i;
    private boolean j;
    private IBeautyPanelHelper k;
    private b l;

    /* compiled from: EffectLiveBroadcastActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/view/EffectLiveBroadcastActivityProxy$panelShowListener$1", "Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;", "onDismiss", "", "onShow", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements IBeautyPanelHelper.a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.effect.event.d dVar) {
    }

    /* compiled from: EffectLiveBroadcastActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLiveBroadcastActivityProxy$Companion;", "", "()V", "BEAUTY_DIALOG_TAG", "", "CHANGE_FILTER_POS", "EFFECT_EVENT_GAME_LOAD_SUCCESS", "", "EFFECT_MSG_EFFECT_LOAD_COUNT", "FILTER_DIALOG_TAG", "SEND_LOG_DELAY_TIME", "", "SOUND_EFFECT_DIALOG_TAG", "TAG", "WHAT_SEND_FILTER_EFFECTIVE_LOG", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onCreate() {
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG;
        l.b(settingKey, "LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveEffectSettingKeys.EN…_EFFECT_TOOL_DIALOG.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !com.bytedance.android.live.m.b.b()) {
            if (this.k == null) {
                this.k = (IBeautyPanelHelper) ZeusTransformUtils.preCheckCast(new BeautyPanelHelper(), IBeautyPanelHelper.class, "com.byted.broadcast.lite");
            }
            IBeautyPanelHelper iBeautyPanelHelper = this.k;
            if (iBeautyPanelHelper != null) {
                FragmentActivity fragmentActivity = this.f4170b;
                l.b(fragmentActivity, "mActivity");
                iBeautyPanelHelper.a(fragmentActivity);
            }
            IBeautyPanelHelper iBeautyPanelHelper2 = this.k;
            if (iBeautyPanelHelper2 != null) {
                iBeautyPanelHelper2.a((IBeautyPanelHelper.a) ZeusTransformUtils.preCheckCast(this.l, IBeautyPanelHelper.a.class, "com.byted.broadcast.lite"));
            }
            IBeautyPanelHelper iBeautyPanelHelper3 = this.k;
            if (iBeautyPanelHelper3 != null) {
                iBeautyPanelHelper3.a(false);
            }
        }
        super.onCreate();
        a(com.bytedance.android.live.effect.event.a.class);
        a(com.bytedance.android.live.effect.event.d.class);
        a(com.bytedance.android.live.effect.event.c.class);
        a(com.bytedance.android.live.effect.g.a.class);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "ResUtil.getContext()");
        this.i = new LiveEffectSQLHelper(context);
        MessageCenter.addListener((MessageCenter.Listener) ZeusTransformUtils.preCheckCast(this, MessageCenter.Listener.class, "com.byted.broadcast.lite"));
        SettingKey<Boolean> settingKey2 = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
        l.b(settingKey2, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
        Boolean value2 = settingKey2.getValue();
        l.b(value2, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ao.c<Map<String, Boolean>> cVar = com.bytedance.android.live.effect.base.a.a.d;
            l.b(cVar, "LivePluginProperties.SHOW_GUIDE_GESTURE_MAGIC_V2");
            cVar.setValue(new HashMap());
        }
        SettingKey<Boolean> settingKey3 = LiveEffectSettingKeys.LIVE_STICKER_FAVORITE_ENABLE;
        l.b(settingKey3, "LiveEffectSettingKeys.LIVE_STICKER_FAVORITE_ENABLE");
        Boolean value3 = settingKey3.getValue();
        l.b(value3, "LiveEffectSettingKeys.LI…KER_FAVORITE_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.effect.base.a.a.j.setValue(1);
        } else {
            com.bytedance.android.live.effect.base.a.a.j.setValue(0);
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onResume() {
        super.onResume();
        d dVar = this.d;
        if (dVar != null) {
            LiveSoundEffectHelper e = LiveEffectContext.f3807a.c().e();
            if (e != null) {
                e.a(dVar);
            }
            if (e != null) {
                LiveSoundEffectHelper.a(e, null, null, 3, null);
            }
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onDestroy() {
        super.onDestroy();
        MessageCenter.removeListener((MessageCenter.Listener) ZeusTransformUtils.preCheckCast(this, MessageCenter.Listener.class, "com.byted.broadcast.lite"));
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.isDisposed();
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.j;
        l.b(cVar, "LivePluginProperties.CURRENT_STICKER_PAGE_POSITION");
        cVar.setValue(0);
        LiveEffectContext.f3807a.c().f();
        g gVar = this.g;
        if (gVar != null) {
            gVar.k();
        }
        IBeautyPanelHelper iBeautyPanelHelper = this.k;
        if (iBeautyPanelHelper != null) {
            iBeautyPanelHelper.a();
        }
        this.k = (IBeautyPanelHelper) ZeusTransformUtils.preCheckCast((Object) null, IBeautyPanelHelper.class, "com.byted.broadcast.lite");
    }

    private final void a(Class<?> cls) {
        this.f = com.bytedance.android.livesdk.ak.a.a().a(cls).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EffectLiveBroadcastActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Object> {
        c() {
        }

        public final void accept(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.effect.event.a.class)) {
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = EffectLiveBroadcastActivityProxy.this;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.event.FilterChangeEvent");
                }
                effectLiveBroadcastActivityProxy.a((com.bytedance.android.live.effect.event.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.event.a.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.effect.event.d.class)) {
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy2 = EffectLiveBroadcastActivityProxy.this;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.event.LiveFilterChangedEvent");
                }
                effectLiveBroadcastActivityProxy2.a((com.bytedance.android.live.effect.event.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.event.d.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.effect.event.c.class)) {
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy3 = EffectLiveBroadcastActivityProxy.this;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.event.LiveFilterChangeEvent");
                }
                effectLiveBroadcastActivityProxy3.a((com.bytedance.android.live.effect.event.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.event.c.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.effect.g.a.class)) {
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy4 = EffectLiveBroadcastActivityProxy.this;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.gesture.LiveTouchEvent");
                }
                effectLiveBroadcastActivityProxy4.a((com.bytedance.android.live.effect.g.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.g.a.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.effect.event.a aVar) {
        if (aVar != null) {
            a(aVar.a());
        }
    }

    public final void a(com.bytedance.android.live.effect.event.c cVar) {
        l.d(cVar, NotificationCompat.CATEGORY_EVENT);
        if (cVar.f3976a == 1) {
            LiveEffectContext.f3807a.c().d().b("live_take_detail", new HashMap<>());
            a(true);
            b(false);
        } else if (cVar.f3976a == 2) {
            LiveEffectContext.f3807a.c().d().a("live_take_detail", new HashMap<>());
            a(false);
            b(false);
        } else if (cVar.f3976a == 3) {
            b(true);
            return;
        }
        LiveEffectContext.f3807a.c().d();
        g.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.effect.g.a aVar) {
        j jVar = this.h;
        if (jVar != null) {
            jVar.a(aVar);
        }
    }

    private final void a(int i) {
        String str;
        g d = LiveEffectContext.f3807a.c().d();
        l.b(d, "LiveEffectContext.effectService.liveFilterHelper()");
        int c2 = d.c();
        d.a(i);
        if (c2 != i) {
            a(i < c2);
        }
        h a2 = h.a();
        l.b(a2, "LiveFilterManager.inst()");
        List<FilterModel> b2 = a2.b();
        if (i < b2.size()) {
            FilterModel filterModel = b2.get(i);
            l.b(filterModel, "allFilter[pos]");
            str = ((FilterModel) ZeusTransformUtils.preCheckCast(filterModel, FilterModel.class, "com.byted.broadcast.lite")).getFilterId();
            l.b(str, "allFilter[pos].filterId");
        } else {
            str = "";
        }
        if (!StringUtils.isEmpty(str) && (true ^ l.a(str, "0"))) {
            ILiveCamera iLiveCamera = this.f4160c;
            if (iLiveCamera != null) {
                iLiveCamera.a(str);
            }
            HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("filter_id", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "click");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live_take");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_take_detail");
            LiveEffectContext.f3807a.a().b().a("live_take_filter_select", hashMap);
        }
        g.l();
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.effect.event.c(3));
    }

    public final void a(boolean z) {
        g d = LiveEffectContext.f3807a.c().d();
        l.b(d, "LiveEffectContext.effectService.liveFilterHelper()");
        String e = d.e();
        l.b(e, "LiveEffectContext.effect…ilterHelper().filterLabel");
        ILiveCamera iLiveCamera = this.f4160c;
        if (iLiveCamera != null) {
            iLiveCamera.a(e, z);
        }
    }

    private final void b(boolean z) {
        this.e.removeMessages(100);
        g d = LiveEffectContext.f3807a.c().d();
        l.b(d, "LiveEffectContext.effectService.liveFilterHelper()");
        if (d.c() != 0) {
            Message message = new Message();
            message.what = 100;
            g gVar = this.g;
            message.obj = gVar != null ? gVar.d() : null;
            Bundle bundle = new Bundle();
            bundle.putString("action_type", z ? "click" : "draw");
            message.setData(bundle);
            WeakHandler weakHandler = this.e;
            SettingKey<Long> settingKey = LiveEffectSettingKeys.LIVE_FILTER_EFFECTIVELY_USE_TIME;
            l.b(settingKey, "LiveEffectSettingKeys.LI…LTER_EFFECTIVELY_USE_TIME");
            weakHandler.sendMessageDelayed(message, ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).longValue() * 1000);
        }
    }

    private final void a(String str, String str2) {
        IHostLiveService b2 = LiveEffectContext.f3807a.a().b();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("event_page", "live_take_detail");
        hashMap.put("event_type", "click");
        hashMap.put("event_belong", "live_take");
        hashMap.put("action_type", str2);
        if (str == null) {
            str = "";
        }
        hashMap.put("filter_id", str);
        b2.a("live_take_filter_effective_use", hashMap);
    }

    public void handleMsg(Message msg) {
        Bundle data;
        if (msg != null && msg.what == 100 && ZeusTransformUtils.instanceOf(msg.obj, String.class) && (data = msg.getData()) != null && data.containsKey("action_type")) {
            Object obj = msg.obj;
            if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
                obj = null;
            }
            String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
            String string = msg.getData().getString("action_type");
            l.b(string, "msg.data.getString(\"action_type\")");
            a(str, string);
            this.j = true;
        }
    }
}
