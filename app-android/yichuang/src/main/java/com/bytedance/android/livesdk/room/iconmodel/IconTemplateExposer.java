package com.bytedance.android.livesdk.room.iconmodel;

import android.animation.Animator;
import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconTemplate;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ExternalIconModelWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/room/iconmodel/IconTemplateExposer;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconTemplate;", "view", "Landroid/view/View;", "animatorFun", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "originDelay", "Landroid/animation/Animator;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "getView", "()Landroid/view/View;", "getEntryAnimation", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class IconTemplateExposer implements IExternalIconTemplate {
    private final View a;
    private final Function1<Long, Animator> b;

    public IconTemplateExposer(View view, Function1<? super Long, ? extends Animator> function1) {
        Function1<Long, Animator> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(view, "view");
        l.d(function12, "animatorFun");
        this.a = view;
        this.b = function12;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconTemplate
    /* renamed from: getView, reason: from getter */
    public View getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconTemplate
    public Animator getEntryAnimation(long originDelay) {
        return (Animator) ZeusTransformUtils.preCheckCast(this.b.invoke(Long.valueOf(originDelay)), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
