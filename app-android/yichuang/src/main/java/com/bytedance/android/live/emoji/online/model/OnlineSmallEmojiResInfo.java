package com.bytedance.android.live.emoji.online.model;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: OnlineSmallEmojiResInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0004H\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR&\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000e¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "Ljava/io/Serializable;", "()V", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "setDisplayName", "(Ljava/lang/String;)V", "id", "", "getId", "()J", "setId", "(J)V", "md5", "getMd5", "setMd5", "miniCover", "getMiniCover", "setMiniCover", "picFileDirPath", "getPicFileDirPath", "setPicFileDirPath", "resDirPath", "getResDirPath", "setResDirPath", "stickers", "", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmoji;", "getStickers", "()Ljava/util/List;", "setStickers", "(Ljava/util/List;)V", CJOuterPayManager.KEY_VERSION, "getVersion", "setVersion", "isValid", "", "toString", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlineSmallEmojiResInfo implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4222a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("id")
    private long f4223b;

    @SerializedName(CJOuterPayManager.KEY_VERSION)
    private long d;

    @SerializedName("stickers")
    private List<OnlineSmallEmoji> f;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("display_name")
    private String f4224c = "";

    @SerializedName("mini_cover")
    private String e = "";
    private String g = "";
    private String h = "";
    private String i = "";

    /* compiled from: OnlineSmallEmojiResInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo$Companion;", "", "()V", "serialVersionUID", "", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final List<OnlineSmallEmoji> a() {
        return this.f;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.g = str;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.h = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getI() {
        return this.i;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.i = str;
    }

    public final boolean c() {
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.f, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(this.g, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            return false;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            return ((CharSequence) ZeusTransformUtils.preCheckCast(this.i, CharSequence.class, "com.byted.broadcast.lite")).length() > 0;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OnlineSmallEmojiResInfo{md5=");
        sb.append(this.g);
        sb.append(", resDirPath=");
        sb.append(this.h);
        sb.append(", picFilePath=");
        sb.append(this.i);
        sb.append(", stickers=");
        List<OnlineSmallEmoji> list = this.f;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append('}');
        return sb.toString();
    }
}
