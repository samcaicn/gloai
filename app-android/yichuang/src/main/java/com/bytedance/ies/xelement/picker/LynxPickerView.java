package com.bytedance.ies.xelement.picker;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.aa;
import kotlin.t;
import kotlin.u;

/* compiled from: LynxPickerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001FB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"H\u0002J\u0010\u0010$\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"H\u0002J\u0010\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\"H\u0014J\u0012\u0010'\u001a\u00020!2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010(\u001a\u00020!2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010)\u001a\u00020!2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010*\u001a\u00020!2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0007J\u0017\u0010+\u001a\u00020!2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010,J\u0012\u0010-\u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0007J\u001e\u0010.\u001a\u00020!2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0016J\u0012\u00102\u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u00103\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\nH\u0007J\u0012\u00104\u001a\u00020!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0012\u00105\u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007J\u0012\u00106\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u00107\u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u00108\u001a\u00020!2\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u00109\u001a\u00020!2\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010:\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010;\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018H\u0007JB\u0010<\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002J6\u0010=\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"2\u0012\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0?0?2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010?H\u0002J/\u0010B\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0?2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0002\u0010DJB\u0010E\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/bytedance/ies/xelement/picker/LynxPickerView;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/lynx/tasm/behavior/ui/view/AndroidView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "adapter", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "(Lcom/lynx/tasm/behavior/LynxContext;Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;)V", "cancelColor", "", "cancelString", "confirmColor", "confirmString", "disabled", "", "enableCancelEvent", "enableChangeEvent", "enableColumnChangeEvent", "end", "fields", "localizeAdapter", "mode", "range", "Lcom/lynx/react/bridge/Dynamic;", "rangeKey", "separator", "start", AppConstants.BUNDLE_TITLE, "titleColor", "titleFontSize", "value", "createDatePicker", "", "Landroid/content/Context;", "createMultiSelectorPicker", "createSingleSelectorPicker", "createTimePicker", "createView", "setCancelColor", "setCancelString", "setConfirmColor", "setConfirmString", "setDisabled", "(Ljava/lang/Boolean;)V", "setEnd", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "", "Lcom/lynx/tasm/event/EventsListener;", "setFields", "setMode", "setRange", "setRangeKey", "setSeparator", "setStart", "setTitle", "setTitleColor", "setTitleFontSize", "setValue", "showDatePicker", "showMultiSelectorPicker", "items", "", "indexes", "", "showSingleSelectorPicker", "index", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/Integer;)V", "showTimePicker", "Companion", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxPickerView extends UISimpleView<com.lynx.tasm.behavior.ui.view.a> {
    public static final a a = new a(null);
    private String b;
    private boolean c;
    private com.lynx.react.bridge.a d;
    private com.lynx.react.bridge.a e;
    private com.lynx.react.bridge.a f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private boolean r;
    private boolean s;
    private boolean t;
    private LocalizeAdapter u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxPickerView(com.lynx.tasm.behavior.j r3, com.bytedance.ies.xelement.localize.LocalizeAdapter r4) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.Class<com.bytedance.ies.xelement.b.a> r0 = com.bytedance.ies.xelement.localize.LocalizeAdapter.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.ies.xelement.b.a r4 = (com.bytedance.ies.xelement.localize.LocalizeAdapter) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.lang.String r3 = "selector"
            r2.b = r3
            r2.u = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.picker.LynxPickerView.<init>(com.lynx.tasm.behavior.j, com.bytedance.ies.xelement.b.a):void");
    }

    public static final /* synthetic */ void a(LynxPickerView lynxPickerView, Context context) {
        lynxPickerView.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void b(LynxPickerView lynxPickerView, Context context) {
        lynxPickerView.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void c(LynxPickerView lynxPickerView, Context context) {
        lynxPickerView.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void d(LynxPickerView lynxPickerView, Context context) {
        lynxPickerView.e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/picker/LynxPickerView$Companion;", "", "()V", "BIND_CANCEL", "", "BIND_CHANGE", "BIND_COLUMN_CHANGE", "MODE_DATE", "MODE_MULTISELECTOR", "MODE_SELECTOR", "MODE_TIME", "TAG", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @LynxProp(name = "mode")
    public final void setMode(String mode) {
        kotlin.jvm.internal.l.d(mode, "mode");
        this.b = mode;
    }

    @LynxProp(name = "disabled")
    public final void setDisabled(Boolean disabled) {
        if (disabled != null) {
            disabled.booleanValue();
            this.c = disabled.booleanValue();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        Log.d("LynxPickerView", "setEvents: " + map);
        if (map != null) {
            this.r = map.containsKey("cancel");
            this.s = map.containsKey("change");
            this.t = map.containsKey("columnchange");
        }
    }

    @LynxProp(name = "value")
    public final void setValue(com.lynx.react.bridge.a aVar) {
        this.d = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(name = "range")
    public final void setRange(com.lynx.react.bridge.a aVar) {
        this.e = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(name = "range-key")
    public final void setRangeKey(com.lynx.react.bridge.a aVar) {
        this.f = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(name = "start")
    public final void setStart(String start) {
        this.g = start;
    }

    @LynxProp(name = "end")
    public final void setEnd(String end) {
        this.h = end;
    }

    @LynxProp(name = "fields")
    public final void setFields(String fields) {
        this.i = fields;
    }

    @LynxProp(name = "separator")
    public final void setSeparator(String separator) {
        this.j = separator;
    }

    @LynxProp(name = "confirm-string")
    public final void setConfirmString(String confirmString) {
        this.k = confirmString;
    }

    @LynxProp(name = "cancel-string")
    public final void setCancelString(String cancelString) {
        this.l = cancelString;
    }

    @LynxProp(name = "confirm-color")
    public final void setConfirmColor(String confirmColor) {
        this.m = confirmColor;
    }

    @LynxProp(name = "cancel-color")
    public final void setCancelColor(String cancelColor) {
        this.n = cancelColor;
    }

    @LynxProp(name = AppConstants.BUNDLE_TITLE)
    public final void setTitle(String title) {
        this.o = title;
    }

    @LynxProp(name = "title-color")
    public final void setTitleColor(String titleColor) {
        this.p = titleColor;
    }

    @LynxProp(name = "title-font-size")
    public final void setTitleFontSize(String titleFontSize) {
        this.q = titleFontSize;
    }

    public com.lynx.tasm.behavior.ui.view.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        com.lynx.tasm.behavior.ui.view.a aVar = new com.lynx.tasm.behavior.ui.view.a(context2);
        aVar.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(this, context2), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/ies/xelement/picker/LynxPickerView$createView$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ LynxPickerView a;
        final /* synthetic */ Context b;

        b(LynxPickerView lynxPickerView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxPickerView;
            this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.a.c) {
                return;
            }
            String str = this.a.b;
            switch (str.hashCode()) {
                case -1364270024:
                    if (str.equals("multiSelector")) {
                        LynxPickerView.b(this.a, this.b);
                        return;
                    }
                    return;
                case 3076014:
                    if (str.equals("date")) {
                        LynxPickerView.d(this.a, this.b);
                        return;
                    }
                    return;
                case 3560141:
                    if (str.equals("time")) {
                        LynxPickerView.c(this.a, this.b);
                        return;
                    }
                    return;
                case 1191572447:
                    if (str.equals("selector")) {
                        LynxPickerView.a(this.a, this.b);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private final void b(Context context) {
        ReadableArray g2;
        String f2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.react.bridge.a aVar = this.e;
        if (aVar != null) {
            if (!(aVar.getType() == ReadableType.Array && !aVar.a())) {
                aVar = null;
            }
            if (aVar == null || (g2 = aVar.g()) == null) {
                return;
            }
            if (!(g2.size() > 0 && !g2.isNull(0))) {
                g2 = null;
            }
            if (g2 != null) {
                List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (g2.getType(0) == ReadableType.String) {
                    ArrayList<Object> arrayList = g2.toArrayList();
                    if (arrayList == null) {
                        throw new u("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    }
                    list.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    com.lynx.react.bridge.a aVar2 = this.f;
                    if (aVar2 != null && (f2 = aVar2.f()) != null) {
                        int size = g2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            String string = g2.getMap(i2).getString(f2);
                            kotlin.jvm.internal.l.b(string, "array.getMap(i).getString(key)");
                            list.add(string);
                        }
                    }
                }
                com.lynx.react.bridge.a aVar3 = this.d;
                a(context2, list, aVar3 != null ? Integer.valueOf(aVar3.d()) : null);
            }
        }
    }

    private final void a(Context context, List<String> list, Integer num) {
        LocalizeAdapter localizeAdapter;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.ies.xelement.picker.b.c cVar = new com.bytedance.ies.xelement.picker.b.c(context2);
        if (this.k != null || this.l != null || (localizeAdapter = this.u) == null) {
            localizeAdapter = (LocalizeAdapter) ZeusTransformUtils.preCheckCast(new j(this, list2, num), LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        cVar.a(localizeAdapter);
        cVar.a((com.bytedance.ies.xelement.picker.e.h) ZeusTransformUtils.preCheckCast(new k(this, list2, num), com.bytedance.ies.xelement.picker.e.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        cVar.a((com.bytedance.ies.xelement.picker.e.a) ZeusTransformUtils.preCheckCast(new l(this, list2, num), com.bytedance.ies.xelement.picker.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        cVar.a(s.c(new List[]{list2}));
        if (num != null) {
            cVar.b(s.c(new Integer[]{Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue())}));
        }
        String str = this.m;
        if (str != null) {
        }
        String str2 = this.n;
        if (str2 != null) {
        }
        String str3 = this.o;
        if (str3 != null) {
        }
        String str4 = this.p;
        if (str4 != null) {
        }
        String str5 = this.q;
        if (str5 != null) {
        }
        cVar.b().b(this.mView);
    }

    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/picker/LynxPickerView$showSingleSelectorPicker$1$1", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "localize", "", "", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements LocalizeAdapter {
        final /* synthetic */ LynxPickerView a;
        final /* synthetic */ List b;
        final /* synthetic */ Integer c;

        j(LynxPickerView lynxPickerView, List list, Integer num) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxPickerView;
            this.b = list2;
            this.c = num;
        }

        @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
        public Map<String, String> a() {
            kotlin.n[] nVarArr = new kotlin.n[2];
            String str = this.a.k;
            if (str == null) {
                str = "Confirm";
            }
            nVarArr[0] = t.a("confirm", str);
            String str2 = this.a.l;
            if (str2 == null) {
                str2 = "Cancel";
            }
            nVarArr[1] = t.a("cancel", str2);
            return ak.a(nVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "indexs", "", "", "kotlin.jvm.PlatformType", "", "onConfirm", "com/bytedance/ies/xelement/picker/LynxPickerView$showSingleSelectorPicker$1$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k implements com.bytedance.ies.xelement.picker.e.h {
        final /* synthetic */ LynxPickerView a;
        final /* synthetic */ List b;
        final /* synthetic */ Integer c;

        k(LynxPickerView lynxPickerView, List list, Integer num) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxPickerView;
            this.b = list2;
            this.c = num;
        }

        @Override // com.bytedance.ies.xelement.picker.e.h
        public final void a(List<Integer> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.a.s) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.a.getSign(), "change");
                cVar.a("value", list2.get(0));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onConfirm: " + list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onCancel", "com/bytedance/ies/xelement/picker/LynxPickerView$showSingleSelectorPicker$1$3"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l implements com.bytedance.ies.xelement.picker.e.a {
        final /* synthetic */ LynxPickerView a;
        final /* synthetic */ List b;
        final /* synthetic */ Integer c;

        l(LynxPickerView lynxPickerView, List list, Integer num) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxPickerView;
            this.b = list2;
            this.c = num;
        }

        @Override // com.bytedance.ies.xelement.picker.e.a
        public final void a() {
            if (this.a.r) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(this.a.getSign(), "cancel"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onCancel");
        }
    }

    private final void c(Context context) {
        ReadableArray g2;
        ReadableArray g3;
        ReadableArray g4;
        String string;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.react.bridge.a aVar = this.e;
        if (aVar != null) {
            List<Integer> list = null;
            if (!(aVar.getType() == ReadableType.Array && !aVar.a())) {
                aVar = null;
            }
            if (aVar == null || (g2 = aVar.g()) == null) {
                return;
            }
            List<? extends List<String>> list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int size = g2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableArray array = g2.getArray(i2);
                List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!array.isNull(0)) {
                    if (array.getType(0) == ReadableType.String) {
                        ArrayList<Object> arrayList = array.toArrayList();
                        if (arrayList == null) {
                            throw new u("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                        }
                        list3.addAll((Collection) ZeusTransformUtils.preCheckCast(aa.d(arrayList), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    } else {
                        com.lynx.react.bridge.a aVar2 = this.f;
                        if (aVar2 != null && (g4 = aVar2.g()) != null && (string = g4.getString(i2)) != null) {
                            int size2 = array.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                String string2 = array.getMap(i3).getString(string);
                                kotlin.jvm.internal.l.b(string2, "column.getMap(j).getString(key)");
                                list3.add(string2);
                            }
                        }
                    }
                }
                list2.add(list3);
            }
            com.lynx.react.bridge.a aVar3 = this.d;
            ArrayList<Object> arrayList2 = (aVar3 == null || (g3 = aVar3.g()) == null) ? null : g3.toArrayList();
            if (!aa.c(arrayList2)) {
                arrayList2 = null;
            }
            List list4 = (List) ZeusTransformUtils.preCheckCast(arrayList2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list4 != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    collection.add(Integer.valueOf((int) ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue()));
                }
                list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            a(context2, list2, list);
        }
    }

    private final void a(Context context, List<? extends List<String>> list, List<Integer> list2) {
        LocalizeAdapter localizeAdapter;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<List<String>> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Integer> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.ies.xelement.picker.b.c cVar = new com.bytedance.ies.xelement.picker.b.c(context2);
        if (this.k != null || this.l != null || (localizeAdapter = this.u) == null) {
            localizeAdapter = (LocalizeAdapter) ZeusTransformUtils.preCheckCast(new f(), LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.ies.xelement.picker.b.c b2 = ((com.bytedance.ies.xelement.picker.b.c) ZeusTransformUtils.preCheckCast(cVar.a(localizeAdapter).a((com.bytedance.ies.xelement.picker.e.h) ZeusTransformUtils.preCheckCast(new g(), com.bytedance.ies.xelement.picker.e.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.bytedance.ies.xelement.picker.e.g) ZeusTransformUtils.preCheckCast(new h(), com.bytedance.ies.xelement.picker.e.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.bytedance.ies.xelement.picker.e.a) ZeusTransformUtils.preCheckCast(new i(), com.bytedance.ies.xelement.picker.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.ies.xelement.picker.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(list3).b(list4);
        String str = this.m;
        if (str != null) {
        }
        String str2 = this.n;
        if (str2 != null) {
        }
        String str3 = this.o;
        if (str3 != null) {
        }
        String str4 = this.p;
        if (str4 != null) {
        }
        String str5 = this.q;
        if (str5 != null) {
        }
        b2.b().b(this.mView);
    }

    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/ies/xelement/picker/LynxPickerView$showMultiSelectorPicker$1", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "localize", "", "", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements LocalizeAdapter {
        f() {
        }

        @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
        public Map<String, String> a() {
            kotlin.n[] nVarArr = new kotlin.n[2];
            String str = LynxPickerView.this.k;
            if (str == null) {
                str = "Confirm";
            }
            nVarArr[0] = t.a("confirm", str);
            String str2 = LynxPickerView.this.l;
            if (str2 == null) {
                str2 = "Cancel";
            }
            nVarArr[1] = t.a("cancel", str2);
            return ak.a(nVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "indexs", "", "", "kotlin.jvm.PlatformType", "", "onConfirm"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements com.bytedance.ies.xelement.picker.e.h {
        g() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.h
        public final void a(List<Integer> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (LynxPickerView.this.s) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "change");
                cVar.a("value", list2);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onConfirm: " + list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00042\u000e\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "", "kotlin.jvm.PlatformType", "", "column", "index", "onChange", "(Ljava/util/List;ILjava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements com.bytedance.ies.xelement.picker.e.g {
        h() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.g
        public final void a(List<Integer> list, int i, Integer num) {
            if (LynxPickerView.this.t) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "columnchange");
                cVar.a("column", Integer.valueOf(i));
                cVar.a("value", num);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onChange: column:" + i + " index:" + num);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements com.bytedance.ies.xelement.picker.e.a {
        i() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.a
        public final void a() {
            if (LynxPickerView.this.r) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "cancel"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onCancel");
        }
    }

    private final void d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = this.g;
        String str2 = this.h;
        com.lynx.react.bridge.a aVar = this.d;
        a(context2, str, str2, aVar != null ? aVar.f() : null, this.i, this.j);
    }

    private final void a(Context context, String str, String str2, String str3, String str4, String str5) {
        LocalizeAdapter localizeAdapter;
        com.bytedance.ies.xelement.picker.b.d dVar = new com.bytedance.ies.xelement.picker.b.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.k != null || this.l != null || (localizeAdapter = this.u) == null) {
            localizeAdapter = (LocalizeAdapter) ZeusTransformUtils.preCheckCast(new m(), LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.ies.xelement.picker.b.d d2 = ((com.bytedance.ies.xelement.picker.b.d) ZeusTransformUtils.preCheckCast(dVar.a(localizeAdapter).a((com.bytedance.ies.xelement.picker.e.j) ZeusTransformUtils.preCheckCast(new n(), com.bytedance.ies.xelement.picker.e.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.bytedance.ies.xelement.picker.e.a) ZeusTransformUtils.preCheckCast(new o(), com.bytedance.ies.xelement.picker.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.ies.xelement.picker.b.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(str5).b(str4).a(str, str2).d(str3);
        String str6 = this.m;
        if (str6 != null) {
        }
        String str7 = this.n;
        if (str7 != null) {
        }
        String str8 = this.o;
        if (str8 != null) {
        }
        String str9 = this.p;
        if (str9 != null) {
        }
        String str10 = this.q;
        if (str10 != null) {
        }
        d2.b().b(this.mView);
    }

    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/ies/xelement/picker/LynxPickerView$showTimePicker$1", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "localize", "", "", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class m implements LocalizeAdapter {
        m() {
        }

        @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
        public Map<String, String> a() {
            kotlin.n[] nVarArr = new kotlin.n[2];
            String str = LynxPickerView.this.k;
            if (str == null) {
                str = "Confirm";
            }
            nVarArr[0] = t.a("confirm", str);
            String str2 = LynxPickerView.this.l;
            if (str2 == null) {
                str2 = "Cancel";
            }
            nVarArr[1] = t.a("cancel", str2);
            return ak.a(nVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "date", "", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/View;", "onConfirm"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class n implements com.bytedance.ies.xelement.picker.e.j {
        n() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.j
        public final void a(String str, View view) {
            if (LynxPickerView.this.s) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "change");
                cVar.a("value", str);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.i("LynxPickerView", "onTimeSelect: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class o implements com.bytedance.ies.xelement.picker.e.a {
        o() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.a
        public final void a() {
            if (LynxPickerView.this.r) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "cancel"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onCancel");
        }
    }

    private final void e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = this.g;
        String str2 = this.h;
        com.lynx.react.bridge.a aVar = this.d;
        b(context2, str, str2, aVar != null ? aVar.f() : null, this.i, this.j);
    }

    private final void b(Context context, String str, String str2, String str3, String str4, String str5) {
        LocalizeAdapter localizeAdapter;
        com.bytedance.ies.xelement.picker.b.b bVar = new com.bytedance.ies.xelement.picker.b.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.k != null || this.l != null || (localizeAdapter = this.u) == null) {
            localizeAdapter = (LocalizeAdapter) ZeusTransformUtils.preCheckCast(new c(), LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.ies.xelement.picker.b.b d2 = ((com.bytedance.ies.xelement.picker.b.b) ZeusTransformUtils.preCheckCast(bVar.a(localizeAdapter).a((com.bytedance.ies.xelement.picker.e.j) ZeusTransformUtils.preCheckCast(new d(), com.bytedance.ies.xelement.picker.e.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.bytedance.ies.xelement.picker.e.a) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.ies.xelement.picker.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.ies.xelement.picker.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(str5).b(str4).a(str, str2).d(str3);
        String str6 = this.m;
        if (str6 != null) {
        }
        String str7 = this.n;
        if (str7 != null) {
        }
        String str8 = this.o;
        if (str8 != null) {
        }
        String str9 = this.p;
        if (str9 != null) {
        }
        String str10 = this.q;
        if (str10 != null) {
        }
        d2.b().b(this.mView);
    }

    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/ies/xelement/picker/LynxPickerView$showDatePicker$1", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "localize", "", "", "x-element-picker_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements LocalizeAdapter {
        c() {
        }

        @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
        public Map<String, String> a() {
            kotlin.n[] nVarArr = new kotlin.n[2];
            String str = LynxPickerView.this.k;
            if (str == null) {
                str = "Confirm";
            }
            nVarArr[0] = t.a("confirm", str);
            String str2 = LynxPickerView.this.l;
            if (str2 == null) {
                str2 = "Cancel";
            }
            nVarArr[1] = t.a("cancel", str2);
            return ak.a(nVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "date", "", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/View;", "onConfirm"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements com.bytedance.ies.xelement.picker.e.j {
        d() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.j
        public final void a(String str, View view) {
            if (LynxPickerView.this.s) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "change");
                cVar.a("value", str);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onDateSelect: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPickerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements com.bytedance.ies.xelement.picker.e.a {
        e() {
        }

        @Override // com.bytedance.ies.xelement.picker.e.a
        public final void a() {
            if (LynxPickerView.this.r) {
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPickerView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(LynxPickerView.this.getSign(), "cancel"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Log.d("LynxPickerView", "onCancel");
        }
    }
}
