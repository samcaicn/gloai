package com.bytedance.android.annie.c.dialog;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: DialogHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/container/dialog/DialogHelper;", "", "()V", "isInPullDownCloseWhiteList", "", "url", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DialogHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final DialogHelper f1272a = new DialogHelper();

    private DialogHelper() {
    }

    @JvmStatic
    public static final boolean a(String str) {
        l.d(str, "url");
        d<List<String>> dVar = a.f;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_NEW_PANEL_ALLOW_LIST");
        List<String> a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.L…EW_PANEL_ALLOW_LIST.value");
        List list = (List) ZeusTransformUtils.preCheckCast(a2, List.class, "com.byted.broadcast.lite");
        if (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (!n.b(str2, "http", false, 2, (Object) null)) {
                    str2 = "http://" + str2;
                }
                Uri parse = Uri.parse(str2);
                if (parse != null && parse.getPath() != null && parse.getHost() != null) {
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(parse.getPath(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                        String path = parse.getPath();
                        if (path == null) {
                            l.a();
                        }
                        if (!n.c(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                            continue;
                        }
                    }
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(parse.getHost(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        return true;
                    }
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                    String host = parse.getHost();
                    if (host == null) {
                        l.a();
                    }
                    if (n.c(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast(host, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
