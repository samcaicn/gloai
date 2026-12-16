package com.six.common.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AllQuestionBean implements Serializable {
    private List<AnswersBean> answers;
    private Object classifyId;
    private int id;
    private int pv;
    private Object remark;
    private String title;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class AnswersBean {
        private String context;
        private int id;
        private Object questionsId;
        private Object remark;
        private int type;

        public String getContext() {
            return this.context;
        }

        public int getId() {
            return this.id;
        }

        public Object getQuestionsId() {
            return this.questionsId;
        }

        public Object getRemark() {
            return this.remark;
        }

        public int getType() {
            return this.type;
        }

        public void setContext(String str) {
            this.context = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setQuestionsId(Object obj) {
            this.questionsId = obj;
        }

        public void setRemark(Object obj) {
            this.remark = obj;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    public List<AnswersBean> getAnswers() {
        return this.answers;
    }

    public Object getClassifyId() {
        return this.classifyId;
    }

    public int getId() {
        return this.id;
    }

    public int getPv() {
        return this.pv;
    }

    public Object getRemark() {
        return this.remark;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAnswers(List<AnswersBean> list) {
        this.answers = list;
    }

    public void setClassifyId(Object obj) {
        this.classifyId = obj;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setPv(int i) {
        this.pv = i;
    }

    public void setRemark(Object obj) {
        this.remark = obj;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
