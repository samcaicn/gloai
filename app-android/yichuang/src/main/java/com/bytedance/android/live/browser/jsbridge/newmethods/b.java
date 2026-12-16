package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AddRedDotMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends com.bytedance.ies.web.jsbridge2.f<a, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (TextUtils.equals(aVar.f2912a, "toolbar")) {
            if (!TextUtils.equals(aVar.f2913b, "gift")) {
                return null;
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.p(1, 1));
            return null;
        }
        if (!TextUtils.equals(aVar.f2912a, "gift_panel") || !TextUtils.equals(aVar.f2913b, "prop")) {
            return null;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.p(2, 1));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddRedDotMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("type")
        String f2912a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("item")
        String f2913b;

        a() {
        }
    }
}
