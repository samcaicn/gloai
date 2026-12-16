package com.bytedance.android.livesdkapi.sti.framework;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: IIconService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\b\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u001dH&J)\u0010\u001f\u001a\u0002H \"\f\b\u0001\u0010 *\u00020\u0015*\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H 0#H&¢\u0006\u0002\u0010$J\"\u0010%\u001a\u00020&2\b\b\u0001\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H'J\u0012\u0010,\u001a\u00020-2\b\b\u0001\u0010'\u001a\u00020(H&J\u0015\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00028\u0000H&¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u001dH&JV\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\b2\n\b\u0002\u00104\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b2'\b\u0002\u00106\u001a!\u0012\u0013\u0012\u00110\b¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(:\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u000107H&¢\u0006\u0002\u0010<J\f\u0010=\u001a\u00020>*\u00020?H&J\f\u0010@\u001a\u00020>*\u00020?H&J\f\u0010A\u001a\u00020>*\u00020?H&J\f\u0010B\u001a\u00020>*\u00020?H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0012\u0010\u0011\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006C"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "STATE", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "countDownMs", "", "getCountDownMs", "()Ljava/lang/Long;", "countDownObservable", "Lio/reactivex/Observable;", "getCountDownObservable", "()Lio/reactivex/Observable;", "countDownSec", "getCountDownSec", "currentState", "getCurrentState", "()Ljava/lang/Object;", "currentView", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "getCurrentView", "()Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "dataContext", "Landroidx/lifecycle/ViewModel;", "getDataContext", "()Landroid/arch/lifecycle/ViewModel;", "activateIcon", "", "clearCountDown", "createIconTemplate", "T", "Lcom/bytedance/android/livesdkapi/sti/framework/Instantiable;", "templateClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "imageViewOf", "Landroid/widget/ImageView;", "resId", "", "widthDp", "", "heightDp", "inflateEntryView", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "moveToState", "state", "(Ljava/lang/Object;)V", "performClick", "startCountDown", "milliseconds", "nextState", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "transformer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sec", "", "(JLjava/lang/Object;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "bindModel", "", "Lio/reactivex/disposables/Disposable;", "bindState", "unbindModel", "unbindState", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IIconService<STATE> {
    void activateIcon();

    boolean bindModel(Disposable disposable);

    boolean bindState(Disposable disposable);

    void clearCountDown();

    <T extends IconTemplate & Instantiable> T createIconTemplate(Class<T> templateClass);

    Context getContext();

    Long getCountDownMs();

    Observable<Long> getCountDownObservable();

    Long getCountDownSec();

    STATE getCurrentState();

    IconTemplate getCurrentView();

    ViewModel getDataContext();

    @Deprecated(message = "计划删除，请勿新增使用")
    ImageView imageViewOf(int resId, float widthDp, float heightDp);

    IIconModel.EntryView inflateEntryView(int resId);

    void moveToState(STATE state);

    void performClick();

    void startCountDown(long milliseconds, STATE nextState, Long interval, Function1<? super Long, String> transformer);

    boolean unbindModel(Disposable disposable);

    boolean unbindState(Disposable disposable);

    /* compiled from: IIconService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startCountDown$default(IIconService iIconService, long j, Object obj, Long l, Function1 function1, int i, Object obj2) {
            IIconService iIconService2 = (IIconService) ZeusTransformUtils.wrapperContextForParams(iIconService, IIconService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCountDown");
            }
            Object obj3 = (i & 2) != 0 ? null : obj;
            if ((i & 4) != 0) {
                l = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            Long l2 = l;
            if ((i & 8) != 0) {
                function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            iIconService2.startCountDown(j, obj3, l2, function12);
        }
    }
}
