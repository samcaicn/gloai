package com.yunke.whats4b.bean;
public class WhatsAppMessage {
    private String chatRoomTalker;
    private String data;
    String friendUid;
    private boolean isComment;
    private boolean isTip;
    private String keyId;
    private int key_from_me;
    private String media_caption;
    private int media_duration;
    private String media_enc_hash;
    private String media_mine_type;
    private String media_name;
    private int media_size;
    private String media_url;
    private String media_wa_type;
    private String quotedId;
    private int status;
    private String timestamp;
    private String timezone;

    public WhatsAppMessage()
    {
        return;
    }

    public WhatsAppMessage(String p3, String p4, int p5, int p6, String p7, String p8, String p9, String p10, String p11, int p12, String p13, String p14, int p15, String p16, String p17, boolean p18, boolean p19, String p20, String p21)
    {
        this.keyId = p3;
        this.friendUid = p4;
        this.key_from_me = p5;
        this.status = p6;
        this.data = p7;
        this.timestamp = p8;
        this.media_url = p9;
        this.media_mine_type = p10;
        this.media_wa_type = p11;
        this.media_size = p12;
        this.media_name = p13;
        this.media_caption = p14;
        this.media_duration = p15;
        this.media_enc_hash = p16;
        this.quotedId = p17;
        this.isComment = p18;
        this.isTip = p19;
        this.chatRoomTalker = p20;
        this.timezone = p21;
        return;
    }

    public String getChatRoomTalker()
    {
        return this.chatRoomTalker;
    }

    public String getData()
    {
        return this.data;
    }

    public String getFriendUid()
    {
        return this.friendUid;
    }

    public String getKeyId()
    {
        return this.keyId;
    }

    public int getKey_from_me()
    {
        return this.key_from_me;
    }

    public String getMedia_caption()
    {
        return this.media_caption;
    }

    public int getMedia_duration()
    {
        return this.media_duration;
    }

    public String getMedia_enc_hash()
    {
        return this.media_enc_hash;
    }

    public String getMedia_mine_type()
    {
        return this.media_mine_type;
    }

    public String getMedia_name()
    {
        return this.media_name;
    }

    public int getMedia_size()
    {
        return this.media_size;
    }

    public String getMedia_url()
    {
        return this.media_url;
    }

    public String getMedia_wa_type()
    {
        return this.media_wa_type;
    }

    public String getQuotedId()
    {
        return this.quotedId;
    }

    public int getStatus()
    {
        return this.status;
    }

    public String getTimestamp()
    {
        return this.timestamp;
    }

    public String getTimezone()
    {
        return this.timezone;
    }

    public boolean isComment()
    {
        return this.isComment;
    }

    public boolean isTip()
    {
        return this.isTip;
    }

    public void setChatRoomTalker(String p1)
    {
        this.chatRoomTalker = p1;
        return;
    }

    public void setComment(boolean p1)
    {
        this.isComment = p1;
        return;
    }

    public void setData(String p1)
    {
        this.data = p1;
        return;
    }

    public void setFriendUid(String p1)
    {
        this.friendUid = p1;
        return;
    }

    public void setKeyId(String p1)
    {
        this.keyId = p1;
        return;
    }

    public void setKey_from_me(int p1)
    {
        this.key_from_me = p1;
        return;
    }

    public void setMedia_caption(String p1)
    {
        this.media_caption = p1;
        return;
    }

    public void setMedia_duration(int p1)
    {
        this.media_duration = p1;
        return;
    }

    public void setMedia_enc_hash(String p1)
    {
        this.media_enc_hash = p1;
        return;
    }

    public void setMedia_mine_type(String p1)
    {
        this.media_mine_type = p1;
        return;
    }

    public void setMedia_name(String p1)
    {
        this.media_name = p1;
        return;
    }

    public void setMedia_size(int p1)
    {
        this.media_size = p1;
        return;
    }

    public void setMedia_url(String p1)
    {
        this.media_url = p1;
        return;
    }

    public void setMedia_wa_type(String p1)
    {
        this.media_wa_type = p1;
        return;
    }

    public void setQuotedId(String p1)
    {
        this.quotedId = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setTimestamp(String p1)
    {
        this.timestamp = p1;
        return;
    }

    public void setTimezone(String p1)
    {
        this.timezone = p1;
        return;
    }

    public void setTip(boolean p1)
    {
        this.isTip = p1;
        return;
    }
}
