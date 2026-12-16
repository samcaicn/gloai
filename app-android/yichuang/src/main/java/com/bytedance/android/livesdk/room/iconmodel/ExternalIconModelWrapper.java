package com.bytedance.android.livesdk.room.iconmodel;

import android.animation.Animator;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.c;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryEvent;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryView;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconTemplate;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ExternalIconModelWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J)\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/room/iconmodel/ExternalIconModelWrapper;", "STATE", "", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconModel;", "iExternalIconModel", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconModel;", "(Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconModel;)V", "applyState", "", "prevState", "curState", "icon", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;)V", "getEntryViewForState", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "state", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "getViewForState", "(Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "onClick", "onCreate", "onDestroy", "onEntryEvent", "entryView", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryEvent;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExternalIconModelWrapper<STATE> extends c<STATE> {
    private final IExternalIconModel<STATE> a;

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "STATE", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass1 extends m implements Function0<ab> {
        AnonymousClass1() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ExternalIconModelWrapper.this.activateIcon();
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "STATE", "", "state", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass2 extends m implements Function1<STATE, ab> {
        AnonymousClass2() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return ab.a;
        }

        public final void a(STATE state) {
            l.d(state, "state");
            ExternalIconModelWrapper.this.moveToState(state);
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalEntryView;", "STATE", "", "resId", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass3 extends m implements Function1<Integer, IExternalEntryView> {
        AnonymousClass3() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }

        public final IExternalEntryView a(int i) {
            return new IExternalEntryView(ExternalIconModelWrapper.this.inflateEntryView(i).getView(), 0L, 2, null);
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "STATE", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass8 extends m implements Function0<ab> {
        AnonymousClass8() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ExternalIconModelWrapper.this.clearCountDown();
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\u0006\u0010\u0007\u001a\u00020\u00052%\u0010\b\u001a!\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\tH\n¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"<anonymous>", "", "STATE", "", "milliseconds", "", "nextState", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "transformer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sec", "", "invoke", "(JLjava/lang/Object;JLkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass9 extends m implements Function4<Long, STATE, Long, Function1<? super Long, ? extends String>, ab> {
        AnonymousClass9() {
            super(4);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue(), obj2, ((Number) ZeusTransformUtils.preCheckCast(obj3, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue(), (Function1) ZeusTransformUtils.preCheckCast(obj4, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(long j, STATE state, long j2, Function1<? super Long, String> function1) {
            ExternalIconModelWrapper.this.startCountDown(j, state, Long.valueOf(j2), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Landroid/animation/Animator;", "STATE", "", "originDelay", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function1<Long, Animator> {
        final /* synthetic */ IconTemplate a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(IconTemplate iconTemplate) {
            super(1);
            this.a = (IconTemplate) ZeusTransformUtils.wrapperContextForParams(iconTemplate, IconTemplate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        }

        public final Animator a(long j) {
            return this.a.getEntryAnimation(j);
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Landroid/animation/Animator;", "STATE", "", "originDelay", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Long, Animator> {
        final /* synthetic */ IExternalIconTemplate a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(IExternalIconTemplate iExternalIconTemplate) {
            super(1);
            this.a = (IExternalIconTemplate) ZeusTransformUtils.wrapperContextForParams(iExternalIconTemplate, IExternalIconTemplate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        }

        public final Animator a(long j) {
            return this.a.getEntryAnimation(j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalIconModelWrapper(IExternalIconModel<STATE> iExternalIconModel) {
        super(iExternalIconModel.getInitialState(), iExternalIconModel.getTypeId());
        l.d(iExternalIconModel, "iExternalIconModel");
        this.a = iExternalIconModel;
        iExternalIconModel.injectCallStub((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass4(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass5(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass6(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass7(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass8(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function4) ZeusTransformUtils.preCheckCast(new AnonymousClass9(), Function4.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "STATE", "", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass4 extends m implements Function0<STATE> {
        AnonymousClass4() {
            super(0);
        }

        public final STATE invoke() {
            return (STATE) ExternalIconModelWrapper.this.getCurrentState();
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "STATE", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass5 extends m implements Function0<Long> {
        AnonymousClass5() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return ExternalIconModelWrapper.this.getCountDownSec();
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "STATE", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass6 extends m implements Function0<Long> {
        AnonymousClass6() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return ExternalIconModelWrapper.this.getCountDownMs();
        }
    }

    /* compiled from: ExternalIconModelWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "STATE", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.c.a$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass7 extends m implements Function0<Observable<Long>> {
        AnonymousClass7() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Observable<Long> invoke() {
            return ExternalIconModelWrapper.this.getCountDownObservable();
        }
    }

    public IconTemplate getViewForState(STATE state) {
        l.d(state, "state");
        IExternalIconTemplate viewForState = this.a.getViewForState(state);
        if (viewForState != null) {
            return (IconTemplate) ZeusTransformUtils.preCheckCast(new IconTemplateWrapper(viewForState.getA(), (Function1) ZeusTransformUtils.preCheckCast(new b(viewForState), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), IconTemplate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public IIconModel.EntryView getEntryViewForState(STATE state, STATE prevState) {
        l.d(state, "state");
        IExternalEntryView entryViewForState = this.a.getEntryViewForState(state, prevState);
        if (entryViewForState != null) {
            return new IIconModel.EntryView(entryViewForState.getView(), entryViewForState.getDisplayDuration(), false, 4, null);
        }
        return null;
    }

    public void applyState(STATE prevState, STATE curState, IconTemplate icon) {
        IconTemplate iconTemplate = (IconTemplate) ZeusTransformUtils.wrapperContextForParams(icon, IconTemplate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(curState, "curState");
        this.a.applyState(prevState, curState, iconTemplate != null ? (IExternalIconTemplate) ZeusTransformUtils.preCheckCast(new IconTemplateExposer(iconTemplate.getA(), (Function1) ZeusTransformUtils.preCheckCast(new a(iconTemplate), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), IExternalIconTemplate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
    }

    public void onClick() {
        this.a.onClick();
    }

    public void onCreate() {
        this.a.onCreate();
    }

    public void onDestroy() {
        this.a.onDestroy();
    }

    public void onEntryEvent(IIconModel.EntryView entryView, IIconModel.EntryEvent event) {
        l.d(entryView, "entryView");
        l.d(event, Api.KEY_V1);
        int i = com.bytedance.android.livesdk.room.iconmodel.b.a[event.ordinal()];
        if (i == 1) {
            this.a.onEntryEvent(entryView.getView(), IExternalEntryEvent.Start);
        } else if (i == 2) {
            this.a.onEntryEvent(entryView.getView(), IExternalEntryEvent.End);
        } else {
            if (i != 3) {
                return;
            }
            this.a.onEntryEvent(entryView.getView(), IExternalEntryEvent.Skip);
        }
    }
}
