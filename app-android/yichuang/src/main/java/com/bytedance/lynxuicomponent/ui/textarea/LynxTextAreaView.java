package com.bytedance.lynxuicomponent.ui.textarea;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.text.style.AbsoluteSizeSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.utils.ColorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LynxTextAreaView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\u001a\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0012H\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001dH\u0016J\b\u0010&\u001a\u00020\u001dH\u0002J\u0012\u0010'\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0014H\u0007J\u0018\u0010*\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0012H\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0007H\u0007J\u001e\u0010.\u001a\u00020\u001d2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u000200\u0018\u00010/H\u0016J\u0010\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0007H\u0007J\u0010\u00103\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u0012H\u0007J\u0010\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u000206H\u0007J\u0012\u00107\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u00108\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0007J\u0010\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u0007H\u0007J\u0012\u0010<\u001a\u00020\u001d2\b\u0010=\u001a\u0004\u0018\u00010>H\u0007J\u0010\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020AH\u0007J\u0012\u0010B\u001a\u00020\u001d2\b\u0010C\u001a\u0004\u0018\u00010\u0014H\u0007J\u0010\u0010D\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u0012H\u0007J\u0010\u0010E\u001a\u00020\u001d2\u0006\u0010F\u001a\u000206H\u0007J\b\u0010G\u001a\u00020\u001dH\u0002J\u0018\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0012H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView;", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "Landroid/widget/EditText;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "detached", "", "mEditText", "mInitFocus", "Ljava/lang/Boolean;", "mIsBindBlur", "mIsBindConfirm", "mIsBindFocus", "mIsBindInput", "mIsChangeFromLynx", "mIsFocus", "mMaxLengthValue", "", "mPlaceHolder", "", "mPlaceHolderTextSize", "Ljava/lang/Integer;", "mValueQueue", "", "createView", "p0", "Landroid/content/Context;", "customConfig", "", "editText", "customInputTypeSetting", "type", "getDrawable", "Landroid/graphics/drawable/Drawable;", "id", "hideKeyBoard", "layout", "resetPlaceHolder", "setConfirmType", "setCursorColor", "color", "setCursorDrawableColor", "Landroid/widget/TextView;", "setDisable", "disabled", "setEvents", "", "Lcom/lynx/tasm/event/EventsListener;", "setFocus", "isFocused", "setFontColor", "setFontTextSize", "fontSize", "", "setInputType", "setInputValue", "value", "setIsPassword", "isPassword", "setMaxLength", "maxLength", "Lcom/lynx/react/bridge/Dynamic;", "setPlaceHolderStyle", "map", "Lcom/lynx/react/bridge/ReadableMap;", "setPlaceholder", "placeHolder", "setPlaceholderColor", "setPlaceholderTextSize", "size", "showKeyBoard", "tintDrawable", "drawable", "Companion", "lynxuicomponent_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTextAreaView extends LynxUI<EditText> {
    public static final a a = new a(null);
    private EditText b;
    private int c;
    private String d;
    private Integer e;
    private Boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private List<String> n;

    public void a(EditText editText, String str) {
        l.d(editText, "editText");
    }

    public static final /* synthetic */ EditText k(LynxTextAreaView lynxTextAreaView) {
        EditText editText = lynxTextAreaView.b;
        if (editText == null) {
            l.c("mEditText");
        }
        return editText;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.widget.EditText] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ EditText createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView$Companion;", "", "()V", "CONFIRM_TYPE_DONE", "", "CONFIRM_TYPE_GO", "CONFIRM_TYPE_NEXT", "CONFIRM_TYPE_SEARCH", "CONFIRM_TYPE_SEND", "DEFAULT_MAX_LENGTH", "", "EVENT_BIND_BLUR", "EVENT_BIND_CONFIRM", "EVENT_BIND_FOCUS", "EVENT_BIND_INPUT", "TYPE_DIGIT", "TYPE_NUMBER", "TYPE_PASSWORD", "TYPE_TEXT", "lynxuicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0014¨\u0006\u0005"}, d2 = {"com/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView$createView$1", "Landroid/widget/EditText;", "onAttachedToWindow", "", "onDetachedFromWindow", "lynxuicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends EditText {
        final /* synthetic */ LynxTextAreaView a;
        final /* synthetic */ Context b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        e(com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView r3, android.content.Context r4, android.content.Context r5) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                r2.a = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.b = r3
                r2.<init>(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView.e.<init>(com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView, android.content.Context, android.content.Context):void");
        }

        @Override // android.widget.TextView, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.a.h = false;
            if (this.a.g) {
                requestFocus();
            }
        }

        @Override // android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.a.h = true;
            LynxTextAreaView lynxTextAreaView = this.a;
            Boolean bool = lynxTextAreaView.f;
            lynxTextAreaView.g = bool != null ? bool.booleanValue() : false;
        }
    }

    public EditText a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(new e(this, context2, context2), EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = editText;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setFilters(new InputFilter[]{(InputFilter) ZeusTransformUtils.preCheckCast(new InputFilter.LengthFilter(IDegradeManager.BUSINESS_BASIC_PULL), InputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)});
        editText.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new b(), TextWatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        editText.setOnFocusChangeListener((View.OnFocusChangeListener) ZeusTransformUtils.preCheckCast(new c(editText, this), View.OnFocusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        editText.setOnEditorActionListener((TextView.OnEditorActionListener) ZeusTransformUtils.preCheckCast(new d(editText, this), TextView.OnEditorActionListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        editText.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        editText.setImeOptions(1);
        EditText editText2 = this.b;
        if (editText2 == null) {
            l.c("mEditText");
        }
        a(editText2);
        EditText editText3 = this.b;
        if (editText3 == null) {
            l.c("mEditText");
        }
        return editText3;
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e¸\u0006\u0000"}, d2 = {"com/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView$createView$2$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "lynxuicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (LynxTextAreaView.this.i && !LynxTextAreaView.this.m && editable != null) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxTextAreaView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxTextAreaView.this.getSign(), "input");
                cVar.a("value", editable.toString());
                cVar.a("cursor", Integer.valueOf(editable.toString().length()));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LynxTextAreaView.this.n.add(editable.toString());
            }
            if (LynxTextAreaView.this.m) {
                LynxTextAreaView.this.m = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "hasFocus", "", "onFocusChange", "com/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView$createView$2$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnFocusChangeListener {
        final /* synthetic */ EditText a;
        final /* synthetic */ LynxTextAreaView b;

        c(EditText editText, LynxTextAreaView lynxTextAreaView) {
            this.a = editText;
            this.b = lynxTextAreaView;
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                this.b.b();
                if (this.b.j) {
                    j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(jVar, "lynxContext");
                    com.lynx.tasm.c j = jVar.j();
                    com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.b.getSign(), "focus");
                    Editable text = this.a.getText();
                    cVar.a("value", text != null ? text.toString() : null);
                    j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                }
                return;
            }
            this.b.c();
            if (this.b.k) {
                j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar2, "lynxContext");
                com.lynx.tasm.c j2 = jVar2.j();
                com.lynx.tasm.b.c cVar2 = new com.lynx.tasm.b.c(this.b.getSign(), "blur");
                Editable text2 = this.a.getText();
                cVar2.a("value", text2 != null ? text2.toString() : null);
                j2.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar2, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onEditorAction", "com/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView$createView$2$3"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements TextView.OnEditorActionListener {
        final /* synthetic */ EditText a;
        final /* synthetic */ LynxTextAreaView b;

        d(EditText editText, LynxTextAreaView lynxTextAreaView) {
            this.a = editText;
            this.b = lynxTextAreaView;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6 && i != 2 && i != 3 && i != 4 && i != 5) {
                return false;
            }
            if (this.b.l) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.b.getSign(), "confirm");
                Editable text = this.a.getText();
                cVar.a("value", text != null ? text.toString() : null);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (i == 5) {
                return false;
            }
            this.b.c();
            return true;
        }
    }

    public void a(EditText editText) {
        l.d(editText, "editText");
        editText.setHorizontallyScrolling(false);
        editText.setSingleLine(false);
        editText.setGravity(48);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> p0) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(p0, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        if (map != null) {
            this.k = map.containsKey("blur");
            this.l = map.containsKey("confirm");
            this.j = map.containsKey("focus");
            this.i = map.containsKey("input");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setPadding(this.mBorderLeftWidth + this.mPaddingLeft, this.mBorderTopWidth + this.mPaddingTop, this.mBorderRightWidth + this.mPaddingRight, this.mBorderBottomWidth + this.mPaddingBottom);
    }

    @LynxProp(name = "color")
    public final void setFontColor(int color) {
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setTextColor(color);
    }

    @LynxProp(name = "caret-color")
    public final void setCursorColor(String color) {
        if (color != null) {
            EditText editText = this.b;
            if (editText == null) {
                l.c("mEditText");
            }
            a((TextView) ZeusTransformUtils.preCheckCast(editText, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ColorUtils.a(color));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:20:0x0012, B:8:0x0025, B:10:0x0057, B:12:0x0061, B:15:0x006e, B:18:0x0021), top: B:19:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0021 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:20:0x0012, B:8:0x0025, B:10:0x0057, B:12:0x0061, B:15:0x006e, B:18:0x0021), top: B:19:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.widget.TextView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com.byted.broadcast.lite"
            r1 = 1
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.String r3 = "mEditor"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Throwable -> Lf
            r2.setAccessible(r1)     // Catch: java.lang.Throwable -> Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L1b
            java.lang.Object r3 = r2.get(r7)     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L1b
            goto L1c
        L19:
            r7 = move-exception
            goto L84
        L1b:
            r3 = r7
        L1c:
            if (r2 != 0) goto L21
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            goto L25
        L21:
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L19
        L25:
            java.lang.Class<android.widget.TextView> r4 = android.widget.TextView.class
            java.lang.String r5 = "mCursorDrawableRes"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch: java.lang.Throwable -> L19
            r4.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            int r7 = r4.getInt(r7)     // Catch: java.lang.Throwable -> L19
            com.lynx.tasm.behavior.j r4 = r6.getLynxContext()     // Catch: java.lang.Throwable -> L19
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r0)     // Catch: java.lang.Throwable -> L19
            java.lang.Class<com.lynx.tasm.behavior.j> r5 = com.lynx.tasm.behavior.j.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> L19
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4     // Catch: java.lang.Throwable -> L19
            java.lang.String r5 = "lynxContext"
            kotlin.jvm.internal.l.b(r4, r5)     // Catch: java.lang.Throwable -> L19
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> L19
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L19
            android.graphics.drawable.Drawable r7 = r6.a(r0, r7)     // Catch: java.lang.Throwable -> L19
            if (r7 == 0) goto L83
            android.graphics.drawable.Drawable r7 = r6.a(r7, r8)     // Catch: java.lang.Throwable -> L19
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L19
            r0 = 28
            if (r8 < r0) goto L6e
            java.lang.String r8 = "mDrawableForCursor"
            java.lang.reflect.Field r8 = r2.getDeclaredField(r8)     // Catch: java.lang.Throwable -> L19
            r8.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            r8.set(r3, r7)     // Catch: java.lang.Throwable -> L19
            goto L87
        L6e:
            java.lang.String r8 = "mCursorDrawable"
            java.lang.reflect.Field r8 = r2.getDeclaredField(r8)     // Catch: java.lang.Throwable -> L19
            r8.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            r0 = 2
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r0]     // Catch: java.lang.Throwable -> L19
            r2 = 0
            r0[r2] = r7     // Catch: java.lang.Throwable -> L19
            r0[r1] = r7     // Catch: java.lang.Throwable -> L19
            r8.set(r3, r0)     // Catch: java.lang.Throwable -> L19
            goto L87
        L83:
            return
        L84:
            r7.printStackTrace()
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView.a(android.widget.TextView, int):void");
    }

    private final Drawable a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 21) {
            return context2.getDrawable(i);
        }
        return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(i);
    }

    private final Drawable a(Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i);
        } else {
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }

    @LynxProp(name = "font-size")
    public final void setFontTextSize(float fontSize) {
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setTextSize(0, fontSize);
    }

    @LynxProp(name = "value")
    public final void setInputValue(String value) {
        if (this.n.size() > 0) {
            if (l.a(value, (String) ZeusTransformUtils.preCheckCast(this.n.remove(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return;
            } else {
                this.n.clear();
            }
        }
        this.m = true;
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(value, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        EditText editText2 = this.b;
        if (editText2 == null) {
            l.c("mEditText");
        }
        Editable text = editText2.getText();
        if (text != null) {
            EditText editText3 = this.b;
            if (editText3 == null) {
                l.c("mEditText");
            }
            editText3.setSelection(text.toString().length());
        }
    }

    @LynxProp(name = "disabled")
    public final void setDisable(boolean disabled) {
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setEnabled(!disabled);
    }

    @LynxProp(name = "maxlength")
    public final void setMaxLength(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        ReadableType type = aVar2.getType();
        if (type != null) {
            int i = com.bytedance.lynxuicomponent.ui.textarea.a.a[type.ordinal()];
            if (i == 1) {
                String f2 = aVar2.f();
                l.b(f2, "maxLength.asString()");
                this.c = Integer.parseInt(f2);
            } else if (i == 2) {
                this.c = aVar2.d();
            } else if (i == 3) {
                this.c = aVar2.d();
            }
        }
        if (this.c < 0) {
            this.c = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setFilters(new InputFilter[]{(InputFilter) ZeusTransformUtils.preCheckCast(new InputFilter.LengthFilter(this.c), InputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)});
    }

    @LynxProp(name = "type")
    public final void setInputType(String type) {
        if (type == null) {
            return;
        }
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        a(editText, type);
    }

    @LynxProp(name = "password")
    public final void setIsPassword(boolean isPassword) {
        if (isPassword) {
            EditText editText = this.b;
            if (editText == null) {
                l.c("mEditText");
            }
            editText.setInputType(RoomErrorKt.ERROR_CODE_TEEN_MODE);
            EditText editText2 = this.b;
            if (editText2 == null) {
                l.c("mEditText");
            }
            editText2.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(PasswordTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @LynxProp(name = "focus")
    public final void setFocus(boolean isFocused) {
        if (this.h) {
            return;
        }
        this.g = isFocused;
        if (isFocused) {
            EditText editText = this.b;
            if (editText == null) {
                l.c("mEditText");
            }
            editText.requestFocus();
        } else {
            EditText editText2 = this.b;
            if (editText2 == null) {
                l.c("mEditText");
            }
            editText2.clearFocus();
            if (this.f != null) {
                c();
            }
        }
        if (this.f == null) {
            this.f = Boolean.valueOf(isFocused);
        }
    }

    @LynxProp(name = "placeholder-style")
    public final void setPlaceHolderStyle(ReadableMap map) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(map, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, "map");
        if (readableMap.hasKey("color")) {
            setPlaceholderColor(readableMap.getInt("color"));
        }
        if (readableMap.hasKey("font-size")) {
            setPlaceholderTextSize((float) readableMap.getDouble("font-size"));
        }
    }

    @LynxProp(name = "placeholder-color")
    public final void setPlaceholderColor(int color) {
        EditText editText = this.b;
        if (editText == null) {
            l.c("mEditText");
        }
        editText.setHintTextColor(color);
    }

    @LynxProp(name = "placeholder-font-size")
    public final void setPlaceholderTextSize(float size) {
        this.e = Integer.valueOf((int) size);
        a();
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String placeHolder) {
        this.d = placeHolder;
        a();
    }

    @LynxProp(name = "confirm-type")
    public final void setConfirmType(String type) {
        if (type != null) {
            switch (type.hashCode()) {
                case -906336856:
                    if (type.equals("search")) {
                        EditText editText = this.b;
                        if (editText == null) {
                            l.c("mEditText");
                        }
                        editText.setImeOptions(3);
                        return;
                    }
                    return;
                case 3304:
                    if (type.equals("go")) {
                        EditText editText2 = this.b;
                        if (editText2 == null) {
                            l.c("mEditText");
                        }
                        editText2.setImeOptions(2);
                        return;
                    }
                    return;
                case 3089282:
                    if (type.equals("done")) {
                        EditText editText3 = this.b;
                        if (editText3 == null) {
                            l.c("mEditText");
                        }
                        editText3.setImeOptions(6);
                        return;
                    }
                    return;
                case 3377907:
                    if (type.equals("next")) {
                        EditText editText4 = this.b;
                        if (editText4 == null) {
                            l.c("mEditText");
                        }
                        editText4.setImeOptions(5);
                        return;
                    }
                    return;
                case 3526536:
                    if (type.equals("send")) {
                        EditText editText5 = this.b;
                        if (editText5 == null) {
                            l.c("mEditText");
                        }
                        editText5.setImeOptions(4);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private final void a() {
        String str = this.d;
        if (str != null) {
            if (this.e == null) {
                EditText editText = this.b;
                if (editText == null) {
                    l.c("mEditText");
                }
                editText.setHint((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Integer num = this.e;
            if (num != null) {
                spannableString.setSpan(new AbsoluteSizeSpan(num.intValue(), false), 0, spannableString.length(), 33);
                EditText editText2 = this.b;
                if (editText2 == null) {
                    l.c("mEditText");
                }
                editText2.setHint((CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            EditText editText = this.b;
            if (editText == null) {
                l.c("mEditText");
            }
            editText.post((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object systemService = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxTextAreaView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("input_method");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showSoftInput((View) ZeusTransformUtils.preCheckCast(LynxTextAreaView.k(LynxTextAreaView.this), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            Object systemService = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("input_method");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            EditText editText = this.b;
            if (editText == null) {
                l.c("mEditText");
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }
}
