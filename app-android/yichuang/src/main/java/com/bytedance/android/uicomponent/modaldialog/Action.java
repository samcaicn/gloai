package com.bytedance.android.uicomponent.modaldialog;

import android.graphics.Typeface;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: Action.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/Action;", "", "()V", "actionName", "", "getActionName", "()Ljava/lang/String;", "setActionName", "(Ljava/lang/String;)V", "forceNoBackGround", "", "getForceNoBackGround", "()Ljava/lang/Boolean;", "setForceNoBackGround", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "forceTypeface", "Landroid/graphics/Typeface;", "getForceTypeface", "()Landroid/graphics/Typeface;", "setForceTypeface", "(Landroid/graphics/Typeface;)V", "isAutoDismissOnClickForVertical", "()Z", "setAutoDismissOnClickForVertical", "(Z)V", "listener", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "getListener", "()Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "setListener", "(Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;)V", "ActionListener", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.modaldialog.Action, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Action {
    private String a;
    private a b;
    private boolean c = true;
    private Typeface d;

    /* compiled from: Action.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void onAction(CommonAlertDialog commonAlertDialog);
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void a(String str) {
        this.a = str;
    }

    public final void a(a aVar) {
        this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: b, reason: from getter */
    public final a getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final Typeface getD() {
        return this.d;
    }
}
