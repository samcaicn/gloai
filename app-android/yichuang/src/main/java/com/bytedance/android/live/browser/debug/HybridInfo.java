package com.bytedance.android.live.browser.debug;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.browser.debug.HybridJsbTools;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: HybridInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0007J\n\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\fH\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0007J\b\u0010\u0019\u001a\u00020\u0015H\u0007J\b\u0010\u001a\u001a\u00020\u0015H\u0007¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/debug/HybridInfo;", "", "()V", "canStart", "", "getCurrentJsbInfo", "", "Lcom/bytedance/android/live/browser/debug/HybridJsbTools$DebugJsbInfo;", "isLynx", "getCurrentParseSchema", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "getErrorSchemaKey", "", "originSchema", "getJsbAuth", "url", "getPageLoadInfo", "isSubDomain", "host", "parent", "onPageError", "", "errorCode", "", "description", "onPageFinish", "onPagerStart", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridInfo {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridInfo f2441a = new HybridInfo();

    private HybridInfo() {
    }

    private final boolean e() {
        return k.a();
    }

    @JvmStatic
    public static final List<String> a(String str, boolean z) {
        if (f2441a.e()) {
            return SchemaCheck.a(str, z);
        }
        return null;
    }

    @JvmStatic
    public static final boolean a(String str) {
        List<String> a2 = LiveBrowserDomainUtils.f2491a.a();
        Uri parse = Uri.parse(str);
        l.b(parse, "uri");
        if (parse.getHost() != null) {
            Iterator<String> it = a2.iterator();
            while (it.hasNext()) {
                if (a(parse.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final BaseHybridParamVo a() {
        if (e()) {
            return HybridJsbTools.a();
        }
        return null;
    }

    @JvmStatic
    private static final boolean a(String str, String str2) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || str.length() < str2.length() || !n.c(str, str2, false, 2, (Object) null)) {
            return false;
        }
        if (!l.a(str2, str)) {
            if (!n.c(str, '.' + str2, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final List<HybridJsbTools.DebugJsbInfo> a(boolean z) {
        if (f2441a.e()) {
            return HybridJsbTools.a(z);
        }
        return null;
    }

    @JvmStatic
    public static final void b() {
        if (f2441a.e()) {
            HybridJsbTools.b();
        }
    }

    public static /* synthetic */ void a(int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -9999;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        a(i, str);
    }

    @JvmStatic
    public static final void a(int i, String str) {
        if (f2441a.e()) {
            HybridJsbTools.a(i, str);
        }
    }

    @JvmStatic
    public static final void c() {
        if (f2441a.e()) {
            HybridJsbTools.c();
        }
    }

    @JvmStatic
    public static final String d() {
        return HybridJsbTools.d();
    }
}
