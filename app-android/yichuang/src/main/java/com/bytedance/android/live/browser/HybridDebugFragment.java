package com.bytedance.android.live.browser;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.resource.AnnieResourceInterceptor;
import com.bytedance.android.annie.resource.GeckoUpdateListenerWrapper;
import com.bytedance.android.live.browser.debug.HybridDebugTool;
import com.bytedance.android.live.browser.debug.HybridInfo;
import com.bytedance.android.live.browser.webview.fragment.HybridDebugConsoleDialog;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.uicomponent.compoundbutton.TranslucentSwitch;
import com.bytedance.falconx.debug.WebOfflineAnalyze;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: HybridDebugFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J;\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u0010\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010 0\u001f¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0002J\u0012\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020)2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010/\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010&H\u0002J\u000e\u00101\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/browser/HybridDebugFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "currentUrl", "", "isLynx", "", "Ljava/lang/Boolean;", "lynxService", "Lcom/bytedance/android/live/browser/ILynxService;", "getLynxService", "()Lcom/bytedance/android/live/browser/ILynxService;", "setLynxService", "(Lcom/bytedance/android/live/browser/ILynxService;)V", "originSchema", "generateText", "Landroid/widget/TextView;", "verticalMargin", "", "getGeckoMatchVersionByUrl", "url", "getPath", "matcher", "Ljava/util/regex/Matcher;", "handleGeckoCallback", "", "eventName", "m", "", "Landroid/view/ViewGroup;", "args", "", "", "(Ljava/lang/String;Ljava/util/Map;[Ljava/lang/Object;)V", "initView", "initVisibility", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "onViewCreated", "view", "parseBundle", "bundle", "translateEventName", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridDebugFragment extends com.bytedance.android.livesdk.h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3118b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public ILynxService f3119a;

    /* renamed from: c, reason: collision with root package name */
    private String f3120c;
    private Boolean d = false;
    private String e;
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3122a = new c();

        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i2) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.f.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final ILynxService a() {
        ILynxService iLynxService = this.f3119a;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService;
    }

    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/HybridDebugFragment$Companion;", "", "()V", "IS_LYNX", "", "ORIGIN_SCHEMA", "TARO_STATUS", "URL", "show", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "url", "isLynx", "", "originSchema", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(FragmentActivity fragmentActivity, String str, boolean z, String str2) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(fragmentActivity2, "activity");
            kotlin.jvm.internal.l.d(str, "url");
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("is_lynx", z);
            bundle.putString("origin_schema", str2);
            HybridDebugFragment hybridDebugFragment = new HybridDebugFragment();
            hybridDebugFragment.setArguments(bundle);
            com.bytedance.android.livesdk.h.Companion.a(fragmentActivity2, (DialogFragment) ZeusTransformUtils.preCheckCast(hybridDebugFragment, DialogFragment.class, "com.byted.broadcast.lite"));
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BrowserServiceImpl.INSTANCE.a().a(this);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_CommonBottomDialog, "style", "ttlive_CommonBottomDialog"));
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        kotlin.jvm.internal.l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            int a2 = bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int b2 = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            if (isVertical()) {
                window.setGravity(16);
                window.setLayout(a2, b2);
            } else {
                window.setGravity(8388629);
                window.setLayout(-1, -1);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    attributes.horizontalMargin = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f) / bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                }
                window.setAttributes(attributes);
            }
            window.setFlags(1024, 1024);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.dimAmount = 0.0f;
            window.setAttributes(attributes2);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_hybrid_debug, "layout", "ttlive_fragment_hybrid_debug"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a(getArguments());
        c();
    }

    private final void a(Bundle bundle) {
        this.f3120c = bundle != null ? bundle.getString("url") : null;
        this.d = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_lynx", false)) : null;
        this.e = bundle != null ? bundle.getString("origin_schema", null) : null;
    }

    private final void b() {
        if (kotlin.jvm.internal.l.a(this.d, false)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_log, "id", "lynx_log")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                textView.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_taro_ll, "id", "lynx_taro_ll")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_sdk_version, "id", "lynx_sdk_version")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    private final void c() {
        WebResourceResponse a2;
        Class<CharSequence> cls;
        CharSequence charSequence;
        CharSequence charSequence2;
        InputStream data;
        b();
        ((FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.fr_update_resource, "id", "fr_update_resource")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_update_arrow, "id", "iv_update_arrow")), ImageView.class, "com.byted.broadcast.lite")).setColorFilter(ViewCompat.MEASURED_STATE_MASK);
        ((Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.update_resource, "id", "update_resource")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        try {
            URL url = new URL(this.f3120c);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.params_tv, "id", "params_tv")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "params_tv");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(url.getQuery(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.current_url, "id", "current_url")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "current_url");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(url.getProtocol() + "://" + url.getHost() + url.getPath(), CharSequence.class, "com.byted.broadcast.lite"));
        } catch (MalformedURLException unused) {
        }
        byte[] bArr = null;
        if (kotlin.jvm.internal.l.a(this.d, true)) {
            SettingKey settingKey = LiveConfigSettingKeys.ENABLE_LYNX_OFFLINE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ENABLE_LYNX_OFFLINE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.ENABLE_LYNX_OFFLINE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && HybridDebugTool.f2434a.c()) {
                a2 = AnnieResourceInterceptor.f1510a.a(null, this.f3120c);
            }
            a2 = null;
        } else {
            SettingKey settingKey2 = LiveConfigSettingKeys.WEB_OFFLINE_ENABLED;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.WEB_OFFLINE_ENABLED");
            Object value2 = settingKey2.getValue();
            kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.WEB_OFFLINE_ENABLED.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && HybridDebugTool.f2434a.b()) {
                a2 = AnnieResourceInterceptor.f1510a.a(null, this.f3120c);
            }
            a2 = null;
        }
        if (a2 != null && (data = a2.getData()) != null) {
            bArr = kotlin.io.b.a(data);
        }
        boolean z = bArr != null;
        String str = this.f3120c;
        if (str == null) {
            kotlin.jvm.internal.l.a();
        }
        String b2 = b(str);
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_offline, "id", "tv_offline")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "tv_offline");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(z), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_offline_version, "id", "tv_offline_version")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView4, "tv_offline_version");
        if (z) {
            cls = CharSequence.class;
        } else {
            cls = CharSequence.class;
            b2 = "";
        }
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(b2, cls, "com.byted.broadcast.lite"));
        Boolean bool = this.d;
        if (bool != null) {
            if (!bool.booleanValue()) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.live_lynx_container, "id", "live_lynx_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "live_lynx_container");
                linearLayout.setVisibility(8);
            } else {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_version_tv, "id", "lynx_version_tv")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView5, "lynx_version_tv");
                ILynxService iLynxService = this.f3119a;
                if (iLynxService == null) {
                    kotlin.jvm.internal.l.c("lynxService");
                }
                textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(iLynxService.a(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        HybridDebugTool hybridDebugTool = HybridDebugTool.f2434a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(context, "context!!");
        boolean a3 = hybridDebugTool.a(context);
        TranslucentSwitch translucentSwitch = (TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.fallback_switch, "id", "fallback_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(translucentSwitch, "fallback_switch");
        translucentSwitch.setChecked(a3);
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.fallback_switch, "id", "fallback_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new g(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        boolean f2 = HybridDebugTool.f2434a.f();
        TranslucentSwitch translucentSwitch2 = (TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_fallback_force, "id", "lynx_fallback_force")), TranslucentSwitch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(translucentSwitch2, "lynx_fallback_force");
        translucentSwitch2.setChecked(f2);
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_fallback_force, "id", "lynx_fallback_force")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(h.f3132a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        TranslucentSwitch translucentSwitch3 = (TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.web_offline_switch, "id", "web_offline_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(translucentSwitch3, "web_offline_switch");
        translucentSwitch3.setChecked(HybridDebugTool.f2434a.b());
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.web_offline_switch, "id", "web_offline_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(i.f3133a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        TranslucentSwitch translucentSwitch4 = (TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_offline_switch, "id", "lynx_offline_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(translucentSwitch4, "lynx_offline_switch");
        translucentSwitch4.setChecked(HybridDebugTool.f2434a.c());
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_offline_switch, "id", "lynx_offline_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(j.f3134a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        TranslucentSwitch translucentSwitch5 = (TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_devtool_switch, "id", "lynx_devtool_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(translucentSwitch5, "lynx_devtool_switch");
        ILynxService iLynxService2 = this.f3119a;
        if (iLynxService2 == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        translucentSwitch5.setChecked(iLynxService2.c());
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_devtool_switch, "id", "lynx_devtool_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new k(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.geckox_debug, "id", "geckox_debug")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new l(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.lynx_log, "id", "lynx_log")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(c.f3122a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.offline_info, "id", "offline_info")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.debug_console, "id", "debug_console")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.page_auth_tv, "id", "page_auth_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView6, "page_auth_tv");
        if (HybridInfo.a(this.f3120c)) {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("页面权限：权限正常", CharSequence.class, "com.byted.broadcast.lite");
        } else {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("页面权限：无权限", CharSequence.class, "com.byted.broadcast.lite");
        }
        textView6.setText(charSequence);
        StringBuilder sb = new StringBuilder();
        String str2 = this.e;
        Boolean bool2 = this.d;
        List<String> a4 = HybridInfo.a(str2, bool2 != null ? bool2.booleanValue() : false);
        if (a4 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                sb.append("<<");
                sb.append(str3);
                sb.append(">> ");
            }
        }
        TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.schema_param_error_info_tv, "id", "schema_param_error_info_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView7, "schema_param_error_info_tv");
        textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.schema_param_normal_tv, "id", "schema_param_normal_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView8, "schema_param_normal_tv");
        if (HybridInfo.f2441a.a() != null) {
            charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast("参数解析: 解析正常", CharSequence.class, "com.byted.broadcast.lite");
        } else {
            charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast("参数解析: 解析异常", CharSequence.class, "com.byted.broadcast.lite");
        }
        textView8.setText(charSequence2);
        TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.page_load_tv, "id", "page_load_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView9, "page_load_tv");
        textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(HybridInfo.d(), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_update_resource, "id", "ll_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "ll_update_resource");
            if (linearLayout.getVisibility() == 8) {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_update_resource, "id", "ll_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout2, "ll_update_resource");
                linearLayout2.setVisibility(0);
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_update_arrow, "id", "iv_update_arrow")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView, "iv_update_arrow");
                imageView.setRotation(180.0f);
                return;
            }
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_update_resource, "id", "ll_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout3, "ll_update_resource");
            linearLayout3.setVisibility(8);
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_update_arrow, "id", "iv_update_arrow")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView2, "iv_update_arrow");
            imageView2.setRotation(0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(HybridDebugFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_scr_update_resource, "id", "ll_scr_update_resource")), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
            AnnieResourceInterceptor.f1510a.a((GeckoUpdateListenerWrapper) ZeusTransformUtils.preCheckCast(new GeckoUpdateListenerWrapper(this, (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.browser.l.f.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ f f3126a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ Map f3127b;

                /* compiled from: HybridDebugFragment.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.browser.l$f$1$a */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class a extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ String f3129b;

                    /* renamed from: c, reason: collision with root package name */
                    final /* synthetic */ Object[] f3130c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    a(String str, Object[] objArr) {
                        super(0);
                        this.f3129b = str;
                        this.f3130c = objArr;
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return kotlin.ab.a;
                    }

                    public final void a() {
                        if (HybridDebugFragment.this.isDetached()) {
                            return;
                        }
                        HybridDebugFragment.this.a(this.f3129b, AnonymousClass1.this.f3127b, this.f3130c);
                    }
                }

                {
                    Map map = (Map) ZeusTransformUtils.wrapperContextForParams(r4, Map.class, "com.byted.broadcast.lite");
                    this.f3126a = this;
                    this.f3127b = map;
                }

                @Override // com.bytedance.android.annie.resource.GeckoUpdateListenerWrapper
                public void a(String str, Object[] objArr) {
                    kotlin.jvm.internal.l.d(str, "eventName");
                    kotlin.jvm.internal.l.d(objArr, "args");
                    ay.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(str, objArr), Function0.class, "com.byted.broadcast.lite"), 7, null);
                }
            }, GeckoUpdateListenerWrapper.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements CompoundButton.OnCheckedChangeListener {
        g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugTool hybridDebugTool = HybridDebugTool.f2434a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridDebugFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context, "context!!");
            boolean a2 = hybridDebugTool.a(context);
            HybridDebugTool hybridDebugTool2 = HybridDebugTool.f2434a;
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridDebugFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context2, "context!!");
            hybridDebugTool2.a(context2, !a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public static final h f3132a = new h();

        h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugTool.f2434a.a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public static final i f3133a = new i();

        i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugTool.f2434a.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public static final j f3134a = new j();

        j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugTool.f2434a.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k implements CompoundButton.OnCheckedChangeListener {
        k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugFragment.this.a().a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            Intent intent = new Intent();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridDebugFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null || (str = context.getPackageName()) == null) {
                str = "";
            }
            intent.setClassName(str, "com.bytedance.geckox.debugtool.ui.GeckoDebugMenuActivity");
            ZeusTransformUtils.startActivity(HybridDebugFragment.this, intent, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridDebugFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
            }
            new HybridDebugDialog((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite")).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridDebugFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite");
            String str = HybridDebugFragment.this.f3120c;
            Boolean bool = HybridDebugFragment.this.d;
            new HybridDebugConsoleDialog(activity, str, bool != null ? bool.booleanValue() : false).show();
        }
    }

    private final String b(String str) {
        Object obj;
        String valueOf;
        if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return "";
        }
        List matchResult = WebOfflineAnalyze.getMatchResult();
        Object obj2 = null;
        kotlin.jvm.internal.l.b(matchResult, "result");
        ListIterator listIterator = matchResult.listIterator(matchResult.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            String str2 = ((WebOfflineAnalyze.MatchResult) ZeusTransformUtils.preCheckCast(obj, WebOfflineAnalyze.MatchResult.class, "com.byted.broadcast.lite")).url;
            kotlin.jvm.internal.l.b(str2, "it.url");
            if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null).get(0), CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                break;
            }
        }
        WebOfflineAnalyze.MatchResult matchResult2 = (WebOfflineAnalyze.MatchResult) ZeusTransformUtils.preCheckCast(obj, WebOfflineAnalyze.MatchResult.class, "com.byted.broadcast.lite");
        if (matchResult2 == null || !matchResult2.match) {
            return "";
        }
        if (matchResult2.version == -1) {
            String str3 = matchResult2.msg;
            kotlin.jvm.internal.l.b(str3, "geckoMatchResult.msg");
            String str4 = (String) ZeusTransformUtils.preCheckCast(kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"/"}, false, 0, 6, (Object) null).get(0), String.class, "com.byted.broadcast.lite");
            ListIterator listIterator2 = matchResult.listIterator(matchResult.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                Object previous = listIterator2.previous();
                String str5 = ((WebOfflineAnalyze.MatchResult) ZeusTransformUtils.preCheckCast(previous, WebOfflineAnalyze.MatchResult.class, "com.byted.broadcast.lite")).msg;
                kotlin.jvm.internal.l.b(str5, "it.msg");
                if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str5, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    obj2 = previous;
                    break;
                }
            }
            matchResult2 = (WebOfflineAnalyze.MatchResult) ZeusTransformUtils.preCheckCast(obj2, WebOfflineAnalyze.MatchResult.class, "com.byted.broadcast.lite");
        }
        return (matchResult2 == null || (valueOf = String.valueOf(matchResult2.version)) == null) ? "" : valueOf;
    }

    public final String a(String str) {
        kotlin.jvm.internal.l.d(str, "eventName");
        return kotlin.jvm.internal.l.a(str, "onCheckServerVersionSuccess") ? "检查server版本数据成功" : kotlin.jvm.internal.l.a(str, "onUpdateFinish") ? "更新结束" : kotlin.jvm.internal.l.a(str, "onUpdateStart") ? "开始更新" : kotlin.jvm.internal.l.a(str, "onDownloadSuccess") ? "下载成功" : kotlin.jvm.internal.l.a(str, "onActivateSuccess") ? "激活成功" : kotlin.jvm.internal.l.a(str, "onUpdateSuccess") ? "更新成功" : kotlin.jvm.internal.l.a(str, "onDownloadProgress") ? "下载进度" : str;
    }

    public final TextView a(float f2) {
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = an.a(f2);
        marginLayoutParams.bottomMargin = an.a(f2);
        textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        textView.setTextSize(16.0f);
        textView.setLineSpacing(an.c(8.0f), 1.0f);
        return textView;
    }

    public final void a(String str, Map<String, ViewGroup> map, Object[] objArr) {
        Iterator it;
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "eventName");
        kotlin.jvm.internal.l.d(map2, "m");
        kotlin.jvm.internal.l.d(objArr, "args");
        if (!kotlin.jvm.internal.l.a(str, "onDownloadProgress")) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_scr_update_resource, "id", "ll_scr_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
            TextView a2 = a(16.0f);
            a2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(str), CharSequence.class, "com.byted.broadcast.lite"));
            a2.setTextSize(20.0f);
            a2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            linearLayout.addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"), 0);
        }
        if (kotlin.jvm.internal.l.a(str, "onCheckServerVersionSuccess")) {
            StringBuilder sb = new StringBuilder("当前资源信息\n");
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(objArr[0], Map.class, "com.byted.broadcast.lite");
            if (map3 != null) {
                Iterator it2 = map3.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    sb.append(kotlin.jvm.internal.l.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), "\n"));
                    List list = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite");
                    if (list != null) {
                        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it3.hasNext()) {
                            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it3.next(), Pair.class, "com.byted.broadcast.lite");
                            StringBuilder sb2 = new StringBuilder();
                            Long l2 = null;
                            if (pair != null) {
                                it = it2;
                                str2 = (String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite");
                            } else {
                                it = it2;
                                str2 = null;
                            }
                            sb2.append(str2);
                            sb2.append("  (");
                            if (pair != null) {
                                l2 = (Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, "com.byted.broadcast.lite");
                            }
                            sb2.append(l2);
                            sb2.append(")\n");
                            sb.append(sb2.toString());
                            it2 = it;
                        }
                    }
                    it2 = it2;
                }
            }
            sb.append("\nserver下发资源信息");
            Object obj = objArr[1];
            if (obj == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonObject");
            }
            Set keySet = ((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite")).keySet();
            kotlin.jvm.internal.l.b(keySet, "(args[1] as JsonObject).keySet()");
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it4.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, "com.byted.broadcast.lite");
                sb.append(str3 + "\n");
                Object obj2 = objArr[1];
                if (obj2 == null) {
                    throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonObject");
                }
                JsonElement jsonElement = ((JsonObject) ZeusTransformUtils.preCheckCast(obj2, JsonObject.class, "com.byted.broadcast.lite")).get(str3);
                if (jsonElement == null) {
                    throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonArray");
                }
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement, JsonArray.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it5.hasNext()) {
                    JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(it5.next(), JsonElement.class, "com.byted.broadcast.lite");
                    if (jsonElement2 != null) {
                        JsonObject jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast(jsonElement2, JsonObject.class, "com.byted.broadcast.lite");
                        sb.append(jsonObject.get("channel") + "  (" + jsonObject.get("package_version") + ")\n");
                    } else {
                        throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonObject");
                    }
                }
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_scr_update_resource, "id", "ll_scr_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
            TextView a3 = a(0.0f);
            a3.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
            linearLayout2.addView((View) ZeusTransformUtils.preCheckCast(a3, View.class, "com.byted.broadcast.lite"), 1);
            return;
        }
        if (kotlin.jvm.internal.l.a(str, "onUpdateStart") || kotlin.jvm.internal.l.a(str, "onDownloadSuccess") || kotlin.jvm.internal.l.a(str, "onActivateSuccess") || kotlin.jvm.internal.l.a(str, "onUpdateSuccess")) {
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_scr_update_resource, "id", "ll_scr_update_resource")), LinearLayout.class, "com.byted.broadcast.lite");
            TextView a4 = a(0.0f);
            Object obj3 = objArr[0];
            if (obj3 == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonObject");
            }
            JsonObject jsonObject2 = (JsonObject) ZeusTransformUtils.preCheckCast(obj3, JsonObject.class, "com.byted.broadcast.lite");
            a4.setText((CharSequence) ZeusTransformUtils.preCheckCast(jsonObject2.get("channel") + "  (" + jsonObject2.get("package_version") + ')', CharSequence.class, "com.byted.broadcast.lite"));
            linearLayout3.addView((View) ZeusTransformUtils.preCheckCast(a4, View.class, "com.byted.broadcast.lite"), 1);
            return;
        }
        if (kotlin.jvm.internal.l.a(str, "onDownloadProgress")) {
            Object obj4 = objArr[0];
            if (obj4 == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonObject");
            }
            JsonObject jsonObject3 = (JsonObject) ZeusTransformUtils.preCheckCast(obj4, JsonObject.class, "com.byted.broadcast.lite");
            JsonElement jsonElement3 = jsonObject3.get("channel");
            if (jsonElement3 == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.google.gson.JsonPrimitive");
            }
            String asString = ((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement3, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsString();
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(map2.get(asString), ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup == null) {
                LinearLayout linearLayout4 = new LinearLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                linearLayout4.setOrientation(1);
                TextView a5 = a(16.0f);
                a5.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(str), CharSequence.class, "com.byted.broadcast.lite"));
                a5.setTextSize(20.0f);
                a5.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                linearLayout4.addView((View) ZeusTransformUtils.preCheckCast(a5, View.class, "com.byted.broadcast.lite"));
                TextView a6 = a(0.0f);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(jsonObject3.get("channel"));
                sb3.append("  (");
                sb3.append(jsonObject3.get("package_version"));
                sb3.append(")  ");
                Object obj5 = objArr[2];
                if (obj5 == null) {
                    throw new kotlin.u("null cannot be cast to non-null type kotlin.Long");
                }
                float longValue = ((float) ((Long) ZeusTransformUtils.preCheckCast(obj5, Long.class, "com.byted.broadcast.lite")).longValue()) * 1.0f;
                Object obj6 = objArr[1];
                if (obj6 != null) {
                    sb3.append((longValue / ((float) ((Long) ZeusTransformUtils.preCheckCast(obj6, Long.class, "com.byted.broadcast.lite")).longValue())) * 100);
                    sb3.append('%');
                    a6.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb3.toString(), CharSequence.class, "com.byted.broadcast.lite"));
                    linearLayout4.addView((View) ZeusTransformUtils.preCheckCast(a6, View.class, "com.byted.broadcast.lite"));
                    kotlin.jvm.internal.l.b(asString, "channel");
                    map2.put(asString, linearLayout4);
                    ((LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_scr_update_resource, "id", "ll_scr_update_resource")), LinearLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(linearLayout4, View.class, "com.byted.broadcast.lite"), 0);
                    return;
                }
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Long");
            }
            View childAt = viewGroup.getChildAt(1);
            if (childAt == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.widget.TextView");
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(childAt, TextView.class, "com.byted.broadcast.lite");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(jsonObject3.get("channel"));
            sb4.append("  (");
            sb4.append(jsonObject3.get("package_version"));
            sb4.append(")  ");
            Object obj7 = objArr[2];
            if (obj7 == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Long");
            }
            float longValue2 = ((float) ((Long) ZeusTransformUtils.preCheckCast(obj7, Long.class, "com.byted.broadcast.lite")).longValue()) * 1.0f;
            Object obj8 = objArr[1];
            if (obj8 == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Long");
            }
            sb4.append((longValue2 / ((float) ((Long) ZeusTransformUtils.preCheckCast(obj8, Long.class, "com.byted.broadcast.lite")).longValue())) * 100);
            sb4.append('%');
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb4.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
