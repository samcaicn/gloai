package com.bytedance.ies.xelement.input;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxInputConnectionWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001 B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u001a\u0010\u001f\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper;", "Landroid/view/inputmethod/InputConnectionWrapper;", "target", "Landroid/view/inputmethod/InputConnection;", "mutable", "", "(Landroid/view/inputmethod/InputConnection;Z)V", "mBackspaceListener", "Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper$BackspaceListener;", "mEditTextRelated", "Lcom/bytedance/ies/xelement/input/LynxEditText;", "bindEditText", "", "editText", "commitText", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "", "newCursorPosition", "", "deleteSurroundingText", "beforeLength", "afterLength", "removeBackspaceListener", "sendKeyEvent", Api.KEY_V1, "Landroid/view/KeyEvent;", "setBackspaceListener", "backspaceListener", "setComposingRegion", "start", "end", "setComposingText", "BackspaceListener", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxInputConnectionWrapper extends InputConnectionWrapper {
    private a a;
    private LynxEditText b;

    /* compiled from: LynxInputConnectionWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper$BackspaceListener;", "", "onBackspace", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.input.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        boolean a();
    }

    public LynxInputConnectionWrapper(InputConnection inputConnection, boolean z) {
        super((InputConnection) ZeusTransformUtils.wrapperContextForParams(inputConnection, InputConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    public final void a(LynxEditText lynxEditText) {
        l.d(lynxEditText, "editText");
        this.b = lynxEditText;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        a aVar;
        if (beforeLength == 1 && afterLength == 0 && (aVar = this.a) != null) {
            if (aVar == null) {
                l.a();
            }
            if (aVar.a()) {
                return true;
            }
        }
        return super.deleteSurroundingText(beforeLength, afterLength);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence text, int newCursorPosition) {
        return super.commitText((CharSequence) ZeusTransformUtils.wrapperContextForParams(text, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), newCursorPosition);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence text, int newCursorPosition) {
        return super.setComposingText((CharSequence) ZeusTransformUtils.wrapperContextForParams(text, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), newCursorPosition);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int start, int end) {
        return super.setComposingRegion(start, end);
    }

    public final void a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a() {
        this.a = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent event) {
        a aVar;
        l.d(event, Api.KEY_V1);
        if (event.getKeyCode() == 67 && event.getAction() == 0 && (aVar = this.a) != null) {
            if (aVar == null) {
                l.a();
            }
            if (aVar.a()) {
                return true;
            }
        }
        return super.sendKeyEvent(event);
    }
}
