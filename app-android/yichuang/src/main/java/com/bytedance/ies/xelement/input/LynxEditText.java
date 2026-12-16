package com.bytedance.ies.xelement.input;

import android.util.Log;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.input.LynxInputConnectionWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxEditText.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0002#$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J\u0006\u0010\u001c\u001a\u00020\u0012J\u0006\u0010\u001d\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0010R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "inputConnection", "Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper;", "isEditTextHasBeenServed", "", "mCopyListener", "Lcom/bytedance/ies/xelement/input/LynxEditText$CopyListener;", "init", "", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onTextContextMenuItem", "id", "onTouchEvent", Api.KEY_V1, "Landroid/view/MotionEvent;", "removeBackSpaceListener", "removeCopyListener", "setBackSpaceListener", "backSpaceListener", "Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper$BackspaceListener;", "setCopyListener", "copyListener", "Companion", "CopyListener", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxEditText extends AppCompatEditText {
    public static final a a = new a(null);
    private LynxInputConnectionWrapper b;
    private b c;
    private boolean d;

    /* compiled from: LynxEditText.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxEditText$CopyListener;", "", "onCopy", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.input.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        boolean a();
    }

    /* compiled from: LynxEditText.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxEditText$Companion;", "", "()V", "TAG", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.input.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxEditText(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxEditText.<init>(android.content.Context):void");
    }

    private final void d() {
        LynxInputConnectionWrapper lynxInputConnectionWrapper = new LynxInputConnectionWrapper(null, true);
        this.b = lynxInputConnectionWrapper;
        if (lynxInputConnectionWrapper == null) {
            Log.w("LynxEditText", "InputConnection failed to initialize");
            return;
        }
        if (lynxInputConnectionWrapper == null) {
            l.a();
        }
        lynxInputConnectionWrapper.a(this);
    }

    public final LynxInputConnectionWrapper a() {
        if (!this.d) {
            Log.w("LynxEditText", "InputConnection has not been initialized yet ");
            return null;
        }
        return this.b;
    }

    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(outAttrs);
        if (onCreateInputConnection != null) {
            try {
                LynxInputConnectionWrapper lynxInputConnectionWrapper = this.b;
                if (lynxInputConnectionWrapper != null) {
                    lynxInputConnectionWrapper.setTarget(onCreateInputConnection);
                }
                this.d = true;
                return (InputConnection) ZeusTransformUtils.preCheckCast(this.b, InputConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (SecurityException unused) {
            }
        }
        return null;
    }

    public final void setBackSpaceListener(LynxInputConnectionWrapper.a aVar) {
        LynxInputConnectionWrapper.a aVar2 = (LynxInputConnectionWrapper.a) ZeusTransformUtils.wrapperContextForParams(aVar, LynxInputConnectionWrapper.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxInputConnectionWrapper lynxInputConnectionWrapper = this.b;
        if (lynxInputConnectionWrapper != null) {
            lynxInputConnectionWrapper.a(aVar2);
        }
    }

    public final void b() {
        LynxInputConnectionWrapper lynxInputConnectionWrapper = this.b;
        if (lynxInputConnectionWrapper != null) {
            lynxInputConnectionWrapper.a();
        }
    }

    public final void setCopyListener(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bVar2, "copyListener");
        this.c = bVar2;
    }

    public final void c() {
        this.c = (b) ZeusTransformUtils.preCheckCast((Object) null, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean onTextContextMenuItem(int id) {
        if (id == 16908321) {
            b bVar = this.c;
            if (bVar == null) {
                return super.onTextContextMenuItem(id);
            }
            if (bVar == null) {
                l.a();
            }
            return bVar.a();
        }
        return super.onTextContextMenuItem(id);
    }

    public boolean onTouchEvent(MotionEvent event) {
        try {
            return super.onTouchEvent(event);
        } catch (IndexOutOfBoundsException unused) {
            return true;
        }
    }
}
