package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.live.base.model.ImageModel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextImageModel extends ImageModel {
    public static final int TYPE_FANS_GROUP = 1;
    public static final int TYPE_FRATERNITY = 4;
    public static final int TYPE_LOCAL_RES = 2;
    public static final int TYPE_NOBLE = 3;
    private int color;
    private String content;
    private int res;
    private int type;

    public TextImageModel(ImageModel imageModel, int i) {
        setAvgColor(imageModel.getAvgColor());
        setUri(imageModel.getUri());
        setUrls(imageModel.getUrls());
        setWidth(imageModel.getWidth());
        setHeight(imageModel.getHeight());
        setColor(0);
        this.type = i;
    }

    public TextImageModel(int i) {
        this.type = 2;
        this.res = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getType() {
        return this.type;
    }

    public int getRes() {
        return this.res;
    }

    public void setRes(int i) {
        this.res = i;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int i) {
        this.color = i;
    }
}
