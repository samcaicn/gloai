package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SeiAppData {
    public static final int VERSION = 2;

    @SerializedName("canvas")
    private SeiCanvas canvas;

    @SerializedName("channel_id")
    private String channelId;

    @SerializedName("count")
    private long count;

    @SerializedName("grids")
    private List<SeiRegion> grids;

    @SerializedName("style")
    private int style;

    @SerializedName("sub_scene")
    private int subScene;

    @SerializedName("timestamp")
    private long timestamp;

    @SerializedName("vendor")
    private String vendor;

    @SerializedName("ver")
    private int version;

    public String getVendor() {
        return this.vendor;
    }

    @SerializedName("vendor")
    public void setVendor(String str) {
        this.vendor = str;
    }

    public int getVersion() {
        return this.version;
    }

    public int getStyle() {
        return this.style;
    }

    @SerializedName("ver")
    public void setVersion(int i) {
        this.version = i;
    }

    public List<SeiRegion> getGrids() {
        return this.grids;
    }

    @SerializedName("grids")
    public void setGrids(List<SeiRegion> list) {
        this.grids = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public long getCount() {
        return this.count;
    }

    @SerializedName("count")
    public void setCount(long j) {
        this.count = j;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    @SerializedName("timestamp")
    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public SeiCanvas getCanvas() {
        SeiCanvas seiCanvas = this.canvas;
        return seiCanvas == null ? new SeiCanvas() : seiCanvas;
    }

    public void setCanvas(SeiCanvas seiCanvas) {
        this.canvas = seiCanvas;
    }

    public void setSubScene(int i) {
        this.subScene = i;
    }

    public int getSubScene() {
        return this.subScene;
    }

    public void setStyle(int i) {
        this.style = i;
    }
}
