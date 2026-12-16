package com.bytedance.android.livesdkapi.depend.model.draw;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: DrawingSEIData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R&\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001e\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\b¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "", "()V", "canvasHeight", "", "getCanvasHeight", "()I", "setCanvasHeight", "(I)V", "canvasWidth", "getCanvasWidth", "setCanvasWidth", Api.KEY_DURATION, "getDuration", "setDuration", "extra", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingExtra;", "getExtra", "()Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingExtra;", "setExtra", "(Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingExtra;)V", "isFull", "", "()Z", "setFull", "(Z)V", "isZip", "setZip", "lines", "", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingLine;", "getLines", "()Ljava/util/List;", "setLines", "(Ljava/util/List;)V", "state", "getState", "setState", "time", "getTime", "setTime", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DrawingSEIData {

    @SerializedName(Api.KEY_DURATION)
    private int duration;

    @SerializedName("extra")
    private DrawingExtra extra;
    private boolean isZip;

    @SerializedName("lines")
    private List<DrawingLine> lines;

    @SerializedName("state")
    private int state;

    @SerializedName("time")
    private int time;

    @SerializedName("canvasWidth")
    private int canvasWidth = -1;

    @SerializedName("canvasHeight")
    private int canvasHeight = -1;
    private boolean isFull = true;

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final int getTime() {
        return this.time;
    }

    public final void setTime(int i) {
        this.time = i;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final List<DrawingLine> getLines() {
        return this.lines;
    }

    public final void setLines(List<DrawingLine> list) {
        this.lines = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final DrawingExtra getExtra() {
        return this.extra;
    }

    public final void setExtra(DrawingExtra drawingExtra) {
        this.extra = drawingExtra;
    }

    public final int getCanvasWidth() {
        return this.canvasWidth;
    }

    public final void setCanvasWidth(int i) {
        this.canvasWidth = i;
    }

    public final int getCanvasHeight() {
        return this.canvasHeight;
    }

    public final void setCanvasHeight(int i) {
        this.canvasHeight = i;
    }

    /* renamed from: isFull, reason: from getter */
    public final boolean getIsFull() {
        return this.isFull;
    }

    public final void setFull(boolean z) {
        this.isFull = z;
    }

    /* renamed from: isZip, reason: from getter */
    public final boolean getIsZip() {
        return this.isZip;
    }

    public final void setZip(boolean z) {
        this.isZip = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DrawingSEIData(state=");
        sb.append(this.state);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", lines=");
        List<DrawingLine> list = this.lines;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append(", extra=");
        sb.append(String.valueOf(this.extra));
        sb.append(',');
        sb.append(" canvasWidth=");
        sb.append(this.canvasWidth);
        sb.append(", canvasHeight=");
        sb.append(this.canvasHeight);
        sb.append(", isFull=");
        sb.append(this.isFull);
        sb.append(", isZip=");
        sb.append(this.isZip);
        sb.append(')');
        return sb.toString();
    }
}
