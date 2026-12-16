package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivityNotifyBean {
    private String anniu_text;
    private String anniu_to_where;
    private String content;
    private int count_down;
    private int id;
    private int interval;
    private String pic_url;
    private int push_count;
    private int push_count_type;
    private String title;
    private int to_type;
    private int type;

    public String getAnniu_text() {
        return this.anniu_text;
    }

    public String getAnniu_to_where() {
        return this.anniu_to_where;
    }

    public String getContent() {
        return this.content;
    }

    public int getCount_down() {
        return this.count_down;
    }

    public int getId() {
        return this.id;
    }

    public int getInterval() {
        return this.interval;
    }

    public String getPic_url() {
        return this.pic_url;
    }

    public int getPush_count() {
        return this.push_count;
    }

    public int getPush_count_type() {
        return this.push_count_type;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTo_type() {
        return this.to_type;
    }

    public int getType() {
        return this.type;
    }

    public void setAnniu_text(String str) {
        this.anniu_text = str;
    }

    public void setAnniu_to_where(String str) {
        this.anniu_to_where = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCount_down(int i) {
        this.count_down = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setInterval(int i) {
        this.interval = i;
    }

    public void setPic_url(String str) {
        this.pic_url = str;
    }

    public void setPush_count(int i) {
        this.push_count = i;
    }

    public void setPush_count_type(int i) {
        this.push_count_type = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTo_type(int i) {
        this.to_type = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "ActivityAndNotifacationEntity{id=" + this.id + ", type=" + this.type + ", title='" + this.title + "', content='" + this.content + "', to_type=" + this.to_type + ", push_count=" + this.push_count + ", push_count_type=" + this.push_count_type + ", anniu_to_where='" + this.anniu_to_where + "', count_down='" + this.count_down + "', interval=" + this.interval + ", pic_url=" + this.pic_url + ", anniu_text=" + this.anniu_text + '}';
    }
}
