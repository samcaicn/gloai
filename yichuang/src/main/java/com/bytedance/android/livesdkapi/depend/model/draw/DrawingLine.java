package com.bytedance.android.livesdkapi.depend.model.draw;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: DrawingLine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingLine;", "", "()V", "color", "", "getColor", "()Ljava/lang/Long;", "setColor", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "points", "", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingPoint;", "getPoints", "()Ljava/util/List;", "setPoints", "(Ljava/util/List;)V", "width", "", "getWidth", "()F", "setWidth", "(F)V", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DrawingLine {

    @SerializedName("points")
    private List<DrawingPoint> points;

    @SerializedName("color")
    private Long color = 4278190080L;

    @SerializedName("width")
    private float width = 2.0f;

    public final List<DrawingPoint> getPoints() {
        return this.points;
    }

    public final void setPoints(List<DrawingPoint> list) {
        this.points = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Long getColor() {
        return this.color;
    }

    public final void setColor(Long l) {
        this.color = l;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public String toString() {
        return "DrawingLine(points=" + String.valueOf(this.points) + ", color=" + this.color + ", width=" + this.width + ')';
    }
}
