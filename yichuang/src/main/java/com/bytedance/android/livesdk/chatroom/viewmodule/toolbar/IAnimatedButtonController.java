package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.view.IWebpAnimationView;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* compiled from: IAnimatedButtonController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)H&J\b\u0010*\u001a\u00020\u000eH&J\b\u0010+\u001a\u00020\u000eH&J\b\u0010,\u001a\u00020\u000eH&J\b\u0010-\u001a\u00020\u000eH&J\b\u0010.\u001a\u00020\u000eH&J\f\u0010/\u001a\u00020\u0001*\u00020\u0001H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007RF\u0010\b\u001a0\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0004\u0018\u0001`\u000f¢\u0006\u0002\b\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u00020\u001cX¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u0004\u0018\u00010\"X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "Lio/reactivex/disposables/Disposable;", "animatedImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "getAnimatedImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setAnimatedImage", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "onAnimationPrepareListener", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "wouldPlay", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/OnAnimationPrepareListener;", "Lkotlin/ExtensionFunctionType;", "getOnAnimationPrepareListener", "()Lkotlin/jvm/functions/Function2;", "setOnAnimationPrepareListener", "(Lkotlin/jvm/functions/Function2;)V", "staticImage", "Landroid/graphics/drawable/Drawable;", "getStaticImage", "()Landroid/graphics/drawable/Drawable;", "setStaticImage", "(Landroid/graphics/drawable/Drawable;)V", "tag", "", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "view", "Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "getView", "()Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "setView", "(Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;)V", "init", "roomId", "", "muteCurrentRoomAnim", "pause", "resume", "start", "stop", "disposeOnClear", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IAnimatedButtonController extends Disposable {
    void a(long j);

    void a(Drawable drawable);

    void a(ImageModel imageModel);

    void a(IWebpAnimationView iWebpAnimationView);

    void a(String str);

    void a(Function2<? super IAnimatedButtonController, ? super Boolean, kotlin.ab> function2);

    void f();

    void g();
}
