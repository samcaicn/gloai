package com.six.common.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ContactsDataBean implements Serializable {
    private List<ContactsBean> contacts;
    private int id;
    private String name;
    private int pid;
    private int productId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ContactsBean {
        private String contactNumber;
        private int id;
        private Object typeId;

        public String getContactNumber() {
            return this.contactNumber;
        }

        public int getId() {
            return this.id;
        }

        public Object getTypeId() {
            return this.typeId;
        }

        public void setContactNumber(String str) {
            this.contactNumber = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setTypeId(Object obj) {
            this.typeId = obj;
        }
    }

    public List<ContactsBean> getContacts() {
        return this.contacts;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public int getProductId() {
        return this.productId;
    }

    public void setContacts(List<ContactsBean> list) {
        this.contacts = list;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public void setProductId(int i) {
        this.productId = i;
    }
}
