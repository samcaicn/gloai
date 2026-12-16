package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RecreationItem {
    public static final int ID_DRIVE = 2;
    public static final int ID_TURN_TABLE = 1;

    @SerializedName("description")
    private String description;

    @SerializedName("highlighted_drive_icon_url")
    private String driveNewIcon;

    @SerializedName("icon_url")
    private String iconUrl;

    @SerializedName("id")
    private int id;

    @SerializedName("red_dot")
    private int redDotId;

    @SerializedName("schema_url")
    private String schemaUrl;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getRedDotId() {
        return this.redDotId;
    }

    public void setRedDotId(int i) {
        this.redDotId = i;
    }

    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public String getDriveNewIcon() {
        return this.driveNewIcon;
    }

    public void setDriveNewIcon(String str) {
        this.driveNewIcon = str;
    }
}
