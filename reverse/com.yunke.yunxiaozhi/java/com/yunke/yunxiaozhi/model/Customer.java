package com.yunke.yunxiaozhi.model;
public class Customer {
    public String cellPhone;
    public String company;
    public String customerName;
    public String id;
    public String lastConnectTime;
    public String position;
    public int progress;

    public Customer()
    {
        this.id = "";
        this.customerName = "";
        this.cellPhone = "";
        this.company = "";
        this.position = "";
        this.progress = 0;
        this.lastConnectTime = "";
        return;
    }

    public static com.yunke.yunxiaozhi.model.Customer fromJson(org.json.JSONObject p2)
    {
        com.yunke.yunxiaozhi.model.Customer v0_1 = new com.yunke.yunxiaozhi.model.Customer();
        if (p2 != null) {
            v0_1.id = p2.optString("id");
            v0_1.customerName = p2.optString("customerName");
            v0_1.cellPhone = p2.optString("cellPhone");
            v0_1.company = p2.optString("company");
            v0_1.position = p2.optString("position");
            v0_1.progress = p2.optInt("progress");
            v0_1.lastConnectTime = p2.optString("lastConnectTime");
            return v0_1;
        } else {
            return v0_1;
        }
    }
}
