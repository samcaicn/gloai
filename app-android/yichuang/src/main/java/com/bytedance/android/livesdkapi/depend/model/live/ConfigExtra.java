package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ConfigExtra.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/live/ConfigExtra;", "", "()V", "extra", "", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "gameId", "", "getGameId", "()I", "setGameId", "(I)V", "kind", "Lcom/bytedance/android/livesdkapi/depend/model/live/GameKind;", "getKind", "()Lcom/bytedance/android/livesdkapi/depend/model/live/GameKind;", "setKind", "(Lcom/bytedance/android/livesdkapi/depend/model/live/GameKind;)V", "Extra", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ConfigExtra {

    @SerializedName("config_extra")
    private String extra;

    @SerializedName("game_id")
    private int gameId = -1;

    @SerializedName("game_kind")
    private GameKind kind;

    public final int getGameId() {
        return this.gameId;
    }

    public final void setGameId(int i) {
        this.gameId = i;
    }

    public final GameKind getKind() {
        return this.kind;
    }

    public final void setKind(GameKind gameKind) {
        this.kind = gameKind;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    /* compiled from: ConfigExtra.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/live/ConfigExtra$Extra;", "", "isShow", "", "legalText", "", "(ILjava/lang/String;)V", "()I", "getLegalText", "()Ljava/lang/String;", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Extra {

        @SerializedName("show_legal_text")
        private final int isShow;

        @SerializedName("legal_text")
        private final String legalText;

        public Extra(int i, String str) {
            l.d(str, "legalText");
            this.isShow = i;
            this.legalText = str;
        }

        public /* synthetic */ Extra(int i, String str, int i2, g gVar) {
            this(i, (i2 & 2) != 0 ? "" : str);
        }

        public final String getLegalText() {
            return this.legalText;
        }

        /* renamed from: isShow, reason: from getter */
        public final int getIsShow() {
            return this.isShow;
        }
    }
}
