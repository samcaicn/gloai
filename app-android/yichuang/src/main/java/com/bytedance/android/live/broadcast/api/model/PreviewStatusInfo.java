package com.bytedance.android.live.broadcast.api.model;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* compiled from: PreviewStatusInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/PreviewStatusInfo;", "Ljava/io/Serializable;", "()V", "commodityCount", "", "getCommodityCount", "()I", "setCommodityCount", "(I)V", "hasMiniAppPermission", "", "getHasMiniAppPermission", "()Z", "setHasMiniAppPermission", "(Z)V", "miniAppCount", "getMiniAppCount", "setMiniAppCount", "transformCardCount", "getTransformCardCount", "setTransformCardCount", NotificationCompat.CATEGORY_STATUS, "Companion", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreviewStatusInfo implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2369a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("permission")
    private boolean f2370b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("mini_app_count")
    private int f2371c;

    @SerializedName("commodityCount")
    private int d;

    @SerializedName("transformCardCount")
    private int e;

    /* compiled from: PreviewStatusInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/PreviewStatusInfo$Companion;", "", "()V", "COMMERCE_MINI_APP_STATUS_COMMERCE", "", "COMMERCE_MINI_APP_STATUS_DEFAULT", "COMMERCE_MINI_APP_STATUS_MINI_APP", "COMMERCE_MINI_APP_STATUS_TRANSFORM_CARD", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.broadcast.api.model.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF2370b() {
        return this.f2370b;
    }

    /* renamed from: b, reason: from getter */
    public final int getF2371c() {
        return this.f2371c;
    }

    /* renamed from: c, reason: from getter */
    public final int getD() {
        return this.d;
    }

    public final void a(int i) {
        this.e = i;
    }
}
