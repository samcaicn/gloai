package com.bytedance.android.livesdkapi.broadcast;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StampInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 02\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u001e\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "extra", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfoExtra;", "getExtra", "()Lcom/bytedance/android/livesdkapi/broadcast/StampInfoExtra;", "setExtra", "(Lcom/bytedance/android/livesdkapi/broadcast/StampInfoExtra;)V", "icon", "Lcom/bytedance/android/live/base/model/ImageModel;", "getIcon", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setIcon", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "id", "getId", "setId", "logExtra", "getLogExtra", "setLogExtra", "openUrl", "getOpenUrl", "setOpenUrl", "status", "", "getStatus", "()I", "setStatus", "(I)V", "thumbnail", "getThumbnail", "setThumbnail", AppConstants.BUNDLE_TITLE, "getTitle", "setTitle", "type", "getType", "setType", "webUrl", "getWebUrl", "setWebUrl", "Companion", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StampInfo {
    private static int STATUS_DEFAULT;

    @SerializedName("extra")
    private StampInfoExtra extra;

    @SerializedName("icon")
    private ImageModel icon;

    @SerializedName("status")
    private int status;

    @SerializedName("thumbnail")
    private ImageModel thumbnail;

    @SerializedName("type")
    private int type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int STATUS_START = 1;
    private static int STATUS_OVER = 2;

    @SerializedName("id")
    private String id = "";

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private String title = "";

    @SerializedName(AppConstants.KEY_OPEN_URL)
    private String openUrl = "";

    @SerializedName("web_url")
    private String webUrl = "";

    @SerializedName("description")
    private String description = "";

    @SerializedName("log_extra")
    private String logExtra = "";

    /* compiled from: StampInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/broadcast/StampInfo$Companion;", "", "()V", "STATUS_DEFAULT", "", "getSTATUS_DEFAULT", "()I", "setSTATUS_DEFAULT", "(I)V", "STATUS_OVER", "getSTATUS_OVER", "setSTATUS_OVER", "STATUS_START", "getSTATUS_START", "setSTATUS_START", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getSTATUS_DEFAULT() {
            return StampInfo.STATUS_DEFAULT;
        }

        public final void setSTATUS_DEFAULT(int i) {
            StampInfo.STATUS_DEFAULT = i;
        }

        public final int getSTATUS_START() {
            return StampInfo.STATUS_START;
        }

        public final void setSTATUS_START(int i) {
            StampInfo.STATUS_START = i;
        }

        public final int getSTATUS_OVER() {
            return StampInfo.STATUS_OVER;
        }

        public final void setSTATUS_OVER(int i) {
            StampInfo.STATUS_OVER = i;
        }
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        l.d(str, "<set-?>");
        this.id = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        l.d(str, "<set-?>");
        this.title = str;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final void setOpenUrl(String str) {
        l.d(str, "<set-?>");
        this.openUrl = str;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final void setWebUrl(String str) {
        l.d(str, "<set-?>");
        this.webUrl = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        l.d(str, "<set-?>");
        this.description = str;
    }

    public final ImageModel getThumbnail() {
        return this.thumbnail;
    }

    public final void setThumbnail(ImageModel imageModel) {
        this.thumbnail = imageModel;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final ImageModel getIcon() {
        return this.icon;
    }

    public final void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }

    public final StampInfoExtra getExtra() {
        return this.extra;
    }

    public final void setExtra(StampInfoExtra stampInfoExtra) {
        this.extra = stampInfoExtra;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final void setLogExtra(String str) {
        l.d(str, "<set-?>");
        this.logExtra = str;
    }
}
