package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CourseStudyBean {
    private String courseUrl;
    private int id;
    private List<CourseBean> list;
    private String title;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class CourseBean {
        private String courseUrl;
        private int id;
        private String title;

        public String getCourseUrl() {
            return this.courseUrl;
        }

        public int getId() {
            return this.id;
        }

        public String getTitle() {
            return this.title;
        }

        public void setCourseUrl(String str) {
            this.courseUrl = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            return "CourseBean{id=" + this.id + ", title='" + this.title + "', courseUrl='" + this.courseUrl + "'}";
        }
    }

    public String getCourseUrl() {
        return this.courseUrl;
    }

    public int getId() {
        return this.id;
    }

    public List<CourseBean> getList() {
        return this.list;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCourseUrl(String str) {
        this.courseUrl = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setList(List<CourseBean> list) {
        this.list = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "CourseStudyBean{id=" + this.id + ", title='" + this.title + "', courseUrl='" + this.courseUrl + "', list=" + this.list + '}';
    }
}
