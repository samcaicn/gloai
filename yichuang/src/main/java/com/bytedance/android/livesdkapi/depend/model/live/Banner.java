package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Banner {
    public static final int TYPE_ACTION_FULL_WEB = 2;
    public static final int TYPE_ACTION_HALF_WEB = 3;
    public static final int TYPE_ACTION_SCHEMA = 1;
    public static final int TYPE_ACTIVITY = 6;
    public static final int TYPE_TASK_GIFT = 30;

    @SerializedName("action_type")
    private int actionType;

    @SerializedName("avg_color")
    private String avgColor;

    @SerializedName("extra")
    private String extra;
    private JsonObject extraJson;

    @SerializedName("height")
    private int height;

    @SerializedName("id")
    private long id;

    @SerializedName("priority")
    private int priority;

    @SerializedName("schema_url")
    private String schemaUrl;

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    private String text;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private String title;

    @SerializedName(AppConstants.BUNDLE_URI)
    private String uri;

    @SerializedName("url_list")
    private List<String> urlList;

    @SerializedName("width")
    private int width;

    public String getAvgColor() {
        return this.avgColor;
    }

    public void setAvgColor(String str) {
        this.avgColor = str;
    }

    public ImageModel getImageModel() {
        String str;
        List<String> list = this.urlList;
        if (list == null || (str = this.uri) == null) {
            return null;
        }
        return new ImageModel(str, list);
    }

    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public void setUrlList(List<String> list) {
        this.urlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getUri() {
        return this.uri;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }

    public JsonObject getExtra() {
        if (this.extraJson == null) {
            try {
                this.extraJson = new JsonParser().parse(this.extra).getAsJsonObject();
            } catch (Exception unused) {
                this.extraJson = new JsonObject();
            }
        }
        return this.extraJson;
    }

    public void setExtra(String str) {
        this.extra = str;
        this.extraJson = null;
    }

    public boolean equalWithBanner(Banner banner) {
        if (this == banner) {
            return true;
        }
        if (banner == null || this.id != banner.id || !StringUtils.equal(this.title, banner.title) || !StringUtils.equal(this.uri, banner.uri) || !StringUtils.equal(this.schemaUrl, banner.schemaUrl) || !StringUtils.equal(this.text, banner.text) || this.width != banner.width || this.height != banner.height) {
            return false;
        }
        List<String> list = this.urlList;
        if (list == null && banner.urlList != null) {
            return false;
        }
        if (list != null && banner.urlList == null) {
            return false;
        }
        if (list == null && banner.urlList == null) {
            return true;
        }
        if (list.size() != banner.urlList.size() || this.actionType != banner.actionType || this.priority != banner.priority) {
            return false;
        }
        for (int i = 0; i < this.urlList.size(); i++) {
            if (!StringUtils.equal((String) ZeusTransformUtils.preCheckCast(this.urlList.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(banner.urlList.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
        }
        return StringUtils.equal(this.extra, banner.extra);
    }

    public int getActionType() {
        return this.actionType;
    }

    public void setActionType(int i) {
        this.actionType = i;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int i) {
        this.priority = i;
    }
}
