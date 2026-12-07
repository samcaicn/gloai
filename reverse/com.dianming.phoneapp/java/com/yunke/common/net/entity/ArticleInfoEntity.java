package com.yunke.common.net.entity;
public class ArticleInfoEntity implements x2.b {
    private String author;
    private String authorImg;
    private java.util.List browers;
    private String cover;
    private String createTime;
    private String id;
    private Long readUserNum;
    private String title;
    private Long useNum;

    public ArticleInfoEntity()
    {
        return;
    }

    public String getAuthor()
    {
        return this.author;
    }

    public String getAuthorImg()
    {
        return this.authorImg;
    }

    public java.util.List getBrowers()
    {
        return this.browers;
    }

    public String getCover()
    {
        return this.cover;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getId()
    {
        return this.id;
    }

    public Long getReadUserNum()
    {
        return this.readUserNum;
    }

    public String getTitle()
    {
        return this.title;
    }

    public Long getUseNum()
    {
        return this.useNum;
    }

    public void setAuthor(String p1)
    {
        this.author = p1;
        return;
    }

    public void setAuthorImg(String p1)
    {
        this.authorImg = p1;
        return;
    }

    public void setBrowers(java.util.List p1)
    {
        this.browers = p1;
        return;
    }

    public void setCover(String p1)
    {
        this.cover = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setReadUserNum(Long p1)
    {
        this.readUserNum = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setUseNum(Long p1)
    {
        this.useNum = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ArticleInfoEntity{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", title=\'");
        v0_1.append(this.title);
        v0_1.append(39);
        v0_1.append(", cover=\'");
        v0_1.append(this.cover);
        v0_1.append(39);
        v0_1.append(", author=\'");
        v0_1.append(this.author);
        v0_1.append(39);
        v0_1.append(", createTime=\'");
        v0_1.append(this.createTime);
        v0_1.append(39);
        v0_1.append(", readUserNum=");
        v0_1.append(this.readUserNum);
        v0_1.append(", useNum=");
        v0_1.append(this.useNum);
        v0_1.append(125);
        return v0_1.toString();
    }
}
