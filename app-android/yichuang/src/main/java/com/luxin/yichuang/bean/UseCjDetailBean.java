package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjDetailBean {
    private String changjingJieshao;
    private String changjingJieshaoTitle;
    private List<Course> courseList;
    private String fengmian;
    private List<HomePageFile> fileList;
    private int id;
    private String peitaoSutaiTitle;
    private String ruheDajianTitle;
    private String ruheDajianVideo;
    private String shejiGongneng;
    private String shejiGongnengTitle;
    private String shiheRenqun;
    private String shiheRenqunTitle;
    private int sort;
    private String title;
    private String titleDetail;
    private List<LiveThemeBean> topics;
    private String video;
    private String xianguanJiaocheng;
    private String zhiboHuashu;
    private String zhiboHuashuDetail;
    private String zhiboHuashuTitle;
    private String zuixinanliTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Course {
        private String aid;
        private String cid;
        private int contentType;
        private String courseUrl;
        private Long createDate;
        private int id;
        private int osType;
        private String remark;
        private String title;
        private int type;
        private Long updateDate;

        public String getAid() {
            return this.aid;
        }

        public String getCid() {
            return this.cid;
        }

        public int getContentType() {
            return this.contentType;
        }

        public String getCourseUrl() {
            return this.courseUrl;
        }

        public Long getCreateDate() {
            return this.createDate;
        }

        public int getId() {
            return this.id;
        }

        public int getOsType() {
            return this.osType;
        }

        public String getRemark() {
            return this.remark;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        public Long getUpdateDate() {
            return this.updateDate;
        }

        public void setAid(String str) {
            this.aid = str;
        }

        public void setCid(String str) {
            this.cid = str;
        }

        public void setContentType(int i2) {
            this.contentType = i2;
        }

        public void setCourseUrl(String str) {
            this.courseUrl = str;
        }

        public void setCreateDate(Long l2) {
            this.createDate = l2;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setOsType(int i2) {
            this.osType = i2;
        }

        public void setRemark(String str) {
            this.remark = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUpdateDate(Long l2) {
            this.updateDate = l2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class HomePageFile {
        private Long createDate;
        private int homeId;
        private int id;
        private int sort;
        private int type;
        private String url;

        public Long getCreateDate() {
            return this.createDate;
        }

        public int getHomeId() {
            return this.homeId;
        }

        public int getId() {
            return this.id;
        }

        public int getSort() {
            return this.sort;
        }

        public int getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCreateDate(Long l2) {
            this.createDate = l2;
        }

        public void setHomeId(int i2) {
            this.homeId = i2;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setSort(int i2) {
            this.sort = i2;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public String getChangjingJieshao() {
        return this.changjingJieshao;
    }

    public String getChangjingJieshaoTitle() {
        return this.changjingJieshaoTitle;
    }

    public List<Course> getCourseList() {
        return this.courseList;
    }

    public String getFengmian() {
        return this.fengmian;
    }

    public List<HomePageFile> getFileList() {
        return this.fileList;
    }

    public int getId() {
        return this.id;
    }

    public String getPeitaoSutaiTitle() {
        return this.peitaoSutaiTitle;
    }

    public String getRuheDajianTitle() {
        return "";
    }

    public String getRuheDajianVideo() {
        return this.ruheDajianVideo;
    }

    public String getShejiGongneng() {
        return this.shejiGongneng;
    }

    public String getShejiGongnengTitle() {
        return "";
    }

    public String getShiheRenqun() {
        return this.shiheRenqun;
    }

    public String getShiheRenqunTitle() {
        return this.shiheRenqunTitle;
    }

    public int getSort() {
        return this.sort;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleDetail() {
        return this.titleDetail;
    }

    public List<LiveThemeBean> getTopics() {
        return this.topics;
    }

    public String getVideo() {
        return this.video;
    }

    public String getXianguanJiaocheng() {
        return this.xianguanJiaocheng;
    }

    public String getZhiboHuashu() {
        return this.zhiboHuashu;
    }

    public String getZhiboHuashuDetail() {
        return this.zhiboHuashuDetail;
    }

    public String getZhiboHuashuTitle() {
        return this.zhiboHuashuTitle;
    }

    public String getZuixinanliTitle() {
        return this.zuixinanliTitle;
    }

    public void setChangjingJieshao(String str) {
        this.changjingJieshao = str;
    }

    public void setChangjingJieshaoTitle(String str) {
        this.changjingJieshaoTitle = str;
    }

    public void setCourseList(List<Course> list) {
        this.courseList = list;
    }

    public void setFengmian(String str) {
        this.fengmian = str;
    }

    public void setFileList(List<HomePageFile> list) {
        this.fileList = list;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setPeitaoSutaiTitle(String str) {
        this.peitaoSutaiTitle = str;
    }

    public void setRuheDajianTitle(String str) {
        this.ruheDajianTitle = str;
    }

    public void setRuheDajianVideo(String str) {
        this.ruheDajianVideo = str;
    }

    public void setShejiGongneng(String str) {
        this.shejiGongneng = str;
    }

    public void setShejiGongnengTitle(String str) {
        this.shejiGongnengTitle = str;
    }

    public void setShiheRenqun(String str) {
        this.shiheRenqun = str;
    }

    public void setShiheRenqunTitle(String str) {
        this.shiheRenqunTitle = str;
    }

    public void setSort(int i2) {
        this.sort = i2;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleDetail(String str) {
        this.titleDetail = str;
    }

    public void setTopics(List<LiveThemeBean> list) {
        this.topics = list;
    }

    public void setVideo(String str) {
        this.video = str;
    }

    public void setXianguanJiaocheng(String str) {
        this.xianguanJiaocheng = str;
    }

    public void setZhiboHuashu(String str) {
        this.zhiboHuashu = str;
    }

    public void setZhiboHuashuDetail(String str) {
        this.zhiboHuashuDetail = str;
    }

    public void setZhiboHuashuTitle(String str) {
        this.zhiboHuashuTitle = str;
    }

    public void setZuixinanliTitle(String str) {
        this.zuixinanliTitle = str;
    }
}
