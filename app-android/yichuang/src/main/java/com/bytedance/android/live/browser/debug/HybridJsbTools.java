package com.bytedance.android.live.browser.debug;

import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: HybridJsbTools.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u000212B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000eH\u0007J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000eH\u0007J\b\u0010\u001e\u001a\u00020\tH\u0002J\u0012\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\"2\u0006\u0010#\u001a\u00020\tH\u0007J\n\u0010$\u001a\u0004\u0018\u00010\u0012H\u0007J\n\u0010%\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004H\u0007J\u0012\u0010'\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u001c\u0010(\u001a\u00020\u00142\b\b\u0002\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010,\u001a\u00020\u0014H\u0007J\b\u0010-\u001a\u00020\u0014H\u0007J\b\u0010.\u001a\u00020\u0014H\u0002J\u001e\u0010/\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/browser/debug/HybridJsbTools;", "", "()V", "TAG", "", "TAG_JSB", "currentUrl", "errorDes", "isPageError", "", "isPageFinished", "isPageStart", "list", "", "Lcom/bytedance/android/live/browser/debug/HybridJsbTools$DebugJsbInfo;", "lynxList", "Lcom/bytedance/android/live/browser/debug/HybridJsbTools$LynxDebugJsbInfo;", "mHybridParamVo", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "addLynxRequestJsCall", "", "jsCall", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "addLynxResultJsCall", "jsbCallBackInfo", "data", "Lorg/json/JSONObject;", "addRequestJsbCallInfo", "jsbInfo", "addResultJsbCallInfo", "canStart", "finishRecord", "url", "getCurrentJsbInfo", "", "isLynx", "getCurrentSchemaInfo", "getDesInfo", "getResultFromLoadUrl", "mergeExitsJsbInfo", "onPageError", "errorCode", "", "description", "onPageFinish", "onPagerStart", "startLogcatInfo", "startRecordInfo", "hybridParamVo", "DebugJsbInfo", "LynxDebugJsbInfo", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridJsbTools {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridJsbTools f2442a;

    /* renamed from: b, reason: collision with root package name */
    private static String f2443b;

    /* renamed from: c, reason: collision with root package name */
    private static List<DebugJsbInfo> f2444c;
    private static List<LynxDebugJsbInfo> d;
    private static BaseHybridParamVo e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static String i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridJsbTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/debug/HybridJsbTools$DebugJsbInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<DebugJsbInfo> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2451a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((DebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, DebugJsbInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(DebugJsbInfo debugJsbInfo) {
            l.b(debugJsbInfo, "it");
            HybridJsbTools.a(debugJsbInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridJsbTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f2452a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            a.c("DebugHybridTools_JSB", String.valueOf(th != null ? th.getMessage() : null));
        }
    }

    static {
        HybridJsbTools hybridJsbTools = new HybridJsbTools();
        f2442a = hybridJsbTools;
        f2443b = "";
        f2444c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        i = "";
        hybridJsbTools.f();
    }

    private HybridJsbTools() {
    }

    private final boolean e() {
        return k.a() && (l.a(f2443b, "") ^ true);
    }

    @JvmStatic
    public static final void a(String str, BaseHybridParamVo baseHybridParamVo) {
        if (k.a()) {
            f2443b = str;
            e = baseHybridParamVo;
        }
    }

    @JvmStatic
    public static final void a(String str) {
        f2444c.clear();
        d.clear();
        f2443b = "";
        e = (BaseHybridParamVo) ZeusTransformUtils.preCheckCast((Object) null, BaseHybridParamVo.class, "com.byted.broadcast.lite");
        f = false;
        h = false;
        g = false;
        a.c("DebugHybridTools", "finishRecord");
    }

    @JvmStatic
    public static final void a(DebugJsbInfo debugJsbInfo) {
        l.d(debugJsbInfo, "jsbInfo");
        HybridJsbTools hybridJsbTools = f2442a;
        if (hybridJsbTools.e()) {
            DebugJsbInfo c2 = hybridJsbTools.c(debugJsbInfo);
            if (c2 != null) {
                f2444c.add(c2);
            }
            a.c("DebugHybridTools", "addRequestJsbCallInfo-> jsbInfo=" + c2);
        }
    }

    @JvmStatic
    public static final void a(x xVar) {
        String str;
        Object obj;
        l.d(xVar, "jsCall");
        if (f2442a.e()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (l.a(((LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, LynxDebugJsbInfo.class, "com.byted.broadcast.lite")).getJsCall(), xVar)) {
                        break;
                    }
                }
            }
            if (((LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, LynxDebugJsbInfo.class, "com.byted.broadcast.lite")) == null) {
                d.add(new LynxDebugJsbInfo(xVar, str, 2, str));
            }
            a.c("DebugHybridTools", "lynx-> jsbInfo=" + xVar);
        }
    }

    @JvmStatic
    public static final void a(String str, x xVar) {
        Object obj;
        l.d(str, "jsbCallBackInfo");
        l.d(xVar, "jsCall");
        if (f2442a.e()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (l.a(((LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, LynxDebugJsbInfo.class, "com.byted.broadcast.lite")).getJsCall(), xVar)) {
                        break;
                    }
                }
            }
            LynxDebugJsbInfo lynxDebugJsbInfo = (LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, LynxDebugJsbInfo.class, "com.byted.broadcast.lite");
            if (lynxDebugJsbInfo != null) {
                d.remove(lynxDebugJsbInfo);
                d.add(new LynxDebugJsbInfo(xVar, str));
            }
            a.c("DebugHybridTools", "lynx-> jsbInfo=" + xVar + "，callackinfo " + str);
        }
    }

    @JvmStatic
    public static final void b(DebugJsbInfo debugJsbInfo) {
        l.d(debugJsbInfo, "jsbInfo");
        HybridJsbTools hybridJsbTools = f2442a;
        if (hybridJsbTools.e()) {
            DebugJsbInfo c2 = hybridJsbTools.c(debugJsbInfo);
            if (c2 != null) {
                f2444c.add(c2);
            }
            a.c("DebugHybridTools", "addResultJsbCallInfo-> jsbInfo=" + c2);
        }
    }

    @JvmStatic
    public static final void b(String str) {
        l.d(str, "url");
        if (k.a() || n.b(str, "javascript:", false, 2, (Object) null)) {
            try {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                int length = charSequence.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else {
                        if (charSequence.charAt(i2) == '{') {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                int length2 = charSequence2.length() - 1;
                while (true) {
                    if (length2 < 0) {
                        length2 = -1;
                        break;
                    } else {
                        if (charSequence2.charAt(length2) == '}') {
                            break;
                        } else {
                            length2--;
                        }
                    }
                }
                if (i2 != -1 && length2 != -1) {
                    String substring = str.substring(i2, length2 + 1);
                    l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    JSONObject jSONObject = new JSONObject(substring);
                    String optString = jSONObject.optString("__callback_id");
                    JSONObject optJSONObject = jSONObject.optJSONObject("__params");
                    if (l.a(jSONObject.optString("__msg_type"), "callback")) {
                        a.c("DebugHybridTools", "getResultFromLoadUrl-> jsbInfo=" + optJSONObject + " ， url" + str);
                        l.b(optString, "callBackId");
                        b(new DebugJsbInfo(null, 0, optString, null, optJSONObject.toString(), 11, null));
                    }
                }
            } catch (Exception e2) {
                a.b("DebugHybridTools", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void f() {
        if (k.a()) {
            Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(c.f2450a, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(d.f2451a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.f2452a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridJsbTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "Lcom/bytedance/android/live/browser/debug/HybridJsbTools$DebugJsbInfo;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements ObservableOnSubscribe<DebugJsbInfo> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f2450a = new c();

        c() {
        }

        public final void subscribe(ObservableEmitter<DebugJsbInfo> observableEmitter) {
            int i;
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "it");
            Runtime.getRuntime().exec("logcat -c");
            Process exec = Runtime.getRuntime().exec("logcat");
            l.b(exec, "Runtime.getRuntime().exec(\"logcat\")");
            InputStream inputStream = exec.getInputStream();
            l.b(inputStream, "Runtime.getRuntime().exe…             .inputStream");
            Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(inputStream, kotlin.e.d.b), Reader.class, "com.byted.broadcast.lite");
            Reader reader2 = (Reader) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Reader.class, "com.byted.broadcast.lite");
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader2, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader2, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader2, 8192), Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                Iterator a2 = kotlin.io.n.a((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite")).a();
                while (a2.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(a2.next(), String.class, "com.byted.broadcast.lite");
                    if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("JsBridge2: Received call:", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                        int length = charSequence.length();
                        int i2 = 0;
                        while (true) {
                            i = -1;
                            if (i2 >= length) {
                                i2 = -1;
                                break;
                            } else {
                                if (charSequence.charAt(i2) == '{') {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                        int length2 = charSequence2.length() - 1;
                        while (true) {
                            if (length2 < 0) {
                                break;
                            }
                            if (charSequence2.charAt(length2) == '}') {
                                i = length2;
                                break;
                            }
                            length2--;
                        }
                        int i3 = i + 1;
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String substring = str.substring(i2, i3);
                        l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        JSONObject jSONObject = new JSONObject(substring);
                        Object obj = jSONObject.get("func");
                        if (obj == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        String str2 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                        Object obj2 = jSONObject.get("params");
                        if (obj2 == null) {
                            throw new u("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        JSONObject jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast(obj2, JSONObject.class, "com.byted.broadcast.lite");
                        String optString = jSONObject.optString("__callback_id");
                        l.b(optString, "callBackId");
                        observableEmitter2.onNext(new DebugJsbInfo(str2, 0, optString, jSONObject2.toString(), null, 18, null));
                    }
                }
                observableEmitter2.onComplete();
                ab abVar = ab.a;
                kotlin.io.c.a(closeable, th);
            } finally {
            }
        }
    }

    @JvmStatic
    public static final List<DebugJsbInfo> a(boolean z) {
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (!z) {
            IntProgression reversed = RangesKt.reversed((IntProgression) ZeusTransformUtils.preCheckCast(RangesKt.until(0, f2444c.size() - 1), IntProgression.class, "com.byted.broadcast.lite"));
            int first = reversed.getFirst();
            int last = reversed.getLast();
            int step = reversed.getStep();
            if (step < 0 ? first >= last : first <= last) {
                while (true) {
                    list.add(f2444c.get(first));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                LynxDebugJsbInfo lynxDebugJsbInfo = (LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(it.next(), LynxDebugJsbInfo.class, "com.byted.broadcast.lite");
                x jsCall = lynxDebugJsbInfo.getJsCall();
                if (jsCall != null) {
                    list.add(new DebugJsbInfo(jsCall.d, jsCall.a, null, jsCall.e, lynxDebugJsbInfo.getJsbCallBackInfo(), 4, null));
                }
            }
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            String jsbMethodName = ((DebugJsbInfo) ZeusTransformUtils.preCheckCast(obj, DebugJsbInfo.class, "com.byted.broadcast.lite")).getJsbMethodName();
            if (jsbMethodName != null && ((CharSequence) ZeusTransformUtils.preCheckCast(jsbMethodName, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final BaseHybridParamVo a() {
        return e;
    }

    /* compiled from: HybridJsbTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/browser/debug/HybridJsbTools$DebugJsbInfo;", "", "jsbMethodName", "", "statueCode", "", "callBackId", "jsbRequestParam", "jsbCallBackInfo", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallBackId", "()Ljava/lang/String;", "getJsbCallBackInfo", "getJsbMethodName", "getJsbRequestParam", "getStatueCode", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.c$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class DebugJsbInfo {

        /* renamed from: a, reason: collision with root package name and from toString */
        private final String jsbMethodName;

        /* renamed from: b, reason: collision with root package name and from toString */
        private final int statueCode;

        /* renamed from: c, reason: collision with root package name and from toString */
        private final String callBackId;

        /* renamed from: d, reason: from toString */
        private final String jsbRequestParam;

        /* renamed from: e, reason: from toString */
        private final String jsbCallBackInfo;

        public DebugJsbInfo() {
            this(null, 0, null, null, null, 31, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, DebugJsbInfo.class)) {
                return false;
            }
            DebugJsbInfo debugJsbInfo = (DebugJsbInfo) ZeusTransformUtils.preCheckCast(other, DebugJsbInfo.class, "com.byted.broadcast.lite");
            return l.a(this.jsbMethodName, debugJsbInfo.jsbMethodName) && this.statueCode == debugJsbInfo.statueCode && l.a(this.callBackId, debugJsbInfo.callBackId) && l.a(this.jsbRequestParam, debugJsbInfo.jsbRequestParam) && l.a(this.jsbCallBackInfo, debugJsbInfo.jsbCallBackInfo);
        }

        public int hashCode() {
            String str = this.jsbMethodName;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.statueCode) * 31;
            String str2 = this.callBackId;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.jsbRequestParam;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.jsbCallBackInfo;
            return hashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "DebugJsbInfo(jsbMethodName=" + this.jsbMethodName + ", statueCode=" + this.statueCode + ", callBackId=" + this.callBackId + ", jsbRequestParam=" + this.jsbRequestParam + ", jsbCallBackInfo=" + this.jsbCallBackInfo + ")";
        }

        public DebugJsbInfo(String str, int i, String str2, String str3, String str4) {
            l.d(str2, "callBackId");
            this.jsbMethodName = str;
            this.statueCode = i;
            this.callBackId = str2;
            this.jsbRequestParam = str3;
            this.jsbCallBackInfo = str4;
        }

        /* renamed from: a, reason: from getter */
        public final String getJsbMethodName() {
            return this.jsbMethodName;
        }

        /* renamed from: b, reason: from getter */
        public final int getStatueCode() {
            return this.statueCode;
        }

        /* renamed from: c, reason: from getter */
        public final String getCallBackId() {
            return this.callBackId;
        }

        /* renamed from: d, reason: from getter */
        public final String getJsbRequestParam() {
            return this.jsbRequestParam;
        }

        public /* synthetic */ DebugJsbInfo(String str, int i, String str2, String str3, String str4, int i2, g gVar) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? -100020 : i, (i2 & 4) != 0 ? "-1" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4);
        }

        /* renamed from: e, reason: from getter */
        public final String getJsbCallBackInfo() {
            return this.jsbCallBackInfo;
        }
    }

    /* compiled from: HybridJsbTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/debug/HybridJsbTools$LynxDebugJsbInfo;", "", "jsCall", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "jsbCallBackInfo", "", "(Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;Ljava/lang/String;)V", "getJsCall", "()Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "getJsbCallBackInfo", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.c$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class LynxDebugJsbInfo {

        /* renamed from: a, reason: collision with root package name and from toString */
        private final x jsCall;

        /* renamed from: b, reason: collision with root package name and from toString */
        private final String jsbCallBackInfo;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public LynxDebugJsbInfo() {
            /*
                r2 = this;
                r0 = 0
                r1 = 3
                r2.<init>(r0, r0, r1, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.debug.HybridJsbTools.LynxDebugJsbInfo.<init>():void");
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, LynxDebugJsbInfo.class)) {
                return false;
            }
            LynxDebugJsbInfo lynxDebugJsbInfo = (LynxDebugJsbInfo) ZeusTransformUtils.preCheckCast(other, LynxDebugJsbInfo.class, "com.byted.broadcast.lite");
            return l.a(this.jsCall, lynxDebugJsbInfo.jsCall) && l.a(this.jsbCallBackInfo, lynxDebugJsbInfo.jsbCallBackInfo);
        }

        public int hashCode() {
            x xVar = this.jsCall;
            int hashCode = (xVar != null ? xVar.hashCode() : 0) * 31;
            String str = this.jsbCallBackInfo;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "LynxDebugJsbInfo(jsCall=" + this.jsCall + ", jsbCallBackInfo=" + this.jsbCallBackInfo + ")";
        }

        public LynxDebugJsbInfo(x xVar, String str) {
            this.jsCall = xVar;
            this.jsbCallBackInfo = str;
        }

        public /* synthetic */ LynxDebugJsbInfo(x xVar, String str, int i, g gVar) {
            this((i & 1) != 0 ? (x) ZeusTransformUtils.preCheckCast((Object) null, x.class, "com.byted.broadcast.lite") : xVar, (i & 2) != 0 ? "" : str);
        }

        /* renamed from: a, reason: from getter */
        public final x getJsCall() {
            return this.jsCall;
        }

        /* renamed from: b, reason: from getter */
        public final String getJsbCallBackInfo() {
            return this.jsbCallBackInfo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final DebugJsbInfo c(DebugJsbInfo debugJsbInfo) {
        String str;
        int statueCode;
        String jsbRequestParam;
        String jsbCallBackInfo;
        List<DebugJsbInfo> list = f2444c;
        DebugJsbInfo debugJsbInfo2 = null;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                boolean z = true;
                if (!l.a(((DebugJsbInfo) ZeusTransformUtils.preCheckCast(next, DebugJsbInfo.class, "com.byted.broadcast.lite")).getCallBackId(), debugJsbInfo.getCallBackId()) || !(!l.a(debugJsbInfo.getCallBackId(), "")) || !(!l.a(debugJsbInfo.getCallBackId(), "0"))) {
                    z = false;
                }
                if (z) {
                    debugJsbInfo2 = next;
                    break;
                }
            }
            debugJsbInfo2 = (DebugJsbInfo) ZeusTransformUtils.preCheckCast(debugJsbInfo2, DebugJsbInfo.class, "com.byted.broadcast.lite");
        }
        if (debugJsbInfo2 == null) {
            return debugJsbInfo;
        }
        if (l.a(debugJsbInfo.getJsbMethodName(), "")) {
            str = "Jsb名称：" + debugJsbInfo2.getJsbMethodName();
        } else {
            str = "Jsb名称：" + debugJsbInfo.getJsbMethodName();
        }
        String str2 = str;
        if (debugJsbInfo.getStatueCode() == -100020) {
            statueCode = debugJsbInfo2.getStatueCode();
        } else {
            statueCode = debugJsbInfo.getStatueCode();
        }
        int i2 = statueCode;
        String callBackId = debugJsbInfo.getCallBackId();
        if (l.a(debugJsbInfo.getJsbRequestParam(), "")) {
            jsbRequestParam = debugJsbInfo2.getJsbRequestParam();
        } else {
            jsbRequestParam = debugJsbInfo.getJsbRequestParam();
        }
        String str3 = jsbRequestParam;
        if (l.a(debugJsbInfo.getJsbCallBackInfo(), "")) {
            jsbCallBackInfo = debugJsbInfo2.getJsbCallBackInfo();
        } else {
            jsbCallBackInfo = debugJsbInfo.getJsbCallBackInfo();
        }
        return new DebugJsbInfo(str2, i2, callBackId, str3, jsbCallBackInfo);
    }

    @JvmStatic
    public static final void b() {
        if (k.a()) {
            f = true;
        }
    }

    @JvmStatic
    public static final void a(int i2, String str) {
        String str2;
        if (k.a()) {
            if (i2 == -9999) {
                str2 = "code=" + i2 + ", msg=" + str;
            } else {
                str2 = "msg=" + str;
            }
            i = str2;
            g = true;
        }
    }

    @JvmStatic
    public static final void c() {
        if (k.a()) {
            h = true;
        }
    }

    @JvmStatic
    public static final String d() {
        if (!k.a()) {
            return "";
        }
        String str = f ? "onPageStart " : "";
        String str2 = h ? "onPageFinish " : "";
        if (!g) {
            return "页面加载情况：success，" + str + "->" + str2;
        }
        return "页面加载情况：error, 错误原因: " + i + '}';
    }
}
