package com.bytedance.ies.xelement.input;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.ies.xelement.input.LynxEditText;
import com.bytedance.ies.xelement.input.LynxInputConnectionWrapper;
import com.bytedance.ies.xelement.input.emojispan.LynxEmojiDeleteHelper;
import com.bytedance.ies.xelement.input.mentionspan.LynxMentionDeleteHelper;
import com.bytedance.ies.xelement.input.mentionspan.LynxMentionSpan;
import com.bytedance.ies.xelement.input.mentionspan.NoCopySpanEditableFactory;
import com.bytedance.ies.xelement.input.mentionspan.SelectionSpanWatcher;
import com.bytedance.ies.xelement.text.emoji.DummyEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiResHelper;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiSpan;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: LynxTextAreaView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 P2\u00020\u0001:\u0001PB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0007J\u0010\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020\u0006H\u0002J\u0012\u0010-\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u000201H\u0016J\u001a\u00102\u001a\u00020&2\u0006\u00100\u001a\u0002012\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u001c\u00105\u001a\u000206\"\u0004\b\u0000\u001072\f\u00108\u001a\b\u0012\u0004\u0012\u0002H709H\u0002J\u0006\u0010:\u001a\u00020\u0006J\u0012\u0010;\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010*H\u0007J\b\u0010<\u001a\u00020&H\u0016J\b\u0010=\u001a\u00020&H\u0014J\b\u0010>\u001a\u00020&H\u0007J\u001c\u0010?\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0017J\u001e\u0010@\u001a\u00020&2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020B\u0018\u00010AH\u0016J\u0012\u0010C\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u000104H\u0007J\u0010\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020\u0006H\u0007J\u0018\u0010G\u001a\u00020H2\u0006\u0010'\u001a\u00020(2\u0006\u0010I\u001a\u00020HH\u0002J\u0012\u0010J\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u000104H\u0007J\u0012\u0010K\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u000104H\u0007J\b\u0010L\u001a\u00020\u0014H\u0002J\b\u0010M\u001a\u00020&H\u0002J\b\u0010N\u001a\u00020&H\u0002J\b\u0010O\u001a\u00020&H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u000e0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxTextAreaView;", "Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "FLAG_RICHTYPE_LINK_EMOJI", "", "FLAG_RICHTYPE_MENTION", "FLAG_RICHTYPE_NONE", "adapterProvider", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "Lcom/bytedance/ies/xelement/text/emoji/ILynxEmojiAdapter;", "getAdapterProvider", "()Lkotlin/jvm/functions/Function1;", "setAdapterProvider", "(Lkotlin/jvm/functions/Function1;)V", "mAutoHeightInputNeedSmartScroll", "", "mClipboardManager", "Landroid/content/ClipboardManager;", "mEditText", "Lcom/bytedance/ies/xelement/input/LynxEditText;", "mInitEmoji", "getMInitEmoji", "()Z", "setMInitEmoji", "(Z)V", "mIsBindMention", "mNeedUpdatePlaceholderHeightAfterHasSize", "mPlaceHolderHeight", "mRichTextDeleteHelper", "", "Lcom/bytedance/ies/xelement/input/RichTypeDeleteHelper;", "mRichType", "addMention", "", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "changeSize", "h", "createView", "p0", "customConfig", "editText", "Landroid/widget/EditText;", "customInputTypeSetting", "type", "", "getSpansInfo", "Lcom/lynx/react/bridge/JavaOnlyArray;", "T", "spanType", "Ljava/lang/Class;", "getTextHeight", "getTextInfo", "layout", "resetPlaceHolder", "resetSelectionMenu", "sendDelEvent", "setEvents", "", "Lcom/lynx/tasm/event/EventsListener;", "setMaxHeight", "value", "setMaxLines", "maxLines", "setMentionStyle", "Landroid/text/Spannable;", "span", "setMinHeight", "setRichType", "supportAutoHeight", "transEmoji", "updatePlaceholderHeight", "updateSizeIfNeeded", "Companion", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTextAreaView extends LynxBaseInputView {
    public static final a b = new a(null);
    private static Field p;
    private static Field q;
    private LynxEditText c;
    private boolean d;
    private int e;
    private ClipboardManager f;
    private boolean g;
    private final List<RichTypeDeleteHelper> h;
    private final int i;
    private final int j;
    private final int k;
    private boolean l;
    private int m;
    private boolean n;
    private Function1<? super Context, ? extends ILynxEmojiAdapter> o;

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void a(EditText editText, String str) {
        l.d(editText, "editText");
    }

    @LynxUIMethod
    public final void resetSelectionMenu() {
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/xelement/text/emoji/DummyEmojiAdapter;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Context, DummyEmojiAdapter> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final DummyEmojiAdapter a(Context context) {
            l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
            return new DummyEmojiAdapter();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxTextAreaView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            java.util.List r3 = (java.util.List) r3
            r2.h = r3
            r3 = 1
            r2.i = r3
            r3 = 16
            r2.j = r3
            com.bytedance.ies.xelement.input.LynxTextAreaView$b r3 = com.bytedance.ies.xelement.input.LynxTextAreaView.b.a
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.o = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxTextAreaView.<init>(com.lynx.tasm.behavior.j):void");
    }

    public static final /* synthetic */ LynxEditText e(LynxTextAreaView lynxTextAreaView) {
        LynxEditText lynxEditText = lynxTextAreaView.c;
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

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxTextAreaView$Companion;", "", "()V", "DEFAULT_MAX_LINES", "", "DEFAULT_MENTION_EXTRASPACE", "", "DEFAULT_MIN_LINES", "EVENT_BIND_CONFIRM", "EVENT_BIND_LINE", "EVENT_BIND_MENTION", "RICH_TYPE_LINK_EMOJI", "RICH_TYPE_MENTION", "RICH_TYPE_NONE", "TAG", "sHintField", "Ljava/lang/reflect/Field;", "sLayoutField", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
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
        a2.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new c(a2, this), TextWatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a2.setOnEditorActionListener((TextView.OnEditorActionListener) ZeusTransformUtils.preCheckCast(new d(a2, this), TextView.OnEditorActionListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        a((EditText) ZeusTransformUtils.preCheckCast(lynxEditText, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LynxEditText lynxEditText2 = this.c;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        return lynxEditText2;
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/input/LynxTextAreaView$createView$1$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements TextWatcher {
        final /* synthetic */ LynxEditText a;
        final /* synthetic */ LynxTextAreaView b;

        c(LynxEditText lynxEditText, LynxTextAreaView lynxTextAreaView) {
            this.a = lynxEditText;
            this.b = lynxTextAreaView;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Object obj;
            if (this.b.getP() || after == 0) {
                return;
            }
            Object obj2 = null;
            if (com.lynx.a.a.a() && (this.b.e & this.b.j) == this.b.j) {
                int i = start + count;
                Object[] spans = this.a.getEditableText().getSpans(start, i, LynxEmojiSpan.class);
                l.b(spans, "editableText.getSpans(st…ynxEmojiSpan::class.java)");
                int length = spans.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        obj = null;
                        break;
                    }
                    obj = spans[i2];
                    LynxEmojiSpan lynxEmojiSpan = (LynxEmojiSpan) ZeusTransformUtils.preCheckCast(obj, LynxEmojiSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (this.a.getEditableText().getSpanStart(lynxEmojiSpan) == start && this.a.getEditableText().getSpanEnd(lynxEmojiSpan) == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
                LynxEmojiSpan lynxEmojiSpan2 = (LynxEmojiSpan) ZeusTransformUtils.preCheckCast(obj, LynxEmojiSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxEmojiSpan2 != null) {
                    this.a.getEditableText().removeSpan(lynxEmojiSpan2);
                }
            }
            if ((this.b.e & this.b.i) == this.b.i) {
                int i3 = count + start;
                Object[] spans2 = this.a.getEditableText().getSpans(start, i3, LynxMentionSpan.class);
                l.b(spans2, "editableText.getSpans(st…xMentionSpan::class.java)");
                int length2 = spans2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        break;
                    }
                    Object obj3 = spans2[i4];
                    LynxMentionSpan lynxMentionSpan = (LynxMentionSpan) ZeusTransformUtils.preCheckCast(obj3, LynxMentionSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (this.a.getEditableText().getSpanStart(lynxMentionSpan) == start && this.a.getEditableText().getSpanEnd(lynxMentionSpan) == i3) {
                        obj2 = obj3;
                        break;
                    }
                    i4++;
                }
                LynxMentionSpan lynxMentionSpan2 = (LynxMentionSpan) ZeusTransformUtils.preCheckCast(obj2, LynxMentionSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxMentionSpan2 != null) {
                    this.b.b(true);
                    this.a.getEditableText().delete(this.a.getEditableText().getSpanStart(lynxMentionSpan2), this.a.getEditableText().getSpanEnd(lynxMentionSpan2));
                    this.b.b(true);
                    this.a.getEditableText().insert(start, (CharSequence) ZeusTransformUtils.preCheckCast(lynxMentionSpan2.getSymbol() + lynxMentionSpan2.getName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (com.lynx.a.a.a()) {
                boolean h = this.b.getP();
                this.b.b(true);
                this.b.z();
                this.b.b(h);
            }
            if (this.b.getV() != Integer.MAX_VALUE) {
                if (LynxTextAreaView.e(this.b).getLayout() != null) {
                    Layout layout = LynxTextAreaView.e(this.b).getLayout();
                    l.b(layout, "mEditText.layout");
                    if (layout.getLineCount() > this.b.getV()) {
                        if (!this.b.getW()) {
                            this.b.c(true);
                            LynxTextAreaView lynxTextAreaView = this.b;
                            lynxTextAreaView.d(lynxTextAreaView.getP());
                        }
                        this.b.b(true);
                        LynxInputConnectionWrapper a = LynxTextAreaView.e(this.b).a();
                        if (a != null) {
                            a.deleteSurroundingText(1, 0);
                            return;
                        }
                        return;
                    }
                }
                if (this.b.getW()) {
                    if (this.b.getJ() && editable != null) {
                        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(jVar, "lynxContext");
                        jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(this.b.getSign(), "line"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                    this.b.c(false);
                    LynxTextAreaView lynxTextAreaView2 = this.b;
                    lynxTextAreaView2.b(lynxTextAreaView2.getX());
                }
            }
            this.b.x();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((this.b.e & this.b.i) == this.b.i && this.b.g && !this.b.getP() && before == 0 && count == 1 && !TextUtils.isEmpty(charSequence) && ((charSequence != null && charSequence.charAt(start) == '@') || (charSequence != null && charSequence.charAt(start) == '#'))) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(this.b.getSign(), "mention"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (this.b.getK() || !this.b.getP()) {
                return;
            }
            this.b.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onEditorAction", "com/bytedance/ies/xelement/input/LynxTextAreaView$createView$1$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements TextView.OnEditorActionListener {
        final /* synthetic */ LynxEditText a;
        final /* synthetic */ LynxTextAreaView b;

        d(LynxEditText lynxEditText, LynxTextAreaView lynxTextAreaView) {
            this.a = lynxEditText;
            this.b = lynxTextAreaView;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if ((i != 6 && i != 2 && i != 3 && i != 4 && i != 5 && i != 0) || !this.b.getN()) {
                return false;
            }
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "lynxContext");
            com.lynx.tasm.c j = jVar.j();
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.b.getSign(), "confirm");
            Editable text = this.a.getText();
            cVar.a("value", text != null ? text.toString() : null);
            j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return false;
        }
    }

    @LynxProp(name = "min-height")
    public final void setMinHeight(String value) {
        if (value == null) {
            T t = this.mView;
            if (t == 0) {
                l.a();
            }
            ((EditText) ZeusTransformUtils.preCheckCast(t, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMinLines(0);
            return;
        }
        float a2 = com.lynx.tasm.utils.l.a(value, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        T t2 = this.mView;
        if (t2 == 0) {
            l.a();
        }
        ((EditText) ZeusTransformUtils.preCheckCast(t2, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMinHeight((int) (a2 + 0.5d));
        x();
    }

    @LynxProp(name = "max-height")
    public final void setMaxHeight(String value) {
        if (value == null) {
            T t = this.mView;
            if (t == 0) {
                l.a();
            }
            ((EditText) ZeusTransformUtils.preCheckCast(t, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMaxLines(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
        }
        float a2 = com.lynx.tasm.utils.l.a(value, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        T t2 = this.mView;
        if (t2 == 0) {
            l.a();
        }
        ((EditText) ZeusTransformUtils.preCheckCast(t2, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMaxHeight((int) (a2 + 0.5d));
        x();
    }

    @LynxProp(defaultInt = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, name = "maxlines")
    public final void setMaxLines(int maxLines) {
        b(maxLines);
    }

    @LynxProp(name = "richtype")
    public final void setRichType(String value) {
        if (value == null) {
            value = "none";
        }
        if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(value, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("none", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
            this.e = this.k;
            this.h.clear();
            LynxEditText lynxEditText = this.c;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.b();
            LynxEditText lynxEditText2 = this.c;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            lynxEditText2.c();
            return;
        }
        if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(value, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("mention", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
            this.e |= this.i;
            this.h.add(LynxMentionDeleteHelper.a);
            b(true);
            LynxEditText lynxEditText3 = this.c;
            if (lynxEditText3 == null) {
                l.c("mEditText");
            }
            lynxEditText3.setEditableFactory((Editable.Factory) ZeusTransformUtils.preCheckCast(new NoCopySpanEditableFactory((NoCopySpan) ZeusTransformUtils.preCheckCast(new SelectionSpanWatcher(x.b(LynxMentionSpan.class)), NoCopySpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Editable.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (com.lynx.a.a.a() && n.c((CharSequence) ZeusTransformUtils.preCheckCast(value, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("bracket", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
            this.e |= this.j;
            this.h.add(LynxEmojiDeleteHelper.a);
            LynxEmojiResHelper a2 = LynxEmojiResHelper.b.a();
            Function1<? super Context, ? extends ILynxEmojiAdapter> function1 = this.o;
            j jVar = this.mContext;
            l.b(jVar, "mContext");
            a2.a((ILynxEmojiAdapter) ZeusTransformUtils.preCheckCast(function1.invoke(jVar), ILynxEmojiAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d = true;
        }
        if ((this.e ^ this.k) != 0) {
            LynxEditText lynxEditText4 = this.c;
            if (lynxEditText4 == null) {
                l.c("mEditText");
            }
            lynxEditText4.setBackSpaceListener((LynxInputConnectionWrapper.a) ZeusTransformUtils.preCheckCast(new e(), LynxInputConnectionWrapper.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.f = (ClipboardManager) ZeusTransformUtils.preCheckCast(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("clipboard"), ClipboardManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LynxEditText lynxEditText5 = this.c;
            if (lynxEditText5 == null) {
                l.c("mEditText");
            }
            lynxEditText5.setCopyListener((LynxEditText.b) ZeusTransformUtils.preCheckCast(new f(), LynxEditText.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/ies/xelement/input/LynxTextAreaView$setRichType$1", "Lcom/bytedance/ies/xelement/input/LynxInputConnectionWrapper$BackspaceListener;", "onBackspace", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements LynxInputConnectionWrapper.a {
        e() {
        }

        @Override // com.bytedance.ies.xelement.input.LynxInputConnectionWrapper.a
        public boolean a() {
            Editable text = LynxTextAreaView.e(LynxTextAreaView.this).getText();
            if (text != null && text.length() == 0) {
                return false;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxTextAreaView.this.h, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                boolean z = false;
                while (it.hasNext()) {
                    RichTypeDeleteHelper richTypeDeleteHelper = (RichTypeDeleteHelper) ZeusTransformUtils.preCheckCast(it.next(), RichTypeDeleteHelper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!z) {
                        Editable text2 = LynxTextAreaView.e(LynxTextAreaView.this).getText();
                        if (text2 == null) {
                            l.a();
                        }
                        l.b(text2, "mEditText.text!!");
                        if (richTypeDeleteHelper.a(text2)) {
                        }
                    }
                    z = true;
                }
                return z;
            }
        }
    }

    /* compiled from: LynxTextAreaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/ies/xelement/input/LynxTextAreaView$setRichType$2", "Lcom/bytedance/ies/xelement/input/LynxEditText$CopyListener;", "onCopy", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements LynxEditText.b {
        f() {
        }

        @Override // com.bytedance.ies.xelement.input.LynxEditText.b
        public boolean a() {
            Method declaredMethod;
            ClipData newPlainText;
            int selectionStart = Selection.getSelectionStart((CharSequence) ZeusTransformUtils.preCheckCast(LynxTextAreaView.e(LynxTextAreaView.this).getText(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            int selectionEnd = Selection.getSelectionEnd((CharSequence) ZeusTransformUtils.preCheckCast(LynxTextAreaView.e(LynxTextAreaView.this).getText(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (Build.VERSION.SDK_INT <= 22) {
                declaredMethod = TextView.class.getDeclaredMethod("stopSelectionActionMode", new Class[0]);
                l.b(declaredMethod, "TextView::class.java.get…stopSelectionActionMode\")");
            } else {
                declaredMethod = TextView.class.getDeclaredMethod("stopTextActionMode", new Class[0]);
                l.b(declaredMethod, "TextView::class.java.get…hod(\"stopTextActionMode\")");
            }
            if (selectionStart == -1 || selectionEnd == -1) {
                try {
                    ClipboardManager clipboardManager = LynxTextAreaView.this.f;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(null, (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    }
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                    return true;
                } catch (Throwable th) {
                    try {
                        Log.e("LynxTextAreaView", "When we tried to copy an empty content, we encountered error " + th.getMessage());
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                        return true;
                    } catch (Throwable th2) {
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                        throw th2;
                    }
                }
            }
            int i = selectionStart <= selectionEnd ? selectionStart : selectionEnd;
            if (selectionStart <= selectionEnd) {
                selectionStart = selectionEnd;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(LynxTextAreaView.e(LynxTextAreaView.this).getText(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            for (LynxMentionSpan lynxMentionSpan : (LynxMentionSpan[]) spannableStringBuilder.getSpans(i, selectionStart, LynxMentionSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(lynxMentionSpan);
                spannableStringBuilder.delete(spanStart, spannableStringBuilder.getSpanEnd(lynxMentionSpan));
                spannableStringBuilder.insert(spanStart, (CharSequence) ZeusTransformUtils.preCheckCast(lynxMentionSpan.getSymbol() + lynxMentionSpan.getName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (com.lynx.a.a.a()) {
                for (LynxEmojiSpan lynxEmojiSpan : (LynxEmojiSpan[]) spannableStringBuilder.getSpans(i, selectionStart, LynxEmojiSpan.class)) {
                    spannableStringBuilder.removeSpan(lynxEmojiSpan);
                }
            }
            if (i <= spannableStringBuilder.length() && selectionStart <= spannableStringBuilder.length()) {
                newPlainText = ClipData.newPlainText(null, spannableStringBuilder.subSequence(i, selectionStart));
                l.b(newPlainText, "ClipData.newPlainText(\n …                        )");
            } else {
                newPlainText = ClipData.newPlainText(null, (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                l.b(newPlainText, "ClipData.newPlainText(null, \"\")");
            }
            try {
                ClipboardManager clipboardManager2 = LynxTextAreaView.this.f;
                if (clipboardManager2 != null) {
                    clipboardManager2.setPrimaryClip(newPlainText);
                }
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                return true;
            } catch (Throwable th3) {
                try {
                    Log.e("LynxTextAreaView", "When we tried to copy copyData, we encountered error " + th3.getMessage());
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                    return true;
                } catch (Throwable th4) {
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(LynxTextAreaView.e(LynxTextAreaView.this), new Object[0]);
                    throw th4;
                }
            }
        }
    }

    @LynxUIMethod
    public final void addMention(ReadableMap params, Callback callback) {
        LynxMentionSpan lynxMentionSpan;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        int i = this.e;
        int i2 = this.i;
        if ((i & i2) != i2 || !readableMap.hasKey("name")) {
            if (callback2 != null) {
                callback2.invoke(4);
                return;
            }
            return;
        }
        if (readableMap.hasKey("symbol")) {
            String string = readableMap.getString("name");
            l.b(string, "params.getString(\"name\")");
            String string2 = readableMap.getString("symbol");
            l.b(string2, "params.getString(\"symbol\")");
            lynxMentionSpan = new LynxMentionSpan(string, string2);
        } else {
            String string3 = readableMap.getString("name");
            l.b(string3, "params.getString(\"name\")");
            lynxMentionSpan = new LynxMentionSpan(string3, null, 2, null);
        }
        Spannable a2 = a(readableMap, lynxMentionSpan.a());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(lynxMentionSpan.a((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lynxMentionSpan), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (readableMap.hasKey("extraSpace")) {
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(readableMap.getString("extraSpace"), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(" ", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        LynxInputConnectionWrapper a3 = lynxEditText.a();
        if (a3 != null) {
            a3.commitText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
        }
        if (callback2 != null) {
            callback2.invoke(0);
        }
    }

    private final <T> JavaOnlyArray a(Class<T> cls) {
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        Editable text = lynxEditText.getText();
        if (text == null) {
            l.a();
        }
        l.b(text, "mEditText.text!!");
        Object[] spans = text.getSpans(0, text.length(), cls);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (Object obj : spans) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("start", Integer.valueOf(text.getSpanStart(obj)));
            javaOnlyMap.put("end", Integer.valueOf(text.getSpanEnd(obj)));
            javaOnlyArray.add(javaOnlyMap);
        }
        return javaOnlyArray;
    }

    @LynxUIMethod
    public final void getTextInfo(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (callback2 == null) {
            return;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        javaOnlyMap.put(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, String.valueOf(lynxEditText.getText()));
        int i = this.e;
        int i2 = this.i;
        if ((i & i2) == i2) {
            javaOnlyMap.put("mention", a(LynxMentionSpan.class));
        }
        if (com.lynx.a.a.a()) {
            int i3 = this.e;
            int i4 = this.j;
            if ((i3 & i4) == i4) {
                javaOnlyMap.put("emoji", a(LynxEmojiSpan.class));
            }
        }
        callback2.invoke(0, javaOnlyMap);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    @LynxUIMethod
    public void sendDelEvent(ReadableMap params, Callback callback) {
        boolean z;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        if ((this.e ^ this.k) == 0) {
            super.sendDelEvent(readableMap, callback2);
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                RichTypeDeleteHelper richTypeDeleteHelper = (RichTypeDeleteHelper) ZeusTransformUtils.preCheckCast(it.next(), RichTypeDeleteHelper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!z) {
                    LynxEditText lynxEditText = this.c;
                    if (lynxEditText == null) {
                        l.c("mEditText");
                    }
                    Editable text = lynxEditText.getText();
                    if (text == null) {
                        l.a();
                    }
                    l.b(text, "mEditText.text!!");
                    if (richTypeDeleteHelper.a(text)) {
                    }
                }
                z = true;
            }
        }
        if (z) {
            return;
        }
        try {
            int i = readableMap.getInt("action");
            if (i == 0) {
                int i2 = readableMap.getInt("length");
                LynxEditText lynxEditText2 = this.c;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                LynxInputConnectionWrapper a2 = lynxEditText2.a();
                if (a2 != null) {
                    a2.deleteSurroundingText(i2, 0);
                }
            } else if (i == 1) {
                ((EditText) ZeusTransformUtils.preCheckCast(this.mView, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dispatchKeyEvent(new KeyEvent(0, 67));
            }
            if (callback2 != null) {
                callback2.invoke(0);
            }
        } catch (Throwable th) {
            if (callback2 != null) {
                callback2.invoke(1, th);
            }
        }
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void a(EditText editText) {
        l.d(editText, "editText");
        editText.setHorizontallyScrolling(false);
        editText.setSingleLine(false);
        editText.setGravity(48);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> p0) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(p0, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        if (map != null) {
            a(map.containsKey("line"));
            this.g = map.containsKey("mention");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        if (p == null) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mLayout");
                p = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (Exception e2) {
                LLog.e("LynxTextAreaView", Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                return;
            }
        }
        try {
            Field field = p;
            if (field == null) {
                l.a();
            }
            Layout layout = (Layout) ZeusTransformUtils.preCheckCast(field.get(this.mView), Layout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int height = layout != null ? layout.getHeight() : 0;
            T t = this.mView;
            if (t == 0) {
                l.a();
            }
            int minHeight = ((EditText) ZeusTransformUtils.preCheckCast(t, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMinHeight();
            T t2 = this.mView;
            if (t2 == 0) {
                l.a();
            }
            int maxHeight = ((EditText) ZeusTransformUtils.preCheckCast(t2, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMaxHeight();
            if (height < minHeight) {
                e(minHeight);
            } else if (height > maxHeight) {
                e(maxHeight);
            } else {
                e(height);
            }
        } catch (Exception e3) {
            LLog.e("LynxTextAreaView", Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
    }

    private final boolean y() {
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.getMaxHeight() >= 0) {
            LynxEditText lynxEditText2 = this.c;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            if (lynxEditText2.getMinHeight() >= 0) {
                return true;
            }
        }
        return false;
    }

    private final void e(int i) {
        if (Math.max(getU(), this.m) == i) {
            return;
        }
        a(i);
        ShadowNode c2 = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(getSign());
        if (c2 == null || !y()) {
            return;
        }
        c2.g();
        this.l = true;
    }

    public final int w() {
        return Math.max(getU(), this.m);
    }

    private final Spannable a(ReadableMap readableMap, Spannable spannable) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = spannable2.length();
        LynxEditText lynxEditText = this.c;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        spannable2.setSpan(Integer.valueOf(lynxEditText.getHeight()), 0, length, 33);
        spannable2.setSpan(new StyleSpan(readableMap2.hasKey("font-style") ? readableMap2.getInt("font-style") : 1), 0, length, 33);
        spannable2.setSpan(new com.lynx.tasm.behavior.shadow.text.j(readableMap2.hasKey("font-color") ? Color.parseColor(readableMap2.getString("font-color")) : -65536), 0, length, 33);
        return spannable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        if (com.lynx.a.a.a() && this.d) {
            LynxEmojiViewHelper lynxEmojiViewHelper = LynxEmojiViewHelper.a;
            T t = this.mView;
            l.b(t, "mView");
            lynxEmojiViewHelper.a((TextView) ZeusTransformUtils.preCheckCast(t, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (s() && this.n) {
            A();
        }
        if (s() && this.l) {
            getD().c();
            this.l = false;
        }
        if (y()) {
            x();
        }
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void p() {
        super.p();
        if (getD() == null || !y()) {
            return;
        }
        if (s()) {
            int i = this.m;
            A();
            if (this.m != i) {
                x();
                return;
            }
            return;
        }
        this.n = true;
    }

    private final void A() {
        if (q == null) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mHintLayout");
                q = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (Exception e2) {
                LLog.e("LynxTextAreaView", Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
        Layout layout = (Layout) ZeusTransformUtils.preCheckCast((Object) null, Layout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            Field field = q;
            if (field == null) {
                l.a();
            }
            layout = (Layout) ZeusTransformUtils.preCheckCast(field.get(this.mView), Layout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e3) {
            LLog.e("LynxTextAreaView", Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        if (layout != null) {
            if (layout.getHeight() != this.m) {
                this.m = layout.getHeight();
            }
            T t = this.mView;
            l.b(t, "mView");
            int maxHeight = ((EditText) ZeusTransformUtils.preCheckCast(t, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMaxHeight();
            T t2 = this.mView;
            l.b(t2, "mView");
            int minHeight = ((EditText) ZeusTransformUtils.preCheckCast(t2, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMinHeight();
            int i = this.m;
            if (i > maxHeight) {
                this.m = maxHeight;
            } else if (i < minHeight) {
                this.m = minHeight;
            }
            this.n = false;
        }
    }
}
