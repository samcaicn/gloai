package com.bytedance.ies.xelement.input;

import android.content.Context;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxInputView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputView;", "Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mEditText", "Lcom/bytedance/ies/xelement/input/LynxEditText;", "applyCompatNumberType", "", "createView", "p0", "Landroid/content/Context;", "customConfig", "editText", "Landroid/widget/EditText;", "customInputTypeSetting", "type", "", "customTextAlignSetting", "", "align", "setIsPassword", "isPassword", "", "Companion", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInputView extends LynxBaseInputView {
    public static final a b = new a(null);
    private LynxEditText c;

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public int d(int i) {
        return 16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxInputView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxInputView.<init>(com.lynx.tasm.behavior.j):void");
    }

    public static final /* synthetic */ LynxEditText a(LynxInputView lynxInputView) {
        LynxEditText lynxEditText = lynxInputView.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        return lynxEditText;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.widget.EditText] */
    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ EditText createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputView$Companion;", "", "()V", "EVENT_BIND_CONFIRM", "", "TYPE_DIGIT", "TYPE_EMAIL", "TYPE_NUMBER", "TYPE_PASSWORD", "TYPE_TEL", "TYPE_TEXT", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public LynxEditText a(Context context) {
        LynxEditText a2 = super.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = a2;
        if (a2 == null) {
            l.c("mEditText");
        }
        a2.setOnEditorActionListener((TextView.OnEditorActionListener) ZeusTransformUtils.preCheckCast(new b(), TextView.OnEditorActionListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a2.setOnTouchListener(null);
        a2.setImeOptions(6);
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        return lynxEditText;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onEditorAction", "com/bytedance/ies/xelement/input/LynxInputView$createView$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6 && i != 2 && i != 3 && i != 4 && i != 5 && i != 0) {
                return false;
            }
            if (LynxInputView.this.getN()) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxInputView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxInputView.this.getSign(), "confirm");
                Editable text = LynxInputView.a(LynxInputView.this).getText();
                cVar.a("value", text != null ? text.toString() : null);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (i == 5) {
                return false;
            }
            LynxInputView.this.r();
            return true;
        }
    }

    @LynxProp(defaultBoolean = false, name = "password")
    public final void setIsPassword(boolean isPassword) {
        if (isPassword) {
            LynxEditText lynxEditText = this.c;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            int selectionStart = lynxEditText.getSelectionStart();
            LynxEditText lynxEditText2 = this.c;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            lynxEditText2.setInputType(RoomErrorKt.ERROR_CODE_TEEN_MODE);
            LynxEditText lynxEditText3 = this.c;
            if (lynxEditText3 == null) {
                l.c("mEditText");
            }
            lynxEditText3.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(PasswordTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LynxEditText lynxEditText4 = this.c;
            if (lynxEditText4 == null) {
                l.c("mEditText");
            }
            lynxEditText4.setSelection(selectionStart);
            return;
        }
        LynxEditText lynxEditText5 = this.c;
        if (lynxEditText5 == null) {
            l.c("mEditText");
        }
        int selectionStart2 = lynxEditText5.getSelectionStart();
        LynxEditText lynxEditText6 = this.c;
        if (lynxEditText6 == null) {
            l.c("mEditText");
        }
        lynxEditText6.setInputType(getB());
        LynxEditText lynxEditText7 = this.c;
        if (lynxEditText7 == null) {
            l.c("mEditText");
        }
        lynxEditText7.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(SingleLineTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LynxEditText lynxEditText8 = this.c;
        if (lynxEditText8 == null) {
            l.c("mEditText");
        }
        lynxEditText8.setSelection(selectionStart2);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void a(EditText editText) {
        l.d(editText, "editText");
        editText.setLines(1);
        editText.setSingleLine(true);
        editText.setHorizontallyScrolling(true);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void a(EditText editText, String str) {
        l.d(editText, "editText");
        if (str != null) {
            switch (str.hashCode()) {
                case -1034364087:
                    if (str.equals("number")) {
                        if (getG()) {
                            editText.setInputType(2);
                            break;
                        } else {
                            editText.setInputType(12290);
                            break;
                        }
                    }
                    break;
                case 114715:
                    if (str.equals("tel")) {
                        editText.setInputType(3);
                        break;
                    }
                    break;
                case 3556653:
                    if (str.equals(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)) {
                        editText.setInputType(1);
                        break;
                    }
                    break;
                case 95582509:
                    if (str.equals("digit")) {
                        editText.setInputType(8194);
                        break;
                    }
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        editText.setInputType(32);
                        break;
                    }
                    break;
                case 1216985755:
                    if (str.equals("password")) {
                        editText.setInputType(RoomErrorKt.ERROR_CODE_TEEN_MODE);
                        break;
                    }
                    break;
            }
        }
        c(editText.getInputType());
        int selectionStart = editText.getSelectionStart();
        if (!l.a(str, "password")) {
            editText.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(SingleLineTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            editText.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(PasswordTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        editText.setSelection(selectionStart);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void u() {
        if (getG()) {
            LynxEditText lynxEditText = this.c;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            if (lynxEditText.getInputType() == 12290) {
                LynxEditText lynxEditText2 = this.c;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setInputType(2);
                return;
            }
            return;
        }
        LynxEditText lynxEditText3 = this.c;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        if (lynxEditText3.getInputType() == 2) {
            LynxEditText lynxEditText4 = this.c;
            if (lynxEditText4 == null) {
                l.c("mEditText");
            }
            lynxEditText4.setInputType(12290);
        }
    }
}
