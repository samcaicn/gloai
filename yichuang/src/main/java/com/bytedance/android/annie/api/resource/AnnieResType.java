package com.bytedance.android.annie.api.resource;

import androidx.core.os.EnvironmentCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AnnieResType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/api/resource/AnnieResType;", "", "tag", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "LYNX_TEMPLATE", "WEB_MAIN_RESOURCE", "COMPONENT", "EXTERNAL_JS", "STATIC", "LYNX_CHILD_RESOURCE", "WEB_CHILD_RESOURCE", "UNKNOWN", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum AnnieResType {
    LYNX_TEMPLATE("lynx_template"),
    WEB_MAIN_RESOURCE("web_main_resource"),
    COMPONENT("component"),
    EXTERNAL_JS("external_js"),
    STATIC("static"),
    LYNX_CHILD_RESOURCE("lynx_child_resource"),
    WEB_CHILD_RESOURCE("web_child_resource"),
    UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN);

    private final String j;

    public static AnnieResType valueOf(String str) {
        return (AnnieResType) ZeusTransformUtils.preCheckCast(Enum.valueOf(AnnieResType.class, str), AnnieResType.class, "com.byted.broadcast.lite");
    }

    AnnieResType(String str) {
        this.j = str;
    }
}
