package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ChatResult {

    @SerializedName("background_image")
    private ImageModel background;

    @SerializedName("content")
    private String content;

    @SerializedName("display_text")
    private Text displayText;

    @SerializedName("fullscreen_text_color")
    private String fullScreenTextColor;

    @SerializedName("id")
    private long id;

    @SerializedName("msg_id")
    private long msgId;

    @SerializedName("user")
    private User user;

    public Text getDisplayText() {
        return this.displayText;
    }

    public void setDisplayText(Text text) {
        this.displayText = text;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public ImageModel getBackground() {
        return this.background;
    }

    public void setBackground(ImageModel imageModel) {
        this.background = imageModel;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFullScreenTextColor() {
        return this.fullScreenTextColor;
    }

    public void setFullScreenTextColor(String str) {
        this.fullScreenTextColor = str;
    }
}
