package com.yunke.common.net.request;
public class RecommendMaterialBody implements com.yunke.common.net.request.Body {
    private String material_list;
    private String selected_material;
    private String sentence;
    private String userId;

    public RecommendMaterialBody()
    {
        return;
    }

    public String getSelected_material()
    {
        return this.selected_material;
    }

    public String getSentence()
    {
        return this.sentence;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public com.yunke.common.net.request.RecommendMaterialBody material_list(String p1)
    {
        this.material_list = p1;
        return this;
    }

    public com.yunke.common.net.request.RecommendMaterialBody selected_material(String p1)
    {
        this.selected_material = p1;
        return this;
    }

    public com.yunke.common.net.request.RecommendMaterialBody sentence(String p1)
    {
        this.sentence = p1;
        return this;
    }

    public void setSelected_material(String p1)
    {
        this.selected_material = p1;
        return;
    }

    public void setSentence(String p1)
    {
        this.sentence = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public com.yunke.common.net.request.RecommendMaterialBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
