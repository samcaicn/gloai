package com.yunke.whats4b.net.entity;
public class PhoneConfigEntity implements com.yunke.entity.YunkeEntity {
    int can_not_edit_customer_detail;
    int dont_handle_sys_contacts;
    String dont_pop_call_result;
    int dont_pop_if_incall;
    int dont_pop_if_outcall;
    int dont_pop_if_task;
    int dont_record_calling;
    int dont_upload_location;
    int dont_upload_wechat;
    int hide_enter_customer;
    int hide_phone;
    int interval_upload_message;
    int interval_upload_wechat;
    int monitor_call;
    int need_not_lable_when_no_insterst;
    int next_contact;
    String time_refresh_calllog;
    String time_upload_location;
    String time_upload_message;
    String time_upload_wechat;
    int upload_location;
    int upload_wechat;
    int use_dingding;

    public PhoneConfigEntity()
    {
        return;
    }

    public static com.yunke.whats4b.net.entity.PhoneConfigEntity fromJsom(String p2)
    {
        return ((com.yunke.whats4b.net.entity.PhoneConfigEntity) new com.google.gson.Gson().fromJson(p2, com.yunke.whats4b.net.entity.PhoneConfigEntity));
    }

    public static String toJson(com.yunke.whats4b.net.entity.PhoneConfigEntity p1)
    {
        return new com.google.gson.Gson().toJson(p1);
    }

    public int getCan_not_edit_customer_detail()
    {
        return this.can_not_edit_customer_detail;
    }

    public int getDont_handle_sys_contacts()
    {
        return this.dont_handle_sys_contacts;
    }

    public String getDont_pop_call_result()
    {
        return this.dont_pop_call_result;
    }

    public int getDont_pop_if_incall()
    {
        return this.dont_pop_if_incall;
    }

    public int getDont_pop_if_outcall()
    {
        return this.dont_pop_if_outcall;
    }

    public int getDont_pop_if_task()
    {
        return this.dont_pop_if_task;
    }

    public int getDont_record_calling()
    {
        return this.dont_record_calling;
    }

    public int getDont_upload_location()
    {
        return this.dont_upload_location;
    }

    public int getDont_upload_wechat()
    {
        return this.dont_upload_wechat;
    }

    public int getHide_enter_customer()
    {
        return this.hide_enter_customer;
    }

    public int getHide_phone()
    {
        return this.hide_phone;
    }

    public int getInterval_upload_message()
    {
        return this.interval_upload_message;
    }

    public int getInterval_upload_wechat()
    {
        return this.interval_upload_wechat;
    }

    public int getMonitor_call()
    {
        return this.monitor_call;
    }

    public int getNeed_not_lable_when_no_insterst()
    {
        return this.need_not_lable_when_no_insterst;
    }

    public int getNext_contact()
    {
        return this.next_contact;
    }

    public String getTime_refresh_calllog()
    {
        return this.time_refresh_calllog;
    }

    public String getTime_upload_location()
    {
        return this.time_upload_location;
    }

    public String getTime_upload_message()
    {
        return this.time_upload_message;
    }

    public String getTime_upload_wechat()
    {
        return this.time_upload_wechat;
    }

    public int getUpload_location()
    {
        return this.upload_location;
    }

    public int getUpload_wechat()
    {
        return this.upload_wechat;
    }

    public int getUse_dingding()
    {
        return this.use_dingding;
    }

    public void setCan_not_edit_customer_detail(int p1)
    {
        this.can_not_edit_customer_detail = p1;
        return;
    }

    public void setDont_handle_sys_contacts(int p1)
    {
        this.dont_handle_sys_contacts = p1;
        return;
    }

    public void setDont_pop_call_result(String p1)
    {
        this.dont_pop_call_result = p1;
        return;
    }

    public void setDont_pop_if_incall(int p1)
    {
        this.dont_pop_if_incall = p1;
        return;
    }

    public void setDont_pop_if_outcall(int p1)
    {
        this.dont_pop_if_outcall = p1;
        return;
    }

    public void setDont_pop_if_task(int p1)
    {
        this.dont_pop_if_task = p1;
        return;
    }

    public void setDont_record_calling(int p1)
    {
        this.dont_record_calling = p1;
        return;
    }

    public void setDont_upload_location(int p1)
    {
        this.dont_upload_location = p1;
        return;
    }

    public void setDont_upload_wechat(int p1)
    {
        this.dont_upload_wechat = p1;
        return;
    }

    public void setHide_enter_customer(int p1)
    {
        this.hide_enter_customer = p1;
        return;
    }

    public void setHide_phone(int p1)
    {
        this.hide_phone = p1;
        return;
    }

    public void setInterval_upload_message(int p1)
    {
        this.interval_upload_message = p1;
        return;
    }

    public void setInterval_upload_wechat(int p1)
    {
        this.interval_upload_wechat = p1;
        return;
    }

    public void setMonitor_call(int p1)
    {
        this.monitor_call = p1;
        return;
    }

    public void setNeed_not_lable_when_no_insterst(int p1)
    {
        this.need_not_lable_when_no_insterst = p1;
        return;
    }

    public void setNext_contact(int p1)
    {
        this.next_contact = p1;
        return;
    }

    public void setTime_refresh_calllog(String p1)
    {
        this.time_refresh_calllog = p1;
        return;
    }

    public void setTime_upload_location(String p1)
    {
        this.time_upload_location = p1;
        return;
    }

    public void setTime_upload_message(String p1)
    {
        this.time_upload_message = p1;
        return;
    }

    public void setTime_upload_wechat(String p1)
    {
        this.time_upload_wechat = p1;
        return;
    }

    public void setUpload_location(int p1)
    {
        this.upload_location = p1;
        return;
    }

    public void setUpload_wechat(int p1)
    {
        this.upload_wechat = p1;
        return;
    }

    public void setUse_dingding(int p1)
    {
        this.use_dingding = p1;
        return;
    }
}
